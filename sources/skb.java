// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class skb extends rkb {
    public final eib a;
    public final ebc b;
    public final ec9 c;
    public final /* synthetic */ vkb d;

    public skb(vkb vkbVar, ebc ebcVar) {
        this.d = vkbVar;
        eib eibVar = new eib(null);
        this.a = eibVar;
        ec9 ec9Var = new ec9(null);
        this.c = ec9Var;
        this.b = ebcVar;
        if (ebcVar.flipped) {
            eibVar.b(true, false);
        }
        if (ebcVar.dark) {
            eibVar.a();
        }
        ec9Var.i = true;
        ec9Var.e(id9.e(ebcVar.reaction));
    }

    @Override // rkb
    public final void a(Canvas canvas, float f) {
        ec9 ec9Var = this.c;
        cn cnVar = ec9Var.b;
        ImageReceiver imageReceiver = cnVar != null ? cnVar.k : ec9Var.a;
        if (imageReceiver != null && imageReceiver.C() && imageReceiver.B()) {
            pa9 x = imageReceiver.x();
            if (x == null || !x.u()) {
                vkb vkbVar = this.d;
                double d = vkbVar.b;
                double d2 = vkbVar.d;
                ebc ebcVar = this.b;
                vac vacVar = ebcVar.coordinates;
                float f2 = (float) (((vacVar.x * d2) / 100.0d) + d);
                double d3 = vkbVar.c;
                double d4 = vkbVar.e;
                float f3 = (float) (((vacVar.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * vacVar.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * vacVar.h) / 100.0d)) / 2.0f;
                eib eibVar = this.a;
                eibVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                eibVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = ebcVar.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = nm.Q;
                float height = (eibVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (eibVar.getBounds().centerX() - height), (int) (eibVar.getBounds().centerY() - height), (int) (eibVar.getBounds().centerX() + height), (int) (eibVar.getBounds().centerY() + height));
                eibVar.c(1.0f);
                eibVar.draw(canvas);
                ec9Var.c(rect);
                ec9Var.h = f;
                ec9Var.d(eibVar.a == 1 ? -1 : -16777216);
                ec9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // rkb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // rkb
    public final void c(View view) {
        ec9 ec9Var = this.c;
        if (ec9Var.f == view) {
            return;
        }
        if (!ec9Var.g) {
            ec9Var.f = view;
            return;
        }
        ec9Var.b(false);
        ec9Var.f = view;
        ec9Var.b(true);
    }
}

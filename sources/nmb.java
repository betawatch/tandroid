// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class nmb extends mmb {
    public final zjb a;
    public final wdc b;
    public final wd9 c;
    public final /* synthetic */ qmb d;

    public nmb(qmb qmbVar, wdc wdcVar) {
        this.d = qmbVar;
        zjb zjbVar = new zjb(null);
        this.a = zjbVar;
        wd9 wd9Var = new wd9(null);
        this.c = wd9Var;
        this.b = wdcVar;
        if (wdcVar.flipped) {
            zjbVar.b(true, false);
        }
        if (wdcVar.dark) {
            zjbVar.a();
        }
        wd9Var.i = true;
        wd9Var.e(af9.e(wdcVar.reaction));
    }

    @Override // mmb
    public final void a(Canvas canvas, float f) {
        wd9 wd9Var = this.c;
        cn cnVar = wd9Var.b;
        ImageReceiver imageReceiver = cnVar != null ? cnVar.k : wd9Var.a;
        if (imageReceiver != null && imageReceiver.C() && imageReceiver.B()) {
            ic9 x = imageReceiver.x();
            if (x == null || !x.u()) {
                qmb qmbVar = this.d;
                double d = qmbVar.b;
                double d2 = qmbVar.d;
                wdc wdcVar = this.b;
                ndc ndcVar = wdcVar.coordinates;
                float f2 = (float) (((ndcVar.x * d2) / 100.0d) + d);
                double d3 = qmbVar.c;
                double d4 = qmbVar.e;
                float f3 = (float) (((ndcVar.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * ndcVar.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * ndcVar.h) / 100.0d)) / 2.0f;
                zjb zjbVar = this.a;
                zjbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                zjbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = wdcVar.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = nm.Q;
                float height = (zjbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (zjbVar.getBounds().centerX() - height), (int) (zjbVar.getBounds().centerY() - height), (int) (zjbVar.getBounds().centerX() + height), (int) (zjbVar.getBounds().centerY() + height));
                zjbVar.c(1.0f);
                zjbVar.draw(canvas);
                wd9Var.c(rect);
                wd9Var.h = f;
                wd9Var.d(zjbVar.a == 1 ? -1 : -16777216);
                wd9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // mmb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // mmb
    public final void c(View view) {
        wd9 wd9Var = this.c;
        if (wd9Var.f == view) {
            return;
        }
        if (!wd9Var.g) {
            wd9Var.f = view;
            return;
        }
        wd9Var.b(false);
        wd9Var.f = view;
        wd9Var.b(true);
    }
}

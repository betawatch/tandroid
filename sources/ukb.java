// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ukb extends rkb {
    public final tkb a;
    public final hbc b;
    public View c;
    public final /* synthetic */ vkb d;

    public ukb(vkb vkbVar, hbc hbcVar) {
        this.d = vkbVar;
        this.b = hbcVar;
        kuf kufVar = new kuf();
        kufVar.c = hbcVar.emoji;
        kufVar.d = (float) hbcVar.temperature_c;
        tkb tkbVar = new tkb(this, a.b, nm.p);
        this.a = tkbVar;
        tkbVar.setMaxWidth(nm.q.x);
        tkbVar.setIsVideo(false);
        tkbVar.d(b6f.w0, kufVar.c);
        tkbVar.setText(kufVar.a());
        tkbVar.e(3, hbcVar.color);
        tkbVar.f();
    }

    @Override // rkb
    public final void a(Canvas canvas, float f) {
        vkb vkbVar = this.d;
        double d = vkbVar.b;
        double d2 = vkbVar.d;
        hbc hbcVar = this.b;
        vac vacVar = hbcVar.coordinates;
        float f2 = (float) (((vacVar.x * d2) / 100.0d) + d);
        double d3 = vkbVar.c;
        double d4 = vkbVar.e;
        float f3 = (float) (((vacVar.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * vacVar.w) / 100.0d);
        float f5 = (float) ((d4 * vacVar.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        tkb tkbVar = this.a;
        float min = Math.min(f4 / ((tkbVar.getWidthInternal() - tkbVar.getPaddingLeft()) - tkbVar.getPaddingRight()), f5 / ((tkbVar.getHeightInternal() - tkbVar.getPaddingTop()) - tkbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = hbcVar.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - tkbVar.getPaddingLeft(), ((-r3) / 2.0f) - tkbVar.getPaddingTop());
        tkbVar.a(canvas);
        canvas.restore();
    }

    @Override // rkb
    public final void b(boolean z) {
        tkb tkbVar = this.a;
        if (!z) {
            tkbVar.O = false;
            tkbVar.r.J();
            tkbVar.s.J();
        } else {
            tkbVar.O = true;
            if (tkbVar.P) {
                tkbVar.s.H();
            } else {
                tkbVar.r.H();
            }
        }
    }

    @Override // rkb
    public final void c(View view) {
        this.c = view;
    }
}

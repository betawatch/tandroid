// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class pmb extends mmb {
    public final omb a;
    public final zdc b;
    public View c;
    public final /* synthetic */ qmb d;

    public pmb(qmb qmbVar, zdc zdcVar) {
        this.d = qmbVar;
        this.b = zdcVar;
        hyf hyfVar = new hyf();
        hyfVar.c = zdcVar.emoji;
        hyfVar.d = (float) zdcVar.temperature_c;
        omb ombVar = new omb(this, a.b, nm.p);
        this.a = ombVar;
        ombVar.setMaxWidth(nm.q.x);
        ombVar.setIsVideo(false);
        ombVar.d(t9f.w0, hyfVar.c);
        ombVar.setText(hyfVar.a());
        ombVar.e(3, zdcVar.color);
        ombVar.f();
    }

    @Override // mmb
    public final void a(Canvas canvas, float f) {
        qmb qmbVar = this.d;
        double d = qmbVar.b;
        double d2 = qmbVar.d;
        zdc zdcVar = this.b;
        ndc ndcVar = zdcVar.coordinates;
        float f2 = (float) (((ndcVar.x * d2) / 100.0d) + d);
        double d3 = qmbVar.c;
        double d4 = qmbVar.e;
        float f3 = (float) (((ndcVar.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * ndcVar.w) / 100.0d);
        float f5 = (float) ((d4 * ndcVar.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        omb ombVar = this.a;
        float min = Math.min(f4 / ((ombVar.getWidthInternal() - ombVar.getPaddingLeft()) - ombVar.getPaddingRight()), f5 / ((ombVar.getHeightInternal() - ombVar.getPaddingTop()) - ombVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = zdcVar.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - ombVar.getPaddingLeft(), ((-r3) / 2.0f) - ombVar.getPaddingTop());
        ombVar.a(canvas);
        canvas.restore();
    }

    @Override // mmb
    public final void b(boolean z) {
        omb ombVar = this.a;
        if (!z) {
            ombVar.O = false;
            ombVar.r.J();
            ombVar.s.J();
        } else {
            ombVar.O = true;
            if (ombVar.P) {
                ombVar.s.H();
            } else {
                ombVar.r.H();
            }
        }
    }

    @Override // mmb
    public final void c(View view) {
        this.c = view;
    }
}

// default package

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class nm8 extends fm8 {
    public final t87 b;
    public final RadialProgress2 c;

    public nm8(t87 t87Var) {
        this.b = t87Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        TLRPC.Document F0 = t87Var.F0();
        if (t87.W2(F0)) {
            TLRPC.PhotoSize x = qe4.x(F0.thumbs, ol.M(22.0f), true, null, false);
            radialProgress2.j(qe4.x(F0.thumbs, ol.M(44.0f), true, x, true), x, F0, t87Var);
        } else {
            String t0 = t87.t0(F0, true);
            if (TextUtils.isEmpty(t0)) {
                radialProgress2.i(null, null, null);
            } else {
                radialProgress2.h(t0);
            }
        }
        radialProgress2.g(xtb.Ze, xtb.af, xtb.ld, xtb.md);
    }

    @Override // fm8
    public final void a(View view) {
        super.a(view);
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.m(view);
        radialProgress2.e();
        radialProgress2.setIcon(0, false, false);
    }

    @Override // fm8
    public final void b() {
        super.b();
        this.c.f();
    }

    @Override // fm8
    public final void c(Canvas canvas, int i, int i2) {
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.setCircleRadius(i / 2);
        radialProgress2.p(0, 0, i, i2);
        radialProgress2.draw(canvas);
    }
}

// default package

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bq8 extends tp8 {
    public final ab7 b;
    public final RadialProgress2 c;

    public bq8(ab7 ab7Var) {
        this.b = ab7Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        TLRPC.Document F0 = ab7Var.F0();
        if (ab7.Y2(F0)) {
            TLRPC.PhotoSize x = wf4.x(F0.thumbs, bm.M(22.0f), true, null, false);
            radialProgress2.i(wf4.x(F0.thumbs, bm.M(44.0f), true, x, true), x, F0, ab7Var);
        } else {
            String t0 = ab7.t0(F0, true);
            if (TextUtils.isEmpty(t0)) {
                radialProgress2.h(null, null, null);
            } else {
                radialProgress2.g(t0);
            }
        }
        radialProgress2.f(cyb.Te, cyb.Ue, cyb.fd, cyb.gd);
    }

    @Override // tp8
    public final void a(View view) {
        super.a(view);
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.l(view);
        radialProgress2.d();
        radialProgress2.setIcon(0, false, false);
    }

    @Override // tp8
    public final void b() {
        super.b();
        this.c.e();
    }

    @Override // tp8
    public final void c(Canvas canvas, int i, int i2) {
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.setCircleRadius(i / 2);
        radialProgress2.o(0, 0, i, i2);
        radialProgress2.draw(canvas);
    }
}

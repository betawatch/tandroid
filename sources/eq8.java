// default package

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class eq8 extends wp8 {
    public final db7 b;
    public final RadialProgress2 c;

    public eq8(db7 db7Var) {
        this.b = db7Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        TLRPC.Document F0 = db7Var.F0();
        if (db7.Y2(F0)) {
            TLRPC.PhotoSize x = xf4.x(F0.thumbs, bm.M(22.0f), true, null, false);
            radialProgress2.i(xf4.x(F0.thumbs, bm.M(44.0f), true, x, true), x, F0, db7Var);
        } else {
            String t0 = db7.t0(F0, true);
            if (TextUtils.isEmpty(t0)) {
                radialProgress2.h(null, null, null);
            } else {
                radialProgress2.g(t0);
            }
        }
        radialProgress2.f(gyb.Te, gyb.Ue, gyb.fd, gyb.gd);
    }

    @Override // wp8
    public final void a(View view) {
        super.a(view);
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.l(view);
        radialProgress2.d();
        radialProgress2.setIcon(0, false, false);
    }

    @Override // wp8
    public final void b() {
        super.b();
        this.c.e();
    }

    @Override // wp8
    public final void c(Canvas canvas, int i, int i2) {
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.setCircleRadius(i / 2);
        radialProgress2.o(0, 0, i, i2);
        radialProgress2.draw(canvas);
    }
}

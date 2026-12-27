// default package

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dx8 extends vw8 {
    public final hh7 b;
    public final RadialProgress2 c;

    public dx8(hh7 hh7Var) {
        this.b = hh7Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        TLRPC.Document I0 = hh7Var.I0();
        if (hh7.i3(I0)) {
            TLRPC.PhotoSize y = gk4.y(I0.thumbs, an.M(22.0f), true, null, false);
            radialProgress2.i(gk4.y(I0.thumbs, an.M(44.0f), true, y, true), y, I0, hh7Var);
        } else {
            String u0 = hh7.u0(I0, true);
            if (TextUtils.isEmpty(u0)) {
                radialProgress2.h(null, null, null);
            } else {
                radialProgress2.g(u0);
            }
        }
        radialProgress2.f(fqd.Te, fqd.Ue, fqd.fd, fqd.gd);
    }

    @Override // vw8
    public final void a(View view) {
        super.a(view);
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.l(view);
        radialProgress2.d();
        radialProgress2.setIcon(0, false, false);
    }

    @Override // vw8
    public final void b() {
        super.b();
        this.c.e();
    }

    @Override // vw8
    public final void c(Canvas canvas, int i, int i2) {
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.setCircleRadius(i / 2);
        radialProgress2.o(0, 0, i, i2);
        radialProgress2.draw(canvas);
    }
}

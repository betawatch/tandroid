// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fm2 extends cc9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ fm2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // cc9
    public final int b() {
        switch (this.c) {
            case 0:
                return dm2.a().size();
            default:
                return ((z97) this.f).N.size();
        }
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                gm2 gm2Var = (gm2) zc9Var.a;
                dm2 dm2Var = (dm2) dm2.a().get(i);
                boolean z = i == gm2Var.s;
                gm2Var.setDrawable(new em2(dm2Var, false));
                gm2Var.b(dm2Var.equals(((hm2) callback).b), z);
                gm2Var.s = i;
                break;
            default:
                z97 z97Var = (z97) callback;
                ArrayList arrayList = z97Var.N;
                z77 z77Var = (z77) arrayList.get((b() - 1) - i);
                yc2 yc2Var = (yc2) zc9Var.a;
                u77 j = z97Var.j(z77Var);
                yc2Var.setInvalidatesParent(j != null);
                yc2Var.z3(z77Var, j, false, false, false, false);
                if (!z97Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !z77Var.m5()) {
                    z97Var.Q = yc2Var;
                    Point point = gl.q;
                    yc2Var.B3(point.x, point.y);
                    z97Var.R = z77Var.e1();
                    break;
                }
                break;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                gm2 gm2Var = new gm2((Activity) context);
                gm2Var.setLayoutParams(new lc9(gl.M(46.0f), gl.M(56.0f)));
                gm2Var.setBackground(etb.f0(553648127, 1, -1));
                return new eb9(gm2Var);
            default:
                z97 z97Var = (z97) this.f;
                y97 y97Var = new y97(z97Var, context, z97Var.c, (atb) this.e);
                y97Var.setDelegate(new pi5((byte) 22));
                return new eb9(y97Var);
        }
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        switch (this.c) {
            case 0:
                gm2 gm2Var = (gm2) zc9Var.a;
                ((pm4) this.e).a(gm2Var);
                int i = gm2Var.s;
                if (i >= 0 && i < dm2.a().size()) {
                    dm2 dm2Var = (dm2) dm2.a().get(gm2Var.s);
                    gm2Var.setDrawable(new em2(dm2Var, false));
                    gm2Var.b(dm2Var.equals(((hm2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // cc9
    public final void z(zc9 zc9Var) {
        switch (this.c) {
            case 0:
                pm4 pm4Var = (pm4) this.e;
                pm4Var.d.remove((gm2) zc9Var.a);
                break;
        }
    }
}

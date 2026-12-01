// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fm2 extends bc9 {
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

    @Override // bc9
    public final int b() {
        switch (this.c) {
            case 0:
                return dm2.a().size();
            default:
                return ((aa7) this.f).N.size();
        }
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                gm2 gm2Var = (gm2) yc9Var.a;
                dm2 dm2Var = (dm2) dm2.a().get(i);
                boolean z = i == gm2Var.s;
                gm2Var.setDrawable(new em2(dm2Var, false));
                gm2Var.b(dm2Var.equals(((hm2) callback).b), z);
                gm2Var.s = i;
                break;
            default:
                aa7 aa7Var = (aa7) callback;
                ArrayList arrayList = aa7Var.N;
                a87 a87Var = (a87) arrayList.get((b() - 1) - i);
                yc2 yc2Var = (yc2) yc9Var.a;
                v77 j = aa7Var.j(a87Var);
                yc2Var.setInvalidatesParent(j != null);
                yc2Var.z3(a87Var, j, false, false, false, false);
                if (!aa7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !a87Var.m5()) {
                    aa7Var.Q = yc2Var;
                    Point point = gl.q;
                    yc2Var.B3(point.x, point.y);
                    aa7Var.R = a87Var.e1();
                    break;
                }
                break;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                gm2 gm2Var = new gm2((Activity) context);
                gm2Var.setLayoutParams(new kc9(gl.M(46.0f), gl.M(56.0f)));
                gm2Var.setBackground(ctb.f0(553648127, 1, -1));
                return new db9(gm2Var);
            default:
                aa7 aa7Var = (aa7) this.f;
                z97 z97Var = new z97(aa7Var, context, aa7Var.c, (ysb) this.e);
                z97Var.setDelegate(new qi5((byte) 22));
                return new db9(z97Var);
        }
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        switch (this.c) {
            case 0:
                gm2 gm2Var = (gm2) yc9Var.a;
                ((qm4) this.e).a(gm2Var);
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

    @Override // bc9
    public final void z(yc9 yc9Var) {
        switch (this.c) {
            case 0:
                qm4 qm4Var = (qm4) this.e;
                qm4Var.d.remove((gm2) yc9Var.a);
                break;
        }
    }
}

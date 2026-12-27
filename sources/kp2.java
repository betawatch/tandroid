// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kp2 extends un9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ kp2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // un9
    public final int b() {
        switch (this.c) {
            case 0:
                return ip2.a().size();
            default:
                return ((hj7) this.f).Q.size();
        }
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                lp2 lp2Var = (lp2) qo9Var.a;
                ip2 ip2Var = (ip2) ip2.a().get(i);
                boolean z = i == lp2Var.s;
                lp2Var.setDrawable(new jp2(ip2Var, false));
                lp2Var.b(ip2Var.equals(((mp2) callback).b), z);
                lp2Var.s = i;
                break;
            default:
                hj7 hj7Var = (hj7) callback;
                ArrayList arrayList = hj7Var.Q;
                hh7 hh7Var = (hh7) arrayList.get((b() - 1) - i);
                vf2 vf2Var = (vf2) qo9Var.a;
                ch7 j = hj7Var.j(hh7Var);
                vf2Var.setInvalidatesParent(j != null);
                vf2Var.M3(hh7Var, j, false, false, false);
                if (!hj7Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !hh7Var.B5()) {
                    hj7Var.T = vf2Var;
                    Point point = an.q;
                    vf2Var.P3(point.x, point.y);
                    hj7Var.U = hh7Var.i1();
                    break;
                }
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                lp2 lp2Var = new lp2((Activity) context);
                lp2Var.setLayoutParams(new co9(an.M(46.0f), an.M(56.0f)));
                lp2Var.setBackground(fqd.d0(553648127, 1, -1));
                return new zm9(lp2Var);
            default:
                hj7 hj7Var = (hj7) this.f;
                gj7 gj7Var = new gj7(hj7Var, context, hj7Var.c, (bqd) this.e);
                gj7Var.setDelegate(new yn2((byte) 23));
                return new zm9(gj7Var);
        }
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        switch (this.c) {
            case 0:
                lp2 lp2Var = (lp2) qo9Var.a;
                ((ft4) this.e).a(lp2Var);
                int i = lp2Var.s;
                if (i >= 0 && i < ip2.a().size()) {
                    ip2 ip2Var = (ip2) ip2.a().get(lp2Var.s);
                    lp2Var.setDrawable(new jp2(ip2Var, false));
                    lp2Var.b(ip2Var.equals(((mp2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // un9
    public final void z(qo9 qo9Var) {
        switch (this.c) {
            case 0:
                ft4 ft4Var = (ft4) this.e;
                ft4Var.d.remove((lp2) qo9Var.a);
                break;
        }
    }
}

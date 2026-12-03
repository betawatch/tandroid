// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tm2 extends rc9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ tm2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // rc9
    public final int b() {
        switch (this.c) {
            case 0:
                return rm2.a().size();
            default:
                return ((sa7) this.f).N.size();
        }
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                um2 um2Var = (um2) od9Var.a;
                rm2 rm2Var = (rm2) rm2.a().get(i);
                boolean z = i == um2Var.s;
                um2Var.setDrawable(new sm2(rm2Var, false));
                um2Var.b(rm2Var.equals(((vm2) callback).b), z);
                um2Var.s = i;
                break;
            default:
                sa7 sa7Var = (sa7) callback;
                ArrayList arrayList = sa7Var.N;
                s87 s87Var = (s87) arrayList.get((b() - 1) - i);
                ld2 ld2Var = (ld2) od9Var.a;
                n87 j = sa7Var.j(s87Var);
                ld2Var.setInvalidatesParent(j != null);
                ld2Var.z3(s87Var, j, false, false, false, false);
                if (!sa7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !s87Var.n5()) {
                    sa7Var.Q = ld2Var;
                    Point point = ol.q;
                    ld2Var.B3(point.x, point.y);
                    sa7Var.R = s87Var.e1();
                    break;
                }
                break;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                um2 um2Var = new um2((Activity) context);
                um2Var.setLayoutParams(new ad9(ol.M(46.0f), ol.M(56.0f)));
                um2Var.setBackground(wtb.f0(553648127, 1, -1));
                return new vb9(um2Var);
            default:
                sa7 sa7Var = (sa7) this.f;
                ra7 ra7Var = new ra7(sa7Var, context, sa7Var.c, (rtb) this.e);
                ra7Var.setDelegate(new jj5((byte) 22));
                return new vb9(ra7Var);
        }
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        switch (this.c) {
            case 0:
                um2 um2Var = (um2) od9Var.a;
                ((in4) this.e).a(um2Var);
                int i = um2Var.s;
                if (i >= 0 && i < rm2.a().size()) {
                    rm2 rm2Var = (rm2) rm2.a().get(um2Var.s);
                    um2Var.setDrawable(new sm2(rm2Var, false));
                    um2Var.b(rm2Var.equals(((vm2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // rc9
    public final void z(od9 od9Var) {
        switch (this.c) {
            case 0:
                in4 in4Var = (in4) this.e;
                in4Var.d.remove((um2) od9Var.a);
                break;
        }
    }
}

// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class th1 extends to9 {
    public final /* synthetic */ ai1 c;

    public th1(ai1 ai1Var) {
        this.c = ai1Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 4;
    }

    @Override // zo9
    public final int b() {
        ai1 ai1Var = this.c;
        uo9 uo9Var = ai1Var.b;
        ArrayList arrayList = ai1Var.w;
        if (uo9Var != null) {
            ArrayList arrayList2 = uo9Var.O2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                uo9Var.O2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                ai1Var.b.O2.add(Long.valueOf(cn.y2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 0;
        }
        return i != b() - 1 ? 4 : 2;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        ai1 ai1Var = this.c;
        long j = ai1Var.y;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            ((xr5) view).setText(xo6.M0(i == 0 ? j != 0 ? 2131752928 : 2131745051 : 2131743088, null));
            return;
        }
        if (i2 == 2) {
            ((s5c) view).setText(xo6.M0(j != 0 ? 2131752880 : 2131743087, null));
            return;
        }
        if (i2 == 3) {
            ai1Var.n = true;
            uh1 uh1Var = (uh1) view;
            ai1Var.H = uh1Var;
            uh1Var.a.setText(ai1Var.r);
            ai1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) ai1Var.w.get(i - 4);
        wh1 wh1Var = (wh1) view;
        if (tL_username.editable) {
            ai1Var.I = wh1Var;
        } else if (ai1Var.I == wh1Var) {
            ai1Var.I = null;
        }
        wh1Var.a(tL_username, i < b() - 2, false, ai1Var.y);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        ai1 ai1Var = this.c;
        if (i == 0) {
            return new eo9(new xr5(ai1Var.getParentActivity()));
        }
        if (i == 1) {
            zh1 zh1Var = new zh1(ai1Var, ai1Var.getParentActivity());
            zh1Var.setTag(-33024);
            return new eo9(zh1Var);
        }
        if (i == 2) {
            return new eo9(new s5c(ai1Var.getParentActivity()));
        }
        if (i == 3) {
            return new eo9(new uh1(ai1Var, ai1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new eo9(new sh1(this, ai1Var.getParentActivity(), ai1Var.getResourceProvider()));
    }
}

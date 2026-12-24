// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c96 extends to9 {
    public final Context c;
    public final /* synthetic */ d96 d;

    public c96(d96 d96Var, Context context) {
        this.d = d96Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // zo9
    public final int b() {
        return this.d.r1.size();
    }

    @Override // zo9
    public final int d(int i) {
        return 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        TLObject N0;
        String str;
        d96 d96Var = this.d;
        long F1 = fi7.F1((TLRPC.Peer) d96Var.r1.get(i));
        int i2 = d96Var.a;
        if (F1 > 0) {
            N0 = pq7.v1(i2).a2(Long.valueOf(F1));
            str = xo6.M0(2131742791, null);
        } else {
            N0 = pq7.v1(i2).N0(Long.valueOf(-F1));
            str = null;
        }
        int i3 = d96Var.u1;
        View view = vp9Var.a;
        if (i3 == 0) {
            ((mxa) view).c(F1, F1 == fi7.F1(d96Var.v1), null);
        } else {
            ((mp5) view).e(N0, null, str, i != b() - 1);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View mp5Var;
        int i2 = this.d.u1;
        if (i2 == 0) {
            mp5Var = new mxa(2, null, this.c);
            mp5Var.setLayoutParams(new hp9(cn.M(80.0f), cn.M(100.0f)));
        } else {
            mp5Var = new mp5(2, 0, null, this.c, false, i2 == 2);
        }
        return new eo9(mp5Var);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        vp9Var.b();
        long F1 = fi7.F1(this.d.v1);
        View view = vp9Var.a;
        if (!(view instanceof mp5)) {
            mxa mxaVar = (mxa) view;
            mxaVar.b(F1 == mxaVar.getCurrentDialog(), false);
        } else {
            mp5 mp5Var = (mp5) view;
            Object object = mp5Var.getObject();
            mp5Var.c(F1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}

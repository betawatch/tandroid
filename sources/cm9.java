// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cm9 extends to9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ gm9 d;

    public cm9(gm9 gm9Var, Context context) {
        this.d = gm9Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 3 || i == 2;
    }

    @Override // zo9
    public final int b() {
        gm9 gm9Var = this.d;
        return gm9Var.f + (gm9Var.e < 0 ? gm9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        gm9 gm9Var = this.d;
        if (i == gm9Var.c) {
            return 2;
        }
        if (i == gm9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        rd0 rd0Var = (rd0) vp9Var.a;
        gm9 gm9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gm9Var.getMediaDataController().h.get(i - gm9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) gm9Var).currentAccount;
        boolean contains = str.contains(x57.e0(i2).T());
        i3 = ((e) gm9Var).currentAccount;
        rd0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        hx5 hx5Var;
        View view;
        gm9 gm9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            hx5Var = ((e) gm9Var).parentLayout;
            mbc mbcVar = new mbc(context, hx5Var, 2);
            mbcVar.setImportantForAccessibility(4);
            mbcVar.y = gm9Var;
            view = mbcVar;
        } else if (i == 2) {
            s5c s5cVar = new s5c(context);
            s5cVar.setText(xo6.M0(2131751275, null));
            view = s5cVar;
        } else if (i == 3) {
            fm9 fm9Var = new fm9(gm9Var, context);
            fm9Var.a(false);
            view = fm9Var;
        } else if (i != 4) {
            view = new rd0(context, true, true);
        } else {
            View na2Var = new na2(context, (byte) 22);
            na2Var.setTag(-33024);
            view = na2Var;
        }
        return new eo9(view);
    }
}

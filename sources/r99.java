// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r99 extends kc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ v99 d;

    public r99(v99 v99Var, Context context) {
        this.d = v99Var;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 3 || i == 2;
    }

    @Override // rc9
    public final int b() {
        v99 v99Var = this.d;
        return v99Var.f + (v99Var.e < 0 ? v99Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        v99 v99Var = this.d;
        if (i == v99Var.c) {
            return 2;
        }
        if (i == v99Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        ub0 ub0Var = (ub0) od9Var.a;
        v99 v99Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) v99Var.getMediaDataController().h.get(i - v99Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) v99Var).currentAccount;
        boolean contains = str.contains(gw6.d0(i2).S());
        i3 = ((e) v99Var).currentAccount;
        ub0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        qo5 qo5Var;
        View view;
        v99 v99Var = this.d;
        Context context = this.c;
        if (i == 0) {
            qo5Var = ((e) v99Var).parentLayout;
            pwb pwbVar = new pwb(context, qo5Var, 2);
            pwbVar.setImportantForAccessibility(4);
            pwbVar.x = v99Var;
            view = pwbVar;
        } else if (i == 2) {
            frb frbVar = new frb(context);
            frbVar.setText(of6.M0(2131751309, null));
            view = frbVar;
        } else if (i == 3) {
            u99 u99Var = new u99(v99Var, context);
            u99Var.a(false);
            view = u99Var;
        } else if (i != 4) {
            view = new ub0(context, true, true);
        } else {
            View h82Var = new h82(context, (byte) 22);
            h82Var.setTag(-33024);
            view = h82Var;
        }
        return new vb9(view);
    }
}

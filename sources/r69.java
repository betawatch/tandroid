// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r69 extends k99 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ v69 d;

    public r69(v69 v69Var, Context context) {
        this.d = v69Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 3 || i == 2;
    }

    @Override // r99
    public final int b() {
        v69 v69Var = this.d;
        return v69Var.f + (v69Var.e < 0 ? v69Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        v69 v69Var = this.d;
        if (i == v69Var.c) {
            return 2;
        }
        if (i == v69Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        xa0 xa0Var = (xa0) na9Var.a;
        v69 v69Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) v69Var.getMediaDataController().h.get(i - v69Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) v69Var).currentAccount;
        boolean contains = str.contains(ot6.d0(i2).S());
        i3 = ((e) v69Var).currentAccount;
        xa0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        vl5 vl5Var;
        View view;
        v69 v69Var = this.d;
        Context context = this.c;
        if (i == 0) {
            vl5Var = ((e) v69Var).parentLayout;
            itb itbVar = new itb(context, vl5Var, 2);
            itbVar.setImportantForAccessibility(4);
            itbVar.x = v69Var;
            view = itbVar;
        } else if (i == 2) {
            xnb xnbVar = new xnb(context);
            xnbVar.setText(sc6.M0(2131751309, null));
            view = xnbVar;
        } else if (i == 3) {
            u69 u69Var = new u69(v69Var, context);
            u69Var.a(false);
            view = u69Var;
        } else if (i != 4) {
            view = new xa0(context, true, true);
        } else {
            View z62Var = new z62(context, (byte) 22);
            z62Var.setTag(-33024);
            view = z62Var;
        }
        return new v89(view);
    }
}

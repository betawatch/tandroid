// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jb9 extends be9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ nb9 d;

    public jb9(nb9 nb9Var, Context context) {
        this.d = nb9Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 3 || i == 2;
    }

    @Override // ie9
    public final int b() {
        nb9 nb9Var = this.d;
        return nb9Var.f + (nb9Var.e < 0 ? nb9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        nb9 nb9Var = this.d;
        if (i == nb9Var.c) {
            return 2;
        }
        if (i == nb9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        ac0 ac0Var = (ac0) ef9Var.a;
        nb9 nb9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nb9Var.getMediaDataController().h.get(i - nb9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) nb9Var).currentAccount;
        boolean contains = str.contains(yw6.d0(i2).S());
        i3 = ((e) nb9Var).currentAccount;
        ac0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        fp5 fp5Var;
        View view;
        nb9 nb9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            fp5Var = ((e) nb9Var).parentLayout;
            myb mybVar = new myb(context, fp5Var, 2);
            mybVar.setImportantForAccessibility(4);
            mybVar.x = nb9Var;
            view = mybVar;
        } else if (i == 2) {
            atb atbVar = new atb(context);
            atbVar.setText(fg6.M0(2131751310, null));
            view = atbVar;
        } else if (i == 3) {
            mb9 mb9Var = new mb9(nb9Var, context);
            mb9Var.a(false);
            view = mb9Var;
        } else if (i != 4) {
            view = new ac0(context, true, true);
        } else {
            View m82Var = new m82(context, (byte) 22);
            m82Var.setTag(-33024);
            view = m82Var;
        }
        return new md9(view);
    }
}

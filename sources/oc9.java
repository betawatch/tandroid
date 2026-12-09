// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oc9 extends gf9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ sc9 d;

    public oc9(sc9 sc9Var, Context context) {
        this.d = sc9Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 3 || i == 2;
    }

    @Override // mf9
    public final int b() {
        sc9 sc9Var = this.d;
        return sc9Var.f + (sc9Var.e < 0 ? sc9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        sc9 sc9Var = this.d;
        if (i == sc9Var.c) {
            return 2;
        }
        if (i == sc9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        fc0 fc0Var = (fc0) ig9Var.a;
        sc9 sc9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sc9Var.getMediaDataController().h.get(i - sc9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) sc9Var).currentAccount;
        boolean contains = str.contains(dy6.d0(i2).S());
        i3 = ((e) sc9Var).currentAccount;
        fc0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        jq5 jq5Var;
        View view;
        sc9 sc9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            jq5Var = ((e) sc9Var).parentLayout;
            gzb gzbVar = new gzb(context, jq5Var, 2);
            gzbVar.setImportantForAccessibility(4);
            gzbVar.x = sc9Var;
            view = gzbVar;
        } else if (i == 2) {
            wtb wtbVar = new wtb(context);
            wtbVar.setText(kh6.M0(2131751310, null));
            view = wtbVar;
        } else if (i == 3) {
            rc9 rc9Var = new rc9(sc9Var, context);
            rc9Var.a(false);
            view = rc9Var;
        } else if (i != 4) {
            view = new fc0(context, true, true);
        } else {
            View q82Var = new q82(context, (byte) 22);
            q82Var.setTag(-33024);
            view = q82Var;
        }
        return new re9(view);
    }
}

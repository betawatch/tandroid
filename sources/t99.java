// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class t99 extends lc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ x99 d;

    public t99(x99 x99Var, Context context) {
        this.d = x99Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 3 || i == 2;
    }

    @Override // sc9
    public final int b() {
        x99 x99Var = this.d;
        return x99Var.f + (x99Var.e < 0 ? x99Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        x99 x99Var = this.d;
        if (i == x99Var.c) {
            return 2;
        }
        if (i == x99Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        vb0 vb0Var = (vb0) pd9Var.a;
        x99 x99Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x99Var.getMediaDataController().h.get(i - x99Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) x99Var).currentAccount;
        boolean contains = str.contains(iw6.d0(i2).S());
        i3 = ((e) x99Var).currentAccount;
        vb0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        so5 so5Var;
        View view;
        x99 x99Var = this.d;
        Context context = this.c;
        if (i == 0) {
            so5Var = ((e) x99Var).parentLayout;
            pwb pwbVar = new pwb(context, so5Var, 2);
            pwbVar.setImportantForAccessibility(4);
            pwbVar.x = x99Var;
            view = pwbVar;
        } else if (i == 2) {
            grb grbVar = new grb(context);
            grbVar.setText(qf6.M0(2131751309, null));
            view = grbVar;
        } else if (i == 3) {
            w99 w99Var = new w99(x99Var, context);
            w99Var.a(false);
            view = w99Var;
        } else if (i != 4) {
            view = new vb0(context, true, true);
        } else {
            View i82Var = new i82(context, (byte) 22);
            i82Var.setTag(-33024);
            view = i82Var;
        }
        return new wb9(view);
    }
}

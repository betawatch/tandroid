// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class s99 extends lc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ w99 d;

    public s99(w99 w99Var, Context context) {
        this.d = w99Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 3 || i == 2;
    }

    @Override // sc9
    public final int b() {
        w99 w99Var = this.d;
        return w99Var.f + (w99Var.e < 0 ? w99Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        w99 w99Var = this.d;
        if (i == w99Var.c) {
            return 2;
        }
        if (i == w99Var.e) {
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
        ub0 ub0Var = (ub0) pd9Var.a;
        w99 w99Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) w99Var.getMediaDataController().h.get(i - w99Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) w99Var).currentAccount;
        boolean contains = str.contains(hw6.d0(i2).S());
        i3 = ((e) w99Var).currentAccount;
        ub0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        ro5 ro5Var;
        View view;
        w99 w99Var = this.d;
        Context context = this.c;
        if (i == 0) {
            ro5Var = ((e) w99Var).parentLayout;
            qwb qwbVar = new qwb(context, ro5Var, 2);
            qwbVar.setImportantForAccessibility(4);
            qwbVar.x = w99Var;
            view = qwbVar;
        } else if (i == 2) {
            grb grbVar = new grb(context);
            grbVar.setText(pf6.M0(2131751309, null));
            view = grbVar;
        } else if (i == 3) {
            v99 v99Var = new v99(w99Var, context);
            v99Var.a(false);
            view = v99Var;
        } else if (i != 4) {
            view = new ub0(context, true, true);
        } else {
            View h82Var = new h82(context, (byte) 22);
            h82Var.setTag(-33024);
            view = h82Var;
        }
        return new wb9(view);
    }
}

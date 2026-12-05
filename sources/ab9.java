// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ab9 extends sd9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ eb9 d;

    public ab9(eb9 eb9Var, Context context) {
        this.d = eb9Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 3 || i == 2;
    }

    @Override // yd9
    public final int b() {
        eb9 eb9Var = this.d;
        return eb9Var.f + (eb9Var.e < 0 ? eb9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        eb9 eb9Var = this.d;
        if (i == eb9Var.c) {
            return 2;
        }
        if (i == eb9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        vb0 vb0Var = (vb0) ue9Var.a;
        eb9 eb9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) eb9Var.getMediaDataController().h.get(i - eb9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) eb9Var).currentAccount;
        boolean contains = str.contains(sw6.d0(i2).S());
        i3 = ((e) eb9Var).currentAccount;
        vb0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        zo5 zo5Var;
        View view;
        eb9 eb9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            zo5Var = ((e) eb9Var).parentLayout;
            fyb fybVar = new fyb(context, zo5Var, 2);
            fybVar.setImportantForAccessibility(4);
            fybVar.x = eb9Var;
            view = fybVar;
        } else if (i == 2) {
            tsb tsbVar = new tsb(context);
            tsbVar.setText(ag6.M0(2131751309, null));
            view = tsbVar;
        } else if (i == 3) {
            db9 db9Var = new db9(eb9Var, context);
            db9Var.a(false);
            view = db9Var;
        } else if (i != 4) {
            view = new vb0(context, true, true);
        } else {
            View h82Var = new h82(context, (byte) 22);
            h82Var.setTag(-33024);
            view = h82Var;
        }
        return new dd9(view);
    }
}

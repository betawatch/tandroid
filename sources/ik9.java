// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ik9 extends an9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ mk9 d;

    public ik9(mk9 mk9Var, Context context) {
        this.d = mk9Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 3 || i == 2;
    }

    @Override // gn9
    public final int b() {
        mk9 mk9Var = this.d;
        return mk9Var.f + (mk9Var.e < 0 ? mk9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        mk9 mk9Var = this.d;
        if (i == mk9Var.c) {
            return 2;
        }
        if (i == mk9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        rc0 rc0Var = (rc0) co9Var.a;
        mk9 mk9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) mk9Var.getMediaDataController().h.get(i - mk9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) mk9Var).currentAccount;
        boolean contains = str.contains(l47.d0(i2).S());
        i3 = ((e) mk9Var).currentAccount;
        rc0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        aw5 aw5Var;
        View view;
        mk9 mk9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            aw5Var = ((e) mk9Var).parentLayout;
            k9c k9cVar = new k9c(context, aw5Var, 2);
            k9cVar.setImportantForAccessibility(4);
            k9cVar.y = mk9Var;
            view = k9cVar;
        } else if (i == 2) {
            r3c r3cVar = new r3c(context);
            r3cVar.setText(on6.M0(2131751311, null));
            view = r3cVar;
        } else if (i == 3) {
            lk9 lk9Var = new lk9(mk9Var, context);
            lk9Var.a(false);
            view = lk9Var;
        } else if (i != 4) {
            view = new rc0(context, true, true);
        } else {
            View q92Var = new q92(context, (byte) 22);
            q92Var.setTag(-33024);
            view = q92Var;
        }
        return new lm9(view);
    }
}

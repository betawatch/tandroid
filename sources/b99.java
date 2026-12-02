// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class b99 extends tb9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ f99 d;

    public b99(f99 f99Var, Context context) {
        this.d = f99Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 3 || i == 2;
    }

    @Override // cc9
    public final int b() {
        f99 f99Var = this.d;
        return f99Var.f + (f99Var.e < 0 ? f99Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        f99 f99Var = this.d;
        if (i == f99Var.c) {
            return 2;
        }
        if (i == f99Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        hb0 hb0Var = (hb0) zc9Var.a;
        f99 f99Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) f99Var.getMediaDataController().h.get(i - f99Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) f99Var).currentAccount;
        boolean contains = str.contains(nv6.d0(i2).S());
        i3 = ((e) f99Var).currentAccount;
        hb0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        wn5 wn5Var;
        View view;
        f99 f99Var = this.d;
        Context context = this.c;
        if (i == 0) {
            wn5Var = ((e) f99Var).parentLayout;
            xvb xvbVar = new xvb(context, wn5Var, 2);
            xvbVar.setImportantForAccessibility(4);
            xvbVar.x = f99Var;
            view = xvbVar;
        } else if (i == 2) {
            nqb nqbVar = new nqb(context);
            nqbVar.setText(ue6.M0(2131751309, null));
            view = nqbVar;
        } else if (i == 3) {
            e99 e99Var = new e99(f99Var, context);
            e99Var.a(false);
            view = e99Var;
        } else if (i != 4) {
            view = new hb0(context, true, true);
        } else {
            View u72Var = new u72(context, (byte) 22);
            u72Var.setTag(-33024);
            view = u72Var;
        }
        return new eb9(view);
    }
}

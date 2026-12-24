// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class if9 extends ai9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ mf9 d;

    public if9(mf9 mf9Var, Context context) {
        this.d = mf9Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 3 || i == 2;
    }

    @Override // gi9
    public final int b() {
        mf9 mf9Var = this.d;
        return mf9Var.f + (mf9Var.e < 0 ? mf9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        mf9 mf9Var = this.d;
        if (i == mf9Var.c) {
            return 2;
        }
        if (i == mf9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        gc0 gc0Var = (gc0) cj9Var.a;
        mf9 mf9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) mf9Var.getMediaDataController().h.get(i - mf9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) mf9Var).currentAccount;
        boolean contains = str.contains(uz6.e0(i2).T());
        i3 = ((e) mf9Var).currentAccount;
        gc0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        tr5 tr5Var;
        View view;
        mf9 mf9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            tr5Var = ((e) mf9Var).parentLayout;
            p3c p3cVar = new p3c(context, tr5Var, 2);
            p3cVar.setImportantForAccessibility(4);
            p3cVar.y = mf9Var;
            view = p3cVar;
        } else if (i == 2) {
            wxb wxbVar = new wxb(context);
            wxbVar.setText(wi6.M0(2131751308, null));
            view = wxbVar;
        } else if (i == 3) {
            lf9 lf9Var = new lf9(mf9Var, context);
            lf9Var.a(false);
            view = lf9Var;
        } else if (i != 4) {
            view = new gc0(context, true, true);
        } else {
            View i82Var = new i82(context, (byte) 22);
            i82Var.setTag(-33024);
            view = i82Var;
        }
        return new lh9(view);
    }
}

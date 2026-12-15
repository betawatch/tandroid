// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hd9 extends zf9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ld9 d;

    public hd9(ld9 ld9Var, Context context) {
        this.d = ld9Var;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 3 || i == 2;
    }

    @Override // fg9
    public final int b() {
        ld9 ld9Var = this.d;
        return ld9Var.f + (ld9Var.e < 0 ? ld9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        ld9 ld9Var = this.d;
        if (i == ld9Var.c) {
            return 2;
        }
        if (i == ld9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        gc0 gc0Var = (gc0) bh9Var.a;
        ld9 ld9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ld9Var.getMediaDataController().h.get(i - ld9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) ld9Var).currentAccount;
        boolean contains = str.contains(my6.d0(i2).S());
        i3 = ((e) ld9Var).currentAccount;
        gc0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        dr5 dr5Var;
        View view;
        ld9 ld9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            dr5Var = ((e) ld9Var).parentLayout;
            u0c u0cVar = new u0c(context, dr5Var, 2);
            u0cVar.setImportantForAccessibility(4);
            u0cVar.y = ld9Var;
            view = u0cVar;
        } else if (i == 2) {
            fvb fvbVar = new fvb(context);
            fvbVar.setText(fi6.M0(2131751311, null));
            view = fvbVar;
        } else if (i == 3) {
            kd9 kd9Var = new kd9(ld9Var, context);
            kd9Var.a(false);
            view = kd9Var;
        } else if (i != 4) {
            view = new gc0(context, true, true);
        } else {
            View n82Var = new n82(context, (byte) 22);
            n82Var.setTag(-33024);
            view = n82Var;
        }
        return new kf9(view);
    }
}

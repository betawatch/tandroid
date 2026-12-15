// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kd9 extends cg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ od9 d;

    public kd9(od9 od9Var, Context context) {
        this.d = od9Var;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 3 || i == 2;
    }

    @Override // ig9
    public final int b() {
        od9 od9Var = this.d;
        return od9Var.f + (od9Var.e < 0 ? od9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        od9 od9Var = this.d;
        if (i == od9Var.c) {
            return 2;
        }
        if (i == od9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        gc0 gc0Var = (gc0) eh9Var.a;
        od9 od9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) od9Var.getMediaDataController().h.get(i - od9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) od9Var).currentAccount;
        boolean contains = str.contains(py6.d0(i2).S());
        i3 = ((e) od9Var).currentAccount;
        gc0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        fr5 fr5Var;
        View view;
        od9 od9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            fr5Var = ((e) od9Var).parentLayout;
            b1c b1cVar = new b1c(context, fr5Var, 2);
            b1cVar.setImportantForAccessibility(4);
            b1cVar.y = od9Var;
            view = b1cVar;
        } else if (i == 2) {
            mvb mvbVar = new mvb(context);
            mvbVar.setText(hi6.M0(2131751311, null));
            view = mvbVar;
        } else if (i == 3) {
            nd9 nd9Var = new nd9(od9Var, context);
            nd9Var.a(false);
            view = nd9Var;
        } else if (i != 4) {
            view = new gc0(context, true, true);
        } else {
            View n82Var = new n82(context, (byte) 22);
            n82Var.setTag(-33024);
            view = n82Var;
        }
        return new nf9(view);
    }
}

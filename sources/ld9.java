// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ld9 extends dg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ pd9 d;

    public ld9(pd9 pd9Var, Context context) {
        this.d = pd9Var;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 3 || i == 2;
    }

    @Override // jg9
    public final int b() {
        pd9 pd9Var = this.d;
        return pd9Var.f + (pd9Var.e < 0 ? pd9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // jg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        pd9 pd9Var = this.d;
        if (i == pd9Var.c) {
            return 2;
        }
        if (i == pd9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        gc0 gc0Var = (gc0) fh9Var.a;
        pd9 pd9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) pd9Var.getMediaDataController().h.get(i - pd9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) pd9Var).currentAccount;
        boolean contains = str.contains(qy6.d0(i2).S());
        i3 = ((e) pd9Var).currentAccount;
        gc0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        gr5 gr5Var;
        View view;
        pd9 pd9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            gr5Var = ((e) pd9Var).parentLayout;
            d1c d1cVar = new d1c(context, gr5Var, 2);
            d1cVar.setImportantForAccessibility(4);
            d1cVar.y = pd9Var;
            view = d1cVar;
        } else if (i == 2) {
            ovb ovbVar = new ovb(context);
            ovbVar.setText(ii6.M0(2131751311, null));
            view = ovbVar;
        } else if (i == 3) {
            od9 od9Var = new od9(pd9Var, context);
            od9Var.a(false);
            view = od9Var;
        } else if (i != 4) {
            view = new gc0(context, true, true);
        } else {
            View n82Var = new n82(context, (byte) 22);
            n82Var.setTag(-33024);
            view = n82Var;
        }
        return new of9(view);
    }
}

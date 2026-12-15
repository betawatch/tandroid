// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nd9 extends fg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ rd9 d;

    public nd9(rd9 rd9Var, Context context) {
        this.d = rd9Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 3 || i == 2;
    }

    @Override // lg9
    public final int b() {
        rd9 rd9Var = this.d;
        return rd9Var.f + (rd9Var.e < 0 ? rd9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        rd9 rd9Var = this.d;
        if (i == rd9Var.c) {
            return 2;
        }
        if (i == rd9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        gc0 gc0Var = (gc0) hh9Var.a;
        rd9 rd9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rd9Var.getMediaDataController().h.get(i - rd9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) rd9Var).currentAccount;
        boolean contains = str.contains(sy6.d0(i2).S());
        i3 = ((e) rd9Var).currentAccount;
        gc0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        ir5 ir5Var;
        View view;
        rd9 rd9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            ir5Var = ((e) rd9Var).parentLayout;
            f1c f1cVar = new f1c(context, ir5Var, 2);
            f1cVar.setImportantForAccessibility(4);
            f1cVar.y = rd9Var;
            view = f1cVar;
        } else if (i == 2) {
            qvb qvbVar = new qvb(context);
            qvbVar.setText(ki6.M0(2131751311, null));
            view = qvbVar;
        } else if (i == 3) {
            qd9 qd9Var = new qd9(rd9Var, context);
            qd9Var.a(false);
            view = qd9Var;
        } else if (i != 4) {
            view = new gc0(context, true, true);
        } else {
            View n82Var = new n82(context, (byte) 22);
            n82Var.setTag(-33024);
            view = n82Var;
        }
        return new qf9(view);
    }
}

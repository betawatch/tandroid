// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fc9 extends xe9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ jc9 d;

    public fc9(jc9 jc9Var, Context context) {
        this.d = jc9Var;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 3 || i == 2;
    }

    @Override // df9
    public final int b() {
        jc9 jc9Var = this.d;
        return jc9Var.f + (jc9Var.e < 0 ? jc9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        jc9 jc9Var = this.d;
        if (i == jc9Var.c) {
            return 2;
        }
        if (i == jc9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        fc0 fc0Var = (fc0) zf9Var.a;
        jc9 jc9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) jc9Var.getMediaDataController().h.get(i - jc9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) jc9Var).currentAccount;
        boolean contains = str.contains(rx6.d0(i2).S());
        i3 = ((e) jc9Var).currentAccount;
        fc0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        iq5 iq5Var;
        View view;
        jc9 jc9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            iq5Var = ((e) jc9Var).parentLayout;
            czb czbVar = new czb(context, iq5Var, 2);
            czbVar.setImportantForAccessibility(4);
            czbVar.x = jc9Var;
            view = czbVar;
        } else if (i == 2) {
            rtb rtbVar = new rtb(context);
            rtbVar.setText(jh6.M0(2131751311, null));
            view = rtbVar;
        } else if (i == 3) {
            ic9 ic9Var = new ic9(jc9Var, context);
            ic9Var.a(false);
            view = ic9Var;
        } else if (i != 4) {
            view = new fc0(context, true, true);
        } else {
            View n82Var = new n82(context, (byte) 22);
            n82Var.setTag(-33024);
            view = n82Var;
        }
        return new ie9(view);
    }
}

// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cl9 extends tn9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ gl9 d;

    public cl9(gl9 gl9Var, Context context) {
        this.d = gl9Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 3 || i == 2;
    }

    @Override // zn9
    public final int b() {
        gl9 gl9Var = this.d;
        return gl9Var.f + (gl9Var.e < 0 ? gl9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        gl9 gl9Var = this.d;
        if (i == gl9Var.c) {
            return 2;
        }
        if (i == gl9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        rd0 rd0Var = (rd0) vo9Var.a;
        gl9 gl9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gl9Var.getMediaDataController().h.get(i - gl9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) gl9Var).currentAccount;
        boolean contains = str.contains(i57.e0(i2).T());
        i3 = ((e) gl9Var).currentAccount;
        rd0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        dx5 dx5Var;
        View view;
        gl9 gl9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            dx5Var = ((e) gl9Var).parentLayout;
            dac dacVar = new dac(context, dx5Var, 2);
            dacVar.setImportantForAccessibility(4);
            dacVar.y = gl9Var;
            view = dacVar;
        } else if (i == 2) {
            m4c m4cVar = new m4c(context);
            m4cVar.setText(uo6.M0(2131751275, null));
            view = m4cVar;
        } else if (i == 3) {
            fl9 fl9Var = new fl9(gl9Var, context);
            fl9Var.a(false);
            view = fl9Var;
        } else if (i != 4) {
            view = new rd0(context, true, true);
        } else {
            View la2Var = new la2(context, (byte) 22);
            la2Var.setTag(-33024);
            view = la2Var;
        }
        return new en9(view);
    }
}

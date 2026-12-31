// default package

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jb1 extends sy0 {
    public final /* synthetic */ byte k1 = 0;
    public Object l1;
    public Object m1;
    public Object n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb1(Activity activity, fo5[] fo5VarArr, int i, mb1 mb1Var) {
        super(activity, false);
        this.m1 = fo5VarArr;
        this.n1 = mb1Var;
        fo5VarArr[0].setFragmentStack(new ArrayList());
        ib1 ib1Var = new ib1(this, i);
        this.l1 = ib1Var;
        ib1Var.H = true;
        ((ActionBarLayout) fo5VarArr[0]).b(-1, ib1Var);
        ((ActionBarLayout) fo5VarArr[0]).e0();
        ViewGroup view = fo5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        ib1Var.R = mb1Var;
        if (mb1Var.O0() != null) {
            ib1Var.c.setText(mb1Var.O0());
        }
        this.b = fo5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new n1(this, (byte) 10));
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        switch (this.k1) {
            case 0:
                super.dismiss();
                ((fo5[]) this.m1)[0] = null;
                ((mb1) this.n1).onDismiss();
                break;
            default:
                super.dismiss();
                break;
        }
    }

    @Override // sy0, android.app.Dialog
    public final void onBackPressed() {
        switch (this.k1) {
            case 0:
                fo5[] fo5VarArr = (fo5[]) this.m1;
                fo5 fo5Var = fo5VarArr[0];
                if (fo5Var != null && fo5Var.getFragmentStack().size() > 1) {
                    ((ActionBarLayout) fo5VarArr[0]).F();
                    break;
                } else {
                    super.onBackPressed();
                    break;
                }
                break;
            default:
                super.onBackPressed();
                break;
        }
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        switch (this.k1) {
            case 1:
                super.show();
                ((d79) this.n1).d();
                break;
            default:
                super.show();
                break;
        }
    }

    public final void y0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        alertDialog$Builder.e(new CharSequence[]{rf6.M0(2131751690, null)}, new cj((Object) this, (Object) str, (byte) 11));
        alertDialog$Builder.o();
    }

    @Override // sy0
    public final boolean z() {
        switch (this.k1) {
            case 0:
                return false;
            default:
                return super.z();
        }
    }

    public final void z0() {
        ovd ovdVar = new ovd();
        ykb ykbVar = (ykb) this.l1;
        ovdVar.encrypted_requests_disabled = ykbVar.encrypted_requests_disabled;
        ovdVar.call_requests_disabled = ykbVar.call_requests_disabled;
        ovdVar.flags = 3;
        ovdVar.hash = ykbVar.hash;
        ConnectionsManager.getInstance(this.a).sendRequest(ovdVar, new mf1((byte) 2));
    }

    public /* synthetic */ jb1(Context context, boolean z) {
        super(context, z);
    }
}

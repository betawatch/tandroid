// default package

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class db1 extends ny0 {
    public final /* synthetic */ byte k1 = 0;
    public Object l1;
    public Object m1;
    public Object n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db1(Activity activity, hm5[] hm5VarArr, int i, gb1 gb1Var) {
        super(activity, false);
        this.m1 = hm5VarArr;
        this.n1 = gb1Var;
        hm5VarArr[0].setFragmentStack(new ArrayList());
        cb1 cb1Var = new cb1(this, i);
        this.l1 = cb1Var;
        cb1Var.H = true;
        ((ActionBarLayout) hm5VarArr[0]).b(-1, cb1Var);
        ((ActionBarLayout) hm5VarArr[0]).e0();
        ViewGroup view = hm5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        cb1Var.R = gb1Var;
        if (gb1Var.x0() != null) {
            cb1Var.c.setText(gb1Var.x0());
        }
        this.b = hm5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new n1(this, (byte) 10));
    }

    public final void A0() {
        tvd tvdVar = new tvd();
        qfb qfbVar = (qfb) this.l1;
        tvdVar.encrypted_requests_disabled = qfbVar.encrypted_requests_disabled;
        tvdVar.call_requests_disabled = qfbVar.call_requests_disabled;
        tvdVar.flags = 3;
        tvdVar.hash = qfbVar.hash;
        ConnectionsManager.getInstance(this.a).sendRequest(tvdVar, new gf1((byte) 2));
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        switch (this.k1) {
            case 0:
                super.dismiss();
                ((hm5[]) this.m1)[0] = null;
                ((gb1) this.n1).onDismiss();
                break;
            default:
                super.dismiss();
                break;
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        switch (this.k1) {
            case 0:
                hm5[] hm5VarArr = (hm5[]) this.m1;
                hm5 hm5Var = hm5VarArr[0];
                if (hm5Var != null && hm5Var.getFragmentStack().size() > 1) {
                    ((ActionBarLayout) hm5VarArr[0]).F();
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

    @Override // ny0, android.app.Dialog
    public final void show() {
        switch (this.k1) {
            case 1:
                super.show();
                ((p39) this.n1).d();
                break;
            default:
                super.show();
                break;
        }
    }

    @Override // ny0
    public final boolean z() {
        switch (this.k1) {
            case 0:
                return false;
            default:
                return super.z();
        }
    }

    public final void z0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        alertDialog$Builder.e(new CharSequence[]{md6.M0(2131751690, null)}, new bj((Object) this, (Object) str, (byte) 11));
        alertDialog$Builder.o();
    }

    public /* synthetic */ db1(Context context, boolean z) {
        super(context, z);
    }
}

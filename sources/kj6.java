// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj6 implements rx2, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ oj6 a;

    public /* synthetic */ kj6(oj6 oj6Var) {
        this.a = oj6Var;
    }

    @Override // rx2
    public final void d0(ox2 ox2Var) {
        oj6 oj6Var = this.a;
        oj6Var.O = true;
        String str = ox2Var.c;
        oj6Var.a.setText(str);
        oj6Var.u(str, ox2Var);
        oj6Var.J = ox2Var;
        oj6Var.I = (byte) 0;
        oj6Var.O = false;
        rd7.g1().edit().putString("phone_code_last_matched_" + ox2Var.c, ox2Var.d).apply();
        pm.i3(new fj6(oj6Var, (byte) 4), 300L);
        mj6 mj6Var = oj6Var.b;
        mj6Var.requestFocus();
        mj6Var.setSelection(mj6Var.length());
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i;
        oj6 oj6Var = this.a;
        pj6 pj6Var = oj6Var.n0;
        if (oj6Var.g0) {
            return;
        }
        if (exc instanceof ConnectionsManager.RequestException) {
            String message = exc.getMessage();
            if (message != null) {
                if (message.contains("SESSION_PASSWORD_NEEDED")) {
                    ywd ywdVar = new ywd();
                    i = ((e) pj6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(ywdVar, new jj6(oj6Var, (byte) 1), 10);
                    return;
                }
                boolean z = i21.a;
                new d41(pj6Var.d0, null).g0(message, false);
            }
        } else if (!(exc instanceof CancellationException)) {
            xc4.g(exc, true);
        }
        if (oj6Var.o()) {
            oj6Var.t(false);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        hgd hgdVar = (hgd) obj;
        oj6 oj6Var = this.a;
        pj6 pj6Var = oj6Var.n0;
        if (oj6Var.g0) {
            return;
        }
        if (!(hgdVar instanceof jgd)) {
            if (hgdVar instanceof igd) {
                pj6Var.S1((igd) hgdVar, false);
                return;
            } else {
                oj6Var.t(false);
                return;
            }
        }
        jgd jgdVar = (jgd) hgdVar;
        pj6Var.v0 = jgdVar.sim_check_required;
        skd skdVar = jgdVar.terms_of_service;
        if (skdVar != null) {
            pj6Var.y0 = skdVar;
        }
        pj6Var.a2(5, true, sr2.m("fromFirebasePhoneNumberVerification", true), false);
    }
}

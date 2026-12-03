// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        od9 U;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                pd pdVar = (pd) obj2;
                nf nfVar = (nf) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && pdVar.isShowing()) {
                    nfVar.n(pdVar, 0);
                    break;
                }
                break;
            case 1:
                jk1 jk1Var = (jk1) obj2;
                o7b o7bVar = (o7b) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    qj1 qj1Var = new qj1(jk1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = qj1Var;
                    jk1Var.G0.setLoading(true);
                    twoStepVerificationActivity.x0(new rj1(jk1Var, o7bVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                m82 m82Var = (m82) obj;
                o82 o82Var = (o82) ((p30) obj2).e;
                mub mubVar = o82Var.L;
                if (i == 5) {
                    View G = mubVar.G(m82Var);
                    U = G != null ? mubVar.U(G) : null;
                    if (U != null && (b = U.b()) != -1) {
                        int i2 = b - o82Var.F0;
                        int i3 = o82Var.b0;
                        if (i2 != i3 - 1) {
                            od9 L = mubVar.L(b + 1);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof en8) {
                                    ((en8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < o82Var.V) {
                            o82Var.c0();
                        } else {
                            o82Var.d.j(m82Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                ym8 ym8Var = (ym8) obj;
                bn8 bn8Var = ((zm8) obj2).d;
                if (i == 5) {
                    mub mubVar2 = bn8Var.c;
                    View G2 = mubVar2.G(ym8Var);
                    U = G2 != null ? mubVar2.U(G2) : null;
                    if (U != null && (b2 = U.b()) != -1) {
                        int i4 = b2 - bn8Var.o0;
                        int i5 = bn8Var.E;
                        if (i4 != i5 - 1) {
                            od9 L2 = bn8Var.c.L(b2 + 1);
                            if (L2 != null) {
                                View view2 = L2.a;
                                if (view2 instanceof en8) {
                                    ((en8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < bn8Var.n) {
                            bn8Var.h0();
                        } else {
                            ol.u1(ym8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

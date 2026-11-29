// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ig(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        xa9 U;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                ie ieVar = (ie) obj2;
                gg ggVar = (gg) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && ieVar.isShowing()) {
                    ggVar.v(ieVar, 0);
                    break;
                }
                break;
            case 1:
                jk1 jk1Var = (jk1) obj2;
                q4b q4bVar = (q4b) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    pj1 pj1Var = new pj1(jk1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = pj1Var;
                    jk1Var.G0.setLoading(true);
                    twoStepVerificationActivity.x0(new qj1(jk1Var, q4bVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                b82 b82Var = (b82) obj;
                d82 d82Var = (d82) ((s30) obj2).e;
                srb srbVar = d82Var.s;
                if (i == 5) {
                    View G = srbVar.G(b82Var);
                    U = G != null ? srbVar.U(G) : null;
                    if (U != null && (b = U.b()) != -1) {
                        int i2 = b - d82Var.u0;
                        int i3 = d82Var.N;
                        if (i2 != i3 - 1) {
                            xa9 L = srbVar.L(b + 1);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof lk8) {
                                    ((lk8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < d82Var.K) {
                            d82Var.O();
                        } else {
                            hm.t1(b82Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                fk8 fk8Var = (fk8) obj;
                ik8 ik8Var = ((gk8) obj2).d;
                if (i == 5) {
                    srb srbVar2 = ik8Var.c;
                    View G2 = srbVar2.G(fk8Var);
                    U = G2 != null ? srbVar2.U(G2) : null;
                    if (U != null && (b2 = U.b()) != -1) {
                        int i4 = b2 - ik8Var.o0;
                        int i5 = ik8Var.E;
                        if (i4 != i5 - 1) {
                            xa9 L2 = ik8Var.c.L(b2 + 1);
                            if (L2 != null) {
                                View view2 = L2.a;
                                if (view2 instanceof lk8) {
                                    ((lk8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < ik8Var.n) {
                            ik8Var.h0();
                        } else {
                            hm.t1(fk8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

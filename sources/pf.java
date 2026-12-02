// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        pd9 U;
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
                p7b p7bVar = (p7b) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    qj1 qj1Var = new qj1(jk1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = qj1Var;
                    jk1Var.G0.setLoading(true);
                    twoStepVerificationActivity.x0(new rj1(jk1Var, p7bVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                m82 m82Var = (m82) obj;
                o82 o82Var = (o82) ((p30) obj2).e;
                nub nubVar = o82Var.L;
                if (i == 5) {
                    View G = nubVar.G(m82Var);
                    U = G != null ? nubVar.U(G) : null;
                    if (U != null && (b = U.b()) != -1) {
                        int i2 = b - o82Var.F0;
                        int i3 = o82Var.b0;
                        if (i2 != i3 - 1) {
                            pd9 L = nubVar.L(b + 1);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof fn8) {
                                    ((fn8) view).getTextView().requestFocus();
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
                zm8 zm8Var = (zm8) obj;
                cn8 cn8Var = ((an8) obj2).d;
                if (i == 5) {
                    nub nubVar2 = cn8Var.c;
                    View G2 = nubVar2.G(zm8Var);
                    U = G2 != null ? nubVar2.U(G2) : null;
                    if (U != null && (b2 = U.b()) != -1) {
                        int i4 = b2 - cn8Var.o0;
                        int i5 = cn8Var.E;
                        if (i4 != i5 - 1) {
                            pd9 L2 = cn8Var.c.L(b2 + 1);
                            if (L2 != null) {
                                View view2 = L2.a;
                                if (view2 instanceof fn8) {
                                    ((fn8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < cn8Var.n) {
                            cn8Var.h0();
                        } else {
                            ol.u1(zm8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

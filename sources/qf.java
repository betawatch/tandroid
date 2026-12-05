// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        ue9 U;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                qd qdVar = (qd) obj2;
                of ofVar = (of) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && qdVar.isShowing()) {
                    ofVar.n(qdVar, 0);
                    break;
                }
                break;
            case 1:
                jk1 jk1Var = (jk1) obj2;
                c9b c9bVar = (c9b) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    qj1 qj1Var = new qj1(jk1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = qj1Var;
                    jk1Var.G0.setLoading(true);
                    twoStepVerificationActivity.x0(new rj1(jk1Var, c9bVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                m82 m82Var = (m82) obj;
                o82 o82Var = (o82) ((q30) obj2).e;
                bwb bwbVar = o82Var.L;
                if (i == 5) {
                    View G = bwbVar.G(m82Var);
                    U = G != null ? bwbVar.U(G) : null;
                    if (U != null && (b = U.b()) != -1) {
                        int i2 = b - o82Var.F0;
                        int i3 = o82Var.b0;
                        if (i2 != i3 - 1) {
                            ue9 L = bwbVar.L(b + 1);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof mo8) {
                                    ((mo8) view).getTextView().requestFocus();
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
                go8 go8Var = (go8) obj;
                jo8 jo8Var = ((ho8) obj2).d;
                if (i == 5) {
                    bwb bwbVar2 = jo8Var.c;
                    View G2 = bwbVar2.G(go8Var);
                    U = G2 != null ? bwbVar2.U(G2) : null;
                    if (U != null && (b2 = U.b()) != -1) {
                        int i4 = b2 - jo8Var.o0;
                        int i5 = jo8Var.E;
                        if (i4 != i5 - 1) {
                            ue9 L2 = jo8Var.c.L(b2 + 1);
                            if (L2 != null) {
                                View view2 = L2.a;
                                if (view2 instanceof mo8) {
                                    ((mo8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < jo8Var.n) {
                            jo8Var.h0();
                        } else {
                            pl.v1(go8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

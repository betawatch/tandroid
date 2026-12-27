// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ch(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        pp9 W;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                df dfVar = (df) obj2;
                ah ahVar = (ah) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && dfVar.isShowing()) {
                    ahVar.o(dfVar, 0);
                    break;
                }
                break;
            case 1:
                jm1 jm1Var = (jm1) obj2;
                elb elbVar = (elb) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    ql1 ql1Var = new ql1(jm1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = ql1Var;
                    jm1Var.J0.setLoading(true);
                    twoStepVerificationActivity.F0(new rl1(jm1Var, elbVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                la2 la2Var = (la2) obj;
                oa2 oa2Var = (oa2) ((ma2) obj2).e;
                esd esdVar = oa2Var.O;
                if (i == 5) {
                    View I = esdVar.I(la2Var);
                    W = I != null ? esdVar.W(I) : null;
                    if (W != null && (b = W.b()) != -1) {
                        int i2 = b - oa2Var.I0;
                        int i3 = oa2Var.e0;
                        if (i2 != i3 - 1) {
                            pp9 N = esdVar.N(b + 1);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof vy8) {
                                    ((vy8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < oa2Var.b0) {
                            oa2Var.c0();
                        } else {
                            oa2Var.d.j(la2Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                py8 py8Var = (py8) obj;
                sy8 sy8Var = ((qy8) obj2).d;
                if (i == 5) {
                    esd esdVar2 = sy8Var.c;
                    View I2 = esdVar2.I(py8Var);
                    W = I2 != null ? esdVar2.W(I2) : null;
                    if (W != null && (b2 = W.b()) != -1) {
                        int i4 = b2 - sy8Var.r0;
                        int i5 = sy8Var.H;
                        if (i4 != i5 - 1) {
                            pp9 N2 = sy8Var.c.N(b2 + 1);
                            if (N2 != null) {
                                View view2 = N2.a;
                                if (view2 instanceof vy8) {
                                    ((vy8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < sy8Var.n) {
                            sy8Var.p0();
                        } else {
                            an.x1(py8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

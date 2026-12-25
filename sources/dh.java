// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dh(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        vo9 W;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                ef efVar = (ef) obj2;
                bh bhVar = (bh) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && efVar.isShowing()) {
                    bhVar.y(efVar, 0);
                    break;
                }
                break;
            case 1:
                nm1 nm1Var = (nm1) obj2;
                mkb mkbVar = (mkb) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    ul1 ul1Var = new ul1(nm1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = ul1Var;
                    nm1Var.J0.setLoading(true);
                    twoStepVerificationActivity.F0(new vl1(nm1Var, mkbVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                qa2 qa2Var = (qa2) obj;
                ta2 ta2Var = (ta2) ((ra2) obj2).e;
                t7c t7cVar = ta2Var.O;
                if (i == 5) {
                    View I = t7cVar.I(qa2Var);
                    W = I != null ? t7cVar.W(I) : null;
                    if (W != null && (b = W.b()) != -1) {
                        int i2 = b - ta2Var.I0;
                        int i3 = ta2Var.e0;
                        if (i2 != i3 - 1) {
                            vo9 N = t7cVar.N(b + 1);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof ay8) {
                                    ((ay8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < ta2Var.b0) {
                            ta2Var.c0();
                        } else {
                            ta2Var.d.j(qa2Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                ux8 ux8Var = (ux8) obj;
                xx8 xx8Var = ((vx8) obj2).d;
                if (i == 5) {
                    t7c t7cVar2 = xx8Var.c;
                    View I2 = t7cVar2.I(ux8Var);
                    W = I2 != null ? t7cVar2.W(I2) : null;
                    if (W != null && (b2 = W.b()) != -1) {
                        int i4 = b2 - xx8Var.r0;
                        int i5 = xx8Var.H;
                        if (i4 != i5 - 1) {
                            vo9 N2 = xx8Var.c.N(b2 + 1);
                            if (N2 != null) {
                                View view2 = N2.a;
                                if (view2 instanceof ay8) {
                                    ((ay8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < xx8Var.n) {
                            xx8Var.o0();
                        } else {
                            cn.x1(ux8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

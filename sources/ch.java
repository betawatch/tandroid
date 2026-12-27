// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        qo9 W;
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
                im1 im1Var = (im1) obj2;
                fkb fkbVar = (fkb) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    pl1 pl1Var = new pl1(im1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = pl1Var;
                    im1Var.J0.setLoading(true);
                    twoStepVerificationActivity.F0(new ql1(im1Var, fkbVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                ka2 ka2Var = (ka2) obj;
                na2 na2Var = (na2) ((la2) obj2).e;
                vqd vqdVar = na2Var.O;
                if (i == 5) {
                    View I = vqdVar.I(ka2Var);
                    W = I != null ? vqdVar.W(I) : null;
                    if (W != null && (b = W.b()) != -1) {
                        int i2 = b - na2Var.I0;
                        int i3 = na2Var.e0;
                        if (i2 != i3 - 1) {
                            qo9 N = vqdVar.N(b + 1);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof vx8) {
                                    ((vx8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < na2Var.b0) {
                            na2Var.c0();
                        } else {
                            na2Var.d.j(ka2Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                px8 px8Var = (px8) obj;
                sx8 sx8Var = ((qx8) obj2).d;
                if (i == 5) {
                    vqd vqdVar2 = sx8Var.c;
                    View I2 = vqdVar2.I(px8Var);
                    W = I2 != null ? vqdVar2.W(I2) : null;
                    if (W != null && (b2 = W.b()) != -1) {
                        int i4 = b2 - sx8Var.r0;
                        int i5 = sx8Var.H;
                        if (i4 != i5 - 1) {
                            qo9 N2 = sx8Var.c.N(b2 + 1);
                            if (N2 != null) {
                                View view2 = N2.a;
                                if (view2 instanceof vx8) {
                                    ((vx8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < sx8Var.n) {
                            sx8Var.p0();
                        } else {
                            an.x1(px8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

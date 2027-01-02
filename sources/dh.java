// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        z89 W;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                bf bfVar = (bf) obj2;
                bh bhVar = (bh) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && bfVar.isShowing()) {
                    bhVar.r(bfVar, 0);
                    break;
                }
                break;
            case 1:
                zj1 zj1Var = (zj1) obj2;
                tza tzaVar = (tza) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    hj1 hj1Var = new hj1(zj1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = hj1Var;
                    zj1Var.J0.setLoading(true);
                    twoStepVerificationActivity.F0(new ij1(zj1Var, tzaVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                q62 q62Var = (q62) obj;
                s62 s62Var = (s62) ((st) obj2).e;
                tve tveVar = s62Var.O;
                if (i == 5) {
                    View I = tveVar.I(q62Var);
                    W = I != null ? tveVar.W(I) : null;
                    if (W != null && (b = W.b()) != -1) {
                        int i2 = b - s62Var.I0;
                        int i3 = s62Var.e0;
                        if (i2 != i3 - 1) {
                            z89 N = tveVar.N(b + 1);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof jk8) {
                                    ((jk8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < s62Var.b0) {
                            s62Var.c0();
                        } else {
                            s62Var.d.j(q62Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                ek8 ek8Var = (ek8) obj;
                gk8 gk8Var = (gk8) ((st) obj2).e;
                if (i == 5) {
                    tve tveVar2 = gk8Var.c;
                    View I2 = tveVar2.I(ek8Var);
                    W = I2 != null ? tveVar2.W(I2) : null;
                    if (W != null && (b2 = W.b()) != -1) {
                        int i4 = b2 - gk8Var.r0;
                        int i5 = gk8Var.H;
                        if (i4 != i5 - 1) {
                            z89 N2 = gk8Var.c.N(b2 + 1);
                            if (N2 != null) {
                                View view2 = N2.a;
                                if (view2 instanceof jk8) {
                                    ((jk8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < gk8Var.n) {
                            gk8Var.n0();
                        } else {
                            pm.x1(ek8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

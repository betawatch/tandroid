// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bh(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        rc9 W;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                bf bfVar = (bf) obj2;
                zg zgVar = (zg) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && bfVar.isShowing()) {
                    zgVar.q(bfVar, 0);
                    break;
                }
                break;
            case 1:
                gk1 gk1Var = (gk1) obj2;
                t4b t4bVar = (t4b) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    oj1 oj1Var = new oj1(gk1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = oj1Var;
                    gk1Var.J0.setLoading(true);
                    twoStepVerificationActivity.E0(new pj1(gk1Var, t4bVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                g72 g72Var = (g72) obj;
                i72 i72Var = (i72) ((st) obj2).e;
                pve pveVar = i72Var.O;
                if (i == 5) {
                    View I = pveVar.I(g72Var);
                    W = I != null ? pveVar.W(I) : null;
                    if (W != null && (b = W.b()) != -1) {
                        int i2 = b - i72Var.I0;
                        int i3 = i72Var.e0;
                        if (i2 != i3 - 1) {
                            rc9 N = pveVar.N(b + 1);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof in8) {
                                    ((in8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < i72Var.b0) {
                            i72Var.c0();
                        } else {
                            i72Var.d.j(g72Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                dn8 dn8Var = (dn8) obj;
                fn8 fn8Var = (fn8) ((st) obj2).e;
                if (i == 5) {
                    pve pveVar2 = fn8Var.c;
                    View I2 = pveVar2.I(dn8Var);
                    W = I2 != null ? pveVar2.W(I2) : null;
                    if (W != null && (b2 = W.b()) != -1) {
                        int i4 = b2 - fn8Var.r0;
                        int i5 = fn8Var.H;
                        if (i4 != i5 - 1) {
                            rc9 N2 = fn8Var.c.N(b2 + 1);
                            if (N2 != null) {
                                View view2 = N2.a;
                                if (view2 instanceof in8) {
                                    ((in8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < fn8Var.n) {
                            fn8Var.o0();
                        } else {
                            pm.x1(dn8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

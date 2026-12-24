// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        vp9 W;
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
                pm1 pm1Var = (pm1) obj2;
                llb llbVar = (llb) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    wl1 wl1Var = new wl1(pm1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = wl1Var;
                    pm1Var.J0.setLoading(true);
                    twoStepVerificationActivity.F0(new xl1(pm1Var, llbVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                sa2 sa2Var = (sa2) obj;
                va2 va2Var = (va2) ((ta2) obj2).e;
                b9c b9cVar = va2Var.O;
                if (i == 5) {
                    View I = b9cVar.I(sa2Var);
                    W = I != null ? b9cVar.W(I) : null;
                    if (W != null && (b = W.b()) != -1) {
                        int i2 = b - va2Var.I0;
                        int i3 = va2Var.e0;
                        if (i2 != i3 - 1) {
                            vp9 N = b9cVar.N(b + 1);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof az8) {
                                    ((az8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < va2Var.b0) {
                            va2Var.c0();
                        } else {
                            va2Var.d.j(sa2Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                uy8 uy8Var = (uy8) obj;
                xy8 xy8Var = ((vy8) obj2).d;
                if (i == 5) {
                    b9c b9cVar2 = xy8Var.c;
                    View I2 = b9cVar2.I(uy8Var);
                    W = I2 != null ? b9cVar2.W(I2) : null;
                    if (W != null && (b2 = W.b()) != -1) {
                        int i4 = b2 - xy8Var.r0;
                        int i5 = xy8Var.H;
                        if (i4 != i5 - 1) {
                            vp9 N2 = xy8Var.c.N(b2 + 1);
                            if (N2 != null) {
                                View view2 = N2.a;
                                if (view2 instanceof az8) {
                                    ((az8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < xy8Var.n) {
                            xy8Var.o0();
                        } else {
                            cn.x1(uy8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

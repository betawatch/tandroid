// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        cj9 W;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                de deVar = (de) obj2;
                ag agVar = (ag) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && deVar.isShowing()) {
                    agVar.u(deVar, 0);
                    break;
                }
                break;
            case 1:
                sk1 sk1Var = (sk1) obj2;
                pdb pdbVar = (pdb) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    yj1 yj1Var = new yj1(sk1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.Z = (byte) 1;
                    twoStepVerificationActivity.b0 = yj1Var;
                    sk1Var.G0.setLoading(true);
                    twoStepVerificationActivity.y0(new zj1(sk1Var, pdbVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                n82 n82Var = (n82) obj;
                q82 q82Var = (q82) ((o82) obj2).e;
                f1c f1cVar = q82Var.L;
                if (i == 5) {
                    View I = f1cVar.I(n82Var);
                    W = I != null ? f1cVar.W(I) : null;
                    if (W != null && (b = W.b()) != -1) {
                        int i2 = b - q82Var.F0;
                        int i3 = q82Var.b0;
                        if (i2 != i3 - 1) {
                            cj9 N = f1cVar.N(b + 1);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof ms8) {
                                    ((ms8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < q82Var.V) {
                            q82Var.c0();
                        } else {
                            q82Var.d.j(n82Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                gs8 gs8Var = (gs8) obj;
                js8 js8Var = ((hs8) obj2).d;
                if (i == 5) {
                    f1c f1cVar2 = js8Var.c;
                    View I2 = f1cVar2.I(gs8Var);
                    W = I2 != null ? f1cVar2.W(I2) : null;
                    if (W != null && (b2 = W.b()) != -1) {
                        int i4 = b2 - js8Var.o0;
                        int i5 = js8Var.E;
                        if (i4 != i5 - 1) {
                            cj9 N2 = js8Var.c.N(b2 + 1);
                            if (N2 != null) {
                                View view2 = N2.a;
                                if (view2 instanceof ms8) {
                                    ((ms8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < js8Var.n) {
                            js8Var.h0();
                        } else {
                            bm.x1(gs8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

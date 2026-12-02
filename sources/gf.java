// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        zc9 U;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                hd hdVar = (hd) obj2;
                ef efVar = (ef) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && hdVar.isShowing()) {
                    efVar.r(hdVar, 0);
                    break;
                }
                break;
            case 1:
                wj1 wj1Var = (wj1) obj2;
                w6b w6bVar = (w6b) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    dj1 dj1Var = new dj1(wj1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = dj1Var;
                    wj1Var.G0.setLoading(true);
                    twoStepVerificationActivity.x0(new ej1(wj1Var, w6bVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                z72 z72Var = (z72) obj;
                b82 b82Var = (b82) ((c30) obj2).e;
                utb utbVar = b82Var.L;
                if (i == 5) {
                    View G = utbVar.G(z72Var);
                    U = G != null ? utbVar.U(G) : null;
                    if (U != null && (b = U.b()) != -1) {
                        int i2 = b - b82Var.F0;
                        int i3 = b82Var.b0;
                        if (i2 != i3 - 1) {
                            zc9 L = utbVar.L(b + 1);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof pm8) {
                                    ((pm8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < b82Var.V) {
                            b82Var.c0();
                        } else {
                            b82Var.d.j(z72Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                jm8 jm8Var = (jm8) obj;
                mm8 mm8Var = ((km8) obj2).d;
                if (i == 5) {
                    utb utbVar2 = mm8Var.c;
                    View G2 = utbVar2.G(jm8Var);
                    U = G2 != null ? utbVar2.U(G2) : null;
                    if (U != null && (b2 = U.b()) != -1) {
                        int i4 = b2 - mm8Var.o0;
                        int i5 = mm8Var.E;
                        if (i4 != i5 - 1) {
                            zc9 L2 = mm8Var.c.L(b2 + 1);
                            if (L2 != null) {
                                View view2 = L2.a;
                                if (view2 instanceof pm8) {
                                    ((pm8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < mm8Var.n) {
                            mm8Var.h0();
                        } else {
                            gl.u1(jm8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

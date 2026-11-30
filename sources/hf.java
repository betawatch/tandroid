// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        ub9 U;
        int b;
        int b2;
        byte b3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 1;
        switch (b3) {
            case 0:
                id idVar = (id) obj2;
                ff ffVar = (ff) obj;
                if ((i == 6 || keyEvent.getKeyCode() == 66) && idVar.isShowing()) {
                    ffVar.u(idVar, 0);
                    break;
                }
                break;
            case 1:
                kj1 kj1Var = (kj1) obj2;
                q5b q5bVar = (q5b) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    ri1 ri1Var = new ri1(kj1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = ri1Var;
                    kj1Var.G0.setLoading(true);
                    twoStepVerificationActivity.w0(new si1(kj1Var, q5bVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                f72 f72Var = (f72) obj;
                h72 h72Var = (h72) ((s20) obj2).e;
                nsb nsbVar = h72Var.s;
                if (i == 5) {
                    View G = nsbVar.G(f72Var);
                    U = G != null ? nsbVar.U(G) : null;
                    if (U != null && (b = U.b()) != -1) {
                        int i2 = b - h72Var.u0;
                        int i3 = h72Var.N;
                        if (i2 != i3 - 1) {
                            ub9 L = nsbVar.L(b + 1);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof kl8) {
                                    ((kl8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < h72Var.K) {
                            h72Var.O();
                        } else {
                            hl.u1(f72Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                el8 el8Var = (el8) obj;
                hl8 hl8Var = ((fl8) obj2).d;
                if (i == 5) {
                    nsb nsbVar2 = hl8Var.c;
                    View G2 = nsbVar2.G(el8Var);
                    U = G2 != null ? nsbVar2.U(G2) : null;
                    if (U != null && (b2 = U.b()) != -1) {
                        int i4 = b2 - hl8Var.o0;
                        int i5 = hl8Var.E;
                        if (i4 != i5 - 1) {
                            ub9 L2 = hl8Var.c.L(b2 + 1);
                            if (L2 != null) {
                                View view2 = L2.a;
                                if (view2 instanceof kl8) {
                                    ((kl8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < hl8Var.n) {
                            hl8Var.g0();
                        } else {
                            hl.u1(el8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        na9 U;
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
                    efVar.w(hdVar, 0);
                    break;
                }
                break;
            case 1:
                kj1 kj1Var = (kj1) obj2;
                k4b k4bVar = (k4b) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    ri1 ri1Var = new ri1(kj1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = ri1Var;
                    kj1Var.G0.setLoading(true);
                    twoStepVerificationActivity.w0(new si1(kj1Var, k4bVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                e72 e72Var = (e72) obj;
                g72 g72Var = (g72) ((s20) obj2).e;
                frb frbVar = g72Var.s;
                if (i == 5) {
                    View G = frbVar.G(e72Var);
                    U = G != null ? frbVar.U(G) : null;
                    if (U != null && (b = U.b()) != -1) {
                        int i2 = b - g72Var.u0;
                        int i3 = g72Var.N;
                        if (i2 != i3 - 1) {
                            na9 L = frbVar.L(b + 1);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof bk8) {
                                    ((bk8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < g72Var.K) {
                            g72Var.O();
                        } else {
                            gl.u1(e72Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                vj8 vj8Var = (vj8) obj;
                yj8 yj8Var = ((wj8) obj2).d;
                if (i == 5) {
                    frb frbVar2 = yj8Var.c;
                    View G2 = frbVar2.G(vj8Var);
                    U = G2 != null ? frbVar2.U(G2) : null;
                    if (U != null && (b2 = U.b()) != -1) {
                        int i4 = b2 - yj8Var.o0;
                        int i5 = yj8Var.E;
                        if (i4 != i5 - 1) {
                            na9 L2 = yj8Var.c.L(b2 + 1);
                            if (L2 != null) {
                                View view2 = L2.a;
                                if (view2 instanceof bk8) {
                                    ((bk8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < yj8Var.n) {
                            yj8Var.f0();
                        } else {
                            gl.u1(vj8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

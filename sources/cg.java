// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        ig9 U;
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
                    agVar.m(deVar, 0);
                    break;
                }
                break;
            case 1:
                vk1 vk1Var = (vk1) obj2;
                hab habVar = (hab) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    bk1 bk1Var = new bk1(vk1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = bk1Var;
                    vk1Var.G0.setLoading(true);
                    twoStepVerificationActivity.x0(new ck1(vk1Var, habVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                v82 v82Var = (v82) obj;
                x82 x82Var = (x82) ((a40) obj2).e;
                dxb dxbVar = x82Var.L;
                if (i == 5) {
                    View G = dxbVar.G(v82Var);
                    U = G != null ? dxbVar.U(G) : null;
                    if (U != null && (b = U.b()) != -1) {
                        int i2 = b - x82Var.F0;
                        int i3 = x82Var.b0;
                        if (i2 != i3 - 1) {
                            ig9 L = dxbVar.L(b + 1);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof aq8) {
                                    ((aq8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < x82Var.V) {
                            x82Var.c0();
                        } else {
                            x82Var.d.j(v82Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                up8 up8Var = (up8) obj;
                xp8 xp8Var = ((vp8) obj2).d;
                if (i == 5) {
                    dxb dxbVar2 = xp8Var.c;
                    View G2 = dxbVar2.G(up8Var);
                    U = G2 != null ? dxbVar2.U(G2) : null;
                    if (U != null && (b2 = U.b()) != -1) {
                        int i4 = b2 - xp8Var.o0;
                        int i5 = xp8Var.E;
                        if (i4 != i5 - 1) {
                            ig9 L2 = xp8Var.c.L(b2 + 1);
                            if (L2 != null) {
                                View view2 = L2.a;
                                if (view2 instanceof aq8) {
                                    ((aq8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < xp8Var.n) {
                            xp8Var.h0();
                        } else {
                            bm.w1(up8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

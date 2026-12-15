// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        bh9 V;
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
                    agVar.o(deVar, 0);
                    break;
                }
                break;
            case 1:
                vk1 vk1Var = (vk1) obj2;
                pbb pbbVar = (pbb) obj;
                if (i == 5) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    bk1 bk1Var = new bk1(vk1Var, twoStepVerificationActivity, b4);
                    twoStepVerificationActivity.Z = (byte) 1;
                    twoStepVerificationActivity.b0 = bk1Var;
                    vk1Var.G0.setLoading(true);
                    twoStepVerificationActivity.y0(new ck1(vk1Var, pbbVar, twoStepVerificationActivity, b4));
                    break;
                }
                break;
            case 2:
                s82 s82Var = (s82) obj;
                v82 v82Var = (v82) ((t82) obj2).e;
                lyb lybVar = v82Var.L;
                if (i == 5) {
                    View H = lybVar.H(s82Var);
                    V = H != null ? lybVar.V(H) : null;
                    if (V != null && (b = V.b()) != -1) {
                        int i2 = b - v82Var.F0;
                        int i3 = v82Var.b0;
                        if (i2 != i3 - 1) {
                            bh9 M = lybVar.M(b + 1);
                            if (M != null) {
                                View view = M.a;
                                if (view instanceof qq8) {
                                    ((qq8) view).getTextView().requestFocus();
                                }
                            }
                        } else if (i3 < v82Var.V) {
                            v82Var.d0();
                        } else {
                            v82Var.d.j(s82Var.getTextView());
                        }
                    }
                    break;
                }
                break;
            default:
                kq8 kq8Var = (kq8) obj;
                nq8 nq8Var = ((lq8) obj2).d;
                if (i == 5) {
                    lyb lybVar2 = nq8Var.c;
                    View H2 = lybVar2.H(kq8Var);
                    V = H2 != null ? lybVar2.V(H2) : null;
                    if (V != null && (b2 = V.b()) != -1) {
                        int i4 = b2 - nq8Var.o0;
                        int i5 = nq8Var.E;
                        if (i4 != i5 - 1) {
                            bh9 M2 = nq8Var.c.M(b2 + 1);
                            if (M2 != null) {
                                View view2 = M2.a;
                                if (view2 instanceof qq8) {
                                    ((qq8) view2).getTextView().requestFocus();
                                }
                            }
                        } else if (i5 < nq8Var.n) {
                            nq8Var.i0();
                        } else {
                            bm.w1(kq8Var.getTextView());
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}

// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.h0;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t6 implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        bva bvaVar;
        yd2 yd2Var;
        bva bvaVar2;
        uo9 uo9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(t7Var.e);
                    p7 p7Var = t7Var.I;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                        break;
                    }
                }
                break;
            case 1:
                yf7 yf7Var = (yf7) obj;
                if (i != 6) {
                    break;
                } else {
                    yf7Var.run();
                    break;
                }
            case 2:
                ju0 ju0Var = (ju0) obj;
                if (i != 5) {
                    break;
                } else {
                    ju0Var.A0();
                    break;
                }
            case 3:
                vf1 vf1Var = (vf1) obj;
                if (i != 5) {
                    break;
                } else {
                    vf1Var.b.d.requestFocus();
                    ww3 ww3Var = vf1Var.b.d;
                    ww3Var.setSelection(ww3Var.length());
                    break;
                }
            case 4:
                cg1 cg1Var = (cg1) obj;
                if (i == 6 && (bvaVar = cg1Var.c.a) != null) {
                    bvaVar.performClick();
                    break;
                } else {
                    break;
                }
                break;
            case 5:
                gw1 gw1Var = (gw1) obj;
                if (i == 6) {
                    op8 op8Var = gw1Var.Nd;
                    if (op8Var != null && (yd2Var = op8Var.n) != null) {
                        gw1Var.Ha(yd2Var);
                        break;
                    }
                } else {
                    gw1Var.getClass();
                }
                break;
            case 6:
                u52 u52Var = (u52) obj;
                if (i == 6) {
                    o61 o61Var = u52Var.A0;
                    if (o61Var.e0) {
                        o61Var.performClick();
                        break;
                    }
                }
                break;
            case 7:
                fb2 fb2Var = (fb2) obj;
                if (i == 6 && (bvaVar2 = fb2Var.a) != null) {
                    bvaVar2.performClick();
                    break;
                } else {
                    break;
                }
            case 8:
                wi2 wi2Var = (wi2) obj;
                pi2 pi2Var = wi2Var.G;
                if (i != 6) {
                    break;
                } else {
                    wi2Var.y = false;
                    bm.r(pi2Var);
                    if (TextUtils.isEmpty(wi2Var.f.getText())) {
                        wi2Var.E = null;
                        wi2Var.d.b();
                        wi2Var.c.h3.O(true);
                    } else {
                        bm.f3(pi2Var);
                    }
                    wi2Var.h0();
                    break;
                }
            case 9:
                lm2 lm2Var = (lm2) obj;
                if (i != 5) {
                    break;
                } else {
                    lm2Var.a();
                    break;
                }
            case 10:
                ww3 ww3Var2 = ((xw3) obj).d;
                if (i != 5) {
                    break;
                } else {
                    ww3Var2.requestFocus();
                    ww3Var2.setSelection(ww3Var2.length());
                    break;
                }
            case 11:
                i33 i33Var = (i33) obj;
                if (i != 6) {
                    break;
                } else {
                    i33Var.run();
                    break;
                }
            case 12:
                g15 g15Var = (g15) obj;
                if (i == 3) {
                    g15Var.y = textView.getText().toString();
                    g15Var.f();
                    g15Var.i(g15Var.y);
                    bm.w1(textView);
                    g15Var.g();
                    break;
                } else {
                    break;
                }
            case 13:
                zi5 zi5Var = (zi5) obj;
                if (i != 6 || !zi5Var.t0()) {
                    break;
                }
                break;
            case 14:
                dm6 dm6Var = (dm6) obj;
                if (i != 5) {
                    break;
                } else {
                    dm6Var.h(null);
                    break;
                }
            case 15:
                km6 km6Var = (km6) obj;
                if (i != 5) {
                    break;
                } else {
                    km6Var.h(null);
                    break;
                }
            case 16:
                ym6 ym6Var = (ym6) obj;
                if (i != 5) {
                    break;
                } else {
                    ym6Var.h(null);
                    break;
                }
            case 17:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                boolean z = passcodeActivity.F;
                if (!z) {
                    passcodeActivity.w0();
                    break;
                } else if (!z) {
                    break;
                } else {
                    passcodeActivity.v0();
                    break;
                }
            case 18:
                q78 q78Var = (q78) obj;
                if (i != 6) {
                    break;
                } else {
                    q78Var.n(false);
                    break;
                }
            case 19:
                k98 k98Var = (k98) obj;
                if (i != 5) {
                    break;
                } else {
                    k98Var.h(null);
                    break;
                }
            case 20:
                q69 q69Var = (q69) obj;
                if (i != 5) {
                    if (i != 6) {
                        break;
                    } else {
                        q69Var.finishFragment();
                        break;
                    }
                } else {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = q69Var.a;
                    if (intValue < editTextBoldCursorArr.length) {
                        editTextBoldCursorArr[intValue].requestFocus();
                        break;
                    }
                }
                break;
            case 21:
                rj rjVar = (rj) obj;
                if (i != 6) {
                    break;
                } else {
                    rjVar.h1.a.callOnClick();
                    break;
                }
            case 22:
                vo9 vo9Var = (vo9) obj;
                if (i == 5 && (uo9Var = vo9Var.f2) != null && !vo9Var.o2) {
                    if (!vo9Var.l2) {
                        uo9Var.F1(vo9Var);
                        break;
                    } else {
                        vo9Var.N();
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 23:
                gu0 gu0Var = ((w4a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gu0Var.m();
                    bm.w1(gu0Var);
                    break;
                }
                break;
            case 24:
                xaa xaaVar = (xaa) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(xaaVar.T1);
                    break;
                }
                break;
            case 25:
                qna qnaVar = (qna) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(qnaVar.p2.r);
                    break;
                }
                break;
            case 26:
                ((yua) obj).Q(i, keyEvent);
                break;
            case 27:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(h0Var.b);
                    break;
                }
                break;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != 5 && i != 6) {
                    break;
                } else {
                    twoStepVerificationActivity.z0();
                    break;
                }
            default:
                mhc mhcVar = (mhc) obj;
                if (i != 5 && i != 6) {
                    break;
                } else {
                    mhcVar.D0();
                    break;
                }
        }
        return true;
    }
}

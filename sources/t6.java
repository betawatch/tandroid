// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.h0;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        eva evaVar;
        yd2 yd2Var;
        eva evaVar2;
        xo9 xo9Var;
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
                bg7 bg7Var = (bg7) obj;
                if (i != 6) {
                    break;
                } else {
                    bg7Var.run();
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
                    yw3 yw3Var = vf1Var.b.d;
                    yw3Var.setSelection(yw3Var.length());
                    break;
                }
            case 4:
                cg1 cg1Var = (cg1) obj;
                if (i == 6 && (evaVar = cg1Var.c.a) != null) {
                    evaVar.performClick();
                    break;
                } else {
                    break;
                }
                break;
            case 5:
                gw1 gw1Var = (gw1) obj;
                if (i == 6) {
                    rp8 rp8Var = gw1Var.Nd;
                    if (rp8Var != null && (yd2Var = rp8Var.n) != null) {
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
                if (i == 6 && (evaVar2 = fb2Var.a) != null) {
                    evaVar2.performClick();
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
                yw3 yw3Var2 = ((zw3) obj).d;
                if (i != 5) {
                    break;
                } else {
                    yw3Var2.requestFocus();
                    yw3Var2.setSelection(yw3Var2.length());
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
                i15 i15Var = (i15) obj;
                if (i == 3) {
                    i15Var.y = textView.getText().toString();
                    i15Var.f();
                    i15Var.i(i15Var.y);
                    bm.w1(textView);
                    i15Var.g();
                    break;
                } else {
                    break;
                }
            case 13:
                bj5 bj5Var = (bj5) obj;
                if (i != 6 || !bj5Var.t0()) {
                    break;
                }
                break;
            case 14:
                fm6 fm6Var = (fm6) obj;
                if (i != 5) {
                    break;
                } else {
                    fm6Var.h(null);
                    break;
                }
            case 15:
                mm6 mm6Var = (mm6) obj;
                if (i != 5) {
                    break;
                } else {
                    mm6Var.h(null);
                    break;
                }
            case 16:
                an6 an6Var = (an6) obj;
                if (i != 5) {
                    break;
                } else {
                    an6Var.h(null);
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
                t78 t78Var = (t78) obj;
                if (i != 6) {
                    break;
                } else {
                    t78Var.n(false);
                    break;
                }
            case 19:
                n98 n98Var = (n98) obj;
                if (i != 5) {
                    break;
                } else {
                    n98Var.h(null);
                    break;
                }
            case 20:
                t69 t69Var = (t69) obj;
                if (i != 5) {
                    if (i != 6) {
                        break;
                    } else {
                        t69Var.finishFragment();
                        break;
                    }
                } else {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = t69Var.a;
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
                yo9 yo9Var = (yo9) obj;
                if (i == 5 && (xo9Var = yo9Var.f2) != null && !yo9Var.o2) {
                    if (!yo9Var.l2) {
                        xo9Var.F1(yo9Var);
                        break;
                    } else {
                        yo9Var.N();
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 23:
                gu0 gu0Var = ((z4a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gu0Var.m();
                    bm.w1(gu0Var);
                    break;
                }
                break;
            case 24:
                aba abaVar = (aba) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(abaVar.T1);
                    break;
                }
                break;
            case 25:
                tna tnaVar = (tna) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(tnaVar.p2.r);
                    break;
                }
                break;
            case 26:
                ((bva) obj).Q(i, keyEvent);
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
                thc thcVar = (thc) obj;
                if (i != 5 && i != 6) {
                    break;
                } else {
                    thcVar.D0();
                    break;
                }
        }
        return true;
    }
}

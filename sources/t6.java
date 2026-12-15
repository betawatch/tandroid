// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.h0;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        fva fvaVar;
        yd2 yd2Var;
        fva fvaVar2;
        yo9 yo9Var;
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
                cg7 cg7Var = (cg7) obj;
                if (i != 6) {
                    break;
                } else {
                    cg7Var.run();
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
                    zw3 zw3Var = vf1Var.b.d;
                    zw3Var.setSelection(zw3Var.length());
                    break;
                }
            case 4:
                cg1 cg1Var = (cg1) obj;
                if (i == 6 && (fvaVar = cg1Var.c.a) != null) {
                    fvaVar.performClick();
                    break;
                } else {
                    break;
                }
                break;
            case 5:
                gw1 gw1Var = (gw1) obj;
                if (i == 6) {
                    sp8 sp8Var = gw1Var.Nd;
                    if (sp8Var != null && (yd2Var = sp8Var.n) != null) {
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
                if (i == 6 && (fvaVar2 = fb2Var.a) != null) {
                    fvaVar2.performClick();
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
                zw3 zw3Var2 = ((ax3) obj).d;
                if (i != 5) {
                    break;
                } else {
                    zw3Var2.requestFocus();
                    zw3Var2.setSelection(zw3Var2.length());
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
                j15 j15Var = (j15) obj;
                if (i == 3) {
                    j15Var.y = textView.getText().toString();
                    j15Var.f();
                    j15Var.i(j15Var.y);
                    bm.w1(textView);
                    j15Var.g();
                    break;
                } else {
                    break;
                }
            case 13:
                cj5 cj5Var = (cj5) obj;
                if (i != 6 || !cj5Var.t0()) {
                    break;
                }
                break;
            case 14:
                gm6 gm6Var = (gm6) obj;
                if (i != 5) {
                    break;
                } else {
                    gm6Var.h(null);
                    break;
                }
            case 15:
                nm6 nm6Var = (nm6) obj;
                if (i != 5) {
                    break;
                } else {
                    nm6Var.h(null);
                    break;
                }
            case 16:
                bn6 bn6Var = (bn6) obj;
                if (i != 5) {
                    break;
                } else {
                    bn6Var.h(null);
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
                u78 u78Var = (u78) obj;
                if (i != 6) {
                    break;
                } else {
                    u78Var.n(false);
                    break;
                }
            case 19:
                o98 o98Var = (o98) obj;
                if (i != 5) {
                    break;
                } else {
                    o98Var.h(null);
                    break;
                }
            case 20:
                u69 u69Var = (u69) obj;
                if (i != 5) {
                    if (i != 6) {
                        break;
                    } else {
                        u69Var.finishFragment();
                        break;
                    }
                } else {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = u69Var.a;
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
                zo9 zo9Var = (zo9) obj;
                if (i == 5 && (yo9Var = zo9Var.f2) != null && !zo9Var.o2) {
                    if (!zo9Var.l2) {
                        yo9Var.F1(zo9Var);
                        break;
                    } else {
                        zo9Var.N();
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 23:
                gu0 gu0Var = ((a5a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gu0Var.m();
                    bm.w1(gu0Var);
                    break;
                }
                break;
            case 24:
                bba bbaVar = (bba) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(bbaVar.T1);
                    break;
                }
                break;
            case 25:
                una unaVar = (una) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(unaVar.p2.r);
                    break;
                }
                break;
            case 26:
                ((cva) obj).Q(i, keyEvent);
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
                vhc vhcVar = (vhc) obj;
                if (i != 5 && i != 6) {
                    break;
                } else {
                    vhcVar.D0();
                    break;
                }
        }
        return true;
    }
}

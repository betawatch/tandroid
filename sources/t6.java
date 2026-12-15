// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.h0;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        hva hvaVar;
        yd2 yd2Var;
        hva hvaVar2;
        ap9 ap9Var;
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
                eg7 eg7Var = (eg7) obj;
                if (i != 6) {
                    break;
                } else {
                    eg7Var.run();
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
                if (i == 6 && (hvaVar = cg1Var.c.a) != null) {
                    hvaVar.performClick();
                    break;
                } else {
                    break;
                }
                break;
            case 5:
                gw1 gw1Var = (gw1) obj;
                if (i == 6) {
                    up8 up8Var = gw1Var.Nd;
                    if (up8Var != null && (yd2Var = up8Var.n) != null) {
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
                if (i == 6 && (hvaVar2 = fb2Var.a) != null) {
                    hvaVar2.performClick();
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
                l15 l15Var = (l15) obj;
                if (i == 3) {
                    l15Var.y = textView.getText().toString();
                    l15Var.f();
                    l15Var.i(l15Var.y);
                    bm.w1(textView);
                    l15Var.g();
                    break;
                } else {
                    break;
                }
            case 13:
                ej5 ej5Var = (ej5) obj;
                if (i != 6 || !ej5Var.t0()) {
                    break;
                }
                break;
            case 14:
                im6 im6Var = (im6) obj;
                if (i != 5) {
                    break;
                } else {
                    im6Var.h(null);
                    break;
                }
            case 15:
                pm6 pm6Var = (pm6) obj;
                if (i != 5) {
                    break;
                } else {
                    pm6Var.h(null);
                    break;
                }
            case 16:
                dn6 dn6Var = (dn6) obj;
                if (i != 5) {
                    break;
                } else {
                    dn6Var.h(null);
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
                w78 w78Var = (w78) obj;
                if (i != 6) {
                    break;
                } else {
                    w78Var.n(false);
                    break;
                }
            case 19:
                q98 q98Var = (q98) obj;
                if (i != 5) {
                    break;
                } else {
                    q98Var.h(null);
                    break;
                }
            case 20:
                w69 w69Var = (w69) obj;
                if (i != 5) {
                    if (i != 6) {
                        break;
                    } else {
                        w69Var.finishFragment();
                        break;
                    }
                } else {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = w69Var.a;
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
                bp9 bp9Var = (bp9) obj;
                if (i == 5 && (ap9Var = bp9Var.f2) != null && !bp9Var.o2) {
                    if (!bp9Var.l2) {
                        ap9Var.F1(bp9Var);
                        break;
                    } else {
                        bp9Var.N();
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 23:
                gu0 gu0Var = ((c5a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gu0Var.m();
                    bm.w1(gu0Var);
                    break;
                }
                break;
            case 24:
                dba dbaVar = (dba) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(dbaVar.T1);
                    break;
                }
                break;
            case 25:
                wna wnaVar = (wna) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(wnaVar.p2.r);
                    break;
                }
                break;
            case 26:
                ((eva) obj).Q(i, keyEvent);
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
                xhc xhcVar = (xhc) obj;
                if (i != 5 && i != 6) {
                    break;
                } else {
                    xhcVar.D0();
                    break;
                }
        }
        return true;
    }
}

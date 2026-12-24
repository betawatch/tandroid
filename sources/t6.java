// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.h0;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        gxa gxaVar;
        yd2 yd2Var;
        gxa gxaVar2;
        vq9 vq9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.x1(t7Var.e);
                    p7 p7Var = t7Var.I;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                        break;
                    }
                }
                break;
            case 1:
                og7 og7Var = (og7) obj;
                if (i != 6) {
                    break;
                } else {
                    og7Var.run();
                    break;
                }
            case 2:
                fu0 fu0Var = (fu0) obj;
                if (i != 5) {
                    break;
                } else {
                    fu0Var.A0();
                    break;
                }
            case 3:
                sf1 sf1Var = (sf1) obj;
                if (i != 5) {
                    break;
                } else {
                    sf1Var.b.d.requestFocus();
                    ax3 ax3Var = sf1Var.b.d;
                    ax3Var.setSelection(ax3Var.length());
                    break;
                }
            case 4:
                zf1 zf1Var = (zf1) obj;
                if (i == 6 && (gxaVar = zf1Var.c.a) != null) {
                    gxaVar.performClick();
                    break;
                } else {
                    break;
                }
                break;
            case 5:
                zv1 zv1Var = (zv1) obj;
                if (i == 6) {
                    kr8 kr8Var = zv1Var.Qd;
                    if (kr8Var != null && (yd2Var = kr8Var.n) != null) {
                        zv1Var.Ja(yd2Var);
                        break;
                    }
                } else {
                    zv1Var.getClass();
                }
                break;
            case 6:
                o52 o52Var = (o52) obj;
                if (i == 6) {
                    l61 l61Var = o52Var.A0;
                    if (l61Var.e0) {
                        l61Var.performClick();
                        break;
                    }
                }
                break;
            case 7:
                eb2 eb2Var = (eb2) obj;
                if (i == 6 && (gxaVar2 = eb2Var.a) != null) {
                    gxaVar2.performClick();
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
                        wi2Var.c.g3.O(true);
                    } else {
                        bm.g3(pi2Var);
                    }
                    wi2Var.g0();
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
                ax3 ax3Var2 = ((bx3) obj).d;
                if (i != 5) {
                    break;
                } else {
                    ax3Var2.requestFocus();
                    ax3Var2.setSelection(ax3Var2.length());
                    break;
                }
            case 11:
                f33 f33Var = (f33) obj;
                if (i != 6) {
                    break;
                } else {
                    f33Var.run();
                    break;
                }
            case 12:
                s15 s15Var = (s15) obj;
                if (i == 3) {
                    s15Var.y = textView.getText().toString();
                    s15Var.f();
                    s15Var.i(s15Var.y);
                    bm.x1(textView);
                    s15Var.g();
                    break;
                } else {
                    break;
                }
            case 13:
                pj5 pj5Var = (pj5) obj;
                if (i != 6 || !pj5Var.t0()) {
                    break;
                }
                break;
            case 14:
                vm6 vm6Var = (vm6) obj;
                if (i != 5) {
                    break;
                } else {
                    vm6Var.h(null);
                    break;
                }
            case 15:
                cn6 cn6Var = (cn6) obj;
                if (i != 5) {
                    break;
                } else {
                    cn6Var.h(null);
                    break;
                }
            case 16:
                qn6 qn6Var = (qn6) obj;
                if (i != 5) {
                    break;
                } else {
                    qn6Var.h(null);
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
                n98 n98Var = (n98) obj;
                if (i != 6) {
                    break;
                } else {
                    n98Var.n(false);
                    break;
                }
            case 19:
                fb8 fb8Var = (fb8) obj;
                if (i != 5) {
                    break;
                } else {
                    fb8Var.h(null);
                    break;
                }
            case 20:
                q89 q89Var = (q89) obj;
                if (i != 5) {
                    if (i != 6) {
                        break;
                    } else {
                        q89Var.finishFragment();
                        break;
                    }
                } else {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = q89Var.a;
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
                wq9 wq9Var = (wq9) obj;
                if (i == 5 && (vq9Var = wq9Var.f2) != null && !wq9Var.o2) {
                    if (!wq9Var.l2) {
                        vq9Var.T1(wq9Var);
                        break;
                    } else {
                        wq9Var.N();
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 23:
                cu0 cu0Var = ((y6a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cu0Var.m();
                    bm.x1(cu0Var);
                    break;
                }
                break;
            case 24:
                yca ycaVar = (yca) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.x1(ycaVar.T1);
                    break;
                }
                break;
            case 25:
                tpa tpaVar = (tpa) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.x1(tpaVar.p2.r);
                    break;
                }
                break;
            case 26:
                ((dxa) obj).P(i, keyEvent);
                break;
            case 27:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.x1(h0Var.b);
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
                lkc lkcVar = (lkc) obj;
                if (i != 5 && i != 6) {
                    break;
                } else {
                    lkcVar.D0();
                    break;
                }
        }
        return true;
    }
}

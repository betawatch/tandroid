// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.i0;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        r3b r3bVar;
        vf2 vf2Var;
        r3b r3bVar2;
        iw9 iw9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    an.x1(t7Var.e);
                    p7 p7Var = t7Var.L;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                    }
                }
                return false;
            case 1:
                an.x1(((bd) obj).a);
                return true;
            case 2:
                ol7 ol7Var = (ol7) obj;
                if (i != 6) {
                    return false;
                }
                ol7Var.run();
                return true;
            case 3:
                rv0 rv0Var = (rv0) obj;
                if (i != 5) {
                    return false;
                }
                rv0Var.H0();
                return true;
            case 4:
                hh1 hh1Var = (hh1) obj;
                if (i != 5) {
                    return false;
                }
                hh1Var.b.d.requestFocus();
                o04 o04Var = hh1Var.b.d;
                o04Var.setSelection(o04Var.length());
                return true;
            case 5:
                nh1 nh1Var = (nh1) obj;
                if (i != 6 || (r3bVar = nh1Var.c.a) == null) {
                    return false;
                }
                r3bVar.performClick();
                return true;
            case 6:
                qx1 qx1Var = (qx1) obj;
                if (i == 6) {
                    tw8 tw8Var = qx1Var.Wd;
                    if (tw8Var != null && (vf2Var = tw8Var.n) != null) {
                        qx1Var.Va(vf2Var);
                        return true;
                    }
                } else {
                    qx1Var.getClass();
                }
                return false;
            case 7:
                l72 l72Var = (l72) obj;
                if (i == 6) {
                    y71 y71Var = l72Var.D0;
                    if (y71Var.h0) {
                        y71Var.performClick();
                        return true;
                    }
                }
                return false;
            case 8:
                bd2 bd2Var = (bd2) obj;
                if (i != 6 || (r3bVar2 = bd2Var.a) == null) {
                    return false;
                }
                r3bVar2.performClick();
                return true;
            case 9:
                tk2 tk2Var = (tk2) obj;
                mk2 mk2Var = tk2Var.J;
                if (i != 6) {
                    return false;
                }
                tk2Var.y = false;
                an.r(mk2Var);
                if (TextUtils.isEmpty(tk2Var.f.getText())) {
                    tk2Var.H = null;
                    tk2Var.d.b();
                    tk2Var.c.j3.O(true);
                } else {
                    an.h3(mk2Var);
                }
                tk2Var.o0();
                return true;
            case 10:
                io2 io2Var = (io2) obj;
                if (i != 5) {
                    return false;
                }
                io2Var.a();
                return true;
            case 11:
                o04 o04Var2 = ((p04) obj).d;
                if (i != 5) {
                    return false;
                }
                o04Var2.requestFocus();
                o04Var2.setSelection(o04Var2.length());
                return true;
            case 12:
                g53 g53Var = (g53) obj;
                if (i != 6) {
                    return false;
                }
                g53Var.run();
                return true;
            case 13:
                m65 m65Var = (m65) obj;
                if (i != 3) {
                    return false;
                }
                m65Var.y = textView.getText().toString();
                m65Var.f();
                m65Var.i(m65Var.y);
                an.x1(textView);
                m65Var.g();
                return true;
            case 14:
                return i == 6 && ((to5) obj).A0();
            case 15:
                ps6 ps6Var = (ps6) obj;
                if (i != 5) {
                    return false;
                }
                ps6Var.h(null);
                return true;
            case 16:
                ws6 ws6Var = (ws6) obj;
                if (i != 5) {
                    return false;
                }
                ws6Var.h(null);
                return true;
            case 17:
                kt6 kt6Var = (kt6) obj;
                if (i != 5) {
                    return false;
                }
                kt6Var.h(null);
                return true;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                boolean z = passcodeActivity.I;
                if (!z) {
                    passcodeActivity.D0();
                    return true;
                }
                if (!z) {
                    return false;
                }
                passcodeActivity.C0();
                return true;
            case 19:
                ve8 ve8Var = (ve8) obj;
                if (i != 6) {
                    return false;
                }
                ve8Var.n(false);
                return true;
            case 20:
                ng8 ng8Var = (ng8) obj;
                if (i != 5) {
                    return false;
                }
                ng8Var.h(null);
                return true;
            case 21:
                de9 de9Var = (de9) obj;
                if (i != 5) {
                    if (i != 6) {
                        return false;
                    }
                    de9Var.finishFragment();
                    return true;
                }
                int intValue = ((Integer) textView.getTag()).intValue() + 1;
                EditTextBoldCursor[] editTextBoldCursorArr = de9Var.a;
                if (intValue >= editTextBoldCursorArr.length) {
                    return true;
                }
                editTextBoldCursorArr[intValue].requestFocus();
                return true;
            case 22:
                rk rkVar = (rk) obj;
                if (i != 6) {
                    return false;
                }
                rkVar.k1.a.callOnClick();
                return true;
            case 23:
                jw9 jw9Var = (jw9) obj;
                if (i != 5 || (iw9Var = jw9Var.i2) == null || jw9Var.r2) {
                    return false;
                }
                if (jw9Var.o2) {
                    jw9Var.N();
                    return true;
                }
                iw9Var.H1(jw9Var);
                return true;
            case 24:
                ad adVar = ((bda) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    adVar.m();
                    an.x1(adVar);
                }
                return false;
            case 25:
                fja fjaVar = (fja) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    an.x1(fjaVar.W1);
                }
                return false;
            case 26:
                bwa bwaVar = (bwa) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    an.x1(bwaVar.s2.r);
                }
                return false;
            case 27:
                ((o3b) obj).R(i, keyEvent);
                return false;
            case 28:
                i0 i0Var = (i0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    an.x1(i0Var.b);
                }
                return false;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                twoStepVerificationActivity.G0();
                return true;
        }
    }
}

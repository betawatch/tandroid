// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.i0;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u6 implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        vja vjaVar;
        nb2 nb2Var;
        vja vjaVar2;
        jg9 jg9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pm.x1(t7Var.e);
                    p7 p7Var = t7Var.L;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                    }
                }
                return false;
            case 1:
                pm.x1(((zc) obj).a);
                return true;
            case 2:
                v97 v97Var = (v97) obj;
                if (i != 6) {
                    return false;
                }
                v97Var.run();
                return true;
            case 3:
                du0 du0Var = (du0) obj;
                if (i != 5) {
                    return false;
                }
                du0Var.H0();
                return true;
            case 4:
                ff1 ff1Var = (ff1) obj;
                if (i != 5) {
                    return false;
                }
                ff1Var.b.d.requestFocus();
                pu3 pu3Var = ff1Var.b.d;
                pu3Var.setSelection(pu3Var.length());
                return true;
            case 5:
                mf1 mf1Var = (mf1) obj;
                if (i != 6 || (vjaVar = mf1Var.c.a) == null) {
                    return false;
                }
                vjaVar.performClick();
                return true;
            case 6:
                ku1 ku1Var = (ku1) obj;
                if (i == 6) {
                    nj8 nj8Var = ku1Var.Wd;
                    if (nj8Var != null && (nb2Var = nj8Var.n) != null) {
                        ku1Var.Va(nb2Var);
                        return true;
                    }
                } else {
                    ku1Var.getClass();
                }
                return false;
            case 7:
                w32 w32Var = (w32) obj;
                if (i == 6) {
                    e61 e61Var = w32Var.D0;
                    if (e61Var.h0) {
                        e61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 8:
                b92 b92Var = (b92) obj;
                if (i != 6 || (vjaVar2 = b92Var.a) == null) {
                    return false;
                }
                vjaVar2.performClick();
                return true;
            case 9:
                ag2 ag2Var = (ag2) obj;
                tf2 tf2Var = ag2Var.J;
                if (i != 6) {
                    return false;
                }
                ag2Var.y = false;
                pm.r(tf2Var);
                if (TextUtils.isEmpty(ag2Var.f.getText())) {
                    ag2Var.H = null;
                    ag2Var.d.b();
                    ag2Var.c.j3.O(true);
                } else {
                    pm.h3(tf2Var);
                }
                ag2Var.m0();
                return true;
            case 10:
                mj2 mj2Var = (mj2) obj;
                if (i != 5) {
                    return false;
                }
                mj2Var.a();
                return true;
            case 11:
                pu3 pu3Var2 = ((qu3) obj).d;
                if (i != 5) {
                    return false;
                }
                pu3Var2.requestFocus();
                pu3Var2.setSelection(pu3Var2.length());
                return true;
            case 12:
                yz2 yz2Var = (yz2) obj;
                if (i != 6) {
                    return false;
                }
                yz2Var.run();
                return true;
            case 13:
                cy4 cy4Var = (cy4) obj;
                if (i != 3) {
                    return false;
                }
                cy4Var.y = textView.getText().toString();
                cy4Var.f();
                cy4Var.i(cy4Var.y);
                pm.x1(textView);
                cy4Var.g();
                return true;
            case 14:
                return i == 6 && ((qe5) obj).A0();
            case 15:
                ih6 ih6Var = (ih6) obj;
                if (i != 5) {
                    return false;
                }
                ih6Var.h(null);
                return true;
            case 16:
                qh6 qh6Var = (qh6) obj;
                if (i != 5) {
                    return false;
                }
                qh6Var.h(null);
                return true;
            case 17:
                gi6 gi6Var = (gi6) obj;
                if (i != 5) {
                    return false;
                }
                gi6Var.h(null);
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
                q28 q28Var = (q28) obj;
                if (i != 6) {
                    return false;
                }
                q28Var.n(false);
                return true;
            case 20:
                e48 e48Var = (e48) obj;
                if (i != 5) {
                    return false;
                }
                e48Var.h(null);
                return true;
            case 21:
                ez8 ez8Var = (ez8) obj;
                if (i != 5) {
                    if (i != 6) {
                        return false;
                    }
                    ez8Var.finishFragment();
                    return true;
                }
                int intValue = ((Integer) textView.getTag()).intValue() + 1;
                EditTextBoldCursor[] editTextBoldCursorArr = ez8Var.a;
                if (intValue >= editTextBoldCursorArr.length) {
                    return true;
                }
                editTextBoldCursorArr[intValue].requestFocus();
                return true;
            case 22:
                ik ikVar = (ik) obj;
                if (i != 6) {
                    return false;
                }
                ikVar.k1.a.callOnClick();
                return true;
            case 23:
                kg9 kg9Var = (kg9) obj;
                if (i != 5 || (jg9Var = kg9Var.i2) == null || kg9Var.r2) {
                    return false;
                }
                if (kg9Var.o2) {
                    kg9Var.N();
                    return true;
                }
                jg9Var.E1(kg9Var);
                return true;
            case 24:
                yc ycVar = ((tv9) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ycVar.m();
                    pm.x1(ycVar);
                }
                return false;
            case 25:
                m1a m1aVar = (m1a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pm.x1(m1aVar.W1);
                }
                return false;
            case 26:
                lda ldaVar = (lda) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pm.x1(ldaVar.s2.r);
                }
                return false;
            case 27:
                ((sja) obj).R(i, keyEvent);
                return false;
            case 28:
                i0 i0Var = (i0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pm.x1(i0Var.b);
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

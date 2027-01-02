// default package

import android.app.Activity;
import java.io.IOException;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh implements te, ct2 {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nh(yq yqVar, sb6 sb6Var, tu6 tu6Var, IOException iOException, boolean z) {
        this.c = yqVar;
        this.d = sb6Var;
        this.e = tu6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // ct2
    public final void accept(Object obj) {
        yq yqVar = (yq) this.c;
        ((g17) obj).w(yqVar.b, (c17) yqVar.c, (sb6) this.d, (tu6) this.e, (IOException) this.f, this.b);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                gt7 gt7Var = (gt7) obj4;
                gt7 gt7Var2 = (gt7) obj3;
                gt7 gt7Var3 = (gt7) obj2;
                xg xgVar = (xg) obj;
                if (z) {
                    sk.d(gt7Var, gt7Var2, gt7Var3);
                }
                int value = gt7Var3.getValue();
                int value2 = gt7Var2.getValue();
                int value3 = gt7Var.getValue();
                i48 i48Var = (i48) xgVar.c;
                int i3 = xgVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) xgVar.d;
                if (i3 == 8) {
                    int[] iArr = i48Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                break;
            case 1:
                wt1 wt1Var = (wt1) obj4;
                eed eedVar = (eed) obj;
                ku1 ku1Var = wt1Var.a;
                x0 x0Var = new x0(wt1Var, (nb2) obj3, (byte) 27);
                if (!((boolean[]) obj2)[0]) {
                    x0Var.a(Boolean.FALSE);
                    break;
                } else if (!z && (eedVar == null || !eedVar.sensitive_can_change)) {
                    x0Var.a(Boolean.TRUE);
                    break;
                } else {
                    Activity parentActivity = ku1Var.getParentActivity();
                    i2 = ((e) ku1Var).currentAccount;
                    ThemeActivity.Q0(i2, ku1Var.getResourceProvider(), new x0(wt1Var, x0Var, (byte) 28), parentActivity);
                    break;
                }
            default:
                ku1 ku1Var2 = (ku1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                cv1 cv1Var = new cv1(ku1Var2, (n57) obj3, (u6a) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = cv1Var;
                ku1Var2.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    public /* synthetic */ nh(wt1 wt1Var, nb2 nb2Var, boolean[] zArr, boolean z, eed eedVar) {
        this.c = wt1Var;
        this.d = nb2Var;
        this.e = zArr;
        this.b = z;
        this.f = eedVar;
    }

    public /* synthetic */ nh(u6a u6aVar, boolean z, n57 n57Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ku1 ku1Var) {
        this.c = u6aVar;
        this.b = z;
        this.d = n57Var;
        this.e = keyboardButtonProto;
        this.f = ku1Var;
    }

    public /* synthetic */ nh(boolean z, gt7 gt7Var, gt7 gt7Var2, gt7 gt7Var3, xg xgVar) {
        this.b = z;
        this.c = gt7Var;
        this.d = gt7Var2;
        this.e = gt7Var3;
        this.f = xgVar;
    }
}

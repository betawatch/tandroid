// default package

import android.app.Activity;
import java.io.IOException;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng implements wd, kx2 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ng(lq lqVar, im6 im6Var, k57 k57Var, IOException iOException, boolean z) {
        this.c = lqVar;
        this.d = im6Var;
        this.e = k57Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // kx2
    public final void accept(Object obj) {
        lq lqVar = (lq) this.c;
        ((wb7) obj).x(lqVar.b, (sb7) lqVar.c, (im6) this.d, (k57) this.e, (IOException) this.f, this.b);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                s48 s48Var = (s48) obj4;
                s48 s48Var2 = (s48) obj3;
                s48 s48Var3 = (s48) obj2;
                xf xfVar = (xf) obj;
                if (z) {
                    ek.d(s48Var, s48Var2, s48Var3);
                }
                int value = s48Var3.getValue();
                int value2 = s48Var2.getValue();
                int value3 = s48Var.getValue();
                lg8 lg8Var = (lg8) xfVar.c;
                int i3 = xfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) xfVar.d;
                if (i3 == 8) {
                    int[] iArr = lg8Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                break;
            case 1:
                jw1 jw1Var = (jw1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                zw1 zw1Var = jw1Var.a;
                x0 x0Var = new x0(jw1Var, (bf2) obj3, (byte) 27);
                if (!((boolean[]) obj2)[0]) {
                    x0Var.a(Boolean.FALSE);
                    break;
                } else if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                    x0Var.a(Boolean.TRUE);
                    break;
                } else {
                    Activity parentActivity = zw1Var.getParentActivity();
                    i2 = ((e) zw1Var).currentAccount;
                    ThemeActivity.Q0(i2, zw1Var.getResourceProvider(), new x0(jw1Var, x0Var, (byte) 28), parentActivity);
                    break;
                }
            default:
                zw1 zw1Var2 = (zw1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                qy1 qy1Var = new qy1(zw1Var2, (ug7) obj3, (noa) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = qy1Var;
                zw1Var2.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    public /* synthetic */ ng(jw1 jw1Var, bf2 bf2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = jw1Var;
        this.d = bf2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public /* synthetic */ ng(noa noaVar, boolean z, ug7 ug7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, zw1 zw1Var) {
        this.c = noaVar;
        this.b = z;
        this.d = ug7Var;
        this.e = keyboardButtonProto;
        this.f = zw1Var;
    }

    public /* synthetic */ ng(boolean z, s48 s48Var, s48 s48Var2, s48 s48Var3, xf xfVar) {
        this.b = z;
        this.c = s48Var;
        this.d = s48Var2;
        this.e = s48Var3;
        this.f = xfVar;
    }
}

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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf implements fd, xt2 {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sf(kp kpVar, rc6 rc6Var, pv6 pv6Var, IOException iOException, boolean z) {
        this.c = kpVar;
        this.d = rc6Var;
        this.e = pv6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // xt2
    public final void accept(Object obj) {
        kp kpVar = (kp) this.c;
        ((e27) obj).w(kpVar.b, (a27) kpVar.c, (rc6) this.d, (pv6) this.e, (IOException) this.f, this.b);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                kt7 kt7Var = (kt7) obj4;
                kt7 kt7Var2 = (kt7) obj3;
                kt7 kt7Var3 = (kt7) obj2;
                bf bfVar = (bf) obj;
                if (z) {
                    jj.d(kt7Var, kt7Var2, kt7Var3);
                }
                int value = kt7Var3.getValue();
                int value2 = kt7Var2.getValue();
                int value3 = kt7Var.getValue();
                g48 g48Var = (g48) bfVar.c;
                int i3 = bfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) bfVar.d;
                if (i3 == 8) {
                    int[] iArr = g48Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                break;
            case 1:
                mu1 mu1Var = (mu1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                cv1 cv1Var = mu1Var.a;
                y0 y0Var = new y0(mu1Var, (fc2) obj3, (byte) 26);
                if (!((boolean[]) obj2)[0]) {
                    y0Var.a(Boolean.FALSE);
                    break;
                } else if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                    y0Var.a(Boolean.TRUE);
                    break;
                } else {
                    Activity parentActivity = cv1Var.getParentActivity();
                    i2 = ((e) cv1Var).currentAccount;
                    ThemeActivity.G0(i2, cv1Var.getResourceProvider(), new y0(mu1Var, y0Var, (byte) 27), parentActivity);
                    break;
                }
            default:
                cv1 cv1Var2 = (cv1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                pw1 pw1Var = new pw1(cv1Var2, (a77) obj3, (kba) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = pw1Var;
                cv1Var2.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    public /* synthetic */ sf(mu1 mu1Var, fc2 fc2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = mu1Var;
        this.d = fc2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public /* synthetic */ sf(kba kbaVar, boolean z, a77 a77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, cv1 cv1Var) {
        this.c = kbaVar;
        this.b = z;
        this.d = a77Var;
        this.e = keyboardButtonProto;
        this.f = cv1Var;
    }

    public /* synthetic */ sf(boolean z, kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3, bf bfVar) {
        this.b = z;
        this.c = kt7Var;
        this.d = kt7Var2;
        this.e = kt7Var3;
        this.f = bfVar;
    }
}

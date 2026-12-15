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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg implements vd, ew2 {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mg(kq kqVar, ch6 ch6Var, pz6 pz6Var, IOException iOException, boolean z) {
        this.c = kqVar;
        this.d = ch6Var;
        this.e = pz6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // ew2
    public final void accept(Object obj) {
        kq kqVar = (kq) this.c;
        ((e67) obj).w(kqVar.b, (a67) kqVar.c, (ch6) this.d, (pz6) this.e, (IOException) this.f, this.b);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                py7 py7Var = (py7) obj4;
                py7 py7Var2 = (py7) obj3;
                py7 py7Var3 = (py7) obj2;
                wf wfVar = (wf) obj;
                if (z) {
                    dk.d(py7Var, py7Var2, py7Var3);
                }
                int value = py7Var3.getValue();
                int value2 = py7Var2.getValue();
                int value3 = py7Var.getValue();
                s98 s98Var = (s98) wfVar.c;
                int i3 = wfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) wfVar.d;
                if (i3 == 8) {
                    int[] iArr = s98Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                break;
            case 1:
                qv1 qv1Var = (qv1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                gw1 gw1Var = qv1Var.a;
                y0 y0Var = new y0(qv1Var, (yd2) obj3, (byte) 27);
                if (!((boolean[]) obj2)[0]) {
                    y0Var.a(Boolean.FALSE);
                    break;
                } else if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                    y0Var.a(Boolean.TRUE);
                    break;
                } else {
                    Activity parentActivity = gw1Var.getParentActivity();
                    i2 = ((e) gw1Var).currentAccount;
                    ThemeActivity.J0(i2, gw1Var.getResourceProvider(), new y0(qv1Var, y0Var, (byte) 28), parentActivity);
                    break;
                }
            default:
                gw1 gw1Var2 = (gw1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                vx1 vx1Var = new vx1(gw1Var2, (bb7) obj3, (rga) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.Z = (byte) 0;
                twoStepVerificationActivity.b0 = vx1Var;
                gw1Var2.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    public /* synthetic */ mg(qv1 qv1Var, yd2 yd2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = qv1Var;
        this.d = yd2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public /* synthetic */ mg(rga rgaVar, boolean z, bb7 bb7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var) {
        this.c = rgaVar;
        this.b = z;
        this.d = bb7Var;
        this.e = keyboardButtonProto;
        this.f = gw1Var;
    }

    public /* synthetic */ mg(boolean z, py7 py7Var, py7 py7Var2, py7 py7Var3, wf wfVar) {
        this.b = z;
        this.c = py7Var;
        this.d = py7Var2;
        this.e = py7Var3;
        this.f = wfVar;
    }
}

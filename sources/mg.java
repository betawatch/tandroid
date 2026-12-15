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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg implements vd, ew2 {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mg(kq kqVar, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        this.c = kqVar;
        this.d = eh6Var;
        this.e = rz6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // ew2
    public final void accept(Object obj) {
        kq kqVar = (kq) this.c;
        ((g67) obj).w(kqVar.b, (c67) kqVar.c, (eh6) this.d, (rz6) this.e, (IOException) this.f, this.b);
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
                ry7 ry7Var = (ry7) obj4;
                ry7 ry7Var2 = (ry7) obj3;
                ry7 ry7Var3 = (ry7) obj2;
                wf wfVar = (wf) obj;
                if (z) {
                    dk.d(ry7Var, ry7Var2, ry7Var3);
                }
                int value = ry7Var3.getValue();
                int value2 = ry7Var2.getValue();
                int value3 = ry7Var.getValue();
                u98 u98Var = (u98) wfVar.c;
                int i3 = wfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) wfVar.d;
                if (i3 == 8) {
                    int[] iArr = u98Var.y;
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
                vx1 vx1Var = new vx1(gw1Var2, (db7) obj3, (tga) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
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

    public /* synthetic */ mg(tga tgaVar, boolean z, db7 db7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var) {
        this.c = tgaVar;
        this.b = z;
        this.d = db7Var;
        this.e = keyboardButtonProto;
        this.f = gw1Var;
    }

    public /* synthetic */ mg(boolean z, ry7 ry7Var, ry7 ry7Var2, ry7 ry7Var3, wf wfVar) {
        this.b = z;
        this.c = ry7Var;
        this.d = ry7Var2;
        this.e = ry7Var3;
        this.f = wfVar;
    }
}

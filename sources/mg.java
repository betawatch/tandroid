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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg implements vd, ew2 {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mg(kq kqVar, zg6 zg6Var, lz6 lz6Var, IOException iOException, boolean z) {
        this.c = kqVar;
        this.d = zg6Var;
        this.e = lz6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // ew2
    public final void accept(Object obj) {
        kq kqVar = (kq) this.c;
        ((a67) obj).w(kqVar.b, (w57) kqVar.c, (zg6) this.d, (lz6) this.e, (IOException) this.f, this.b);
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
                ly7 ly7Var = (ly7) obj4;
                ly7 ly7Var2 = (ly7) obj3;
                ly7 ly7Var3 = (ly7) obj2;
                wf wfVar = (wf) obj;
                if (z) {
                    dk.d(ly7Var, ly7Var2, ly7Var3);
                }
                int value = ly7Var3.getValue();
                int value2 = ly7Var2.getValue();
                int value3 = ly7Var.getValue();
                o98 o98Var = (o98) wfVar.c;
                int i3 = wfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) wfVar.d;
                if (i3 == 8) {
                    int[] iArr = o98Var.y;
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
                ux1 ux1Var = new ux1(gw1Var2, (xa7) obj3, (nga) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.Z = (byte) 0;
                twoStepVerificationActivity.b0 = ux1Var;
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

    public /* synthetic */ mg(nga ngaVar, boolean z, xa7 xa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var) {
        this.c = ngaVar;
        this.b = z;
        this.d = xa7Var;
        this.e = keyboardButtonProto;
        this.f = gw1Var;
    }

    public /* synthetic */ mg(boolean z, ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3, wf wfVar) {
        this.b = z;
        this.c = ly7Var;
        this.d = ly7Var2;
        this.e = ly7Var3;
        this.f = wfVar;
    }
}

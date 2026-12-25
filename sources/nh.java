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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh implements we, ly2 {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nh(lr lrVar, on6 on6Var, h67 h67Var, IOException iOException, boolean z) {
        this.c = lrVar;
        this.d = on6Var;
        this.e = h67Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // ly2
    public final void accept(Object obj) {
        lr lrVar = (lr) this.c;
        ((uc7) obj).x(lrVar.b, (qc7) lrVar.c, (on6) this.d, (h67) this.e, (IOException) this.f, this.b);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                t58 t58Var = (t58) obj4;
                t58 t58Var2 = (t58) obj3;
                t58 t58Var3 = (t58) obj2;
                xg xgVar = (xg) obj;
                if (z) {
                    el.d(t58Var, t58Var2, t58Var3);
                }
                int value = t58Var3.getValue();
                int value2 = t58Var2.getValue();
                int value3 = t58Var.getValue();
                wg8 wg8Var = (wg8) xgVar.c;
                int i3 = xgVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) xgVar.d;
                if (i3 == 8) {
                    int[] iArr = wg8Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                break;
            case 1:
                gx1 gx1Var = (gx1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                wx1 wx1Var = gx1Var.a;
                x0 x0Var = new x0(gx1Var, (dg2) obj3, (byte) 28);
                if (!((boolean[]) obj2)[0]) {
                    x0Var.a(Boolean.FALSE);
                    break;
                } else if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                    x0Var.a(Boolean.TRUE);
                    break;
                } else {
                    Activity parentActivity = wx1Var.getParentActivity();
                    i2 = ((e) wx1Var).currentAccount;
                    ThemeActivity.Q0(i2, wx1Var.getResourceProvider(), new x0(gx1Var, x0Var, (byte) 29), parentActivity);
                    break;
                }
            default:
                wx1 wx1Var2 = (wx1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ly1 ly1Var = new ly1(wx1Var2, (qh7) obj3, (epa) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = ly1Var;
                wx1Var2.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    public /* synthetic */ nh(gx1 gx1Var, dg2 dg2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = gx1Var;
        this.d = dg2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public /* synthetic */ nh(epa epaVar, boolean z, qh7 qh7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, wx1 wx1Var) {
        this.c = epaVar;
        this.b = z;
        this.d = qh7Var;
        this.e = keyboardButtonProto;
        this.f = wx1Var;
    }

    public /* synthetic */ nh(boolean z, t58 t58Var, t58 t58Var2, t58 t58Var3, xg xgVar) {
        this.b = z;
        this.c = t58Var;
        this.d = t58Var2;
        this.e = t58Var3;
        this.f = xgVar;
    }
}

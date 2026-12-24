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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh implements we, ny2 {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nh(lr lrVar, rn6 rn6Var, w67 w67Var, IOException iOException, boolean z) {
        this.c = lrVar;
        this.d = rn6Var;
        this.e = w67Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // ny2
    public final void accept(Object obj) {
        lr lrVar = (lr) this.c;
        ((jd7) obj).x(lrVar.b, (fd7) lrVar.c, (rn6) this.d, (w67) this.e, (IOException) this.f, this.b);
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
                h68 h68Var = (h68) obj4;
                h68 h68Var2 = (h68) obj3;
                h68 h68Var3 = (h68) obj2;
                xg xgVar = (xg) obj;
                if (z) {
                    el.d(h68Var, h68Var2, h68Var3);
                }
                int value = h68Var3.getValue();
                int value2 = h68Var2.getValue();
                int value3 = h68Var.getValue();
                wh8 wh8Var = (wh8) xgVar.c;
                int i3 = xgVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) xgVar.d;
                if (i3 == 8) {
                    int[] iArr = wh8Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                break;
            case 1:
                ix1 ix1Var = (ix1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                yx1 yx1Var = ix1Var.a;
                x0 x0Var = new x0(ix1Var, (eg2) obj3, (byte) 28);
                if (!((boolean[]) obj2)[0]) {
                    x0Var.a(Boolean.FALSE);
                    break;
                } else if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                    x0Var.a(Boolean.TRUE);
                    break;
                } else {
                    Activity parentActivity = yx1Var.getParentActivity();
                    i2 = ((e) yx1Var).currentAccount;
                    ThemeActivity.Q0(i2, yx1Var.getResourceProvider(), new x0(ix1Var, x0Var, (byte) 29), parentActivity);
                    break;
                }
            default:
                yx1 yx1Var2 = (yx1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ny1 ny1Var = new ny1(yx1Var2, (fi7) obj3, (eqa) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = ny1Var;
                yx1Var2.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    public /* synthetic */ nh(ix1 ix1Var, eg2 eg2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = ix1Var;
        this.d = eg2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public /* synthetic */ nh(eqa eqaVar, boolean z, fi7 fi7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yx1 yx1Var) {
        this.c = eqaVar;
        this.b = z;
        this.d = fi7Var;
        this.e = keyboardButtonProto;
        this.f = yx1Var;
    }

    public /* synthetic */ nh(boolean z, h68 h68Var, h68 h68Var2, h68 h68Var3, xg xgVar) {
        this.b = z;
        this.c = h68Var;
        this.d = h68Var2;
        this.e = h68Var3;
        this.f = xgVar;
    }
}

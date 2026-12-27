// default package

import android.app.Activity;
import java.io.IOException;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh implements ve, ey2 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mh(jr jrVar, in6 in6Var, b67 b67Var, IOException iOException, boolean z) {
        this.c = jrVar;
        this.d = in6Var;
        this.e = b67Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // ey2
    public final void accept(Object obj) {
        jr jrVar = (jr) this.c;
        ((nc7) obj).x(jrVar.b, (jc7) jrVar.c, (in6) this.d, (b67) this.e, (IOException) this.f, this.b);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                o58 o58Var = (o58) obj4;
                o58 o58Var2 = (o58) obj3;
                o58 o58Var3 = (o58) obj2;
                wg wgVar = (wg) obj;
                if (z) {
                    dl.d(o58Var, o58Var2, o58Var3);
                }
                int value = o58Var3.getValue();
                int value2 = o58Var2.getValue();
                int value3 = o58Var.getValue();
                rg8 rg8Var = (rg8) wgVar.c;
                int i3 = wgVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) wgVar.d;
                if (i3 == 8) {
                    int[] iArr = rg8Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                break;
            case 1:
                ax1 ax1Var = (ax1) obj4;
                sfc sfcVar = (sfc) obj;
                qx1 qx1Var = ax1Var.a;
                x0 x0Var = new x0(ax1Var, (vf2) obj3, (byte) 28);
                if (!((boolean[]) obj2)[0]) {
                    x0Var.a(Boolean.FALSE);
                    break;
                } else if (!z && (sfcVar == null || !sfcVar.sensitive_can_change)) {
                    x0Var.a(Boolean.TRUE);
                    break;
                } else {
                    Activity parentActivity = qx1Var.getParentActivity();
                    i2 = ((e) qx1Var).currentAccount;
                    ThemeActivity.Q0(i2, qx1Var.getResourceProvider(), new x0(ax1Var, x0Var, (byte) 29), parentActivity);
                    break;
                }
            default:
                qx1 qx1Var2 = (qx1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                fy1 fy1Var = new fy1(qx1Var2, (hh7) obj3, (xoa) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = fy1Var;
                qx1Var2.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    public /* synthetic */ mh(ax1 ax1Var, vf2 vf2Var, boolean[] zArr, boolean z, sfc sfcVar) {
        this.c = ax1Var;
        this.d = vf2Var;
        this.e = zArr;
        this.b = z;
        this.f = sfcVar;
    }

    public /* synthetic */ mh(xoa xoaVar, boolean z, hh7 hh7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, qx1 qx1Var) {
        this.c = xoaVar;
        this.b = z;
        this.d = hh7Var;
        this.e = keyboardButtonProto;
        this.f = qx1Var;
    }

    public /* synthetic */ mh(boolean z, o58 o58Var, o58 o58Var2, o58 o58Var3, wg wgVar) {
        this.b = z;
        this.c = o58Var;
        this.d = o58Var2;
        this.e = o58Var3;
        this.f = wgVar;
    }
}

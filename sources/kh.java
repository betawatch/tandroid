// default package

import android.app.Activity;
import java.io.IOException;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh implements re, nv2 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kh(wq wqVar, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        this.c = wqVar;
        this.d = eh6Var;
        this.e = rz6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // nv2
    public final void accept(Object obj) {
        wq wqVar = (wq) this.c;
        ((e67) obj).w(wqVar.b, (a67) wqVar.c, (eh6) this.d, (rz6) this.e, (IOException) this.f, this.b);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                wy7 wy7Var = (wy7) obj4;
                wy7 wy7Var2 = (wy7) obj3;
                wy7 wy7Var3 = (wy7) obj2;
                tg tgVar = (tg) obj;
                if (z) {
                    qk.d(wy7Var, wy7Var2, wy7Var3);
                }
                int value = wy7Var3.getValue();
                int value2 = wy7Var2.getValue();
                int value3 = wy7Var.getValue();
                u98 u98Var = (u98) tgVar.c;
                int i3 = tgVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) tgVar.d;
                if (i3 == 8) {
                    int[] iArr = u98Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                break;
            case 1:
                kv1 kv1Var = (kv1) obj4;
                f3d f3dVar = (f3d) obj;
                yv1 yv1Var = kv1Var.a;
                x0 x0Var = new x0(kv1Var, (od2) obj3, (byte) 28);
                if (!((boolean[]) obj2)[0]) {
                    x0Var.a(Boolean.FALSE);
                    break;
                } else if (!z && (f3dVar == null || !f3dVar.sensitive_can_change)) {
                    x0Var.a(Boolean.TRUE);
                    break;
                } else {
                    Activity parentActivity = yv1Var.getParentActivity();
                    i2 = ((e) yv1Var).currentAccount;
                    ThemeActivity.Q0(i2, yv1Var.getResourceProvider(), new x0(kv1Var, x0Var, (byte) 29), parentActivity);
                    break;
                }
            default:
                yv1 yv1Var2 = (yv1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                mw1 mw1Var = new mw1(yv1Var2, (xa7) obj3, (vfa) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = mw1Var;
                yv1Var2.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    public /* synthetic */ kh(kv1 kv1Var, od2 od2Var, boolean[] zArr, boolean z, f3d f3dVar) {
        this.c = kv1Var;
        this.d = od2Var;
        this.e = zArr;
        this.b = z;
        this.f = f3dVar;
    }

    public /* synthetic */ kh(vfa vfaVar, boolean z, xa7 xa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yv1 yv1Var) {
        this.c = vfaVar;
        this.b = z;
        this.d = xa7Var;
        this.e = keyboardButtonProto;
        this.f = yv1Var;
    }

    public /* synthetic */ kh(boolean z, wy7 wy7Var, wy7 wy7Var2, wy7 wy7Var3, tg tgVar) {
        this.b = z;
        this.c = wy7Var;
        this.d = wy7Var2;
        this.e = wy7Var3;
        this.f = tgVar;
    }
}

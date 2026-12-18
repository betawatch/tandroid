// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class pi0 extends dx4 {
    public int S = -1;

    public final boolean w(int i, String[] strArr, int[] iArr) {
        if (iArr == null) {
            iArr = new int[0];
        }
        if (strArr == null) {
            strArr = new String[0];
        }
        boolean z = iArr.length > 0 && iArr[0] == 0;
        if (i == 104) {
            if (!z) {
                y(R.raw.permission_request_camera, on6.M0(2131742803, null));
                return true;
            }
            rk5 rk5Var = rk5.r5;
            if (rk5Var != null) {
                rk5Var.q1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    py5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? on6.M0(2131746907, null) : on6.M0(2131746905, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    gz2.r(this.S).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, on6.M0(2131746912, null));
                return false;
            }
            if (i == 3 || i == 150) {
                int min = Math.min(strArr.length, iArr.length);
                boolean z2 = true;
                boolean z3 = true;
                for (int i2 = 0; i2 < min; i2++) {
                    if ("android.permission.RECORD_AUDIO".equals(strArr[i2])) {
                        z2 = iArr[i2] == 0;
                    } else if ("android.permission.CAMERA".equals(strArr[i2])) {
                        z3 = iArr[i2] == 0;
                    }
                }
                if (i == 150 && (!z2 || !z3)) {
                    y(R.raw.permission_request_camera, on6.M0(2131746915, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, on6.M0(2131746917, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, on6.M0(2131746914, null));
                    return true;
                }
                if (hwa.u0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = v18.B4;
                int i4 = v18.A4;
                if (i == 2) {
                    v18 e = v18.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    v18 e2 = v18.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, on6.M0(2131746914, null));
            }
        }
        return true;
    }

    public final ee x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = j6c.F5;
        alertDialog$Builder.l(i, 72, j6c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder V2 = cm.V2(str);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = V2;
        alertDialog$Builder.j(on6.M0(2131746906, null), new xh0(this, (byte) 1));
        alertDialog$Builder.g(on6.M0(2131751731, null), null);
        return eeVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

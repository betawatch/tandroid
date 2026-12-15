// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class di0 extends gt4 {
    public int P = -1;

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
                y(R.raw.permission_request_camera, hi6.M0(2131742839, null));
                return true;
            }
            uf5 uf5Var = uf5.o5;
            if (uf5Var != null) {
                uf5Var.n1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    rt5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? hi6.M0(2131746943, null) : hi6.M0(2131746941, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    by2.r(this.P).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, hi6.M0(2131746948, null));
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
                    y(R.raw.permission_request_camera, hi6.M0(2131746951, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, hi6.M0(2131746953, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, hi6.M0(2131746950, null));
                    return true;
                }
                if (goa.u0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = rv7.B4;
                int i4 = rv7.A4;
                if (i == 2) {
                    rv7 e = rv7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    rv7 e2 = rv7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, hi6.M0(2131746950, null));
            }
        }
        return true;
    }

    public final de x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = cyb.F5;
        alertDialog$Builder.l(i, 72, cyb.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder V2 = bm.V2(str);
        de deVar = alertDialog$Builder.a;
        deVar.U = V2;
        alertDialog$Builder.j(hi6.M0(2131746942, null), new mh0(this, (byte) 1));
        alertDialog$Builder.g(hi6.M0(2131751731, null), null);
        return deVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

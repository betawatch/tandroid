// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class di0 extends ht4 {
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
                y(R.raw.permission_request_camera, ki6.M0(2131742839, null));
                return true;
            }
            xf5 xf5Var = xf5.o5;
            if (xf5Var != null) {
                xf5Var.n1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    ut5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? ki6.M0(2131746943, null) : ki6.M0(2131746941, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    by2.r(this.P).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, ki6.M0(2131746948, null));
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
                    y(R.raw.permission_request_camera, ki6.M0(2131746951, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, ki6.M0(2131746953, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, ki6.M0(2131746950, null));
                    return true;
                }
                if (joa.u0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = uv7.B4;
                int i4 = uv7.A4;
                if (i == 2) {
                    uv7 e = uv7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    uv7 e2 = uv7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, ki6.M0(2131746950, null));
            }
        }
        return true;
    }

    public final de x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = gyb.F5;
        alertDialog$Builder.l(i, 72, gyb.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder V2 = bm.V2(str);
        de deVar = alertDialog$Builder.a;
        deVar.U = V2;
        alertDialog$Builder.j(ki6.M0(2131746942, null), new mh0(this, (byte) 1));
        alertDialog$Builder.g(ki6.M0(2131751731, null), null);
        return deVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

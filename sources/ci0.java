// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class ci0 extends ts4 {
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
                y(R.raw.permission_request_camera, kh6.M0(2131742870, null));
                return true;
            }
            xe5 xe5Var = xe5.o5;
            if (xe5Var != null) {
                xe5Var.n1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    vs5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? kh6.M0(2131746967, null) : kh6.M0(2131746965, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    sx2.r(this.P).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, kh6.M0(2131746972, null));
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
                    y(R.raw.permission_request_camera, kh6.M0(2131746975, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, kh6.M0(2131746977, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, kh6.M0(2131746974, null));
                    return true;
                }
                if (bna.u0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = dv7.B4;
                int i4 = dv7.A4;
                if (i == 2) {
                    dv7 e = dv7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    dv7 e2 = dv7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, kh6.M0(2131746974, null));
            }
        }
        return true;
    }

    public final de x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = nwb.L5;
        alertDialog$Builder.l(i, 72, nwb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder V2 = bm.V2(str);
        de deVar = alertDialog$Builder.a;
        deVar.U = V2;
        alertDialog$Builder.j(kh6.M0(2131746966, null), new lh0(this, (byte) 1));
        alertDialog$Builder.g(kh6.M0(2131751730, null), null);
        return deVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

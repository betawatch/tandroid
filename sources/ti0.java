// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ti0 extends cu4 {
    public int S = -1;

    public final boolean v(int i, String[] strArr, int[] iArr) {
        if (iArr == null) {
            iArr = new int[0];
        }
        if (strArr == null) {
            strArr = new String[0];
        }
        boolean z = iArr.length > 0 && iArr[0] == 0;
        if (i == 104) {
            if (!z) {
                y(R.raw.permission_request_camera, ki6.M0(2131742730, null));
                return true;
            }
            mg5 mg5Var = mg5.r5;
            if (mg5Var != null) {
                mg5Var.q1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    xt5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? ki6.M0(2131746866, null) : ki6.M0(2131746864, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    hx2.r(this.S).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, ki6.M0(2131746871, null));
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
                    y(R.raw.permission_request_camera, ki6.M0(2131746874, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, ki6.M0(2131746876, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, ki6.M0(2131746873, null));
                    return true;
                }
                if (fna.t0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = yv7.F4;
                int i4 = yv7.E4;
                if (i == 2) {
                    yv7 e = yv7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    yv7 e2 = yv7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, ki6.M0(2131746873, null));
            }
        }
        return true;
    }

    public final ze x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = aje.F5;
        alertDialog$Builder.l(i, 72, aje.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder X2 = nm.X2(str);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = X2;
        alertDialog$Builder.j(ki6.M0(2131746865, null), new ag0(this, (byte) 3));
        alertDialog$Builder.g(ki6.M0(2131751695, null), null);
        return zeVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

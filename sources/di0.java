// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class di0 extends rs4 {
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
                y(R.raw.permission_request_camera, jh6.M0(2131742856, null));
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
                    us5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? jh6.M0(2131746959, null) : jh6.M0(2131746957, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    px2.r(this.P).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, jh6.M0(2131746964, null));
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
                    y(R.raw.permission_request_camera, jh6.M0(2131746967, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, jh6.M0(2131746969, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, jh6.M0(2131746966, null));
                    return true;
                }
                if (uma.u0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = ru7.B4;
                int i4 = ru7.A4;
                if (i == 2) {
                    ru7 e = ru7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    ru7 e2 = ru7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, jh6.M0(2131746966, null));
            }
        }
        return true;
    }

    public final ce x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = jwb.L5;
        alertDialog$Builder.l(i, 72, jwb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder V2 = am.V2(str);
        ce ceVar = alertDialog$Builder.a;
        ceVar.U = V2;
        alertDialog$Builder.j(jh6.M0(2131746958, null), new mh0(this, (byte) 1));
        alertDialog$Builder.g(jh6.M0(2131751731, null), null);
        return ceVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

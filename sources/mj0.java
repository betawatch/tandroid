// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class mj0 extends by4 {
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
                y(R.raw.permission_request_camera, qo6.M0(2131742730, null));
                return true;
            }
            pl5 pl5Var = pl5.r5;
            if (pl5Var != null) {
                pl5Var.q1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    nz5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? qo6.M0(2131746866, null) : qo6.M0(2131746864, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    b03.r(this.S).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, qo6.M0(2131746871, null));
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
                    y(R.raw.permission_request_camera, qo6.M0(2131746874, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, qo6.M0(2131746876, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, qo6.M0(2131746873, null));
                    return true;
                }
                if (pxa.t0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = e38.F4;
                int i4 = e38.E4;
                if (i == 2) {
                    e38 e = e38.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    e38 e2 = e38.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, qo6.M0(2131746873, null));
            }
        }
        return true;
    }

    public final df x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = ord.F5;
        alertDialog$Builder.l(i, 72, ord.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder X2 = an.X2(str);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = X2;
        alertDialog$Builder.j(qo6.M0(2131746865, null), new tg0(this, (byte) 3));
        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
        return dfVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

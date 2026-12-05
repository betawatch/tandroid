// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class sh0 extends ls4 {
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
                y(R.raw.permission_request_camera, ag6.M0(2131742878, null));
                return true;
            }
            nd5 nd5Var = nd5.o5;
            if (nd5Var != null) {
                nd5Var.n1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    kr5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? ag6.M0(2131746975, null) : ag6.M0(2131746973, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    ix2.r(this.P).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, ag6.M0(2131746980, null));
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
                    y(R.raw.permission_request_camera, ag6.M0(2131746983, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, ag6.M0(2131746985, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, ag6.M0(2131746982, null));
                    return true;
                }
                if (tla.u0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = rt7.B4;
                int i4 = rt7.A4;
                if (i == 2) {
                    rt7 e = rt7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    rt7 e2 = rt7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, ag6.M0(2131746982, null));
            }
        }
        return true;
    }

    public final qd x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = lvb.L5;
        alertDialog$Builder.l(i, 72, lvb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder U2 = pl.U2(str);
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = U2;
        alertDialog$Builder.j(ag6.M0(2131746974, null), new bh0(this, (byte) 1));
        alertDialog$Builder.g(ag6.M0(2131751729, null), null);
        return qdVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class uh0 extends mq4 {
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
                y(R.raw.permission_request_camera, nd6.M0(2131742905, null));
                return true;
            }
            db5 db5Var = db5.s5;
            if (db5Var != null) {
                db5Var.r1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    dp5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? nd6.M0(2131746996, null) : nd6.M0(2131746994, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    rw2.r(this.P).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, nd6.M0(2131747001, null));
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
                    y(R.raw.permission_request_camera, nd6.M0(2131747004, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, nd6.M0(2131747006, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, nd6.M0(2131747003, null));
                    return true;
                }
                if (rha.v0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = op7.z4;
                int i4 = op7.y4;
                if (i == 2) {
                    op7 e = op7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    op7 e2 = op7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, nd6.M0(2131747003, null));
            }
        }
        return true;
    }

    public final ie x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = brb.L5;
        alertDialog$Builder.l(i, 72, brb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder S2 = hm.S2(str);
        ie ieVar = alertDialog$Builder.a;
        ieVar.U = S2;
        alertDialog$Builder.j(nd6.M0(2131746995, null), new zg0(this, (byte) 2));
        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
        return ieVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

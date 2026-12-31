// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ni0 extends pr4 {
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
                y(R.raw.permission_request_camera, rf6.M0(2131742693, null));
                return true;
            }
            rd5 rd5Var = rd5.r5;
            if (rd5Var != null) {
                rd5Var.q1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    sq5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? rf6.M0(2131746833, null) : rf6.M0(2131746831, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    uv2.r(this.S).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, rf6.M0(2131746838, null));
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
                    y(R.raw.permission_request_camera, rf6.M0(2131746841, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, rf6.M0(2131746843, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, rf6.M0(2131746840, null));
                    return true;
                }
                if (oia.t0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = ws7.F4;
                int i4 = ws7.E4;
                if (i == 2) {
                    ws7 e = ws7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    ws7 e2 = ws7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, rf6.M0(2131746840, null));
            }
        }
        return true;
    }

    public final bf x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = ave.F5;
        alertDialog$Builder.l(i, 72, ave.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder X2 = pm.X2(str);
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = X2;
        alertDialog$Builder.j(rf6.M0(2131746832, null), new uf0(this, (byte) 3));
        alertDialog$Builder.g(rf6.M0(2131751695, null), null);
        return bfVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

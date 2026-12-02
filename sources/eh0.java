// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class eh0 extends ir4 {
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
                y(R.raw.permission_request_camera, ue6.M0(2131742924, null));
                return true;
            }
            jc5 jc5Var = jc5.o5;
            if (jc5Var != null) {
                jc5Var.n1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    hq5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? ue6.M0(2131747015, null) : ue6.M0(2131747013, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    pw2.r(this.P).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, ue6.M0(2131747020, null));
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
                    y(R.raw.permission_request_camera, ue6.M0(2131747023, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, ue6.M0(2131747025, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, ue6.M0(2131747022, null));
                    return true;
                }
                if (wja.v0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = or7.z4;
                int i4 = or7.y4;
                if (i == 2) {
                    or7 e = or7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    or7 e2 = or7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, ue6.M0(2131747022, null));
            }
        }
        return true;
    }

    public final hd x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = etb.L5;
        alertDialog$Builder.l(i, 72, etb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder T2 = gl.T2(str);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = T2;
        alertDialog$Builder.j(ue6.M0(2131747014, null), new ng0(this, (byte) 1));
        alertDialog$Builder.g(ue6.M0(2131751729, null), null);
        return hdVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

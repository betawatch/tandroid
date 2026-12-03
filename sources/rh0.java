// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class rh0 extends bs4 {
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
                y(R.raw.permission_request_camera, of6.M0(2131742923, null));
                return true;
            }
            dd5 dd5Var = dd5.o5;
            if (dd5Var != null) {
                dd5Var.n1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    br5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? of6.M0(2131747015, null) : of6.M0(2131747013, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    ix2.r(this.P).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, of6.M0(2131747020, null));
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
                    y(R.raw.permission_request_camera, of6.M0(2131747023, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, of6.M0(2131747025, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, of6.M0(2131747022, null));
                    return true;
                }
                if (lka.u0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = ds7.z4;
                int i4 = ds7.y4;
                if (i == 2) {
                    ds7 e = ds7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    ds7 e2 = ds7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, of6.M0(2131747022, null));
            }
        }
        return true;
    }

    public final pd x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = wtb.L5;
        alertDialog$Builder.l(i, 72, wtb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder T2 = ol.T2(str);
        pd pdVar = alertDialog$Builder.a;
        pdVar.U = T2;
        alertDialog$Builder.j(of6.M0(2131747014, null), new ah0(this, (byte) 1));
        alertDialog$Builder.g(of6.M0(2131751729, null), null);
        return pdVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}

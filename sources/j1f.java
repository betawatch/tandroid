// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class j1f {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = gl.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, shc shcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = gl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = ctb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ctb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = gl.T2(ve6.M0(2131747028, null));
                        alertDialog$Builder.j(ve6.M0(2131747019, null), new ne(activity, (byte) 3));
                        alertDialog$Builder.g(ve6.M0(2131751729, null), null);
                        alertDialog$Builder.a.show();
                        shcVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new hb8(strArr2, activity, shcVar, (byte) 1));
                return;
            }
        }
        shcVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, shc shcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = gl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                shcVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = ctb.L5;
                alertDialog$Builder.l(i, 72, ctb.w0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = gl.T2(ve6.M0(i2, null));
                alertDialog$Builder.j(ve6.M0(2131747019, null), new ne(activity, (byte) 2));
                alertDialog$Builder.g(ve6.M0(2131751729, null), null);
                alertDialog$Builder.a.show();
                shcVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new hb8(strArr2, activity, shcVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = gl.X(a.b);
        }
        return context != null && context.checkSelfPermission(str) == 0;
    }

    public static void e(String[] strArr, shc shcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = gl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        jr7[] jr7VarArr = new jr7[1];
        jr7VarArr[0] = new ib8(i, shcVar, jr7VarArr);
        nr7.e().a(jr7VarArr[0], nr7.s5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = gl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}

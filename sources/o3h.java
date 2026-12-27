// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class o3h {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = an.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, qhe qheVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = an.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = ord.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ord.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.X = an.X2(qo6.M0(2131746874, null));
                        alertDialog$Builder.j(qo6.M0(2131746865, null), new jg(activity, (byte) 3));
                        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                        qheVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new pn8(strArr2, activity, qheVar, (byte) 1));
                return;
            }
        }
        qheVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, qhe qheVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = an.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                qheVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = ord.F5;
                alertDialog$Builder.l(i, 72, ord.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.X = an.X2(qo6.M0(i2, null));
                alertDialog$Builder.j(qo6.M0(2131746865, null), new jg(activity, (byte) 2));
                alertDialog$Builder.g(qo6.M0(2131751695, null), null);
                alertDialog$Builder.a.show();
                qheVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new pn8(strArr2, activity, qheVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = an.X(a.b);
        }
        return context != null && context.checkSelfPermission(str) == 0;
    }

    public static void e(String[] strArr, qhe qheVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = an.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        a38[] a38VarArr = new a38[1];
        a38VarArr[0] = new qn8(i, qheVar, a38VarArr);
        e38.e().a(a38VarArr[0], e38.y5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = an.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}

// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class a2h {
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

    public static void b(String[] strArr, String[] strArr2, ege egeVar) {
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
                        int i = fqd.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, fqd.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.X = an.X2(oo6.M0(2131746874, null));
                        alertDialog$Builder.j(oo6.M0(2131746865, null), new jg(activity, (byte) 3));
                        alertDialog$Builder.g(oo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                        egeVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new pm8(strArr2, activity, egeVar, (byte) 1));
                return;
            }
        }
        egeVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, ege egeVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = an.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                egeVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = fqd.F5;
                alertDialog$Builder.l(i, 72, fqd.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.X = an.X2(oo6.M0(i2, null));
                alertDialog$Builder.j(oo6.M0(2131746865, null), new jg(activity, (byte) 2));
                alertDialog$Builder.g(oo6.M0(2131751695, null), null);
                alertDialog$Builder.a.show();
                egeVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new pm8(strArr2, activity, egeVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = an.X(a.b);
        }
        return context != null && context.checkSelfPermission(str) == 0;
    }

    public static void e(String[] strArr, ege egeVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = an.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        m28[] m28VarArr = new m28[1];
        m28VarArr[0] = new qm8(i, egeVar, m28VarArr);
        q28.e().a(m28VarArr[0], q28.y5);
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
            lk4.g(e, true);
        }
    }
}

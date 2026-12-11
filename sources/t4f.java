// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class t4f {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = am.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, xkc xkcVar) {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = am.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = jwb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, jwb.x0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = am.V2(jh6.M0(2131746967, null));
                        alertDialog$Builder.j(jh6.M0(2131746958, null), new hf(activity, (byte) 3));
                        alertDialog$Builder.g(jh6.M0(2131751731, null), null);
                        alertDialog$Builder.a.show();
                        xkcVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new je8(strArr2, activity, xkcVar, (byte) 1));
                return;
            }
        }
        xkcVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, xkc xkcVar) {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = am.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                xkcVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = jwb.L5;
                alertDialog$Builder.l(i, 72, jwb.x0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = am.V2(jh6.M0(i2, null));
                alertDialog$Builder.j(jh6.M0(2131746958, null), new hf(activity, (byte) 2));
                alertDialog$Builder.g(jh6.M0(2131751731, null), null);
                alertDialog$Builder.a.show();
                xkcVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new je8(strArr2, activity, xkcVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = am.X(a.b);
        }
        return context != null && context.checkSelfPermission(str) == 0;
    }

    public static void e(String[] strArr, xkc xkcVar) {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = am.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        nu7[] nu7VarArr = new nu7[1];
        nu7VarArr[0] = new ke8(i, xkcVar, nu7VarArr);
        ru7.e().a(nu7VarArr[0], ru7.u5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = am.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}

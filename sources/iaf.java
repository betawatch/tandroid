// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class iaf {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.L1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, cqc cqcVar) {
        Activity activity = LaunchActivity.L1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = p0c.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, p0c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = bm.W2(wi6.M0(2131746902, null));
                        alertDialog$Builder.j(wi6.M0(2131746893, null), new jf(activity, (byte) 3));
                        alertDialog$Builder.g(wi6.M0(2131751728, null), null);
                        alertDialog$Builder.a.show();
                        cqcVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new fh8(strArr2, activity, cqcVar, (byte) 1));
                return;
            }
        }
        cqcVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, cqc cqcVar) {
        Activity activity = LaunchActivity.L1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                cqcVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = p0c.F5;
                alertDialog$Builder.l(i, 72, p0c.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = bm.W2(wi6.M0(i2, null));
                alertDialog$Builder.j(wi6.M0(2131746893, null), new jf(activity, (byte) 2));
                alertDialog$Builder.g(wi6.M0(2131751728, null), null);
                alertDialog$Builder.a.show();
                cqcVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new fh8(strArr2, activity, cqcVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = bm.X(a.b);
        }
        return context != null && context.checkSelfPermission(str) == 0;
    }

    public static void e(String[] strArr, cqc cqcVar) {
        Activity activity = LaunchActivity.L1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        tw7[] tw7VarArr = new tw7[1];
        tw7VarArr[0] = new gh8(i, cqcVar, tw7VarArr);
        xw7.e().a(tw7VarArr[0], xw7.x5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.L1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}

// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class s6i {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = pm.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, xjf xjfVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = pm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = eve.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, eve.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.X = pm.X2(md6.M0(2131746841, null));
                        alertDialog$Builder.j(md6.M0(2131746832, null), new kg(activity, (byte) 5));
                        alertDialog$Builder.g(md6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                        xjfVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new p98(strArr2, activity, xjfVar, (byte) 1));
                return;
            }
        }
        xjfVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, xjf xjfVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = pm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                xjfVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = eve.F5;
                alertDialog$Builder.l(i, 72, eve.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.X = pm.X2(md6.M0(i2, null));
                alertDialog$Builder.j(md6.M0(2131746832, null), new kg(activity, (byte) 4));
                alertDialog$Builder.g(md6.M0(2131751695, null), null);
                alertDialog$Builder.a.show();
                xjfVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new p98(strArr2, activity, xjfVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = pm.X(a.b);
        }
        return context != null && context.checkSelfPermission(str) == 0;
    }

    public static void e(String[] strArr, xjf xjfVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = pm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        fq7[] fq7VarArr = new fq7[1];
        fq7VarArr[0] = new q98(i, xjfVar, fq7VarArr);
        jq7.e().a(fq7VarArr[0], jq7.y5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = pm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}

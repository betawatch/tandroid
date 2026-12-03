// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public abstract class h2f {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = pl.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, qic qicVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = pl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = wtb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, wtb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = pl.U2(qf6.M0(2131747023, null));
                        alertDialog$Builder.j(qf6.M0(2131747014, null), new we(activity, (byte) 3));
                        alertDialog$Builder.g(qf6.M0(2131751729, null), null);
                        alertDialog$Builder.a.show();
                        qicVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new yb8(strArr2, activity, qicVar, (byte) 1));
                return;
            }
        }
        qicVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, qic qicVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = pl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                qicVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = wtb.L5;
                alertDialog$Builder.l(i, 72, wtb.w0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = pl.U2(qf6.M0(i2, null));
                alertDialog$Builder.j(qf6.M0(2131747014, null), new we(activity, (byte) 2));
                alertDialog$Builder.g(qf6.M0(2131751729, null), null);
                alertDialog$Builder.a.show();
                qicVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new yb8(strArr2, activity, qicVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = pl.X(a.b);
        }
        return context != null && context.checkSelfPermission(str) == 0;
    }

    public static void e(String[] strArr, qic qicVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = pl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        as7[] as7VarArr = new as7[1];
        as7VarArr[0] = new zb8(i, qicVar, as7VarArr);
        es7.e().a(as7VarArr[0], es7.s5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = pl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}

// default package

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class b65 extends c65 {
    public static final Object d = new Object();
    public static final b65 e = new b65();
    public ne4 c;

    public static AlertDialog e(Activity activity, int i, aid aidVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(whd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = whd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, aidVar);
        }
        String a = whd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", ms9.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof et4) {
                gu4 t = ((et4) activity).t();
                kpb kpbVar = new kpb();
                z6f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                kpbVar.B0 = alertDialog;
                kpbVar.C0 = onCancelListener;
                kpbVar.y0 = false;
                kpbVar.z0 = true;
                t.getClass();
                te0 te0Var = new te0(t);
                te0Var.o = true;
                te0Var.f(0, kpbVar, str);
                te0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        p74 p74Var = new p74();
        z6f.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        p74Var.a = alertDialog;
        p74Var.b = onCancelListener;
        p74Var.show(fragmentManager, str);
    }

    @Override // c65
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // c65
    public final int b(Context context) {
        return super.c(context, c65.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new aid(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, t96 t96Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new aid(super.a(i, activity, "d"), t96Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", go4.n(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new shd(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? whd.f(context, "common_google_play_services_resolution_required_title") : whd.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? whd.e(context, "common_google_play_services_resolution_required_text", whd.d(context)) : whd.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        z6f.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        bw7 bw7Var = new bw7(context, null);
        bw7Var.t = true;
        bw7Var.f(16, true);
        bw7Var.e = bw7.c(f);
        wv7 wv7Var = new wv7((byte) 0);
        wv7Var.f = bw7.c(e2);
        bw7Var.i(wv7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ete.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            ete.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            bw7Var.F.icon = i3;
            bw7Var.j = 2;
            if (ete.a(context)) {
                bw7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                bw7Var.g = pendingIntent;
            }
        } else {
            bw7Var.F.icon = R.drawable.stat_sys_warning;
            bw7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            bw7Var.F.when = System.currentTimeMillis();
            bw7Var.g = pendingIntent;
            bw7Var.d(e2);
        }
        if (u6f.a()) {
            z6f.k(u6f.a());
            synchronized (d) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            bw7Var.y = "com.google.android.gms.availability";
        }
        Notification b = bw7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            v65.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}

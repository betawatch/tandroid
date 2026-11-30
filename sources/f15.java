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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class f15 extends g15 {
    public static final Object d = new Object();
    public static final f15 e = new f15();
    public mb4 c;

    public static AlertDialog e(Activity activity, int i, had hadVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(dad.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = dad.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, hadVar);
        }
        String a = dad.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", ck9.k(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof hq4) {
                ir4 u = ((hq4) activity).u();
                gib gibVar = new gib();
                vye.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                gibVar.B0 = alertDialog;
                gibVar.C0 = onCancelListener;
                gibVar.y0 = false;
                gibVar.z0 = true;
                u.getClass();
                kd0 kd0Var = new kd0(u);
                kd0Var.o = true;
                kd0Var.f(0, gibVar, str);
                kd0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        b54 b54Var = new b54();
        vye.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        b54Var.a = alertDialog;
        b54Var.b = onCancelListener;
        b54Var.show(fragmentManager, str);
    }

    @Override // g15
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // g15
    public final int b(Context context) {
        return super.c(context, g15.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new had(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, i46 i46Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new had(super.a(i, activity, "d"), i46Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", me4.n(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new z9d(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? dad.f(context, "common_google_play_services_resolution_required_title") : dad.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? dad.e(context, "common_google_play_services_resolution_required_text", dad.d(context)) : dad.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        vye.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        rp7 rp7Var = new rp7(context, null);
        rp7Var.t = true;
        rp7Var.f(16, true);
        rp7Var.e = rp7.c(f);
        mp7 mp7Var = new mp7((byte) 0);
        mp7Var.f = rp7.c(e2);
        rp7Var.i(mp7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ale.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            ale.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            rp7Var.F.icon = i3;
            rp7Var.j = 2;
            if (ale.a(context)) {
                rp7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                rp7Var.g = pendingIntent;
            }
        } else {
            rp7Var.F.icon = R.drawable.stat_sys_warning;
            rp7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            rp7Var.F.when = System.currentTimeMillis();
            rp7Var.g = pendingIntent;
            rp7Var.d(e2);
        }
        if (pye.a()) {
            vye.k(pye.a());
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
            rp7Var.y = "com.google.android.gms.availability";
        }
        Notification b = rp7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            z15.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}

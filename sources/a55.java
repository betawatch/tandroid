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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a55 extends b55 {
    public static final Object d = new Object();
    public static final a55 e = new a55();
    public fd4 c;

    public static AlertDialog e(Activity activity, int i, ogg oggVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(kgg.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = kgg.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, oggVar);
        }
        String a = kgg.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", loa.k(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof pr4) {
                ps4 s = ((pr4) activity).s();
                rib ribVar = new rib();
                z6i.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                ribVar.E0 = alertDialog;
                ribVar.F0 = onCancelListener;
                ribVar.B0 = false;
                ribVar.C0 = true;
                s.getClass();
                df0 df0Var = new df0(s);
                df0Var.o = true;
                df0Var.f(0, ribVar, str);
                df0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        y54 y54Var = new y54();
        z6i.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        y54Var.a = alertDialog;
        y54Var.b = onCancelListener;
        y54Var.show(fragmentManager, str);
    }

    @Override // b55
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // b55
    public final int b(Context context) {
        return super.c(context, b55.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new ogg(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, u66 u66Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new ogg(super.a(i, activity, "d"), u66Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", of4.q(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new ggg(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? kgg.f(context, "common_google_play_services_resolution_required_title") : kgg.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? kgg.e(context, "common_google_play_services_resolution_required_text", kgg.d(context)) : kgg.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        z6i.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        jt7 jt7Var = new jt7(context, null);
        jt7Var.t = true;
        jt7Var.f(16, true);
        jt7Var.e = jt7.c(f);
        et7 et7Var = new et7((byte) 0);
        et7Var.f = jt7.c(e2);
        jt7Var.i(et7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = dth.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            dth.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            jt7Var.F.icon = i3;
            jt7Var.j = 2;
            if (dth.a(context)) {
                jt7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                jt7Var.g = pendingIntent;
            }
        } else {
            jt7Var.F.icon = R.drawable.stat_sys_warning;
            jt7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            jt7Var.F.when = System.currentTimeMillis();
            jt7Var.g = pendingIntent;
            jt7Var.d(e2);
        }
        if (s6i.a()) {
            z6i.k(s6i.a());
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
            jt7Var.y = "com.google.android.gms.availability";
        }
        Notification b = jt7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            u55.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}

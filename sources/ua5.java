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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ua5 extends va5 {
    public static final Object d = new Object();
    public static final ua5 e = new ua5();
    public di4 c;

    public static AlertDialog e(Activity activity, int i, atd atdVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(wsd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = wsd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, atdVar);
        }
        String a = wsd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", le9.l(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof dx4) {
                ey4 s = ((dx4) activity).s();
                wxb wxbVar = new wxb();
                mif.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                wxbVar.E0 = alertDialog;
                wxbVar.F0 = onCancelListener;
                wxbVar.B0 = false;
                wxbVar.C0 = true;
                s.getClass();
                ef0 ef0Var = new ef0(s);
                ef0Var.o = true;
                ef0Var.f(0, wxbVar, str);
                ef0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        na4 na4Var = new na4();
        mif.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        na4Var.a = alertDialog;
        na4Var.b = onCancelListener;
        na4Var.show(fragmentManager, str);
    }

    @Override // va5
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // va5
    public final int b(Context context) {
        return super.c(context, va5.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new atd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, cf6 cf6Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new atd(super.a(i, activity, "d"), cf6Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", nk4.p(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new ssd(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? wsd.f(context, "common_google_play_services_resolution_required_title") : wsd.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? wsd.e(context, "common_google_play_services_resolution_required_text", wsd.d(context)) : wsd.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        mif.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        i28 i28Var = new i28(context, null);
        i28Var.t = true;
        i28Var.f(16, true);
        i28Var.e = i28.c(f);
        d28 d28Var = new d28((byte) 0);
        d28Var.f = i28.c(e2);
        i28Var.i(d28Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = l4f.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            l4f.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            i28Var.F.icon = i3;
            i28Var.j = 2;
            if (l4f.a(context)) {
                i28Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                i28Var.g = pendingIntent;
            }
        } else {
            i28Var.F.icon = R.drawable.stat_sys_warning;
            i28Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            i28Var.F.when = System.currentTimeMillis();
            i28Var.g = pendingIntent;
            i28Var.d(e2);
        }
        if (iif.a()) {
            mif.k(iif.a());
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
            i28Var.y = "com.google.android.gms.availability";
        }
        Notification b = i28Var.b();
        if (i == 1 || i == 2 || i == 3) {
            ob5.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}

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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h45 extends i45 {
    public static final Object d = new Object();
    public static final h45 e = new h45();
    public wd4 c;

    public static AlertDialog e(Activity activity, int i, wfd wfdVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(sfd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = sfd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, wfdVar);
        }
        String a = sfd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", to9.k(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ns4) {
                qt4 t = ((ns4) activity).t();
                hnb hnbVar = new hnb();
                r4f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                hnbVar.B0 = alertDialog;
                hnbVar.C0 = onCancelListener;
                hnbVar.y0 = false;
                hnbVar.z0 = true;
                t.getClass();
                ne0 ne0Var = new ne0(t);
                ne0Var.o = true;
                ne0Var.f(0, hnbVar, str);
                ne0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        y64 y64Var = new y64();
        r4f.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        y64Var.a = alertDialog;
        y64Var.b = onCancelListener;
        y64Var.show(fragmentManager, str);
    }

    @Override // i45
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // i45
    public final int b(Context context) {
        return super.c(context, i45.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new wfd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, s76 s76Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new wfd(super.a(i, activity, "d"), s76Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", xg4.n(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new ofd(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? sfd.f(context, "common_google_play_services_resolution_required_title") : sfd.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? sfd.e(context, "common_google_play_services_resolution_required_text", sfd.d(context)) : sfd.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        r4f.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        lu7 lu7Var = new lu7(context, null);
        lu7Var.t = true;
        lu7Var.f(16, true);
        lu7Var.e = lu7.c(f);
        gu7 gu7Var = new gu7((byte) 0);
        gu7Var.f = lu7.c(e2);
        lu7Var.i(gu7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = uqe.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            uqe.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            lu7Var.F.icon = i3;
            lu7Var.j = 2;
            if (uqe.a(context)) {
                lu7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                lu7Var.g = pendingIntent;
            }
        } else {
            lu7Var.F.icon = R.drawable.stat_sys_warning;
            lu7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            lu7Var.F.when = System.currentTimeMillis();
            lu7Var.g = pendingIntent;
            lu7Var.d(e2);
        }
        if (m4f.a()) {
            r4f.k(m4f.a());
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
            lu7Var.y = "com.google.android.gms.availability";
        }
        Notification b = lu7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            b55.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}

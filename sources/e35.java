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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class e35 extends f35 {
    public static final Object d = new Object();
    public static final e35 e = new e35();
    public mb4 c;

    public static AlertDialog e(Activity activity, int i, jgg jggVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(fgg.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = fgg.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, jggVar);
        }
        String a = fgg.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", dja.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof vp4) {
                vq4 t = ((vp4) activity).t();
                jdb jdbVar = new jdb();
                c7i.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                jdbVar.E0 = alertDialog;
                jdbVar.F0 = onCancelListener;
                jdbVar.B0 = false;
                jdbVar.C0 = true;
                t.getClass();
                cf0 cf0Var = new cf0(t);
                cf0Var.o = true;
                cf0Var.f(0, jdbVar, str);
                cf0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        h44 h44Var = new h44();
        c7i.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        h44Var.a = alertDialog;
        h44Var.b = onCancelListener;
        h44Var.show(fragmentManager, str);
    }

    @Override // f35
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // f35
    public final int b(Context context) {
        return super.c(context, f35.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new jgg(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, p46 p46Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new jgg(super.a(i, activity, "d"), p46Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", vd4.q(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new bgg(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? fgg.f(context, "common_google_play_services_resolution_required_title") : fgg.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? fgg.e(context, "common_google_play_services_resolution_required_text", fgg.d(context)) : fgg.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        c7i.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        wq7 wq7Var = new wq7(context, null);
        wq7Var.t = true;
        wq7Var.f(16, true);
        wq7Var.e = wq7.c(f);
        rq7 rq7Var = new rq7((byte) 0);
        rq7Var.f = wq7.c(e2);
        wq7Var.i(rq7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = bth.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            bth.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            wq7Var.F.icon = i3;
            wq7Var.j = 2;
            if (bth.a(context)) {
                wq7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                wq7Var.g = pendingIntent;
            }
        } else {
            wq7Var.F.icon = R.drawable.stat_sys_warning;
            wq7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            wq7Var.F.when = System.currentTimeMillis();
            wq7Var.g = pendingIntent;
            wq7Var.d(e2);
        }
        if (x6i.a()) {
            c7i.k(x6i.a());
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
            wq7Var.y = "com.google.android.gms.availability";
        }
        Notification b = wq7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            y35.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}

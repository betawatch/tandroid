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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class e65 extends f65 {
    public static final Object d = new Object();
    public static final e65 e = new e65();
    public qe4 c;

    public static AlertDialog e(Activity activity, int i, lid lidVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(hid.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = hid.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, lidVar);
        }
        String a = hid.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", qs9.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ht4) {
                ju4 t = ((ht4) activity).t();
                vpb vpbVar = new vpb();
                l7f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                vpbVar.B0 = alertDialog;
                vpbVar.C0 = onCancelListener;
                vpbVar.y0 = false;
                vpbVar.z0 = true;
                t.getClass();
                te0 te0Var = new te0(t);
                te0Var.o = true;
                te0Var.f(0, vpbVar, str);
                te0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        s74 s74Var = new s74();
        l7f.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        s74Var.a = alertDialog;
        s74Var.b = onCancelListener;
        s74Var.show(fragmentManager, str);
    }

    @Override // f65
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // f65
    public final int b(Context context) {
        return super.c(context, f65.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new lid(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, w96 w96Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new lid(super.a(i, activity, "d"), w96Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", jo4.n(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new did(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? hid.f(context, "common_google_play_services_resolution_required_title") : hid.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? hid.e(context, "common_google_play_services_resolution_required_text", hid.d(context)) : hid.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        l7f.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        fw7 fw7Var = new fw7(context, null);
        fw7Var.t = true;
        fw7Var.f(16, true);
        fw7Var.e = fw7.c(f);
        aw7 aw7Var = new aw7((byte) 0);
        aw7Var.f = fw7.c(e2);
        fw7Var.i(aw7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = qte.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            qte.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            fw7Var.F.icon = i3;
            fw7Var.j = 2;
            if (qte.a(context)) {
                fw7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                fw7Var.g = pendingIntent;
            }
        } else {
            fw7Var.F.icon = R.drawable.stat_sys_warning;
            fw7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            fw7Var.F.when = System.currentTimeMillis();
            fw7Var.g = pendingIntent;
            fw7Var.d(e2);
        }
        if (g7f.a()) {
            l7f.k(g7f.a());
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
            fw7Var.y = "com.google.android.gms.availability";
        }
        Notification b = fw7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            y65.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}

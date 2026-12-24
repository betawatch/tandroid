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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class o65 extends p65 {
    public static final Object d = new Object();
    public static final o65 e = new o65();
    public ne4 c;

    public static AlertDialog e(Activity activity, int i, xld xldVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(tld.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = tld.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, xldVar);
        }
        String a = tld.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", nu9.k(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ht4) {
                iu4 u = ((ht4) activity).u();
                dsb dsbVar = new dsb();
                saf.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                dsbVar.B0 = alertDialog;
                dsbVar.C0 = onCancelListener;
                dsbVar.y0 = false;
                dsbVar.z0 = true;
                u.getClass();
                te0 te0Var = new te0(u);
                te0Var.o = true;
                te0Var.f(0, dsbVar, str);
                te0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        p74 p74Var = new p74();
        saf.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        p74Var.a = alertDialog;
        p74Var.b = onCancelListener;
        p74Var.show(fragmentManager, str);
    }

    @Override // p65
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // p65
    public final int b(Context context) {
        return super.c(context, p65.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new xld(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, ka6 ka6Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new xld(super.a(i, activity, "d"), ka6Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", ho4.n(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new pld(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? tld.f(context, "common_google_play_services_resolution_required_title") : tld.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? tld.e(context, "common_google_play_services_resolution_required_text", tld.d(context)) : tld.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        saf.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        kx7 kx7Var = new kx7(context, null);
        kx7Var.t = true;
        kx7Var.f(16, true);
        kx7Var.e = kx7.c(f);
        fx7 fx7Var = new fx7((byte) 0);
        fx7Var.f = kx7.c(e2);
        kx7Var.i(fx7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = twe.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            twe.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            kx7Var.F.icon = i3;
            kx7Var.j = 2;
            if (twe.a(context)) {
                kx7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                kx7Var.g = pendingIntent;
            }
        } else {
            kx7Var.F.icon = R.drawable.stat_sys_warning;
            kx7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            kx7Var.F.when = System.currentTimeMillis();
            kx7Var.g = pendingIntent;
            kx7Var.d(e2);
        }
        if (naf.a()) {
            saf.k(naf.a());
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
            kx7Var.y = "com.google.android.gms.availability";
        }
        Notification b = kx7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            i75.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}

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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u75 extends v75 {
    public static final Object d = new Object();
    public static final u75 e = new u75();
    public hf4 c;

    public static AlertDialog e(Activity activity, int i, d5g d5gVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(z4g.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = z4g.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, d5gVar);
        }
        String a = z4g.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", emb.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof cu4) {
                cv4 s = ((cu4) activity).s();
                unb unbVar = new unb();
                dvh.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                unbVar.E0 = alertDialog;
                unbVar.F0 = onCancelListener;
                unbVar.B0 = false;
                unbVar.C0 = true;
                s.getClass();
                jf0 jf0Var = new jf0(s);
                jf0Var.o = true;
                jf0Var.f(0, unbVar, str);
                jf0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        y74 y74Var = new y74();
        dvh.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        y74Var.a = alertDialog;
        y74Var.b = onCancelListener;
        y74Var.show(fragmentManager, str);
    }

    @Override // v75
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // v75
    public final int b(Context context) {
        return super.c(context, v75.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new d5g(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, ba6 ba6Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new d5g(super.a(i, activity, "d"), ba6Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", rh4.p(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new v4g(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? z4g.f(context, "common_google_play_services_resolution_required_title") : z4g.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? z4g.e(context, "common_google_play_services_resolution_required_text", z4g.d(context)) : z4g.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        dvh.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        lw7 lw7Var = new lw7(context, null);
        lw7Var.t = true;
        lw7Var.f(16, true);
        lw7Var.e = lw7.c(f);
        gw7 gw7Var = new gw7((byte) 0);
        gw7Var.f = lw7.c(e2);
        lw7Var.i(gw7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = bhh.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            bhh.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            lw7Var.F.icon = i3;
            lw7Var.j = 2;
            if (bhh.a(context)) {
                lw7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                lw7Var.g = pendingIntent;
            }
        } else {
            lw7Var.F.icon = R.drawable.stat_sys_warning;
            lw7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            lw7Var.F.when = System.currentTimeMillis();
            lw7Var.g = pendingIntent;
            lw7Var.d(e2);
        }
        if (suh.a()) {
            dvh.k(suh.a());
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
            lw7Var.y = "com.google.android.gms.availability";
        }
        Notification b = lw7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            o85.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}

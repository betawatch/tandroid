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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class l55 extends m55 {
    public static final Object d = new Object();
    public static final l55 e = new l55();
    public ae4 c;

    public static AlertDialog e(Activity activity, int i, pgd pgdVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(lgd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = lgd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, pgdVar);
        }
        String a = lgd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", op9.k(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ts4) {
                vt4 t = ((ts4) activity).t();
                dob dobVar = new dob();
                o5f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                dobVar.B0 = alertDialog;
                dobVar.C0 = onCancelListener;
                dobVar.y0 = false;
                dobVar.z0 = true;
                t.getClass();
                se0 se0Var = new se0(t);
                se0Var.o = true;
                se0Var.f(0, dobVar, str);
                se0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        c74 c74Var = new c74();
        o5f.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        c74Var.a = alertDialog;
        c74Var.b = onCancelListener;
        c74Var.show(fragmentManager, str);
    }

    @Override // m55
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // m55
    public final int b(Context context) {
        return super.c(context, m55.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new pgd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, z86 z86Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new pgd(super.a(i, activity, "d"), z86Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", bh4.n(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new hgd(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? lgd.f(context, "common_google_play_services_resolution_required_title") : lgd.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? lgd.e(context, "common_google_play_services_resolution_required_text", lgd.d(context)) : lgd.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        o5f.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        qv7 qv7Var = new qv7(context, null);
        qv7Var.t = true;
        qv7Var.f(16, true);
        qv7Var.e = qv7.c(f);
        lv7 lv7Var = new lv7((byte) 0);
        lv7Var.f = qv7.c(e2);
        qv7Var.i(lv7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = nre.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            nre.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            qv7Var.F.icon = i3;
            qv7Var.j = 2;
            if (nre.a(context)) {
                qv7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                qv7Var.g = pendingIntent;
            }
        } else {
            qv7Var.F.icon = R.drawable.stat_sys_warning;
            qv7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            qv7Var.F.when = System.currentTimeMillis();
            qv7Var.g = pendingIntent;
            qv7Var.d(e2);
        }
        if (j5f.a()) {
            o5f.k(j5f.a());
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
            qv7Var.y = "com.google.android.gms.availability";
        }
        Notification b = qv7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            f65.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}

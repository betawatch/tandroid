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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class t35 extends u35 {
    public static final Object d = new Object();
    public static final t35 e = new t35();
    public jd4 c;

    public static AlertDialog e(Activity activity, int i, bed bedVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(xdd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = xdd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, bedVar);
        }
        String a = xdd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", ep9.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ds4) {
                et4 u = ((ds4) activity).u();
                mlb mlbVar = new mlb();
                u2f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                mlbVar.B0 = alertDialog;
                mlbVar.C0 = onCancelListener;
                mlbVar.y0 = false;
                mlbVar.z0 = true;
                u.getClass();
                ie0 ie0Var = new ie0(u);
                ie0Var.o = true;
                ie0Var.f(0, mlbVar, str);
                ie0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        v64 v64Var = new v64();
        u2f.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        v64Var.a = alertDialog;
        v64Var.b = onCancelListener;
        v64Var.show(fragmentManager, str);
    }

    @Override // u35
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // u35
    public final int b(Context context) {
        return super.c(context, u35.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new bed(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, e76 e76Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new bed(super.a(i, activity, "d"), e76Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", en4.n(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new tdd(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? xdd.f(context, "common_google_play_services_resolution_required_title") : xdd.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? xdd.e(context, "common_google_play_services_resolution_required_text", xdd.d(context)) : xdd.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        u2f.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        rs7 rs7Var = new rs7(context, null);
        rs7Var.t = true;
        rs7Var.f(16, true);
        rs7Var.e = rs7.c(f);
        ms7 ms7Var = new ms7((byte) 0);
        ms7Var.f = rs7.c(e2);
        rs7Var.i(ms7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = zoe.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            zoe.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            rs7Var.F.icon = i3;
            rs7Var.j = 2;
            if (zoe.a(context)) {
                rs7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                rs7Var.g = pendingIntent;
            }
        } else {
            rs7Var.F.icon = R.drawable.stat_sys_warning;
            rs7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            rs7Var.F.when = System.currentTimeMillis();
            rs7Var.g = pendingIntent;
            rs7Var.d(e2);
        }
        if (n2f.a()) {
            u2f.k(n2f.a());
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
            rs7Var.y = "com.google.android.gms.availability";
        }
        Notification b = rs7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            n45.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}

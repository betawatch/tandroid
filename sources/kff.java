// default package

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kff {
    public static final ph6 u = new ph6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final ts7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final dn2 i;
    public final Resources j;
    public mz0 k;
    public whb l;
    public pr7 m;
    public pr7 n;
    public pr7 o;
    public pr7 p;
    public pr7 q;
    public pr7 r;
    public pr7 s;
    public pr7 t;

    public kff(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        ph6 ph6Var = wd1.l;
        w1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        w1f.h(wd1Var);
        w1f.e("Must be called from the main thread.");
        zd1 zd1Var = wd1Var.e;
        w1f.h(zd1Var);
        xd1 xd1Var = zd1Var.f;
        w1f.h(xd1Var);
        ts7 ts7Var = xd1Var.d;
        w1f.h(ts7Var);
        this.c = ts7Var;
        xd1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), xd1Var.a);
        String str = ts7Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = ts7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(ts7Var.I);
        this.i = new dn2(context.getApplicationContext(), new hp5(1, dimensionPixelSize, dimensionPixelSize));
        if (p1f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        qff.a(sbf.v0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final pr7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        ts7 ts7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    pr7 pr7Var = this.r;
                    if (pr7Var != null) {
                        return pr7Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    ph6 ph6Var = erf.a;
                    int i3 = ts7Var.E;
                    if (j == 10000) {
                        i3 = ts7Var.F;
                    } else if (j == 30000) {
                        i3 = ts7Var.G;
                    }
                    int i4 = ts7Var.S;
                    if (j == 10000) {
                        i4 = ts7Var.T;
                    } else if (j == 30000) {
                        i4 = ts7Var.U;
                    }
                    pr7 b = new or7(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.c;
                    pr7 pr7Var2 = this.o;
                    if (pr7Var2 != null) {
                        return pr7Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    pr7 b2 = new or7(ts7Var.r, pendingIntent, resources.getString(ts7Var.N)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.d;
                    pr7 pr7Var3 = this.p;
                    if (pr7Var3 != null) {
                        return pr7Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    pr7 b3 = new or7(ts7Var.s, pendingIntent, resources.getString(ts7Var.O)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    pr7 pr7Var4 = this.t;
                    if (pr7Var4 != null) {
                        return pr7Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    pr7 b4 = new or7(ts7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(ts7Var.V)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    pr7 pr7Var5 = this.s;
                    if (pr7Var5 != null) {
                        return pr7Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    pr7 b5 = new or7(ts7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(ts7Var.V, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    mz0 mz0Var = this.k;
                    int i5 = mz0Var.b;
                    if (!mz0Var.a) {
                        pr7 pr7Var6 = this.m;
                        if (pr7Var6 != null) {
                            return pr7Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        pr7 b6 = new or7(ts7Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(ts7Var.M)).b();
                        this.m = b6;
                        return b6;
                    }
                    pr7 pr7Var7 = this.n;
                    if (pr7Var7 != null) {
                        return pr7Var7;
                    }
                    if (i5 == 2) {
                        i = ts7Var.f;
                        i2 = ts7Var.K;
                    } else {
                        i = ts7Var.h;
                        i2 = ts7Var.L;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    pr7 b7 = new or7(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    pr7 pr7Var8 = this.q;
                    if (pr7Var8 != null) {
                        return pr7Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    ph6 ph6Var2 = erf.a;
                    int i6 = ts7Var.w;
                    if (j == 10000) {
                        i6 = ts7Var.x;
                    } else if (j == 30000) {
                        i6 = ts7Var.y;
                    }
                    int i7 = ts7Var.P;
                    if (j == 10000) {
                        i7 = ts7Var.Q;
                    } else if (j == 30000) {
                        i7 = ts7Var.R;
                    }
                    pr7 b8 = new or7(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        ph6 ph6Var3 = u;
        Log.e(ph6Var3.a, ph6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        pr7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        whb whbVar = this.l;
        Bitmap bitmap = whbVar == null ? null : (Bitmap) whbVar.c;
        Context context = this.a;
        as7 as7Var = new as7(context, "cast_media_notification");
        as7Var.g(bitmap);
        ts7 ts7Var = this.c;
        as7Var.F.icon = ts7Var.e;
        as7Var.e = as7.c((String) this.k.f);
        int i = 0;
        as7Var.f = as7.c(this.j.getString(ts7Var.J, (String) this.k.g));
        as7Var.f(2, true);
        as7Var.k = false;
        as7Var.x = 1;
        ComponentName componentName = this.e;
        if (componentName == null) {
            activities = null;
        } else {
            Intent intent = new Intent();
            intent.putExtra("targetActivity", componentName);
            intent.setAction(componentName.flattenToString());
            intent.setComponent(componentName);
            ArrayList arrayList = new ArrayList();
            ComponentName component = intent.getComponent();
            if (component == null) {
                component = intent.resolveActivity(context.getPackageManager());
            }
            if (component != null) {
                int size = arrayList.size();
                try {
                    for (Intent a2 = g0f.a(context, component); a2 != null; a2 = g0f.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                qmb.g("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            as7Var.g = activities;
        }
        m3e m3eVar = ts7Var.W;
        ph6 ph6Var = u;
        if (m3eVar != null) {
            ph6Var.b("actionsProvider != null", new Object[0]);
            int[] b = erf.b(m3eVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = erf.a(m3eVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    zq7 zq7Var = (zq7) obj;
                    String str = zq7Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new or7(zq7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), zq7Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            ph6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = ts7Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                pr7 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = ts7Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            pr7 pr7Var = (pr7) obj3;
            if (pr7Var != null) {
                as7Var.b.add(pr7Var);
            }
        }
        bs7 bs7Var = new bs7();
        bs7Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            bs7Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            bs7Var.f = mediaSessionCompat$Token;
        }
        as7Var.i(bs7Var);
        notificationManager.notify("castMediaNotification", 1, as7Var.b());
    }
}

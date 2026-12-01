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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class lff {
    public static final oh6 u = new oh6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final us7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final dn2 i;
    public final Resources j;
    public mz0 k;
    public xhb l;
    public qr7 m;
    public qr7 n;
    public qr7 o;
    public qr7 p;
    public qr7 q;
    public qr7 r;
    public qr7 s;
    public qr7 t;

    public lff(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        oh6 oh6Var = wd1.l;
        x1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        x1f.h(wd1Var);
        x1f.e("Must be called from the main thread.");
        zd1 zd1Var = wd1Var.e;
        x1f.h(zd1Var);
        xd1 xd1Var = zd1Var.f;
        x1f.h(xd1Var);
        us7 us7Var = xd1Var.d;
        x1f.h(us7Var);
        this.c = us7Var;
        xd1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), xd1Var.a);
        String str = us7Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = us7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(us7Var.I);
        this.i = new dn2(context.getApplicationContext(), new gp5(1, dimensionPixelSize, dimensionPixelSize));
        if (q1f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        rff.a(tbf.v0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final qr7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        us7 us7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    qr7 qr7Var = this.r;
                    if (qr7Var != null) {
                        return qr7Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    oh6 oh6Var = frf.a;
                    int i3 = us7Var.E;
                    if (j == 10000) {
                        i3 = us7Var.F;
                    } else if (j == 30000) {
                        i3 = us7Var.G;
                    }
                    int i4 = us7Var.S;
                    if (j == 10000) {
                        i4 = us7Var.T;
                    } else if (j == 30000) {
                        i4 = us7Var.U;
                    }
                    qr7 b = new pr7(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.c;
                    qr7 qr7Var2 = this.o;
                    if (qr7Var2 != null) {
                        return qr7Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    qr7 b2 = new pr7(us7Var.r, pendingIntent, resources.getString(us7Var.N)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.d;
                    qr7 qr7Var3 = this.p;
                    if (qr7Var3 != null) {
                        return qr7Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    qr7 b3 = new pr7(us7Var.s, pendingIntent, resources.getString(us7Var.O)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    qr7 qr7Var4 = this.t;
                    if (qr7Var4 != null) {
                        return qr7Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    qr7 b4 = new pr7(us7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(us7Var.V)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    qr7 qr7Var5 = this.s;
                    if (qr7Var5 != null) {
                        return qr7Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    qr7 b5 = new pr7(us7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(us7Var.V, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    mz0 mz0Var = this.k;
                    int i5 = mz0Var.b;
                    if (!mz0Var.a) {
                        qr7 qr7Var6 = this.m;
                        if (qr7Var6 != null) {
                            return qr7Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        qr7 b6 = new pr7(us7Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(us7Var.M)).b();
                        this.m = b6;
                        return b6;
                    }
                    qr7 qr7Var7 = this.n;
                    if (qr7Var7 != null) {
                        return qr7Var7;
                    }
                    if (i5 == 2) {
                        i = us7Var.f;
                        i2 = us7Var.K;
                    } else {
                        i = us7Var.h;
                        i2 = us7Var.L;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    qr7 b7 = new pr7(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    qr7 qr7Var8 = this.q;
                    if (qr7Var8 != null) {
                        return qr7Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    oh6 oh6Var2 = frf.a;
                    int i6 = us7Var.w;
                    if (j == 10000) {
                        i6 = us7Var.x;
                    } else if (j == 30000) {
                        i6 = us7Var.y;
                    }
                    int i7 = us7Var.P;
                    if (j == 10000) {
                        i7 = us7Var.Q;
                    } else if (j == 30000) {
                        i7 = us7Var.R;
                    }
                    qr7 b8 = new pr7(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        oh6 oh6Var3 = u;
        Log.e(oh6Var3.a, oh6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        qr7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        xhb xhbVar = this.l;
        Bitmap bitmap = xhbVar == null ? null : (Bitmap) xhbVar.c;
        Context context = this.a;
        bs7 bs7Var = new bs7(context, "cast_media_notification");
        bs7Var.g(bitmap);
        us7 us7Var = this.c;
        bs7Var.F.icon = us7Var.e;
        bs7Var.e = bs7.c((String) this.k.f);
        int i = 0;
        bs7Var.f = bs7.c(this.j.getString(us7Var.J, (String) this.k.g));
        bs7Var.f(2, true);
        bs7Var.k = false;
        bs7Var.x = 1;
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
                    for (Intent a2 = h0f.a(context, component); a2 != null; a2 = h0f.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                rmb.g("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            bs7Var.g = activities;
        }
        n3e n3eVar = us7Var.W;
        oh6 oh6Var = u;
        if (n3eVar != null) {
            oh6Var.b("actionsProvider != null", new Object[0]);
            int[] b = frf.b(n3eVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = frf.a(n3eVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    ar7 ar7Var = (ar7) obj;
                    String str = ar7Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new pr7(ar7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), ar7Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            oh6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = us7Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                qr7 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = us7Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            qr7 qr7Var = (qr7) obj3;
            if (qr7Var != null) {
                bs7Var.b.add(qr7Var);
            }
        }
        cs7 cs7Var = new cs7();
        cs7Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            cs7Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            cs7Var.f = mediaSessionCompat$Token;
        }
        bs7Var.i(cs7Var);
        notificationManager.notify("castMediaNotification", 1, bs7Var.b());
    }
}

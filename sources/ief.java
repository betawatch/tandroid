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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ief {
    public static final rg6 u = new rg6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final rr7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final km2 i;
    public final Resources j;
    public bz0 k;
    public gbb l;
    public nq7 m;
    public nq7 n;
    public nq7 o;
    public nq7 p;
    public nq7 q;
    public nq7 r;
    public nq7 s;
    public nq7 t;

    public ief(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        rg6 rg6Var = kd1.l;
        r0f.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        r0f.h(kd1Var);
        r0f.e("Must be called from the main thread.");
        nd1 nd1Var = kd1Var.e;
        r0f.h(nd1Var);
        ld1 ld1Var = nd1Var.f;
        r0f.h(ld1Var);
        rr7 rr7Var = ld1Var.d;
        r0f.h(rr7Var);
        this.c = rr7Var;
        ld1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), ld1Var.a);
        String str = rr7Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = rr7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(rr7Var.I);
        this.i = new km2(context.getApplicationContext(), new ko5(1, dimensionPixelSize, dimensionPixelSize));
        if (m0f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        oef.a(qaf.v0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final nq7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        rr7 rr7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    nq7 nq7Var = this.r;
                    if (nq7Var != null) {
                        return nq7Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    rg6 rg6Var = cqf.a;
                    int i3 = rr7Var.E;
                    if (j == 10000) {
                        i3 = rr7Var.F;
                    } else if (j == 30000) {
                        i3 = rr7Var.G;
                    }
                    int i4 = rr7Var.S;
                    if (j == 10000) {
                        i4 = rr7Var.T;
                    } else if (j == 30000) {
                        i4 = rr7Var.U;
                    }
                    nq7 b = new mq7(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.c;
                    nq7 nq7Var2 = this.o;
                    if (nq7Var2 != null) {
                        return nq7Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    nq7 b2 = new mq7(rr7Var.r, pendingIntent, resources.getString(rr7Var.N)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.d;
                    nq7 nq7Var3 = this.p;
                    if (nq7Var3 != null) {
                        return nq7Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    nq7 b3 = new mq7(rr7Var.s, pendingIntent, resources.getString(rr7Var.O)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    nq7 nq7Var4 = this.t;
                    if (nq7Var4 != null) {
                        return nq7Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    nq7 b4 = new mq7(rr7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(rr7Var.V)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    nq7 nq7Var5 = this.s;
                    if (nq7Var5 != null) {
                        return nq7Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    nq7 b5 = new mq7(rr7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(rr7Var.V, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    bz0 bz0Var = this.k;
                    int i5 = bz0Var.b;
                    if (!bz0Var.a) {
                        nq7 nq7Var6 = this.m;
                        if (nq7Var6 != null) {
                            return nq7Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        nq7 b6 = new mq7(rr7Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(rr7Var.M)).b();
                        this.m = b6;
                        return b6;
                    }
                    nq7 nq7Var7 = this.n;
                    if (nq7Var7 != null) {
                        return nq7Var7;
                    }
                    if (i5 == 2) {
                        i = rr7Var.f;
                        i2 = rr7Var.K;
                    } else {
                        i = rr7Var.h;
                        i2 = rr7Var.L;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    nq7 b7 = new mq7(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    nq7 nq7Var8 = this.q;
                    if (nq7Var8 != null) {
                        return nq7Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    rg6 rg6Var2 = cqf.a;
                    int i6 = rr7Var.w;
                    if (j == 10000) {
                        i6 = rr7Var.x;
                    } else if (j == 30000) {
                        i6 = rr7Var.y;
                    }
                    int i7 = rr7Var.P;
                    if (j == 10000) {
                        i7 = rr7Var.Q;
                    } else if (j == 30000) {
                        i7 = rr7Var.R;
                    }
                    nq7 b8 = new mq7(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        rg6 rg6Var3 = u;
        Log.e(rg6Var3.a, rg6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        nq7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        gbb gbbVar = this.l;
        Bitmap bitmap = gbbVar == null ? null : (Bitmap) gbbVar.c;
        Context context = this.a;
        yq7 yq7Var = new yq7(context, "cast_media_notification");
        yq7Var.g(bitmap);
        rr7 rr7Var = this.c;
        yq7Var.F.icon = rr7Var.e;
        yq7Var.e = yq7.c((String) this.k.f);
        int i = 0;
        yq7Var.f = yq7.c(this.j.getString(rr7Var.J, (String) this.k.g));
        yq7Var.f(2, true);
        yq7Var.k = false;
        yq7Var.x = 1;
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
                    for (Intent a2 = dze.a(context, component); a2 != null; a2 = dze.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                llb.g("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            yq7Var.g = activities;
        }
        k2e k2eVar = rr7Var.W;
        rg6 rg6Var = u;
        if (k2eVar != null) {
            rg6Var.b("actionsProvider != null", new Object[0]);
            int[] b = cqf.b(k2eVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = cqf.a(k2eVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    xp7 xp7Var = (xp7) obj;
                    String str = xp7Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new mq7(xp7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), xp7Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            rg6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = rr7Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                nq7 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = rr7Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            nq7 nq7Var = (nq7) obj3;
            if (nq7Var != null) {
                yq7Var.b.add(nq7Var);
            }
        }
        zq7 zq7Var = new zq7();
        zq7Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            zq7Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            zq7Var.f = mediaSessionCompat$Token;
        }
        yq7Var.i(zq7Var);
        notificationManager.notify("castMediaNotification", 1, yq7Var.b());
    }
}

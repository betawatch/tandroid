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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fof {
    public static final ql6 u = new ql6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final dy7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final ko2 i;
    public final Resources j;
    public g01 k;
    public awb l;
    public zw7 m;
    public zw7 n;
    public zw7 o;
    public zw7 p;
    public zw7 q;
    public zw7 r;
    public zw7 s;
    public zw7 t;

    public fof(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        ql6 ql6Var = se1.l;
        saf.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        saf.h(se1Var);
        saf.e("Must be called from the main thread.");
        ve1 ve1Var = se1Var.e;
        saf.h(ve1Var);
        te1 te1Var = ve1Var.f;
        saf.h(te1Var);
        dy7 dy7Var = te1Var.d;
        saf.h(dy7Var);
        this.c = dy7Var;
        te1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), te1Var.a);
        String str = dy7Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = dy7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(dy7Var.I);
        this.i = new ko2(context.getApplicationContext(), new et5(1, dimensionPixelSize, dimensionPixelSize));
        if (naf.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        lof.a(nkf.v0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final zw7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        dy7 dy7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    zw7 zw7Var = this.r;
                    if (zw7Var != null) {
                        return zw7Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    ql6 ql6Var = zzf.a;
                    int i3 = dy7Var.E;
                    if (j == 10000) {
                        i3 = dy7Var.F;
                    } else if (j == 30000) {
                        i3 = dy7Var.G;
                    }
                    int i4 = dy7Var.S;
                    if (j == 10000) {
                        i4 = dy7Var.T;
                    } else if (j == 30000) {
                        i4 = dy7Var.U;
                    }
                    zw7 b = new yw7(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.c;
                    zw7 zw7Var2 = this.o;
                    if (zw7Var2 != null) {
                        return zw7Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    zw7 b2 = new yw7(dy7Var.r, pendingIntent, resources.getString(dy7Var.N)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.d;
                    zw7 zw7Var3 = this.p;
                    if (zw7Var3 != null) {
                        return zw7Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    zw7 b3 = new yw7(dy7Var.s, pendingIntent, resources.getString(dy7Var.O)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    zw7 zw7Var4 = this.t;
                    if (zw7Var4 != null) {
                        return zw7Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    zw7 b4 = new yw7(dy7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(dy7Var.V)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    zw7 zw7Var5 = this.s;
                    if (zw7Var5 != null) {
                        return zw7Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    zw7 b5 = new yw7(dy7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(dy7Var.V, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    g01 g01Var = this.k;
                    int i5 = g01Var.b;
                    if (!g01Var.a) {
                        zw7 zw7Var6 = this.m;
                        if (zw7Var6 != null) {
                            return zw7Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        zw7 b6 = new yw7(dy7Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(dy7Var.M)).b();
                        this.m = b6;
                        return b6;
                    }
                    zw7 zw7Var7 = this.n;
                    if (zw7Var7 != null) {
                        return zw7Var7;
                    }
                    if (i5 == 2) {
                        i = dy7Var.f;
                        i2 = dy7Var.K;
                    } else {
                        i = dy7Var.h;
                        i2 = dy7Var.L;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    zw7 b7 = new yw7(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    zw7 zw7Var8 = this.q;
                    if (zw7Var8 != null) {
                        return zw7Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    ql6 ql6Var2 = zzf.a;
                    int i6 = dy7Var.w;
                    if (j == 10000) {
                        i6 = dy7Var.x;
                    } else if (j == 30000) {
                        i6 = dy7Var.y;
                    }
                    int i7 = dy7Var.P;
                    if (j == 10000) {
                        i7 = dy7Var.Q;
                    } else if (j == 30000) {
                        i7 = dy7Var.R;
                    }
                    zw7 b8 = new yw7(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        ql6 ql6Var3 = u;
        Log.e(ql6Var3.a, ql6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        zw7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        awb awbVar = this.l;
        Bitmap bitmap = awbVar == null ? null : (Bitmap) awbVar.c;
        Context context = this.a;
        kx7 kx7Var = new kx7(context, "cast_media_notification");
        kx7Var.g(bitmap);
        dy7 dy7Var = this.c;
        kx7Var.F.icon = dy7Var.e;
        kx7Var.e = kx7.c((String) this.k.f);
        int i = 0;
        kx7Var.f = kx7.c(this.j.getString(dy7Var.J, (String) this.k.g));
        kx7Var.f(2, true);
        kx7Var.k = false;
        kx7Var.x = 1;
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
                    for (Intent a2 = a9f.a(context, component); a2 != null; a2 = a9f.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                cub.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            kx7Var.g = activities;
        }
        hce hceVar = dy7Var.W;
        ql6 ql6Var = u;
        if (hceVar != null) {
            ql6Var.b("actionsProvider != null", new Object[0]);
            int[] b = zzf.b(hceVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = zzf.a(hceVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    jw7 jw7Var = (jw7) obj;
                    String str = jw7Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new yw7(jw7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), jw7Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            ql6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = dy7Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                zw7 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = dy7Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            zw7 zw7Var = (zw7) obj3;
            if (zw7Var != null) {
                kx7Var.b.add(zw7Var);
            }
        }
        lx7 lx7Var = new lx7();
        lx7Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            lx7Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            lx7Var.f = mediaSessionCompat$Token;
        }
        kx7Var.i(lx7Var);
        notificationManager.notify("castMediaNotification", 1, kx7Var.b());
    }
}

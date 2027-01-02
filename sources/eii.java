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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eii {
    public static final dg6 u = new dg6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final pr7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final ll2 i;
    public final Resources j;
    public c01 k;
    public ubg l;
    public lq7 m;
    public lq7 n;
    public lq7 o;
    public lq7 p;
    public lq7 q;
    public lq7 r;
    public lq7 s;
    public lq7 t;

    public eii(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        dg6 dg6Var = ee1.l;
        c7i.e("Must be called from the main thread.");
        ee1 ee1Var = ee1.n;
        c7i.h(ee1Var);
        c7i.e("Must be called from the main thread.");
        he1 he1Var = ee1Var.e;
        c7i.h(he1Var);
        fe1 fe1Var = he1Var.f;
        c7i.h(fe1Var);
        pr7 pr7Var = fe1Var.d;
        c7i.h(pr7Var);
        this.c = pr7Var;
        fe1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), fe1Var.a);
        String str = pr7Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = pr7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(pr7Var.L);
        this.i = new ll2(context.getApplicationContext(), new un5(1, dimensionPixelSize, dimensionPixelSize));
        if (x6i.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        kii.a(mei.y0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final lq7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        pr7 pr7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    lq7 lq7Var = this.r;
                    if (lq7Var != null) {
                        return lq7Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    dg6 dg6Var = vti.a;
                    int i3 = pr7Var.H;
                    if (j == 10000) {
                        i3 = pr7Var.I;
                    } else if (j == 30000) {
                        i3 = pr7Var.J;
                    }
                    int i4 = pr7Var.V;
                    if (j == 10000) {
                        i4 = pr7Var.W;
                    } else if (j == 30000) {
                        i4 = pr7Var.X;
                    }
                    lq7 b = new kq7(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.b;
                    lq7 lq7Var2 = this.o;
                    if (lq7Var2 != null) {
                        return lq7Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    lq7 b2 = new kq7(pr7Var.r, pendingIntent, resources.getString(pr7Var.Q)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.c;
                    lq7 lq7Var3 = this.p;
                    if (lq7Var3 != null) {
                        return lq7Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    lq7 b3 = new kq7(pr7Var.s, pendingIntent, resources.getString(pr7Var.R)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    lq7 lq7Var4 = this.t;
                    if (lq7Var4 != null) {
                        return lq7Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    lq7 b4 = new kq7(pr7Var.K, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(pr7Var.Y)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    lq7 lq7Var5 = this.s;
                    if (lq7Var5 != null) {
                        return lq7Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    lq7 b5 = new kq7(pr7Var.K, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(pr7Var.Y, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    c01 c01Var = this.k;
                    int i5 = c01Var.d;
                    if (!c01Var.a) {
                        lq7 lq7Var6 = this.m;
                        if (lq7Var6 != null) {
                            return lq7Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        lq7 b6 = new kq7(pr7Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(pr7Var.P)).b();
                        this.m = b6;
                        return b6;
                    }
                    lq7 lq7Var7 = this.n;
                    if (lq7Var7 != null) {
                        return lq7Var7;
                    }
                    if (i5 == 2) {
                        i = pr7Var.f;
                        i2 = pr7Var.N;
                    } else {
                        i = pr7Var.h;
                        i2 = pr7Var.O;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    lq7 b7 = new kq7(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    lq7 lq7Var8 = this.q;
                    if (lq7Var8 != null) {
                        return lq7Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    dg6 dg6Var2 = vti.a;
                    int i6 = pr7Var.w;
                    if (j == 10000) {
                        i6 = pr7Var.x;
                    } else if (j == 30000) {
                        i6 = pr7Var.y;
                    }
                    int i7 = pr7Var.S;
                    if (j == 10000) {
                        i7 = pr7Var.T;
                    } else if (j == 30000) {
                        i7 = pr7Var.U;
                    }
                    lq7 b8 = new kq7(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        dg6 dg6Var3 = u;
        Log.e(dg6Var3.a, dg6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        lq7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        ubg ubgVar = this.l;
        Bitmap bitmap = ubgVar == null ? null : (Bitmap) ubgVar.c;
        Context context = this.a;
        wq7 wq7Var = new wq7(context, "cast_media_notification");
        wq7Var.g(bitmap);
        pr7 pr7Var = this.c;
        wq7Var.F.icon = pr7Var.e;
        wq7Var.e = wq7.c((String) this.k.f);
        int i = 0;
        wq7Var.f = wq7.c(this.j.getString(pr7Var.M, (String) this.k.g));
        wq7Var.f(2, true);
        wq7Var.k = false;
        wq7Var.x = 1;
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
                    for (Intent a2 = j5i.a(context, component); a2 != null; a2 = j5i.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                fce.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            wq7Var.g = activities;
        }
        k6h k6hVar = pr7Var.Z;
        dg6 dg6Var = u;
        if (k6hVar != null) {
            dg6Var.b("actionsProvider != null", new Object[0]);
            int[] b = vti.b(k6hVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = vti.a(k6hVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    up7 up7Var = (up7) obj;
                    String str = up7Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new kq7(up7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), up7Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            dg6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = pr7Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                lq7 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = pr7Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            lq7 lq7Var = (lq7) obj3;
            if (lq7Var != null) {
                wq7Var.b.add(lq7Var);
            }
        }
        xq7 xq7Var = new xq7();
        xq7Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            xq7Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            xq7Var.f = mediaSessionCompat$Token;
        }
        wq7Var.i(xq7Var);
        notificationManager.notify("castMediaNotification", 1, wq7Var.b());
    }
}

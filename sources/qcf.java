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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qcf {
    public static final mf6 u = new mf6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final kq7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final jm2 i;
    public final Resources j;
    public bz0 k;
    public z9b l;
    public gp7 m;
    public gp7 n;
    public gp7 o;
    public gp7 p;
    public gp7 q;
    public gp7 r;
    public gp7 s;
    public gp7 t;

    public qcf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        mf6 mf6Var = kd1.l;
        vye.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        vye.h(kd1Var);
        vye.e("Must be called from the main thread.");
        nd1 nd1Var = kd1Var.e;
        vye.h(nd1Var);
        ld1 ld1Var = nd1Var.f;
        vye.h(ld1Var);
        kq7 kq7Var = ld1Var.d;
        vye.h(kq7Var);
        this.c = kq7Var;
        ld1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), ld1Var.a);
        String str = kq7Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = kq7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(kq7Var.I);
        this.i = new jm2(context.getApplicationContext(), new gn5(1, dimensionPixelSize, dimensionPixelSize));
        if (pye.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        wcf.a(y8f.v0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final gp7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        kq7 kq7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    gp7 gp7Var = this.r;
                    if (gp7Var != null) {
                        return gp7Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    mf6 mf6Var = kof.a;
                    int i3 = kq7Var.E;
                    if (j == 10000) {
                        i3 = kq7Var.F;
                    } else if (j == 30000) {
                        i3 = kq7Var.G;
                    }
                    int i4 = kq7Var.S;
                    if (j == 10000) {
                        i4 = kq7Var.T;
                    } else if (j == 30000) {
                        i4 = kq7Var.U;
                    }
                    gp7 b = new fp7(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.c;
                    gp7 gp7Var2 = this.o;
                    if (gp7Var2 != null) {
                        return gp7Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    gp7 b2 = new fp7(kq7Var.r, pendingIntent, resources.getString(kq7Var.N)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.d;
                    gp7 gp7Var3 = this.p;
                    if (gp7Var3 != null) {
                        return gp7Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    gp7 b3 = new fp7(kq7Var.s, pendingIntent, resources.getString(kq7Var.O)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    gp7 gp7Var4 = this.t;
                    if (gp7Var4 != null) {
                        return gp7Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    gp7 b4 = new fp7(kq7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(kq7Var.V)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    gp7 gp7Var5 = this.s;
                    if (gp7Var5 != null) {
                        return gp7Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    gp7 b5 = new fp7(kq7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(kq7Var.V, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    bz0 bz0Var = this.k;
                    int i5 = bz0Var.b;
                    if (!bz0Var.a) {
                        gp7 gp7Var6 = this.m;
                        if (gp7Var6 != null) {
                            return gp7Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        gp7 b6 = new fp7(kq7Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(kq7Var.M)).b();
                        this.m = b6;
                        return b6;
                    }
                    gp7 gp7Var7 = this.n;
                    if (gp7Var7 != null) {
                        return gp7Var7;
                    }
                    if (i5 == 2) {
                        i = kq7Var.f;
                        i2 = kq7Var.K;
                    } else {
                        i = kq7Var.h;
                        i2 = kq7Var.L;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    gp7 b7 = new fp7(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    gp7 gp7Var8 = this.q;
                    if (gp7Var8 != null) {
                        return gp7Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    mf6 mf6Var2 = kof.a;
                    int i6 = kq7Var.w;
                    if (j == 10000) {
                        i6 = kq7Var.x;
                    } else if (j == 30000) {
                        i6 = kq7Var.y;
                    }
                    int i7 = kq7Var.P;
                    if (j == 10000) {
                        i7 = kq7Var.Q;
                    } else if (j == 30000) {
                        i7 = kq7Var.R;
                    }
                    gp7 b8 = new fp7(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        mf6 mf6Var3 = u;
        Log.e(mf6Var3.a, mf6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        gp7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        z9b z9bVar = this.l;
        Bitmap bitmap = z9bVar == null ? null : (Bitmap) z9bVar.c;
        Context context = this.a;
        rp7 rp7Var = new rp7(context, "cast_media_notification");
        rp7Var.g(bitmap);
        kq7 kq7Var = this.c;
        rp7Var.F.icon = kq7Var.e;
        rp7Var.e = rp7.c((String) this.k.f);
        int i = 0;
        rp7Var.f = rp7.c(this.j.getString(kq7Var.J, (String) this.k.g));
        rp7Var.f(2, true);
        rp7Var.k = false;
        rp7Var.x = 1;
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
                    for (Intent a2 = fxe.a(context, component); a2 != null; a2 = fxe.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                wtb.i("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            rp7Var.g = activities;
        }
        r0e r0eVar = kq7Var.W;
        mf6 mf6Var = u;
        if (r0eVar != null) {
            mf6Var.b("actionsProvider != null", new Object[0]);
            int[] b = kof.b(r0eVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = kof.a(r0eVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    qo7 qo7Var = (qo7) obj;
                    String str = qo7Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new fp7(qo7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), qo7Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            mf6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = kq7Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                gp7 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = kq7Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            gp7 gp7Var = (gp7) obj3;
            if (gp7Var != null) {
                rp7Var.b.add(gp7Var);
            }
        }
        sp7 sp7Var = new sp7();
        sp7Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            sp7Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            sp7Var.f = mediaSessionCompat$Token;
        }
        rp7Var.i(sp7Var);
        notificationManager.notify("castMediaNotification", 1, rp7Var.b());
    }
}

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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hfh {
    public static final jr6 u = new jr6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final w38 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final iq2 i;
    public final Resources j;
    public s11 k;
    public y4b l;
    public s28 m;
    public s28 n;
    public s28 o;
    public s28 p;
    public s28 q;
    public s28 r;
    public s28 s;
    public s28 t;

    public hfh(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        jr6 jr6Var = gg1.l;
        t2h.e("Must be called from the main thread.");
        gg1 gg1Var = gg1.n;
        t2h.h(gg1Var);
        t2h.e("Must be called from the main thread.");
        jg1 jg1Var = gg1Var.e;
        t2h.h(jg1Var);
        hg1 hg1Var = jg1Var.f;
        t2h.h(hg1Var);
        w38 w38Var = hg1Var.d;
        t2h.h(w38Var);
        this.c = w38Var;
        hg1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), hg1Var.a);
        String str = w38Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = w38Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(w38Var.L);
        this.i = new iq2(context.getApplicationContext(), new ky5(1, dimensionPixelSize, dimensionPixelSize));
        if (p2h.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        nfh.a(pbh.y0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final s28 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        w38 w38Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    s28 s28Var = this.r;
                    if (s28Var != null) {
                        return s28Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    jr6 jr6Var = brh.a;
                    int i3 = w38Var.H;
                    if (j == 10000) {
                        i3 = w38Var.I;
                    } else if (j == 30000) {
                        i3 = w38Var.J;
                    }
                    int i4 = w38Var.V;
                    if (j == 10000) {
                        i4 = w38Var.W;
                    } else if (j == 30000) {
                        i4 = w38Var.X;
                    }
                    s28 b = new r28(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.c;
                    s28 s28Var2 = this.o;
                    if (s28Var2 != null) {
                        return s28Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    s28 b2 = new r28(w38Var.r, pendingIntent, resources.getString(w38Var.Q)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.d;
                    s28 s28Var3 = this.p;
                    if (s28Var3 != null) {
                        return s28Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    s28 b3 = new r28(w38Var.s, pendingIntent, resources.getString(w38Var.R)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    s28 s28Var4 = this.t;
                    if (s28Var4 != null) {
                        return s28Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    s28 b4 = new r28(w38Var.K, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(w38Var.Y)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    s28 s28Var5 = this.s;
                    if (s28Var5 != null) {
                        return s28Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    s28 b5 = new r28(w38Var.K, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(w38Var.Y, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    s11 s11Var = this.k;
                    int i5 = s11Var.b;
                    if (!s11Var.a) {
                        s28 s28Var6 = this.m;
                        if (s28Var6 != null) {
                            return s28Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        s28 b6 = new r28(w38Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(w38Var.P)).b();
                        this.m = b6;
                        return b6;
                    }
                    s28 s28Var7 = this.n;
                    if (s28Var7 != null) {
                        return s28Var7;
                    }
                    if (i5 == 2) {
                        i = w38Var.f;
                        i2 = w38Var.N;
                    } else {
                        i = w38Var.h;
                        i2 = w38Var.O;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    s28 b7 = new r28(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    s28 s28Var8 = this.q;
                    if (s28Var8 != null) {
                        return s28Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    jr6 jr6Var2 = brh.a;
                    int i6 = w38Var.w;
                    if (j == 10000) {
                        i6 = w38Var.x;
                    } else if (j == 30000) {
                        i6 = w38Var.y;
                    }
                    int i7 = w38Var.S;
                    if (j == 10000) {
                        i7 = w38Var.T;
                    } else if (j == 30000) {
                        i7 = w38Var.U;
                    }
                    s28 b8 = new r28(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        jr6 jr6Var3 = u;
        Log.e(jr6Var3.a, jr6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        s28 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        y4b y4bVar = this.l;
        Bitmap bitmap = y4bVar == null ? null : (Bitmap) y4bVar.c;
        Context context = this.a;
        d38 d38Var = new d38(context, "cast_media_notification");
        d38Var.g(bitmap);
        w38 w38Var = this.c;
        d38Var.F.icon = w38Var.e;
        d38Var.e = d38.c((String) this.k.f);
        int i = 0;
        d38Var.f = d38.c(this.j.getString(w38Var.M, (String) this.k.g));
        d38Var.f(2, true);
        d38Var.k = false;
        d38Var.x = 1;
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
                    for (Intent a2 = v0h.a(context, component); a2 != null; a2 = v0h.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                ujd.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            d38Var.g = activities;
        }
        m3g m3gVar = w38Var.Z;
        jr6 jr6Var = u;
        if (m3gVar != null) {
            jr6Var.b("actionsProvider != null", new Object[0]);
            int[] b = brh.b(m3gVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = brh.a(m3gVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    b28 b28Var = (b28) obj;
                    String str = b28Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new r28(b28Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), b28Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            jr6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = w38Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                s28 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = w38Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            s28 s28Var = (s28) obj3;
            if (s28Var != null) {
                d38Var.b.add(s28Var);
            }
        }
        e38 e38Var = new e38();
        e38Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            e38Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            e38Var.f = mediaSessionCompat$Token;
        }
        d38Var.i(e38Var);
        notificationManager.notify("castMediaNotification", 1, d38Var.b());
    }
}

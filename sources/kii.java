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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kii {
    public static final ii6 u = new ii6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final cu7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final hm2 i;
    public final Resources j;
    public h01 k;
    public rpg l;
    public ys7 m;
    public ys7 n;
    public ys7 o;
    public ys7 p;
    public ys7 q;
    public ys7 r;
    public ys7 s;
    public ys7 t;

    public kii(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        ii6 ii6Var = ke1.l;
        z6i.e("Must be called from the main thread.");
        ke1 ke1Var = ke1.n;
        z6i.h(ke1Var);
        z6i.e("Must be called from the main thread.");
        ne1 ne1Var = ke1Var.e;
        z6i.h(ne1Var);
        le1 le1Var = ne1Var.f;
        z6i.h(le1Var);
        cu7 cu7Var = le1Var.d;
        z6i.h(cu7Var);
        this.c = cu7Var;
        le1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), le1Var.a);
        String str = cu7Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = cu7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(cu7Var.L);
        this.i = new hm2(context.getApplicationContext(), new sp5(1, dimensionPixelSize, dimensionPixelSize));
        if (s6i.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        qii.a(sei.y0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ys7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        cu7 cu7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    ys7 ys7Var = this.r;
                    if (ys7Var != null) {
                        return ys7Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    ii6 ii6Var = cui.a;
                    int i3 = cu7Var.H;
                    if (j == 10000) {
                        i3 = cu7Var.I;
                    } else if (j == 30000) {
                        i3 = cu7Var.J;
                    }
                    int i4 = cu7Var.V;
                    if (j == 10000) {
                        i4 = cu7Var.W;
                    } else if (j == 30000) {
                        i4 = cu7Var.X;
                    }
                    ys7 b = new xs7(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.b;
                    ys7 ys7Var2 = this.o;
                    if (ys7Var2 != null) {
                        return ys7Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    ys7 b2 = new xs7(cu7Var.r, pendingIntent, resources.getString(cu7Var.Q)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.c;
                    ys7 ys7Var3 = this.p;
                    if (ys7Var3 != null) {
                        return ys7Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    ys7 b3 = new xs7(cu7Var.s, pendingIntent, resources.getString(cu7Var.R)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    ys7 ys7Var4 = this.t;
                    if (ys7Var4 != null) {
                        return ys7Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    ys7 b4 = new xs7(cu7Var.K, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(cu7Var.Y)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    ys7 ys7Var5 = this.s;
                    if (ys7Var5 != null) {
                        return ys7Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    ys7 b5 = new xs7(cu7Var.K, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(cu7Var.Y, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    h01 h01Var = this.k;
                    int i5 = h01Var.d;
                    if (!h01Var.a) {
                        ys7 ys7Var6 = this.m;
                        if (ys7Var6 != null) {
                            return ys7Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        ys7 b6 = new xs7(cu7Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(cu7Var.P)).b();
                        this.m = b6;
                        return b6;
                    }
                    ys7 ys7Var7 = this.n;
                    if (ys7Var7 != null) {
                        return ys7Var7;
                    }
                    if (i5 == 2) {
                        i = cu7Var.f;
                        i2 = cu7Var.N;
                    } else {
                        i = cu7Var.h;
                        i2 = cu7Var.O;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    ys7 b7 = new xs7(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    ys7 ys7Var8 = this.q;
                    if (ys7Var8 != null) {
                        return ys7Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    ii6 ii6Var2 = cui.a;
                    int i6 = cu7Var.w;
                    if (j == 10000) {
                        i6 = cu7Var.x;
                    } else if (j == 30000) {
                        i6 = cu7Var.y;
                    }
                    int i7 = cu7Var.S;
                    if (j == 10000) {
                        i7 = cu7Var.T;
                    } else if (j == 30000) {
                        i7 = cu7Var.U;
                    }
                    ys7 b8 = new xs7(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        ii6 ii6Var3 = u;
        Log.e(ii6Var3.a, ii6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        ys7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        rpg rpgVar = this.l;
        Bitmap bitmap = rpgVar == null ? null : (Bitmap) rpgVar.c;
        Context context = this.a;
        jt7 jt7Var = new jt7(context, "cast_media_notification");
        jt7Var.g(bitmap);
        cu7 cu7Var = this.c;
        jt7Var.F.icon = cu7Var.e;
        jt7Var.e = jt7.c((String) this.k.f);
        int i = 0;
        jt7Var.f = jt7.c(this.j.getString(cu7Var.M, (String) this.k.g));
        jt7Var.f(2, true);
        jt7Var.k = false;
        jt7Var.x = 1;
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
                    for (Intent a2 = x4i.a(context, component); a2 != null; a2 = x4i.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                une.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            jt7Var.g = activities;
        }
        r6h r6hVar = cu7Var.Z;
        ii6 ii6Var = u;
        if (r6hVar != null) {
            ii6Var.b("actionsProvider != null", new Object[0]);
            int[] b = cui.b(r6hVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = cui.a(r6hVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    is7 is7Var = (is7) obj;
                    String str = is7Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new xs7(is7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), is7Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            ii6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = cu7Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                ys7 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = cu7Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            ys7 ys7Var = (ys7) obj3;
            if (ys7Var != null) {
                jt7Var.b.add(ys7Var);
            }
        }
        kt7 kt7Var = new kt7();
        kt7Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            kt7Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            kt7Var.f = mediaSessionCompat$Token;
        }
        jt7Var.i(kt7Var);
        notificationManager.notify("castMediaNotification", 1, jt7Var.b());
    }
}

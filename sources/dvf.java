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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dvf {
    public static final jq6 u = new jq6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final b38 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final pp2 i;
    public final Resources j;
    public z01 k;
    public hsa l;
    public x18 m;
    public x18 n;
    public x18 o;
    public x18 p;
    public x18 q;
    public x18 r;
    public x18 s;
    public x18 t;

    public dvf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        jq6 jq6Var = nf1.l;
        mif.e("Must be called from the main thread.");
        nf1 nf1Var = nf1.n;
        mif.h(nf1Var);
        mif.e("Must be called from the main thread.");
        qf1 qf1Var = nf1Var.e;
        mif.h(qf1Var);
        of1 of1Var = qf1Var.f;
        mif.h(of1Var);
        b38 b38Var = of1Var.d;
        mif.h(b38Var);
        this.c = b38Var;
        of1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), of1Var.a);
        String str = b38Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = b38Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(b38Var.L);
        this.i = new pp2(context.getApplicationContext(), new ox5(1, dimensionPixelSize, dimensionPixelSize));
        if (iif.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        jvf.a(krf.y0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final x18 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        b38 b38Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    x18 x18Var = this.r;
                    if (x18Var != null) {
                        return x18Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    jq6 jq6Var = x6g.a;
                    int i3 = b38Var.H;
                    if (j == 10000) {
                        i3 = b38Var.I;
                    } else if (j == 30000) {
                        i3 = b38Var.J;
                    }
                    int i4 = b38Var.V;
                    if (j == 10000) {
                        i4 = b38Var.W;
                    } else if (j == 30000) {
                        i4 = b38Var.X;
                    }
                    x18 b = new w18(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.c;
                    x18 x18Var2 = this.o;
                    if (x18Var2 != null) {
                        return x18Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    x18 b2 = new w18(b38Var.r, pendingIntent, resources.getString(b38Var.Q)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.d;
                    x18 x18Var3 = this.p;
                    if (x18Var3 != null) {
                        return x18Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    x18 b3 = new w18(b38Var.s, pendingIntent, resources.getString(b38Var.R)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    x18 x18Var4 = this.t;
                    if (x18Var4 != null) {
                        return x18Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    x18 b4 = new w18(b38Var.K, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(b38Var.Y)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    x18 x18Var5 = this.s;
                    if (x18Var5 != null) {
                        return x18Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    x18 b5 = new w18(b38Var.K, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(b38Var.Y, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    z01 z01Var = this.k;
                    int i5 = z01Var.b;
                    if (!z01Var.a) {
                        x18 x18Var6 = this.m;
                        if (x18Var6 != null) {
                            return x18Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        x18 b6 = new w18(b38Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(b38Var.P)).b();
                        this.m = b6;
                        return b6;
                    }
                    x18 x18Var7 = this.n;
                    if (x18Var7 != null) {
                        return x18Var7;
                    }
                    if (i5 == 2) {
                        i = b38Var.f;
                        i2 = b38Var.N;
                    } else {
                        i = b38Var.h;
                        i2 = b38Var.O;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    x18 b7 = new w18(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    x18 x18Var8 = this.q;
                    if (x18Var8 != null) {
                        return x18Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    jq6 jq6Var2 = x6g.a;
                    int i6 = b38Var.w;
                    if (j == 10000) {
                        i6 = b38Var.x;
                    } else if (j == 30000) {
                        i6 = b38Var.y;
                    }
                    int i7 = b38Var.S;
                    if (j == 10000) {
                        i7 = b38Var.T;
                    } else if (j == 30000) {
                        i7 = b38Var.U;
                    }
                    x18 b8 = new w18(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        jq6 jq6Var3 = u;
        Log.e(jq6Var3.a, jq6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        x18 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        hsa hsaVar = this.l;
        Bitmap bitmap = hsaVar == null ? null : (Bitmap) hsaVar.c;
        Context context = this.a;
        i28 i28Var = new i28(context, "cast_media_notification");
        i28Var.g(bitmap);
        b38 b38Var = this.c;
        i28Var.F.icon = b38Var.e;
        i28Var.e = i28.c((String) this.k.f);
        int i = 0;
        i28Var.f = i28.c(this.j.getString(b38Var.M, (String) this.k.g));
        i28Var.f(2, true);
        i28Var.k = false;
        i28Var.x = 1;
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
                    for (Intent a2 = mgf.a(context, component); a2 != null; a2 = mgf.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                wzb.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            i28Var.g = activities;
        }
        fje fjeVar = b38Var.Z;
        jq6 jq6Var = u;
        if (fjeVar != null) {
            jq6Var.b("actionsProvider != null", new Object[0]);
            int[] b = x6g.b(fjeVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = x6g.a(fjeVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    g18 g18Var = (g18) obj;
                    String str = g18Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new w18(g18Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), g18Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            jq6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = b38Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                x18 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = b38Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            x18 x18Var = (x18) obj3;
            if (x18Var != null) {
                i28Var.b.add(x18Var);
            }
        }
        j28 j28Var = new j28();
        j28Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            j28Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            j28Var.f = mediaSessionCompat$Token;
        }
        i28Var.i(j28Var);
        notificationManager.notify("castMediaNotification", 1, i28Var.b());
    }
}

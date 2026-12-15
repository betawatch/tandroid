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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ukf {
    public static final cl6 u = new cl6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final yw7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final mo2 i;
    public final Resources j;
    public j01 k;
    public fza l;
    public uv7 m;
    public uv7 n;
    public uv7 o;
    public uv7 p;
    public uv7 q;
    public uv7 r;
    public uv7 s;
    public uv7 t;

    public ukf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        cl6 cl6Var = we1.l;
        l7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        l7f.h(we1Var);
        l7f.e("Must be called from the main thread.");
        ze1 ze1Var = we1Var.e;
        l7f.h(ze1Var);
        xe1 xe1Var = ze1Var.f;
        l7f.h(xe1Var);
        yw7 yw7Var = xe1Var.d;
        l7f.h(yw7Var);
        this.c = yw7Var;
        xe1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), xe1Var.a);
        String str = yw7Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = yw7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(yw7Var.I);
        this.i = new mo2(context.getApplicationContext(), new rs5(1, dimensionPixelSize, dimensionPixelSize));
        if (g7f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        alf.a(chf.v0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final uv7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        yw7 yw7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    uv7 uv7Var = this.r;
                    if (uv7Var != null) {
                        return uv7Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    cl6 cl6Var = pwf.a;
                    int i3 = yw7Var.E;
                    if (j == 10000) {
                        i3 = yw7Var.F;
                    } else if (j == 30000) {
                        i3 = yw7Var.G;
                    }
                    int i4 = yw7Var.S;
                    if (j == 10000) {
                        i4 = yw7Var.T;
                    } else if (j == 30000) {
                        i4 = yw7Var.U;
                    }
                    uv7 b = new tv7(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.c;
                    uv7 uv7Var2 = this.o;
                    if (uv7Var2 != null) {
                        return uv7Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    uv7 b2 = new tv7(yw7Var.r, pendingIntent, resources.getString(yw7Var.N)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.d;
                    uv7 uv7Var3 = this.p;
                    if (uv7Var3 != null) {
                        return uv7Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    uv7 b3 = new tv7(yw7Var.s, pendingIntent, resources.getString(yw7Var.O)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    uv7 uv7Var4 = this.t;
                    if (uv7Var4 != null) {
                        return uv7Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    uv7 b4 = new tv7(yw7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(yw7Var.V)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    uv7 uv7Var5 = this.s;
                    if (uv7Var5 != null) {
                        return uv7Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    uv7 b5 = new tv7(yw7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(yw7Var.V, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    j01 j01Var = this.k;
                    int i5 = j01Var.b;
                    if (!j01Var.a) {
                        uv7 uv7Var6 = this.m;
                        if (uv7Var6 != null) {
                            return uv7Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        uv7 b6 = new tv7(yw7Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(yw7Var.M)).b();
                        this.m = b6;
                        return b6;
                    }
                    uv7 uv7Var7 = this.n;
                    if (uv7Var7 != null) {
                        return uv7Var7;
                    }
                    if (i5 == 2) {
                        i = yw7Var.f;
                        i2 = yw7Var.K;
                    } else {
                        i = yw7Var.h;
                        i2 = yw7Var.L;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    uv7 b7 = new tv7(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    uv7 uv7Var8 = this.q;
                    if (uv7Var8 != null) {
                        return uv7Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    cl6 cl6Var2 = pwf.a;
                    int i6 = yw7Var.w;
                    if (j == 10000) {
                        i6 = yw7Var.x;
                    } else if (j == 30000) {
                        i6 = yw7Var.y;
                    }
                    int i7 = yw7Var.P;
                    if (j == 10000) {
                        i7 = yw7Var.Q;
                    } else if (j == 30000) {
                        i7 = yw7Var.R;
                    }
                    uv7 b8 = new tv7(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        cl6 cl6Var3 = u;
        Log.e(cl6Var3.a, cl6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        uv7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        fza fzaVar = this.l;
        Bitmap bitmap = fzaVar == null ? null : (Bitmap) fzaVar.b;
        Context context = this.a;
        fw7 fw7Var = new fw7(context, "cast_media_notification");
        fw7Var.g(bitmap);
        yw7 yw7Var = this.c;
        fw7Var.F.icon = yw7Var.e;
        fw7Var.e = fw7.c((String) this.k.f);
        int i = 0;
        fw7Var.f = fw7.c(this.j.getString(yw7Var.J, (String) this.k.g));
        fw7Var.f(2, true);
        fw7Var.k = false;
        fw7Var.x = 1;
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
                    for (Intent a2 = t5f.a(context, component); a2 != null; a2 = t5f.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                trb.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            fw7Var.g = activities;
        }
        x8e x8eVar = yw7Var.W;
        cl6 cl6Var = u;
        if (x8eVar != null) {
            cl6Var.b("actionsProvider != null", new Object[0]);
            int[] b = pwf.b(x8eVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = pwf.a(x8eVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    ev7 ev7Var = (ev7) obj;
                    String str = ev7Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new tv7(ev7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), ev7Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            cl6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = yw7Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                uv7 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = yw7Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            uv7 uv7Var = (uv7) obj3;
            if (uv7Var != null) {
                fw7Var.b.add(uv7Var);
            }
        }
        gw7 gw7Var = new gw7();
        gw7Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            gw7Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            gw7Var.f = mediaSessionCompat$Token;
        }
        fw7Var.i(gw7Var);
        notificationManager.notify("castMediaNotification", 1, fw7Var.b());
    }
}

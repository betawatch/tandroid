// default package

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.support.v4.media.session.f;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.framework.ReconnectionService;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pti {
    public static final ii6 v = new ii6("MediaSessionManager", null);
    public final Context a;
    public final ne1 b;
    public final eqg c;
    public final tda d;
    public final cu7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final hm2 h;
    public final hm2 i;
    public final kii j;
    public final od9 k;
    public final cgg l;
    public final hoi m;
    public ie9 n;
    public CastDevice o;
    public f17 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public pti(Context context, ne1 ne1Var, eqg eqgVar) {
        cu7 cu7Var;
        this.a = context;
        this.b = ne1Var;
        this.c = eqgVar;
        ii6 ii6Var = ke1.l;
        z6i.e("Must be called from the main thread.");
        ke1 ke1Var = ke1.n;
        kii kiiVar = null;
        this.d = ke1Var != null ? ke1Var.b() : null;
        le1 le1Var = ne1Var.f;
        this.e = le1Var == null ? null : le1Var.d;
        this.m = new hoi(this, (byte) 2);
        String str = le1Var == null ? null : le1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = le1Var == null ? null : le1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        hm2 hm2Var = new hm2(context);
        this.h = hm2Var;
        hm2Var.f = new y6g((Object) this, (byte) 12);
        hm2 hm2Var2 = new hm2(context);
        this.i = hm2Var2;
        hm2Var2.f = new w6b((Object) this, (byte) 22);
        this.k = new od9(Looper.getMainLooper(), (byte) 3);
        ii6 ii6Var2 = kii.u;
        le1 le1Var2 = ne1Var.f;
        if (le1Var2 != null && (cu7Var = le1Var2.d) != null) {
            r6h r6hVar = cu7Var.Z;
            if (r6hVar != null) {
                ArrayList a = cui.a(r6hVar);
                int[] b = cui.b(r6hVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(ii6Var2.a, ii6Var2.d(js7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(ii6Var2.a, ii6Var2.d(js7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(ii6Var2.a, ii6Var2.d(js7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(ii6Var2.a, ii6Var2.d(js7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            kiiVar = new kii(context);
        }
        this.j = kiiVar;
        this.l = new cgg(this, (byte) 12);
    }

    public final void a(ie9 ie9Var, CastDevice castDevice) {
        ComponentName componentName;
        ne1 ne1Var = this.b;
        le1 le1Var = ne1Var == null ? null : ne1Var.f;
        if (this.q || ne1Var == null || le1Var == null || this.e == null || ie9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = ie9Var;
        ie9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        if (le1Var.f) {
            f17 f17Var = new f17(context, "CastMediaSession", componentName, broadcast);
            this.p = f17Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                cu cuVar = MediaMetadataCompat.d;
                if (cuVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) cuVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    qf6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    f17Var.q0(new MediaMetadataCompat(bundle));
                }
            }
            f17Var.m0(new en7(this, (byte) 2), null);
            f17Var.k0(true);
            this.c.T(f17Var);
        }
        this.q = true;
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        MediaInfo d;
        dx6 dx6Var;
        boolean z;
        boolean z2;
        h01 h01Var;
        Uri uri;
        rpg rpgVar;
        vx6 c;
        MediaInfo mediaInfo;
        ie9 ie9Var = this.n;
        if (ie9Var != null) {
            int s = ie9Var.s();
            MediaInfo d2 = ie9Var.d();
            if (ie9Var.k() && (c = ie9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!ie9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                kii kiiVar = this.j;
                if (kiiVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    ie9 ie9Var2 = this.n;
                    f17 f17Var = this.p;
                    if (castDevice != null && ie9Var2 != null && f17Var != null && (d = ie9Var2.d()) != null && (dx6Var = d.d) != null) {
                        ArrayList arrayList = dx6Var.a;
                        y37 e = ie9Var2.e();
                        if (e != null) {
                            int i = e.J;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = ie9Var2.f() == 2;
                                int i2 = d.b;
                                dx6.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = dx6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                h01 h01Var2 = new h01(z3, i2, string, str, ((s07) f17Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                h01Var = kiiVar.k;
                                if (h01Var != null || z4 != h01Var.a || i2 != h01Var.d || !se1.d(string, (String) h01Var.f) || !se1.d(str, (String) h01Var.g) || z5 != h01Var.b || z6 != h01Var.c) {
                                    kiiVar.k = h01Var2;
                                    kiiVar.b();
                                }
                                rpg rpgVar2 = new rpg((arrayList != null || arrayList.isEmpty()) ? null : (p6g) arrayList.get(0));
                                uri = (Uri) rpgVar2.b;
                                rpgVar = kiiVar.l;
                                if (rpgVar != null || !se1.d(uri, (Uri) rpgVar.b)) {
                                    hm2 hm2Var = kiiVar.i;
                                    mqg mqgVar = new mqg();
                                    mqgVar.b = kiiVar;
                                    mqgVar.a = rpgVar2;
                                    hm2Var.f = mqgVar;
                                    hm2Var.O(uri);
                                }
                            } else {
                                Integer num = (Integer) e.R.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.K.size() + (-1);
                                    z2 = z7;
                                    if (ie9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    dx6.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = dx6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    h01 h01Var22 = new h01(z3, i22, string2, str2, ((s07) f17Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    h01Var = kiiVar.k;
                                    if (h01Var != null) {
                                    }
                                    kiiVar.k = h01Var22;
                                    kiiVar.b();
                                    rpg rpgVar22 = new rpg((arrayList != null || arrayList.isEmpty()) ? null : (p6g) arrayList.get(0));
                                    uri = (Uri) rpgVar22.b;
                                    rpgVar = kiiVar.l;
                                    if (rpgVar != null) {
                                    }
                                    hm2 hm2Var2 = kiiVar.i;
                                    mqg mqgVar2 = new mqg();
                                    mqgVar2.b = kiiVar;
                                    mqgVar2.a = rpgVar22;
                                    hm2Var2.f = mqgVar2;
                                    hm2Var2.O(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (ie9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        dx6.d(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = dx6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        h01 h01Var222 = new h01(z3, i222, string22, str22, ((s07) f17Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        h01Var = kiiVar.k;
                        if (h01Var != null) {
                        }
                        kiiVar.k = h01Var222;
                        kiiVar.b();
                        rpg rpgVar222 = new rpg((arrayList != null || arrayList.isEmpty()) ? null : (p6g) arrayList.get(0));
                        uri = (Uri) rpgVar222.b;
                        rpgVar = kiiVar.l;
                        if (rpgVar != null) {
                        }
                        hm2 hm2Var22 = kiiVar.i;
                        mqg mqgVar22 = new mqg();
                        mqgVar22.b = kiiVar;
                        mqgVar22.a = rpgVar222;
                        hm2Var22.f = mqgVar22;
                        hm2Var22.O(uri);
                    }
                }
                if (ie9Var.k()) {
                    return;
                }
                g(true);
            }
        }
    }

    public final long c(String str, int i, Bundle bundle) {
        long j;
        int hashCode = str.hashCode();
        if (hashCode != -945151566) {
            if (hashCode != -945080078) {
                if (hashCode == 235550565 && str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    int i2 = 3;
                    if (i == 3) {
                        j = 514;
                    } else {
                        i2 = i;
                        j = 512;
                    }
                    if (i2 != 2) {
                        return j;
                    }
                    return 516L;
                }
            } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                ie9 ie9Var = this.n;
                if (ie9Var != null && ie9Var.h()) {
                    y37 e = ie9Var.e();
                    z6i.h(e);
                    if ((e.n & 128) != 0 || e.J != 0) {
                        return 16L;
                    }
                    Integer num = (Integer) e.R.get(e.c);
                    if (num != null && num.intValue() > 0) {
                        return 16L;
                    }
                }
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
                return 0L;
            }
        } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
            ie9 ie9Var2 = this.n;
            if (ie9Var2 != null && ie9Var2.h()) {
                y37 e2 = ie9Var2.e();
                z6i.h(e2);
                if ((e2.n & 64) != 0 || e2.J != 0) {
                    return 32L;
                }
                Integer num2 = (Integer) e2.R.get(e2.c);
                if (num2 != null && num2.intValue() < e2.K.size() - 1) {
                    return 32L;
                }
            }
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        return 0L;
    }

    public final Uri d(dx6 dx6Var) {
        le1 le1Var = this.b.f;
        if (le1Var != null) {
            le1Var.b();
        }
        ArrayList arrayList = dx6Var.a;
        p6g p6gVar = (arrayList == null || arrayList.isEmpty()) ? null : (p6g) dx6Var.a.get(0);
        if (p6gVar == null) {
            return null;
        }
        return p6gVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        f17 f17Var = this.p;
        if (f17Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        f17 f17Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (f17Var2 != null && (metadata = ((a) ((nw3) f17Var2.c).b).a.getMetadata()) != null) {
            cu cuVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        gx6 gx6Var = mediaMetadataCompat == null ? new gx6() : new gx6(mediaMetadataCompat);
        gx6Var.h(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        f17Var.q0(new MediaMetadataCompat(gx6Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, is7 is7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        cu7 cu7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && cu7Var != null) {
                        long j = cu7Var.c;
                        ii6 ii6Var = cui.a;
                        int i = cu7Var.V;
                        if (j == 10000) {
                            i = cu7Var.W;
                        } else if (j == 30000) {
                            i = cu7Var.X;
                        }
                        int i2 = cu7Var.H;
                        if (j == 10000) {
                            i2 = cu7Var.I;
                        } else if (j == 30000) {
                            i2 = cu7Var.J;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                qf6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_REWIND, string, i2, null);
                                this.s = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                    fVar.a(customAction4);
                                    break;
                                }
                            }
                        } else {
                            qf6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (is7Var != null) {
                    String str2 = is7Var.c;
                    int i3 = is7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                qf6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            qf6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        qf6.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && cu7Var != null) {
                        String string2 = context.getResources().getString(cu7Var.Y);
                        int i4 = cu7Var.K;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                qf6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            qf6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (is7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && cu7Var != null) {
                        String string3 = context.getResources().getString(cu7Var.Y);
                        int i5 = cu7Var.K;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                qf6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            qf6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (is7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && cu7Var != null) {
                        long j2 = cu7Var.c;
                        ii6 ii6Var2 = cui.a;
                        int i6 = cu7Var.S;
                        if (j2 == 10000) {
                            i6 = cu7Var.T;
                        } else if (j2 == 30000) {
                            i6 = cu7Var.U;
                        }
                        int i7 = cu7Var.w;
                        if (j2 == 10000) {
                            i7 = cu7Var.x;
                        } else if (j2 == 30000) {
                            i7 = cu7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                qf6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            qf6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (is7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (is7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            od9 od9Var = this.k;
            cgg cggVar = this.l;
            if (cggVar != null) {
                od9Var.removeCallbacks(cggVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    od9Var.postDelayed(cggVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        kii kiiVar = this.j;
        if (kiiVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            hm2 hm2Var = kiiVar.i;
            hm2Var.P();
            hm2Var.f = null;
            NotificationManager notificationManager = kiiVar.b;
            if (notificationManager != null) {
                notificationManager.cancel("castMediaNotification", 1);
            }
        }
    }

    public final void i() {
        if (this.b.h) {
            this.k.removeCallbacks(this.l);
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            context.stopService(intent);
        }
    }

    public final void j(int i, MediaInfo mediaInfo) {
        PlaybackStateCompat b;
        f17 f17Var;
        dx6 dx6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        f17 f17Var2 = this.p;
        if (f17Var2 != null) {
            s07 s07Var = (s07) f17Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            ie9 ie9Var = this.n;
            cu7 cu7Var = this.e;
            if (ie9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(1.0f, i, (ie9Var.s() == 0 || ie9Var.j()) ? 0L : ie9Var.a());
                if (i == 0) {
                    b = fVar.b();
                } else {
                    r6h r6hVar = cu7Var != null ? cu7Var.Z : null;
                    ie9 ie9Var2 = this.n;
                    long j = (ie9Var2 == null || ie9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (r6hVar != null) {
                        ArrayList a = cui.a(r6hVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                is7 is7Var = (is7) obj;
                                int i4 = size;
                                String str = is7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, is7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (cu7Var != null) {
                        ArrayList arrayList2 = cu7Var.a;
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList2.get(i5);
                            i5++;
                            ArrayList arrayList3 = arrayList2;
                            String str2 = (String) obj2;
                            if (TextUtils.equals(str2, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                i2 = size2;
                                j |= c(str2, i, bundle);
                            } else {
                                i2 = size2;
                                f(fVar, str2, null);
                            }
                            size2 = i2;
                            arrayList2 = arrayList3;
                        }
                    }
                    fVar.e = j;
                    b = fVar.b();
                }
            }
            f17Var2.r0(b);
            if (cu7Var != null && cu7Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (cu7Var != null && cu7Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                s07Var.a.setExtras(bundle);
            }
            if (i == 0) {
                f17Var2.q0(new MediaMetadataCompat(new Bundle()));
                return;
            }
            if (this.n != null) {
                ComponentName componentName = this.f;
                if (componentName == null) {
                    activity = null;
                } else {
                    Intent intent = new Intent();
                    intent.setComponent(componentName);
                    activity = PendingIntent.getActivity(this.a, 0, intent, 201326592);
                }
                if (activity != null) {
                    s07Var.a.setSessionActivity(activity);
                }
            }
            ie9 ie9Var3 = this.n;
            if (ie9Var3 == null || (f17Var = this.p) == null || mediaInfo == null || (dx6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = dx6Var.b;
            long j2 = ie9Var3.j() ? 0L : mediaInfo.e;
            dx6.d(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            dx6.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            f17 f17Var3 = this.p;
            if (f17Var3 == null || (metadata = ((a) ((nw3) f17Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                cu cuVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            gx6 gx6Var = mediaMetadataCompat == null ? new gx6() : new gx6(mediaMetadataCompat);
            gx6Var.i(j2);
            if (string != null) {
                gx6Var.j("android.media.metadata.TITLE", string);
                gx6Var.j("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                gx6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            f17Var.q0(new MediaMetadataCompat(gx6Var.a));
            Uri d = d(dx6Var);
            if (d != null) {
                this.h.O(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(dx6Var);
            if (d2 != null) {
                this.i.O(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

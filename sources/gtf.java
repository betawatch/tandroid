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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gtf {
    public static final ui6 v = new ui6("MediaSessionManager", null);
    public final Context a;
    public final me1 b;
    public final qpd c;
    public final vga d;
    public final xu7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final rn2 h;
    public final rn2 i;
    public final zhf j;
    public final qf9 k;
    public final ppd l;
    public final ynf m;
    public kg9 n;
    public CastDevice o;
    public z17 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public gtf(Context context, me1 me1Var, qpd qpdVar) {
        xu7 xu7Var;
        this.a = context;
        this.b = me1Var;
        this.c = qpdVar;
        ui6 ui6Var = je1.l;
        n4f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        zhf zhfVar = null;
        this.d = je1Var != null ? je1Var.b() : null;
        ke1 ke1Var = me1Var.f;
        this.e = ke1Var == null ? null : ke1Var.d;
        this.m = new ynf(this, (byte) 2);
        String str = ke1Var == null ? null : ke1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = ke1Var == null ? null : ke1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        rn2 rn2Var = new rn2(context);
        this.h = rn2Var;
        rn2Var.f = new egd((Object) this, (byte) 10);
        rn2 rn2Var2 = new rn2(context);
        this.i = rn2Var2;
        rn2Var2.f = new wyd(this);
        this.k = new qf9(Looper.getMainLooper(), (byte) 3);
        ui6 ui6Var2 = zhf.u;
        ke1 ke1Var2 = me1Var.f;
        if (ke1Var2 != null && (xu7Var = ke1Var2.d) != null) {
            c6e c6eVar = xu7Var.W;
            if (c6eVar != null) {
                ArrayList a = ttf.a(c6eVar);
                int[] b = ttf.b(c6eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(ui6Var2.a, ui6Var2.d(et7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(ui6Var2.a, ui6Var2.d(et7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(ui6Var2.a, ui6Var2.d(et7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(ui6Var2.a, ui6Var2.d(et7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            zhfVar = new zhf(context);
        }
        this.j = zhfVar;
        this.l = new ppd((Object) this, (byte) 6);
    }

    public final void a(kg9 kg9Var, CastDevice castDevice) {
        ComponentName componentName;
        me1 me1Var = this.b;
        ke1 ke1Var = me1Var == null ? null : me1Var.f;
        if (this.q || me1Var == null || ke1Var == null || this.e == null || kg9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = kg9Var;
        kg9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = ke1Var.f;
        byte b = 1;
        if (z) {
            z17 z17Var = new z17(context, "CastMediaSession", componentName, broadcast);
            this.p = z17Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                ct ctVar = MediaMetadataCompat.d;
                if (ctVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ctVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    zf6.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    z17Var.s0(new MediaMetadataCompat(bundle));
                }
            }
            z17Var.q0(new ao7(this, b), null);
            z17Var.n0(true);
            this.c.T(z17Var);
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
        ux6 ux6Var;
        boolean z;
        boolean z2;
        zz0 zz0Var;
        Uri uri;
        wqb wqbVar;
        ny6 c;
        MediaInfo mediaInfo;
        kg9 kg9Var = this.n;
        if (kg9Var != null) {
            int s = kg9Var.s();
            MediaInfo d2 = kg9Var.d();
            if (kg9Var.k() && (c = kg9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!kg9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                zhf zhfVar = this.j;
                if (zhfVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    kg9 kg9Var2 = this.n;
                    z17 z17Var = this.p;
                    if (castDevice != null && kg9Var2 != null && z17Var != null && (d = kg9Var2.d()) != null && (ux6Var = d.d) != null) {
                        ArrayList arrayList = ux6Var.a;
                        r47 e = kg9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = kg9Var2.f() == 2;
                                int i2 = d.b;
                                ux6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = ux6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                zz0 zz0Var2 = new zz0(z3, i2, string, str, ((m17) z17Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                zz0Var = zhfVar.k;
                                if (zz0Var != null || z4 != zz0Var.a || i2 != zz0Var.b || !re1.d(string, (String) zz0Var.f) || !re1.d(str, (String) zz0Var.g) || z5 != zz0Var.c || z6 != zz0Var.d) {
                                    zhfVar.k = zz0Var2;
                                    zhfVar.b();
                                }
                                wqb wqbVar2 = new wqb((arrayList != null || arrayList.isEmpty()) ? null : (r5d) arrayList.get(0));
                                uri = (Uri) wqbVar2.b;
                                wqbVar = zhfVar.l;
                                if (wqbVar != null || !re1.d(uri, (Uri) wqbVar.b)) {
                                    rn2 rn2Var = zhfVar.i;
                                    rn2Var.f = new dkb(zhfVar, wqbVar2, (byte) 20);
                                    rn2Var.I(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (kg9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    ux6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = ux6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    zz0 zz0Var22 = new zz0(z3, i22, string2, str2, ((m17) z17Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    zz0Var = zhfVar.k;
                                    if (zz0Var != null) {
                                    }
                                    zhfVar.k = zz0Var22;
                                    zhfVar.b();
                                    wqb wqbVar22 = new wqb((arrayList != null || arrayList.isEmpty()) ? null : (r5d) arrayList.get(0));
                                    uri = (Uri) wqbVar22.b;
                                    wqbVar = zhfVar.l;
                                    if (wqbVar != null) {
                                    }
                                    rn2 rn2Var2 = zhfVar.i;
                                    rn2Var2.f = new dkb(zhfVar, wqbVar22, (byte) 20);
                                    rn2Var2.I(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (kg9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        ux6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = ux6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        zz0 zz0Var222 = new zz0(z3, i222, string22, str22, ((m17) z17Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        zz0Var = zhfVar.k;
                        if (zz0Var != null) {
                        }
                        zhfVar.k = zz0Var222;
                        zhfVar.b();
                        wqb wqbVar222 = new wqb((arrayList != null || arrayList.isEmpty()) ? null : (r5d) arrayList.get(0));
                        uri = (Uri) wqbVar222.b;
                        wqbVar = zhfVar.l;
                        if (wqbVar != null) {
                        }
                        rn2 rn2Var22 = zhfVar.i;
                        rn2Var22.f = new dkb(zhfVar, wqbVar222, (byte) 20);
                        rn2Var22.I(uri);
                    }
                }
                if (kg9Var.k()) {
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
                kg9 kg9Var = this.n;
                if (kg9Var != null && kg9Var.h()) {
                    r47 e = kg9Var.e();
                    n4f.h(e);
                    if ((e.n & 128) != 0 || e.G != 0) {
                        return 16L;
                    }
                    Integer num = (Integer) e.O.get(e.c);
                    if (num != null && num.intValue() > 0) {
                        return 16L;
                    }
                }
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
                return 0L;
            }
        } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
            kg9 kg9Var2 = this.n;
            if (kg9Var2 != null && kg9Var2.h()) {
                r47 e2 = kg9Var2.e();
                n4f.h(e2);
                if ((e2.n & 64) != 0 || e2.G != 0) {
                    return 32L;
                }
                Integer num2 = (Integer) e2.O.get(e2.c);
                if (num2 != null && num2.intValue() < e2.H.size() - 1) {
                    return 32L;
                }
            }
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        return 0L;
    }

    public final Uri d(ux6 ux6Var) {
        ke1 ke1Var = this.b.f;
        if (ke1Var != null) {
            ke1Var.b();
        }
        ArrayList arrayList = ux6Var.a;
        r5d r5dVar = (arrayList == null || arrayList.isEmpty()) ? null : (r5d) ux6Var.a.get(0);
        if (r5dVar == null) {
            return null;
        }
        return r5dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        z17 z17Var = this.p;
        if (z17Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        z17 z17Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (z17Var2 != null && (metadata = ((a) ((cq4) z17Var2.c).b).a.getMetadata()) != null) {
            ct ctVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        xx6 xx6Var = mediaMetadataCompat == null ? new xx6() : new xx6(mediaMetadataCompat);
        xx6Var.h(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        z17Var.s0(new MediaMetadataCompat(xx6Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, dt7 dt7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        xu7 xu7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && xu7Var != null) {
                        long j = xu7Var.c;
                        ui6 ui6Var = ttf.a;
                        int i = xu7Var.S;
                        if (j == 10000) {
                            i = xu7Var.T;
                        } else if (j == 30000) {
                            i = xu7Var.U;
                        }
                        int i2 = xu7Var.E;
                        if (j == 10000) {
                            i2 = xu7Var.F;
                        } else if (j == 30000) {
                            i2 = xu7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                zf6.i("You must specify an icon resource id to build a CustomAction");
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
                            zf6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (dt7Var != null) {
                    String str2 = dt7Var.c;
                    int i3 = dt7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                zf6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            zf6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        zf6.i("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && xu7Var != null) {
                        String string2 = context.getResources().getString(xu7Var.V);
                        int i4 = xu7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                zf6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            zf6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (dt7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && xu7Var != null) {
                        String string3 = context.getResources().getString(xu7Var.V);
                        int i5 = xu7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                zf6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            zf6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (dt7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && xu7Var != null) {
                        long j2 = xu7Var.c;
                        ui6 ui6Var2 = ttf.a;
                        int i6 = xu7Var.P;
                        if (j2 == 10000) {
                            i6 = xu7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = xu7Var.R;
                        }
                        int i7 = xu7Var.w;
                        if (j2 == 10000) {
                            i7 = xu7Var.x;
                        } else if (j2 == 30000) {
                            i7 = xu7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                zf6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            zf6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (dt7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (dt7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            qf9 qf9Var = this.k;
            ppd ppdVar = this.l;
            if (ppdVar != null) {
                qf9Var.removeCallbacks(ppdVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    qf9Var.postDelayed(ppdVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        zhf zhfVar = this.j;
        if (zhfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            rn2 rn2Var = zhfVar.i;
            rn2Var.K();
            rn2Var.f = null;
            NotificationManager notificationManager = zhfVar.b;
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
        z17 z17Var;
        ux6 ux6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        z17 z17Var2 = this.p;
        if (z17Var2 != null) {
            m17 m17Var = (m17) z17Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            kg9 kg9Var = this.n;
            xu7 xu7Var = this.e;
            if (kg9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (kg9Var.s() == 0 || kg9Var.j()) ? 0L : kg9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    c6e c6eVar = xu7Var != null ? xu7Var.W : null;
                    kg9 kg9Var2 = this.n;
                    long j = (kg9Var2 == null || kg9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (c6eVar != null) {
                        ArrayList a = ttf.a(c6eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                dt7 dt7Var = (dt7) obj;
                                int i4 = size;
                                String str = dt7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, dt7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (xu7Var != null) {
                        ArrayList arrayList2 = xu7Var.a;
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
            z17Var2.t0(b);
            if (xu7Var != null && xu7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (xu7Var != null && xu7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                m17Var.a.setExtras(bundle);
            }
            if (i == 0) {
                z17Var2.s0(new MediaMetadataCompat(new Bundle()));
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
                    m17Var.a.setSessionActivity(activity);
                }
            }
            kg9 kg9Var3 = this.n;
            if (kg9Var3 == null || (z17Var = this.p) == null || mediaInfo == null || (ux6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = ux6Var.b;
            long j2 = kg9Var3.j() ? 0L : mediaInfo.e;
            ux6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            ux6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            z17 z17Var3 = this.p;
            if (z17Var3 == null || (metadata = ((a) ((cq4) z17Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                ct ctVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            xx6 xx6Var = mediaMetadataCompat == null ? new xx6() : new xx6(mediaMetadataCompat);
            xx6Var.i(j2);
            if (string != null) {
                xx6Var.j("android.media.metadata.TITLE", string);
                xx6Var.j("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                xx6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            z17Var.s0(new MediaMetadataCompat(xx6Var.a));
            Uri d = d(ux6Var);
            if (d != null) {
                this.h.I(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(ux6Var);
            if (d2 != null) {
                this.i.I(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

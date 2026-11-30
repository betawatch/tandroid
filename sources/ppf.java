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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ppf {
    public static final rg6 v = new rg6("MediaSessionManager", null);
    public final Context a;
    public final nd1 b;
    public final wld c;
    public final uda d;
    public final rr7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final km2 h;
    public final km2 i;
    public final ief j;
    public final qc9 k;
    public final ixd l;
    public final hkf m;
    public kd9 n;
    public CastDevice o;
    public wz6 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public ppf(Context context, nd1 nd1Var, wld wldVar) {
        rr7 rr7Var;
        this.a = context;
        this.b = nd1Var;
        this.c = wldVar;
        rg6 rg6Var = kd1.l;
        r0f.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        ief iefVar = null;
        this.d = kd1Var != null ? kd1Var.b() : null;
        ld1 ld1Var = nd1Var.f;
        this.e = ld1Var == null ? null : ld1Var.d;
        this.m = new hkf(this, (byte) 2);
        String str = ld1Var == null ? null : ld1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = ld1Var == null ? null : ld1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        km2 km2Var = new km2(context);
        this.h = km2Var;
        km2Var.f = new ucd((Object) this, (byte) 9);
        km2 km2Var2 = new km2(context);
        this.i = km2Var2;
        km2Var2.f = new fge(this);
        this.k = new qc9(Looper.getMainLooper(), (byte) 3);
        rg6 rg6Var2 = ief.u;
        ld1 ld1Var2 = nd1Var.f;
        if (ld1Var2 != null && (rr7Var = ld1Var2.d) != null) {
            k2e k2eVar = rr7Var.W;
            if (k2eVar != null) {
                ArrayList a = cqf.a(k2eVar);
                int[] b = cqf.b(k2eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(rg6Var2.a, rg6Var2.d(yp7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(rg6Var2.a, rg6Var2.d(yp7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(rg6Var2.a, rg6Var2.d(yp7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(rg6Var2.a, rg6Var2.d(yp7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            iefVar = new ief(context);
        }
        this.j = iefVar;
        this.l = new ixd((Object) this, (byte) 4);
    }

    public final void a(kd9 kd9Var, CastDevice castDevice) {
        ComponentName componentName;
        nd1 nd1Var = this.b;
        ld1 ld1Var = nd1Var == null ? null : nd1Var.f;
        if (this.q || nd1Var == null || ld1Var == null || this.e == null || kd9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = kd9Var;
        kd9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = ld1Var.f;
        byte b = 1;
        if (z) {
            wz6 wz6Var = new wz6(context, "CastMediaSession", componentName, broadcast);
            this.p = wz6Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                ps psVar = MediaMetadataCompat.d;
                if (psVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) psVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    wd6.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    wz6Var.o0(new MediaMetadataCompat(bundle));
                }
            }
            wz6Var.l0(new zl7(this, b), null);
            wz6Var.j0(true);
            this.c.T(wz6Var);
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
        sv6 sv6Var;
        boolean z;
        boolean z2;
        bz0 bz0Var;
        Uri uri;
        gbb gbbVar;
        lw6 c;
        MediaInfo mediaInfo;
        kd9 kd9Var = this.n;
        if (kd9Var != null) {
            int s = kd9Var.s();
            MediaInfo d2 = kd9Var.d();
            if (kd9Var.k() && (c = kd9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!kd9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                ief iefVar = this.j;
                if (iefVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    kd9 kd9Var2 = this.n;
                    wz6 wz6Var = this.p;
                    if (castDevice != null && kd9Var2 != null && wz6Var != null && (d = kd9Var2.d()) != null && (sv6Var = d.d) != null) {
                        ArrayList arrayList = sv6Var.a;
                        o27 e = kd9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = kd9Var2.f() == 2;
                                int i2 = d.b;
                                sv6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = sv6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                bz0 bz0Var2 = new bz0(z3, i2, string, str, ((jz6) wz6Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                bz0Var = iefVar.k;
                                if (bz0Var != null || z4 != bz0Var.a || i2 != bz0Var.b || !sd1.d(string, (String) bz0Var.f) || !sd1.d(str, (String) bz0Var.g) || z5 != bz0Var.c || z6 != bz0Var.d) {
                                    iefVar.k = bz0Var2;
                                    iefVar.b();
                                }
                                gbb gbbVar2 = new gbb((arrayList != null || arrayList.isEmpty()) ? null : (z1d) arrayList.get(0));
                                uri = (Uri) gbbVar2.b;
                                gbbVar = iefVar.l;
                                if (gbbVar != null || !sd1.d(uri, (Uri) gbbVar.b)) {
                                    km2 km2Var = iefVar.i;
                                    km2Var.f = new ylc(iefVar, gbbVar2, (byte) 16);
                                    km2Var.I(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (kd9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    sv6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = sv6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    bz0 bz0Var22 = new bz0(z3, i22, string2, str2, ((jz6) wz6Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    bz0Var = iefVar.k;
                                    if (bz0Var != null) {
                                    }
                                    iefVar.k = bz0Var22;
                                    iefVar.b();
                                    gbb gbbVar22 = new gbb((arrayList != null || arrayList.isEmpty()) ? null : (z1d) arrayList.get(0));
                                    uri = (Uri) gbbVar22.b;
                                    gbbVar = iefVar.l;
                                    if (gbbVar != null) {
                                    }
                                    km2 km2Var2 = iefVar.i;
                                    km2Var2.f = new ylc(iefVar, gbbVar22, (byte) 16);
                                    km2Var2.I(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (kd9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        sv6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = sv6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        bz0 bz0Var222 = new bz0(z3, i222, string22, str22, ((jz6) wz6Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        bz0Var = iefVar.k;
                        if (bz0Var != null) {
                        }
                        iefVar.k = bz0Var222;
                        iefVar.b();
                        gbb gbbVar222 = new gbb((arrayList != null || arrayList.isEmpty()) ? null : (z1d) arrayList.get(0));
                        uri = (Uri) gbbVar222.b;
                        gbbVar = iefVar.l;
                        if (gbbVar != null) {
                        }
                        km2 km2Var22 = iefVar.i;
                        km2Var22.f = new ylc(iefVar, gbbVar222, (byte) 16);
                        km2Var22.I(uri);
                    }
                }
                if (kd9Var.k()) {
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
                kd9 kd9Var = this.n;
                if (kd9Var != null && kd9Var.h()) {
                    o27 e = kd9Var.e();
                    r0f.h(e);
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
            kd9 kd9Var2 = this.n;
            if (kd9Var2 != null && kd9Var2.h()) {
                o27 e2 = kd9Var2.e();
                r0f.h(e2);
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

    public final Uri d(sv6 sv6Var) {
        ld1 ld1Var = this.b.f;
        if (ld1Var != null) {
            ld1Var.b();
        }
        ArrayList arrayList = sv6Var.a;
        z1d z1dVar = (arrayList == null || arrayList.isEmpty()) ? null : (z1d) sv6Var.a.get(0);
        if (z1dVar == null) {
            return null;
        }
        return z1dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        wz6 wz6Var = this.p;
        if (wz6Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        wz6 wz6Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (wz6Var2 != null && (metadata = ((a) ((wn4) wz6Var2.c).b).a.getMetadata()) != null) {
            ps psVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        zh4 zh4Var = mediaMetadataCompat == null ? new zh4((byte) 16) : new zh4(mediaMetadataCompat);
        zh4Var.S(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        wz6Var.o0(new MediaMetadataCompat((Bundle) zh4Var.b));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, xp7 xp7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        rr7 rr7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && rr7Var != null) {
                        long j = rr7Var.c;
                        rg6 rg6Var = cqf.a;
                        int i = rr7Var.S;
                        if (j == 10000) {
                            i = rr7Var.T;
                        } else if (j == 30000) {
                            i = rr7Var.U;
                        }
                        int i2 = rr7Var.E;
                        if (j == 10000) {
                            i2 = rr7Var.F;
                        } else if (j == 30000) {
                            i2 = rr7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                wd6.i("You must specify an icon resource id to build a CustomAction");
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
                            wd6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (xp7Var != null) {
                    String str2 = xp7Var.c;
                    int i3 = xp7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                wd6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            wd6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        wd6.i("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && rr7Var != null) {
                        String string2 = context.getResources().getString(rr7Var.V);
                        int i4 = rr7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                wd6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            wd6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (xp7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && rr7Var != null) {
                        String string3 = context.getResources().getString(rr7Var.V);
                        int i5 = rr7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                wd6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            wd6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (xp7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && rr7Var != null) {
                        long j2 = rr7Var.c;
                        rg6 rg6Var2 = cqf.a;
                        int i6 = rr7Var.P;
                        if (j2 == 10000) {
                            i6 = rr7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = rr7Var.R;
                        }
                        int i7 = rr7Var.w;
                        if (j2 == 10000) {
                            i7 = rr7Var.x;
                        } else if (j2 == 30000) {
                            i7 = rr7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                wd6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            wd6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (xp7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (xp7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            qc9 qc9Var = this.k;
            ixd ixdVar = this.l;
            if (ixdVar != null) {
                qc9Var.removeCallbacks(ixdVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    qc9Var.postDelayed(ixdVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        ief iefVar = this.j;
        if (iefVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            km2 km2Var = iefVar.i;
            km2Var.J();
            km2Var.f = null;
            NotificationManager notificationManager = iefVar.b;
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
        wz6 wz6Var;
        sv6 sv6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        wz6 wz6Var2 = this.p;
        if (wz6Var2 != null) {
            jz6 jz6Var = (jz6) wz6Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            kd9 kd9Var = this.n;
            rr7 rr7Var = this.e;
            if (kd9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (kd9Var.s() == 0 || kd9Var.j()) ? 0L : kd9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    k2e k2eVar = rr7Var != null ? rr7Var.W : null;
                    kd9 kd9Var2 = this.n;
                    long j = (kd9Var2 == null || kd9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (k2eVar != null) {
                        ArrayList a = cqf.a(k2eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                xp7 xp7Var = (xp7) obj;
                                int i4 = size;
                                String str = xp7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, xp7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (rr7Var != null) {
                        ArrayList arrayList2 = rr7Var.a;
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
            wz6Var2.p0(b);
            if (rr7Var != null && rr7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (rr7Var != null && rr7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                jz6Var.a.setExtras(bundle);
            }
            if (i == 0) {
                wz6Var2.o0(new MediaMetadataCompat(new Bundle()));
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
                    jz6Var.a.setSessionActivity(activity);
                }
            }
            kd9 kd9Var3 = this.n;
            if (kd9Var3 == null || (wz6Var = this.p) == null || mediaInfo == null || (sv6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = sv6Var.b;
            long j2 = kd9Var3.j() ? 0L : mediaInfo.e;
            sv6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            sv6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            wz6 wz6Var3 = this.p;
            if (wz6Var3 == null || (metadata = ((a) ((wn4) wz6Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                ps psVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            zh4 zh4Var = mediaMetadataCompat == null ? new zh4((byte) 16) : new zh4(mediaMetadataCompat);
            zh4Var.T(j2);
            if (string != null) {
                zh4Var.U("android.media.metadata.TITLE", string);
                zh4Var.U("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                zh4Var.U("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            wz6Var.o0(new MediaMetadataCompat((Bundle) zh4Var.b));
            Uri d = d(sv6Var);
            if (d != null) {
                this.h.I(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(sv6Var);
            if (d2 != null) {
                this.i.I(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

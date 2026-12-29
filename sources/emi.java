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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class emi {
    public static final zl6 v = new zl6("MediaSessionManager", null);
    public final Context a;
    public final cf1 b;
    public final oig c;
    public final bka d;
    public final ky7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final vn2 h;
    public final vn2 i;
    public final xai j;
    public final yi9 k;
    public final o9g l;
    public final wgi m;
    public sj9 n;
    public CastDevice o;
    public d57 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public emi(Context context, cf1 cf1Var, oig oigVar) {
        ky7 ky7Var;
        this.a = context;
        this.b = cf1Var;
        this.c = oigVar;
        zl6 zl6Var = ze1.l;
        ryh.e("Must be called from the main thread.");
        ze1 ze1Var = ze1.n;
        xai xaiVar = null;
        this.d = ze1Var != null ? ze1Var.b() : null;
        af1 af1Var = cf1Var.f;
        this.e = af1Var == null ? null : af1Var.d;
        this.m = new wgi(this, (byte) 2);
        String str = af1Var == null ? null : af1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = af1Var == null ? null : af1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        vn2 vn2Var = new vn2(context);
        this.h = vn2Var;
        vn2Var.f = new tjg(this);
        vn2 vn2Var2 = new vn2(context);
        this.i = vn2Var2;
        vn2Var2.f = new ovf((Object) this, (byte) 14);
        this.k = new yi9(Looper.getMainLooper(), (byte) 3);
        zl6 zl6Var2 = xai.u;
        af1 af1Var2 = cf1Var.f;
        if (af1Var2 != null && (ky7Var = af1Var2.d) != null) {
            dzg dzgVar = ky7Var.Z;
            if (dzgVar != null) {
                ArrayList a = rmi.a(dzgVar);
                int[] b = rmi.b(dzgVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(zl6Var2.a, zl6Var2.d(rw7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(zl6Var2.a, zl6Var2.d(rw7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(zl6Var2.a, zl6Var2.d(rw7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(zl6Var2.a, zl6Var2.d(rw7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            xaiVar = new xai(context);
        }
        this.j = xaiVar;
        this.l = new o9g((Object) this, (byte) 10);
    }

    public final void a(sj9 sj9Var, CastDevice castDevice) {
        ComponentName componentName;
        cf1 cf1Var = this.b;
        af1 af1Var = cf1Var == null ? null : cf1Var.f;
        if (this.q || cf1Var == null || af1Var == null || this.e == null || sj9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = sj9Var;
        sj9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        if (af1Var.f) {
            d57 d57Var = new d57(context, "CastMediaSession", componentName, broadcast);
            this.p = d57Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                bu buVar = MediaMetadataCompat.d;
                if (buVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) buVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    ej6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    d57Var.j0(new MediaMetadataCompat(bundle));
                }
            }
            d57Var.h0(new jr7(this, (byte) 2), null);
            d57Var.f0(true);
            this.c.T(d57Var);
        }
        this.q = true;
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        MediaInfo d;
        b17 b17Var;
        boolean z;
        boolean z2;
        s01 s01Var;
        Uri uri;
        i2i i2iVar;
        s17 c;
        MediaInfo mediaInfo;
        sj9 sj9Var = this.n;
        if (sj9Var != null) {
            int s = sj9Var.s();
            MediaInfo d2 = sj9Var.d();
            if (sj9Var.k() && (c = sj9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!sj9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                xai xaiVar = this.j;
                if (xaiVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    sj9 sj9Var2 = this.n;
                    d57 d57Var = this.p;
                    if (castDevice != null && sj9Var2 != null && d57Var != null && (d = sj9Var2.d()) != null && (b17Var = d.d) != null) {
                        ArrayList arrayList = b17Var.a;
                        v77 e = sj9Var2.e();
                        if (e != null) {
                            int i = e.J;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = sj9Var2.f() == 2;
                                int i2 = d.b;
                                b17.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = b17Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                s01 s01Var2 = new s01(z3, i2, string, str, ((q47) d57Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                s01Var = xaiVar.k;
                                if (s01Var != null || z4 != s01Var.a || i2 != s01Var.b || !hf1.d(string, (String) s01Var.f) || !hf1.d(str, (String) s01Var.g) || z5 != s01Var.c || z6 != s01Var.d) {
                                    xaiVar.k = s01Var2;
                                    xaiVar.b();
                                }
                                xyf xyfVar = (arrayList != null || arrayList.isEmpty()) ? null : (xyf) arrayList.get(0);
                                i2i i2iVar2 = new i2i();
                                i2iVar2.a = xyfVar != null ? xyfVar.b : null;
                                uri = (Uri) i2iVar2.a;
                                i2iVar = xaiVar.l;
                                if (i2iVar != null || !hf1.d(uri, (Uri) i2iVar.a)) {
                                    vn2 vn2Var = xaiVar.i;
                                    vn2Var.f = new ul9(xaiVar, i2iVar2, (byte) 26);
                                    vn2Var.M(uri);
                                }
                            } else {
                                Integer num = (Integer) e.R.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.K.size() + (-1);
                                    z2 = z7;
                                    if (sj9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    b17.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = b17Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    s01 s01Var22 = new s01(z3, i22, string2, str2, ((q47) d57Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    s01Var = xaiVar.k;
                                    if (s01Var != null) {
                                    }
                                    xaiVar.k = s01Var22;
                                    xaiVar.b();
                                    if (arrayList != null) {
                                    }
                                    i2i i2iVar22 = new i2i();
                                    i2iVar22.a = xyfVar != null ? xyfVar.b : null;
                                    uri = (Uri) i2iVar22.a;
                                    i2iVar = xaiVar.l;
                                    if (i2iVar != null) {
                                    }
                                    vn2 vn2Var2 = xaiVar.i;
                                    vn2Var2.f = new ul9(xaiVar, i2iVar22, (byte) 26);
                                    vn2Var2.M(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (sj9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        b17.d(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = b17Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        s01 s01Var222 = new s01(z3, i222, string22, str22, ((q47) d57Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        s01Var = xaiVar.k;
                        if (s01Var != null) {
                        }
                        xaiVar.k = s01Var222;
                        xaiVar.b();
                        if (arrayList != null) {
                        }
                        i2i i2iVar222 = new i2i();
                        i2iVar222.a = xyfVar != null ? xyfVar.b : null;
                        uri = (Uri) i2iVar222.a;
                        i2iVar = xaiVar.l;
                        if (i2iVar != null) {
                        }
                        vn2 vn2Var22 = xaiVar.i;
                        vn2Var22.f = new ul9(xaiVar, i2iVar222, (byte) 26);
                        vn2Var22.M(uri);
                    }
                }
                if (sj9Var.k()) {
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
                sj9 sj9Var = this.n;
                if (sj9Var != null && sj9Var.h()) {
                    v77 e = sj9Var.e();
                    ryh.h(e);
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
            sj9 sj9Var2 = this.n;
            if (sj9Var2 != null && sj9Var2.h()) {
                v77 e2 = sj9Var2.e();
                ryh.h(e2);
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

    public final Uri d(b17 b17Var) {
        af1 af1Var = this.b.f;
        if (af1Var != null) {
            af1Var.b();
        }
        ArrayList arrayList = b17Var.a;
        xyf xyfVar = (arrayList == null || arrayList.isEmpty()) ? null : (xyf) b17Var.a.get(0);
        if (xyfVar == null) {
            return null;
        }
        return xyfVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        d57 d57Var = this.p;
        if (d57Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        d57 d57Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (d57Var2 != null && (metadata = ((a) ((kf4) d57Var2.c).b).a.getMetadata()) != null) {
            bu buVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        d17 d17Var = mediaMetadataCompat == null ? new d17() : new d17(mediaMetadataCompat);
        d17Var.h(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        d57Var.j0(new MediaMetadataCompat(d17Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, qw7 qw7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        ky7 ky7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && ky7Var != null) {
                        long j = ky7Var.c;
                        zl6 zl6Var = rmi.a;
                        int i = ky7Var.V;
                        if (j == 10000) {
                            i = ky7Var.W;
                        } else if (j == 30000) {
                            i = ky7Var.X;
                        }
                        int i2 = ky7Var.H;
                        if (j == 10000) {
                            i2 = ky7Var.I;
                        } else if (j == 30000) {
                            i2 = ky7Var.J;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                ej6.j("You must specify an icon resource id to build a CustomAction");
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
                            ej6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qw7Var != null) {
                    String str2 = qw7Var.c;
                    int i3 = qw7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                ej6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            ej6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        ej6.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && ky7Var != null) {
                        String string2 = context.getResources().getString(ky7Var.Y);
                        int i4 = ky7Var.K;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                ej6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ej6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qw7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && ky7Var != null) {
                        String string3 = context.getResources().getString(ky7Var.Y);
                        int i5 = ky7Var.K;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                ej6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ej6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qw7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && ky7Var != null) {
                        long j2 = ky7Var.c;
                        zl6 zl6Var2 = rmi.a;
                        int i6 = ky7Var.S;
                        if (j2 == 10000) {
                            i6 = ky7Var.T;
                        } else if (j2 == 30000) {
                            i6 = ky7Var.U;
                        }
                        int i7 = ky7Var.w;
                        if (j2 == 10000) {
                            i7 = ky7Var.x;
                        } else if (j2 == 30000) {
                            i7 = ky7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                ej6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ej6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qw7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (qw7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            yi9 yi9Var = this.k;
            o9g o9gVar = this.l;
            if (o9gVar != null) {
                yi9Var.removeCallbacks(o9gVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    yi9Var.postDelayed(o9gVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        xai xaiVar = this.j;
        if (xaiVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            vn2 vn2Var = xaiVar.i;
            vn2Var.N();
            vn2Var.f = null;
            NotificationManager notificationManager = xaiVar.b;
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
        d57 d57Var;
        b17 b17Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        d57 d57Var2 = this.p;
        if (d57Var2 != null) {
            q47 q47Var = (q47) d57Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            sj9 sj9Var = this.n;
            ky7 ky7Var = this.e;
            if (sj9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(1.0f, i, (sj9Var.s() == 0 || sj9Var.j()) ? 0L : sj9Var.a());
                if (i == 0) {
                    b = fVar.b();
                } else {
                    dzg dzgVar = ky7Var != null ? ky7Var.Z : null;
                    sj9 sj9Var2 = this.n;
                    long j = (sj9Var2 == null || sj9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (dzgVar != null) {
                        ArrayList a = rmi.a(dzgVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                qw7 qw7Var = (qw7) obj;
                                int i4 = size;
                                String str = qw7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, qw7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (ky7Var != null) {
                        ArrayList arrayList2 = ky7Var.a;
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
            d57Var2.k0(b);
            if (ky7Var != null && ky7Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (ky7Var != null && ky7Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                q47Var.a.setExtras(bundle);
            }
            if (i == 0) {
                d57Var2.j0(new MediaMetadataCompat(new Bundle()));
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
                    q47Var.a.setSessionActivity(activity);
                }
            }
            sj9 sj9Var3 = this.n;
            if (sj9Var3 == null || (d57Var = this.p) == null || mediaInfo == null || (b17Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = b17Var.b;
            long j2 = sj9Var3.j() ? 0L : mediaInfo.e;
            b17.d(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            b17.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            d57 d57Var3 = this.p;
            if (d57Var3 == null || (metadata = ((a) ((kf4) d57Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                bu buVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            d17 d17Var = mediaMetadataCompat == null ? new d17() : new d17(mediaMetadataCompat);
            d17Var.i(j2);
            if (string != null) {
                d17Var.j("android.media.metadata.TITLE", string);
                d17Var.j("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                d17Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            d57Var.j0(new MediaMetadataCompat(d17Var.a));
            Uri d = d(b17Var);
            if (d != null) {
                this.h.M(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(b17Var);
            if (d2 != null) {
                this.i.M(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

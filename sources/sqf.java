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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class sqf {
    public static final oh6 v = new oh6("MediaSessionManager", null);
    public final Context a;
    public final zd1 b;
    public final bnd c;
    public final zea d;
    public final us7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final dn2 h;
    public final dn2 i;
    public final lff j;
    public final vd9 k;
    public final and l;
    public final klf m;
    public pe9 n;
    public CastDevice o;
    public u07 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public sqf(Context context, zd1 zd1Var, bnd bndVar) {
        us7 us7Var;
        this.a = context;
        this.b = zd1Var;
        this.c = bndVar;
        oh6 oh6Var = wd1.l;
        x1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        lff lffVar = null;
        this.d = wd1Var != null ? wd1Var.b() : null;
        xd1 xd1Var = zd1Var.f;
        this.e = xd1Var == null ? null : xd1Var.d;
        this.m = new klf(this, (byte) 2);
        String str = xd1Var == null ? null : xd1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = xd1Var == null ? null : xd1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        dn2 dn2Var = new dn2(context);
        this.h = dn2Var;
        dn2Var.f = new v3e(this);
        dn2 dn2Var2 = new dn2(context);
        this.i = dn2Var2;
        dn2Var2.f = new kge(this);
        this.k = new vd9(Looper.getMainLooper(), (byte) 3);
        oh6 oh6Var2 = lff.u;
        xd1 xd1Var2 = zd1Var.f;
        if (xd1Var2 != null && (us7Var = xd1Var2.d) != null) {
            n3e n3eVar = us7Var.W;
            if (n3eVar != null) {
                ArrayList a = frf.a(n3eVar);
                int[] b = frf.b(n3eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(oh6Var2.a, oh6Var2.d(br7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(oh6Var2.a, oh6Var2.d(br7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(oh6Var2.a, oh6Var2.d(br7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(oh6Var2.a, oh6Var2.d(br7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            lffVar = new lff(context);
        }
        this.j = lffVar;
        this.l = new and((Object) this, (byte) 6);
    }

    public final void a(pe9 pe9Var, CastDevice castDevice) {
        ComponentName componentName;
        zd1 zd1Var = this.b;
        xd1 xd1Var = zd1Var == null ? null : zd1Var.f;
        if (this.q || zd1Var == null || xd1Var == null || this.e == null || pe9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = pe9Var;
        pe9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = xd1Var.f;
        byte b = 1;
        if (z) {
            u07 u07Var = new u07(context, "CastMediaSession", componentName, broadcast);
            this.p = u07Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                os osVar = MediaMetadataCompat.d;
                if (osVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) osVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    te6.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    u07Var.s0(new MediaMetadataCompat(bundle));
                }
            }
            u07Var.p0(new zm7(this, b), null);
            u07Var.m0(true);
            this.c.T(u07Var);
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
        pw6 pw6Var;
        boolean z;
        boolean z2;
        mz0 mz0Var;
        Uri uri;
        xhb xhbVar;
        ix6 c;
        MediaInfo mediaInfo;
        pe9 pe9Var = this.n;
        if (pe9Var != null) {
            int s = pe9Var.s();
            MediaInfo d2 = pe9Var.d();
            if (pe9Var.k() && (c = pe9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!pe9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                lff lffVar = this.j;
                if (lffVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    pe9 pe9Var2 = this.n;
                    u07 u07Var = this.p;
                    if (castDevice != null && pe9Var2 != null && u07Var != null && (d = pe9Var2.d()) != null && (pw6Var = d.d) != null) {
                        ArrayList arrayList = pw6Var.a;
                        m37 e = pe9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = pe9Var2.f() == 2;
                                int i2 = d.b;
                                pw6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = pw6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                mz0 mz0Var2 = new mz0(z3, i2, string, str, ((h07) u07Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                mz0Var = lffVar.k;
                                if (mz0Var != null || z4 != mz0Var.a || i2 != mz0Var.b || !ee1.d(string, (String) mz0Var.f) || !ee1.d(str, (String) mz0Var.g) || z5 != mz0Var.c || z6 != mz0Var.d) {
                                    lffVar.k = mz0Var2;
                                    lffVar.b();
                                }
                                xhb xhbVar2 = new xhb((arrayList != null || arrayList.isEmpty()) ? null : (d3d) arrayList.get(0));
                                uri = (Uri) xhbVar2.b;
                                xhbVar = lffVar.l;
                                if (xhbVar != null || !ee1.d(uri, (Uri) xhbVar.b)) {
                                    dn2 dn2Var = lffVar.i;
                                    dn2Var.f = new qob(lffVar, xhbVar2, (byte) 18);
                                    dn2Var.J(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (pe9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    pw6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = pw6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    mz0 mz0Var22 = new mz0(z3, i22, string2, str2, ((h07) u07Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    mz0Var = lffVar.k;
                                    if (mz0Var != null) {
                                    }
                                    lffVar.k = mz0Var22;
                                    lffVar.b();
                                    xhb xhbVar22 = new xhb((arrayList != null || arrayList.isEmpty()) ? null : (d3d) arrayList.get(0));
                                    uri = (Uri) xhbVar22.b;
                                    xhbVar = lffVar.l;
                                    if (xhbVar != null) {
                                    }
                                    dn2 dn2Var2 = lffVar.i;
                                    dn2Var2.f = new qob(lffVar, xhbVar22, (byte) 18);
                                    dn2Var2.J(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (pe9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        pw6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = pw6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        mz0 mz0Var222 = new mz0(z3, i222, string22, str22, ((h07) u07Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        mz0Var = lffVar.k;
                        if (mz0Var != null) {
                        }
                        lffVar.k = mz0Var222;
                        lffVar.b();
                        xhb xhbVar222 = new xhb((arrayList != null || arrayList.isEmpty()) ? null : (d3d) arrayList.get(0));
                        uri = (Uri) xhbVar222.b;
                        xhbVar = lffVar.l;
                        if (xhbVar != null) {
                        }
                        dn2 dn2Var22 = lffVar.i;
                        dn2Var22.f = new qob(lffVar, xhbVar222, (byte) 18);
                        dn2Var22.J(uri);
                    }
                }
                if (pe9Var.k()) {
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
                pe9 pe9Var = this.n;
                if (pe9Var != null && pe9Var.h()) {
                    m37 e = pe9Var.e();
                    x1f.h(e);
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
            pe9 pe9Var2 = this.n;
            if (pe9Var2 != null && pe9Var2.h()) {
                m37 e2 = pe9Var2.e();
                x1f.h(e2);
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

    public final Uri d(pw6 pw6Var) {
        xd1 xd1Var = this.b.f;
        if (xd1Var != null) {
            xd1Var.b();
        }
        ArrayList arrayList = pw6Var.a;
        d3d d3dVar = (arrayList == null || arrayList.isEmpty()) ? null : (d3d) pw6Var.a.get(0);
        if (d3dVar == null) {
            return null;
        }
        return d3dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        u07 u07Var = this.p;
        if (u07Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        u07 u07Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (u07Var2 != null && (metadata = ((a) ((zo4) u07Var2.c).b).a.getMetadata()) != null) {
            os osVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        sq3 sq3Var = mediaMetadataCompat == null ? new sq3() : new sq3(mediaMetadataCompat);
        sq3Var.O(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        u07Var.s0(new MediaMetadataCompat((Bundle) sq3Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, ar7 ar7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        us7 us7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && us7Var != null) {
                        long j = us7Var.c;
                        oh6 oh6Var = frf.a;
                        int i = us7Var.S;
                        if (j == 10000) {
                            i = us7Var.T;
                        } else if (j == 30000) {
                            i = us7Var.U;
                        }
                        int i2 = us7Var.E;
                        if (j == 10000) {
                            i2 = us7Var.F;
                        } else if (j == 30000) {
                            i2 = us7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                te6.i("You must specify an icon resource id to build a CustomAction");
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
                            te6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ar7Var != null) {
                    String str2 = ar7Var.c;
                    int i3 = ar7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                te6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            te6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        te6.i("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && us7Var != null) {
                        String string2 = context.getResources().getString(us7Var.V);
                        int i4 = us7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                te6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            te6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ar7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && us7Var != null) {
                        String string3 = context.getResources().getString(us7Var.V);
                        int i5 = us7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                te6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            te6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ar7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && us7Var != null) {
                        long j2 = us7Var.c;
                        oh6 oh6Var2 = frf.a;
                        int i6 = us7Var.P;
                        if (j2 == 10000) {
                            i6 = us7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = us7Var.R;
                        }
                        int i7 = us7Var.w;
                        if (j2 == 10000) {
                            i7 = us7Var.x;
                        } else if (j2 == 30000) {
                            i7 = us7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                te6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            te6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ar7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (ar7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            vd9 vd9Var = this.k;
            and andVar = this.l;
            if (andVar != null) {
                vd9Var.removeCallbacks(andVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    vd9Var.postDelayed(andVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        lff lffVar = this.j;
        if (lffVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            dn2 dn2Var = lffVar.i;
            dn2Var.K();
            dn2Var.f = null;
            NotificationManager notificationManager = lffVar.b;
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
        u07 u07Var;
        pw6 pw6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        u07 u07Var2 = this.p;
        if (u07Var2 != null) {
            h07 h07Var = (h07) u07Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            pe9 pe9Var = this.n;
            us7 us7Var = this.e;
            if (pe9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (pe9Var.s() == 0 || pe9Var.j()) ? 0L : pe9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    n3e n3eVar = us7Var != null ? us7Var.W : null;
                    pe9 pe9Var2 = this.n;
                    long j = (pe9Var2 == null || pe9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (n3eVar != null) {
                        ArrayList a = frf.a(n3eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                ar7 ar7Var = (ar7) obj;
                                int i4 = size;
                                String str = ar7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, ar7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (us7Var != null) {
                        ArrayList arrayList2 = us7Var.a;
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
            u07Var2.t0(b);
            if (us7Var != null && us7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (us7Var != null && us7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                h07Var.a.setExtras(bundle);
            }
            if (i == 0) {
                u07Var2.s0(new MediaMetadataCompat(new Bundle()));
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
                    h07Var.a.setSessionActivity(activity);
                }
            }
            pe9 pe9Var3 = this.n;
            if (pe9Var3 == null || (u07Var = this.p) == null || mediaInfo == null || (pw6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = pw6Var.b;
            long j2 = pe9Var3.j() ? 0L : mediaInfo.e;
            pw6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            pw6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            u07 u07Var3 = this.p;
            if (u07Var3 == null || (metadata = ((a) ((zo4) u07Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                os osVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            sq3 sq3Var = mediaMetadataCompat == null ? new sq3() : new sq3(mediaMetadataCompat);
            sq3Var.Q(j2);
            if (string != null) {
                sq3Var.R("android.media.metadata.TITLE", string);
                sq3Var.R("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                sq3Var.R("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            u07Var.s0(new MediaMetadataCompat((Bundle) sq3Var.a));
            Uri d = d(pw6Var);
            if (d != null) {
                this.h.J(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(pw6Var);
            if (d2 != null) {
                this.i.J(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

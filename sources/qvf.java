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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qvf {
    public static final zk6 v = new zk6("MediaSessionManager", null);
    public final Context a;
    public final ze1 b;
    public final yrd c;
    public final dja d;
    public final uw7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final mo2 h;
    public final mo2 i;
    public final ikf j;
    public final xh9 k;
    public final j3e l;
    public final iqf m;
    public ri9 n;
    public CastDevice o;
    public s37 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public qvf(Context context, ze1 ze1Var, yrd yrdVar) {
        uw7 uw7Var;
        this.a = context;
        this.b = ze1Var;
        this.c = yrdVar;
        zk6 zk6Var = we1.l;
        z6f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        ikf ikfVar = null;
        this.d = we1Var != null ? we1Var.b() : null;
        xe1 xe1Var = ze1Var.f;
        this.e = xe1Var == null ? null : xe1Var.d;
        this.m = new iqf(this, (byte) 2);
        String str = xe1Var == null ? null : xe1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = xe1Var == null ? null : xe1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        mo2 mo2Var = new mo2(context);
        this.h = mo2Var;
        mo2Var.f = new c1e(this);
        mo2 mo2Var2 = new mo2(context);
        this.i = mo2Var2;
        mo2Var2.f = new hle(this);
        this.k = new xh9(Looper.getMainLooper(), (byte) 3);
        zk6 zk6Var2 = ikf.u;
        xe1 xe1Var2 = ze1Var.f;
        if (xe1Var2 != null && (uw7Var = xe1Var2.d) != null) {
            l8e l8eVar = uw7Var.W;
            if (l8eVar != null) {
                ArrayList a = dwf.a(l8eVar);
                int[] b = dwf.b(l8eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(zk6Var2.a, zk6Var2.d(bv7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(zk6Var2.a, zk6Var2.d(bv7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(zk6Var2.a, zk6Var2.d(bv7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(zk6Var2.a, zk6Var2.d(bv7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            ikfVar = new ikf(context);
        }
        this.j = ikfVar;
        this.l = new j3e((Object) this, (byte) 4);
    }

    public final void a(ri9 ri9Var, CastDevice castDevice) {
        ComponentName componentName;
        ze1 ze1Var = this.b;
        xe1 xe1Var = ze1Var == null ? null : ze1Var.f;
        if (this.q || ze1Var == null || xe1Var == null || this.e == null || ri9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = ri9Var;
        ri9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = xe1Var.f;
        byte b = 1;
        if (z) {
            s37 s37Var = new s37(context, "CastMediaSession", componentName, broadcast);
            this.p = s37Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                pt ptVar = MediaMetadataCompat.d;
                if (ptVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ptVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    ei6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    s37Var.n0(new MediaMetadataCompat(bundle));
                }
            }
            s37Var.l0(new wp7(this, b), null);
            s37Var.j0(true);
            this.c.T(s37Var);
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
        oz6 oz6Var;
        boolean z;
        boolean z2;
        j01 j01Var;
        Uri uri;
        jgc jgcVar;
        g07 c;
        MediaInfo mediaInfo;
        ri9 ri9Var = this.n;
        if (ri9Var != null) {
            int s = ri9Var.s();
            MediaInfo d2 = ri9Var.d();
            if (ri9Var.k() && (c = ri9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!ri9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                ikf ikfVar = this.j;
                if (ikfVar != null) {
                    boolean z3 = false;
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    ri9 ri9Var2 = this.n;
                    s37 s37Var = this.p;
                    if (castDevice != null && ri9Var2 != null && s37Var != null && (d = ri9Var2.d()) != null && (oz6Var = d.d) != null) {
                        ArrayList arrayList = oz6Var.a;
                        k67 e = ri9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z4 = ri9Var2.f() == 2;
                                int i2 = d.b;
                                oz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = oz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                j01 j01Var2 = new j01(z4, i2, string, str, ((f37) s37Var.b).c, z, z2);
                                boolean z5 = z4;
                                boolean z6 = z;
                                boolean z7 = z2;
                                j01Var = ikfVar.k;
                                if (j01Var != null || z5 != j01Var.a || i2 != j01Var.b || !ef1.d(string, (String) j01Var.f) || !ef1.d(str, (String) j01Var.g) || z6 != j01Var.c || z7 != j01Var.d) {
                                    ikfVar.k = j01Var2;
                                    ikfVar.b();
                                }
                                jgc jgcVar2 = new jgc((arrayList != null || arrayList.isEmpty()) ? null : (c8d) arrayList.get(0));
                                uri = (Uri) jgcVar2.b;
                                jgcVar = ikfVar.l;
                                if (jgcVar != null || !ef1.d(uri, (Uri) jgcVar.b)) {
                                    mo2 mo2Var = ikfVar.i;
                                    mo2Var.f = new bza(ikfVar, jgcVar2, z3, (byte) 22);
                                    mo2Var.J(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z8 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z8;
                                    if (ri9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    oz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = oz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    j01 j01Var22 = new j01(z4, i22, string2, str2, ((f37) s37Var.b).c, z, z2);
                                    boolean z52 = z4;
                                    boolean z62 = z;
                                    boolean z72 = z2;
                                    j01Var = ikfVar.k;
                                    if (j01Var != null) {
                                    }
                                    ikfVar.k = j01Var22;
                                    ikfVar.b();
                                    jgc jgcVar22 = new jgc((arrayList != null || arrayList.isEmpty()) ? null : (c8d) arrayList.get(0));
                                    uri = (Uri) jgcVar22.b;
                                    jgcVar = ikfVar.l;
                                    if (jgcVar != null) {
                                    }
                                    mo2 mo2Var2 = ikfVar.i;
                                    mo2Var2.f = new bza(ikfVar, jgcVar22, z3, (byte) 22);
                                    mo2Var2.J(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (ri9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        oz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = oz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        j01 j01Var222 = new j01(z4, i222, string22, str22, ((f37) s37Var.b).c, z, z2);
                        boolean z522 = z4;
                        boolean z622 = z;
                        boolean z722 = z2;
                        j01Var = ikfVar.k;
                        if (j01Var != null) {
                        }
                        ikfVar.k = j01Var222;
                        ikfVar.b();
                        jgc jgcVar222 = new jgc((arrayList != null || arrayList.isEmpty()) ? null : (c8d) arrayList.get(0));
                        uri = (Uri) jgcVar222.b;
                        jgcVar = ikfVar.l;
                        if (jgcVar != null) {
                        }
                        mo2 mo2Var22 = ikfVar.i;
                        mo2Var22.f = new bza(ikfVar, jgcVar222, z3, (byte) 22);
                        mo2Var22.J(uri);
                    }
                }
                if (ri9Var.k()) {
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
                ri9 ri9Var = this.n;
                if (ri9Var != null && ri9Var.h()) {
                    k67 e = ri9Var.e();
                    z6f.h(e);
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
            ri9 ri9Var2 = this.n;
            if (ri9Var2 != null && ri9Var2.h()) {
                k67 e2 = ri9Var2.e();
                z6f.h(e2);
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

    public final Uri d(oz6 oz6Var) {
        xe1 xe1Var = this.b.f;
        if (xe1Var != null) {
            xe1Var.b();
        }
        ArrayList arrayList = oz6Var.a;
        c8d c8dVar = (arrayList == null || arrayList.isEmpty()) ? null : (c8d) oz6Var.a.get(0);
        if (c8dVar == null) {
            return null;
        }
        return c8dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        s37 s37Var = this.p;
        if (s37Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        s37 s37Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (s37Var2 != null && (metadata = ((a) ((vt4) s37Var2.c).b).a.getMetadata()) != null) {
            pt ptVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        qz6 qz6Var = mediaMetadataCompat == null ? new qz6() : new qz6(mediaMetadataCompat);
        qz6Var.h(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        s37Var.n0(new MediaMetadataCompat(qz6Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, av7 av7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        uw7 uw7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && uw7Var != null) {
                        long j = uw7Var.c;
                        zk6 zk6Var = dwf.a;
                        int i = uw7Var.S;
                        if (j == 10000) {
                            i = uw7Var.T;
                        } else if (j == 30000) {
                            i = uw7Var.U;
                        }
                        int i2 = uw7Var.E;
                        if (j == 10000) {
                            i2 = uw7Var.F;
                        } else if (j == 30000) {
                            i2 = uw7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                ei6.j("You must specify an icon resource id to build a CustomAction");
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
                            ei6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (av7Var != null) {
                    String str2 = av7Var.c;
                    int i3 = av7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                ei6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            ei6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        ei6.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && uw7Var != null) {
                        String string2 = context.getResources().getString(uw7Var.V);
                        int i4 = uw7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                ei6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ei6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (av7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && uw7Var != null) {
                        String string3 = context.getResources().getString(uw7Var.V);
                        int i5 = uw7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                ei6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ei6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (av7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && uw7Var != null) {
                        long j2 = uw7Var.c;
                        zk6 zk6Var2 = dwf.a;
                        int i6 = uw7Var.P;
                        if (j2 == 10000) {
                            i6 = uw7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = uw7Var.R;
                        }
                        int i7 = uw7Var.w;
                        if (j2 == 10000) {
                            i7 = uw7Var.x;
                        } else if (j2 == 30000) {
                            i7 = uw7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                ei6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ei6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (av7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (av7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            xh9 xh9Var = this.k;
            j3e j3eVar = this.l;
            if (j3eVar != null) {
                xh9Var.removeCallbacks(j3eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    xh9Var.postDelayed(j3eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        ikf ikfVar = this.j;
        if (ikfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            mo2 mo2Var = ikfVar.i;
            mo2Var.K();
            mo2Var.f = null;
            NotificationManager notificationManager = ikfVar.b;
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
        s37 s37Var;
        oz6 oz6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        s37 s37Var2 = this.p;
        if (s37Var2 != null) {
            f37 f37Var = (f37) s37Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            ri9 ri9Var = this.n;
            uw7 uw7Var = this.e;
            if (ri9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (ri9Var.s() == 0 || ri9Var.j()) ? 0L : ri9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    l8e l8eVar = uw7Var != null ? uw7Var.W : null;
                    ri9 ri9Var2 = this.n;
                    long j = (ri9Var2 == null || ri9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (l8eVar != null) {
                        ArrayList a = dwf.a(l8eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                av7 av7Var = (av7) obj;
                                int i4 = size;
                                String str = av7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, av7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (uw7Var != null) {
                        ArrayList arrayList2 = uw7Var.a;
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
            s37Var2.o0(b);
            if (uw7Var != null && uw7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (uw7Var != null && uw7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                f37Var.a.setExtras(bundle);
            }
            if (i == 0) {
                s37Var2.n0(new MediaMetadataCompat(new Bundle()));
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
                    f37Var.a.setSessionActivity(activity);
                }
            }
            ri9 ri9Var3 = this.n;
            if (ri9Var3 == null || (s37Var = this.p) == null || mediaInfo == null || (oz6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = oz6Var.b;
            long j2 = ri9Var3.j() ? 0L : mediaInfo.e;
            oz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            oz6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            s37 s37Var3 = this.p;
            if (s37Var3 == null || (metadata = ((a) ((vt4) s37Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                pt ptVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            qz6 qz6Var = mediaMetadataCompat == null ? new qz6() : new qz6(mediaMetadataCompat);
            qz6Var.i(j2);
            if (string != null) {
                qz6Var.j("android.media.metadata.TITLE", string);
                qz6Var.j("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                qz6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            s37Var.n0(new MediaMetadataCompat(qz6Var.a));
            Uri d = d(oz6Var);
            if (d != null) {
                this.h.J(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(oz6Var);
            if (d2 != null) {
                this.i.J(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

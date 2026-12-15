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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ewf {
    public static final el6 v = new el6("MediaSessionManager", null);
    public final Context a;
    public final ze1 b;
    public final msd c;
    public final jja d;
    public final ax7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final mo2 h;
    public final mo2 i;
    public final wkf j;
    public final di9 k;
    public final x3e l;
    public final wqf m;
    public xi9 n;
    public CastDevice o;
    public y37 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public ewf(Context context, ze1 ze1Var, msd msdVar) {
        ax7 ax7Var;
        this.a = context;
        this.b = ze1Var;
        this.c = msdVar;
        el6 el6Var = we1.l;
        n7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        wkf wkfVar = null;
        this.d = we1Var != null ? we1Var.b() : null;
        xe1 xe1Var = ze1Var.f;
        this.e = xe1Var == null ? null : xe1Var.d;
        this.m = new wqf(this, (byte) 2);
        String str = xe1Var == null ? null : xe1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = xe1Var == null ? null : xe1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        mo2 mo2Var = new mo2(context);
        this.h = mo2Var;
        mo2Var.f = new q1e(this);
        mo2 mo2Var2 = new mo2(context);
        this.i = mo2Var2;
        mo2Var2.f = new vle(this);
        this.k = new di9(Looper.getMainLooper(), (byte) 3);
        el6 el6Var2 = wkf.u;
        xe1 xe1Var2 = ze1Var.f;
        byte b = 5;
        if (xe1Var2 != null && (ax7Var = xe1Var2.d) != null) {
            z8e z8eVar = ax7Var.W;
            if (z8eVar != null) {
                ArrayList a = rwf.a(z8eVar);
                int[] b2 = rwf.b(z8eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(el6Var2.a, el6Var2.d(hv7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(el6Var2.a, el6Var2.d(hv7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b2 == null || (b2.length) == 0) {
                    Log.e(el6Var2.a, el6Var2.d(hv7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b2) {
                        if (i < 0 || i >= size) {
                            Log.e(el6Var2.a, el6Var2.d(hv7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            wkfVar = new wkf(context);
        }
        this.j = wkfVar;
        this.l = new x3e(this, b);
    }

    public final void a(xi9 xi9Var, CastDevice castDevice) {
        ComponentName componentName;
        ze1 ze1Var = this.b;
        xe1 xe1Var = ze1Var == null ? null : ze1Var.f;
        if (this.q || ze1Var == null || xe1Var == null || this.e == null || xi9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = xi9Var;
        xi9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = xe1Var.f;
        byte b = 1;
        if (z) {
            y37 y37Var = new y37(context, "CastMediaSession", componentName, broadcast);
            this.p = y37Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                pt ptVar = MediaMetadataCompat.d;
                if (ptVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ptVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    ji6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    y37Var.n0(new MediaMetadataCompat(bundle));
                }
            }
            y37Var.l0(new cq7(this, b), null);
            y37Var.j0(true);
            this.c.T(y37Var);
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
        uz6 uz6Var;
        boolean z;
        boolean z2;
        j01 j01Var;
        Uri uri;
        hza hzaVar;
        m07 c;
        MediaInfo mediaInfo;
        xi9 xi9Var = this.n;
        if (xi9Var != null) {
            int s = xi9Var.s();
            MediaInfo d2 = xi9Var.d();
            if (xi9Var.k() && (c = xi9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!xi9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                wkf wkfVar = this.j;
                if (wkfVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    xi9 xi9Var2 = this.n;
                    y37 y37Var = this.p;
                    if (castDevice != null && xi9Var2 != null && y37Var != null && (d = xi9Var2.d()) != null && (uz6Var = d.d) != null) {
                        ArrayList arrayList = uz6Var.a;
                        q67 e = xi9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = xi9Var2.f() == 2;
                                int i2 = d.b;
                                uz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = uz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                j01 j01Var2 = new j01(z3, i2, string, str, ((l37) y37Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                j01Var = wkfVar.k;
                                if (j01Var != null || z4 != j01Var.a || i2 != j01Var.b || !ef1.d(string, (String) j01Var.f) || !ef1.d(str, (String) j01Var.g) || z5 != j01Var.c || z6 != j01Var.d) {
                                    wkfVar.k = j01Var2;
                                    wkfVar.b();
                                }
                                hza hzaVar2 = new hza((arrayList != null || arrayList.isEmpty()) ? null : (q8d) arrayList.get(0));
                                uri = (Uri) hzaVar2.c;
                                hzaVar = wkfVar.l;
                                if (hzaVar != null || !ef1.d(uri, (Uri) hzaVar.c)) {
                                    mo2 mo2Var = wkfVar.i;
                                    mo2Var.f = new ugc(wkfVar, hzaVar2, (byte) 18);
                                    mo2Var.J(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (xi9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    uz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = uz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    j01 j01Var22 = new j01(z3, i22, string2, str2, ((l37) y37Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    j01Var = wkfVar.k;
                                    if (j01Var != null) {
                                    }
                                    wkfVar.k = j01Var22;
                                    wkfVar.b();
                                    hza hzaVar22 = new hza((arrayList != null || arrayList.isEmpty()) ? null : (q8d) arrayList.get(0));
                                    uri = (Uri) hzaVar22.c;
                                    hzaVar = wkfVar.l;
                                    if (hzaVar != null) {
                                    }
                                    mo2 mo2Var2 = wkfVar.i;
                                    mo2Var2.f = new ugc(wkfVar, hzaVar22, (byte) 18);
                                    mo2Var2.J(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (xi9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        uz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = uz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        j01 j01Var222 = new j01(z3, i222, string22, str22, ((l37) y37Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        j01Var = wkfVar.k;
                        if (j01Var != null) {
                        }
                        wkfVar.k = j01Var222;
                        wkfVar.b();
                        hza hzaVar222 = new hza((arrayList != null || arrayList.isEmpty()) ? null : (q8d) arrayList.get(0));
                        uri = (Uri) hzaVar222.c;
                        hzaVar = wkfVar.l;
                        if (hzaVar != null) {
                        }
                        mo2 mo2Var22 = wkfVar.i;
                        mo2Var22.f = new ugc(wkfVar, hzaVar222, (byte) 18);
                        mo2Var22.J(uri);
                    }
                }
                if (xi9Var.k()) {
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
                xi9 xi9Var = this.n;
                if (xi9Var != null && xi9Var.h()) {
                    q67 e = xi9Var.e();
                    n7f.h(e);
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
            xi9 xi9Var2 = this.n;
            if (xi9Var2 != null && xi9Var2.h()) {
                q67 e2 = xi9Var2.e();
                n7f.h(e2);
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

    public final Uri d(uz6 uz6Var) {
        xe1 xe1Var = this.b.f;
        if (xe1Var != null) {
            xe1Var.b();
        }
        ArrayList arrayList = uz6Var.a;
        q8d q8dVar = (arrayList == null || arrayList.isEmpty()) ? null : (q8d) uz6Var.a.get(0);
        if (q8dVar == null) {
            return null;
        }
        return q8dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        y37 y37Var = this.p;
        if (y37Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        y37 y37Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (y37Var2 != null && (metadata = ((a) ((yt4) y37Var2.c).b).a.getMetadata()) != null) {
            pt ptVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        wz6 wz6Var = mediaMetadataCompat == null ? new wz6() : new wz6(mediaMetadataCompat);
        wz6Var.h(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        y37Var.n0(new MediaMetadataCompat(wz6Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, gv7 gv7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        ax7 ax7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && ax7Var != null) {
                        long j = ax7Var.c;
                        el6 el6Var = rwf.a;
                        int i = ax7Var.S;
                        if (j == 10000) {
                            i = ax7Var.T;
                        } else if (j == 30000) {
                            i = ax7Var.U;
                        }
                        int i2 = ax7Var.E;
                        if (j == 10000) {
                            i2 = ax7Var.F;
                        } else if (j == 30000) {
                            i2 = ax7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                ji6.j("You must specify an icon resource id to build a CustomAction");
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
                            ji6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (gv7Var != null) {
                    String str2 = gv7Var.c;
                    int i3 = gv7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                ji6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            ji6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        ji6.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && ax7Var != null) {
                        String string2 = context.getResources().getString(ax7Var.V);
                        int i4 = ax7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                ji6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ji6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (gv7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && ax7Var != null) {
                        String string3 = context.getResources().getString(ax7Var.V);
                        int i5 = ax7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                ji6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ji6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (gv7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && ax7Var != null) {
                        long j2 = ax7Var.c;
                        el6 el6Var2 = rwf.a;
                        int i6 = ax7Var.P;
                        if (j2 == 10000) {
                            i6 = ax7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = ax7Var.R;
                        }
                        int i7 = ax7Var.w;
                        if (j2 == 10000) {
                            i7 = ax7Var.x;
                        } else if (j2 == 30000) {
                            i7 = ax7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                ji6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ji6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (gv7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (gv7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            di9 di9Var = this.k;
            x3e x3eVar = this.l;
            if (x3eVar != null) {
                di9Var.removeCallbacks(x3eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    di9Var.postDelayed(x3eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        wkf wkfVar = this.j;
        if (wkfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            mo2 mo2Var = wkfVar.i;
            mo2Var.K();
            mo2Var.f = null;
            NotificationManager notificationManager = wkfVar.b;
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
        y37 y37Var;
        uz6 uz6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        y37 y37Var2 = this.p;
        if (y37Var2 != null) {
            l37 l37Var = (l37) y37Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            xi9 xi9Var = this.n;
            ax7 ax7Var = this.e;
            if (xi9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (xi9Var.s() == 0 || xi9Var.j()) ? 0L : xi9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    z8e z8eVar = ax7Var != null ? ax7Var.W : null;
                    xi9 xi9Var2 = this.n;
                    long j = (xi9Var2 == null || xi9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (z8eVar != null) {
                        ArrayList a = rwf.a(z8eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                gv7 gv7Var = (gv7) obj;
                                int i4 = size;
                                String str = gv7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, gv7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (ax7Var != null) {
                        ArrayList arrayList2 = ax7Var.a;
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
            y37Var2.o0(b);
            if (ax7Var != null && ax7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (ax7Var != null && ax7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                l37Var.a.setExtras(bundle);
            }
            if (i == 0) {
                y37Var2.n0(new MediaMetadataCompat(new Bundle()));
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
                    l37Var.a.setSessionActivity(activity);
                }
            }
            xi9 xi9Var3 = this.n;
            if (xi9Var3 == null || (y37Var = this.p) == null || mediaInfo == null || (uz6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = uz6Var.b;
            long j2 = xi9Var3.j() ? 0L : mediaInfo.e;
            uz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            uz6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            y37 y37Var3 = this.p;
            if (y37Var3 == null || (metadata = ((a) ((yt4) y37Var3.c).b).a.getMetadata()) == null) {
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
            wz6 wz6Var = mediaMetadataCompat == null ? new wz6() : new wz6(mediaMetadataCompat);
            wz6Var.i(j2);
            if (string != null) {
                wz6Var.j("android.media.metadata.TITLE", string);
                wz6Var.j("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                wz6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            y37Var.n0(new MediaMetadataCompat(wz6Var.a));
            Uri d = d(uz6Var);
            if (d != null) {
                this.h.J(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(uz6Var);
            if (d2 != null) {
                this.i.J(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

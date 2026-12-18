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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k6g {
    public static final jq6 v = new jq6("MediaSessionManager", null);
    public final Context a;
    public final qf1 b;
    public final s2e c;
    public final gra d;
    public final b38 e;
    public final ComponentName f;
    public final ComponentName g;
    public final pp2 h;
    public final pp2 i;
    public final dvf j;
    public final yo9 k;
    public final cee l;
    public final c1g m;
    public tp9 n;
    public CastDevice o;
    public p97 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public k6g(Context context, qf1 qf1Var, s2e s2eVar) {
        b38 b38Var;
        this.a = context;
        this.b = qf1Var;
        this.c = s2eVar;
        jq6 jq6Var = nf1.l;
        mif.e("Must be called from the main thread.");
        nf1 nf1Var = nf1.n;
        dvf dvfVar = null;
        this.d = nf1Var != null ? nf1Var.b() : null;
        of1 of1Var = qf1Var.f;
        this.e = of1Var == null ? null : of1Var.d;
        this.m = new c1g(this, (byte) 2);
        String str = of1Var == null ? null : of1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = of1Var == null ? null : of1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        pp2 pp2Var = new pp2(context);
        this.h = pp2Var;
        pp2Var.f = new hue(this);
        pp2 pp2Var2 = new pp2(context);
        this.i = pp2Var2;
        pp2Var2.f = new grd(this, (byte) 12);
        this.k = new yo9(Looper.getMainLooper(), (byte) 3);
        jq6 jq6Var2 = dvf.u;
        of1 of1Var2 = qf1Var.f;
        byte b = 5;
        if (of1Var2 != null && (b38Var = of1Var2.d) != null) {
            fje fjeVar = b38Var.Z;
            if (fjeVar != null) {
                ArrayList a = x6g.a(fjeVar);
                int[] b2 = x6g.b(fjeVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(jq6Var2.a, jq6Var2.d(h18.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(jq6Var2.a, jq6Var2.d(h18.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b2 == null || (b2.length) == 0) {
                    Log.e(jq6Var2.a, jq6Var2.d(h18.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b2) {
                        if (i < 0 || i >= size) {
                            Log.e(jq6Var2.a, jq6Var2.d(h18.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            dvfVar = new dvf(context);
        }
        this.j = dvfVar;
        this.l = new cee(this, b);
    }

    public final void a(tp9 tp9Var, CastDevice castDevice) {
        ComponentName componentName;
        qf1 qf1Var = this.b;
        of1 of1Var = qf1Var == null ? null : qf1Var.f;
        if (this.q || qf1Var == null || of1Var == null || this.e == null || tp9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = tp9Var;
        tp9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = of1Var.f;
        byte b = 1;
        if (z) {
            p97 p97Var = new p97(context, "CastMediaSession", componentName, broadcast);
            this.p = p97Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                rt rtVar = MediaMetadataCompat.d;
                if (rtVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) rtVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    nn6.k("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    p97Var.t0(new MediaMetadataCompat(bundle));
                }
            }
            p97Var.q0(new bw7(this, b), null);
            p97Var.o0(true);
            this.c.T(p97Var);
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
        n57 n57Var;
        boolean z;
        boolean z2;
        z01 z01Var;
        Uri uri;
        hsa hsaVar;
        d67 c;
        MediaInfo mediaInfo;
        tp9 tp9Var = this.n;
        if (tp9Var != null) {
            int s = tp9Var.s();
            MediaInfo d2 = tp9Var.d();
            if (tp9Var.k() && (c = tp9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!tp9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                dvf dvfVar = this.j;
                if (dvfVar != null) {
                    boolean z3 = false;
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    tp9 tp9Var2 = this.n;
                    p97 p97Var = this.p;
                    if (castDevice != null && tp9Var2 != null && p97Var != null && (d = tp9Var2.d()) != null && (n57Var = d.d) != null) {
                        ArrayList arrayList = n57Var.a;
                        gc7 e = tp9Var2.e();
                        if (e != null) {
                            int i = e.J;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z4 = tp9Var2.f() == 2;
                                int i2 = d.b;
                                n57.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = n57Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                z01 z01Var2 = new z01(z4, i2, string, str, ((c97) p97Var.b).c, z, z2);
                                boolean z5 = z4;
                                boolean z6 = z;
                                boolean z7 = z2;
                                z01Var = dvfVar.k;
                                if (z01Var != null || z5 != z01Var.a || i2 != z01Var.b || !vf1.d(string, (String) z01Var.f) || !vf1.d(str, (String) z01Var.g) || z6 != z01Var.c || z7 != z01Var.d) {
                                    dvfVar.k = z01Var2;
                                    dvfVar.b();
                                }
                                hsa hsaVar2 = new hsa((arrayList != null || arrayList.isEmpty()) ? null : (wid) arrayList.get(0));
                                uri = (Uri) hsaVar2.b;
                                hsaVar = dvfVar.l;
                                if (hsaVar != null || !vf1.d(uri, (Uri) hsaVar.b)) {
                                    pp2 pp2Var = dvfVar.i;
                                    pp2Var.f = new iga(dvfVar, hsaVar2, z3, (byte) 26);
                                    pp2Var.J(uri);
                                }
                            } else {
                                Integer num = (Integer) e.R.get(e.c);
                                if (num != null) {
                                    boolean z8 = num.intValue() > 0;
                                    z = num.intValue() < e.K.size() + (-1);
                                    z2 = z8;
                                    if (tp9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    n57.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = n57Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    z01 z01Var22 = new z01(z4, i22, string2, str2, ((c97) p97Var.b).c, z, z2);
                                    boolean z52 = z4;
                                    boolean z62 = z;
                                    boolean z72 = z2;
                                    z01Var = dvfVar.k;
                                    if (z01Var != null) {
                                    }
                                    dvfVar.k = z01Var22;
                                    dvfVar.b();
                                    hsa hsaVar22 = new hsa((arrayList != null || arrayList.isEmpty()) ? null : (wid) arrayList.get(0));
                                    uri = (Uri) hsaVar22.b;
                                    hsaVar = dvfVar.l;
                                    if (hsaVar != null) {
                                    }
                                    pp2 pp2Var2 = dvfVar.i;
                                    pp2Var2.f = new iga(dvfVar, hsaVar22, z3, (byte) 26);
                                    pp2Var2.J(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (tp9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        n57.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = n57Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        z01 z01Var222 = new z01(z4, i222, string22, str22, ((c97) p97Var.b).c, z, z2);
                        boolean z522 = z4;
                        boolean z622 = z;
                        boolean z722 = z2;
                        z01Var = dvfVar.k;
                        if (z01Var != null) {
                        }
                        dvfVar.k = z01Var222;
                        dvfVar.b();
                        hsa hsaVar222 = new hsa((arrayList != null || arrayList.isEmpty()) ? null : (wid) arrayList.get(0));
                        uri = (Uri) hsaVar222.b;
                        hsaVar = dvfVar.l;
                        if (hsaVar != null) {
                        }
                        pp2 pp2Var22 = dvfVar.i;
                        pp2Var22.f = new iga(dvfVar, hsaVar222, z3, (byte) 26);
                        pp2Var22.J(uri);
                    }
                }
                if (tp9Var.k()) {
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
                tp9 tp9Var = this.n;
                if (tp9Var != null && tp9Var.h()) {
                    gc7 e = tp9Var.e();
                    mif.h(e);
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
            tp9 tp9Var2 = this.n;
            if (tp9Var2 != null && tp9Var2.h()) {
                gc7 e2 = tp9Var2.e();
                mif.h(e2);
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

    public final Uri d(n57 n57Var) {
        of1 of1Var = this.b.f;
        if (of1Var != null) {
            of1Var.b();
        }
        ArrayList arrayList = n57Var.a;
        wid widVar = (arrayList == null || arrayList.isEmpty()) ? null : (wid) n57Var.a.get(0);
        if (widVar == null) {
            return null;
        }
        return widVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        p97 p97Var = this.p;
        if (p97Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        p97 p97Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (p97Var2 != null && (metadata = ((a) ((bb4) p97Var2.c).b).a.getMetadata()) != null) {
            rt rtVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        ah3 ah3Var = mediaMetadataCompat == null ? new ah3((byte) 25) : new ah3(mediaMetadataCompat);
        ah3Var.L0(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        p97Var.t0(new MediaMetadataCompat((Bundle) ah3Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, g18 g18Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        b38 b38Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && b38Var != null) {
                        long j = b38Var.c;
                        jq6 jq6Var = x6g.a;
                        int i = b38Var.V;
                        if (j == 10000) {
                            i = b38Var.W;
                        } else if (j == 30000) {
                            i = b38Var.X;
                        }
                        int i2 = b38Var.H;
                        if (j == 10000) {
                            i2 = b38Var.I;
                        } else if (j == 30000) {
                            i2 = b38Var.J;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                nn6.k("You must specify an icon resource id to build a CustomAction");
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
                            nn6.k("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (g18Var != null) {
                    String str2 = g18Var.c;
                    int i3 = g18Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                nn6.k("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            nn6.k("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        nn6.k("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && b38Var != null) {
                        String string2 = context.getResources().getString(b38Var.Y);
                        int i4 = b38Var.K;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                nn6.k("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            nn6.k("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (g18Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && b38Var != null) {
                        String string3 = context.getResources().getString(b38Var.Y);
                        int i5 = b38Var.K;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                nn6.k("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            nn6.k("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (g18Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && b38Var != null) {
                        long j2 = b38Var.c;
                        jq6 jq6Var2 = x6g.a;
                        int i6 = b38Var.S;
                        if (j2 == 10000) {
                            i6 = b38Var.T;
                        } else if (j2 == 30000) {
                            i6 = b38Var.U;
                        }
                        int i7 = b38Var.w;
                        if (j2 == 10000) {
                            i7 = b38Var.x;
                        } else if (j2 == 30000) {
                            i7 = b38Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                nn6.k("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            nn6.k("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (g18Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (g18Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            yo9 yo9Var = this.k;
            cee ceeVar = this.l;
            if (ceeVar != null) {
                yo9Var.removeCallbacks(ceeVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    yo9Var.postDelayed(ceeVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        dvf dvfVar = this.j;
        if (dvfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            pp2 pp2Var = dvfVar.i;
            pp2Var.K();
            pp2Var.f = null;
            NotificationManager notificationManager = dvfVar.b;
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
        p97 p97Var;
        n57 n57Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        p97 p97Var2 = this.p;
        if (p97Var2 != null) {
            c97 c97Var = (c97) p97Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            tp9 tp9Var = this.n;
            b38 b38Var = this.e;
            if (tp9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(1.0f, i, (tp9Var.s() == 0 || tp9Var.j()) ? 0L : tp9Var.a());
                if (i == 0) {
                    b = fVar.b();
                } else {
                    fje fjeVar = b38Var != null ? b38Var.Z : null;
                    tp9 tp9Var2 = this.n;
                    long j = (tp9Var2 == null || tp9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (fjeVar != null) {
                        ArrayList a = x6g.a(fjeVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                g18 g18Var = (g18) obj;
                                int i4 = size;
                                String str = g18Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, g18Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (b38Var != null) {
                        ArrayList arrayList2 = b38Var.a;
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
            p97Var2.u0(b);
            if (b38Var != null && b38Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (b38Var != null && b38Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                c97Var.a.setExtras(bundle);
            }
            if (i == 0) {
                p97Var2.t0(new MediaMetadataCompat(new Bundle()));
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
                    c97Var.a.setSessionActivity(activity);
                }
            }
            tp9 tp9Var3 = this.n;
            if (tp9Var3 == null || (p97Var = this.p) == null || mediaInfo == null || (n57Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = n57Var.b;
            long j2 = tp9Var3.j() ? 0L : mediaInfo.e;
            n57.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            n57.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            p97 p97Var3 = this.p;
            if (p97Var3 == null || (metadata = ((a) ((bb4) p97Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                rt rtVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            ah3 ah3Var = mediaMetadataCompat == null ? new ah3((byte) 25) : new ah3(mediaMetadataCompat);
            ah3Var.M0(j2);
            if (string != null) {
                ah3Var.N0("android.media.metadata.TITLE", string);
                ah3Var.N0("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                ah3Var.N0("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            p97Var.t0(new MediaMetadataCompat((Bundle) ah3Var.a));
            Uri d = d(n57Var);
            if (d != null) {
                this.h.J(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(n57Var);
            if (d2 != null) {
                this.i.J(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

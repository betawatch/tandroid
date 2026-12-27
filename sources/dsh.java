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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dsh {
    public static final lr6 v = new lr6("MediaSessionManager", null);
    public final Context a;
    public final kg1 b;
    public final oof c;
    public final psa d;
    public final k48 e;
    public final ComponentName f;
    public final ComponentName g;
    public final jq2 h;
    public final jq2 i;
    public final wgh j;
    public final lq9 k;
    public final mof l;
    public final umh m;
    public fr9 n;
    public CastDevice o;
    public ta7 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public dsh(Context context, kg1 kg1Var, oof oofVar) {
        k48 k48Var;
        this.a = context;
        this.b = kg1Var;
        this.c = oofVar;
        lr6 lr6Var = hg1.l;
        g4h.e("Must be called from the main thread.");
        hg1 hg1Var = hg1.n;
        wgh wghVar = null;
        this.d = hg1Var != null ? hg1Var.b() : null;
        ig1 ig1Var = kg1Var.f;
        this.e = ig1Var == null ? null : ig1Var.d;
        this.m = new umh(this, (byte) 2);
        String str = ig1Var == null ? null : ig1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = ig1Var == null ? null : ig1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        jq2 jq2Var = new jq2(context);
        this.h = jq2Var;
        jq2Var.f = new rff((Object) this, (byte) 9);
        jq2 jq2Var2 = new jq2(context);
        this.i = jq2Var2;
        jq2Var2.f = new g9a((Object) this, (byte) 29);
        this.k = new lq9(Looper.getMainLooper(), (byte) 3);
        lr6 lr6Var2 = wgh.u;
        ig1 ig1Var2 = kg1Var.f;
        if (ig1Var2 != null && (k48Var = ig1Var2.d) != null) {
            b5g b5gVar = k48Var.Z;
            if (b5gVar != null) {
                ArrayList a = qsh.a(b5gVar);
                int[] b = qsh.b(b5gVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(lr6Var2.a, lr6Var2.d(q28.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(lr6Var2.a, lr6Var2.d(q28.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(lr6Var2.a, lr6Var2.d(q28.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(lr6Var2.a, lr6Var2.d(q28.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            wghVar = new wgh(context);
        }
        this.j = wghVar;
        this.l = new mof((Object) this, (byte) 6);
    }

    public final void a(fr9 fr9Var, CastDevice castDevice) {
        ComponentName componentName;
        kg1 kg1Var = this.b;
        ig1 ig1Var = kg1Var == null ? null : kg1Var.f;
        if (this.q || kg1Var == null || ig1Var == null || this.e == null || fr9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = fr9Var;
        fr9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = ig1Var.f;
        byte b = 1;
        if (z) {
            ta7 ta7Var = new ta7(context, "CastMediaSession", componentName, broadcast);
            this.p = ta7Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                pu puVar = MediaMetadataCompat.d;
                if (puVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) puVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    po6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    ta7Var.t0(new MediaMetadataCompat(bundle));
                }
            }
            ta7Var.q0(new ix7(this, b), null);
            ta7Var.o0(true);
            this.c.T(ta7Var);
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
        s67 s67Var;
        boolean z;
        boolean z2;
        t11 t11Var;
        Uri uri;
        x5b x5bVar;
        i77 c;
        MediaInfo mediaInfo;
        fr9 fr9Var = this.n;
        if (fr9Var != null) {
            int s = fr9Var.s();
            MediaInfo d2 = fr9Var.d();
            if (fr9Var.k() && (c = fr9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!fr9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                wgh wghVar = this.j;
                if (wghVar != null) {
                    boolean z3 = false;
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    fr9 fr9Var2 = this.n;
                    ta7 ta7Var = this.p;
                    if (castDevice != null && fr9Var2 != null && ta7Var != null && (d = fr9Var2.d()) != null && (s67Var = d.d) != null) {
                        ArrayList arrayList = s67Var.a;
                        ld7 e = fr9Var2.e();
                        if (e != null) {
                            int i = e.J;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z4 = fr9Var2.f() == 2;
                                int i2 = d.b;
                                s67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = s67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                t11 t11Var2 = new t11(z4, i2, string, str, ((ga7) ta7Var.b).c, z, z2);
                                boolean z5 = z4;
                                boolean z6 = z;
                                boolean z7 = z2;
                                t11Var = wghVar.k;
                                if (t11Var != null || z5 != t11Var.a || i2 != t11Var.b || !pg1.d(string, (String) t11Var.f) || !pg1.d(str, (String) t11Var.g) || z6 != t11Var.c || z7 != t11Var.d) {
                                    wghVar.k = t11Var2;
                                    wghVar.b();
                                }
                                x5b x5bVar2 = new x5b((arrayList != null || arrayList.isEmpty()) ? null : (s4f) arrayList.get(0));
                                uri = (Uri) x5bVar2.b;
                                x5bVar = wghVar.l;
                                if (x5bVar != null || !pg1.d(uri, (Uri) x5bVar.b)) {
                                    jq2 jq2Var = wghVar.i;
                                    jq2Var.f = new l8b(wghVar, x5bVar2, z3, (byte) 23);
                                    jq2Var.I(uri);
                                }
                            } else {
                                Integer num = (Integer) e.R.get(e.c);
                                if (num != null) {
                                    boolean z8 = num.intValue() > 0;
                                    z = num.intValue() < e.K.size() + (-1);
                                    z2 = z8;
                                    if (fr9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    s67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = s67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    t11 t11Var22 = new t11(z4, i22, string2, str2, ((ga7) ta7Var.b).c, z, z2);
                                    boolean z52 = z4;
                                    boolean z62 = z;
                                    boolean z72 = z2;
                                    t11Var = wghVar.k;
                                    if (t11Var != null) {
                                    }
                                    wghVar.k = t11Var22;
                                    wghVar.b();
                                    x5b x5bVar22 = new x5b((arrayList != null || arrayList.isEmpty()) ? null : (s4f) arrayList.get(0));
                                    uri = (Uri) x5bVar22.b;
                                    x5bVar = wghVar.l;
                                    if (x5bVar != null) {
                                    }
                                    jq2 jq2Var2 = wghVar.i;
                                    jq2Var2.f = new l8b(wghVar, x5bVar22, z3, (byte) 23);
                                    jq2Var2.I(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (fr9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        s67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = s67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        t11 t11Var222 = new t11(z4, i222, string22, str22, ((ga7) ta7Var.b).c, z, z2);
                        boolean z522 = z4;
                        boolean z622 = z;
                        boolean z722 = z2;
                        t11Var = wghVar.k;
                        if (t11Var != null) {
                        }
                        wghVar.k = t11Var222;
                        wghVar.b();
                        x5b x5bVar222 = new x5b((arrayList != null || arrayList.isEmpty()) ? null : (s4f) arrayList.get(0));
                        uri = (Uri) x5bVar222.b;
                        x5bVar = wghVar.l;
                        if (x5bVar != null) {
                        }
                        jq2 jq2Var22 = wghVar.i;
                        jq2Var22.f = new l8b(wghVar, x5bVar222, z3, (byte) 23);
                        jq2Var22.I(uri);
                    }
                }
                if (fr9Var.k()) {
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
                fr9 fr9Var = this.n;
                if (fr9Var != null && fr9Var.h()) {
                    ld7 e = fr9Var.e();
                    g4h.h(e);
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
            fr9 fr9Var2 = this.n;
            if (fr9Var2 != null && fr9Var2.h()) {
                ld7 e2 = fr9Var2.e();
                g4h.h(e2);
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

    public final Uri d(s67 s67Var) {
        ig1 ig1Var = this.b.f;
        if (ig1Var != null) {
            ig1Var.b();
        }
        ArrayList arrayList = s67Var.a;
        s4f s4fVar = (arrayList == null || arrayList.isEmpty()) ? null : (s4f) s67Var.a.get(0);
        if (s4fVar == null) {
            return null;
        }
        return s4fVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        ta7 ta7Var = this.p;
        if (ta7Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        ta7 ta7Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (ta7Var2 != null && (metadata = ((a) ((ti4) ta7Var2.c).b).a.getMetadata()) != null) {
            pu puVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        bl3 bl3Var = mediaMetadataCompat == null ? new bl3((byte) 21) : new bl3(mediaMetadataCompat);
        bl3Var.U(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        ta7Var.t0(new MediaMetadataCompat((Bundle) bl3Var.b));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, p28 p28Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        k48 k48Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && k48Var != null) {
                        long j = k48Var.c;
                        lr6 lr6Var = qsh.a;
                        int i = k48Var.V;
                        if (j == 10000) {
                            i = k48Var.W;
                        } else if (j == 30000) {
                            i = k48Var.X;
                        }
                        int i2 = k48Var.H;
                        if (j == 10000) {
                            i2 = k48Var.I;
                        } else if (j == 30000) {
                            i2 = k48Var.J;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                po6.j("You must specify an icon resource id to build a CustomAction");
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
                            po6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (p28Var != null) {
                    String str2 = p28Var.c;
                    int i3 = p28Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                po6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            po6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        po6.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && k48Var != null) {
                        String string2 = context.getResources().getString(k48Var.Y);
                        int i4 = k48Var.K;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                po6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            po6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (p28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && k48Var != null) {
                        String string3 = context.getResources().getString(k48Var.Y);
                        int i5 = k48Var.K;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                po6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            po6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (p28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && k48Var != null) {
                        long j2 = k48Var.c;
                        lr6 lr6Var2 = qsh.a;
                        int i6 = k48Var.S;
                        if (j2 == 10000) {
                            i6 = k48Var.T;
                        } else if (j2 == 30000) {
                            i6 = k48Var.U;
                        }
                        int i7 = k48Var.w;
                        if (j2 == 10000) {
                            i7 = k48Var.x;
                        } else if (j2 == 30000) {
                            i7 = k48Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                po6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            po6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (p28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (p28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            lq9 lq9Var = this.k;
            mof mofVar = this.l;
            if (mofVar != null) {
                lq9Var.removeCallbacks(mofVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    lq9Var.postDelayed(mofVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        wgh wghVar = this.j;
        if (wghVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            jq2 jq2Var = wghVar.i;
            jq2Var.J();
            jq2Var.f = null;
            NotificationManager notificationManager = wghVar.b;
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
        ta7 ta7Var;
        s67 s67Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        ta7 ta7Var2 = this.p;
        if (ta7Var2 != null) {
            ga7 ga7Var = (ga7) ta7Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            fr9 fr9Var = this.n;
            k48 k48Var = this.e;
            if (fr9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(1.0f, i, (fr9Var.s() == 0 || fr9Var.j()) ? 0L : fr9Var.a());
                if (i == 0) {
                    b = fVar.b();
                } else {
                    b5g b5gVar = k48Var != null ? k48Var.Z : null;
                    fr9 fr9Var2 = this.n;
                    long j = (fr9Var2 == null || fr9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (b5gVar != null) {
                        ArrayList a = qsh.a(b5gVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                p28 p28Var = (p28) obj;
                                int i4 = size;
                                String str = p28Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, p28Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (k48Var != null) {
                        ArrayList arrayList2 = k48Var.a;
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
            ta7Var2.u0(b);
            if (k48Var != null && k48Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (k48Var != null && k48Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                ga7Var.a.setExtras(bundle);
            }
            if (i == 0) {
                ta7Var2.t0(new MediaMetadataCompat(new Bundle()));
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
                    ga7Var.a.setSessionActivity(activity);
                }
            }
            fr9 fr9Var3 = this.n;
            if (fr9Var3 == null || (ta7Var = this.p) == null || mediaInfo == null || (s67Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = s67Var.b;
            long j2 = fr9Var3.j() ? 0L : mediaInfo.e;
            s67.d(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            s67.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            ta7 ta7Var3 = this.p;
            if (ta7Var3 == null || (metadata = ((a) ((ti4) ta7Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                pu puVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            bl3 bl3Var = mediaMetadataCompat == null ? new bl3((byte) 21) : new bl3(mediaMetadataCompat);
            bl3Var.V(j2);
            if (string != null) {
                bl3Var.X("android.media.metadata.TITLE", string);
                bl3Var.X("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                bl3Var.X("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            ta7Var.t0(new MediaMetadataCompat((Bundle) bl3Var.b));
            Uri d = d(s67Var);
            if (d != null) {
                this.h.I(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(s67Var);
            if (d2 != null) {
                this.i.I(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

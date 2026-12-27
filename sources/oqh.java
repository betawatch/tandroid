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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oqh {
    public static final jr6 v = new jr6("MediaSessionManager", null);
    public final Context a;
    public final jg1 b;
    public final zmf c;
    public final qra d;
    public final w38 e;
    public final ComponentName f;
    public final ComponentName g;
    public final iq2 h;
    public final iq2 i;
    public final hfh j;
    public final mp9 k;
    public final xmf l;
    public final flh m;
    public gq9 n;
    public CastDevice o;
    public fa7 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public oqh(Context context, jg1 jg1Var, zmf zmfVar) {
        w38 w38Var;
        this.a = context;
        this.b = jg1Var;
        this.c = zmfVar;
        jr6 jr6Var = gg1.l;
        t2h.e("Must be called from the main thread.");
        gg1 gg1Var = gg1.n;
        hfh hfhVar = null;
        this.d = gg1Var != null ? gg1Var.b() : null;
        hg1 hg1Var = jg1Var.f;
        this.e = hg1Var == null ? null : hg1Var.d;
        this.m = new flh(this, (byte) 2);
        String str = hg1Var == null ? null : hg1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = hg1Var == null ? null : hg1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        iq2 iq2Var = new iq2(context);
        this.h = iq2Var;
        iq2Var.f = new cef((Object) this, (byte) 9);
        iq2 iq2Var2 = new iq2(context);
        this.i = iq2Var2;
        iq2Var2.f = new h8a((Object) this, (byte) 29);
        this.k = new mp9(Looper.getMainLooper(), (byte) 3);
        jr6 jr6Var2 = hfh.u;
        hg1 hg1Var2 = jg1Var.f;
        if (hg1Var2 != null && (w38Var = hg1Var2.d) != null) {
            m3g m3gVar = w38Var.Z;
            if (m3gVar != null) {
                ArrayList a = brh.a(m3gVar);
                int[] b = brh.b(m3gVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(jr6Var2.a, jr6Var2.d(c28.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(jr6Var2.a, jr6Var2.d(c28.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(jr6Var2.a, jr6Var2.d(c28.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(jr6Var2.a, jr6Var2.d(c28.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            hfhVar = new hfh(context);
        }
        this.j = hfhVar;
        this.l = new xmf((Object) this, (byte) 6);
    }

    public final void a(gq9 gq9Var, CastDevice castDevice) {
        ComponentName componentName;
        jg1 jg1Var = this.b;
        hg1 hg1Var = jg1Var == null ? null : jg1Var.f;
        if (this.q || jg1Var == null || hg1Var == null || this.e == null || gq9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = gq9Var;
        gq9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = hg1Var.f;
        byte b = 1;
        if (z) {
            fa7 fa7Var = new fa7(context, "CastMediaSession", componentName, broadcast);
            this.p = fa7Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                pu puVar = MediaMetadataCompat.d;
                if (puVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) puVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    no6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    fa7Var.t0(new MediaMetadataCompat(bundle));
                }
            }
            fa7Var.q0(new uw7(this, b), null);
            fa7Var.o0(true);
            this.c.T(fa7Var);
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
        e67 e67Var;
        boolean z;
        boolean z2;
        s11 s11Var;
        Uri uri;
        y4b y4bVar;
        u67 c;
        MediaInfo mediaInfo;
        gq9 gq9Var = this.n;
        if (gq9Var != null) {
            int s = gq9Var.s();
            MediaInfo d2 = gq9Var.d();
            if (gq9Var.k() && (c = gq9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!gq9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                hfh hfhVar = this.j;
                if (hfhVar != null) {
                    boolean z3 = false;
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    gq9 gq9Var2 = this.n;
                    fa7 fa7Var = this.p;
                    if (castDevice != null && gq9Var2 != null && fa7Var != null && (d = gq9Var2.d()) != null && (e67Var = d.d) != null) {
                        ArrayList arrayList = e67Var.a;
                        xc7 e = gq9Var2.e();
                        if (e != null) {
                            int i = e.J;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z4 = gq9Var2.f() == 2;
                                int i2 = d.b;
                                e67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = e67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                s11 s11Var2 = new s11(z4, i2, string, str, ((s97) fa7Var.b).c, z, z2);
                                boolean z5 = z4;
                                boolean z6 = z;
                                boolean z7 = z2;
                                s11Var = hfhVar.k;
                                if (s11Var != null || z5 != s11Var.a || i2 != s11Var.b || !og1.d(string, (String) s11Var.f) || !og1.d(str, (String) s11Var.g) || z6 != s11Var.c || z7 != s11Var.d) {
                                    hfhVar.k = s11Var2;
                                    hfhVar.b();
                                }
                                y4b y4bVar2 = new y4b((arrayList != null || arrayList.isEmpty()) ? null : (c3f) arrayList.get(0));
                                uri = (Uri) y4bVar2.b;
                                y4bVar = hfhVar.l;
                                if (y4bVar != null || !og1.d(uri, (Uri) y4bVar.b)) {
                                    iq2 iq2Var = hfhVar.i;
                                    iq2Var.f = new m7b(hfhVar, y4bVar2, z3, (byte) 23);
                                    iq2Var.I(uri);
                                }
                            } else {
                                Integer num = (Integer) e.R.get(e.c);
                                if (num != null) {
                                    boolean z8 = num.intValue() > 0;
                                    z = num.intValue() < e.K.size() + (-1);
                                    z2 = z8;
                                    if (gq9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    e67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = e67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    s11 s11Var22 = new s11(z4, i22, string2, str2, ((s97) fa7Var.b).c, z, z2);
                                    boolean z52 = z4;
                                    boolean z62 = z;
                                    boolean z72 = z2;
                                    s11Var = hfhVar.k;
                                    if (s11Var != null) {
                                    }
                                    hfhVar.k = s11Var22;
                                    hfhVar.b();
                                    y4b y4bVar22 = new y4b((arrayList != null || arrayList.isEmpty()) ? null : (c3f) arrayList.get(0));
                                    uri = (Uri) y4bVar22.b;
                                    y4bVar = hfhVar.l;
                                    if (y4bVar != null) {
                                    }
                                    iq2 iq2Var2 = hfhVar.i;
                                    iq2Var2.f = new m7b(hfhVar, y4bVar22, z3, (byte) 23);
                                    iq2Var2.I(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (gq9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        e67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = e67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        s11 s11Var222 = new s11(z4, i222, string22, str22, ((s97) fa7Var.b).c, z, z2);
                        boolean z522 = z4;
                        boolean z622 = z;
                        boolean z722 = z2;
                        s11Var = hfhVar.k;
                        if (s11Var != null) {
                        }
                        hfhVar.k = s11Var222;
                        hfhVar.b();
                        y4b y4bVar222 = new y4b((arrayList != null || arrayList.isEmpty()) ? null : (c3f) arrayList.get(0));
                        uri = (Uri) y4bVar222.b;
                        y4bVar = hfhVar.l;
                        if (y4bVar != null) {
                        }
                        iq2 iq2Var22 = hfhVar.i;
                        iq2Var22.f = new m7b(hfhVar, y4bVar222, z3, (byte) 23);
                        iq2Var22.I(uri);
                    }
                }
                if (gq9Var.k()) {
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
                gq9 gq9Var = this.n;
                if (gq9Var != null && gq9Var.h()) {
                    xc7 e = gq9Var.e();
                    t2h.h(e);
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
            gq9 gq9Var2 = this.n;
            if (gq9Var2 != null && gq9Var2.h()) {
                xc7 e2 = gq9Var2.e();
                t2h.h(e2);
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

    public final Uri d(e67 e67Var) {
        hg1 hg1Var = this.b.f;
        if (hg1Var != null) {
            hg1Var.b();
        }
        ArrayList arrayList = e67Var.a;
        c3f c3fVar = (arrayList == null || arrayList.isEmpty()) ? null : (c3f) e67Var.a.get(0);
        if (c3fVar == null) {
            return null;
        }
        return c3fVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        fa7 fa7Var = this.p;
        if (fa7Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        fa7 fa7Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (fa7Var2 != null && (metadata = ((a) ((si4) fa7Var2.c).b).a.getMetadata()) != null) {
            pu puVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        al3 al3Var = mediaMetadataCompat == null ? new al3((byte) 21) : new al3(mediaMetadataCompat);
        al3Var.U(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        fa7Var.t0(new MediaMetadataCompat((Bundle) al3Var.b));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, b28 b28Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        w38 w38Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && w38Var != null) {
                        long j = w38Var.c;
                        jr6 jr6Var = brh.a;
                        int i = w38Var.V;
                        if (j == 10000) {
                            i = w38Var.W;
                        } else if (j == 30000) {
                            i = w38Var.X;
                        }
                        int i2 = w38Var.H;
                        if (j == 10000) {
                            i2 = w38Var.I;
                        } else if (j == 30000) {
                            i2 = w38Var.J;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                no6.j("You must specify an icon resource id to build a CustomAction");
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
                            no6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (b28Var != null) {
                    String str2 = b28Var.c;
                    int i3 = b28Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                no6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            no6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        no6.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && w38Var != null) {
                        String string2 = context.getResources().getString(w38Var.Y);
                        int i4 = w38Var.K;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                no6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            no6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (b28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && w38Var != null) {
                        String string3 = context.getResources().getString(w38Var.Y);
                        int i5 = w38Var.K;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                no6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            no6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (b28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && w38Var != null) {
                        long j2 = w38Var.c;
                        jr6 jr6Var2 = brh.a;
                        int i6 = w38Var.S;
                        if (j2 == 10000) {
                            i6 = w38Var.T;
                        } else if (j2 == 30000) {
                            i6 = w38Var.U;
                        }
                        int i7 = w38Var.w;
                        if (j2 == 10000) {
                            i7 = w38Var.x;
                        } else if (j2 == 30000) {
                            i7 = w38Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                no6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            no6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (b28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (b28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            mp9 mp9Var = this.k;
            xmf xmfVar = this.l;
            if (xmfVar != null) {
                mp9Var.removeCallbacks(xmfVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    mp9Var.postDelayed(xmfVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        hfh hfhVar = this.j;
        if (hfhVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            iq2 iq2Var = hfhVar.i;
            iq2Var.J();
            iq2Var.f = null;
            NotificationManager notificationManager = hfhVar.b;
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
        fa7 fa7Var;
        e67 e67Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        fa7 fa7Var2 = this.p;
        if (fa7Var2 != null) {
            s97 s97Var = (s97) fa7Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            gq9 gq9Var = this.n;
            w38 w38Var = this.e;
            if (gq9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(1.0f, i, (gq9Var.s() == 0 || gq9Var.j()) ? 0L : gq9Var.a());
                if (i == 0) {
                    b = fVar.b();
                } else {
                    m3g m3gVar = w38Var != null ? w38Var.Z : null;
                    gq9 gq9Var2 = this.n;
                    long j = (gq9Var2 == null || gq9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (m3gVar != null) {
                        ArrayList a = brh.a(m3gVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                b28 b28Var = (b28) obj;
                                int i4 = size;
                                String str = b28Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, b28Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (w38Var != null) {
                        ArrayList arrayList2 = w38Var.a;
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
            fa7Var2.u0(b);
            if (w38Var != null && w38Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (w38Var != null && w38Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                s97Var.a.setExtras(bundle);
            }
            if (i == 0) {
                fa7Var2.t0(new MediaMetadataCompat(new Bundle()));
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
                    s97Var.a.setSessionActivity(activity);
                }
            }
            gq9 gq9Var3 = this.n;
            if (gq9Var3 == null || (fa7Var = this.p) == null || mediaInfo == null || (e67Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = e67Var.b;
            long j2 = gq9Var3.j() ? 0L : mediaInfo.e;
            e67.d(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            e67.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            fa7 fa7Var3 = this.p;
            if (fa7Var3 == null || (metadata = ((a) ((si4) fa7Var3.c).b).a.getMetadata()) == null) {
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
            al3 al3Var = mediaMetadataCompat == null ? new al3((byte) 21) : new al3(mediaMetadataCompat);
            al3Var.V(j2);
            if (string != null) {
                al3Var.Y("android.media.metadata.TITLE", string);
                al3Var.Y("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                al3Var.Y("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            fa7Var.t0(new MediaMetadataCompat((Bundle) al3Var.b));
            Uri d = d(e67Var);
            if (d != null) {
                this.h.I(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(e67Var);
            if (d2 != null) {
                this.i.I(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

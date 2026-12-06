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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mtf {
    public static final zi6 v = new zi6("MediaSessionManager", null);
    public final Context a;
    public final re1 b;
    public final upd c;
    public final gha d;
    public final ev7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final vn2 h;
    public final vn2 i;
    public final fif j;
    public final ag9 k;
    public final f1e l;
    public final eof m;
    public vg9 n;
    public CastDevice o;
    public f27 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public mtf(Context context, re1 re1Var, upd updVar) {
        ev7 ev7Var;
        this.a = context;
        this.b = re1Var;
        this.c = updVar;
        zi6 zi6Var = oe1.l;
        r4f.e("Must be called from the main thread.");
        oe1 oe1Var = oe1.n;
        fif fifVar = null;
        this.d = oe1Var != null ? oe1Var.b() : null;
        pe1 pe1Var = re1Var.f;
        this.e = pe1Var == null ? null : pe1Var.d;
        this.m = new eof(this, (byte) 2);
        String str = pe1Var == null ? null : pe1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = pe1Var == null ? null : pe1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        vn2 vn2Var = new vn2(context);
        this.h = vn2Var;
        vn2Var.f = new rgd((Object) this, (byte) 9);
        vn2 vn2Var2 = new vn2(context);
        this.i = vn2Var2;
        vn2Var2.f = new crd(this);
        this.k = new ag9(Looper.getMainLooper(), (byte) 3);
        zi6 zi6Var2 = fif.u;
        pe1 pe1Var2 = re1Var.f;
        byte b = 5;
        if (pe1Var2 != null && (ev7Var = pe1Var2.d) != null) {
            h6e h6eVar = ev7Var.W;
            if (h6eVar != null) {
                ArrayList a = ztf.a(h6eVar);
                int[] b2 = ztf.b(h6eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(zi6Var2.a, zi6Var2.d(lt7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(zi6Var2.a, zi6Var2.d(lt7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b2 == null || (b2.length) == 0) {
                    Log.e(zi6Var2.a, zi6Var2.d(lt7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b2) {
                        if (i < 0 || i >= size) {
                            Log.e(zi6Var2.a, zi6Var2.d(lt7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            fifVar = new fif(context);
        }
        this.j = fifVar;
        this.l = new f1e(this, b);
    }

    public final void a(vg9 vg9Var, CastDevice castDevice) {
        ComponentName componentName;
        re1 re1Var = this.b;
        pe1 pe1Var = re1Var == null ? null : re1Var.f;
        if (this.q || re1Var == null || pe1Var == null || this.e == null || vg9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = vg9Var;
        vg9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = pe1Var.f;
        byte b = 1;
        if (z) {
            f27 f27Var = new f27(context, "CastMediaSession", componentName, broadcast);
            this.p = f27Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                ht htVar = MediaMetadataCompat.d;
                if (htVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) htVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    eg6.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    f27Var.r0(new MediaMetadataCompat(bundle));
                }
            }
            f27Var.p0(new go7(this, b), null);
            f27Var.m0(true);
            this.c.T(f27Var);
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
        ay6 ay6Var;
        boolean z;
        boolean z2;
        e01 e01Var;
        Uri uri;
        cxa cxaVar;
        sy6 c;
        MediaInfo mediaInfo;
        vg9 vg9Var = this.n;
        if (vg9Var != null) {
            int s = vg9Var.s();
            MediaInfo d2 = vg9Var.d();
            if (vg9Var.k() && (c = vg9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!vg9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                fif fifVar = this.j;
                if (fifVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    vg9 vg9Var2 = this.n;
                    f27 f27Var = this.p;
                    if (castDevice != null && vg9Var2 != null && f27Var != null && (d = vg9Var2.d()) != null && (ay6Var = d.d) != null) {
                        ArrayList arrayList = ay6Var.a;
                        x47 e = vg9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = vg9Var2.f() == 2;
                                int i2 = d.b;
                                ay6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = ay6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                e01 e01Var2 = new e01(z3, i2, string, str, ((s17) f27Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                e01Var = fifVar.k;
                                if (e01Var != null || z4 != e01Var.a || i2 != e01Var.b || !we1.d(string, (String) e01Var.f) || !we1.d(str, (String) e01Var.g) || z5 != e01Var.c || z6 != e01Var.d) {
                                    fifVar.k = e01Var2;
                                    fifVar.b();
                                }
                                cxa cxaVar2 = new cxa((arrayList != null || arrayList.isEmpty()) ? null : (y5d) arrayList.get(0));
                                uri = (Uri) cxaVar2.c;
                                cxaVar = fifVar.l;
                                if (cxaVar != null || !we1.d(uri, (Uri) cxaVar.c)) {
                                    vn2 vn2Var = fifVar.i;
                                    vn2Var.f = new bec(fifVar, cxaVar2, (byte) 18);
                                    vn2Var.I(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (vg9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    ay6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = ay6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    e01 e01Var22 = new e01(z3, i22, string2, str2, ((s17) f27Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    e01Var = fifVar.k;
                                    if (e01Var != null) {
                                    }
                                    fifVar.k = e01Var22;
                                    fifVar.b();
                                    cxa cxaVar22 = new cxa((arrayList != null || arrayList.isEmpty()) ? null : (y5d) arrayList.get(0));
                                    uri = (Uri) cxaVar22.c;
                                    cxaVar = fifVar.l;
                                    if (cxaVar != null) {
                                    }
                                    vn2 vn2Var2 = fifVar.i;
                                    vn2Var2.f = new bec(fifVar, cxaVar22, (byte) 18);
                                    vn2Var2.I(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (vg9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        ay6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = ay6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        e01 e01Var222 = new e01(z3, i222, string22, str22, ((s17) f27Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        e01Var = fifVar.k;
                        if (e01Var != null) {
                        }
                        fifVar.k = e01Var222;
                        fifVar.b();
                        cxa cxaVar222 = new cxa((arrayList != null || arrayList.isEmpty()) ? null : (y5d) arrayList.get(0));
                        uri = (Uri) cxaVar222.c;
                        cxaVar = fifVar.l;
                        if (cxaVar != null) {
                        }
                        vn2 vn2Var22 = fifVar.i;
                        vn2Var22.f = new bec(fifVar, cxaVar222, (byte) 18);
                        vn2Var22.I(uri);
                    }
                }
                if (vg9Var.k()) {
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
                vg9 vg9Var = this.n;
                if (vg9Var != null && vg9Var.h()) {
                    x47 e = vg9Var.e();
                    r4f.h(e);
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
            vg9 vg9Var2 = this.n;
            if (vg9Var2 != null && vg9Var2.h()) {
                x47 e2 = vg9Var2.e();
                r4f.h(e2);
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

    public final Uri d(ay6 ay6Var) {
        pe1 pe1Var = this.b.f;
        if (pe1Var != null) {
            pe1Var.b();
        }
        ArrayList arrayList = ay6Var.a;
        y5d y5dVar = (arrayList == null || arrayList.isEmpty()) ? null : (y5d) ay6Var.a.get(0);
        if (y5dVar == null) {
            return null;
        }
        return y5dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        f27 f27Var = this.p;
        if (f27Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        f27 f27Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (f27Var2 != null && (metadata = ((a) ((et4) f27Var2.c).b).a.getMetadata()) != null) {
            ht htVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        cy6 cy6Var = mediaMetadataCompat == null ? new cy6() : new cy6(mediaMetadataCompat);
        cy6Var.h(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        f27Var.r0(new MediaMetadataCompat(cy6Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, kt7 kt7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        ev7 ev7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && ev7Var != null) {
                        long j = ev7Var.c;
                        zi6 zi6Var = ztf.a;
                        int i = ev7Var.S;
                        if (j == 10000) {
                            i = ev7Var.T;
                        } else if (j == 30000) {
                            i = ev7Var.U;
                        }
                        int i2 = ev7Var.E;
                        if (j == 10000) {
                            i2 = ev7Var.F;
                        } else if (j == 30000) {
                            i2 = ev7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                eg6.i("You must specify an icon resource id to build a CustomAction");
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
                            eg6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (kt7Var != null) {
                    String str2 = kt7Var.c;
                    int i3 = kt7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                eg6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            eg6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        eg6.i("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && ev7Var != null) {
                        String string2 = context.getResources().getString(ev7Var.V);
                        int i4 = ev7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                eg6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            eg6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (kt7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && ev7Var != null) {
                        String string3 = context.getResources().getString(ev7Var.V);
                        int i5 = ev7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                eg6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            eg6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (kt7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && ev7Var != null) {
                        long j2 = ev7Var.c;
                        zi6 zi6Var2 = ztf.a;
                        int i6 = ev7Var.P;
                        if (j2 == 10000) {
                            i6 = ev7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = ev7Var.R;
                        }
                        int i7 = ev7Var.w;
                        if (j2 == 10000) {
                            i7 = ev7Var.x;
                        } else if (j2 == 30000) {
                            i7 = ev7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                eg6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            eg6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (kt7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (kt7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            ag9 ag9Var = this.k;
            f1e f1eVar = this.l;
            if (f1eVar != null) {
                ag9Var.removeCallbacks(f1eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    ag9Var.postDelayed(f1eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        fif fifVar = this.j;
        if (fifVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            vn2 vn2Var = fifVar.i;
            vn2Var.K();
            vn2Var.f = null;
            NotificationManager notificationManager = fifVar.b;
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
        f27 f27Var;
        ay6 ay6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        f27 f27Var2 = this.p;
        if (f27Var2 != null) {
            s17 s17Var = (s17) f27Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            vg9 vg9Var = this.n;
            ev7 ev7Var = this.e;
            if (vg9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (vg9Var.s() == 0 || vg9Var.j()) ? 0L : vg9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    h6e h6eVar = ev7Var != null ? ev7Var.W : null;
                    vg9 vg9Var2 = this.n;
                    long j = (vg9Var2 == null || vg9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (h6eVar != null) {
                        ArrayList a = ztf.a(h6eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                kt7 kt7Var = (kt7) obj;
                                int i4 = size;
                                String str = kt7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, kt7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (ev7Var != null) {
                        ArrayList arrayList2 = ev7Var.a;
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
            f27Var2.s0(b);
            if (ev7Var != null && ev7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (ev7Var != null && ev7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                s17Var.a.setExtras(bundle);
            }
            if (i == 0) {
                f27Var2.r0(new MediaMetadataCompat(new Bundle()));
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
                    s17Var.a.setSessionActivity(activity);
                }
            }
            vg9 vg9Var3 = this.n;
            if (vg9Var3 == null || (f27Var = this.p) == null || mediaInfo == null || (ay6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = ay6Var.b;
            long j2 = vg9Var3.j() ? 0L : mediaInfo.e;
            ay6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            ay6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            f27 f27Var3 = this.p;
            if (f27Var3 == null || (metadata = ((a) ((et4) f27Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                ht htVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            cy6 cy6Var = mediaMetadataCompat == null ? new cy6() : new cy6(mediaMetadataCompat);
            cy6Var.i(j2);
            if (string != null) {
                cy6Var.j("android.media.metadata.TITLE", string);
                cy6Var.j("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                cy6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            f27Var.r0(new MediaMetadataCompat(cy6Var.a));
            Uri d = d(ay6Var);
            if (d != null) {
                this.h.I(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(ay6Var);
            if (d2 != null) {
                this.i.I(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

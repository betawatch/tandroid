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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class awf {
    public static final bl6 v = new bl6("MediaSessionManager", null);
    public final Context a;
    public final ze1 b;
    public final isd c;
    public final gja d;
    public final xw7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final mo2 h;
    public final mo2 i;
    public final skf j;
    public final ai9 k;
    public final t3e l;
    public final sqf m;
    public ui9 n;
    public CastDevice o;
    public v37 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public awf(Context context, ze1 ze1Var, isd isdVar) {
        xw7 xw7Var;
        this.a = context;
        this.b = ze1Var;
        this.c = isdVar;
        bl6 bl6Var = we1.l;
        j7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        skf skfVar = null;
        this.d = we1Var != null ? we1Var.b() : null;
        xe1 xe1Var = ze1Var.f;
        this.e = xe1Var == null ? null : xe1Var.d;
        this.m = new sqf(this, (byte) 2);
        String str = xe1Var == null ? null : xe1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = xe1Var == null ? null : xe1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        mo2 mo2Var = new mo2(context);
        this.h = mo2Var;
        mo2Var.f = new m1e(this);
        mo2 mo2Var2 = new mo2(context);
        this.i = mo2Var2;
        mo2Var2.f = new rle(this);
        this.k = new ai9(Looper.getMainLooper(), (byte) 3);
        bl6 bl6Var2 = skf.u;
        xe1 xe1Var2 = ze1Var.f;
        byte b = 5;
        if (xe1Var2 != null && (xw7Var = xe1Var2.d) != null) {
            v8e v8eVar = xw7Var.W;
            if (v8eVar != null) {
                ArrayList a = nwf.a(v8eVar);
                int[] b2 = nwf.b(v8eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(bl6Var2.a, bl6Var2.d(ev7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(bl6Var2.a, bl6Var2.d(ev7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b2 == null || (b2.length) == 0) {
                    Log.e(bl6Var2.a, bl6Var2.d(ev7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b2) {
                        if (i < 0 || i >= size) {
                            Log.e(bl6Var2.a, bl6Var2.d(ev7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            skfVar = new skf(context);
        }
        this.j = skfVar;
        this.l = new t3e(this, b);
    }

    public final void a(ui9 ui9Var, CastDevice castDevice) {
        ComponentName componentName;
        ze1 ze1Var = this.b;
        xe1 xe1Var = ze1Var == null ? null : ze1Var.f;
        if (this.q || ze1Var == null || xe1Var == null || this.e == null || ui9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = ui9Var;
        ui9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = xe1Var.f;
        byte b = 1;
        if (z) {
            v37 v37Var = new v37(context, "CastMediaSession", componentName, broadcast);
            this.p = v37Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                pt ptVar = MediaMetadataCompat.d;
                if (ptVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ptVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    gi6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    v37Var.n0(new MediaMetadataCompat(bundle));
                }
            }
            v37Var.l0(new zp7(this, b), null);
            v37Var.j0(true);
            this.c.T(v37Var);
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
        rz6 rz6Var;
        boolean z;
        boolean z2;
        j01 j01Var;
        Uri uri;
        eza ezaVar;
        j07 c;
        MediaInfo mediaInfo;
        ui9 ui9Var = this.n;
        if (ui9Var != null) {
            int s = ui9Var.s();
            MediaInfo d2 = ui9Var.d();
            if (ui9Var.k() && (c = ui9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!ui9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                skf skfVar = this.j;
                if (skfVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    ui9 ui9Var2 = this.n;
                    v37 v37Var = this.p;
                    if (castDevice != null && ui9Var2 != null && v37Var != null && (d = ui9Var2.d()) != null && (rz6Var = d.d) != null) {
                        ArrayList arrayList = rz6Var.a;
                        n67 e = ui9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = ui9Var2.f() == 2;
                                int i2 = d.b;
                                rz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = rz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                j01 j01Var2 = new j01(z3, i2, string, str, ((i37) v37Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                j01Var = skfVar.k;
                                if (j01Var != null || z4 != j01Var.a || i2 != j01Var.b || !ef1.d(string, (String) j01Var.f) || !ef1.d(str, (String) j01Var.g) || z5 != j01Var.c || z6 != j01Var.d) {
                                    skfVar.k = j01Var2;
                                    skfVar.b();
                                }
                                eza ezaVar2 = new eza((arrayList != null || arrayList.isEmpty()) ? null : (l8d) arrayList.get(0));
                                uri = (Uri) ezaVar2.c;
                                ezaVar = skfVar.l;
                                if (ezaVar != null || !ef1.d(uri, (Uri) ezaVar.c)) {
                                    mo2 mo2Var = skfVar.i;
                                    mo2Var.f = new qgc(skfVar, ezaVar2, (byte) 18);
                                    mo2Var.J(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (ui9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    rz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = rz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    j01 j01Var22 = new j01(z3, i22, string2, str2, ((i37) v37Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    j01Var = skfVar.k;
                                    if (j01Var != null) {
                                    }
                                    skfVar.k = j01Var22;
                                    skfVar.b();
                                    eza ezaVar22 = new eza((arrayList != null || arrayList.isEmpty()) ? null : (l8d) arrayList.get(0));
                                    uri = (Uri) ezaVar22.c;
                                    ezaVar = skfVar.l;
                                    if (ezaVar != null) {
                                    }
                                    mo2 mo2Var2 = skfVar.i;
                                    mo2Var2.f = new qgc(skfVar, ezaVar22, (byte) 18);
                                    mo2Var2.J(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (ui9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        rz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = rz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        j01 j01Var222 = new j01(z3, i222, string22, str22, ((i37) v37Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        j01Var = skfVar.k;
                        if (j01Var != null) {
                        }
                        skfVar.k = j01Var222;
                        skfVar.b();
                        eza ezaVar222 = new eza((arrayList != null || arrayList.isEmpty()) ? null : (l8d) arrayList.get(0));
                        uri = (Uri) ezaVar222.c;
                        ezaVar = skfVar.l;
                        if (ezaVar != null) {
                        }
                        mo2 mo2Var22 = skfVar.i;
                        mo2Var22.f = new qgc(skfVar, ezaVar222, (byte) 18);
                        mo2Var22.J(uri);
                    }
                }
                if (ui9Var.k()) {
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
                ui9 ui9Var = this.n;
                if (ui9Var != null && ui9Var.h()) {
                    n67 e = ui9Var.e();
                    j7f.h(e);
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
            ui9 ui9Var2 = this.n;
            if (ui9Var2 != null && ui9Var2.h()) {
                n67 e2 = ui9Var2.e();
                j7f.h(e2);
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

    public final Uri d(rz6 rz6Var) {
        xe1 xe1Var = this.b.f;
        if (xe1Var != null) {
            xe1Var.b();
        }
        ArrayList arrayList = rz6Var.a;
        l8d l8dVar = (arrayList == null || arrayList.isEmpty()) ? null : (l8d) rz6Var.a.get(0);
        if (l8dVar == null) {
            return null;
        }
        return l8dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        v37 v37Var = this.p;
        if (v37Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        v37 v37Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (v37Var2 != null && (metadata = ((a) ((xt4) v37Var2.c).b).a.getMetadata()) != null) {
            pt ptVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        tz6 tz6Var = mediaMetadataCompat == null ? new tz6() : new tz6(mediaMetadataCompat);
        tz6Var.h(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        v37Var.n0(new MediaMetadataCompat(tz6Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, dv7 dv7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        xw7 xw7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && xw7Var != null) {
                        long j = xw7Var.c;
                        bl6 bl6Var = nwf.a;
                        int i = xw7Var.S;
                        if (j == 10000) {
                            i = xw7Var.T;
                        } else if (j == 30000) {
                            i = xw7Var.U;
                        }
                        int i2 = xw7Var.E;
                        if (j == 10000) {
                            i2 = xw7Var.F;
                        } else if (j == 30000) {
                            i2 = xw7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                gi6.j("You must specify an icon resource id to build a CustomAction");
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
                            gi6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (dv7Var != null) {
                    String str2 = dv7Var.c;
                    int i3 = dv7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                gi6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            gi6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        gi6.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && xw7Var != null) {
                        String string2 = context.getResources().getString(xw7Var.V);
                        int i4 = xw7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                gi6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            gi6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (dv7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && xw7Var != null) {
                        String string3 = context.getResources().getString(xw7Var.V);
                        int i5 = xw7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                gi6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            gi6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (dv7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && xw7Var != null) {
                        long j2 = xw7Var.c;
                        bl6 bl6Var2 = nwf.a;
                        int i6 = xw7Var.P;
                        if (j2 == 10000) {
                            i6 = xw7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = xw7Var.R;
                        }
                        int i7 = xw7Var.w;
                        if (j2 == 10000) {
                            i7 = xw7Var.x;
                        } else if (j2 == 30000) {
                            i7 = xw7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                gi6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            gi6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (dv7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (dv7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            ai9 ai9Var = this.k;
            t3e t3eVar = this.l;
            if (t3eVar != null) {
                ai9Var.removeCallbacks(t3eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    ai9Var.postDelayed(t3eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        skf skfVar = this.j;
        if (skfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            mo2 mo2Var = skfVar.i;
            mo2Var.K();
            mo2Var.f = null;
            NotificationManager notificationManager = skfVar.b;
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
        v37 v37Var;
        rz6 rz6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        v37 v37Var2 = this.p;
        if (v37Var2 != null) {
            i37 i37Var = (i37) v37Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            ui9 ui9Var = this.n;
            xw7 xw7Var = this.e;
            if (ui9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (ui9Var.s() == 0 || ui9Var.j()) ? 0L : ui9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    v8e v8eVar = xw7Var != null ? xw7Var.W : null;
                    ui9 ui9Var2 = this.n;
                    long j = (ui9Var2 == null || ui9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (v8eVar != null) {
                        ArrayList a = nwf.a(v8eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                dv7 dv7Var = (dv7) obj;
                                int i4 = size;
                                String str = dv7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, dv7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (xw7Var != null) {
                        ArrayList arrayList2 = xw7Var.a;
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
            v37Var2.o0(b);
            if (xw7Var != null && xw7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (xw7Var != null && xw7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                i37Var.a.setExtras(bundle);
            }
            if (i == 0) {
                v37Var2.n0(new MediaMetadataCompat(new Bundle()));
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
                    i37Var.a.setSessionActivity(activity);
                }
            }
            ui9 ui9Var3 = this.n;
            if (ui9Var3 == null || (v37Var = this.p) == null || mediaInfo == null || (rz6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = rz6Var.b;
            long j2 = ui9Var3.j() ? 0L : mediaInfo.e;
            rz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            rz6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            v37 v37Var3 = this.p;
            if (v37Var3 == null || (metadata = ((a) ((xt4) v37Var3.c).b).a.getMetadata()) == null) {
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
            tz6 tz6Var = mediaMetadataCompat == null ? new tz6() : new tz6(mediaMetadataCompat);
            tz6Var.i(j2);
            if (string != null) {
                tz6Var.j("android.media.metadata.TITLE", string);
                tz6Var.j("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                tz6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            v37Var.n0(new MediaMetadataCompat(tz6Var.a));
            Uri d = d(rz6Var);
            if (d != null) {
                this.h.J(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(rz6Var);
            if (d2 != null) {
                this.i.J(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

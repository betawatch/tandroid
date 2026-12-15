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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cwf {
    public static final cl6 v = new cl6("MediaSessionManager", null);
    public final Context a;
    public final ze1 b;
    public final ksd c;
    public final hja d;
    public final yw7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final mo2 h;
    public final mo2 i;
    public final ukf j;
    public final bi9 k;
    public final v3e l;
    public final uqf m;
    public vi9 n;
    public CastDevice o;
    public w37 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public cwf(Context context, ze1 ze1Var, ksd ksdVar) {
        yw7 yw7Var;
        this.a = context;
        this.b = ze1Var;
        this.c = ksdVar;
        cl6 cl6Var = we1.l;
        l7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        ukf ukfVar = null;
        this.d = we1Var != null ? we1Var.b() : null;
        xe1 xe1Var = ze1Var.f;
        this.e = xe1Var == null ? null : xe1Var.d;
        this.m = new uqf(this, (byte) 2);
        String str = xe1Var == null ? null : xe1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = xe1Var == null ? null : xe1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        mo2 mo2Var = new mo2(context);
        this.h = mo2Var;
        mo2Var.f = new o1e(this);
        mo2 mo2Var2 = new mo2(context);
        this.i = mo2Var2;
        mo2Var2.f = new tle(this);
        this.k = new bi9(Looper.getMainLooper(), (byte) 3);
        cl6 cl6Var2 = ukf.u;
        xe1 xe1Var2 = ze1Var.f;
        byte b = 5;
        if (xe1Var2 != null && (yw7Var = xe1Var2.d) != null) {
            x8e x8eVar = yw7Var.W;
            if (x8eVar != null) {
                ArrayList a = pwf.a(x8eVar);
                int[] b2 = pwf.b(x8eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(cl6Var2.a, cl6Var2.d(fv7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(cl6Var2.a, cl6Var2.d(fv7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b2 == null || (b2.length) == 0) {
                    Log.e(cl6Var2.a, cl6Var2.d(fv7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b2) {
                        if (i < 0 || i >= size) {
                            Log.e(cl6Var2.a, cl6Var2.d(fv7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            ukfVar = new ukf(context);
        }
        this.j = ukfVar;
        this.l = new v3e(this, b);
    }

    public final void a(vi9 vi9Var, CastDevice castDevice) {
        ComponentName componentName;
        ze1 ze1Var = this.b;
        xe1 xe1Var = ze1Var == null ? null : ze1Var.f;
        if (this.q || ze1Var == null || xe1Var == null || this.e == null || vi9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = vi9Var;
        vi9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = xe1Var.f;
        byte b = 1;
        if (z) {
            w37 w37Var = new w37(context, "CastMediaSession", componentName, broadcast);
            this.p = w37Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                pt ptVar = MediaMetadataCompat.d;
                if (ptVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ptVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    hi6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    w37Var.n0(new MediaMetadataCompat(bundle));
                }
            }
            w37Var.l0(new aq7(this, b), null);
            w37Var.j0(true);
            this.c.T(w37Var);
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
        sz6 sz6Var;
        boolean z;
        boolean z2;
        j01 j01Var;
        Uri uri;
        fza fzaVar;
        k07 c;
        MediaInfo mediaInfo;
        vi9 vi9Var = this.n;
        if (vi9Var != null) {
            int s = vi9Var.s();
            MediaInfo d2 = vi9Var.d();
            if (vi9Var.k() && (c = vi9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!vi9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                ukf ukfVar = this.j;
                if (ukfVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    vi9 vi9Var2 = this.n;
                    w37 w37Var = this.p;
                    if (castDevice != null && vi9Var2 != null && w37Var != null && (d = vi9Var2.d()) != null && (sz6Var = d.d) != null) {
                        ArrayList arrayList = sz6Var.a;
                        o67 e = vi9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = vi9Var2.f() == 2;
                                int i2 = d.b;
                                sz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = sz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                j01 j01Var2 = new j01(z3, i2, string, str, ((j37) w37Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                j01Var = ukfVar.k;
                                if (j01Var != null || z4 != j01Var.a || i2 != j01Var.b || !ef1.d(string, (String) j01Var.f) || !ef1.d(str, (String) j01Var.g) || z5 != j01Var.c || z6 != j01Var.d) {
                                    ukfVar.k = j01Var2;
                                    ukfVar.b();
                                }
                                fza fzaVar2 = new fza((arrayList != null || arrayList.isEmpty()) ? null : (o8d) arrayList.get(0));
                                uri = (Uri) fzaVar2.c;
                                fzaVar = ukfVar.l;
                                if (fzaVar != null || !ef1.d(uri, (Uri) fzaVar.c)) {
                                    mo2 mo2Var = ukfVar.i;
                                    mo2Var.f = new sgc(ukfVar, fzaVar2, (byte) 18);
                                    mo2Var.J(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (vi9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    sz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = sz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    j01 j01Var22 = new j01(z3, i22, string2, str2, ((j37) w37Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    j01Var = ukfVar.k;
                                    if (j01Var != null) {
                                    }
                                    ukfVar.k = j01Var22;
                                    ukfVar.b();
                                    fza fzaVar22 = new fza((arrayList != null || arrayList.isEmpty()) ? null : (o8d) arrayList.get(0));
                                    uri = (Uri) fzaVar22.c;
                                    fzaVar = ukfVar.l;
                                    if (fzaVar != null) {
                                    }
                                    mo2 mo2Var2 = ukfVar.i;
                                    mo2Var2.f = new sgc(ukfVar, fzaVar22, (byte) 18);
                                    mo2Var2.J(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (vi9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        sz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = sz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        j01 j01Var222 = new j01(z3, i222, string22, str22, ((j37) w37Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        j01Var = ukfVar.k;
                        if (j01Var != null) {
                        }
                        ukfVar.k = j01Var222;
                        ukfVar.b();
                        fza fzaVar222 = new fza((arrayList != null || arrayList.isEmpty()) ? null : (o8d) arrayList.get(0));
                        uri = (Uri) fzaVar222.c;
                        fzaVar = ukfVar.l;
                        if (fzaVar != null) {
                        }
                        mo2 mo2Var22 = ukfVar.i;
                        mo2Var22.f = new sgc(ukfVar, fzaVar222, (byte) 18);
                        mo2Var22.J(uri);
                    }
                }
                if (vi9Var.k()) {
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
                vi9 vi9Var = this.n;
                if (vi9Var != null && vi9Var.h()) {
                    o67 e = vi9Var.e();
                    l7f.h(e);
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
            vi9 vi9Var2 = this.n;
            if (vi9Var2 != null && vi9Var2.h()) {
                o67 e2 = vi9Var2.e();
                l7f.h(e2);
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

    public final Uri d(sz6 sz6Var) {
        xe1 xe1Var = this.b.f;
        if (xe1Var != null) {
            xe1Var.b();
        }
        ArrayList arrayList = sz6Var.a;
        o8d o8dVar = (arrayList == null || arrayList.isEmpty()) ? null : (o8d) sz6Var.a.get(0);
        if (o8dVar == null) {
            return null;
        }
        return o8dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        w37 w37Var = this.p;
        if (w37Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        w37 w37Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (w37Var2 != null && (metadata = ((a) ((yt4) w37Var2.c).b).a.getMetadata()) != null) {
            pt ptVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        uz6 uz6Var = mediaMetadataCompat == null ? new uz6() : new uz6(mediaMetadataCompat);
        uz6Var.h(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        w37Var.n0(new MediaMetadataCompat(uz6Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, ev7 ev7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        yw7 yw7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && yw7Var != null) {
                        long j = yw7Var.c;
                        cl6 cl6Var = pwf.a;
                        int i = yw7Var.S;
                        if (j == 10000) {
                            i = yw7Var.T;
                        } else if (j == 30000) {
                            i = yw7Var.U;
                        }
                        int i2 = yw7Var.E;
                        if (j == 10000) {
                            i2 = yw7Var.F;
                        } else if (j == 30000) {
                            i2 = yw7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                hi6.j("You must specify an icon resource id to build a CustomAction");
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
                            hi6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ev7Var != null) {
                    String str2 = ev7Var.c;
                    int i3 = ev7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                hi6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            hi6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        hi6.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && yw7Var != null) {
                        String string2 = context.getResources().getString(yw7Var.V);
                        int i4 = yw7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                hi6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            hi6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ev7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && yw7Var != null) {
                        String string3 = context.getResources().getString(yw7Var.V);
                        int i5 = yw7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                hi6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            hi6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ev7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && yw7Var != null) {
                        long j2 = yw7Var.c;
                        cl6 cl6Var2 = pwf.a;
                        int i6 = yw7Var.P;
                        if (j2 == 10000) {
                            i6 = yw7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = yw7Var.R;
                        }
                        int i7 = yw7Var.w;
                        if (j2 == 10000) {
                            i7 = yw7Var.x;
                        } else if (j2 == 30000) {
                            i7 = yw7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                hi6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            hi6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ev7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (ev7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            bi9 bi9Var = this.k;
            v3e v3eVar = this.l;
            if (v3eVar != null) {
                bi9Var.removeCallbacks(v3eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    bi9Var.postDelayed(v3eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        ukf ukfVar = this.j;
        if (ukfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            mo2 mo2Var = ukfVar.i;
            mo2Var.K();
            mo2Var.f = null;
            NotificationManager notificationManager = ukfVar.b;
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
        w37 w37Var;
        sz6 sz6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        w37 w37Var2 = this.p;
        if (w37Var2 != null) {
            j37 j37Var = (j37) w37Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            vi9 vi9Var = this.n;
            yw7 yw7Var = this.e;
            if (vi9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (vi9Var.s() == 0 || vi9Var.j()) ? 0L : vi9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    x8e x8eVar = yw7Var != null ? yw7Var.W : null;
                    vi9 vi9Var2 = this.n;
                    long j = (vi9Var2 == null || vi9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (x8eVar != null) {
                        ArrayList a = pwf.a(x8eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                ev7 ev7Var = (ev7) obj;
                                int i4 = size;
                                String str = ev7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, ev7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (yw7Var != null) {
                        ArrayList arrayList2 = yw7Var.a;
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
            w37Var2.o0(b);
            if (yw7Var != null && yw7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (yw7Var != null && yw7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                j37Var.a.setExtras(bundle);
            }
            if (i == 0) {
                w37Var2.n0(new MediaMetadataCompat(new Bundle()));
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
                    j37Var.a.setSessionActivity(activity);
                }
            }
            vi9 vi9Var3 = this.n;
            if (vi9Var3 == null || (w37Var = this.p) == null || mediaInfo == null || (sz6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = sz6Var.b;
            long j2 = vi9Var3.j() ? 0L : mediaInfo.e;
            sz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            sz6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            w37 w37Var3 = this.p;
            if (w37Var3 == null || (metadata = ((a) ((yt4) w37Var3.c).b).a.getMetadata()) == null) {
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
            uz6 uz6Var = mediaMetadataCompat == null ? new uz6() : new uz6(mediaMetadataCompat);
            uz6Var.i(j2);
            if (string != null) {
                uz6Var.j("android.media.metadata.TITLE", string);
                uz6Var.j("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                uz6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            w37Var.n0(new MediaMetadataCompat(uz6Var.a));
            Uri d = d(sz6Var);
            if (d != null) {
                this.h.J(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(sz6Var);
            if (d2 != null) {
                this.i.J(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

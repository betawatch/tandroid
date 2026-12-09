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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fuf {
    public static final ek6 v = new ek6("MediaSessionManager", null);
    public final Context a;
    public final we1 b;
    public final nqd c;
    public final bia d;
    public final jw7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final ao2 h;
    public final ao2 i;
    public final yif j;
    public final eh9 k;
    public final y1e l;
    public final xof m;
    public yh9 n;
    public CastDevice o;
    public j37 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public fuf(Context context, we1 we1Var, nqd nqdVar) {
        jw7 jw7Var;
        this.a = context;
        this.b = we1Var;
        this.c = nqdVar;
        ek6 ek6Var = te1.l;
        o5f.e("Must be called from the main thread.");
        te1 te1Var = te1.n;
        yif yifVar = null;
        this.d = te1Var != null ? te1Var.b() : null;
        ue1 ue1Var = we1Var.f;
        this.e = ue1Var == null ? null : ue1Var.d;
        this.m = new xof(this, (byte) 2);
        String str = ue1Var == null ? null : ue1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = ue1Var == null ? null : ue1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        ao2 ao2Var = new ao2(context);
        this.h = ao2Var;
        ao2Var.f = new cke(this);
        ao2 ao2Var2 = new ao2(context);
        this.i = ao2Var2;
        ao2Var2.f = new ehd(this, (byte) 10);
        this.k = new eh9(Looper.getMainLooper(), (byte) 3);
        ek6 ek6Var2 = yif.u;
        ue1 ue1Var2 = we1Var.f;
        byte b = 5;
        if (ue1Var2 != null && (jw7Var = ue1Var2.d) != null) {
            a7e a7eVar = jw7Var.W;
            if (a7eVar != null) {
                ArrayList a = suf.a(a7eVar);
                int[] b2 = suf.b(a7eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(ek6Var2.a, ek6Var2.d(qu7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(ek6Var2.a, ek6Var2.d(qu7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b2 == null || (b2.length) == 0) {
                    Log.e(ek6Var2.a, ek6Var2.d(qu7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b2) {
                        if (i < 0 || i >= size) {
                            Log.e(ek6Var2.a, ek6Var2.d(qu7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            yifVar = new yif(context);
        }
        this.j = yifVar;
        this.l = new y1e(this, b);
    }

    public final void a(yh9 yh9Var, CastDevice castDevice) {
        ComponentName componentName;
        we1 we1Var = this.b;
        ue1 ue1Var = we1Var == null ? null : we1Var.f;
        if (this.q || we1Var == null || ue1Var == null || this.e == null || yh9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = yh9Var;
        yh9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = ue1Var.f;
        byte b = 1;
        if (z) {
            j37 j37Var = new j37(context, "CastMediaSession", componentName, broadcast);
            this.p = j37Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                ot otVar = MediaMetadataCompat.d;
                if (otVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) otVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    jh6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    j37Var.s0(new MediaMetadataCompat(bundle));
                }
            }
            j37Var.q0(new np7(this, b), null);
            j37Var.o0(true);
            this.c.T(j37Var);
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
        fz6 fz6Var;
        boolean z;
        boolean z2;
        j01 j01Var;
        Uri uri;
        yxa yxaVar;
        xz6 c;
        MediaInfo mediaInfo;
        yh9 yh9Var = this.n;
        if (yh9Var != null) {
            int s = yh9Var.s();
            MediaInfo d2 = yh9Var.d();
            if (yh9Var.k() && (c = yh9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!yh9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                yif yifVar = this.j;
                if (yifVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    yh9 yh9Var2 = this.n;
                    j37 j37Var = this.p;
                    if (castDevice != null && yh9Var2 != null && j37Var != null && (d = yh9Var2.d()) != null && (fz6Var = d.d) != null) {
                        ArrayList arrayList = fz6Var.a;
                        b67 e = yh9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = yh9Var2.f() == 2;
                                int i2 = d.b;
                                fz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = fz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                j01 j01Var2 = new j01(z3, i2, string, str, ((w27) j37Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                j01Var = yifVar.k;
                                if (j01Var != null || z4 != j01Var.a || i2 != j01Var.b || !bf1.d(string, (String) j01Var.f) || !bf1.d(str, (String) j01Var.g) || z5 != j01Var.c || z6 != j01Var.d) {
                                    yifVar.k = j01Var2;
                                    yifVar.b();
                                }
                                yxa yxaVar2 = new yxa((arrayList != null || arrayList.isEmpty()) ? null : (r6d) arrayList.get(0));
                                uri = (Uri) yxaVar2.c;
                                yxaVar = yifVar.l;
                                if (yxaVar != null || !bf1.d(uri, (Uri) yxaVar.c)) {
                                    ao2 ao2Var = yifVar.i;
                                    ao2Var.f = new vec(yifVar, yxaVar2, (byte) 18);
                                    ao2Var.J(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (yh9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    fz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = fz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    j01 j01Var22 = new j01(z3, i22, string2, str2, ((w27) j37Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    j01Var = yifVar.k;
                                    if (j01Var != null) {
                                    }
                                    yifVar.k = j01Var22;
                                    yifVar.b();
                                    yxa yxaVar22 = new yxa((arrayList != null || arrayList.isEmpty()) ? null : (r6d) arrayList.get(0));
                                    uri = (Uri) yxaVar22.c;
                                    yxaVar = yifVar.l;
                                    if (yxaVar != null) {
                                    }
                                    ao2 ao2Var2 = yifVar.i;
                                    ao2Var2.f = new vec(yifVar, yxaVar22, (byte) 18);
                                    ao2Var2.J(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (yh9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        fz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = fz6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        j01 j01Var222 = new j01(z3, i222, string22, str22, ((w27) j37Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        j01Var = yifVar.k;
                        if (j01Var != null) {
                        }
                        yifVar.k = j01Var222;
                        yifVar.b();
                        yxa yxaVar222 = new yxa((arrayList != null || arrayList.isEmpty()) ? null : (r6d) arrayList.get(0));
                        uri = (Uri) yxaVar222.c;
                        yxaVar = yifVar.l;
                        if (yxaVar != null) {
                        }
                        ao2 ao2Var22 = yifVar.i;
                        ao2Var22.f = new vec(yifVar, yxaVar222, (byte) 18);
                        ao2Var22.J(uri);
                    }
                }
                if (yh9Var.k()) {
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
                yh9 yh9Var = this.n;
                if (yh9Var != null && yh9Var.h()) {
                    b67 e = yh9Var.e();
                    o5f.h(e);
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
            yh9 yh9Var2 = this.n;
            if (yh9Var2 != null && yh9Var2.h()) {
                b67 e2 = yh9Var2.e();
                o5f.h(e2);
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

    public final Uri d(fz6 fz6Var) {
        ue1 ue1Var = this.b.f;
        if (ue1Var != null) {
            ue1Var.b();
        }
        ArrayList arrayList = fz6Var.a;
        r6d r6dVar = (arrayList == null || arrayList.isEmpty()) ? null : (r6d) fz6Var.a.get(0);
        if (r6dVar == null) {
            return null;
        }
        return r6dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        j37 j37Var = this.p;
        if (j37Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        j37 j37Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (j37Var2 != null && (metadata = ((a) ((kt4) j37Var2.c).b).a.getMetadata()) != null) {
            ot otVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        hz6 hz6Var = mediaMetadataCompat == null ? new hz6() : new hz6(mediaMetadataCompat);
        hz6Var.h(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        j37Var.s0(new MediaMetadataCompat(hz6Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, pu7 pu7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        jw7 jw7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && jw7Var != null) {
                        long j = jw7Var.c;
                        ek6 ek6Var = suf.a;
                        int i = jw7Var.S;
                        if (j == 10000) {
                            i = jw7Var.T;
                        } else if (j == 30000) {
                            i = jw7Var.U;
                        }
                        int i2 = jw7Var.E;
                        if (j == 10000) {
                            i2 = jw7Var.F;
                        } else if (j == 30000) {
                            i2 = jw7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                jh6.j("You must specify an icon resource id to build a CustomAction");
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
                            jh6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (pu7Var != null) {
                    String str2 = pu7Var.c;
                    int i3 = pu7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                jh6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            jh6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        jh6.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && jw7Var != null) {
                        String string2 = context.getResources().getString(jw7Var.V);
                        int i4 = jw7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                jh6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            jh6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (pu7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && jw7Var != null) {
                        String string3 = context.getResources().getString(jw7Var.V);
                        int i5 = jw7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                jh6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            jh6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (pu7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && jw7Var != null) {
                        long j2 = jw7Var.c;
                        ek6 ek6Var2 = suf.a;
                        int i6 = jw7Var.P;
                        if (j2 == 10000) {
                            i6 = jw7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = jw7Var.R;
                        }
                        int i7 = jw7Var.w;
                        if (j2 == 10000) {
                            i7 = jw7Var.x;
                        } else if (j2 == 30000) {
                            i7 = jw7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                jh6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            jh6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (pu7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (pu7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            eh9 eh9Var = this.k;
            y1e y1eVar = this.l;
            if (y1eVar != null) {
                eh9Var.removeCallbacks(y1eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    eh9Var.postDelayed(y1eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        yif yifVar = this.j;
        if (yifVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            ao2 ao2Var = yifVar.i;
            ao2Var.K();
            ao2Var.f = null;
            NotificationManager notificationManager = yifVar.b;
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
        j37 j37Var;
        fz6 fz6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        j37 j37Var2 = this.p;
        if (j37Var2 != null) {
            w27 w27Var = (w27) j37Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            yh9 yh9Var = this.n;
            jw7 jw7Var = this.e;
            if (yh9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (yh9Var.s() == 0 || yh9Var.j()) ? 0L : yh9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    a7e a7eVar = jw7Var != null ? jw7Var.W : null;
                    yh9 yh9Var2 = this.n;
                    long j = (yh9Var2 == null || yh9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (a7eVar != null) {
                        ArrayList a = suf.a(a7eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                pu7 pu7Var = (pu7) obj;
                                int i4 = size;
                                String str = pu7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, pu7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (jw7Var != null) {
                        ArrayList arrayList2 = jw7Var.a;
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
            j37Var2.t0(b);
            if (jw7Var != null && jw7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (jw7Var != null && jw7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                w27Var.a.setExtras(bundle);
            }
            if (i == 0) {
                j37Var2.s0(new MediaMetadataCompat(new Bundle()));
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
                    w27Var.a.setSessionActivity(activity);
                }
            }
            yh9 yh9Var3 = this.n;
            if (yh9Var3 == null || (j37Var = this.p) == null || mediaInfo == null || (fz6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = fz6Var.b;
            long j2 = yh9Var3.j() ? 0L : mediaInfo.e;
            fz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            fz6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            j37 j37Var3 = this.p;
            if (j37Var3 == null || (metadata = ((a) ((kt4) j37Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                ot otVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            hz6 hz6Var = mediaMetadataCompat == null ? new hz6() : new hz6(mediaMetadataCompat);
            hz6Var.i(j2);
            if (string != null) {
                hz6Var.j("android.media.metadata.TITLE", string);
                hz6Var.j("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                hz6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            j37Var.s0(new MediaMetadataCompat(hz6Var.a));
            Uri d = d(fz6Var);
            if (d != null) {
                this.h.J(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(fz6Var);
            if (d2 != null) {
                this.i.J(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

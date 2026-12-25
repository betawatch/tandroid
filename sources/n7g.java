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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class n7g {
    public static final pr6 v = new pr6("MediaSessionManager", null);
    public final Context a;
    public final og1 b;
    public final y3e c;
    public final xra d;
    public final b48 e;
    public final ComponentName f;
    public final ComponentName g;
    public final pq2 h;
    public final pq2 i;
    public final hwf j;
    public final rp9 k;
    public final w3e l;
    public final f2g m;
    public lq9 n;
    public CastDevice o;
    public ma7 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public n7g(Context context, og1 og1Var, y3e y3eVar) {
        b48 b48Var;
        this.a = context;
        this.b = og1Var;
        this.c = y3eVar;
        pr6 pr6Var = lg1.l;
        rjf.e("Must be called from the main thread.");
        lg1 lg1Var = lg1.n;
        hwf hwfVar = null;
        this.d = lg1Var != null ? lg1Var.b() : null;
        mg1 mg1Var = og1Var.f;
        this.e = mg1Var == null ? null : mg1Var.d;
        this.m = new f2g(this, (byte) 2);
        String str = mg1Var == null ? null : mg1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = mg1Var == null ? null : mg1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        pq2 pq2Var = new pq2(context);
        this.h = pq2Var;
        pq2Var.f = new kkd((Object) this, (byte) 12);
        pq2 pq2Var2 = new pq2(context);
        this.i = pq2Var2;
        pq2Var2.f = new mkd(this, (byte) 13);
        this.k = new rp9(Looper.getMainLooper(), (byte) 3);
        pr6 pr6Var2 = hwf.u;
        mg1 mg1Var2 = og1Var.f;
        if (mg1Var2 != null && (b48Var = mg1Var2.d) != null) {
            mke mkeVar = b48Var.Z;
            if (mkeVar != null) {
                ArrayList a = a8g.a(mkeVar);
                int[] b = a8g.b(mkeVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(pr6Var2.a, pr6Var2.d(i28.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(pr6Var2.a, pr6Var2.d(i28.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(pr6Var2.a, pr6Var2.d(i28.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(pr6Var2.a, pr6Var2.d(i28.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            hwfVar = new hwf(context);
        }
        this.j = hwfVar;
        this.l = new w3e((Object) this, (byte) 6);
    }

    public final void a(lq9 lq9Var, CastDevice castDevice) {
        ComponentName componentName;
        og1 og1Var = this.b;
        mg1 mg1Var = og1Var == null ? null : og1Var.f;
        if (this.q || og1Var == null || mg1Var == null || this.e == null || lq9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = lq9Var;
        lq9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = mg1Var.f;
        byte b = 1;
        if (z) {
            ma7 ma7Var = new ma7(context, "CastMediaSession", componentName, broadcast);
            this.p = ma7Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                ru ruVar = MediaMetadataCompat.d;
                if (ruVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ruVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    to6.k("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    ma7Var.u0(new MediaMetadataCompat(bundle));
                }
            }
            ma7Var.s0(new yw7(this, b), null);
            ma7Var.q0(true);
            this.c.T(ma7Var);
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
        k67 k67Var;
        boolean z;
        boolean z2;
        x11 x11Var;
        Uri uri;
        f5b f5bVar;
        a77 c;
        MediaInfo mediaInfo;
        lq9 lq9Var = this.n;
        if (lq9Var != null) {
            int s = lq9Var.s();
            MediaInfo d2 = lq9Var.d();
            if (lq9Var.k() && (c = lq9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!lq9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                hwf hwfVar = this.j;
                if (hwfVar != null) {
                    boolean z3 = false;
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    lq9 lq9Var2 = this.n;
                    ma7 ma7Var = this.p;
                    if (castDevice != null && lq9Var2 != null && ma7Var != null && (d = lq9Var2.d()) != null && (k67Var = d.d) != null) {
                        ArrayList arrayList = k67Var.a;
                        ed7 e = lq9Var2.e();
                        if (e != null) {
                            int i = e.J;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z4 = lq9Var2.f() == 2;
                                int i2 = d.b;
                                k67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = k67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                x11 x11Var2 = new x11(z4, i2, string, str, ((z97) ma7Var.b).c, z, z2);
                                boolean z5 = z4;
                                boolean z6 = z;
                                boolean z7 = z2;
                                x11Var = hwfVar.k;
                                if (x11Var != null || z5 != x11Var.a || i2 != x11Var.b || !tg1.d(string, (String) x11Var.f) || !tg1.d(str, (String) x11Var.g) || z6 != x11Var.c || z7 != x11Var.d) {
                                    hwfVar.k = x11Var2;
                                    hwfVar.b();
                                }
                                f5b f5bVar2 = new f5b((arrayList != null || arrayList.isEmpty()) ? null : (ckd) arrayList.get(0));
                                uri = (Uri) f5bVar2.b;
                                f5bVar = hwfVar.l;
                                if (f5bVar != null || !tg1.d(uri, (Uri) f5bVar.b)) {
                                    pq2 pq2Var = hwfVar.i;
                                    pq2Var.f = new t7b(hwfVar, f5bVar2, z3, (byte) 23);
                                    pq2Var.J(uri);
                                }
                            } else {
                                Integer num = (Integer) e.R.get(e.c);
                                if (num != null) {
                                    boolean z8 = num.intValue() > 0;
                                    z = num.intValue() < e.K.size() + (-1);
                                    z2 = z8;
                                    if (lq9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    k67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = k67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    x11 x11Var22 = new x11(z4, i22, string2, str2, ((z97) ma7Var.b).c, z, z2);
                                    boolean z52 = z4;
                                    boolean z62 = z;
                                    boolean z72 = z2;
                                    x11Var = hwfVar.k;
                                    if (x11Var != null) {
                                    }
                                    hwfVar.k = x11Var22;
                                    hwfVar.b();
                                    f5b f5bVar22 = new f5b((arrayList != null || arrayList.isEmpty()) ? null : (ckd) arrayList.get(0));
                                    uri = (Uri) f5bVar22.b;
                                    f5bVar = hwfVar.l;
                                    if (f5bVar != null) {
                                    }
                                    pq2 pq2Var2 = hwfVar.i;
                                    pq2Var2.f = new t7b(hwfVar, f5bVar22, z3, (byte) 23);
                                    pq2Var2.J(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (lq9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        k67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = k67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        x11 x11Var222 = new x11(z4, i222, string22, str22, ((z97) ma7Var.b).c, z, z2);
                        boolean z522 = z4;
                        boolean z622 = z;
                        boolean z722 = z2;
                        x11Var = hwfVar.k;
                        if (x11Var != null) {
                        }
                        hwfVar.k = x11Var222;
                        hwfVar.b();
                        f5b f5bVar222 = new f5b((arrayList != null || arrayList.isEmpty()) ? null : (ckd) arrayList.get(0));
                        uri = (Uri) f5bVar222.b;
                        f5bVar = hwfVar.l;
                        if (f5bVar != null) {
                        }
                        pq2 pq2Var22 = hwfVar.i;
                        pq2Var22.f = new t7b(hwfVar, f5bVar222, z3, (byte) 23);
                        pq2Var22.J(uri);
                    }
                }
                if (lq9Var.k()) {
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
                lq9 lq9Var = this.n;
                if (lq9Var != null && lq9Var.h()) {
                    ed7 e = lq9Var.e();
                    rjf.h(e);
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
            lq9 lq9Var2 = this.n;
            if (lq9Var2 != null && lq9Var2.h()) {
                ed7 e2 = lq9Var2.e();
                rjf.h(e2);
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

    public final Uri d(k67 k67Var) {
        mg1 mg1Var = this.b.f;
        if (mg1Var != null) {
            mg1Var.b();
        }
        ArrayList arrayList = k67Var.a;
        ckd ckdVar = (arrayList == null || arrayList.isEmpty()) ? null : (ckd) k67Var.a.get(0);
        if (ckdVar == null) {
            return null;
        }
        return ckdVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        ma7 ma7Var = this.p;
        if (ma7Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        ma7 ma7Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (ma7Var2 != null && (metadata = ((a) ((yi4) ma7Var2.c).b).a.getMetadata()) != null) {
            ru ruVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        ci3 ci3Var = mediaMetadataCompat == null ? new ci3((byte) 23) : new ci3(mediaMetadataCompat);
        ci3Var.Q0(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        ma7Var.u0(new MediaMetadataCompat((Bundle) ci3Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, h28 h28Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        b48 b48Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && b48Var != null) {
                        long j = b48Var.c;
                        pr6 pr6Var = a8g.a;
                        int i = b48Var.V;
                        if (j == 10000) {
                            i = b48Var.W;
                        } else if (j == 30000) {
                            i = b48Var.X;
                        }
                        int i2 = b48Var.H;
                        if (j == 10000) {
                            i2 = b48Var.I;
                        } else if (j == 30000) {
                            i2 = b48Var.J;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                to6.k("You must specify an icon resource id to build a CustomAction");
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
                            to6.k("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (h28Var != null) {
                    String str2 = h28Var.c;
                    int i3 = h28Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                to6.k("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            to6.k("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        to6.k("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && b48Var != null) {
                        String string2 = context.getResources().getString(b48Var.Y);
                        int i4 = b48Var.K;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                to6.k("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            to6.k("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (h28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && b48Var != null) {
                        String string3 = context.getResources().getString(b48Var.Y);
                        int i5 = b48Var.K;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                to6.k("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            to6.k("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (h28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && b48Var != null) {
                        long j2 = b48Var.c;
                        pr6 pr6Var2 = a8g.a;
                        int i6 = b48Var.S;
                        if (j2 == 10000) {
                            i6 = b48Var.T;
                        } else if (j2 == 30000) {
                            i6 = b48Var.U;
                        }
                        int i7 = b48Var.w;
                        if (j2 == 10000) {
                            i7 = b48Var.x;
                        } else if (j2 == 30000) {
                            i7 = b48Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                to6.k("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            to6.k("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (h28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (h28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            rp9 rp9Var = this.k;
            w3e w3eVar = this.l;
            if (w3eVar != null) {
                rp9Var.removeCallbacks(w3eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    rp9Var.postDelayed(w3eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        hwf hwfVar = this.j;
        if (hwfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            pq2 pq2Var = hwfVar.i;
            pq2Var.K();
            pq2Var.f = null;
            NotificationManager notificationManager = hwfVar.b;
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
        ma7 ma7Var;
        k67 k67Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        ma7 ma7Var2 = this.p;
        if (ma7Var2 != null) {
            z97 z97Var = (z97) ma7Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            lq9 lq9Var = this.n;
            b48 b48Var = this.e;
            if (lq9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(1.0f, i, (lq9Var.s() == 0 || lq9Var.j()) ? 0L : lq9Var.a());
                if (i == 0) {
                    b = fVar.b();
                } else {
                    mke mkeVar = b48Var != null ? b48Var.Z : null;
                    lq9 lq9Var2 = this.n;
                    long j = (lq9Var2 == null || lq9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (mkeVar != null) {
                        ArrayList a = a8g.a(mkeVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                h28 h28Var = (h28) obj;
                                int i4 = size;
                                String str = h28Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, h28Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (b48Var != null) {
                        ArrayList arrayList2 = b48Var.a;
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
            ma7Var2.v0(b);
            if (b48Var != null && b48Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (b48Var != null && b48Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                z97Var.a.setExtras(bundle);
            }
            if (i == 0) {
                ma7Var2.u0(new MediaMetadataCompat(new Bundle()));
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
                    z97Var.a.setSessionActivity(activity);
                }
            }
            lq9 lq9Var3 = this.n;
            if (lq9Var3 == null || (ma7Var = this.p) == null || mediaInfo == null || (k67Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = k67Var.b;
            long j2 = lq9Var3.j() ? 0L : mediaInfo.e;
            k67.d(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            k67.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            ma7 ma7Var3 = this.p;
            if (ma7Var3 == null || (metadata = ((a) ((yi4) ma7Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                ru ruVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            ci3 ci3Var = mediaMetadataCompat == null ? new ci3((byte) 23) : new ci3(mediaMetadataCompat);
            ci3Var.R0(j2);
            if (string != null) {
                ci3Var.S0("android.media.metadata.TITLE", string);
                ci3Var.S0("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                ci3Var.S0("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            ma7Var.u0(new MediaMetadataCompat((Bundle) ci3Var.a));
            Uri d = d(k67Var);
            if (d != null) {
                this.h.J(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(k67Var);
            if (d2 != null) {
                this.i.J(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

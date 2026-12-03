// default package

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class q00 {
    public static final te9 e;
    public static final q00 f;
    public static final te9 g;
    public static final ns5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final js5 c;
    public final js5 d;

    static {
        te9 u = js5.u(12);
        e = u;
        f = new q00(js5.u(p00.d), u, te9.e);
        Object[] objArr = {2, 5, 6};
        m1f.a(3, objArr);
        g = js5.o(3, objArr);
        wp wpVar = new wp(4);
        wpVar.x(5, 6);
        wpVar.x(17, 6);
        wpVar.x(7, 6);
        wpVar.x(30, 10);
        wpVar.x(18, 6);
        wpVar.x(6, 8);
        wpVar.x(8, 8);
        wpVar.x(14, 8);
        h = wpVar.e(true);
    }

    public q00(te9 te9Var, js5 js5Var, List list) {
        for (int i = 0; i < te9Var.d; i++) {
            p00 p00Var = (p00) te9Var.get(i);
            this.a.put(p00Var.a, p00Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((p00) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = js5.q(js5Var);
        this.d = js5.q(list);
    }

    public static te9 a(int[] iArr, int i) {
        gs5 p = js5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new p00(i2, i));
        }
        return p.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q00 b(Context context, Intent intent, n00 n00Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = g10.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.e(e2, n00Var) : null;
        }
        js5 b = audioDeviceInfo != null ? gua.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (hic.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.d(e2, n00Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (gpe.a(audioDeviceInfo2.getType())) {
                return new q00(js5.u(p00.d), b, list);
            }
        }
        us5 us5Var = new us5(4);
        us5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (hic.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            te9 f2 = ds.f(n00Var);
            f2.getClass();
            us5Var.d(f2);
            return new q00(a(uwe.e(us5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            te9 te9Var = g;
            te9Var.getClass();
            us5Var.d(te9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new q00(a(uwe.e(us5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = uwe.a(intArrayExtra);
            a.getClass();
            us5Var.d(a);
        }
        return new q00(a(uwe.e(us5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(n00 n00Var, dr4 dr4Var) {
        String str = dr4Var.t;
        int i = dr4Var.O;
        int i2 = dr4Var.N;
        str.getClass();
        int c = jk7.c(str, dr4Var.l);
        Integer valueOf = Integer.valueOf(c);
        ns5 ns5Var = h;
        if (!ns5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !hic.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !hic.k(sparseArray, 8)) || (c == 30 && !hic.k(sparseArray, 30))) {
            c = 7;
        }
        if (!hic.k(sparseArray, c)) {
            return null;
        }
        p00 p00Var = (p00) sparseArray.get(c);
        p00Var.getClass();
        int i4 = p00Var.b;
        vs5 vs5Var = p00Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = dr4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = p00Var.a;
            if (vs5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = ds.h(i6, i5, n00Var);
                } else {
                    Object obj = ns5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!dr4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                p00 p00Var2 = p00.d;
                if (vs5Var != null) {
                    int t = i != -1 ? i : hic.t(i2);
                    if (t != 0) {
                        z = vs5Var.contains(Integer.valueOf(t));
                    }
                } else if (i2 <= i4) {
                    z = true;
                }
                if (!z) {
                    return null;
                }
            } else if (i2 > 10) {
                return null;
            }
            i4 = i2;
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 <= 28) {
            if (i4 == 7) {
                i3 = 8;
            } else if (i4 != 3) {
                if (i4 != 4) {
                }
            }
            HashSet hashSet = dx6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = hic.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = dx6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = hic.t(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q00)) {
            return false;
        }
        q00 q00Var = (q00) obj;
        return hic.m(this.a, q00Var.a) && this.b == q00Var.b && Objects.equals(this.c, q00Var.c) && Objects.equals(this.d, q00Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((hic.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a10 {
    public static final dh9 e;
    public static final a10 f;
    public static final dh9 g;
    public static final fu5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final bu5 c;
    public final bu5 d;

    static {
        dh9 u = bu5.u(12);
        e = u;
        f = new a10(bu5.u(z00.d), u, dh9.e);
        Object[] objArr = {2, 5, 6};
        v3f.a(3, objArr);
        g = bu5.o(3, objArr);
        jq jqVar = new jq(4);
        jqVar.w(5, 6);
        jqVar.w(17, 6);
        jqVar.w(7, 6);
        jqVar.w(30, 10);
        jqVar.w(18, 6);
        jqVar.w(6, 8);
        jqVar.w(8, 8);
        jqVar.w(14, 8);
        h = jqVar.e(true);
    }

    public a10(dh9 dh9Var, bu5 bu5Var, List list) {
        for (int i = 0; i < dh9Var.d; i++) {
            z00 z00Var = (z00) dh9Var.get(i);
            this.a.put(z00Var.a, z00Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((z00) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = bu5.q(bu5Var);
        this.d = bu5.q(list);
    }

    public static dh9 a(int[] iArr, int i) {
        yt5 p = bu5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new z00(i2, i));
        }
        return p.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a10 b(Context context, Intent intent, x00 x00Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = q10.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.f(e2, x00Var) : null;
        }
        bu5 b = audioDeviceInfo != null ? rwa.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (nkc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.e(e2, x00Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (lre.a(audioDeviceInfo2.getType())) {
                return new a10(bu5.u(z00.d), b, list);
            }
        }
        mu5 mu5Var = new mu5(4);
        mu5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (nkc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            dh9 f2 = sd.f(x00Var);
            f2.getClass();
            mu5Var.d(f2);
            return new a10(a(aze.e(mu5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            dh9 dh9Var = g;
            dh9Var.getClass();
            mu5Var.d(dh9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new a10(a(aze.e(mu5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = aze.a(intArrayExtra);
            a.getClass();
            mu5Var.d(a);
        }
        return new a10(a(aze.e(mu5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(x00 x00Var, sr4 sr4Var) {
        String str = sr4Var.t;
        int i = sr4Var.O;
        int i2 = sr4Var.N;
        str.getClass();
        int c = tl7.c(str, sr4Var.l);
        Integer valueOf = Integer.valueOf(c);
        fu5 fu5Var = h;
        if (!fu5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !nkc.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !nkc.k(sparseArray, 8)) || (c == 30 && !nkc.k(sparseArray, 30))) {
            c = 7;
        }
        if (!nkc.k(sparseArray, c)) {
            return null;
        }
        z00 z00Var = (z00) sparseArray.get(c);
        z00Var.getClass();
        int i4 = z00Var.b;
        nu5 nu5Var = z00Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = sr4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = z00Var.a;
            if (nu5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = sd.h(i6, i5, x00Var);
                } else {
                    Object obj = fu5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!sr4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                z00 z00Var2 = z00.d;
                if (nu5Var != null) {
                    int t = i != -1 ? i : nkc.t(i2);
                    if (t != 0) {
                        z = nu5Var.contains(Integer.valueOf(t));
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
            HashSet hashSet = ny6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = nkc.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = ny6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = nkc.t(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a10)) {
            return false;
        }
        a10 a10Var = (a10) obj;
        return nkc.m(this.a, a10Var.a) && this.b == a10Var.b && Objects.equals(this.c, a10Var.c) && Objects.equals(this.d, a10Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((nkc.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

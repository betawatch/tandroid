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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b10 {
    public static final ji9 e;
    public static final b10 f;
    public static final ji9 g;
    public static final dv5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final zu5 c;
    public final zu5 d;

    static {
        ji9 u = zu5.u(12);
        e = u;
        f = new b10(zu5.u(a10.d), u, ji9.e);
        Object[] objArr = {2, 5, 6};
        d6f.a(3, objArr);
        g = zu5.o(3, objArr);
        kq kqVar = new kq(4);
        kqVar.w(5, 6);
        kqVar.w(17, 6);
        kqVar.w(7, 6);
        kqVar.w(30, 10);
        kqVar.w(18, 6);
        kqVar.w(6, 8);
        kqVar.w(8, 8);
        kqVar.w(14, 8);
        h = kqVar.e(true);
    }

    public b10(ji9 ji9Var, zu5 zu5Var, List list) {
        for (int i = 0; i < ji9Var.d; i++) {
            a10 a10Var = (a10) ji9Var.get(i);
            this.a.put(a10Var.a, a10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((a10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = zu5.q(zu5Var);
        this.d = zu5.q(list);
    }

    public static ji9 a(int[] iArr, int i) {
        wu5 p = zu5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new a10(i2, i));
        }
        return p.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b10 b(Context context, Intent intent, y00 y00Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = q10.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.f(e2, y00Var) : null;
        }
        zu5 b = audioDeviceInfo != null ? eya.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (pmc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.e(e2, y00Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (rte.a(audioDeviceInfo2.getType())) {
                return new b10(zu5.u(a10.d), b, list);
            }
        }
        kv5 kv5Var = new kv5(4);
        kv5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (pmc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            ji9 f2 = td.f(y00Var);
            f2.getClass();
            kv5Var.d(f2);
            return new b10(a(h1f.e(kv5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            ji9 ji9Var = g;
            ji9Var.getClass();
            kv5Var.d(ji9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new b10(a(h1f.e(kv5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = h1f.a(intArrayExtra);
            a.getClass();
            kv5Var.d(a);
        }
        return new b10(a(h1f.e(kv5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(y00 y00Var, is4 is4Var) {
        String str = is4Var.t;
        int i = is4Var.O;
        int i2 = is4Var.N;
        str.getClass();
        int c = um7.c(str, is4Var.l);
        Integer valueOf = Integer.valueOf(c);
        dv5 dv5Var = h;
        if (!dv5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !pmc.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !pmc.k(sparseArray, 8)) || (c == 30 && !pmc.k(sparseArray, 30))) {
            c = 7;
        }
        if (!pmc.k(sparseArray, c)) {
            return null;
        }
        a10 a10Var = (a10) sparseArray.get(c);
        a10Var.getClass();
        int i4 = a10Var.b;
        lv5 lv5Var = a10Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = is4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = a10Var.a;
            if (lv5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = td.h(i6, i5, y00Var);
                } else {
                    Object obj = dv5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!is4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                a10 a10Var2 = a10.d;
                if (lv5Var != null) {
                    int t = i != -1 ? i : pmc.t(i2);
                    if (t != 0) {
                        z = lv5Var.contains(Integer.valueOf(t));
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
            HashSet hashSet = mz6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = pmc.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = mz6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = pmc.t(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b10)) {
            return false;
        }
        b10 b10Var = (b10) obj;
        return pmc.m(this.a, b10Var.a) && this.b == b10Var.b && Objects.equals(this.c, b10Var.c) && Objects.equals(this.d, b10Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((pmc.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

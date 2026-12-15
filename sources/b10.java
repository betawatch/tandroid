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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b10 {
    public static final ii9 e;
    public static final b10 f;
    public static final ii9 g;
    public static final cv5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final yu5 c;
    public final yu5 d;

    static {
        ii9 u = yu5.u(12);
        e = u;
        f = new b10(yu5.u(a10.d), u, ii9.e);
        Object[] objArr = {2, 5, 6};
        b6f.a(3, objArr);
        g = yu5.o(3, objArr);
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

    public b10(ii9 ii9Var, yu5 yu5Var, List list) {
        for (int i = 0; i < ii9Var.d; i++) {
            a10 a10Var = (a10) ii9Var.get(i);
            this.a.put(a10Var.a, a10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((a10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = yu5.q(yu5Var);
        this.d = yu5.q(list);
    }

    public static ii9 a(int[] iArr, int i) {
        vu5 p = yu5.p();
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
        yu5 b = audioDeviceInfo != null ? dya.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (nmc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.e(e2, y00Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (pte.a(audioDeviceInfo2.getType())) {
                return new b10(yu5.u(a10.d), b, list);
            }
        }
        jv5 jv5Var = new jv5(4);
        jv5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (nmc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            ii9 f2 = td.f(y00Var);
            f2.getClass();
            jv5Var.d(f2);
            return new b10(a(f1f.e(jv5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            ii9 ii9Var = g;
            ii9Var.getClass();
            jv5Var.d(ii9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new b10(a(f1f.e(jv5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = f1f.a(intArrayExtra);
            a.getClass();
            jv5Var.d(a);
        }
        return new b10(a(f1f.e(jv5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(y00 y00Var, hs4 hs4Var) {
        String str = hs4Var.t;
        int i = hs4Var.O;
        int i2 = hs4Var.N;
        str.getClass();
        int c = tm7.c(str, hs4Var.l);
        Integer valueOf = Integer.valueOf(c);
        cv5 cv5Var = h;
        if (!cv5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !nmc.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !nmc.k(sparseArray, 8)) || (c == 30 && !nmc.k(sparseArray, 30))) {
            c = 7;
        }
        if (!nmc.k(sparseArray, c)) {
            return null;
        }
        a10 a10Var = (a10) sparseArray.get(c);
        a10Var.getClass();
        int i4 = a10Var.b;
        kv5 kv5Var = a10Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = hs4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = a10Var.a;
            if (kv5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = td.h(i6, i5, y00Var);
                } else {
                    Object obj = cv5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!hs4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                a10 a10Var2 = a10.d;
                if (kv5Var != null) {
                    int t = i != -1 ? i : nmc.t(i2);
                    if (t != 0) {
                        z = kv5Var.contains(Integer.valueOf(t));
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
            HashSet hashSet = lz6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = nmc.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = lz6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = nmc.t(i3);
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
        return nmc.m(this.a, b10Var.a) && this.b == b10Var.b && Objects.equals(this.c, b10Var.c) && Objects.equals(this.d, b10Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((nmc.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

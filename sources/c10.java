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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class c10 {
    public static final gk9 e;
    public static final c10 f;
    public static final gk9 g;
    public static final pv5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final lv5 c;
    public final lv5 d;

    static {
        gk9 u = lv5.u(12);
        e = u;
        f = new c10(lv5.u(b10.d), u, gk9.e);
        Object[] objArr = {2, 5, 6};
        i9f.a(3, objArr);
        g = lv5.o(3, objArr);
        kq kqVar = new kq(4);
        kqVar.x(5, 6);
        kqVar.x(17, 6);
        kqVar.x(7, 6);
        kqVar.x(30, 10);
        kqVar.x(18, 6);
        kqVar.x(6, 8);
        kqVar.x(8, 8);
        kqVar.x(14, 8);
        h = kqVar.d(true);
    }

    public c10(gk9 gk9Var, lv5 lv5Var, List list) {
        for (int i = 0; i < gk9Var.d; i++) {
            b10 b10Var = (b10) gk9Var.get(i);
            this.a.put(b10Var.a, b10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((b10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = lv5.q(lv5Var);
        this.d = lv5.q(list);
    }

    public static gk9 a(int[] iArr, int i) {
        iv5 p = lv5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new b10(i2, i));
        }
        return p.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c10 b(Context context, Intent intent, z00 z00Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = q10.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.e(e2, z00Var) : null;
        }
        lv5 b = audioDeviceInfo != null ? e0b.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (spc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.d(e2, z00Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (uwe.a(audioDeviceInfo2.getType())) {
                return new c10(lv5.u(b10.d), b, list);
            }
        }
        wv5 wv5Var = new wv5(4);
        wv5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (spc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            gk9 f2 = td.f(z00Var);
            f2.getClass();
            wv5Var.d(f2);
            return new c10(a(o4f.e(wv5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            gk9 gk9Var = g;
            gk9Var.getClass();
            wv5Var.d(gk9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new c10(a(o4f.e(wv5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = o4f.a(intArrayExtra);
            a.getClass();
            wv5Var.d(a);
        }
        return new c10(a(o4f.e(wv5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(z00 z00Var, is4 is4Var) {
        String str = is4Var.t;
        int i = is4Var.O;
        int i2 = is4Var.N;
        str.getClass();
        int c = yn7.c(str, is4Var.l);
        Integer valueOf = Integer.valueOf(c);
        pv5 pv5Var = h;
        if (!pv5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !spc.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !spc.k(sparseArray, 8)) || (c == 30 && !spc.k(sparseArray, 30))) {
            c = 7;
        }
        if (!spc.k(sparseArray, c)) {
            return null;
        }
        b10 b10Var = (b10) sparseArray.get(c);
        b10Var.getClass();
        int i4 = b10Var.b;
        xv5 xv5Var = b10Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = is4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = b10Var.a;
            if (xv5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = td.h(i6, i5, z00Var);
                } else {
                    Object obj = pv5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!is4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                b10 b10Var2 = b10.d;
                if (xv5Var != null) {
                    int t = i != -1 ? i : spc.t(i2);
                    if (t != 0) {
                        z = xv5Var.contains(Integer.valueOf(t));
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
            HashSet hashSet = q07.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = spc.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = q07.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = spc.t(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c10)) {
            return false;
        }
        c10 c10Var = (c10) obj;
        return spc.m(this.a, c10Var.a) && this.b == c10Var.b && Objects.equals(this.c, c10Var.c) && Objects.equals(this.d, c10Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((spc.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

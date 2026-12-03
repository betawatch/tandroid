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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class q00 {
    public static final se9 e;
    public static final q00 f;
    public static final se9 g;
    public static final ms5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final is5 c;
    public final is5 d;

    static {
        se9 u = is5.u(12);
        e = u;
        f = new q00(is5.u(p00.d), u, se9.e);
        Object[] objArr = {2, 5, 6};
        l1f.a(3, objArr);
        g = is5.o(3, objArr);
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

    public q00(se9 se9Var, is5 is5Var, List list) {
        for (int i = 0; i < se9Var.d; i++) {
            p00 p00Var = (p00) se9Var.get(i);
            this.a.put(p00Var.a, p00Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((p00) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = is5.q(is5Var);
        this.d = is5.q(list);
    }

    public static se9 a(int[] iArr, int i) {
        fs5 p = is5.p();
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
        is5 b = audioDeviceInfo != null ? fua.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (gic.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.d(e2, n00Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (fpe.a(audioDeviceInfo2.getType())) {
                return new q00(is5.u(p00.d), b, list);
            }
        }
        ts5 ts5Var = new ts5(4);
        ts5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (gic.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            se9 f2 = ds.f(n00Var);
            f2.getClass();
            ts5Var.d(f2);
            return new q00(a(twe.e(ts5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            se9 se9Var = g;
            se9Var.getClass();
            ts5Var.d(se9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new q00(a(twe.e(ts5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = twe.a(intArrayExtra);
            a.getClass();
            ts5Var.d(a);
        }
        return new q00(a(twe.e(ts5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(n00 n00Var, cr4 cr4Var) {
        String str = cr4Var.t;
        int i = cr4Var.O;
        int i2 = cr4Var.N;
        str.getClass();
        int c = ik7.c(str, cr4Var.l);
        Integer valueOf = Integer.valueOf(c);
        ms5 ms5Var = h;
        if (!ms5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !gic.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !gic.k(sparseArray, 8)) || (c == 30 && !gic.k(sparseArray, 30))) {
            c = 7;
        }
        if (!gic.k(sparseArray, c)) {
            return null;
        }
        p00 p00Var = (p00) sparseArray.get(c);
        p00Var.getClass();
        int i4 = p00Var.b;
        us5 us5Var = p00Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = cr4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = p00Var.a;
            if (us5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = ds.h(i6, i5, n00Var);
                } else {
                    Object obj = ms5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!cr4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                p00 p00Var2 = p00.d;
                if (us5Var != null) {
                    int t = i != -1 ? i : gic.t(i2);
                    if (t != 0) {
                        z = us5Var.contains(Integer.valueOf(t));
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
            HashSet hashSet = cx6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = gic.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = cx6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = gic.t(i3);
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
        return gic.m(this.a, q00Var.a) && this.b == q00Var.b && Objects.equals(this.c, q00Var.c) && Objects.equals(this.d, q00Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((gic.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

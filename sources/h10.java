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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h10 {
    public static final hp9 e;
    public static final h10 f;
    public static final hp9 g;
    public static final yz5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final uz5 c;
    public final uz5 d;

    static {
        hp9 u = uz5.u(12);
        e = u;
        f = new h10(uz5.u(g10.d), u, hp9.e);
        Object[] objArr = {2, 5, 6};
        ygf.a(3, objArr);
        g = uz5.o(3, objArr);
        lq lqVar = new lq(4);
        lqVar.x(5, 6);
        lqVar.x(17, 6);
        lqVar.x(7, 6);
        lqVar.x(30, 10);
        lqVar.x(18, 6);
        lqVar.x(6, 8);
        lqVar.x(8, 8);
        lqVar.x(14, 8);
        h = lqVar.d(true);
    }

    public h10(hp9 hp9Var, uz5 uz5Var, List list) {
        for (int i = 0; i < hp9Var.d; i++) {
            g10 g10Var = (g10) hp9Var.get(i);
            this.a.put(g10Var.a, g10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((g10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = uz5.q(uz5Var);
        this.d = uz5.q(list);
    }

    public static hp9 a(int[] iArr, int i) {
        sz5 p = uz5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new g10(i2, i));
        }
        return p.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c3, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static h10 b(Context context, Intent intent, e10 e10Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = a20.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.f(e2, e10Var) : null;
        }
        uz5 b = audioDeviceInfo != null ? c6b.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (ovc.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.e(e2, e10Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (m4f.a(audioDeviceInfo2.getType())) {
                return new h10(uz5.u(g10.d), b, list);
            }
        }
        f06 f06Var = new f06(4);
        f06Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (ovc.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            f06Var.g(ud.h(e10Var));
            return new h10(a(bcf.f(f06Var.h()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            f06Var.g(g);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new h10(a(bcf.f(f06Var.h()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            f06Var.g(bcf.a(intArrayExtra));
        }
        return new h10(a(bcf.f(f06Var.h()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(e10 e10Var, ew4 ew4Var) {
        String str = ew4Var.t;
        int i = ew4Var.O;
        int i2 = ew4Var.N;
        str.getClass();
        int c = ns7.c(str, ew4Var.l);
        Integer valueOf = Integer.valueOf(c);
        yz5 yz5Var = h;
        if (!yz5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !ovc.l(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !ovc.l(sparseArray, 8)) || (c == 30 && !ovc.l(sparseArray, 30))) {
            c = 7;
        }
        if (!ovc.l(sparseArray, c)) {
            return null;
        }
        g10 g10Var = (g10) sparseArray.get(c);
        g10Var.getClass();
        int i4 = g10Var.b;
        g06 g06Var = g10Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = ew4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = g10Var.a;
            if (g06Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = ud.l(i6, i5, e10Var);
                } else {
                    Object obj = yz5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!ew4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                g10 g10Var2 = g10.d;
                if (g06Var != null) {
                    int v = i != -1 ? i : ovc.v(i2);
                    if (v != 0) {
                        z = g06Var.contains(Integer.valueOf(v));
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
            HashSet hashSet = h57.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = ovc.v(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = h57.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = ovc.v(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h10)) {
            return false;
        }
        h10 h10Var = (h10) obj;
        return ovc.n(this.a, h10Var.a) && this.b == h10Var.b && Objects.equals(this.c, h10Var.c) && Objects.equals(this.d, h10Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((ovc.o(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

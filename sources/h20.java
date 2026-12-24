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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h20 {
    public static final zq9 e;
    public static final h20 f;
    public static final zq9 g;
    public static final f16 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final b16 c;
    public final b16 d;

    static {
        zq9 u = b16.u(12);
        e = u;
        f = new h20(b16.u(g20.d), u, zq9.e);
        Object[] objArr = {2, 5, 6};
        ljf.a(3, objArr);
        g = b16.o(3, objArr);
        lr lrVar = new lr(4);
        lrVar.x(5, 6);
        lrVar.x(17, 6);
        lrVar.x(7, 6);
        lrVar.x(30, 10);
        lrVar.x(18, 6);
        lrVar.x(6, 8);
        lrVar.x(8, 8);
        lrVar.x(14, 8);
        h = lrVar.e(true);
    }

    public h20(zq9 zq9Var, b16 b16Var, List list) {
        for (int i = 0; i < zq9Var.d; i++) {
            g20 g20Var = (g20) zq9Var.get(i);
            this.a.put(g20Var.a, g20Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((g20) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = b16.q(b16Var);
        this.d = b16.q(list);
    }

    public static zq9 a(int[] iArr, int i) {
        z06 p = b16.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new g20(i2, i));
        }
        return p.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c3, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static h20 b(Context context, Intent intent, e20 e20Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = b30.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.e(e2, e20Var) : null;
        }
        b16 b = audioDeviceInfo != null ? y7b.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (ayc.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.d(e2, e20Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (z6f.a(audioDeviceInfo2.getType())) {
                return new h20(b16.u(g20.d), b, list);
            }
        }
        m16 m16Var = new m16(4);
        m16Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (ayc.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            m16Var.g(ue.h(e20Var));
            return new h20(a(oef.f(m16Var.h()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            m16Var.g(g);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new h20(a(oef.f(m16Var.h()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            m16Var.g(oef.a(intArrayExtra));
        }
        return new h20(a(oef.f(m16Var.h()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(e20 e20Var, ix4 ix4Var) {
        String str = ix4Var.t;
        int i = ix4Var.O;
        int i2 = ix4Var.N;
        str.getClass();
        int c = zt7.c(str, ix4Var.l);
        Integer valueOf = Integer.valueOf(c);
        f16 f16Var = h;
        if (!f16Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !ayc.l(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !ayc.l(sparseArray, 8)) || (c == 30 && !ayc.l(sparseArray, 30))) {
            c = 7;
        }
        if (!ayc.l(sparseArray, c)) {
            return null;
        }
        g20 g20Var = (g20) sparseArray.get(c);
        g20Var.getClass();
        int i4 = g20Var.b;
        n16 n16Var = g20Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = ix4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = g20Var.a;
            if (n16Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = ue.l(i6, i5, e20Var);
                } else {
                    Object obj = f16Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!ix4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                g20 g20Var2 = g20.d;
                if (n16Var != null) {
                    int v = i != -1 ? i : ayc.v(i2);
                    if (v != 0) {
                        z = n16Var.contains(Integer.valueOf(v));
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
            HashSet hashSet = t67.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = ayc.v(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = t67.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = ayc.v(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h20)) {
            return false;
        }
        h20 h20Var = (h20) obj;
        return ayc.n(this.a, h20Var.a) && this.b == h20Var.b && Objects.equals(this.c, h20Var.c) && Objects.equals(this.d, h20Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((ayc.o(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

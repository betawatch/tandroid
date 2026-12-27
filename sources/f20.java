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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f20 {
    public static final tq9 e;
    public static final f20 f;
    public static final tq9 g;
    public static final x06 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final t06 c;
    public final t06 d;

    static {
        tq9 u = t06.u(12);
        e = u;
        f = new f20(t06.u(e20.d), u, tq9.e);
        Object[] objArr = {2, 5, 6};
        u2h.a(3, objArr);
        g = t06.o(3, objArr);
        jr jrVar = new jr(4);
        jrVar.x(5, 6);
        jrVar.x(17, 6);
        jrVar.x(7, 6);
        jrVar.x(30, 10);
        jrVar.x(18, 6);
        jrVar.x(6, 8);
        jrVar.x(8, 8);
        jrVar.x(14, 8);
        h = jrVar.e(true);
    }

    public f20(tq9 tq9Var, t06 t06Var, List list) {
        for (int i = 0; i < tq9Var.d; i++) {
            e20 e20Var = (e20) tq9Var.get(i);
            this.a.put(e20Var.a, e20Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((e20) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = t06.q(t06Var);
        this.d = t06.q(list);
    }

    public static tq9 a(int[] iArr, int i) {
        r06 p = t06.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new e20(i2, i));
        }
        return p.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c3, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static f20 b(Context context, Intent intent, c20 c20Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = z20.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.e(e2, c20Var) : null;
        }
        t06 b = audioDeviceInfo != null ? r7b.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (ghe.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.d(e2, c20Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (kqg.a(audioDeviceInfo2.getType())) {
                return new f20(t06.u(e20.d), b, list);
            }
        }
        e16 e16Var = new e16(4);
        e16Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (ghe.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            e16Var.g(te.h(c20Var));
            return new f20(a(wxg.f(e16Var.h()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            e16Var.g(g);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new f20(a(wxg.f(e16Var.h()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            e16Var.g(wxg.a(intArrayExtra));
        }
        return new f20(a(wxg.f(e16Var.h()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(c20 c20Var, cx4 cx4Var) {
        String str = cx4Var.t;
        int i = cx4Var.O;
        int i2 = cx4Var.N;
        str.getClass();
        int c = vt7.c(str, cx4Var.l);
        Integer valueOf = Integer.valueOf(c);
        x06 x06Var = h;
        if (!x06Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !ghe.l(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !ghe.l(sparseArray, 8)) || (c == 30 && !ghe.l(sparseArray, 30))) {
            c = 7;
        }
        if (!ghe.l(sparseArray, c)) {
            return null;
        }
        e20 e20Var = (e20) sparseArray.get(c);
        e20Var.getClass();
        int i4 = e20Var.b;
        f16 f16Var = e20Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = cx4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = e20Var.a;
            if (f16Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = te.l(i6, i5, c20Var);
                } else {
                    Object obj = x06Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!cx4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                e20 e20Var2 = e20.d;
                if (f16Var != null) {
                    int v = i != -1 ? i : ghe.v(i2);
                    if (v != 0) {
                        z = f16Var.contains(Integer.valueOf(v));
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
            HashSet hashSet = m67.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = ghe.v(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = m67.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = ghe.v(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f20)) {
            return false;
        }
        f20 f20Var = (f20) obj;
        return ghe.n(this.a, f20Var.a) && this.b == f20Var.b && Objects.equals(this.c, f20Var.c) && Objects.equals(this.d, f20Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((ghe.o(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

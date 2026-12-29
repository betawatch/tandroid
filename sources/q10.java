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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class q10 {
    public static final gj9 e;
    public static final q10 f;
    public static final gj9 g;
    public static final jv5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final fv5 c;
    public final fv5 d;

    static {
        gj9 u = fv5.u(12);
        e = u;
        f = new q10(fv5.u(p10.d), u, gj9.e);
        Object[] objArr = {2, 5, 6};
        fxh.a(3, objArr);
        g = fv5.o(3, objArr);
        wq wqVar = new wq(4);
        wqVar.x(5, 6);
        wqVar.x(17, 6);
        wqVar.x(7, 6);
        wqVar.x(30, 10);
        wqVar.x(18, 6);
        wqVar.x(6, 8);
        wqVar.x(8, 8);
        wqVar.x(14, 8);
        h = wqVar.d(true);
    }

    public q10(gj9 gj9Var, fv5 fv5Var, List list) {
        for (int i = 0; i < gj9Var.d; i++) {
            p10 p10Var = (p10) gj9Var.get(i);
            this.a.put(p10Var.a, p10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((p10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = fv5.q(fv5Var);
        this.d = fv5.q(list);
    }

    public static gj9 a(int[] iArr, int i) {
        dv5 p = fv5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new p10(i2, i));
        }
        return p.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c3, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q10 b(Context context, Intent intent, n10 n10Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = k20.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.f(e2, n10Var) : null;
        }
        fv5 b = audioDeviceInfo != null ? kya.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (lbf.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.e(e2, n10Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (vkh.a(audioDeviceInfo2.getType())) {
                return new q10(fv5.u(p10.d), b, list);
            }
        }
        qv5 qv5Var = new qv5(4);
        qv5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (lbf.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            qv5Var.g(pe.h(n10Var));
            return new q10(a(xsh.f(qv5Var.h()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            qv5Var.g(g);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new q10(a(xsh.f(qv5Var.h()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            qv5Var.g(xsh.a(intArrayExtra));
        }
        return new q10(a(xsh.f(qv5Var.h()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(n10 n10Var, et4 et4Var) {
        String str = et4Var.t;
        int i = et4Var.O;
        int i2 = et4Var.N;
        str.getClass();
        int c = xn7.c(str, et4Var.l);
        Integer valueOf = Integer.valueOf(c);
        jv5 jv5Var = h;
        if (!jv5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !lbf.l(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !lbf.l(sparseArray, 8)) || (c == 30 && !lbf.l(sparseArray, 30))) {
            c = 7;
        }
        if (!lbf.l(sparseArray, c)) {
            return null;
        }
        p10 p10Var = (p10) sparseArray.get(c);
        p10Var.getClass();
        int i4 = p10Var.b;
        rv5 rv5Var = p10Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = et4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = p10Var.a;
            if (rv5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = pe.l(i6, i5, n10Var);
                } else {
                    Object obj = jv5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!et4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                p10 p10Var2 = p10.d;
                if (rv5Var != null) {
                    int v = i != -1 ? i : lbf.v(i2);
                    if (v != 0) {
                        z = rv5Var.contains(Integer.valueOf(v));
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
            HashSet hashSet = v07.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = lbf.v(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = v07.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = lbf.v(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q10)) {
            return false;
        }
        q10 q10Var = (q10) obj;
        return lbf.n(this.a, q10Var.a) && this.b == q10Var.b && Objects.equals(this.c, q10Var.c) && Objects.equals(this.d, q10Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((lbf.o(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k10 {
    public static final da9 e;
    public static final k10 f;
    public static final da9 g;
    public static final bq5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final xp5 c;
    public final xp5 d;

    static {
        da9 u = xp5.u(12);
        e = u;
        f = new k10(xp5.u(j10.d), u, da9.e);
        Object[] objArr = {2, 5, 6};
        s5i.a(3, objArr);
        g = xp5.o(3, objArr);
        yq yqVar = new yq(4, (byte) 6);
        yqVar.N(5, 6);
        yqVar.N(17, 6);
        yqVar.N(7, 6);
        yqVar.N(30, 10);
        yqVar.N(18, 6);
        yqVar.N(6, 8);
        yqVar.N(8, 8);
        yqVar.N(14, 8);
        h = yqVar.g(true);
    }

    public k10(da9 da9Var, xp5 xp5Var, List list) {
        for (int i = 0; i < da9Var.d; i++) {
            j10 j10Var = (j10) da9Var.get(i);
            this.a.put(j10Var.a, j10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((j10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = xp5.q(xp5Var);
        this.d = xp5.q(list);
    }

    public static da9 a(int[] iArr, int i) {
        vp5 p = xp5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new j10(i2, i));
        }
        return p.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c3, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static k10 b(Context context, Intent intent, h10 h10Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = e20.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? v4.f(e2, h10Var) : null;
        }
        xp5 b = audioDeviceInfo != null ? wma.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (ojf.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return v4.e(e2, h10Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (gth.a(audioDeviceInfo2.getType())) {
                return new k10(xp5.u(j10.d), b, list);
            }
        }
        iq5 iq5Var = new iq5(4);
        iq5Var.f(2);
        if (Build.VERSION.SDK_INT >= 29 && (ojf.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            iq5Var.g(re.h(h10Var));
            return new k10(a(k1i.f(iq5Var.h()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            iq5Var.g(g);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new k10(a(k1i.f(iq5Var.h()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            iq5Var.g(k1i.a(intArrayExtra));
        }
        return new k10(a(k1i.f(iq5Var.h()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(h10 h10Var, wo4 wo4Var) {
        String str = wo4Var.t;
        int i = wo4Var.O;
        int i2 = wo4Var.N;
        str.getClass();
        int c = ch7.c(str, wo4Var.l);
        Integer valueOf = Integer.valueOf(c);
        bq5 bq5Var = h;
        if (!bq5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !ojf.l(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !ojf.l(sparseArray, 8)) || (c == 30 && !ojf.l(sparseArray, 30))) {
            c = 7;
        }
        if (!ojf.l(sparseArray, c)) {
            return null;
        }
        j10 j10Var = (j10) sparseArray.get(c);
        j10Var.getClass();
        int i4 = j10Var.b;
        jq5 jq5Var = j10Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = wo4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = j10Var.a;
            if (jq5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = re.l(i6, i5, h10Var);
                } else {
                    Object obj = bq5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!wo4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                j10 j10Var2 = j10.d;
                if (jq5Var != null) {
                    int v = i != -1 ? i : ojf.v(i2);
                    if (v != 0) {
                        z = jq5Var.contains(Integer.valueOf(v));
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
            HashSet hashSet = qu6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = ojf.v(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = qu6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = ojf.v(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k10)) {
            return false;
        }
        k10 k10Var = (k10) obj;
        return ojf.n(this.a, k10Var.a) && this.b == k10Var.b && Objects.equals(this.c, k10Var.c) && Objects.equals(this.d, k10Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((ojf.o(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

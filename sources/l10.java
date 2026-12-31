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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l10 {
    public static final wd9 e;
    public static final l10 f;
    public static final wd9 g;
    public static final zr5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final vr5 c;
    public final vr5 d;

    static {
        wd9 u = vr5.u(12);
        e = u;
        f = new l10(vr5.u(k10.d), u, wd9.e);
        Object[] objArr = {2, 5, 6};
        q5i.a(3, objArr);
        g = vr5.o(3, objArr);
        yq yqVar = new yq(4, (byte) 6);
        yqVar.y(5, 6);
        yqVar.y(17, 6);
        yqVar.y(7, 6);
        yqVar.y(30, 10);
        yqVar.y(18, 6);
        yqVar.y(6, 8);
        yqVar.y(8, 8);
        yqVar.y(14, 8);
        h = yqVar.e(true);
    }

    public l10(wd9 wd9Var, vr5 vr5Var, List list) {
        for (int i = 0; i < wd9Var.d; i++) {
            k10 k10Var = (k10) wd9Var.get(i);
            this.a.put(k10Var.a, k10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((k10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = vr5.q(vr5Var);
        this.d = vr5.q(list);
    }

    public static wd9 a(int[] iArr, int i) {
        tr5 p = vr5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new k10(i2, i));
        }
        return p.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c3, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static l10 b(Context context, Intent intent, i10 i10Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = f20.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? v4.f(e2, i10Var) : null;
        }
        vr5 b = audioDeviceInfo != null ? sra.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (pjf.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return v4.e(e2, i10Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (hth.a(audioDeviceInfo2.getType())) {
                return new l10(vr5.u(k10.d), b, list);
            }
        }
        gs5 gs5Var = new gs5(4);
        gs5Var.f(2);
        if (Build.VERSION.SDK_INT >= 29 && (pjf.T(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            gs5Var.g(re.h(i10Var));
            return new l10(a(h1i.f(gs5Var.h()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            gs5Var.g(g);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new l10(a(h1i.f(gs5Var.h()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            gs5Var.g(h1i.a(intArrayExtra));
        }
        return new l10(a(h1i.f(gs5Var.h()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(i10 i10Var, qq4 qq4Var) {
        String str = qq4Var.t;
        int i = qq4Var.O;
        int i2 = qq4Var.N;
        str.getClass();
        int c = rj7.c(str, qq4Var.l);
        Integer valueOf = Integer.valueOf(c);
        zr5 zr5Var = h;
        if (!zr5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !pjf.l(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !pjf.l(sparseArray, 8)) || (c == 30 && !pjf.l(sparseArray, 30))) {
            c = 7;
        }
        if (!pjf.l(sparseArray, c)) {
            return null;
        }
        k10 k10Var = (k10) sparseArray.get(c);
        k10Var.getClass();
        int i4 = k10Var.b;
        hs5 hs5Var = k10Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = qq4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = k10Var.a;
            if (hs5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = re.l(i6, i5, i10Var);
                } else {
                    Object obj = zr5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!qq4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                k10 k10Var2 = k10.d;
                if (hs5Var != null) {
                    int v = i != -1 ? i : pjf.v(i2);
                    if (v != 0) {
                        z = hs5Var.contains(Integer.valueOf(v));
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
            HashSet hashSet = xw6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = pjf.v(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = xw6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = pjf.v(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l10)) {
            return false;
        }
        l10 l10Var = (l10) obj;
        return pjf.n(this.a, l10Var.a) && this.b == l10Var.b && Objects.equals(this.c, l10Var.c) && Objects.equals(this.d, l10Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((pjf.o(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

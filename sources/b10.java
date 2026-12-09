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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b10 {
    public static final mh9 e;
    public static final b10 f;
    public static final mh9 g;
    public static final gu5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final cu5 c;
    public final cu5 d;

    static {
        mh9 u = cu5.u(12);
        e = u;
        f = new b10(cu5.u(a10.d), u, mh9.e);
        Object[] objArr = {2, 5, 6};
        e4f.a(3, objArr);
        g = cu5.o(3, objArr);
        jq jqVar = new jq(4);
        jqVar.x(5, 6);
        jqVar.x(17, 6);
        jqVar.x(7, 6);
        jqVar.x(30, 10);
        jqVar.x(18, 6);
        jqVar.x(6, 8);
        jqVar.x(8, 8);
        jqVar.x(14, 8);
        h = jqVar.e(true);
    }

    public b10(mh9 mh9Var, cu5 cu5Var, List list) {
        for (int i = 0; i < mh9Var.d; i++) {
            a10 a10Var = (a10) mh9Var.get(i);
            this.a.put(a10Var.a, a10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((a10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = cu5.q(cu5Var);
        this.d = cu5.q(list);
    }

    public static mh9 a(int[] iArr, int i) {
        zt5 p = cu5.p();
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
        AudioManager e2 = r10.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.f(e2, y00Var) : null;
        }
        cu5 b = audioDeviceInfo != null ? xwa.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (wkc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.e(e2, y00Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (tre.a(audioDeviceInfo2.getType())) {
                return new b10(cu5.u(a10.d), b, list);
            }
        }
        nu5 nu5Var = new nu5(4);
        nu5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (wkc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            mh9 f2 = td.f(y00Var);
            f2.getClass();
            nu5Var.d(f2);
            return new b10(a(jze.e(nu5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            mh9 mh9Var = g;
            mh9Var.getClass();
            nu5Var.d(mh9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new b10(a(jze.e(nu5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = jze.a(intArrayExtra);
            a.getClass();
            nu5Var.d(a);
        }
        return new b10(a(jze.e(nu5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(y00 y00Var, ur4 ur4Var) {
        String str = ur4Var.t;
        int i = ur4Var.O;
        int i2 = ur4Var.N;
        str.getClass();
        int c = gm7.c(str, ur4Var.l);
        Integer valueOf = Integer.valueOf(c);
        gu5 gu5Var = h;
        if (!gu5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !wkc.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !wkc.k(sparseArray, 8)) || (c == 30 && !wkc.k(sparseArray, 30))) {
            c = 7;
        }
        if (!wkc.k(sparseArray, c)) {
            return null;
        }
        a10 a10Var = (a10) sparseArray.get(c);
        a10Var.getClass();
        int i4 = a10Var.b;
        ou5 ou5Var = a10Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = ur4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = a10Var.a;
            if (ou5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = td.h(i6, i5, y00Var);
                } else {
                    Object obj = gu5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!ur4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                a10 a10Var2 = a10.d;
                if (ou5Var != null) {
                    int t = i != -1 ? i : wkc.t(i2);
                    if (t != 0) {
                        z = ou5Var.contains(Integer.valueOf(t));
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
            HashSet hashSet = zy6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = wkc.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = zy6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = wkc.t(i3);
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
        return wkc.m(this.a, b10Var.a) && this.b == b10Var.b && Objects.equals(this.c, b10Var.c) && Objects.equals(this.d, b10Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((wkc.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

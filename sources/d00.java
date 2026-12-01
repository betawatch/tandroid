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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class d00 {
    public static final de9 e;
    public static final d00 f;
    public static final de9 g;
    public static final sr5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final or5 c;
    public final or5 d;

    static {
        de9 u = or5.u(12);
        e = u;
        f = new d00(or5.u(c00.d), u, de9.e);
        Object[] objArr = {2, 5, 6};
        o0f.a(3, objArr);
        g = or5.o(3, objArr);
        jp jpVar = new jp(4);
        jpVar.x(5, 6);
        jpVar.x(17, 6);
        jpVar.x(7, 6);
        jpVar.x(30, 10);
        jpVar.x(18, 6);
        jpVar.x(6, 8);
        jpVar.x(8, 8);
        jpVar.x(14, 8);
        h = jpVar.e(true);
    }

    public d00(de9 de9Var, or5 or5Var, List list) {
        for (int i = 0; i < de9Var.d; i++) {
            c00 c00Var = (c00) de9Var.get(i);
            this.a.put(c00Var.a, c00Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((c00) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = or5.q(or5Var);
        this.d = or5.q(list);
    }

    public static de9 a(int[] iArr, int i) {
        lr5 p = or5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new c00(i2, i));
        }
        return p.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d00 b(Context context, Intent intent, a00 a00Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = t00.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.e(e2, a00Var) : null;
        }
        or5 b = audioDeviceInfo != null ? nta.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (mhc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.d(e2, a00Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (hoe.a(audioDeviceInfo2.getType())) {
                return new d00(or5.u(c00.d), b, list);
            }
        }
        zr5 zr5Var = new zr5(4);
        zr5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (mhc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            de9 f2 = qr.f(a00Var);
            f2.getClass();
            zr5Var.d(f2);
            return new d00(a(wve.e(zr5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            de9 de9Var = g;
            de9Var.getClass();
            zr5Var.d(de9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new d00(a(wve.e(zr5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = wve.a(intArrayExtra);
            a.getClass();
            zr5Var.d(a);
        }
        return new d00(a(wve.e(zr5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(a00 a00Var, jq4 jq4Var) {
        String str = jq4Var.t;
        int i = jq4Var.O;
        int i2 = jq4Var.N;
        str.getClass();
        int c = pj7.c(str, jq4Var.l);
        Integer valueOf = Integer.valueOf(c);
        sr5 sr5Var = h;
        if (!sr5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !mhc.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !mhc.k(sparseArray, 8)) || (c == 30 && !mhc.k(sparseArray, 30))) {
            c = 7;
        }
        if (!mhc.k(sparseArray, c)) {
            return null;
        }
        c00 c00Var = (c00) sparseArray.get(c);
        c00Var.getClass();
        int i4 = c00Var.b;
        as5 as5Var = c00Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = jq4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = c00Var.a;
            if (as5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = qr.h(i6, i5, a00Var);
                } else {
                    Object obj = sr5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!jq4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                c00 c00Var2 = c00.d;
                if (as5Var != null) {
                    int t = i != -1 ? i : mhc.t(i2);
                    if (t != 0) {
                        z = as5Var.contains(Integer.valueOf(t));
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
            HashSet hashSet = jw6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = mhc.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = jw6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = mhc.t(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d00)) {
            return false;
        }
        d00 d00Var = (d00) obj;
        return mhc.m(this.a, d00Var.a) && this.b == d00Var.b && Objects.equals(this.c, d00Var.c) && Objects.equals(this.d, d00Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((mhc.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

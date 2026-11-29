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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class r00 {
    public static final bc9 e;
    public static final r00 f;
    public static final bc9 g;
    public static final oq5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final kq5 c;
    public final kq5 d;

    static {
        bc9 u = kq5.u(12);
        e = u;
        f = new r00(kq5.u(q00.d), u, bc9.e);
        Object[] objArr = {2, 5, 6};
        bye.a(3, objArr);
        g = kq5.o(3, objArr);
        kq kqVar = new kq(4);
        kqVar.x(5, 6);
        kqVar.x(17, 6);
        kqVar.x(7, 6);
        kqVar.x(30, 10);
        kqVar.x(18, 6);
        kqVar.x(6, 8);
        kqVar.x(8, 8);
        kqVar.x(14, 8);
        h = kqVar.e(true);
    }

    public r00(bc9 bc9Var, kq5 kq5Var, List list) {
        for (int i = 0; i < bc9Var.d; i++) {
            q00 q00Var = (q00) bc9Var.get(i);
            this.a.put(q00Var.a, q00Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((q00) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = kq5.q(kq5Var);
        this.d = kq5.q(list);
    }

    public static bc9 a(int[] iArr, int i) {
        hq5 p = kq5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new q00(i2, i));
        }
        return p.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static r00 b(Context context, Intent intent, o00 o00Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = i10.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.e(e2, o00Var) : null;
        }
        kq5 b = audioDeviceInfo != null ? jra.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (ifc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.d(e2, o00Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (rle.a(audioDeviceInfo2.getType())) {
                return new r00(kq5.u(q00.d), b, list);
            }
        }
        vq5 vq5Var = new vq5(4);
        vq5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (ifc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            bc9 f2 = rs.f(o00Var);
            f2.getClass();
            vq5Var.d(f2);
            return new r00(a(ite.e(vq5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            bc9 bc9Var = g;
            bc9Var.getClass();
            vq5Var.d(bc9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new r00(a(ite.e(vq5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = ite.a(intArrayExtra);
            a.getClass();
            vq5Var.d(a);
        }
        return new r00(a(ite.e(vq5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(o00 o00Var, np4 np4Var) {
        String str = np4Var.t;
        int i = np4Var.O;
        int i2 = np4Var.N;
        str.getClass();
        int c = hi7.c(str, np4Var.l);
        Integer valueOf = Integer.valueOf(c);
        oq5 oq5Var = h;
        if (!oq5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !ifc.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !ifc.k(sparseArray, 8)) || (c == 30 && !ifc.k(sparseArray, 30))) {
            c = 7;
        }
        if (!ifc.k(sparseArray, c)) {
            return null;
        }
        q00 q00Var = (q00) sparseArray.get(c);
        q00Var.getClass();
        int i4 = q00Var.b;
        wq5 wq5Var = q00Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = np4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = q00Var.a;
            if (wq5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = rs.h(i6, i5, o00Var);
                } else {
                    Object obj = oq5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!np4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                q00 q00Var2 = q00.d;
                if (wq5Var != null) {
                    int t = i != -1 ? i : ifc.t(i2);
                    if (t != 0) {
                        z = wq5Var.contains(Integer.valueOf(t));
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
            HashSet hashSet = ev6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = ifc.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = ev6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = ifc.t(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r00)) {
            return false;
        }
        r00 r00Var = (r00) obj;
        return ifc.m(this.a, r00Var.a) && this.b == r00Var.b && Objects.equals(this.c, r00Var.c) && Objects.equals(this.d, r00Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((ifc.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

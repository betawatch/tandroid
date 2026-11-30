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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rz {
    public static final yc9 e;
    public static final rz f;
    public static final yc9 g;
    public static final wq5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final sq5 c;
    public final sq5 d;

    static {
        yc9 u = sq5.u(12);
        e = u;
        f = new rz(sq5.u(qz.d), u, yc9.e);
        Object[] objArr = {2, 5, 6};
        jze.a(3, objArr);
        g = sq5.o(3, objArr);
        kp kpVar = new kp(4);
        kpVar.x(5, 6);
        kpVar.x(17, 6);
        kpVar.x(7, 6);
        kpVar.x(30, 10);
        kpVar.x(18, 6);
        kpVar.x(6, 8);
        kpVar.x(8, 8);
        kpVar.x(14, 8);
        h = kpVar.d(true);
    }

    public rz(yc9 yc9Var, sq5 sq5Var, List list) {
        for (int i = 0; i < yc9Var.d; i++) {
            qz qzVar = (qz) yc9Var.get(i);
            this.a.put(qzVar.a, qzVar);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((qz) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = sq5.q(sq5Var);
        this.d = sq5.q(list);
    }

    public static yc9 a(int[] iArr, int i) {
        pq5 p = sq5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new qz(i2, i));
        }
        return p.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static rz b(Context context, Intent intent, nz nzVar, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = i00.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.e(e2, nzVar) : null;
        }
        sq5 b = audioDeviceInfo != null ? isa.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (egc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.d(e2, nzVar, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (yme.a(audioDeviceInfo2.getType())) {
                return new rz(sq5.u(qz.d), b, list);
            }
        }
        dr5 dr5Var = new dr5(4);
        dr5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (egc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            yc9 f2 = rr.f(nzVar);
            f2.getClass();
            dr5Var.d(f2);
            return new rz(a(que.e(dr5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            yc9 yc9Var = g;
            yc9Var.getClass();
            dr5Var.d(yc9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new rz(a(que.e(dr5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = que.a(intArrayExtra);
            a.getClass();
            dr5Var.d(a);
        }
        return new rz(a(que.e(dr5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(nz nzVar, np4 np4Var) {
        String str = np4Var.t;
        int i = np4Var.O;
        int i2 = np4Var.N;
        str.getClass();
        int c = oi7.c(str, np4Var.l);
        Integer valueOf = Integer.valueOf(c);
        wq5 wq5Var = h;
        if (!wq5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !egc.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !egc.k(sparseArray, 8)) || (c == 30 && !egc.k(sparseArray, 30))) {
            c = 7;
        }
        if (!egc.k(sparseArray, c)) {
            return null;
        }
        qz qzVar = (qz) sparseArray.get(c);
        qzVar.getClass();
        int i4 = qzVar.b;
        er5 er5Var = qzVar.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = np4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = qzVar.a;
            if (er5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = rr.h(i6, i5, nzVar);
                } else {
                    Object obj = wq5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!np4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                qz qzVar2 = qz.d;
                if (er5Var != null) {
                    int t = i != -1 ? i : egc.t(i2);
                    if (t != 0) {
                        z = er5Var.contains(Integer.valueOf(t));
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
            HashSet hashSet = mv6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = egc.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = mv6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = egc.t(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rz)) {
            return false;
        }
        rz rzVar = (rz) obj;
        return egc.m(this.a, rzVar.a) && this.b == rzVar.b && Objects.equals(this.c, rzVar.c) && Objects.equals(this.d, rzVar.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((egc.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

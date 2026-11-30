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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rz {
    public static final rb9 e;
    public static final rz f;
    public static final rb9 g;
    public static final sp5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final op5 c;
    public final op5 d;

    static {
        rb9 u = op5.u(12);
        e = u;
        f = new rz(op5.u(qz.d), u, rb9.e);
        Object[] objArr = {2, 5, 6};
        pxe.a(3, objArr);
        g = op5.o(3, objArr);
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

    public rz(rb9 rb9Var, op5 op5Var, List list) {
        for (int i = 0; i < rb9Var.d; i++) {
            qz qzVar = (qz) rb9Var.get(i);
            this.a.put(qzVar.a, qzVar);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((qz) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = op5.q(op5Var);
        this.d = op5.q(list);
    }

    public static rb9 a(int[] iArr, int i) {
        lp5 p = op5.p();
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
        op5 b = audioDeviceInfo != null ? ara.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (xec.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.d(e2, nzVar, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (ble.a(audioDeviceInfo2.getType())) {
                return new rz(op5.u(qz.d), b, list);
            }
        }
        zp5 zp5Var = new zp5(4);
        zp5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (xec.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            rb9 f2 = rr.f(nzVar);
            f2.getClass();
            zp5Var.d(f2);
            return new rz(a(vse.e(zp5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            rb9 rb9Var = g;
            rb9Var.getClass();
            zp5Var.d(rb9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new rz(a(vse.e(zp5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = vse.a(intArrayExtra);
            a.getClass();
            zp5Var.d(a);
        }
        return new rz(a(vse.e(zp5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(nz nzVar, ip4 ip4Var) {
        String str = ip4Var.t;
        int i = ip4Var.O;
        int i2 = ip4Var.N;
        str.getClass();
        int c = lh7.c(str, ip4Var.l);
        Integer valueOf = Integer.valueOf(c);
        sp5 sp5Var = h;
        if (!sp5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !xec.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !xec.k(sparseArray, 8)) || (c == 30 && !xec.k(sparseArray, 30))) {
            c = 7;
        }
        if (!xec.k(sparseArray, c)) {
            return null;
        }
        qz qzVar = (qz) sparseArray.get(c);
        qzVar.getClass();
        int i4 = qzVar.b;
        aq5 aq5Var = qzVar.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = ip4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = qzVar.a;
            if (aq5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = rr.h(i6, i5, nzVar);
                } else {
                    Object obj = sp5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!ip4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                qz qzVar2 = qz.d;
                if (aq5Var != null) {
                    int t = i != -1 ? i : xec.t(i2);
                    if (t != 0) {
                        z = aq5Var.contains(Integer.valueOf(t));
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
            HashSet hashSet = ku6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = xec.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = ku6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = xec.t(i3);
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
        return xec.m(this.a, rzVar.a) && this.b == rzVar.b && Objects.equals(this.c, rzVar.c) && Objects.equals(this.d, rzVar.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((xec.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

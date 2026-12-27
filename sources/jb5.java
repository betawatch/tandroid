// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jb5 implements re7, mf7, vfa, wn0, i2b, ia1, dxb, ssd, jl1, ne7, ot2, z63, s83, m60, ot3, eu8 {
    public static volatile jb5 b;
    public static volatile jb5 d;
    public final Object a;
    public static final Object c = new Object();
    public static final rdf e = new rdf(3);

    public jb5(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                okg okgVar = okg.c;
                h8a h8aVar = new h8a((Object) new qig[]{qr5.e, e}, (byte) 26);
                Charset charset = odg.a;
                this.a = h8aVar;
                break;
            case 25:
                this.a = new i16();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static jb5 Q0() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new jb5((byte) 1);
                }
            }
        }
        jb5 jb5Var = d;
        t2h.h(jb5Var);
        return jb5Var;
    }

    @Override // eu8
    public final boolean A() {
        return false;
    }

    @Override // ot2
    public final void B(long j) {
        ((ts2) this.a).presentFragment(qx1.ra(j));
    }

    @Override // jl1
    public final View B0() {
        return (ate) this.a;
    }

    @Override // dxb
    public final List C(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // ne7
    public final void C0(int i, int i2, CharSequence charSequence, boolean z) {
        s42 s42Var = (s42) this.a;
        if (s42Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s42Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                o24.l(spannableStringBuilder, s42Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            s42Var.j0().setText(spannableStringBuilder);
            s42Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // m60
    public final void D() {
        ((FfmpegAudioRenderer) this.a).k0 = true;
    }

    @Override // eu8
    public final boolean D0() {
        return true;
    }

    @Override // wn0
    public final int D1() {
        ge0 ge0Var = (ge0) this.a;
        jo0 jo0Var = ge0Var.e0;
        return fqd.q1(ge0Var.f0, jo0Var.a(jo0Var.b));
    }

    @Override // eu8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // mf7
    public final boolean E0(te7 te7Var) {
        Window.Callback callback;
        ar arVar = (ar) this.a;
        if (te7Var != te7Var.k() || !arVar.S || (callback = arVar.f.getCallback()) == null || arVar.d0) {
            return true;
        }
        callback.onMenuOpened(q28.s1, te7Var);
        return true;
    }

    @Override // eu8
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override // wn0
    public final int F0() {
        ge0 ge0Var = (ge0) this.a;
        jo0 jo0Var = ge0Var.e0;
        return fr2.f(ge0Var.f0, 352321535, jo0Var.a(jo0Var.d));
    }

    @Override // eu8
    public final boolean G0() {
        return false;
    }

    @Override // eu8
    public final boolean H() {
        return false;
    }

    @Override // wn0
    public final float I0() {
        return -1.0f;
    }

    @Override // eu8
    public final View J() {
        return ((h24) this.a).M1;
    }

    @Override // wn0
    public final float J0() {
        return -1.0f;
    }

    @Override // eu8
    public final boolean L() {
        return false;
    }

    @Override // ssd
    public final void M0(boolean z) {
        bqd bqdVar;
        bqd bqdVar2;
        tk1 tk1Var = (tk1) this.a;
        bqdVar = ((e) tk1Var).resourceProvider;
        if (bqdVar instanceof sk1) {
            bqdVar2 = ((e) tk1Var).resourceProvider;
            tk1 tk1Var2 = ((sk1) bqdVar2).a;
            tk1Var2.N = !tk1Var2.N;
            tk1Var2.s1();
            tk1Var2.o1(false);
        }
        tk1Var.j1(a(), false);
        tk1Var.o1(false);
    }

    @Override // eu8
    public final int N() {
        return 0;
    }

    @Override // m60
    public final void N0(long j, int i, long j2) {
        ea7 ea7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new c60((Object) ea7Var, i, j, j2, (byte) 0));
        }
    }

    @Override // s83
    public final void O() {
        ((i83) this.a).e.invalidate();
    }

    public final float O0(jq4 jq4Var, jq4 jq4Var2) {
        int i = (int) jq4Var.a;
        int i2 = (int) jq4Var.b;
        int i3 = (int) jq4Var2.a;
        int i4 = (int) jq4Var2.b;
        float V0 = V0(i, i2, i3, i4);
        float V02 = V0((int) jq4Var2.a, i4, (int) jq4Var.a, i2);
        return Float.isNaN(V0) ? V02 / 7.0f : Float.isNaN(V02) ? V0 / 7.0f : (V0 + V02) / 14.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x020f, code lost:
    
        r7[r19] = r7[2];
        r3 = r17;
        r2 = r19;
        r0 = r20;
        r1 = r21;
        r8 = -1;
        r11 = 3;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fl P0(float f, float f2, int i, int i2) {
        float f3;
        char c2;
        int i3;
        int i4;
        int i5;
        jm0 jm0Var;
        int i6;
        int i7;
        int i8;
        int i9;
        float f4;
        jm0 jm0Var2;
        fl flVar;
        int i10 = (int) (f2 * f);
        int i11 = 0;
        int max = Math.max(0, i - i10);
        jm0 jm0Var3 = (jm0) this.a;
        int i12 = jm0Var3.a;
        int i13 = jm0Var3.b;
        boolean z = true;
        int min = Math.min(i12 - 1, i + i10) - max;
        float f5 = 3.0f;
        float f6 = f * 3.0f;
        if (min < f6) {
            throw y18.a();
        }
        int max2 = Math.max(0, i2 - i10);
        int min2 = Math.min(i13 - 1, i2 + i10) - max2;
        if (min2 < f6) {
            throw y18.a();
        }
        char c3 = 5;
        ArrayList arrayList = new ArrayList(5);
        int i14 = 3;
        int[] iArr = new int[3];
        int i15 = min + max;
        int i16 = (min2 / 2) + max2;
        int[] iArr2 = new int[3];
        int i17 = 0;
        while (i17 < min2) {
            int i18 = ((i17 & 1) == 0 ? (i17 + 1) / 2 : -((i17 + 1) / 2)) + i16;
            boolean z2 = z;
            int c4 = jm0Var3.c(max, i18, i11);
            if (c4 >= i15) {
                i3 = min2;
                i4 = max;
                i5 = i11;
                jm0Var = jm0Var3;
                f3 = f5;
            } else {
                f3 = f5;
                int i19 = -1;
                int c5 = jm0Var3.c(c4, i18, -1);
                if (c5 >= i15) {
                    i3 = min2;
                    i4 = max;
                    i5 = i11;
                    jm0Var = jm0Var3;
                } else {
                    c2 = c3;
                    int min3 = Math.min(jm0Var3.c(c5, i18, i11), i15);
                    iArr2[i11] = min3 - c5;
                    while (min3 < i15) {
                        int min4 = Math.min(jm0Var3.c(min3, i18, i19), i15);
                        iArr2[z2 ? 1 : 0] = min4 - min3;
                        if (min4 >= i15) {
                            break;
                        }
                        min3 = Math.min(jm0Var3.c(min4, i18, i11), i15);
                        iArr2[2] = min3 - min4;
                        float f7 = f / 2.0f;
                        int i20 = i11;
                        while (true) {
                            if (i20 >= i14) {
                                int i21 = iArr2[i11];
                                int i22 = iArr2[z2 ? 1 : 0];
                                int i23 = i21 + i22 + iArr2[2];
                                i6 = i11;
                                float f8 = (min3 - r18) - (i22 / 2.0f);
                                int i24 = (int) f8;
                                int i25 = i22 << 1;
                                iArr[i6] = i6;
                                iArr[z2 ? 1 : 0] = i6;
                                iArr[2] = i6;
                                i7 = min2;
                                int i26 = i18;
                                while (i26 >= 0 && jm0Var3.b(i24, i26)) {
                                    i8 = i26;
                                    int i27 = iArr[z2 ? 1 : 0];
                                    if (i27 > i25) {
                                        break;
                                    }
                                    iArr[z2 ? 1 : 0] = i27 + 1;
                                    i26 = i8 - 1;
                                }
                                i8 = i26;
                                if (i8 >= 0 && iArr[z2 ? 1 : 0] <= i25) {
                                    int i28 = i8;
                                    while (i28 >= 0 && !jm0Var3.b(i24, i28)) {
                                        int i29 = i28;
                                        int i30 = iArr[i6];
                                        if (i30 > i25) {
                                            break;
                                        }
                                        iArr[i6] = i30 + 1;
                                        i28 = i29 - 1;
                                    }
                                    if (iArr[i6] <= i25) {
                                        int i31 = i18 + 1;
                                        while (i31 < i13 && jm0Var3.b(i24, i31)) {
                                            i9 = max;
                                            int i32 = iArr[z2 ? 1 : 0];
                                            if (i32 > i25) {
                                                break;
                                            }
                                            iArr[z2 ? 1 : 0] = i32 + 1;
                                            i31++;
                                            max = i9;
                                        }
                                        i9 = max;
                                        if (i31 != i13 && iArr[z2 ? 1 : 0] <= i25) {
                                            while (i31 < i13 && !jm0Var3.b(i24, i31)) {
                                                int i33 = iArr[2];
                                                if (i33 > i25) {
                                                    break;
                                                }
                                                iArr[2] = i33 + 1;
                                                i31++;
                                            }
                                            int i34 = iArr[2];
                                            if (i34 <= i25 && Math.abs(((iArr[i6] + iArr[z2 ? 1 : 0]) + i34) - i23) * 5 < (i23 << 1)) {
                                                for (int i35 = i6; i35 < 3; i35++) {
                                                    if (Math.abs(f - iArr[i35]) < f7) {
                                                    }
                                                }
                                                f4 = (i31 - iArr[2]) - (iArr[z2 ? 1 : 0] / 2.0f);
                                                if (Float.isNaN(f4)) {
                                                    jm0Var2 = jm0Var3;
                                                } else {
                                                    float f9 = ((iArr2[i6] + iArr2[z2 ? 1 : 0]) + iArr2[2]) / f3;
                                                    int size = arrayList.size();
                                                    int i36 = i6;
                                                    while (i36 < size) {
                                                        Object obj = arrayList.get(i36);
                                                        i36++;
                                                        fl flVar2 = (fl) obj;
                                                        jm0Var2 = jm0Var3;
                                                        float f10 = flVar2.c;
                                                        float f11 = flVar2.a;
                                                        float f12 = flVar2.b;
                                                        if (Math.abs(f4 - f12) <= f9 && Math.abs(f8 - f11) <= f9) {
                                                            float abs = Math.abs(f9 - f10);
                                                            if (abs <= 1.0f || abs <= f10) {
                                                                flVar = new fl((f11 + f8) / 2.0f, (f12 + f4) / 2.0f, (flVar2.c + f9) / 2.0f);
                                                                break;
                                                            }
                                                        }
                                                        jm0Var3 = jm0Var2;
                                                    }
                                                    jm0Var2 = jm0Var3;
                                                    arrayList.add(new fl(f8, f4, f9));
                                                }
                                                flVar = null;
                                                if (flVar != null) {
                                                    return flVar;
                                                }
                                            }
                                        }
                                        f4 = Float.NaN;
                                        if (Float.isNaN(f4)) {
                                        }
                                        flVar = null;
                                        if (flVar != null) {
                                        }
                                    }
                                }
                                i9 = max;
                                f4 = Float.NaN;
                                if (Float.isNaN(f4)) {
                                }
                                flVar = null;
                                if (flVar != null) {
                                }
                            } else {
                                if (Math.abs(f - iArr2[i20]) >= f7) {
                                    i7 = min2;
                                    i9 = max;
                                    i6 = i11;
                                    jm0Var2 = jm0Var3;
                                    break;
                                }
                                i20++;
                            }
                        }
                    }
                    i3 = min2;
                    i4 = max;
                    i5 = i11;
                    jm0Var = jm0Var3;
                    i17++;
                    z = z2 ? 1 : 0;
                    f5 = f3;
                    c3 = c2;
                    jm0Var3 = jm0Var;
                    i11 = i5;
                    min2 = i3;
                    max = i4;
                    i14 = 3;
                }
            }
            c2 = c3;
            i17++;
            z = z2 ? 1 : 0;
            f5 = f3;
            c3 = c2;
            jm0Var3 = jm0Var;
            i11 = i5;
            min2 = i3;
            max = i4;
            i14 = 3;
        }
        int i37 = i11;
        if (arrayList.isEmpty()) {
            throw y18.a();
        }
        return (fl) arrayList.get(i37);
    }

    @Override // dxb
    public final int Q() {
        return 1;
    }

    @Override // eu8
    public final int R() {
        return ((h24) this.a).N1;
    }

    public final Set R0() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final void S0(long j) {
        ng3 ng3Var = (ng3) this.a;
        qe4 qe4Var = ng3Var.o;
        v2h.f(j >= 0 || j == -9223372036854775807L);
        qe4Var.b = j;
        u5e u5eVar = ng3Var.q;
        u5eVar.getClass();
        u5eVar.e();
        u5eVar.i.d(null, 4, 0, 0).b();
    }

    @Override // ot2
    public final void T() {
        ts2 ts2Var = (ts2) this.a;
        bp0 bp0Var = ts2Var.a;
        pt2 pt2Var = ts2Var.w;
        bp0Var.a(pt2Var.n && pt2Var.l == 0, true);
        ts2Var.d.j3.O(true);
    }

    public final void T0(ef1 ef1Var, Thread thread, Throwable th) {
        m33 m33Var = (m33) this.a;
        synchronized (m33Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            bmg.a();
            try {
                try {
                    jge.a(((x43) m33Var.e.b).b(new k33(m33Var, System.currentTimeMillis(), th, thread, ef1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override // eu8
    public final boolean U() {
        return false;
    }

    public final float U0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        jb5 jb5Var;
        int i13;
        int i14 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i15 = 2;
        int i16 = (-abs) / 2;
        int i17 = i5 < i7 ? 1 : -1;
        int i18 = i6 < i8 ? 1 : -1;
        int i19 = i7 + i17;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i9 = i15;
                break;
            }
            if (z) {
                i11 = i20;
                i10 = i21;
            } else {
                i10 = i20;
                i11 = i21;
            }
            boolean z2 = z;
            if (i22 == i14) {
                i12 = i14;
                i13 = abs;
                jb5Var = this;
            } else {
                i12 = 0;
                jb5Var = this;
                i13 = abs;
            }
            if (i12 == ((jm0) jb5Var.a).b(i10, i11)) {
                if (i22 == 2) {
                    return izg.b(i20, i21, i5, i6);
                }
                i22++;
            }
            i16 += abs2;
            if (i16 > 0) {
                if (i21 == i8) {
                    i9 = 2;
                    break;
                }
                i21 += i18;
                i16 -= i13;
            }
            i20 += i17;
            abs = i13;
            z = z2;
            i14 = 1;
            i15 = 2;
        }
        if (i22 == i9) {
            return izg.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // eu8
    public final boolean V() {
        return false;
    }

    public final float V0(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        jm0 jm0Var = (jm0) this.a;
        float U0 = U0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = jm0Var.a;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = jm0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (U0(i, i2, (int) (((i5 - i) * f2) + i), i6) + U0) - 1.0f;
    }

    @Override // ne7
    public final Paint.FontMetricsInt W() {
        return ((s42) this.a).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    public final void W0(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof mfh) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    @Override // eu8
    public final zv8 X() {
        return null;
    }

    public final boolean X0(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((b9f.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof mfh) {
            return context.bindService(intent, serviceConnection, i);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean bindService = context.bindService(intent, serviceConnection, i);
            if (bindService) {
                return bindService;
            }
            return false;
        } finally {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
        }
    }

    @Override // m60
    public final void Z(jgg jggVar) {
        ea7 ea7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new d60(ea7Var, jggVar, (byte) 1));
        }
    }

    @Override // ssd
    public final boolean a() {
        bqd bqdVar;
        bqd bqdVar2;
        tk1 tk1Var = (tk1) this.a;
        bqdVar = ((e) tk1Var).resourceProvider;
        if (bqdVar == null) {
            return fqd.I.o();
        }
        bqdVar2 = ((e) tk1Var).resourceProvider;
        return bqdVar2.a();
    }

    @Override // eu8
    public final boolean a0() {
        return false;
    }

    @Override // eu8
    public final void b() {
        a4f a4fVar = ((h24) this.a).l1;
        if (a4fVar == null || !a4fVar.x) {
            return;
        }
        a4fVar.a.f0();
        a4fVar.n();
        a4fVar.j0.d(true, true);
    }

    @Override // i2b
    public final float b0() {
        r26 r26Var;
        r26Var = ((e) ((rv0) this.a)).mSystemInsets;
        return w50.d(9.66f, wi0.h(r26Var.b), 0);
    }

    @Override // ssd
    public final boolean c0() {
        return false;
    }

    @Override // ia1
    public final void clear() {
        ((w91) this.a).q0();
    }

    @Override // ot2
    public final void close() {
        ((ts2) this.a).finishFragment();
    }

    @Override // dxb
    public final int d(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // jl1
    public final void d0(boolean z) {
        ((ate) this.a).setLanguagePillHidden(z);
    }

    @Override // mf7
    public final void e(te7 te7Var, boolean z) {
        zq zqVar;
        ar arVar = (ar) this.a;
        te7 k = te7Var.k();
        int i = 0;
        boolean z2 = k != te7Var;
        if (z2) {
            te7Var = k;
        }
        zq[] zqVarArr = arVar.Y;
        int length = zqVarArr != null ? zqVarArr.length : 0;
        while (true) {
            if (i < length) {
                zqVar = zqVarArr[i];
                if (zqVar != null && zqVar.h == te7Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                zqVar = null;
                break;
            }
        }
        if (zqVar != null) {
            if (!z2) {
                arVar.h(zqVar, z);
            } else {
                arVar.f(zqVar.a, zqVar, k);
                arVar.h(zqVar, true);
            }
        }
    }

    @Override // eu8
    public final void e0() {
        h24 h24Var = (h24) this.a;
        h24Var.L1 = null;
        h24Var.A0();
    }

    @Override // ia1
    public final void f(p91 p91Var, z91 z91Var, boolean z) {
        HashSet hashSet;
        int i;
        w91 w91Var = (w91) this.a;
        if (p91Var == null) {
            if (z91Var != null) {
                w91Var.h0.i(z91Var);
                w91Var.Q.e();
                w91Var.F0();
                return;
            }
            return;
        }
        boolean z2 = false;
        if (w91Var.h0.j.size() > 0 || z) {
            aa1 aa1Var = w91Var.h0;
            HashSet hashSet2 = aa1Var.j;
            HashSet hashSet3 = aa1Var.l;
            long j = p91Var.a;
            SparseArray sparseArray = p91Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((q91) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        z91 z91Var2 = (z91) obj;
                        if (hashSet2.remove(z91Var2)) {
                            aa1Var.k -= z91Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((q91) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        z91 z91Var3 = (z91) obj2;
                        if (hashSet2.add(z91Var3)) {
                            aa1Var.k += z91Var3.c;
                        }
                    }
                }
            }
            aa1Var.c();
            w91Var.Q.e();
            w91Var.F0();
            return;
        }
        if (w91Var.K <= 0 || w91Var.getParentActivity() == null) {
            return;
        }
        p91Var.getClass();
        aa1 aa1Var2 = new aa1(true);
        SparseArray sparseArray2 = p91Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = aa1Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((q91) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((q91) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = aa1Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((q91) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = aa1Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((q91) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = aa1Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((q91) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = aa1Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((z91) arrayList3.get(i6));
            if (((z91) arrayList3.get(i6)).d == 0) {
                aa1Var2.r += ((z91) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                aa1Var2.s += ((z91) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((z91) arrayList4.get(i7));
            aa1Var2.t += ((z91) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((z91) arrayList5.get(i8));
            aa1Var2.u += ((z91) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((z91) arrayList6.get(i9));
            aa1Var2.v += ((z91) arrayList6.get(i9)).c;
        }
        aa1Var2.m = true;
        aa1Var2.n = true;
        aa1Var2.o = true;
        aa1Var2.p = true;
        aa1Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new wa(b2));
        Collections.sort(arrayList4, new wa(b2));
        Collections.sort(arrayList5, new wa(b2));
        Collections.sort(arrayList6, new wa(b2));
        Collections.sort(aa1Var2.h, new wa(b2));
        jl3 jl3Var = new jl3(w91Var, p91Var, aa1Var2, new ea7(w91Var, p91Var, z2, (byte) 11));
        w91Var.d0 = jl3Var;
        w91Var.showDialog(jl3Var);
    }

    @Override // i2b
    public final int f0() {
        r26 r26Var;
        r26Var = ((e) ((rv0) this.a)).mSystemInsets;
        return r26Var.d;
    }

    @Override // eu8
    public final boolean g() {
        return false;
    }

    @Override // vfa
    public final int g0() {
        zy zyVar = (zy) this.a;
        return zyVar.c - zyVar.b;
    }

    @Override // vfa
    public final CharSequence getContentDescription() {
        zy zyVar = (zy) this.a;
        return String.valueOf(Math.round((zyVar.a.getProgress() * (zyVar.c - r0)) + zyVar.b));
    }

    @Override // eu8
    public final long getDuration() {
        return 0L;
    }

    @Override // m60
    public final void h(int i) {
        ea7 ea7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new bf((Object) ea7Var, i, (byte) 5));
        }
    }

    @Override // jl1
    public final void h0(RectF rectF) {
        rectF.set(((ate) this.a).W);
    }

    @Override // eu8
    public final long j() {
        return 0L;
    }

    @Override // m60
    public final void k(boolean z) {
        ea7 ea7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new zde((byte) 3, ea7Var, z));
        }
    }

    @Override // m60
    public final void k0() {
        ((FfmpegAudioRenderer) this.a).u();
    }

    @Override // wn0
    public final int l() {
        ge0 ge0Var = (ge0) this.a;
        jo0 jo0Var = ge0Var.e0;
        return fqd.q1(ge0Var.f0, jo0Var.a(jo0Var.e));
    }

    @Override // wn0
    public final int l0() {
        ge0 ge0Var = (ge0) this.a;
        jo0 jo0Var = ge0Var.e0;
        return fr2.f(ge0Var.f0, 553648127, jo0Var.a(jo0Var.c));
    }

    @Override // ia1
    public final void m0() {
        w91 w91Var = (w91) this.a;
        aa1 aa1Var = w91Var.h0;
        if (aa1Var == null || aa1Var.j.size() <= 0) {
            return;
        }
        w91Var.h0.d();
        h91 h91Var = w91Var.Q;
        if (h91Var != null) {
            h91Var.f(false);
            w91Var.Q.e();
        }
    }

    @Override // m60
    public final void n(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.a;
        ffmpegAudioRenderer.l0 = true;
        ea7 ea7Var = ffmpegAudioRenderer.N;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new hv((Object) ea7Var, j, (byte) 2));
        }
    }

    @Override // m60
    public final void n0(Exception exc) {
        flf.e("DecoderAudioRenderer", "Audio sink error", exc);
        ea7 ea7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new a60(ea7Var, exc, (byte) 1));
        }
    }

    @Override // wn0
    public final float n1() {
        return 0.0f;
    }

    @Override // vfa
    public final void o(boolean z, float f) {
        zy zyVar = (zy) this.a;
        int round = Math.round(((zyVar.c - r6) * f) + zyVar.b);
        if (round != pwa.V0) {
            pwa.V0 = round;
            SharedPreferences.Editor edit = wp7.g1().edit();
            edit.putInt("iv_font_size", pwa.V0);
            edit.commit();
            zyVar.f.y0[0].getAdapter().H.clear();
            o oVar = zyVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.y0[i].c.f();
                bz bzVar = oVar.y0[i].c;
                ArrayList arrayList = bzVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(bzVar.P);
                Utilities.e.c(bzVar.P, 100L);
            }
            zyVar.invalidate();
        }
    }

    @Override // m60
    public final void o0() {
        ((FfmpegAudioRenderer) this.a).e0 = true;
    }

    @Override // wn0
    public final int o1() {
        return 0;
    }

    @Override // z63
    public final void onResult(Object obj) {
        u53 u53Var = (u53) obj;
        u53Var.getClass();
        sd1 sd1Var = (sd1) this.a;
        if (sd1Var.r() instanceof x18) {
            sd1Var.resumeWith(u53Var);
        }
    }

    @Override // eu8
    public final int p() {
        return 0;
    }

    @Override // eu8
    public final void p0() {
        ((h24) this.a).B0();
    }

    @Override // eu8
    public final int q0() {
        return ((h24) this.a).O1;
    }

    @Override // i2b
    public final void r(boolean z) {
        bp0 bp0Var = ((rv0) this.a).s;
        if (bp0Var != null) {
            bp0Var.a(z, true);
        }
    }

    @Override // eu8
    public final h5a r0() {
        return null;
    }

    @Override // re7
    public final boolean s(te7 te7Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).T;
        if (h9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((d79) h9Var).b).d0.c).iterator();
        while (it.hasNext()) {
            if (((ty4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // m60
    public final void s0(jgg jggVar) {
        ea7 ea7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new d60(ea7Var, jggVar, (byte) 0));
        }
    }

    @Override // eu8
    public final boolean t() {
        return false;
    }

    @Override // eu8
    public final float t0() {
        return 0.0f;
    }

    @Override // dxb
    public final long u(int i) {
        v2h.f(i == 0);
        return 0L;
    }

    @Override // re7
    public final void u0(te7 te7Var) {
        h8a h8aVar = ((ActionMenuView) this.a).O;
        if (h8aVar != null) {
            h8aVar.u0(te7Var);
        }
    }

    @Override // z63
    public final void v(Object obj) {
        m53 m53Var = (m53) obj;
        m53Var.getClass();
        sd1 sd1Var = (sd1) this.a;
        if (sd1Var.r() instanceof x18) {
            sd1Var.resumeWith(new pu9(m53Var));
        }
    }

    @Override // eu8
    public final boolean y() {
        h24 h24Var = (h24) this.a;
        return (h24Var.M1 == h24Var.k1 && h24Var.w1 && "inapp".equals(wp7.w1(h24Var.a).r4.Y0.f)) ? false : true;
    }

    @Override // wn0
    public final int y0() {
        return 0;
    }

    @Override // eu8
    public final boolean z(boolean z, float f, ega egaVar) {
        return false;
    }

    @Override // eu8
    public final boolean z0() {
        return false;
    }

    @Override // s83
    public final void A0() {
    }

    @Override // m60
    public final void K() {
    }

    @Override // m60
    public final void K0() {
    }

    @Override // eu8
    public final void P() {
    }

    @Override // ia1
    public final void dismiss() {
    }

    @Override // eu8
    public final void i() {
    }

    @Override // vfa
    public final void x() {
    }

    @Override // eu8
    public final void G(View view) {
    }

    @Override // eu8
    public final void H0(int i) {
    }

    @Override // eu8
    public final void I(View view) {
    }

    @Override // ne7
    public final void L0(String str) {
    }

    @Override // eu8
    public final void M(iu8 iu8Var) {
    }

    @Override // eu8
    public final void S(float f) {
    }

    @Override // s83
    public final void Y(boolean z) {
    }

    @Override // eu8
    public final void c(long j) {
    }

    @Override // eu8
    public final void i0(View view) {
    }

    @Override // eu8
    public final void m(View view) {
    }

    @Override // s83
    public final void v0(boolean z) {
    }

    @Override // eu8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // eu8
    public final void w0(int i, ArrayList arrayList) {
    }

    public /* synthetic */ jb5(Object obj) {
        this.a = obj;
    }

    @Override // ne7
    public final void j0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // ne7
    public final void w(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // eu8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}

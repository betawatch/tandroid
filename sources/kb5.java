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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kb5 implements ff7, ag7, uga, wn0, h3b, ja1, jyb, bud, kl1, bf7, pt2, a73, t83, m60, pt3, ev8 {
    public static volatile kb5 b;
    public static volatile kb5 d;
    public final Object a;
    public static final Object c = new Object();
    public static final gff e = new gff(3);

    public kb5(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                dmg dmgVar = dmg.c;
                g9a g9aVar = new g9a((Object) new fkg[]{sr5.e, e}, (byte) 26);
                Charset charset = dfg.a;
                this.a = g9aVar;
                break;
            case 25:
                this.a = new k16();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static kb5 Q0() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new kb5((byte) 1);
                }
            }
        }
        kb5 kb5Var = d;
        g4h.h(kb5Var);
        return kb5Var;
    }

    @Override // ev8
    public final boolean A() {
        return false;
    }

    @Override // pt2
    public final void B(long j) {
        ((us2) this.a).presentFragment(rx1.ra(j));
    }

    @Override // kl1
    public final View B0() {
        return (oue) this.a;
    }

    @Override // jyb
    public final List C(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // ag7
    public final boolean C0(hf7 hf7Var) {
        Window.Callback callback;
        ar arVar = (ar) this.a;
        if (hf7Var != hf7Var.k() || !arVar.S || (callback = arVar.f.getCallback()) == null || arVar.d0) {
            return true;
        }
        callback.onMenuOpened(e38.s1, hf7Var);
        return true;
    }

    @Override // m60
    public final void D() {
        ((FfmpegAudioRenderer) this.a).k0 = true;
    }

    @Override // bf7
    public final void D0(int i, int i2, CharSequence charSequence, boolean z) {
        t42 t42Var = (t42) this.a;
        if (t42Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(t42Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                p24.l(spannableStringBuilder, t42Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            t42Var.j0().setText(spannableStringBuilder);
            t42Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override // ev8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // ev8
    public final boolean E0() {
        return true;
    }

    @Override // wn0
    public final int E1() {
        ge0 ge0Var = (ge0) this.a;
        jo0 jo0Var = ge0Var.e0;
        return ord.q1(ge0Var.f0, jo0Var.a(jo0Var.b));
    }

    @Override // ev8
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override // ev8
    public final boolean F0() {
        return false;
    }

    @Override // wn0
    public final int G0() {
        ge0 ge0Var = (ge0) this.a;
        jo0 jo0Var = ge0Var.e0;
        return gr2.f(ge0Var.f0, 352321535, jo0Var.a(jo0Var.d));
    }

    @Override // ev8
    public final boolean H() {
        return false;
    }

    @Override // ev8
    public final View J() {
        return ((i24) this.a).M1;
    }

    @Override // wn0
    public final float J0() {
        return -1.0f;
    }

    @Override // wn0
    public final float K0() {
        return -1.0f;
    }

    @Override // ev8
    public final boolean L() {
        return false;
    }

    @Override // m60
    public final void M0(long j, int i, long j2) {
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new c60((Object) sa7Var, i, j, j2, (byte) 0));
        }
    }

    @Override // ev8
    public final int N() {
        return 0;
    }

    @Override // bud
    public final void N0(boolean z) {
        krd krdVar;
        krd krdVar2;
        uk1 uk1Var = (uk1) this.a;
        krdVar = ((e) uk1Var).resourceProvider;
        if (krdVar instanceof tk1) {
            krdVar2 = ((e) uk1Var).resourceProvider;
            uk1 uk1Var2 = ((tk1) krdVar2).a;
            uk1Var2.N = !uk1Var2.N;
            uk1Var2.s1();
            uk1Var2.o1(false);
        }
        uk1Var.j1(a(), false);
        uk1Var.o1(false);
    }

    @Override // t83
    public final void O() {
        ((j83) this.a).e.invalidate();
    }

    public final float O0(kq4 kq4Var, kq4 kq4Var2) {
        int i = (int) kq4Var.a;
        int i2 = (int) kq4Var.b;
        int i3 = (int) kq4Var2.a;
        int i4 = (int) kq4Var2.b;
        float V0 = V0(i, i2, i3, i4);
        float V02 = V0((int) kq4Var2.a, i4, (int) kq4Var.a, i2);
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
            throw m28.a();
        }
        int max2 = Math.max(0, i2 - i10);
        int min2 = Math.min(i13 - 1, i2 + i10) - max2;
        if (min2 < f6) {
            throw m28.a();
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
            throw m28.a();
        }
        return (fl) arrayList.get(i37);
    }

    @Override // jyb
    public final int Q() {
        return 1;
    }

    @Override // ev8
    public final int R() {
        return ((i24) this.a).N1;
    }

    public final Set R0() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final void S0(long j) {
        og3 og3Var = (og3) this.a;
        re4 re4Var = og3Var.o;
        i4h.f(j >= 0 || j == -9223372036854775807L);
        re4Var.b = j;
        g7e g7eVar = og3Var.q;
        g7eVar.getClass();
        g7eVar.e();
        g7eVar.i.d(null, 4, 0, 0).b();
    }

    @Override // pt2
    public final void T() {
        us2 us2Var = (us2) this.a;
        bp0 bp0Var = us2Var.a;
        qt2 qt2Var = us2Var.w;
        bp0Var.a(qt2Var.n && qt2Var.l == 0, true);
        us2Var.d.j3.O(true);
    }

    public final void T0(ff1 ff1Var, Thread thread, Throwable th) {
        n33 n33Var = (n33) this.a;
        synchronized (n33Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            png.a();
            try {
                try {
                    vhe.a(((y43) n33Var.e.b).b(new l33(n33Var, System.currentTimeMillis(), th, thread, ff1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override // ev8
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
        kb5 kb5Var;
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
                kb5Var = this;
            } else {
                i12 = 0;
                kb5Var = this;
                i13 = abs;
            }
            if (i12 == ((jm0) kb5Var.a).b(i10, i11)) {
                if (i22 == 2) {
                    return w0h.b(i20, i21, i5, i6);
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
            return w0h.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // ev8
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

    @Override // bf7
    public final Paint.FontMetricsInt W() {
        return ((t42) this.a).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    public final void W0(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof bhh) || !concurrentHashMap.containsKey(serviceConnection)) {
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

    @Override // ev8
    public final zw8 X() {
        return null;
    }

    public final boolean X0(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((qaf.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof bhh) {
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
    public final void Z(yhg yhgVar) {
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new d60(sa7Var, yhgVar, (byte) 1));
        }
    }

    @Override // bud
    public final boolean a() {
        krd krdVar;
        krd krdVar2;
        uk1 uk1Var = (uk1) this.a;
        krdVar = ((e) uk1Var).resourceProvider;
        if (krdVar == null) {
            return ord.I.o();
        }
        krdVar2 = ((e) uk1Var).resourceProvider;
        return krdVar2.a();
    }

    @Override // ev8
    public final boolean a0() {
        return false;
    }

    @Override // ev8
    public final void b() {
        p5f p5fVar = ((i24) this.a).l1;
        if (p5fVar == null || !p5fVar.x) {
            return;
        }
        p5fVar.a.f0();
        p5fVar.n();
        p5fVar.j0.d(true, true);
    }

    @Override // h3b
    public final float b0() {
        t26 t26Var;
        t26Var = ((e) ((rv0) this.a)).mSystemInsets;
        return w50.d(9.66f, wi0.h(t26Var.b), 0);
    }

    @Override // bud
    public final boolean c0() {
        return false;
    }

    @Override // ja1
    public final void clear() {
        ((x91) this.a).q0();
    }

    @Override // pt2
    public final void close() {
        ((us2) this.a).finishFragment();
    }

    @Override // jyb
    public final int d(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // kl1
    public final void d0(boolean z) {
        ((oue) this.a).setLanguagePillHidden(z);
    }

    @Override // ag7
    public final void e(hf7 hf7Var, boolean z) {
        zq zqVar;
        ar arVar = (ar) this.a;
        hf7 k = hf7Var.k();
        int i = 0;
        boolean z2 = k != hf7Var;
        if (z2) {
            hf7Var = k;
        }
        zq[] zqVarArr = arVar.Y;
        int length = zqVarArr != null ? zqVarArr.length : 0;
        while (true) {
            if (i < length) {
                zqVar = zqVarArr[i];
                if (zqVar != null && zqVar.h == hf7Var) {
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

    @Override // ev8
    public final void e0() {
        i24 i24Var = (i24) this.a;
        i24Var.L1 = null;
        i24Var.A0();
    }

    @Override // ja1
    public final void f(q91 q91Var, aa1 aa1Var, boolean z) {
        HashSet hashSet;
        int i;
        x91 x91Var = (x91) this.a;
        if (q91Var == null) {
            if (aa1Var != null) {
                x91Var.h0.i(aa1Var);
                x91Var.Q.e();
                x91Var.F0();
                return;
            }
            return;
        }
        boolean z2 = false;
        if (x91Var.h0.j.size() > 0 || z) {
            ba1 ba1Var = x91Var.h0;
            HashSet hashSet2 = ba1Var.j;
            HashSet hashSet3 = ba1Var.l;
            long j = q91Var.a;
            SparseArray sparseArray = q91Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((r91) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        aa1 aa1Var2 = (aa1) obj;
                        if (hashSet2.remove(aa1Var2)) {
                            ba1Var.k -= aa1Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((r91) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        aa1 aa1Var3 = (aa1) obj2;
                        if (hashSet2.add(aa1Var3)) {
                            ba1Var.k += aa1Var3.c;
                        }
                    }
                }
            }
            ba1Var.c();
            x91Var.Q.e();
            x91Var.F0();
            return;
        }
        if (x91Var.K <= 0 || x91Var.getParentActivity() == null) {
            return;
        }
        q91Var.getClass();
        ba1 ba1Var2 = new ba1(true);
        SparseArray sparseArray2 = q91Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = ba1Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((r91) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((r91) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = ba1Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((r91) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = ba1Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((r91) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = ba1Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((r91) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = ba1Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((aa1) arrayList3.get(i6));
            if (((aa1) arrayList3.get(i6)).d == 0) {
                ba1Var2.r += ((aa1) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                ba1Var2.s += ((aa1) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((aa1) arrayList4.get(i7));
            ba1Var2.t += ((aa1) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((aa1) arrayList5.get(i8));
            ba1Var2.u += ((aa1) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((aa1) arrayList6.get(i9));
            ba1Var2.v += ((aa1) arrayList6.get(i9)).c;
        }
        ba1Var2.m = true;
        ba1Var2.n = true;
        ba1Var2.o = true;
        ba1Var2.p = true;
        ba1Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new wa(b2));
        Collections.sort(arrayList4, new wa(b2));
        Collections.sort(arrayList5, new wa(b2));
        Collections.sort(arrayList6, new wa(b2));
        Collections.sort(ba1Var2.h, new wa(b2));
        kl3 kl3Var = new kl3(x91Var, q91Var, ba1Var2, new sa7(x91Var, q91Var, z2, (byte) 11));
        x91Var.d0 = kl3Var;
        x91Var.showDialog(kl3Var);
    }

    @Override // h3b
    public final int f0() {
        t26 t26Var;
        t26Var = ((e) ((rv0) this.a)).mSystemInsets;
        return t26Var.d;
    }

    @Override // ev8
    public final boolean g() {
        return false;
    }

    @Override // kl1
    public final void g0(RectF rectF) {
        rectF.set(((oue) this.a).W);
    }

    @Override // uga
    public final CharSequence getContentDescription() {
        zy zyVar = (zy) this.a;
        return String.valueOf(Math.round((zyVar.a.getProgress() * (zyVar.c - r0)) + zyVar.b));
    }

    @Override // ev8
    public final long getDuration() {
        return 0L;
    }

    @Override // m60
    public final void h(int i) {
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new bf((Object) sa7Var, i, (byte) 5));
        }
    }

    @Override // uga
    public final int h0() {
        zy zyVar = (zy) this.a;
        return zyVar.c - zyVar.b;
    }

    @Override // ev8
    public final long j() {
        return 0L;
    }

    @Override // m60
    public final void k(boolean z) {
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new lfe((byte) 3, sa7Var, z));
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
        return ord.q1(ge0Var.f0, jo0Var.a(jo0Var.e));
    }

    @Override // ja1
    public final void l0() {
        x91 x91Var = (x91) this.a;
        ba1 ba1Var = x91Var.h0;
        if (ba1Var == null || ba1Var.j.size() <= 0) {
            return;
        }
        x91Var.h0.d();
        i91 i91Var = x91Var.Q;
        if (i91Var != null) {
            i91Var.f(false);
            x91Var.Q.e();
        }
    }

    @Override // wn0
    public final int m0() {
        ge0 ge0Var = (ge0) this.a;
        jo0 jo0Var = ge0Var.e0;
        return gr2.f(ge0Var.f0, 553648127, jo0Var.a(jo0Var.c));
    }

    @Override // m60
    public final void n(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.a;
        ffmpegAudioRenderer.l0 = true;
        sa7 sa7Var = ffmpegAudioRenderer.N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new hv((Object) sa7Var, j, (byte) 2));
        }
    }

    @Override // m60
    public final void n0(Exception exc) {
        rmf.e("DecoderAudioRenderer", "Audio sink error", exc);
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new a60(sa7Var, exc, (byte) 1));
        }
    }

    @Override // uga
    public final void o(boolean z, float f) {
        zy zyVar = (zy) this.a;
        int round = Math.round(((zyVar.c - r6) * f) + zyVar.b);
        if (round != pxa.V0) {
            pxa.V0 = round;
            SharedPreferences.Editor edit = kq7.g1().edit();
            edit.putInt("iv_font_size", pxa.V0);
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
    public final float o1() {
        return 0.0f;
    }

    @Override // a73
    public final void onResult(Object obj) {
        v53 v53Var = (v53) obj;
        v53Var.getClass();
        td1 td1Var = (td1) this.a;
        if (td1Var.r() instanceof l28) {
            td1Var.resumeWith(v53Var);
        }
    }

    @Override // ev8
    public final int p() {
        return 0;
    }

    @Override // ev8
    public final void p0() {
        ((i24) this.a).B0();
    }

    @Override // wn0
    public final int p1() {
        return 0;
    }

    @Override // ev8
    public final int q0() {
        return ((i24) this.a).O1;
    }

    @Override // h3b
    public final void r(boolean z) {
        bp0 bp0Var = ((rv0) this.a).s;
        if (bp0Var != null) {
            bp0Var.a(z, true);
        }
    }

    @Override // m60
    public final void r0(yhg yhgVar) {
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new d60(sa7Var, yhgVar, (byte) 0));
        }
    }

    @Override // ff7
    public final boolean s(hf7 hf7Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).T;
        if (h9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((c89) h9Var).b).d0.c).iterator();
        while (it.hasNext()) {
            if (((uy4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // ev8
    public final g6a s0() {
        return null;
    }

    @Override // ev8
    public final boolean t() {
        return false;
    }

    @Override // ev8
    public final float t0() {
        return 0.0f;
    }

    @Override // jyb
    public final long u(int i) {
        i4h.f(i == 0);
        return 0L;
    }

    @Override // ff7
    public final void u0(hf7 hf7Var) {
        g9a g9aVar = ((ActionMenuView) this.a).O;
        if (g9aVar != null) {
            g9aVar.u0(hf7Var);
        }
    }

    @Override // a73
    public final void v(Object obj) {
        n53 n53Var = (n53) obj;
        n53Var.getClass();
        td1 td1Var = (td1) this.a;
        if (td1Var.r() instanceof l28) {
            td1Var.resumeWith(new ov9(n53Var));
        }
    }

    @Override // ev8
    public final boolean y() {
        i24 i24Var = (i24) this.a;
        return (i24Var.M1 == i24Var.k1 && i24Var.w1 && "inapp".equals(kq7.w1(i24Var.a).r4.Z0.f)) ? false : true;
    }

    @Override // ev8
    public final boolean y0() {
        return false;
    }

    @Override // ev8
    public final boolean z(boolean z, float f, dha dhaVar) {
        return false;
    }

    @Override // wn0
    public final int z0() {
        return 0;
    }

    @Override // t83
    public final void A0() {
    }

    @Override // m60
    public final void I0() {
    }

    @Override // m60
    public final void K() {
    }

    @Override // ev8
    public final void P() {
    }

    @Override // ja1
    public final void dismiss() {
    }

    @Override // ev8
    public final void i() {
    }

    @Override // uga
    public final void x() {
    }

    @Override // ev8
    public final void G(View view) {
    }

    @Override // ev8
    public final void H0(int i) {
    }

    @Override // ev8
    public final void I(View view) {
    }

    @Override // bf7
    public final void L0(String str) {
    }

    @Override // ev8
    public final void M(iv8 iv8Var) {
    }

    @Override // ev8
    public final void S(float f) {
    }

    @Override // t83
    public final void Y(boolean z) {
    }

    @Override // ev8
    public final void c(long j) {
    }

    @Override // ev8
    public final void i0(View view) {
    }

    @Override // ev8
    public final void m(View view) {
    }

    @Override // t83
    public final void v0(boolean z) {
    }

    @Override // ev8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // ev8
    public final void w0(int i, ArrayList arrayList) {
    }

    public /* synthetic */ kb5(Object obj) {
        this.a = obj;
    }

    @Override // bf7
    public final void j0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // bf7
    public final void w(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // ev8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}

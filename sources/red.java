// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class red implements ya1, za6, yw2, oi8, jv7, uz9, d22, jhb, xc1, sc2, gj, tv3, ujc, zi4, SuccessContinuation, mo4 {
    public static red b;
    public static final vw4 c;
    public static final apf d;
    public Object a;

    static {
        byte b2 = 1;
        c = new vw4(b2);
        d = new apf(b2);
    }

    public red(byte b2) {
        kqf kqfVar;
        m77 m77Var;
        switch (b2) {
            case 2:
                try {
                    kqfVar = (kqf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    kqfVar = d;
                }
                hqf hqfVar = new hqf(apf.b, kqfVar);
                Charset charset = lpf.a;
                this.a = hqfVar;
                break;
            case 7:
                this.a = new AtomicInteger(0);
                break;
            case 9:
                this.a = new CopyOnWriteArrayList();
                break;
            case 22:
                this.a = new LinkedHashMap();
                break;
            default:
                g19 g19Var = g19.c;
                try {
                    m77Var = (m77) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    m77Var = c;
                }
                m77[] m77VarArr = {vw4.b, m77Var};
                kn6 kn6Var = new kn6();
                kn6Var.a = m77VarArr;
                Charset charset2 = qu5.a;
                this.a = kn6Var;
                break;
        }
    }

    public static synchronized red c1(Context context) {
        red e1;
        synchronized (red.class) {
            e1 = e1(context.getApplicationContext());
        }
        return e1;
    }

    public static synchronized red e1(Context context) {
        red redVar;
        String e;
        synchronized (red.class) {
            redVar = b;
            if (redVar == null) {
                redVar = new red();
                bab a = bab.a(context);
                redVar.a = a;
                a.b();
                String e2 = a.e("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(e2) && (e = a.e(bab.f("googleSignInOptions", e2))) != null) {
                    try {
                        GoogleSignInOptions.b(e);
                    } catch (JSONException unused) {
                    }
                }
                b = redVar;
            }
        }
        return redVar;
    }

    @Override // sc2
    public final boolean A0(long j) {
        return false;
    }

    @Override // oi8
    public final TextureView B() {
        return null;
    }

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // jhb
    public final void C(long j, int i, fa8 fa8Var) {
        x81 x81Var = (x81) this.a;
        if (x81Var.b == null) {
            fa8Var.run();
        }
        x81Var.b.post(fa8Var);
    }

    @Override // jv7
    public final void C0(Object obj) {
        mj0 mj0Var = (mj0) this.a;
        if (((Boolean) obj).booleanValue()) {
            if (mj0Var.S()) {
                mj0Var.X(mj0Var.q(R.string.fingerprint_not_recognized));
            }
            xj0 xj0Var = mj0Var.m0;
            if (xj0Var.l) {
                Executor executor = xj0Var.b;
                if (executor == null) {
                    executor = new kj0((byte) 1);
                }
                executor.execute(new dj0(mj0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            xj0 xj0Var2 = mj0Var.m0;
            cn7 cn7Var = xj0Var2.s;
            if (cn7Var == null) {
                cn7Var = new cn7();
                xj0Var2.s = cn7Var;
            }
            xj0.f(cn7Var, Boolean.FALSE);
        }
    }

    @Override // sc2
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override // sc2
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final void E0(tj0 tj0Var, sj0 sj0Var) {
        ks4 ks4Var = (ks4) this.a;
        if (ks4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (ks4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        ks4 ks4Var2 = (ks4) this.a;
        mj0 mj0Var = (mj0) ks4Var2.D("androidx.biometric.BiometricFragment");
        if (mj0Var == null) {
            mj0Var = new mj0();
            ud0 ud0Var = new ud0(ks4Var2);
            ud0Var.f(0, mj0Var, "androidx.biometric.BiometricFragment");
            ud0Var.e(true, true);
            ks4Var2.A(true);
            ks4Var2.E();
        }
        jr4 k = mj0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        mj0Var.m0.d = tj0Var;
        int a = dyd.a(tj0Var, sj0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && sj0Var == null) {
            mj0Var.m0.e = tle.a();
        } else {
            mj0Var.m0.e = sj0Var;
        }
        boolean R = mj0Var.R();
        xj0 xj0Var = mj0Var.m0;
        if (R) {
            xj0Var.i = mj0Var.q(R.string.confirm_device_credential_password);
        } else {
            xj0Var.i = null;
        }
        if (mj0Var.R() && new qj0(new pj0(k)).a(nr7.d4) != 0) {
            mj0Var.m0.l = true;
            mj0Var.T();
        } else if (mj0Var.m0.n) {
            mj0Var.l0.postDelayed(new lj0(mj0Var), 600L);
        } else {
            mj0Var.Y();
        }
    }

    public final float G0(uj4 uj4Var, uj4 uj4Var2) {
        int i = (int) uj4Var.a;
        int i2 = (int) uj4Var.b;
        int i3 = (int) uj4Var2.a;
        int i4 = (int) uj4Var2.b;
        float a1 = a1(i, i2, i3, i4);
        float a12 = a1((int) uj4Var2.a, i4, (int) uj4Var.a, i2);
        return Float.isNaN(a1) ? a12 / 7.0f : Float.isNaN(a12) ? a1 / 7.0f : (a1 + a12) / 14.0f;
    }

    public final kj H0(float f, float f2, int i, int i2) {
        kj b2;
        kj b3;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        ck0 ck0Var = (ck0) this.a;
        int min = Math.min(ck0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw xq7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(ck0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw xq7.a();
        }
        ck0 ck0Var2 = (ck0) this.a;
        lj ljVar = new lj(ck0Var2, max, max2, min, min2, f);
        int i4 = ljVar.e;
        int i5 = ljVar.c;
        int i6 = i4 + i5;
        int i7 = ljVar.f;
        int i8 = (i7 / 2) + ljVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !ck0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!ck0Var2.b(i11, i10)) {
                    if (i12 == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i12 != 2) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (ljVar.a(iArr) && (b3 = ljVar.b(i10, i11, iArr)) != null) {
                        return b3;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (ljVar.a(iArr) && (b2 = ljVar.b(i10, i6, iArr)) != null) {
                return b2;
            }
        }
        ArrayList arrayList = ljVar.b;
        if (arrayList.isEmpty()) {
            throw xq7.a();
        }
        return (kj) arrayList.get(0);
    }

    @Override // ya1
    public final boolean I(String str, ra1 ra1Var) {
        return false;
    }

    public final int I0(boolean z) {
        j22 j22Var = (j22) this.a;
        int i = j22Var.o() ? j22Var.C3 : j22Var.B3;
        if (i <= 0) {
            i = fg7.d1().getInt(j22Var.o() ? "kbd_height_land3" : "kbd_height", gl.M(200.0f));
        }
        int i2 = i + j22Var.T.e;
        if (z) {
            i2 += gl.M(200.0f);
        }
        int i3 = j22Var.h0;
        if (i3 <= 0) {
            return i2;
        }
        uv3 j0 = j22Var.j0();
        return Math.max(gl.M(100.0f), Math.min(i2, ((i3 - j22Var.T.c) - j22Var.N0()) - (j0 != null ? j0.getMeasuredHeight() : 0)));
    }

    @Override // za6
    public final void J(int i, int i2) {
        ((bc9) this.a).p(i, i2);
    }

    @Override // sc2
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean K() {
        return false;
    }

    public final ui2 K0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ui2 ui2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(ui2Var.b);
            arrayList2.add(ui2Var.c);
            arrayList3.add(ui2Var.d);
            arrayList4.add(ui2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        x1f.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new ui2(iArr3, sye.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), sye.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), sye.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // sc2
    public final ri8 M1() {
        return null;
    }

    @Override // sc2
    public final boolean N() {
        return false;
    }

    @Override // sc2
    public final int O() {
        return 0;
    }

    public final void O0() {
        ((yx0) this.a).n0 = false;
    }

    @Override // sc2
    public final boolean O1(long j) {
        return false;
    }

    @Override // sc2
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override // sc2
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    public final void R0(yl1 yl1Var) {
        ((yx0) this.a).G0 = yl1Var;
    }

    @Override // sc2
    public final xv1 S() {
        return null;
    }

    @Override // sc2
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sc2
    public final boolean U1(a87 a87Var) {
        return true;
    }

    @Override // ya1
    public final String V() {
        return null;
    }

    public final void W0() {
        ((yx0) this.a).show();
    }

    @Override // za6
    public final void X(int i, int i2) {
        ((bc9) this.a).q(i, i2);
    }

    public final float Y0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        red redVar;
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
                redVar = this;
            } else {
                i12 = 0;
                redVar = this;
                i13 = abs;
            }
            if (i12 == ((ck0) redVar.a).b(i10, i11)) {
                if (i22 == 2) {
                    return zye.b(i20, i21, i5, i6);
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
            return zye.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // sc2
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override // sc2
    public final boolean Z() {
        return false;
    }

    @Override // sc2
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override // sc2
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    public final float a1(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        ck0 ck0Var = (ck0) this.a;
        float Y0 = Y0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = ck0Var.a;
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
            int i10 = ck0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (Y0(i, i2, (int) (((i5 - i) * f2) + i), i6) + Y0) - 1.0f;
    }

    @Override // sc2
    public final boolean b() {
        return false;
    }

    @Override // uz9
    public final void c(int i, boolean z) {
        wo0 wo0Var = ((po0) this.a).d;
        wo0Var.e0 = i;
        wo0Var.I0(true);
    }

    @Override // sc2
    public final boolean d0() {
        return false;
    }

    public final synchronized void d1() {
        bab babVar = (bab) this.a;
        ReentrantLock reentrantLock = babVar.a;
        reentrantLock.lock();
        try {
            babVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zi4
    public final boolean f(si4 si4Var) {
        return false;
    }

    @Override // sc2
    public final boolean g() {
        return true;
    }

    @Override // za6
    public final void g0(int i, int i2) {
        ((bc9) this.a).n(i, i2, null);
    }

    @Override // sc2
    public final void h() {
        a.t();
        boolean z = r11.a;
        a.q();
        y01.u(((hg1) this.a).n.getParentActivity(), r11.g);
    }

    @Override // ujc
    public final void invalidate() {
        ((yc2) ((pc2) this.a).b).invalidate();
    }

    @Override // zi4
    public final boolean j0() {
        return false;
    }

    @Override // mo4
    public final Object k(no4 no4Var, dy2 dy2Var) {
        Object k = ((jl4) this.a).k(new f93(no4Var, (byte) 0), dy2Var);
        return k == zy2.a ? k : jec.a;
    }

    @Override // sc2
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean l1() {
        return false;
    }

    @Override // sc2
    public final /* synthetic */ boolean m1(a87 a87Var) {
        return pp1.a(a87Var);
    }

    @Override // sc2
    public final boolean m2(int i) {
        return false;
    }

    @Override // jhb
    public final boolean n(long j, int i, int i2, int i3, khb khbVar) {
        x81 x81Var = (x81) this.a;
        if (x81Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= x81Var.b.getChildCount()) {
                    break;
                }
                View childAt = x81Var.b.getChildAt(i4);
                if (childAt instanceof u81) {
                    u81 u81Var = (u81) childAt;
                    if (u81Var.n != null) {
                        for (int i5 = 0; i5 < u81Var.n.size(); i5++) {
                            ArrayList arrayList = ((v81) u81Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = u81Var.n.keyAt(i5);
                                x81Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) u81Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    khbVar.c = imageReceiver;
                                    ng0 ng0Var = x81Var.j0;
                                    if (ng0Var == null) {
                                        ng0Var = new ng0(this, (byte) 25);
                                        x81Var.j0 = ng0Var;
                                    }
                                    khbVar.e = ng0Var;
                                    khbVar.a = u81Var;
                                    khbVar.g = x81Var.fragmentView;
                                    khbVar.h = gl.M(36.0f);
                                    khbVar.i = x81Var.fragmentView.getBottom();
                                    khbVar.b = null;
                                    return true;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    @Override // sc2
    public final boolean n1(yc2 yc2Var, int i) {
        return false;
    }

    @Override // sc2
    public final boolean n2(yc2 yc2Var, a87 a87Var) {
        return false;
    }

    @Override // oi8
    public final void o(a87 a87Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.M0(true);
        }
    }

    @Override // d22
    public final void p(p1 p1Var) {
        int i;
        i = ((e) ((s41) this.a)).currentAccount;
        nr7.f(i).d(p1Var);
    }

    @Override // sc2
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sc2
    public final frb p2() {
        return null;
    }

    @Override // za6
    public final void r(int i, int i2) {
        ((bc9) this.a).j(i, i2);
    }

    @Override // sc2
    public final String t(long j) {
        return null;
    }

    @Override // sc2
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        ega egaVar = (ega) obj;
        b03 b03Var = ((zz2) this.a).e;
        if (egaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        wz2 wz2Var = b03.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{b03Var.h(), b03Var.m.h((l13) b03Var.e.b, null)});
    }

    @Override // ya1
    public final void v(String str) {
        u8 u8Var = (u8) this.a;
        u8Var.finishFragment(false);
        d54 d54Var = u8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) d54Var.b;
        u8 u8Var2 = (u8) d54Var.c;
        String str2 = LaunchActivity.C1;
        hd hdVar = new hd(3, null, launchActivity);
        hdVar.j0 = false;
        hdVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new wx3(hdVar, u8Var2, (byte) 13));
    }

    @Override // zi4
    public final void w(a87 a87Var) {
        aq2 aq2Var = (aq2) this.a;
        aq2Var.p1.presentFragment(i2a.M(aq2Var.a, a87Var));
        aq2Var.dismiss();
    }

    @Override // uz9
    public final boolean w0(int i, View view) {
        return false;
    }

    @Override // d22
    public final boolean x() {
        return false;
    }

    @Override // sc2
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override // sc2
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ((qw1) this.a).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final void y0(ui2 ui2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = ui2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(ui2Var.e[0]), ui2Var);
    }

    @Override // sc2
    public final boolean z1() {
        return false;
    }

    @Override // sc2
    public final void C1() {
    }

    @Override // d22
    public final void L() {
    }

    @Override // sc2
    public final void T0() {
    }

    @Override // d22
    public final void b0() {
    }

    @Override // sc2
    public final void d() {
    }

    @Override // uz9
    public final void e() {
    }

    @Override // sc2
    public final void g2() {
    }

    @Override // zi4
    public final void i() {
    }

    @Override // sc2
    public final void o2() {
    }

    @Override // ya1
    public final void onDismiss() {
    }

    @Override // sc2
    public final void q() {
    }

    @Override // sc2
    public final void s0() {
    }

    @Override // sc2
    public final void A(yc2 yc2Var) {
    }

    @Override // sc2
    public final void F0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void G(yc2 yc2Var) {
    }

    @Override // sc2
    public final void J1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void L1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void M0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void P(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void R(yc2 yc2Var) {
    }

    @Override // sc2
    public final void T(a87 a87Var) {
    }

    @Override // sc2
    public final void U0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void X0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Y(int i) {
    }

    @Override // sc2
    public final void Z0(yc2 yc2Var) {
    }

    @Override // uz9
    public final void a(float f) {
    }

    @Override // oi8
    public final void c0(a87 a87Var) {
    }

    @Override // sc2
    public final void e0(a87 a87Var) {
    }

    @Override // d22
    public final void f0(Object obj) {
    }

    @Override // sc2
    public final void h0(String str) {
    }

    @Override // sc2
    public final void i2(yc2 yc2Var) {
    }

    @Override // jhb
    public final void j(boolean z) {
    }

    @Override // sc2
    public final void k0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void l(yc2 yc2Var) {
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
    }

    @Override // sc2
    public final void q1(x77 x77Var) {
    }

    @Override // sc2
    public final void q2(yc2 yc2Var) {
    }

    @Override // ya1
    public final void u0(rl7 rl7Var) {
    }

    @Override // sc2
    public final void y1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override // sc2
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void N1(String str, String str2) {
    }

    @Override // sc2
    public final void P1(yc2 yc2Var, a88 a88Var) {
    }

    @Override // sc2
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sc2
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // sc2
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void t1(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void v0(yc2 yc2Var, long j) {
    }

    @Override // sc2
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sc2
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override // sc2
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sc2
    public final void N0(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void d2(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void i1(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override // zi4
    public final void s(a87 a87Var, View view, int i) {
    }

    @Override // sc2
    public final void u(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    public /* synthetic */ red(Object obj) {
        this.a = obj;
    }

    public red(LaunchActivity launchActivity, Executor executor, vyd vydVar) {
        if (launchActivity == null) {
            ue6.j("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            ks4 u = launchActivity.u();
            xj0 xj0Var = (xj0) new wm8(launchActivity).r(xj0.class);
            this.a = u;
            xj0Var.b = executor;
            xj0Var.c = vydVar;
            return;
        }
        ue6.j("Executor must not be null.");
        throw null;
    }

    public red(Context context, ysb ysbVar) {
        yx0 yx0Var = new yx0(1, ysbVar, context, false);
        this.a = yx0Var;
        yx0Var.G();
    }

    @Override // sc2
    public final void W(yc2 yc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // sc2
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sc2
    public final void r0(yc2 yc2Var, float f, float f2, boolean z) {
    }

    @Override // sc2
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sc2
    public final void H(yc2 yc2Var, int i, float f, float f2, boolean z) {
    }

    @Override // sc2
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // sc2
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // sc2
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // d22
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // sc2
    public final void w1(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}

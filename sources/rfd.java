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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rfd implements lb1, ub6, sx2, fj8, aw7, l0a, r22, dib, kd1, gd2, pj, nw3, skc, tj4, SuccessContinuation, gp4 {
    public static rfd b;
    public static final qx4 c;
    public static final aqf d;
    public Object a;

    static {
        byte b2 = 1;
        c = new qx4(b2);
        d = new aqf(b2);
    }

    public rfd(byte b2) {
        krf krfVar;
        g87 g87Var;
        switch (b2) {
            case 2:
                try {
                    krfVar = (krf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    krfVar = d;
                }
                hrf hrfVar = new hrf(aqf.b, krfVar);
                Charset charset = lqf.a;
                this.a = hrfVar;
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
                y19 y19Var = y19.c;
                try {
                    g87Var = (g87) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    g87Var = c;
                }
                g87[] g87VarArr = {qx4.b, g87Var};
                eo6 eo6Var = new eo6();
                eo6Var.a = g87VarArr;
                Charset charset2 = lv5.a;
                this.a = eo6Var;
                break;
        }
    }

    public static synchronized rfd c1(Context context) {
        rfd e1;
        synchronized (rfd.class) {
            e1 = e1(context.getApplicationContext());
        }
        return e1;
    }

    public static synchronized rfd e1(Context context) {
        rfd rfdVar;
        String e;
        synchronized (rfd.class) {
            rfdVar = b;
            if (rfdVar == null) {
                rfdVar = new rfd();
                vab a = vab.a(context);
                rfdVar.a = a;
                a.b();
                String e2 = a.e("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(e2) && (e = a.e(vab.f("googleSignInOptions", e2))) != null) {
                    try {
                        GoogleSignInOptions.b(e);
                    } catch (JSONException unused) {
                    }
                }
                b = rfdVar;
            }
        }
        return rfdVar;
    }

    @Override // gd2
    public final boolean A1(pm pmVar) {
        return false;
    }

    @Override // ub6
    public final void B(int i, int i2) {
        ((sc9) this.a).p(i, i2);
    }

    @Override // l0a
    public final boolean B0(int i, View view) {
        return false;
    }

    @Override // dib
    public final void C(long j, int i, wa8 wa8Var) {
        k91 k91Var = (k91) this.a;
        if (k91Var.b == null) {
            wa8Var.run();
        }
        k91Var.b.post(wa8Var);
    }

    public final void D0(ij2 ij2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = ij2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(ij2Var.e[0]), ij2Var);
    }

    @Override // gd2
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // aw7
    public final void E0(Object obj) {
        ak0 ak0Var = (ak0) this.a;
        if (((Boolean) obj).booleanValue()) {
            if (ak0Var.S()) {
                ak0Var.X(ak0Var.q(R.string.fingerprint_not_recognized));
            }
            lk0 lk0Var = ak0Var.m0;
            if (lk0Var.l) {
                Executor executor = lk0Var.b;
                if (executor == null) {
                    executor = new yj0((byte) 1);
                }
                executor.execute(new rj0(ak0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            lk0 lk0Var2 = ak0Var.m0;
            sn7 sn7Var = lk0Var2.s;
            if (sn7Var == null) {
                sn7Var = new sn7();
                lk0Var2.s = sn7Var;
            }
            lk0.f(sn7Var, Boolean.FALSE);
        }
    }

    public final void F0(hk0 hk0Var, gk0 gk0Var) {
        et4 et4Var = (et4) this.a;
        if (et4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (et4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        et4 et4Var2 = (et4) this.a;
        ak0 ak0Var = (ak0) et4Var2.D("androidx.biometric.BiometricFragment");
        if (ak0Var == null) {
            ak0Var = new ak0();
            ie0 ie0Var = new ie0(et4Var2);
            ie0Var.f(0, ak0Var, "androidx.biometric.BiometricFragment");
            ie0Var.e(true, true);
            et4Var2.A(true);
            et4Var2.E();
        }
        ds4 k = ak0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        ak0Var.m0.d = hk0Var;
        int a = dzd.a(hk0Var, gk0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && gk0Var == null) {
            ak0Var.m0.e = sme.a();
        } else {
            ak0Var.m0.e = gk0Var;
        }
        boolean R = ak0Var.R();
        lk0 lk0Var = ak0Var.m0;
        if (R) {
            lk0Var.i = ak0Var.q(R.string.confirm_device_credential_password);
        } else {
            lk0Var.i = null;
        }
        if (ak0Var.R() && new ek0(new dk0(k, (byte) 0)).a(es7.d4) != 0) {
            ak0Var.m0.l = true;
            ak0Var.T();
        } else if (ak0Var.m0.n) {
            ak0Var.l0.postDelayed(new zj0(ak0Var), 600L);
        } else {
            ak0Var.Y();
        }
    }

    @Override // gd2
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    public final float H0(ok4 ok4Var, ok4 ok4Var2) {
        int i = (int) ok4Var.a;
        int i2 = (int) ok4Var.b;
        int i3 = (int) ok4Var2.a;
        int i4 = (int) ok4Var2.b;
        float a1 = a1(i, i2, i3, i4);
        float a12 = a1((int) ok4Var2.a, i4, (int) ok4Var.a, i2);
        return Float.isNaN(a1) ? a12 / 7.0f : Float.isNaN(a12) ? a1 / 7.0f : (a1 + a12) / 14.0f;
    }

    @Override // lb1
    public final boolean I(String str, eb1 eb1Var) {
        return false;
    }

    @Override // gd2
    public final ij8 J1() {
        return null;
    }

    @Override // gd2
    public final boolean K() {
        return false;
    }

    public final tj L0(float f, float f2, int i, int i2) {
        tj b2;
        tj b3;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        qk0 qk0Var = (qk0) this.a;
        int min = Math.min(qk0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw or7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(qk0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw or7.a();
        }
        qk0 qk0Var2 = (qk0) this.a;
        uj ujVar = new uj(qk0Var2, max, max2, min, min2, f);
        int i4 = ujVar.e;
        int i5 = ujVar.c;
        int i6 = i4 + i5;
        int i7 = ujVar.f;
        int i8 = (i7 / 2) + ujVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !qk0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!qk0Var2.b(i11, i10)) {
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
                    if (ujVar.a(iArr) && (b3 = ujVar.b(i10, i11, iArr)) != null) {
                        return b3;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (ujVar.a(iArr) && (b2 = ujVar.b(i10, i6, iArr)) != null) {
                return b2;
            }
        }
        ArrayList arrayList = ujVar.b;
        if (arrayList.isEmpty()) {
            throw or7.a();
        }
        return (tj) arrayList.get(0);
    }

    @Override // gd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // gd2
    public final boolean M() {
        return false;
    }

    @Override // gd2
    public final String M0(md2 md2Var) {
        return null;
    }

    @Override // gd2
    public final int N() {
        return 0;
    }

    public final int O0(boolean z) {
        x22 x22Var = (x22) this.a;
        int i = x22Var.o() ? x22Var.C3 : x22Var.B3;
        if (i <= 0) {
            i = ah7.d1().getInt(x22Var.o() ? "kbd_height_land3" : "kbd_height", pl.M(200.0f));
        }
        int i2 = i + x22Var.T.e;
        if (z) {
            i2 += pl.M(200.0f);
        }
        int i3 = x22Var.h0;
        if (i3 <= 0) {
            return i2;
        }
        ow3 j0 = x22Var.j0();
        return Math.max(pl.M(100.0f), Math.min(i2, ((i3 - x22Var.T.c) - x22Var.N0()) - (j0 != null ? j0.getMeasuredHeight() : 0)));
    }

    @Override // gd2
    public final int P(md2 md2Var) {
        return 0;
    }

    @Override // gd2
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final ij2 R0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ij2 ij2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(ij2Var.b);
            arrayList2.add(ij2Var.c);
            arrayList3.add(ij2Var.d);
            arrayList4.add(ij2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        v2f.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new ij2(iArr3, qze.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), qze.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), qze.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // gd2
    public final boolean R1(u87 u87Var) {
        return true;
    }

    @Override // gd2
    public final lw1 S() {
        return null;
    }

    public final void S0() {
        ((ly0) this.a).n0 = false;
    }

    @Override // lb1
    public final String V() {
        return null;
    }

    public final void V0(nm1 nm1Var) {
        ((ly0) this.a).G0 = nm1Var;
    }

    @Override // gd2
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        return false;
    }

    public final void W0() {
        ((ly0) this.a).show();
    }

    @Override // gd2
    public final boolean W1(md2 md2Var) {
        return false;
    }

    @Override // ub6
    public final void X(int i, int i2) {
        ((sc9) this.a).q(i, i2);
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
        rfd rfdVar;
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
                rfdVar = this;
            } else {
                i12 = 0;
                rfdVar = this;
                i13 = abs;
            }
            if (i12 == ((qk0) rfdVar.a).b(i10, i11)) {
                if (i22 == 2) {
                    return xze.b(i20, i21, i5, i6);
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
            return xze.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // gd2
    public final boolean Z() {
        return false;
    }

    @Override // gd2
    public final CharacterStyle a0(md2 md2Var) {
        return null;
    }

    public final float a1(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        qk0 qk0Var = (qk0) this.a;
        float Y0 = Y0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = qk0Var.a;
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
            int i10 = qk0Var.b;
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

    @Override // gd2
    public final boolean b() {
        return false;
    }

    @Override // l0a
    public final void c(int i, boolean z) {
        jp0 jp0Var = ((cp0) this.a).d;
        jp0Var.e0 = i;
        jp0Var.J0(true);
    }

    @Override // gd2
    public final boolean c0() {
        return false;
    }

    public final synchronized void d1() {
        vab vabVar = (vab) this.a;
        ReentrantLock reentrantLock = vabVar.a;
        reentrantLock.lock();
        try {
            vabVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // tj4
    public final boolean f(mj4 mj4Var) {
        return false;
    }

    @Override // gd2
    public final boolean g() {
        return true;
    }

    @Override // gd2
    public final void h() {
        a.t();
        boolean z = e21.a;
        a.q();
        l11.u(((vg1) this.a).n.getParentActivity(), e21.g);
    }

    @Override // tj4
    public final void i0(u87 u87Var) {
        oq2 oq2Var = (oq2) this.a;
        oq2Var.p1.presentFragment(z2a.L(oq2Var.a, u87Var));
        oq2Var.dismiss();
    }

    @Override // gd2
    public final boolean i1() {
        return false;
    }

    @Override // gd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // skc
    public final void invalidate() {
        ((md2) ((dd2) this.a).b).invalidate();
    }

    @Override // gd2
    public final /* synthetic */ boolean j1(u87 u87Var) {
        return dq1.a(u87Var);
    }

    @Override // gd2
    public final boolean j2(md2 md2Var, u87 u87Var) {
        return false;
    }

    @Override // gp4
    public final Object k(hp4 hp4Var, xy2 xy2Var) {
        Object k = ((em4) this.a).k(new z93(hp4Var, (byte) 0), xy2Var);
        return k == tz2.a ? k : gfc.a;
    }

    @Override // gd2
    public final boolean k0(md2 md2Var, boolean z) {
        return false;
    }

    @Override // gd2
    public final boolean k1(md2 md2Var, int i) {
        return false;
    }

    @Override // gd2
    public final asb l2() {
        return null;
    }

    @Override // dib
    public final boolean m(long j, int i, int i2, int i3, eib eibVar) {
        k91 k91Var = (k91) this.a;
        if (k91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= k91Var.b.getChildCount()) {
                    break;
                }
                View childAt = k91Var.b.getChildAt(i4);
                if (childAt instanceof h91) {
                    h91 h91Var = (h91) childAt;
                    if (h91Var.n != null) {
                        for (int i5 = 0; i5 < h91Var.n.size(); i5++) {
                            ArrayList arrayList = ((i91) h91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = h91Var.n.keyAt(i5);
                                k91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) h91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    eibVar.c = imageReceiver;
                                    bh0 bh0Var = k91Var.j0;
                                    if (bh0Var == null) {
                                        bh0Var = new bh0(this, (byte) 25);
                                        k91Var.j0 = bh0Var;
                                    }
                                    eibVar.e = bh0Var;
                                    eibVar.a = h91Var;
                                    eibVar.g = k91Var.fragmentView;
                                    eibVar.h = pl.M(36.0f);
                                    eibVar.i = k91Var.fragmentView.getBottom();
                                    eibVar.b = null;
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

    @Override // ub6
    public final void m0(int i, int i2) {
        ((sc9) this.a).n(i, i2, null);
    }

    @Override // r22
    public final void n(p1 p1Var) {
        int i;
        i = ((e) ((f51) this.a)).currentAccount;
        es7.f(i).d(p1Var);
    }

    @Override // fj8
    public final void o(u87 u87Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.M0(true);
        }
    }

    @Override // gd2
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // ub6
    public final void q(int i, int i2) {
        ((sc9) this.a).j(i, i2);
    }

    @Override // gd2
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // fj8
    public final TextureView t() {
        return null;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        uga ugaVar = (uga) obj;
        v03 v03Var = ((t03) this.a).e;
        if (ugaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        q03 q03Var = v03.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{v03Var.h(), v03Var.m.h((f23) v03Var.e.b, null)});
    }

    @Override // gd2
    public final String u(long j) {
        return null;
    }

    @Override // gd2
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(md2Var.getContext(), str);
    }

    @Override // lb1
    public final void w(String str) {
        u8 u8Var = (u8) this.a;
        u8Var.finishFragment(false);
        y54 y54Var = u8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) y54Var.b;
        u8 u8Var2 = (u8) y54Var.c;
        String str2 = LaunchActivity.C1;
        qd qdVar = new qd(3, null, launchActivity);
        qdVar.j0 = false;
        qdVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new qy3(qdVar, u8Var2, (byte) 13));
    }

    @Override // gd2
    public final boolean w0(md2 md2Var) {
        return false;
    }

    @Override // gd2
    public final boolean w1() {
        return false;
    }

    @Override // r22
    public final boolean x() {
        return false;
    }

    @Override // tj4
    public final boolean x0() {
        return false;
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        ((ex1) this.a).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // gd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // r22
    public final boolean z0() {
        return false;
    }

    @Override // gd2
    public final void Q0() {
    }

    @Override // r22
    public final void R() {
    }

    @Override // r22
    public final void b0() {
    }

    @Override // gd2
    public final void d() {
    }

    @Override // gd2
    public final void d2() {
    }

    @Override // l0a
    public final void e() {
    }

    @Override // tj4
    public final void i() {
    }

    @Override // gd2
    public final void k2() {
    }

    @Override // lb1
    public final void onDismiss() {
    }

    @Override // gd2
    public final void r() {
    }

    @Override // gd2
    public final void r0() {
    }

    @Override // gd2
    public final void z1() {
    }

    @Override // gd2
    public final void A(md2 md2Var) {
    }

    @Override // gd2
    public final void C0(md2 md2Var) {
    }

    @Override // gd2
    public final void G(md2 md2Var) {
    }

    @Override // gd2
    public final void G1(md2 md2Var) {
    }

    @Override // gd2
    public final void I1(md2 md2Var) {
    }

    @Override // fj8
    public final void J(u87 u87Var) {
    }

    @Override // gd2
    public final void J0(md2 md2Var) {
    }

    @Override // gd2
    public final void N0(md2 md2Var) {
    }

    @Override // gd2
    public final void N1(md2 md2Var) {
    }

    @Override // gd2
    public final void O(md2 md2Var) {
    }

    @Override // gd2
    public final void Q(md2 md2Var) {
    }

    @Override // gd2
    public final void T(u87 u87Var) {
    }

    @Override // gd2
    public final void T0(md2 md2Var) {
    }

    @Override // gd2
    public final void X0(md2 md2Var) {
    }

    @Override // gd2
    public final void Y(int i) {
    }

    @Override // gd2
    public final void Z0(md2 md2Var) {
    }

    @Override // l0a
    public final void a(float f) {
    }

    @Override // gd2
    public final void d0(u87 u87Var) {
    }

    @Override // r22
    public final void e0(Object obj) {
    }

    @Override // gd2
    public final void e2(md2 md2Var) {
    }

    @Override // gd2
    public final void g0(String str) {
    }

    @Override // gd2
    public final void h1(md2 md2Var) {
    }

    @Override // dib
    public final void j(boolean z) {
    }

    @Override // gd2
    public final void j0(md2 md2Var) {
    }

    @Override // gd2
    public final void l(md2 md2Var) {
    }

    @Override // gd2
    public final void m2(md2 md2Var) {
    }

    @Override // gd2
    public final void n1(r87 r87Var) {
    }

    @Override // r22
    public final void p0(TLRPC.User user) {
    }

    @Override // lb1
    public final void v0(hm7 hm7Var) {
    }

    @Override // gd2
    public final void v1(md2 md2Var) {
    }

    @Override // gd2
    public final void A0(md2 md2Var, boolean z) {
    }

    @Override // gd2
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gd2
    public final void K1(String str, String str2) {
    }

    @Override // gd2
    public final void M1(md2 md2Var, r88 r88Var) {
    }

    @Override // gd2
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // gd2
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // gd2
    public final void h0(md2 md2Var, int i) {
    }

    @Override // gd2
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gd2
    public final void l1(md2 md2Var, boolean z) {
    }

    @Override // gd2
    public final void q1(md2 md2Var, int i) {
    }

    @Override // gd2
    public final void u0(md2 md2Var, long j) {
    }

    @Override // gd2
    public final void y1(md2 md2Var, gr0 gr0Var) {
    }

    @Override // gd2
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // gd2
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
    }

    @Override // gd2
    public final void K0(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // gd2
    public final void a2(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void f1(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void h2(md2 md2Var, boolean z, boolean z2) {
    }

    @Override // gd2
    public final void n0(md2 md2Var, int i, int i2) {
    }

    @Override // gd2
    public final void r1(md2 md2Var, boolean z, boolean z2) {
    }

    @Override // tj4
    public final void s(u87 u87Var, View view, int i) {
    }

    @Override // gd2
    public final void v(md2 md2Var, float f, float f2) {
    }

    public /* synthetic */ rfd(Object obj) {
        this.a = obj;
    }

    public rfd(LaunchActivity launchActivity, Executor executor, vzd vzdVar) {
        if (launchActivity == null) {
            pf6.i("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            et4 u = launchActivity.u();
            lk0 lk0Var = (lk0) new yc9(launchActivity).m(lk0.class);
            this.a = u;
            lk0Var.b = executor;
            lk0Var.c = vzdVar;
            return;
        }
        pf6.i("Executor must not be null.");
        throw null;
    }

    public rfd(Context context, stb stbVar) {
        ly0 ly0Var = new ly0(1, stbVar, context, false);
        this.a = ly0Var;
        ly0Var.F();
    }

    @Override // gd2
    public final void W(md2 md2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // gd2
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // gd2
    public final void q0(md2 md2Var, float f, float f2, boolean z) {
    }

    @Override // gd2
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // gd2
    public final void H(md2 md2Var, int i, float f, float f2, boolean z) {
    }

    @Override // gd2
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // gd2
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // gd2
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // r22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // gd2
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // r22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}

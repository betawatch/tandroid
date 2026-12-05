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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ghd implements lb1, ec6, rx2, nk8, jx7, s1a, q22, qjb, kd1, fd2, pj, ow3, gmc, dk4, SuccessContinuation, op4 {
    public static ghd b;
    public static final yx4 c;
    public static final prf d;
    public Object a;

    static {
        byte b2 = 1;
        c = new yx4(b2);
        d = new prf(b2);
    }

    public ghd(byte b2) {
        zsf zsfVar;
        q87 q87Var;
        switch (b2) {
            case 2:
                try {
                    zsfVar = (zsf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    zsfVar = d;
                }
                wsf wsfVar = new wsf(prf.b, zsfVar);
                Charset charset = asf.a;
                this.a = wsfVar;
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
                f39 f39Var = f39.c;
                try {
                    q87Var = (q87) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    q87Var = c;
                }
                q87[] q87VarArr = {yx4.b, q87Var};
                oo6 oo6Var = new oo6();
                oo6Var.a = q87VarArr;
                Charset charset2 = tv5.a;
                this.a = oo6Var;
                break;
        }
    }

    public static synchronized ghd c1(Context context) {
        ghd e1;
        synchronized (ghd.class) {
            e1 = e1(context.getApplicationContext());
        }
        return e1;
    }

    public static synchronized ghd e1(Context context) {
        ghd ghdVar;
        String e;
        synchronized (ghd.class) {
            ghdVar = b;
            if (ghdVar == null) {
                ghdVar = new ghd();
                hcb a = hcb.a(context);
                ghdVar.a = a;
                a.b();
                String e2 = a.e("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(e2) && (e = a.e(hcb.f("googleSignInOptions", e2))) != null) {
                    try {
                        GoogleSignInOptions.b(e);
                    } catch (JSONException unused) {
                    }
                }
                b = ghdVar;
            }
        }
        return ghdVar;
    }

    @Override // dk4
    public final boolean A0() {
        return false;
    }

    @Override // qjb
    public final void B(long j, int i, gc8 gc8Var) {
        k91 k91Var = (k91) this.a;
        if (k91Var.b == null) {
            gc8Var.run();
        }
        k91Var.b.post(gc8Var);
    }

    @Override // fd2
    public final boolean B1(pm pmVar) {
        return false;
    }

    @Override // lb1
    public final boolean C(String str, eb1 eb1Var) {
        return false;
    }

    @Override // jx7
    public final void C0(Object obj) {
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
            do7 do7Var = lk0Var2.s;
            if (do7Var == null) {
                do7Var = new do7();
                lk0Var2.s = do7Var;
            }
            lk0.f(do7Var, Boolean.FALSE);
        }
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final void E0(hj2 hj2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = hj2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(hj2Var.e[0]), hj2Var);
    }

    public final void F0(hk0 hk0Var, gk0 gk0Var) {
        mt4 mt4Var = (mt4) this.a;
        if (mt4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (mt4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        mt4 mt4Var2 = (mt4) this.a;
        ak0 ak0Var = (ak0) mt4Var2.D("androidx.biometric.BiometricFragment");
        if (ak0Var == null) {
            ak0Var = new ak0();
            ie0 ie0Var = new ie0(mt4Var2);
            ie0Var.f(0, ak0Var, "androidx.biometric.BiometricFragment");
            ie0Var.e(true, true);
            mt4Var2.A(true);
            mt4Var2.E();
        }
        ls4 k = ak0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        ak0Var.m0.d = hk0Var;
        int a = t0e.a(hk0Var, gk0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && gk0Var == null) {
            ak0Var.m0.e = hoe.a();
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
        if (ak0Var.R() && new ek0(new dk0(k, (byte) 0)).a(rt7.d4) != 0) {
            ak0Var.m0.l = true;
            ak0Var.T();
        } else if (ak0Var.m0.n) {
            ak0Var.l0.postDelayed(new zj0(ak0Var), 600L);
        } else {
            ak0Var.Y();
        }
    }

    public final float G0(zk4 zk4Var, zk4 zk4Var2) {
        int i = (int) zk4Var.a;
        int i2 = (int) zk4Var.b;
        int i3 = (int) zk4Var2.a;
        int i4 = (int) zk4Var2.b;
        float a1 = a1(i, i2, i3, i4);
        float a12 = a1((int) zk4Var2.a, i4, (int) zk4Var.a, i2);
        return Float.isNaN(a1) ? a12 / 7.0f : Float.isNaN(a12) ? a1 / 7.0f : (a1 + a12) / 14.0f;
    }

    @Override // fd2
    public final boolean H0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // ec6
    public final void I(int i, int i2) {
        ((yd9) this.a).p(i, i2);
    }

    public final tj I0(float f, float f2, int i, int i2) {
        tj b2;
        tj b3;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        qk0 qk0Var = (qk0) this.a;
        int min = Math.min(qk0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw bt7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(qk0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw bt7.a();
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
            throw bt7.a();
        }
        return (tj) arrayList.get(0);
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // fd2
    public final qk8 K1() {
        return null;
    }

    public final int M0(boolean z) {
        w22 w22Var = (w22) this.a;
        int i = w22Var.o() ? w22Var.C3 : w22Var.B3;
        if (i <= 0) {
            i = kh7.d1().getInt(w22Var.o() ? "kbd_height_land3" : "kbd_height", pl.M(200.0f));
        }
        int i2 = i + w22Var.T.e;
        if (z) {
            i2 += pl.M(200.0f);
        }
        int i3 = w22Var.h0;
        if (i3 <= 0) {
            return i2;
        }
        pw3 j0 = w22Var.j0();
        return Math.max(pl.M(100.0f), Math.min(i2, ((i3 - w22Var.T.c) - w22Var.N0()) - (j0 != null ? j0.getMeasuredHeight() : 0)));
    }

    @Override // fd2
    public final boolean M1(long j) {
        return false;
    }

    @Override // fd2
    public final boolean N() {
        return false;
    }

    @Override // fd2
    public final String N0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int O() {
        return 0;
    }

    public final hj2 P0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (hj2 hj2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(hj2Var.b);
            arrayList2.add(hj2Var.c);
            arrayList3.add(hj2Var.d);
            arrayList4.add(hj2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        q4f.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new hj2(iArr3, h1f.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), h1f.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), h1f.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // fd2
    public final int Q(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    public final void S0() {
        ((ly0) this.a).n0 = false;
    }

    @Override // fd2
    public final boolean S1(e97 e97Var) {
        return true;
    }

    @Override // lb1
    public final String V() {
        return null;
    }

    public final void V0(km1 km1Var) {
        ((ly0) this.a).G0 = km1Var;
    }

    public final void W0() {
        ((ly0) this.a).show();
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override // ec6
    public final void X(int i, int i2) {
        ((yd9) this.a).q(i, i2);
    }

    @Override // fd2
    public final boolean X1(ld2 ld2Var) {
        return false;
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
        ghd ghdVar;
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
                ghdVar = this;
            } else {
                i12 = 0;
                ghdVar = this;
                i13 = abs;
            }
            if (i12 == ((qk0) ghdVar.a).b(i10, i11)) {
                if (i22 == 2) {
                    return o1f.b(i20, i21, i5, i6);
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
            return o1f.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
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

    @Override // fd2
    public final boolean b() {
        return false;
    }

    @Override // s1a
    public final void c(int i, boolean z) {
        jp0 jp0Var = ((cp0) this.a).d;
        jp0Var.e0 = i;
        jp0Var.J0(true);
    }

    @Override // fd2
    public final boolean c0() {
        return false;
    }

    public final synchronized void d1() {
        hcb hcbVar = (hcb) this.a;
        ReentrantLock reentrantLock = hcbVar.a;
        reentrantLock.lock();
        try {
            hcbVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // dk4
    public final boolean f(wj4 wj4Var) {
        return false;
    }

    @Override // fd2
    public final boolean g() {
        return true;
    }

    @Override // fd2
    public final void h() {
        a.t();
        boolean z = e21.a;
        a.q();
        l11.u(((ug1) this.a).n.getParentActivity(), e21.g);
    }

    @Override // dk4
    public final void i0(e97 e97Var) {
        oq2 oq2Var = (oq2) this.a;
        oq2Var.p1.presentFragment(g4a.L(oq2Var.a, e97Var));
        oq2Var.dismiss();
    }

    @Override // gmc
    public final void invalidate() {
        ((ld2) ((cd2) this.a).b).invalidate();
    }

    @Override // fd2
    public final boolean j1() {
        return false;
    }

    @Override // op4
    public final Object k(pp4 pp4Var, wy2 wy2Var) {
        Object k = ((nm4) this.a).k(new y93(pp4Var, (byte) 0), wy2Var);
        return k == sz2.a ? k : vgc.a;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final /* synthetic */ boolean k1(e97 e97Var) {
        return cq1.a(e97Var);
    }

    @Override // fd2
    public final boolean k2(int i) {
        return false;
    }

    @Override // fd2
    public final boolean l1(ld2 ld2Var, int i) {
        return false;
    }

    @Override // fd2
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        return false;
    }

    @Override // qjb
    public final boolean m(long j, int i, int i2, int i3, rjb rjbVar) {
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
                                    rjbVar.c = imageReceiver;
                                    bh0 bh0Var = k91Var.j0;
                                    if (bh0Var == null) {
                                        bh0Var = new bh0(this, (byte) 25);
                                        k91Var.j0 = bh0Var;
                                    }
                                    rjbVar.e = bh0Var;
                                    rjbVar.a = h91Var;
                                    rjbVar.g = k91Var.fragmentView;
                                    rjbVar.h = pl.M(36.0f);
                                    rjbVar.i = k91Var.fragmentView.getBottom();
                                    rjbVar.b = null;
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

    @Override // fd2
    public final ntb n2() {
        return null;
    }

    @Override // q22
    public final void o(p1 p1Var) {
        int i;
        i = ((e) ((f51) this.a)).currentAccount;
        rt7.f(i).d(p1Var);
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // nk8
    public final void q(e97 e97Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.M0(true);
        }
    }

    @Override // ec6
    public final void s(int i, int i2) {
        ((yd9) this.a).j(i, i2);
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // fd2
    public final String t(long j) {
        return null;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        bia biaVar = (bia) obj;
        u03 u03Var = ((s03) this.a).e;
        if (biaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        p03 p03Var = u03.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{u03Var.h(), u03Var.m.h((e23) u03Var.e.b, null)});
    }

    @Override // lb1
    public final void v(String str) {
        v8 v8Var = (v8) this.a;
        v8Var.finishFragment(false);
        y54 y54Var = v8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) y54Var.b;
        v8 v8Var2 = (v8) y54Var.c;
        String str2 = LaunchActivity.C1;
        qd qdVar = new qd(3, null, launchActivity);
        qdVar.j0 = false;
        qdVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new ry3(qdVar, v8Var2, (byte) 13));
    }

    @Override // fd2
    public final boolean v0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(ld2Var.getContext(), str);
    }

    @Override // nk8
    public final TextureView w() {
        return null;
    }

    @Override // ec6
    public final void w0(int i, int i2) {
        ((yd9) this.a).n(i, i2, null);
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // s1a
    public final boolean x0(int i, View view) {
        return false;
    }

    @Override // fd2
    public final boolean x1() {
        return false;
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        ((dx1) this.a).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // fd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // fd2
    public final void A1() {
    }

    @Override // q22
    public final void L() {
    }

    @Override // fd2
    public final void R0() {
    }

    @Override // q22
    public final void b0() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // s1a
    public final void e() {
    }

    @Override // fd2
    public final void e2() {
    }

    @Override // dk4
    public final void j() {
    }

    @Override // fd2
    public final void m2() {
    }

    @Override // lb1
    public final void onDismiss() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void D0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void H1(ld2 ld2Var) {
    }

    @Override // nk8
    public final void J(e97 e97Var) {
    }

    @Override // fd2
    public final void J1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void P(ld2 ld2Var) {
    }

    @Override // fd2
    public final void R(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(e97 e97Var) {
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Y(int i) {
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
    }

    @Override // s1a
    public final void a(float f) {
    }

    @Override // fd2
    public final void d0(e97 e97Var) {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // fd2
    public final void g2(ld2 ld2Var) {
    }

    @Override // qjb
    public final void i(boolean z) {
    }

    @Override // fd2
    public final void i1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // lb1
    public final void m0(sm7 sm7Var) {
    }

    @Override // fd2
    public final void o1(b97 b97Var) {
    }

    @Override // fd2
    public final void o2(ld2 ld2Var) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // fd2
    public final void w1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void B0(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void L1(String str, String str2) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var, z98 z98Var) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void m1(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void t0(ld2 ld2Var, long j) {
    }

    @Override // fd2
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void L0(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fd2
    public final void b2(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void g1(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // dk4
    public final void n(e97 e97Var, View view, int i) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void u(ld2 ld2Var, float f, float f2) {
    }

    public /* synthetic */ ghd(Object obj) {
        this.a = obj;
    }

    public ghd(LaunchActivity launchActivity, Executor executor, l1e l1eVar) {
        if (launchActivity == null) {
            zf6.i("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            mt4 u = launchActivity.u();
            lk0 lk0Var = (lk0) new mc9(launchActivity).j(lk0.class);
            this.a = u;
            lk0Var.b = executor;
            lk0Var.c = l1eVar;
            return;
        }
        zf6.i("Executor must not be null.");
        throw null;
    }

    public ghd(Context context, hvb hvbVar) {
        ly0 ly0Var = new ly0(1, hvbVar, context, false);
        this.a = ly0Var;
        ly0Var.F();
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // fd2
    public final void q0(ld2 ld2Var, float f, float f2, boolean z) {
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f, float f2, boolean z) {
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // fd2
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // q22
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}

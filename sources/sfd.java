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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class sfd implements kb1, tb6, rx2, fj8, aw7, l0a, q22, dib, jd1, fd2, oj, mw3, skc, tj4, SuccessContinuation, fp4 {
    public static sfd b;
    public static final px4 c;
    public static final bqf d;
    public Object a;

    static {
        byte b2 = 1;
        c = new px4(b2);
        d = new bqf(b2);
    }

    public sfd(byte b2) {
        lrf lrfVar;
        f87 f87Var;
        switch (b2) {
            case 2:
                try {
                    lrfVar = (lrf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    lrfVar = d;
                }
                irf irfVar = new irf(bqf.b, lrfVar);
                Charset charset = mqf.a;
                this.a = irfVar;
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
                    f87Var = (f87) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    f87Var = c;
                }
                f87[] f87VarArr = {px4.b, f87Var};
                do6 do6Var = new do6();
                do6Var.a = f87VarArr;
                Charset charset2 = kv5.a;
                this.a = do6Var;
                break;
        }
    }

    public static synchronized sfd c1(Context context) {
        sfd e1;
        synchronized (sfd.class) {
            e1 = e1(context.getApplicationContext());
        }
        return e1;
    }

    public static synchronized sfd e1(Context context) {
        sfd sfdVar;
        String e;
        synchronized (sfd.class) {
            sfdVar = b;
            if (sfdVar == null) {
                sfdVar = new sfd();
                vab a = vab.a(context);
                sfdVar.a = a;
                a.b();
                String e2 = a.e("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(e2) && (e = a.e(vab.f("googleSignInOptions", e2))) != null) {
                    try {
                        GoogleSignInOptions.b(e);
                    } catch (JSONException unused) {
                    }
                }
                b = sfdVar;
            }
        }
        return sfdVar;
    }

    @Override // fd2
    public final boolean A1(om omVar) {
        return false;
    }

    @Override // tb6
    public final void B(int i, int i2) {
        ((sc9) this.a).p(i, i2);
    }

    @Override // l0a
    public final boolean B0(int i, View view) {
        return false;
    }

    @Override // dib
    public final void C(long j, int i, wa8 wa8Var) {
        j91 j91Var = (j91) this.a;
        if (j91Var.b == null) {
            wa8Var.run();
        }
        j91Var.b.post(wa8Var);
    }

    public final void D0(hj2 hj2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = hj2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(hj2Var.e[0]), hj2Var);
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // aw7
    public final void E0(Object obj) {
        zj0 zj0Var = (zj0) this.a;
        if (((Boolean) obj).booleanValue()) {
            if (zj0Var.S()) {
                zj0Var.X(zj0Var.q(R.string.fingerprint_not_recognized));
            }
            kk0 kk0Var = zj0Var.m0;
            if (kk0Var.l) {
                Executor executor = kk0Var.b;
                if (executor == null) {
                    executor = new xj0((byte) 1);
                }
                executor.execute(new qj0(zj0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            kk0 kk0Var2 = zj0Var.m0;
            sn7 sn7Var = kk0Var2.s;
            if (sn7Var == null) {
                sn7Var = new sn7();
                kk0Var2.s = sn7Var;
            }
            kk0.f(sn7Var, Boolean.FALSE);
        }
    }

    public final void F0(gk0 gk0Var, fk0 fk0Var) {
        dt4 dt4Var = (dt4) this.a;
        if (dt4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (dt4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        dt4 dt4Var2 = (dt4) this.a;
        zj0 zj0Var = (zj0) dt4Var2.D("androidx.biometric.BiometricFragment");
        if (zj0Var == null) {
            zj0Var = new zj0();
            he0 he0Var = new he0(dt4Var2);
            he0Var.f(0, zj0Var, "androidx.biometric.BiometricFragment");
            he0Var.e(true, true);
            dt4Var2.A(true);
            dt4Var2.E();
        }
        cs4 k = zj0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        zj0Var.m0.d = gk0Var;
        int a = ezd.a(gk0Var, fk0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && fk0Var == null) {
            zj0Var.m0.e = tme.a();
        } else {
            zj0Var.m0.e = fk0Var;
        }
        boolean R = zj0Var.R();
        kk0 kk0Var = zj0Var.m0;
        if (R) {
            kk0Var.i = zj0Var.q(R.string.confirm_device_credential_password);
        } else {
            kk0Var.i = null;
        }
        if (zj0Var.R() && new dk0(new ck0(k, (byte) 0)).a(es7.d4) != 0) {
            zj0Var.m0.l = true;
            zj0Var.T();
        } else if (zj0Var.m0.n) {
            zj0Var.l0.postDelayed(new yj0(zj0Var), 600L);
        } else {
            zj0Var.Y();
        }
    }

    @Override // fd2
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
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

    @Override // kb1
    public final boolean I(String str, db1 db1Var) {
        return false;
    }

    @Override // fd2
    public final ij8 J1() {
        return null;
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    public final sj L0(float f, float f2, int i, int i2) {
        sj b2;
        sj b3;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        pk0 pk0Var = (pk0) this.a;
        int min = Math.min(pk0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw or7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(pk0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw or7.a();
        }
        pk0 pk0Var2 = (pk0) this.a;
        tj tjVar = new tj(pk0Var2, max, max2, min, min2, f);
        int i4 = tjVar.e;
        int i5 = tjVar.c;
        int i6 = i4 + i5;
        int i7 = tjVar.f;
        int i8 = (i7 / 2) + tjVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !pk0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!pk0Var2.b(i11, i10)) {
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
                    if (tjVar.a(iArr) && (b3 = tjVar.b(i10, i11, iArr)) != null) {
                        return b3;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (tjVar.a(iArr) && (b2 = tjVar.b(i10, i6, iArr)) != null) {
                return b2;
            }
        }
        ArrayList arrayList = tjVar.b;
        if (arrayList.isEmpty()) {
            throw or7.a();
        }
        return (sj) arrayList.get(0);
    }

    @Override // fd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // fd2
    public final boolean M() {
        return false;
    }

    @Override // fd2
    public final String M0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int N() {
        return 0;
    }

    public final int O0(boolean z) {
        w22 w22Var = (w22) this.a;
        int i = w22Var.o() ? w22Var.C3 : w22Var.B3;
        if (i <= 0) {
            i = zg7.d1().getInt(w22Var.o() ? "kbd_height_land3" : "kbd_height", ol.M(200.0f));
        }
        int i2 = i + w22Var.T.e;
        if (z) {
            i2 += ol.M(200.0f);
        }
        int i3 = w22Var.h0;
        if (i3 <= 0) {
            return i2;
        }
        nw3 j0 = w22Var.j0();
        return Math.max(ol.M(100.0f), Math.min(i2, ((i3 - w22Var.T.c) - w22Var.N0()) - (j0 != null ? j0.getMeasuredHeight() : 0)));
    }

    @Override // fd2
    public final int P(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final hj2 R0() {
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
        w2f.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new hj2(iArr3, rze.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), rze.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), rze.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // fd2
    public final boolean R1(t87 t87Var) {
        return true;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    public final void S0() {
        ((ky0) this.a).n0 = false;
    }

    @Override // kb1
    public final String V() {
        return null;
    }

    public final void V0(lm1 lm1Var) {
        ((ky0) this.a).G0 = lm1Var;
    }

    @Override // fd2
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    public final void W0() {
        ((ky0) this.a).show();
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var) {
        return false;
    }

    @Override // tb6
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
        sfd sfdVar;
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
                sfdVar = this;
            } else {
                i12 = 0;
                sfdVar = this;
                i13 = abs;
            }
            if (i12 == ((pk0) sfdVar.a).b(i10, i11)) {
                if (i22 == 2) {
                    return yze.b(i20, i21, i5, i6);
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
            return yze.b(i19, i8, i5, i6);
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
        pk0 pk0Var = (pk0) this.a;
        float Y0 = Y0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = pk0Var.a;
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
            int i10 = pk0Var.b;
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

    @Override // l0a
    public final void c(int i, boolean z) {
        ip0 ip0Var = ((bp0) this.a).d;
        ip0Var.e0 = i;
        ip0Var.J0(true);
    }

    @Override // fd2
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

    @Override // fd2
    public final boolean g() {
        return true;
    }

    @Override // fd2
    public final void h() {
        a.t();
        boolean z = d21.a;
        a.q();
        k11.u(((ug1) this.a).n.getParentActivity(), d21.g);
    }

    @Override // tj4
    public final void i0(t87 t87Var) {
        nq2 nq2Var = (nq2) this.a;
        nq2Var.p1.presentFragment(z2a.L(nq2Var.a, t87Var));
        nq2Var.dismiss();
    }

    @Override // fd2
    public final boolean i1() {
        return false;
    }

    @Override // fd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // skc
    public final void invalidate() {
        ((ld2) ((cd2) this.a).b).invalidate();
    }

    @Override // fd2
    public final /* synthetic */ boolean j1(t87 t87Var) {
        return cq1.a(t87Var);
    }

    @Override // fd2
    public final boolean j2(ld2 ld2Var, t87 t87Var) {
        return false;
    }

    @Override // fp4
    public final Object k(gp4 gp4Var, wy2 wy2Var) {
        Object k = ((em4) this.a).k(new y93(gp4Var, (byte) 0), wy2Var);
        return k == sz2.a ? k : gfc.a;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final boolean k1(ld2 ld2Var, int i) {
        return false;
    }

    @Override // fd2
    public final asb l2() {
        return null;
    }

    @Override // dib
    public final boolean m(long j, int i, int i2, int i3, eib eibVar) {
        j91 j91Var = (j91) this.a;
        if (j91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= j91Var.b.getChildCount()) {
                    break;
                }
                View childAt = j91Var.b.getChildAt(i4);
                if (childAt instanceof g91) {
                    g91 g91Var = (g91) childAt;
                    if (g91Var.n != null) {
                        for (int i5 = 0; i5 < g91Var.n.size(); i5++) {
                            ArrayList arrayList = ((h91) g91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = g91Var.n.keyAt(i5);
                                j91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) g91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    eibVar.c = imageReceiver;
                                    ah0 ah0Var = j91Var.j0;
                                    if (ah0Var == null) {
                                        ah0Var = new ah0(this, (byte) 25);
                                        j91Var.j0 = ah0Var;
                                    }
                                    eibVar.e = ah0Var;
                                    eibVar.a = g91Var;
                                    eibVar.g = j91Var.fragmentView;
                                    eibVar.h = ol.M(36.0f);
                                    eibVar.i = j91Var.fragmentView.getBottom();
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

    @Override // tb6
    public final void m0(int i, int i2) {
        ((sc9) this.a).n(i, i2, null);
    }

    @Override // q22
    public final void n(p1 p1Var) {
        int i;
        i = ((e) ((e51) this.a)).currentAccount;
        es7.f(i).d(p1Var);
    }

    @Override // fj8
    public final void o(t87 t87Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.M0(true);
        }
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // tb6
    public final void q(int i, int i2) {
        ((sc9) this.a).j(i, i2);
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // fj8
    public final TextureView t() {
        return null;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        uga ugaVar = (uga) obj;
        u03 u03Var = ((s03) this.a).e;
        if (ugaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        p03 p03Var = u03.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{u03Var.h(), u03Var.m.h((e23) u03Var.e.b, null)});
    }

    @Override // fd2
    public final String u(long j) {
        return null;
    }

    @Override // fd2
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k11.u(ld2Var.getContext(), str);
    }

    @Override // kb1
    public final void w(String str) {
        u8 u8Var = (u8) this.a;
        u8Var.finishFragment(false);
        x54 x54Var = u8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) x54Var.b;
        u8 u8Var2 = (u8) x54Var.c;
        String str2 = LaunchActivity.C1;
        pd pdVar = new pd(3, null, launchActivity);
        pdVar.j0 = false;
        pdVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new py3(pdVar, u8Var2, (byte) 13));
    }

    @Override // fd2
    public final boolean w0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean w1() {
        return false;
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // tj4
    public final boolean x0() {
        return false;
    }

    @Override // oj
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
    public final void Q0() {
    }

    @Override // q22
    public final void R() {
    }

    @Override // q22
    public final void b0() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // fd2
    public final void d2() {
    }

    @Override // l0a
    public final void e() {
    }

    @Override // tj4
    public final void i() {
    }

    @Override // fd2
    public final void k2() {
    }

    @Override // kb1
    public final void onDismiss() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // fd2
    public final void z1() {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void C0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void I1(ld2 ld2Var) {
    }

    @Override // fj8
    public final void J(t87 t87Var) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Q(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(t87 t87Var) {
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

    @Override // l0a
    public final void a(float f) {
    }

    @Override // fd2
    public final void d0(t87 t87Var) {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // fd2
    public final void e2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // fd2
    public final void h1(ld2 ld2Var) {
    }

    @Override // dib
    public final void j(boolean z) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // fd2
    public final void m2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void n1(q87 q87Var) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // kb1
    public final void v0(hm7 hm7Var) {
    }

    @Override // fd2
    public final void v1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void A0(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void K1(String str, String str2) {
    }

    @Override // fd2
    public final void M1(ld2 ld2Var, r88 r88Var) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void l1(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void q1(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void u0(ld2 ld2Var, long j) {
    }

    @Override // fd2
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fd2
    public final void a2(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void f1(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // tj4
    public final void s(t87 t87Var, View view, int i) {
    }

    @Override // fd2
    public final void v(ld2 ld2Var, float f, float f2) {
    }

    public /* synthetic */ sfd(Object obj) {
        this.a = obj;
    }

    public sfd(LaunchActivity launchActivity, Executor executor, wzd wzdVar) {
        if (launchActivity == null) {
            of6.i("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            dt4 u = launchActivity.u();
            kk0 kk0Var = (kk0) new yc9(launchActivity).m(kk0.class);
            this.a = u;
            kk0Var.b = executor;
            kk0Var.c = wzdVar;
            return;
        }
        of6.i("Executor must not be null.");
        throw null;
    }

    public sfd(Context context, stb stbVar) {
        ky0 ky0Var = new ky0(1, stbVar, context, false);
        this.a = ky0Var;
        ky0Var.F();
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
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // fd2
    public final void t1(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}

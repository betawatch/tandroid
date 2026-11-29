// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jcd implements mb1, t96, ax2, lg8, ht7, tx9, m22, hfb, ld1, vc2, hk, w37, v94, jy9, h53, qc6, d0a {
    public static jcd c;
    public static final yv4 d;
    public static final smf e;
    public final /* synthetic */ byte a;
    public final Object b;

    static {
        byte b = 1;
        d = new yv4(b);
        e = new smf(b);
    }

    public jcd(byte b) {
        cof cofVar;
        e67 e67Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    cofVar = (cof) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    cofVar = e;
                }
                znf znfVar = new znf(smf.b, cofVar);
                Charset charset = dnf.a;
                this.b = znfVar;
                break;
            case 7:
                this.b = new AtomicInteger(0);
                break;
            case 9:
                this.b = new CopyOnWriteArrayList();
                break;
            case 25:
                this.b = new e29(dw4.l, (byte) 3);
                break;
            default:
                dz8 dz8Var = dz8.c;
                try {
                    e67Var = (e67) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    e67Var = d;
                }
                e67[] e67VarArr = {yv4.b, e67Var};
                dm6 dm6Var = new dm6();
                dm6Var.a = e67VarArr;
                Charset charset2 = kt5.a;
                this.b = dm6Var;
                break;
        }
    }

    public static synchronized jcd D1(Context context) {
        jcd jcdVar;
        synchronized (jcd.class) {
            jcdVar = c;
            if (jcdVar == null) {
                jcdVar = new jcd(context);
                c = jcdVar;
            }
        }
        return jcdVar;
    }

    public static synchronized jcd x1(Context context) {
        jcd D1;
        synchronized (jcd.class) {
            D1 = D1(context.getApplicationContext());
        }
        return D1;
    }

    @Override // vc2
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        ((w92) this.b).j0(f);
    }

    public final synchronized void B1() {
        x7b x7bVar = (x7b) this.b;
        ReentrantLock reentrantLock = x7bVar.a;
        reentrantLock.lock();
        try {
            x7bVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // mb1
    public final boolean C(String str, fb1 fb1Var) {
        return false;
    }

    @Override // jy9
    public final boolean C1(int i) {
        return true;
    }

    @Override // hfb
    public final void D(long j, int i, g88 g88Var) {
        m91 m91Var = (m91) this.b;
        if (m91Var.b == null) {
            g88Var.run();
        }
        m91Var.b.post(g88Var);
    }

    @Override // jy9
    public final zj6 D0() {
        return null;
    }

    @Override // vc2
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // vc2
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // t96
    public final void I(int i, int i2) {
        ((aa9) this.b).p(i, i2);
    }

    @Override // m22
    public final boolean J() {
        return false;
    }

    @Override // vc2
    public final og8 J1() {
        return null;
    }

    @Override // vc2
    public final boolean K() {
        return false;
    }

    @Override // vc2
    public final boolean L1(long j) {
        return false;
    }

    @Override // vc2
    public final boolean M() {
        return false;
    }

    @Override // vc2
    public final String M0(bd2 bd2Var) {
        return null;
    }

    @Override // vc2
    public final int N() {
        return 0;
    }

    @Override // m22
    public final boolean O0() {
        return false;
    }

    @Override // vc2
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override // vc2
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // lg8
    public final TextureView R() {
        return null;
    }

    @Override // t96
    public final void R0(int i, int i2) {
        ((aa9) this.b).n(i, i2, null);
    }

    @Override // vc2
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override // vc2
    public final iw1 S() {
        return null;
    }

    @Override // d0a
    public final void V(xg3 xg3Var) {
        ((bl3) this.b).c5(xg3Var);
    }

    @Override // tx9
    public final boolean V0(int i, View view) {
        byte b = this.a;
        return false;
    }

    @Override // vc2
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        return false;
    }

    @Override // w37
    public final void W0(int i, int i2, CharSequence charSequence, boolean z) {
        o22 o22Var = (o22) this.b;
        if (o22Var.V0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o22Var.V0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                uw3.l(spannableStringBuilder, o22Var.V0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            o22Var.V0().setText(spannableStringBuilder);
            o22Var.V0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override // vc2
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override // v94
    public final void X(float f, int i) {
        w92 w92Var = (w92) this.b;
        w92Var.c.setLayerType(0, null);
        if (f == 0.0f && !w92Var.P) {
            w92Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                w92Var.F.setFocusableInTouchMode(false);
            }
        }
        op7.e().k(op7.k1, 512);
    }

    @Override // vc2
    public final boolean Z() {
        return false;
    }

    @Override // tx9
    public final void a(float f) {
        switch (this.a) {
            case 12:
                break;
            default:
                kh3 kh3Var = (kh3) this.b;
                jh3[] jh3VarArr = kh3Var.f;
                if (f != 1.0f || jh3VarArr[1].getVisibility() == 0) {
                    if (kh3Var.r) {
                        jh3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                        jh3VarArr[1].setTranslationX(jh3VarArr[0].getMeasuredWidth() - (f * jh3VarArr[0].getMeasuredWidth()));
                    } else {
                        jh3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                        jh3VarArr[1].setTranslationX((f * jh3VarArr[0].getMeasuredWidth()) - jh3VarArr[0].getMeasuredWidth());
                    }
                    if (f == 1.0f) {
                        jh3 jh3Var = jh3VarArr[0];
                        jh3VarArr[0] = jh3VarArr[1];
                        jh3VarArr[1] = jh3Var;
                        jh3Var.setVisibility(8);
                        break;
                    }
                }
                break;
        }
    }

    @Override // vc2
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    @Override // jy9
    public final zj6 a1() {
        return null;
    }

    @Override // vc2
    public final boolean b() {
        return false;
    }

    @Override // tx9
    public final void c(int i, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                lp0 lp0Var = ((ep0) obj).d;
                lp0Var.e0 = i;
                lp0Var.J0(true);
                break;
            default:
                kh3 kh3Var = (kh3) obj;
                jh3[] jh3VarArr = kh3Var.f;
                if (jh3VarArr[0].f != i) {
                    kh3Var.x = i == kh3Var.e.getFirstTabId();
                    jh3 jh3Var = jh3VarArr[1];
                    jh3Var.f = i;
                    jh3Var.setVisibility(0);
                    kh3Var.r0(true);
                    kh3Var.r = z;
                    break;
                }
                break;
        }
    }

    @Override // vc2
    public final boolean c0() {
        return false;
    }

    @Override // m22
    public final void c1(vr0 vr0Var) {
        int i;
        i = ((e) ((g51) this.b)).currentAccount;
        op7.f(i).d(vr0Var);
    }

    @Override // ht7
    public final void d1(Object obj) {
        bk0 bk0Var = (bk0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (bk0Var.S()) {
                bk0Var.X(bk0Var.q(R.string.fingerprint_not_recognized));
            }
            mk0 mk0Var = bk0Var.m0;
            if (mk0Var.l) {
                Executor executor = mk0Var.b;
                if (executor == null) {
                    executor = new zj0((byte) 1);
                }
                executor.execute(new sj0(bk0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            mk0 mk0Var2 = bk0Var.m0;
            vl7 vl7Var = mk0Var2.s;
            if (vl7Var == null) {
                vl7Var = new vl7();
                mk0Var2.s = vl7Var;
            }
            mk0.f(vl7Var, Boolean.FALSE);
        }
    }

    @Override // tx9
    public final void e() {
        byte b = this.a;
    }

    @Override // mb1
    public final String e0() {
        return null;
    }

    @Override // t96
    public final void f(int i, int i2) {
        ((aa9) this.b).j(i, i2);
    }

    @Override // d0a
    public final void finish() {
        Point point = hm.q;
        if (point.x > point.y) {
            ((bl3) this.b).finishPreviewFragment();
        }
    }

    @Override // qc6
    public final void g() {
        q73 q73Var = (q73) this.b;
        q73Var.F.g();
        IOException iOException = q73Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // vc2
    public final boolean h() {
        return true;
    }

    @Override // vc2
    public final void i() {
        a.t();
        boolean z = f21.a;
        a.q();
        m11.u(((tg1) this.b).n.getParentActivity(), f21.g);
    }

    @Override // vc2
    public final boolean i1() {
        return false;
    }

    @Override // vc2
    public final boolean i2(int i) {
        return false;
    }

    @Override // vc2
    public final /* synthetic */ boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override // vc2
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        return false;
    }

    @Override // vc2
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override // vc2
    public final boolean k1(bd2 bd2Var, int i) {
        return false;
    }

    @Override // hfb
    public final boolean l(long j, int i, int i2, int i3, ifb ifbVar) {
        m91 m91Var = (m91) this.b;
        if (m91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= m91Var.b.getChildCount()) {
                    break;
                }
                View childAt = m91Var.b.getChildAt(i4);
                if (childAt instanceof j91) {
                    j91 j91Var = (j91) childAt;
                    if (j91Var.n != null) {
                        for (int i5 = 0; i5 < j91Var.n.size(); i5++) {
                            ArrayList arrayList = ((k91) j91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = j91Var.n.keyAt(i5);
                                m91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) j91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    ifbVar.c = imageReceiver;
                                    zg0 zg0Var = m91Var.j0;
                                    if (zg0Var == null) {
                                        zg0Var = new zg0(this, (byte) 26);
                                        m91Var.j0 = zg0Var;
                                    }
                                    ifbVar.e = zg0Var;
                                    ifbVar.a = j91Var;
                                    ifbVar.g = m91Var.fragmentView;
                                    ifbVar.h = hm.L(36.0f);
                                    ifbVar.i = m91Var.fragmentView.getBottom();
                                    ifbVar.b = null;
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

    @Override // vc2
    public final dpb l2() {
        return null;
    }

    public final void m1() {
        ((my0) this.b).p0 = false;
    }

    @Override // lg8
    public final void n(s67 s67Var) {
        m mVar = ((o) this.b).v0[0];
        if (mVar != null) {
            mVar.b.K0(true);
        }
    }

    public final void o(ik0 ik0Var, hk0 hk0Var) {
        Object obj = this.b;
        nr4 nr4Var = (nr4) obj;
        if (nr4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (nr4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        nr4 nr4Var2 = (nr4) obj;
        bk0 bk0Var = (bk0) nr4Var2.D("androidx.biometric.BiometricFragment");
        if (bk0Var == null) {
            bk0Var = new bk0();
            ke0 ke0Var = new ke0(nr4Var2);
            ke0Var.f(0, bk0Var, "androidx.biometric.BiometricFragment");
            ke0Var.e(true, true);
            nr4Var2.A(true);
            nr4Var2.E();
        }
        mq4 k = bk0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        bk0Var.m0.d = ik0Var;
        int a = xud.a(ik0Var, hk0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && hk0Var == null) {
            bk0Var.m0.e = cje.a();
        } else {
            bk0Var.m0.e = hk0Var;
        }
        boolean R = bk0Var.R();
        mk0 mk0Var = bk0Var.m0;
        if (R) {
            mk0Var.i = bk0Var.q(R.string.confirm_device_credential_password);
        } else {
            mk0Var.i = null;
        }
        if (bk0Var.R() && new fk0(new ek0(k, (byte) 0)).a(op7.d4) != 0) {
            bk0Var.m0.l = true;
            bk0Var.T();
        } else if (bk0Var.m0.n) {
            bk0Var.l0.postDelayed(new ak0(bk0Var), 600L);
        } else {
            bk0Var.Y();
        }
    }

    @Override // vc2
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    public final void o1(km1 km1Var) {
        ((my0) this.b).I0 = km1Var;
    }

    @Override // jy9
    public final void p(int i) {
        hm.c3(new rd2(this, (byte) 5));
    }

    @Override // w37
    public final Paint.FontMetricsInt p0() {
        return ((o22) this.b).B2.getEditText().getPaint().getFontMetricsInt();
    }

    public final void p1() {
        ((my0) this.b).show();
    }

    @Override // d0a
    public final void r(float f) {
        Point point = hm.q;
        if (point.x > point.y) {
            ((bl3) this.b).movePreviewFragment(f);
        }
    }

    @Override // mb1
    public final void s(String str) {
        u8 u8Var = (u8) this.b;
        u8Var.finishFragment(false);
        z44 z44Var = u8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) z44Var.b;
        u8 u8Var2 = (u8) z44Var.c;
        String str2 = LaunchActivity.C1;
        ie ieVar = new ie(3, null, launchActivity);
        ieVar.j0 = false;
        ieVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new sx3(ieVar, u8Var2, (byte) 13));
    }

    @Override // vc2
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void s1(int i, Object obj, yw9 yw9Var) {
        em2 em2Var = (em2) this.b;
        em2Var.A(i, 3);
        yw9Var.g((p3) obj, em2Var.a);
        em2Var.A(i, 4);
    }

    @Override // vc2
    public final String t(long j) {
        return null;
    }

    @Override // h53
    public final void t0() {
        ((s43) this.b).d.invalidate();
    }

    @Override // vc2
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw op4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final db3 w(bj4 bj4Var) {
        ti7 ti7Var;
        w54 w54Var;
        int i;
        int f;
        int f2;
        zgc D = bj4Var.D();
        w54 w54Var2 = bj4Var.C().a;
        pp4 C = bj4Var.C();
        zgc D2 = bj4Var.D();
        int i2 = um8.G(8)[C.b];
        rk0 rk0Var = (rk0) bj4Var.b;
        int i3 = rk0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (ht2.a(i2, i5, i6)) {
                    rk0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = D2.a << 2;
        int i9 = i8 + 17;
        int i10 = D2.d;
        rk0 rk0Var2 = new rk0(i9, i9);
        rk0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        rk0Var2.d(i11, 0, 8, 9);
        rk0Var2.d(0, i11, 9, 8);
        int[] iArr = D2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    rk0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        rk0Var2.d(6, 9, 1, i8);
        rk0Var2.d(9, 6, i8, 1);
        if (D2.a > 6) {
            int i19 = i8 + 6;
            rk0Var2.d(i19, 0, 3, 6);
            rk0Var2.d(0, i19, 6, 3);
        }
        byte[] bArr = new byte[i10];
        int i20 = i3 - 1;
        int i21 = i20;
        boolean z = true;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (i21 > 0) {
            if (i21 == i17) {
                i21--;
            }
            int i25 = 0;
            while (i25 < i3) {
                int i26 = z ? i20 - i25 : i25;
                int i27 = i18;
                int i28 = 0;
                for (int i29 = i16; i28 < i29; i29 = 2) {
                    int i30 = i21 - i28;
                    if (!rk0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (rk0Var.b(i30, i26)) {
                            i24 |= 1;
                        }
                        if (i23 == 8) {
                            bArr[i22] = (byte) i24;
                            i22++;
                            i23 = 0;
                            i24 = 0;
                        }
                    }
                    i28++;
                }
                i25++;
                i18 = i27;
                i16 = 2;
            }
            z = !z;
            i21 -= 2;
            i16 = 2;
            i17 = 6;
        }
        int i31 = i18;
        if (i22 != i10) {
            throw op4.a();
        }
        if (i10 != D.d) {
            vr8.c();
            return null;
        }
        nnd nndVar = D.c[w54Var2.ordinal()];
        ygc[] ygcVarArr = (ygc[]) nndVar.b;
        byte b = nndVar.a;
        int i32 = 0;
        for (ygc ygcVar : ygcVarArr) {
            i32 += ygcVar.a;
        }
        nnd[] nndVarArr = new nnd[i32];
        int i33 = 0;
        for (ygc ygcVar2 : ygcVarArr) {
            int i34 = 0;
            while (i34 < ygcVar2.a) {
                byte b2 = ygcVar2.b;
                nndVarArr[i33] = new nnd(b2, new byte[b + b2]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) nndVarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) nndVarArr[i35].b).length != length2) {
            i35--;
        }
        int i36 = i35 + 1;
        int i37 = length2 - b;
        int i38 = 0;
        int i39 = 0;
        while (i38 < i37) {
            int i40 = i39;
            int i41 = 0;
            while (i41 < i33) {
                ((byte[]) nndVarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) nndVarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) nndVarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) nndVarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += nndVarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            nnd nndVar2 = nndVarArr[i48];
            byte[] bArr3 = (byte[]) nndVar2.b;
            byte b3 = nndVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int n2 = ((e29) this.b).n2(iArr2, bArr3.length - b3);
                for (int i51 = 0; i51 < b3; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += n2;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b3) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (db9 unused) {
                ci2 ci2Var = ci2.c;
                if (q79.a) {
                    throw new ci2();
                }
                throw ci2.c;
            }
        }
        sk0 sk0Var = new sk0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        jl1 jl1Var = null;
        while (true) {
            try {
                int d2 = sk0Var.d();
                ti7 ti7Var2 = ti7.c;
                if (d2 < 4 || (f2 = sk0Var.f(4)) == 0) {
                    ti7Var = ti7Var2;
                } else if (f2 == 1) {
                    ti7Var = ti7.d;
                } else if (f2 == 2) {
                    ti7Var = ti7.e;
                } else if (f2 == 3) {
                    ti7Var = ti7.f;
                } else if (f2 == 4) {
                    ti7Var = ti7.h;
                } else if (f2 == 5) {
                    ti7Var = ti7.s;
                } else if (f2 == 7) {
                    ti7Var = ti7.n;
                } else if (f2 == 8) {
                    ti7Var = ti7.r;
                } else if (f2 == 9) {
                    ti7Var = ti7.w;
                } else {
                    if (f2 != 13) {
                        throw new IllegalArgumentException();
                    }
                    ti7Var = ti7.x;
                }
                int ordinal = ti7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        w54Var = w54Var2;
                        i = 1;
                        if (sk0Var.d() < 16) {
                            throw op4.a();
                        }
                        i54 = sk0Var.f(8);
                        i55 = sk0Var.f(8);
                    } else if (ordinal == 5) {
                        w54Var = w54Var2;
                        i = 1;
                        int f3 = sk0Var.f(8);
                        if ((f3 & 128) == 0) {
                            f = f3 & op7.K1;
                        } else if ((f3 & op7.V2) == 128) {
                            f = ((f3 & 63) << 8) | sk0Var.f(8);
                        } else {
                            if ((f3 & op7.A3) != 192) {
                                throw op4.a();
                            }
                            f = ((f3 & 31) << 16) | sk0Var.f(16);
                        }
                        HashMap hashMap = jl1.c;
                        if (f < 0 || f >= 900) {
                            break;
                        }
                        jl1Var = (jl1) jl1.c.get(Integer.valueOf(f));
                        if (jl1Var == null) {
                            throw op4.a();
                        }
                    } else if (ordinal == 7) {
                        w54Var = w54Var2;
                        i = 1;
                        z3 = true;
                        z2 = true;
                    } else if (ordinal == 8) {
                        w54Var = w54Var2;
                        i = 1;
                        z3 = true;
                        z4 = true;
                    } else if (ordinal != 9) {
                        int f4 = sk0Var.f(ti7Var.a(D));
                        int ordinal2 = ti7Var.ordinal();
                        w54Var = w54Var2;
                        if (ordinal2 == 1) {
                            bp7.e(sk0Var, sb, f4);
                        } else if (ordinal2 == 2) {
                            bp7.a(sk0Var, sb, f4, z3);
                        } else if (ordinal2 == 4) {
                            bp7.b(sk0Var, sb, f4, jl1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw op4.a();
                            }
                            bp7.d(sk0Var, sb, f4);
                        }
                    } else {
                        w54Var = w54Var2;
                        int f5 = sk0Var.f(4);
                        int f6 = sk0Var.f(ti7Var.a(D));
                        i = 1;
                        if (f5 == 1) {
                            bp7.c(sk0Var, sb, f6);
                        }
                    }
                    if (ti7Var != ti7Var2) {
                        db3 db3Var = new db3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, w54Var.toString(), i54, i55, jl1Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        db3Var.d = Integer.valueOf(i47);
                        return db3Var;
                    }
                    w54Var2 = w54Var;
                } else {
                    w54Var = w54Var2;
                }
                i = 1;
                if (ti7Var != ti7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw op4.a();
            }
        }
    }

    @Override // vc2
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean w1() {
        return false;
    }

    @Override // t96
    public final void x0(int i, int i2) {
        ((aa9) this.b).q(i, i2);
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        ((ex1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // vc2
    public final boolean y0(long j) {
        return false;
    }

    private final void g1() {
    }

    private final void i0() {
    }

    @Override // vc2
    public final void Q0() {
    }

    @Override // h53
    public final void Y0() {
    }

    @Override // vc2
    public final void d() {
    }

    @Override // vc2
    public final void d2() {
    }

    @Override // m22
    public final void f0() {
    }

    @Override // vc2
    public final void k2() {
    }

    @Override // m22
    public final void m0() {
    }

    @Override // mb1
    public final void onDismiss() {
    }

    @Override // vc2
    public final void q() {
    }

    @Override // vc2
    public final void r0() {
    }

    @Override // vc2
    public final void z1() {
    }

    private final void x(float f) {
    }

    @Override // vc2
    public final void A(bd2 bd2Var) {
    }

    @Override // vc2
    public final void C0(bd2 bd2Var) {
    }

    @Override // m22
    public final void E0(TLRPC.User user) {
    }

    @Override // h53
    public final void F0(boolean z) {
    }

    @Override // vc2
    public final void G(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void I1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void J0(bd2 bd2Var) {
    }

    @Override // mb1
    public final void L0(jk7 jk7Var) {
    }

    @Override // vc2
    public final void N0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void O(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Q(bd2 bd2Var) {
    }

    @Override // h53
    public final void S0(boolean z) {
    }

    @Override // vc2
    public final void T(s67 s67Var) {
    }

    @Override // vc2
    public final void T0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void X0(bd2 bd2Var) {
    }

    @Override // jy9
    public final void X1(ArrayList arrayList) {
    }

    @Override // vc2
    public final void Y(int i) {
    }

    @Override // vc2
    public final void Z0(bd2 bd2Var) {
    }

    @Override // lg8
    public final void b0(s67 s67Var) {
    }

    @Override // vc2
    public final void d0(s67 s67Var) {
    }

    @Override // w37
    public final void e1(String str) {
    }

    @Override // vc2
    public final void e2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void g0(String str) {
    }

    @Override // vc2
    public final void h1(bd2 bd2Var) {
    }

    @Override // hfb
    public final void j(boolean z) {
    }

    @Override // vc2
    public final void j0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void k(bd2 bd2Var) {
    }

    @Override // vc2
    public final void m2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void n1(p67 p67Var) {
    }

    @Override // m22
    public final void v0(Object obj) {
    }

    @Override // vc2
    public final void v1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void K1(String str, String str2) {
    }

    @Override // vc2
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override // vc2
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // vc2
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // vc2
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void q1(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override // vc2
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    @Override // w37
    public final void B0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // vc2
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // vc2
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override // vc2
    public final void K0(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // vc2
    public final void a2(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void f1(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override // vc2
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void u(bd2 bd2Var, float f, float f2) {
    }

    @Override // w37
    public final void v(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public jcd(Context context) {
        String e2;
        this.a = (byte) 0;
        x7b a = x7b.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(x7b.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public jcd(em2 em2Var) {
        this.a = (byte) 22;
        Charset charset = kt5.a;
        this.b = em2Var;
        em2Var.a = this;
    }

    public /* synthetic */ jcd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public jcd(LaunchActivity launchActivity, Executor executor, fwd fwdVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            no5.i("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            nr4 u = launchActivity.u();
            mk0 mk0Var = (mk0) new et8(launchActivity).j(mk0.class);
            this.b = u;
            mk0Var.b = executor;
            mk0Var.c = fwdVar;
            return;
        }
        no5.i("Executor must not be null.");
        throw null;
    }

    public jcd(Context context, wqb wqbVar) {
        this.a = (byte) 13;
        my0 my0Var = new my0(1, wqbVar, context, false);
        this.b = my0Var;
        my0Var.J();
    }

    @Override // vc2
    public final void W(bd2 bd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // vc2
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // vc2
    public final void q0(bd2 bd2Var, float f, float f2, boolean z) {
    }

    @Override // vc2
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // vc2
    public final void H(bd2 bd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // vc2
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // vc2
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // vc2
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // m22
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // vc2
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // m22
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}

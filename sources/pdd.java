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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pdd implements ma1, ba6, fw2, kh8, fu7, sy9, q12, fgb, mc1, zb2, hj, e47, d94, iz9, l43, zc6, c1a {
    public static pdd c;
    public static final yv4 d;
    public static final ynf e;
    public final /* synthetic */ byte a;
    public final Object b;

    static {
        byte b = 1;
        d = new yv4(b);
        e = new ynf(b);
    }

    public pdd(byte b) {
        ipf ipfVar;
        m67 m67Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    ipfVar = (ipf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    ipfVar = e;
                }
                fpf fpfVar = new fpf(ynf.b, ipfVar);
                Charset charset = jof.a;
                this.b = fpfVar;
                break;
            case 7:
                this.b = new AtomicInteger(0);
                break;
            case 9:
                this.b = new CopyOnWriteArrayList();
                break;
            case 25:
                this.b = new d39(dw4.l, (byte) 3);
                break;
            default:
                d09 d09Var = d09.c;
                try {
                    m67Var = (m67) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    m67Var = d;
                }
                m67[] m67VarArr = {yv4.b, m67Var};
                mm6 mm6Var = new mm6();
                mm6Var.a = m67VarArr;
                Charset charset2 = st5.a;
                this.b = mm6Var;
                break;
        }
    }

    public static synchronized pdd D1(Context context) {
        pdd pddVar;
        synchronized (pdd.class) {
            pddVar = c;
            if (pddVar == null) {
                pddVar = new pdd(context);
                c = pddVar;
            }
        }
        return pddVar;
    }

    public static synchronized pdd x1(Context context) {
        pdd D1;
        synchronized (pdd.class) {
            D1 = D1(context.getApplicationContext());
        }
        return D1;
    }

    @Override // zb2
    public final boolean A1(hm hmVar) {
        return false;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        ((a92) this.b).i0(f);
    }

    public final synchronized void B1() {
        x8b x8bVar = (x8b) this.b;
        ReentrantLock reentrantLock = x8bVar.a;
        reentrantLock.lock();
        try {
            x8bVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ma1
    public final boolean C(String str, fa1 fa1Var) {
        return false;
    }

    @Override // iz9
    public final boolean C1(int i) {
        return true;
    }

    @Override // fgb
    public final void D(long j, int i, c98 c98Var) {
        l81 l81Var = (l81) this.b;
        if (l81Var.b == null) {
            c98Var.run();
        }
        l81Var.b.post(c98Var);
    }

    @Override // iz9
    public final ik6 D0() {
        return null;
    }

    @Override // zb2
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // zb2
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // ba6
    public final void I(int i, int i2) {
        ((xa9) this.b).p(i, i2);
    }

    @Override // q12
    public final boolean J() {
        return false;
    }

    @Override // zb2
    public final nh8 J1() {
        return null;
    }

    @Override // zb2
    public final boolean K() {
        return false;
    }

    @Override // zb2
    public final boolean L1(long j) {
        return false;
    }

    @Override // zb2
    public final boolean M() {
        return false;
    }

    @Override // zb2
    public final String M0(fc2 fc2Var) {
        return null;
    }

    @Override // zb2
    public final int N() {
        return 0;
    }

    @Override // q12
    public final boolean O0() {
        return false;
    }

    @Override // zb2
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override // zb2
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // kh8
    public final TextureView R() {
        return null;
    }

    @Override // ba6
    public final void R0(int i, int i2) {
        ((xa9) this.b).n(i, i2, null);
    }

    @Override // zb2
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override // zb2
    public final lv1 S() {
        return null;
    }

    @Override // sy9
    public final boolean T0(int i, View view) {
        byte b = this.a;
        return false;
    }

    @Override // c1a
    public final void V(ag3 ag3Var) {
        ((gk3) this.b).b5(ag3Var);
    }

    @Override // zb2
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        return false;
    }

    @Override // e47
    public final void W0(int i, int i2, CharSequence charSequence, boolean z) {
        s12 s12Var = (s12) this.b;
        if (s12Var.V0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s12Var.V0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                bw3.l(spannableStringBuilder, s12Var.V0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            s12Var.V0().setText(spannableStringBuilder);
            s12Var.V0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override // zb2
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    @Override // d94
    public final void X(float f, int i) {
        a92 a92Var = (a92) this.b;
        a92Var.c.setLayerType(0, null);
        if (f == 0.0f && !a92Var.P) {
            a92Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                a92Var.F.setFocusableInTouchMode(false);
            }
        }
        lq7.e().k(lq7.k1, 512);
    }

    @Override // zb2
    public final boolean Z() {
        return false;
    }

    @Override // iz9
    public final ik6 Z0() {
        return null;
    }

    @Override // sy9
    public final void a(float f) {
        switch (this.a) {
            case 12:
                break;
            default:
                ng3 ng3Var = (ng3) this.b;
                mg3[] mg3VarArr = ng3Var.f;
                if (f != 1.0f || mg3VarArr[1].getVisibility() == 0) {
                    if (ng3Var.r) {
                        mg3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                        mg3VarArr[1].setTranslationX(mg3VarArr[0].getMeasuredWidth() - (f * mg3VarArr[0].getMeasuredWidth()));
                    } else {
                        mg3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                        mg3VarArr[1].setTranslationX((f * mg3VarArr[0].getMeasuredWidth()) - mg3VarArr[0].getMeasuredWidth());
                    }
                    if (f == 1.0f) {
                        mg3 mg3Var = mg3VarArr[0];
                        mg3VarArr[0] = mg3VarArr[1];
                        mg3VarArr[1] = mg3Var;
                        mg3Var.setVisibility(8);
                        break;
                    }
                }
                break;
        }
    }

    @Override // zb2
    public final CharacterStyle a0(fc2 fc2Var) {
        return null;
    }

    @Override // zb2
    public final boolean b() {
        return false;
    }

    @Override // q12
    public final void b1(vq0 vq0Var) {
        int i;
        i = ((e) ((h41) this.b)).currentAccount;
        lq7.f(i).d(vq0Var);
    }

    @Override // sy9
    public final void c(int i, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                lo0 lo0Var = ((eo0) obj).d;
                lo0Var.e0 = i;
                lo0Var.I0(true);
                break;
            default:
                ng3 ng3Var = (ng3) obj;
                mg3[] mg3VarArr = ng3Var.f;
                if (mg3VarArr[0].f != i) {
                    ng3Var.x = i == ng3Var.e.getFirstTabId();
                    mg3 mg3Var = mg3VarArr[1];
                    mg3Var.f = i;
                    mg3Var.setVisibility(0);
                    ng3Var.q0(true);
                    ng3Var.r = z;
                    break;
                }
                break;
        }
    }

    @Override // zb2
    public final boolean c0() {
        return false;
    }

    @Override // fu7
    public final void d1(Object obj) {
        bj0 bj0Var = (bj0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (bj0Var.S()) {
                bj0Var.X(bj0Var.q(R.string.fingerprint_not_recognized));
            }
            mj0 mj0Var = bj0Var.m0;
            if (mj0Var.l) {
                Executor executor = mj0Var.b;
                if (executor == null) {
                    executor = new zi0((byte) 1);
                }
                executor.execute(new si0(bj0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            mj0 mj0Var2 = bj0Var.m0;
            cm7 cm7Var = mj0Var2.s;
            if (cm7Var == null) {
                cm7Var = new cm7();
                mj0Var2.s = cm7Var;
            }
            mj0.f(cm7Var, Boolean.FALSE);
        }
    }

    @Override // sy9
    public final void e() {
        byte b = this.a;
    }

    @Override // ma1
    public final String e0() {
        return null;
    }

    @Override // ba6
    public final void f(int i, int i2) {
        ((xa9) this.b).j(i, i2);
    }

    @Override // c1a
    public final void finish() {
        Point point = hl.q;
        if (point.x > point.y) {
            ((gk3) this.b).finishPreviewFragment();
        }
    }

    @Override // zc6
    public final void g() {
        u63 u63Var = (u63) this.b;
        u63Var.F.g();
        IOException iOException = u63Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // zb2
    public final boolean h() {
        return true;
    }

    @Override // zb2
    public final void i() {
        a.t();
        boolean z = g11.a;
        a.q();
        n01.u(((vf1) this.b).n.getParentActivity(), g11.g);
    }

    @Override // zb2
    public final boolean i1() {
        return false;
    }

    @Override // zb2
    public final boolean i2(int i) {
        return false;
    }

    @Override // zb2
    public final /* synthetic */ boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override // zb2
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        return false;
    }

    @Override // zb2
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override // zb2
    public final boolean k1(fc2 fc2Var, int i) {
        return false;
    }

    @Override // fgb
    public final boolean l(long j, int i, int i2, int i3, ggb ggbVar) {
        l81 l81Var = (l81) this.b;
        if (l81Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= l81Var.b.getChildCount()) {
                    break;
                }
                View childAt = l81Var.b.getChildAt(i4);
                if (childAt instanceof i81) {
                    i81 i81Var = (i81) childAt;
                    if (i81Var.n != null) {
                        for (int i5 = 0; i5 < i81Var.n.size(); i5++) {
                            ArrayList arrayList = ((j81) i81Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = i81Var.n.keyAt(i5);
                                l81Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) i81Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    ggbVar.c = imageReceiver;
                                    tg0 tg0Var = l81Var.j0;
                                    if (tg0Var == null) {
                                        tg0Var = new tg0(this, (byte) 24);
                                        l81Var.j0 = tg0Var;
                                    }
                                    ggbVar.e = tg0Var;
                                    ggbVar.a = i81Var;
                                    ggbVar.g = l81Var.fragmentView;
                                    ggbVar.h = hl.M(36.0f);
                                    ggbVar.i = l81Var.fragmentView.getBottom();
                                    ggbVar.b = null;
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

    @Override // zb2
    public final zpb l2() {
        return null;
    }

    public final void m1() {
        ((nx0) this.b).p0 = false;
    }

    @Override // kh8
    public final void n(a77 a77Var) {
        m mVar = ((o) this.b).v0[0];
        if (mVar != null) {
            mVar.b.L0(true);
        }
    }

    public final void o(ij0 ij0Var, hj0 hj0Var) {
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
        bj0 bj0Var = (bj0) nr4Var2.D("androidx.biometric.BiometricFragment");
        if (bj0Var == null) {
            bj0Var = new bj0();
            kd0 kd0Var = new kd0(nr4Var2);
            kd0Var.f(0, bj0Var, "androidx.biometric.BiometricFragment");
            kd0Var.e(true, true);
            nr4Var2.A(true);
            nr4Var2.E();
        }
        mq4 k = bj0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        bj0Var.m0.d = ij0Var;
        int a = axd.a(ij0Var, hj0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && hj0Var == null) {
            bj0Var.m0.e = nke.a();
        } else {
            bj0Var.m0.e = hj0Var;
        }
        boolean R = bj0Var.R();
        mj0 mj0Var = bj0Var.m0;
        if (R) {
            mj0Var.i = bj0Var.q(R.string.confirm_device_credential_password);
        } else {
            mj0Var.i = null;
        }
        if (bj0Var.R() && new fj0(new ej0(k, (byte) 0)).a(lq7.d4) != 0) {
            bj0Var.m0.l = true;
            bj0Var.T();
        } else if (bj0Var.m0.n) {
            bj0Var.l0.postDelayed(new aj0(bj0Var), 600L);
        } else {
            bj0Var.Y();
        }
    }

    @Override // zb2
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    public final void o1(ml1 ml1Var) {
        ((nx0) this.b).I0 = ml1Var;
    }

    @Override // iz9
    public final void p(int i) {
        hl.d3(new fe2(this, (byte) 3));
    }

    @Override // e47
    public final Paint.FontMetricsInt p0() {
        return ((s12) this.b).B2.getEditText().getPaint().getFontMetricsInt();
    }

    public final void p1() {
        ((nx0) this.b).show();
    }

    @Override // c1a
    public final void r(float f) {
        Point point = hl.q;
        if (point.x > point.y) {
            ((gk3) this.b).movePreviewFragment(f);
        }
    }

    @Override // ma1
    public final void s(String str) {
        u8 u8Var = (u8) this.b;
        u8Var.finishFragment(false);
        g44 g44Var = u8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) g44Var.b;
        u8 u8Var2 = (u8) g44Var.c;
        String str2 = LaunchActivity.C1;
        id idVar = new id(3, null, launchActivity);
        idVar.j0 = false;
        idVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new yw3(idVar, u8Var2, (byte) 13));
    }

    @Override // zb2
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void s1(int i, Object obj, wx9 wx9Var) {
        hl2 hl2Var = (hl2) this.b;
        hl2Var.A(i, 3);
        wx9Var.g((p3) obj, hl2Var.a);
        hl2Var.A(i, 4);
    }

    @Override // zb2
    public final String t(long j) {
        return null;
    }

    @Override // l43
    public final void t0() {
        ((w33) this.b).d.invalidate();
    }

    @Override // zb2
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw op4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ha3 w(zi4 zi4Var) {
        aj7 aj7Var;
        d54 d54Var;
        int i;
        int f;
        int f2;
        whc D = zi4Var.D();
        d54 d54Var2 = zi4Var.B().a;
        pp4 B = zi4Var.B();
        whc D2 = zi4Var.D();
        int i2 = tn8.G(8)[B.b];
        rj0 rj0Var = (rj0) zi4Var.b;
        int i3 = rj0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (ls2.a(i2, i5, i6)) {
                    rj0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = D2.a << 2;
        int i9 = i8 + 17;
        int i10 = D2.d;
        rj0 rj0Var2 = new rj0(i9, i9);
        rj0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        rj0Var2.d(i11, 0, 8, 9);
        rj0Var2.d(0, i11, 9, 8);
        int[] iArr = D2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    rj0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        rj0Var2.d(6, 9, 1, i8);
        rj0Var2.d(9, 6, i8, 1);
        if (D2.a > 6) {
            int i19 = i8 + 6;
            rj0Var2.d(i19, 0, 3, 6);
            rj0Var2.d(0, i19, 6, 3);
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
                    if (!rj0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (rj0Var.b(i30, i26)) {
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
            vd8.d();
            return null;
        }
        tod todVar = D.c[d54Var2.ordinal()];
        vhc[] vhcVarArr = (vhc[]) todVar.b;
        byte b = todVar.a;
        int i32 = 0;
        for (vhc vhcVar : vhcVarArr) {
            i32 += vhcVar.a;
        }
        tod[] todVarArr = new tod[i32];
        int i33 = 0;
        for (vhc vhcVar2 : vhcVarArr) {
            int i34 = 0;
            while (i34 < vhcVar2.a) {
                byte b2 = vhcVar2.b;
                todVarArr[i33] = new tod(b2, new byte[b + b2]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) todVarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) todVarArr[i35].b).length != length2) {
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
                ((byte[]) todVarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) todVarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) todVarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) todVarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += todVarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            tod todVar2 = todVarArr[i48];
            byte[] bArr3 = (byte[]) todVar2.b;
            byte b3 = todVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int n2 = ((d39) this.b).n2(iArr2, bArr3.length - b3);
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
            } catch (ac9 unused) {
                eh2 eh2Var = eh2.c;
                if (p89.a) {
                    throw new eh2();
                }
                throw eh2.c;
            }
        }
        sj0 sj0Var = new sj0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        lk1 lk1Var = null;
        while (true) {
            try {
                int d2 = sj0Var.d();
                aj7 aj7Var2 = aj7.c;
                if (d2 < 4 || (f2 = sj0Var.f(4)) == 0) {
                    aj7Var = aj7Var2;
                } else if (f2 == 1) {
                    aj7Var = aj7.d;
                } else if (f2 == 2) {
                    aj7Var = aj7.e;
                } else if (f2 == 3) {
                    aj7Var = aj7.f;
                } else if (f2 == 4) {
                    aj7Var = aj7.h;
                } else if (f2 == 5) {
                    aj7Var = aj7.s;
                } else if (f2 == 7) {
                    aj7Var = aj7.n;
                } else if (f2 == 8) {
                    aj7Var = aj7.r;
                } else if (f2 == 9) {
                    aj7Var = aj7.w;
                } else {
                    if (f2 != 13) {
                        throw new IllegalArgumentException();
                    }
                    aj7Var = aj7.x;
                }
                int ordinal = aj7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        d54Var = d54Var2;
                        i = 1;
                        if (sj0Var.d() < 16) {
                            throw op4.a();
                        }
                        i54 = sj0Var.f(8);
                        i55 = sj0Var.f(8);
                    } else if (ordinal == 5) {
                        d54Var = d54Var2;
                        i = 1;
                        int f3 = sj0Var.f(8);
                        if ((f3 & 128) == 0) {
                            f = f3 & lq7.K1;
                        } else if ((f3 & lq7.V2) == 128) {
                            f = ((f3 & 63) << 8) | sj0Var.f(8);
                        } else {
                            if ((f3 & lq7.A3) != 192) {
                                throw op4.a();
                            }
                            f = ((f3 & 31) << 16) | sj0Var.f(16);
                        }
                        HashMap hashMap = lk1.c;
                        if (f < 0 || f >= 900) {
                            break;
                        }
                        lk1Var = (lk1) lk1.c.get(Integer.valueOf(f));
                        if (lk1Var == null) {
                            throw op4.a();
                        }
                    } else if (ordinal == 7) {
                        d54Var = d54Var2;
                        i = 1;
                        z3 = true;
                        z2 = true;
                    } else if (ordinal == 8) {
                        d54Var = d54Var2;
                        i = 1;
                        z3 = true;
                        z4 = true;
                    } else if (ordinal != 9) {
                        int f4 = sj0Var.f(aj7Var.a(D));
                        int ordinal2 = aj7Var.ordinal();
                        d54Var = d54Var2;
                        if (ordinal2 == 1) {
                            yp7.e(sj0Var, sb, f4);
                        } else if (ordinal2 == 2) {
                            yp7.a(sj0Var, sb, f4, z3);
                        } else if (ordinal2 == 4) {
                            yp7.b(sj0Var, sb, f4, lk1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw op4.a();
                            }
                            yp7.d(sj0Var, sb, f4);
                        }
                    } else {
                        d54Var = d54Var2;
                        int f5 = sj0Var.f(4);
                        int f6 = sj0Var.f(aj7Var.a(D));
                        i = 1;
                        if (f5 == 1) {
                            yp7.c(sj0Var, sb, f6);
                        }
                    }
                    if (aj7Var != aj7Var2) {
                        ha3 ha3Var = new ha3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, d54Var.toString(), i54, i55, lk1Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        ha3Var.d = Integer.valueOf(i47);
                        return ha3Var;
                    }
                    d54Var2 = d54Var;
                } else {
                    d54Var = d54Var2;
                }
                i = 1;
                if (aj7Var != aj7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw op4.a();
            }
        }
    }

    @Override // zb2
    public final boolean w0(fc2 fc2Var) {
        return false;
    }

    @Override // zb2
    public final boolean w1() {
        return false;
    }

    @Override // ba6
    public final void x0(int i, int i2) {
        ((xa9) this.b).q(i, i2);
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        ((ew1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // zb2
    public final boolean y0(long j) {
        return false;
    }

    private final void g1() {
    }

    private final void i0() {
    }

    @Override // zb2
    public final void Q0() {
    }

    @Override // l43
    public final void X0() {
    }

    @Override // zb2
    public final void d() {
    }

    @Override // zb2
    public final void d2() {
    }

    @Override // q12
    public final void f0() {
    }

    @Override // zb2
    public final void k2() {
    }

    @Override // q12
    public final void m0() {
    }

    @Override // ma1
    public final void onDismiss() {
    }

    @Override // zb2
    public final void q() {
    }

    @Override // zb2
    public final void r0() {
    }

    @Override // zb2
    public final void z1() {
    }

    private final void x(float f) {
    }

    @Override // zb2
    public final void A(fc2 fc2Var) {
    }

    @Override // zb2
    public final void C0(fc2 fc2Var) {
    }

    @Override // q12
    public final void E0(TLRPC.User user) {
    }

    @Override // l43
    public final void F0(boolean z) {
    }

    @Override // zb2
    public final void G(fc2 fc2Var) {
    }

    @Override // zb2
    public final void G1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void I1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void J0(fc2 fc2Var) {
    }

    @Override // ma1
    public final void L0(qk7 qk7Var) {
    }

    @Override // zb2
    public final void N0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void N1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void O(fc2 fc2Var) {
    }

    @Override // zb2
    public final void Q(fc2 fc2Var) {
    }

    @Override // l43
    public final void S0(boolean z) {
    }

    @Override // zb2
    public final void T(a77 a77Var) {
    }

    @Override // zb2
    public final void U0(fc2 fc2Var) {
    }

    @Override // iz9
    public final void X1(ArrayList arrayList) {
    }

    @Override // zb2
    public final void Y(int i) {
    }

    @Override // zb2
    public final void Y0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void a1(fc2 fc2Var) {
    }

    @Override // kh8
    public final void b0(a77 a77Var) {
    }

    @Override // zb2
    public final void d0(a77 a77Var) {
    }

    @Override // e47
    public final void e1(String str) {
    }

    @Override // zb2
    public final void e2(fc2 fc2Var) {
    }

    @Override // zb2
    public final void g0(String str) {
    }

    @Override // zb2
    public final void h1(fc2 fc2Var) {
    }

    @Override // fgb
    public final void j(boolean z) {
    }

    @Override // zb2
    public final void j0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void k(fc2 fc2Var) {
    }

    @Override // zb2
    public final void m2(fc2 fc2Var) {
    }

    @Override // zb2
    public final void n1(x67 x67Var) {
    }

    @Override // q12
    public final void v0(Object obj) {
    }

    @Override // zb2
    public final void v1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override // zb2
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // zb2
    public final void K1(String str, String str2) {
    }

    @Override // zb2
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override // zb2
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // zb2
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // zb2
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override // zb2
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // zb2
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override // zb2
    public final void q1(fc2 fc2Var, int i) {
    }

    @Override // zb2
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override // zb2
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
    }

    @Override // e47
    public final void B0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // zb2
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // zb2
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override // zb2
    public final void K0(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // zb2
    public final void a2(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void f1(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override // zb2
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void u(fc2 fc2Var, float f, float f2) {
    }

    @Override // e47
    public final void v(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public pdd(Context context) {
        String e2;
        this.a = (byte) 0;
        x8b a = x8b.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(x8b.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public pdd(hl2 hl2Var) {
        this.a = (byte) 22;
        Charset charset = st5.a;
        this.b = hl2Var;
        hl2Var.a = this;
    }

    public /* synthetic */ pdd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public pdd(LaunchActivity launchActivity, Executor executor, mxd mxdVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            wd6.i("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            nr4 u = launchActivity.u();
            mj0 mj0Var = (mj0) new du8(launchActivity).j(mj0.class);
            this.b = u;
            mj0Var.b = executor;
            mj0Var.c = mxdVar;
            return;
        }
        wd6.i("Executor must not be null.");
        throw null;
    }

    public pdd(Context context, trb trbVar) {
        this.a = (byte) 13;
        nx0 nx0Var = new nx0(1, trbVar, context, false);
        this.b = nx0Var;
        nx0Var.J();
    }

    @Override // zb2
    public final void W(fc2 fc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // zb2
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // zb2
    public final void q0(fc2 fc2Var, float f, float f2, boolean z) {
    }

    @Override // zb2
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // zb2
    public final void H(fc2 fc2Var, int i, float f, float f2, boolean z) {
    }

    @Override // zb2
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // zb2
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // q12
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // zb2
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // zb2
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // q12
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}

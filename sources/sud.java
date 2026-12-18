// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sud implements pc1, sj6, qz2, nt8, m58, rba, x32, gub, oe1, ve2, ck, xz3, ch5, df4, hca, y73, qm6 {
    public static sud c;
    public static final a35 d;
    public static final t4g e;
    public final /* synthetic */ byte a;
    public final Object b;

    static {
        byte b = 1;
        d = new a35(b);
        e = new t4g(b);
    }

    public sud(byte b) {
        d6g d6gVar;
        fg7 fg7Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    d6gVar = (d6g) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    d6gVar = e;
                }
                a6g a6gVar = new a6g(t4g.b, d6gVar);
                Charset charset = e5g.a;
                this.b = a6gVar;
                break;
            case 7:
                this.b = new AtomicInteger(0);
                break;
            case 25:
                this.b = new d99((Object) f35.l, (byte) 4);
                break;
            case 27:
                this.b = new ConcurrentHashMap(16);
                break;
            default:
                oc9 oc9Var = oc9.c;
                try {
                    fg7Var = (fg7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    fg7Var = d;
                }
                fg7[] fg7VarArr = {a35.b, fg7Var};
                gw6 gw6Var = new gw6();
                gw6Var.a = fg7VarArr;
                Charset charset2 = e36.a;
                this.b = gw6Var;
                break;
        }
    }

    public static synchronized sud A1(Context context) {
        sud sudVar;
        synchronized (sud.class) {
            sudVar = c;
            if (sudVar == null) {
                sudVar = new sud(context);
                c = sudVar;
            }
        }
        return sudVar;
    }

    public static sud g0(int i) {
        Point point = cm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new sud(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new sud(i2, i3, new int[]{i3, i2});
        }
        return (i == 1) == (i2 < i3) ? new sud(i2, i3, new int[0]) : new sud(i3, i2, new int[0]);
    }

    public static synchronized sud o1(Context context) {
        sud A1;
        synchronized (sud.class) {
            A1 = A1(context.getApplicationContext());
        }
        return A1;
    }

    @Override // ve2
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // hca
    public final cu6 A0() {
        byte b = this.a;
        return null;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        ((ey1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // hca
    public final boolean B1(int i) {
        switch (this.a) {
            case 21:
                break;
            default:
                if (i != ((wda) this.b).h0) {
                }
                break;
        }
        return true;
    }

    @Override // pc1
    public final void C(String str) {
        x8 x8Var = (x8) this.b;
        x8Var.finishFragment(false);
        p34 p34Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) p34Var.b;
        x8 x8Var2 = (x8) p34Var.c;
        String str2 = LaunchActivity.G1;
        ee eeVar = new ee(3, null, launchActivity);
        eeVar.m0 = false;
        eeVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(tL_auth_acceptLoginToken, new i24(eeVar, x8Var2, (byte) 13));
    }

    @Override // sj6
    public final void E0(int i, int i2) {
        ((gn9) this.b).q(i, i2);
    }

    @Override // x32
    public final boolean F() {
        return false;
    }

    public final int G(boolean z) {
        d42 d42Var = (d42) this.b;
        int i = d42Var.o() ? d42Var.F3 : d42Var.E3;
        if (i <= 0) {
            i = ep7.d1().getInt(d42Var.o() ? "kbd_height_land3" : "kbd_height", cm.M(200.0f));
        }
        int i2 = i + d42Var.W.e;
        if (z) {
            i2 += cm.M(200.0f);
        }
        int i3 = d42Var.k0;
        if (i3 <= 0) {
            return i2;
        }
        yz3 i0 = d42Var.i0();
        return Math.max(cm.M(100.0f), Math.min(i2, ((i3 - d42Var.W.c) - d42Var.N0()) - (i0 != null ? i0.getMeasuredHeight() : 0)));
    }

    @Override // ve2
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // ve2
    public final qt8 H1() {
        return null;
    }

    @Override // ve2
    public final boolean I() {
        return false;
    }

    @Override // x32
    public final boolean J0() {
        return false;
    }

    @Override // ve2
    public final boolean K() {
        return false;
    }

    @Override // sj6
    public final void K0(int i, int i2) {
        ((gn9) this.b).n(i, i2, null);
    }

    @Override // ve2
    public final boolean K1(long j) {
        return false;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        ((ub2) this.b).q0(f);
    }

    @Override // pc1
    public final boolean M(String str, ic1 ic1Var) {
        return false;
    }

    @Override // nt8
    public final TextureView N() {
        return null;
    }

    @Override // sj6
    public final void O(int i, int i2) {
        ((gn9) this.b).p(i, i2);
    }

    @Override // pc1
    public final String O0() {
        return null;
    }

    @Override // ve2
    public final boolean O1(ug7 ug7Var) {
        return true;
    }

    @Override // ve2
    public final int P() {
        return 0;
    }

    @Override // ve2
    public final String P0(bf2 bf2Var) {
        return null;
    }

    @Override // ve2
    public final int R(bf2 bf2Var) {
        return 0;
    }

    @Override // ve2
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // ve2
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        return false;
    }

    @Override // ve2
    public final jx1 T() {
        return null;
    }

    @Override // ve2
    public final boolean U1(bf2 bf2Var) {
        return false;
    }

    @Override // rba
    public final boolean V0(int i, View view) {
        return false;
    }

    @Override // hca
    public final void V1(ArrayList arrayList) {
        switch (this.a) {
            case 21:
                break;
            default:
                wda wdaVar = (wda) this.b;
                for (int i = 0; i < arrayList.size(); i++) {
                    wdaVar.N.add(((gca) arrayList.get(i)).a);
                }
                ko3 ko3Var = wdaVar.Y;
                if (ko3Var != null) {
                    ko3Var.d(wdaVar.H0 > 0, false);
                }
                wdaVar.f();
                break;
        }
    }

    @Override // ve2
    public final boolean Z() {
        return false;
    }

    @Override // ve2
    public final CharacterStyle a0(bf2 bf2Var) {
        return null;
    }

    @Override // ve2
    public final boolean b() {
        return false;
    }

    @Override // gub
    public final void b0(long j, int i, hl8 hl8Var) {
        pa1 pa1Var = (pa1) this.b;
        if (pa1Var.b == null) {
            hl8Var.run();
        }
        pa1Var.b.post(hl8Var);
    }

    @Override // m58
    public final void b1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        wk0 wk0Var = (wk0) this.b;
        if (charSequence != null) {
            if (wk0Var.S()) {
                wk0Var.X(charSequence);
            }
            hl0 hl0Var = wk0Var.p0;
            ew7 ew7Var = hl0Var.q;
            if (ew7Var == null) {
                ew7Var = new ew7();
                hl0Var.q = ew7Var;
            }
            hl0.f(ew7Var, null);
        }
    }

    @Override // ve2
    public final boolean b2(int i) {
        return false;
    }

    @Override // ch5
    public final int c(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // ve2
    public final boolean c0() {
        return false;
    }

    @Override // hca
    public final cu6 c1() {
        byte b = this.a;
        return null;
    }

    @Override // ve2
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        return false;
    }

    @Override // rba
    public final void d(int i, boolean z) {
        kq0 kq0Var = ((dq0) this.b).d;
        kq0Var.h0 = i;
        kq0Var.R0(true);
    }

    public final void d1() {
        ((jz0) this.b).q0 = false;
    }

    public final void e1(mn1 mn1Var) {
        ((jz0) this.b).J0 = mn1Var;
    }

    @Override // ve2
    public final l4c e2() {
        return null;
    }

    @Override // ch5
    public final void f(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).i0.k(canvas, f, f2, f3, f4, z);
    }

    @Override // qm6
    public final void g() {
        ja3 ja3Var = (ja3) this.b;
        ja3Var.F.g();
        IOException iOException = ja3Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // ve2
    public final boolean h1() {
        return false;
    }

    @Override // ve2
    public final boolean i() {
        return true;
    }

    @Override // ve2
    public final /* synthetic */ boolean i1(ug7 ug7Var) {
        return fr1.a(ug7Var);
    }

    @Override // ch5
    public final int j() {
        return ((ChatAttachAlertPhotoLayout) this.b).d.i4;
    }

    @Override // ve2
    public final boolean j0(bf2 bf2Var, boolean z) {
        return false;
    }

    @Override // ve2
    public final boolean j1(bf2 bf2Var, int i) {
        return false;
    }

    @Override // ve2
    public final void k() {
        a.t();
        boolean z = g31.a;
        a.q();
        l21.u(((zh1) this.b).n.getParentActivity(), g31.g);
    }

    @Override // nt8
    public final void l(ug7 ug7Var) {
        m mVar = ((o) this.b).y0[0];
        if (mVar != null) {
            mVar.b.O0(true);
        }
    }

    @Override // ve2
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        return false;
    }

    public final void m1() {
        ((jz0) this.b).show();
    }

    @Override // ch5
    public final int n() {
        return cm.M(16.0f);
    }

    public final void n1(int i, Object obj, vaa vaaVar) {
        mo2 mo2Var = (mo2) this.b;
        mo2Var.A(i, 3);
        vaaVar.g((p3) obj, mo2Var.a);
        mo2Var.A(i, 4);
    }

    @Override // hca
    public final void o(int i) {
        switch (this.a) {
            case 21:
                cm.f3(new og2(this, (byte) 4));
                break;
            default:
                wda wdaVar = (wda) this.b;
                wdaVar.H0--;
                wdaVar.i0 = i;
                if (wdaVar.j0 != i) {
                    wdaVar.s.clear();
                }
                if (wdaVar.k0 != i) {
                    wdaVar.M.clear();
                }
                wdaVar.R = true;
                ko3 ko3Var = wdaVar.Y;
                if (ko3Var != null) {
                    ko3Var.d(wdaVar.H0 > 0, true);
                }
                wdaVar.f();
                ko3 ko3Var2 = wdaVar.Y;
                if (ko3Var2 != null) {
                    ko3Var2.c();
                    break;
                }
                break;
        }
    }

    @Override // ch5
    public final void q(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).T.drawChild(canvas, view, j);
    }

    @Override // ve2
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // y73
    public final void r0() {
        ((j73) this.b).d.invalidate();
    }

    @Override // gub
    public final boolean s(long j, int i, int i2, int i3, hub hubVar) {
        pa1 pa1Var = (pa1) this.b;
        if (pa1Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= pa1Var.b.getChildCount()) {
                    break;
                }
                View childAt = pa1Var.b.getChildAt(i4);
                if (childAt instanceof ma1) {
                    ma1 ma1Var = (ma1) childAt;
                    if (ma1Var.n != null) {
                        for (int i5 = 0; i5 < ma1Var.n.size(); i5++) {
                            ArrayList arrayList = ((na1) ma1Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = ma1Var.n.keyAt(i5);
                                pa1Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) ma1Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    hubVar.c = imageReceiver;
                                    xh0 xh0Var = pa1Var.m0;
                                    if (xh0Var == null) {
                                        xh0Var = new xh0(this, (byte) 25);
                                        pa1Var.m0 = xh0Var;
                                    }
                                    hubVar.e = xh0Var;
                                    hubVar.a = ma1Var;
                                    hubVar.g = pa1Var.fragmentView;
                                    hubVar.h = cm.M(36.0f);
                                    hubVar.i = pa1Var.fragmentView.getBottom();
                                    hubVar.b = null;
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

    @Override // ve2
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l21.u(bf2Var.getContext(), str);
    }

    @Override // ve2
    public final String t(long j) {
        return null;
    }

    @Override // x32
    public final void u(o1 o1Var) {
        int i;
        i = ((e) ((g61) this.b)).currentAccount;
        v18.f(i).d(o1Var);
    }

    @Override // ve2
    public final boolean u0(bf2 bf2Var) {
        return false;
    }

    @Override // ve2
    public final boolean u1() {
        return false;
    }

    @Override // ve2
    public final int v0() {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw fw4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ae3 w(pp4 pp4Var) {
        zs7 zs7Var;
        ma4 ma4Var;
        int i;
        int d2;
        int d3;
        jxc A = pp4Var.A();
        ma4 ma4Var2 = pp4Var.z().a;
        gw4 z = pp4Var.z();
        jxc A2 = pp4Var.A();
        int i2 = wz8.G(8)[z.b];
        ml0 ml0Var = (ml0) pp4Var.b;
        int i3 = ml0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (xv2.a(i2, i5, i6)) {
                    ml0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = A2.a << 2;
        int i9 = i8 + 17;
        int i10 = A2.d;
        ml0 ml0Var2 = new ml0(i9, i9);
        ml0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        ml0Var2.d(i11, 0, 8, 9);
        ml0Var2.d(0, i11, 9, 8);
        int[] iArr = A2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    ml0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        ml0Var2.d(6, 9, 1, i8);
        ml0Var2.d(9, 6, i8, 1);
        if (A2.a > 6) {
            int i19 = i8 + 6;
            ml0Var2.d(i19, 0, 3, 6);
            ml0Var2.d(0, i19, 6, 3);
        }
        byte[] bArr = new byte[i10];
        int i20 = i3 - 1;
        int i21 = i20;
        boolean z2 = true;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (i21 > 0) {
            if (i21 == i17) {
                i21--;
            }
            int i25 = 0;
            while (i25 < i3) {
                int i26 = z2 ? i20 - i25 : i25;
                int i27 = i18;
                int i28 = 0;
                for (int i29 = i16; i28 < i29; i29 = 2) {
                    int i30 = i21 - i28;
                    if (!ml0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (ml0Var.b(i30, i26)) {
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
            z2 = !z2;
            i21 -= 2;
            i16 = 2;
            i17 = 6;
        }
        int i31 = i18;
        if (i22 != i10) {
            throw fw4.a();
        }
        if (i10 != A.d) {
            ce8.d();
            return null;
        }
        p5e p5eVar = A.c[ma4Var2.ordinal()];
        ixc[] ixcVarArr = (ixc[]) p5eVar.b;
        byte b = p5eVar.a;
        int i32 = 0;
        for (ixc ixcVar : ixcVarArr) {
            i32 += ixcVar.a;
        }
        p5e[] p5eVarArr = new p5e[i32];
        int i33 = 0;
        for (ixc ixcVar2 : ixcVarArr) {
            int i34 = 0;
            while (i34 < ixcVar2.a) {
                byte b2 = ixcVar2.b;
                p5eVarArr[i33] = new p5e(b2, new byte[b + b2]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) p5eVarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) p5eVarArr[i35].b).length != length2) {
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
                ((byte[]) p5eVarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) p5eVarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z3 = false;
        int length3 = ((byte[]) p5eVarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) p5eVarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += p5eVarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            p5e p5eVar2 = p5eVarArr[i48];
            byte[] bArr3 = (byte[]) p5eVar2.b;
            byte b3 = p5eVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int b4 = ((d99) this.b).b(iArr2, bArr3.length - b3);
                for (int i51 = 0; i51 < b3; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += b4;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b3) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (io9 unused) {
                ik2 ik2Var = ik2.c;
                if (al9.a) {
                    throw new ik2();
                }
                throw ik2.c;
            }
        }
        nl0 nl0Var = new nl0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z4 = false;
        boolean z5 = false;
        rm1 rm1Var = null;
        while (true) {
            try {
                int a = nl0Var.a();
                zs7 zs7Var2 = zs7.c;
                if (a < 4 || (d3 = nl0Var.d(4)) == 0) {
                    zs7Var = zs7Var2;
                } else if (d3 == 1) {
                    zs7Var = zs7.d;
                } else if (d3 == 2) {
                    zs7Var = zs7.e;
                } else if (d3 == 3) {
                    zs7Var = zs7.f;
                } else if (d3 == 4) {
                    zs7Var = zs7.h;
                } else if (d3 == 5) {
                    zs7Var = zs7.s;
                } else if (d3 == 7) {
                    zs7Var = zs7.n;
                } else if (d3 == 8) {
                    zs7Var = zs7.r;
                } else if (d3 == 9) {
                    zs7Var = zs7.w;
                } else {
                    if (d3 != 13) {
                        throw new IllegalArgumentException();
                    }
                    zs7Var = zs7.x;
                }
                int ordinal = zs7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        ma4Var = ma4Var2;
                        i = 1;
                        if (nl0Var.a() < 16) {
                            throw fw4.a();
                        }
                        i54 = nl0Var.d(8);
                        i55 = nl0Var.d(8);
                    } else if (ordinal == 5) {
                        ma4Var = ma4Var2;
                        i = 1;
                        int d4 = nl0Var.d(8);
                        if ((d4 & 128) == 0) {
                            d2 = d4 & v18.K1;
                        } else if ((d4 & v18.V2) == 128) {
                            d2 = ((d4 & 63) << 8) | nl0Var.d(8);
                        } else {
                            if ((d4 & v18.A3) != 192) {
                                throw fw4.a();
                            }
                            d2 = ((d4 & 31) << 16) | nl0Var.d(16);
                        }
                        HashMap hashMap = rm1.c;
                        if (d2 < 0 || d2 >= 900) {
                            break;
                        }
                        rm1Var = (rm1) rm1.c.get(Integer.valueOf(d2));
                        if (rm1Var == null) {
                            throw fw4.a();
                        }
                    } else if (ordinal == 7) {
                        ma4Var = ma4Var2;
                        i = 1;
                        z4 = true;
                        z3 = true;
                    } else if (ordinal == 8) {
                        ma4Var = ma4Var2;
                        i = 1;
                        z4 = true;
                        z5 = true;
                    } else if (ordinal != 9) {
                        int d5 = nl0Var.d(zs7Var.a(A));
                        int ordinal2 = zs7Var.ordinal();
                        ma4Var = ma4Var2;
                        if (ordinal2 == 1) {
                            jx6.e(nl0Var, sb, d5);
                        } else if (ordinal2 == 2) {
                            jx6.a(nl0Var, sb, d5, z4);
                        } else if (ordinal2 == 4) {
                            jx6.b(nl0Var, sb, d5, rm1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw fw4.a();
                            }
                            jx6.d(nl0Var, sb, d5);
                        }
                    } else {
                        ma4Var = ma4Var2;
                        int d6 = nl0Var.d(4);
                        int d7 = nl0Var.d(zs7Var.a(A));
                        i = 1;
                        if (d6 == 1) {
                            jx6.c(nl0Var, sb, d7);
                        }
                    }
                    if (zs7Var != zs7Var2) {
                        ae3 ae3Var = new ae3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, ma4Var.toString(), i54, i55, rm1Var != null ? z3 ? 4 : z5 ? 6 : 2 : z3 ? 3 : z5 ? 5 : i);
                        ae3Var.d = Integer.valueOf(i47);
                        return ae3Var;
                    }
                    ma4Var2 = ma4Var;
                } else {
                    ma4Var = ma4Var2;
                }
                i = 1;
                if (zs7Var != zs7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw fw4.a();
            }
        }
    }

    public final synchronized void w1() {
        tmb tmbVar = (tmb) this.b;
        ReentrantLock reentrantLock = tmbVar.a;
        reentrantLock.lock();
        try {
            tmbVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // sj6
    public final void x(int i, int i2) {
        ((gn9) this.b).j(i, i2);
    }

    @Override // ve2
    public final boolean y0(long j) {
        return false;
    }

    @Override // df4
    public final void z0(float f, int i) {
        ub2 ub2Var = (ub2) this.b;
        ub2Var.c.setLayerType(0, null);
        if (f == 0.0f && !ub2Var.S) {
            ub2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ub2Var.I.setFocusableInTouchMode(false);
            }
        }
        v18.e().k(v18.m1, 512);
    }

    @Override // ve2
    public final boolean z1(cn cnVar) {
        return false;
    }

    @Override // ve2
    public final void S0() {
    }

    @Override // y73
    public final void X0() {
    }

    @Override // ve2
    public final void X1() {
    }

    @Override // ve2
    public final void d2() {
    }

    @Override // rba
    public final void e() {
    }

    @Override // x32
    public final void n0() {
    }

    @Override // pc1
    public final void onDismiss() {
    }

    @Override // ve2
    public final void p0() {
    }

    @Override // ve2
    public final void r() {
    }

    @Override // x32
    public final void s0() {
    }

    @Override // ve2
    public final void y1() {
    }

    private final void Z0(ArrayList arrayList) {
    }

    @Override // x32
    public final void C0(TLRPC.User user) {
    }

    @Override // ve2
    public final void D0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void E(bf2 bf2Var) {
    }

    @Override // ve2
    public final void E1(bf2 bf2Var) {
    }

    @Override // y73
    public final void F0(boolean z) {
    }

    @Override // ve2
    public final void G1(bf2 bf2Var) {
    }

    @Override // ve2
    public final void L0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void M1(bf2 bf2Var) {
    }

    @Override // y73
    public final void N0(boolean z) {
    }

    @Override // ve2
    public final void Q(bf2 bf2Var) {
    }

    @Override // ve2
    public final void Q0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void S(bf2 bf2Var) {
    }

    @Override // ve2
    public final void T0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void U(ug7 ug7Var) {
    }

    @Override // ve2
    public final void W0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void Y(int i) {
    }

    @Override // ve2
    public final void Y0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void Y1(bf2 bf2Var) {
    }

    @Override // rba
    public final void a(float f) {
    }

    @Override // ve2
    public final void d0(ug7 ug7Var) {
    }

    @Override // ve2
    public final void e0(String str) {
    }

    @Override // ve2
    public final void f2(bf2 bf2Var) {
    }

    @Override // ve2
    public final void g1(bf2 bf2Var) {
    }

    @Override // gub
    public final void h(boolean z) {
    }

    @Override // ve2
    public final void h0(bf2 bf2Var) {
    }

    @Override // nt8
    public final void i0(ug7 ug7Var) {
    }

    @Override // ve2
    public final void l1(rg7 rg7Var) {
    }

    @Override // ve2
    public final void m(bf2 bf2Var) {
    }

    @Override // ve2
    public final void t1(bf2 bf2Var) {
    }

    @Override // x32
    public final void w0(Object obj) {
    }

    @Override // pc1
    public final void x1(pu7 pu7Var) {
    }

    @Override // ve2
    public final void z(bf2 bf2Var) {
    }

    @Override // ve2
    public final void B0(bf2 bf2Var, boolean z) {
    }

    @Override // ve2
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ve2
    public final void J1(String str, String str2) {
    }

    @Override // ve2
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ve2
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // ve2
    public final void W(bf2 bf2Var, lb8 lb8Var) {
    }

    @Override // ve2
    public final void f0(bf2 bf2Var, int i) {
    }

    @Override // ve2
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ve2
    public final void k1(bf2 bf2Var, boolean z) {
    }

    @Override // ve2
    public final void p1(bf2 bf2Var, int i) {
    }

    @Override // ve2
    public final void t0(bf2 bf2Var, long j) {
    }

    @Override // ve2
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
    }

    @Override // ve2
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // ve2
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    @Override // ve2
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // ve2
    public final void M0(bf2 bf2Var, float f, float f2) {
    }

    @Override // ve2
    public final void W1(bf2 bf2Var, float f, float f2) {
    }

    @Override // ve2
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override // ve2
    public final void f1(bf2 bf2Var, float f, float f2) {
    }

    @Override // ve2
    public final void l0(bf2 bf2Var, int i, int i2) {
    }

    @Override // ve2
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override // ve2
    public final void v(bf2 bf2Var, float f, float f2) {
    }

    public sud(Context context) {
        String e2;
        this.a = (byte) 0;
        tmb a = tmb.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(tmb.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public sud(mo2 mo2Var) {
        this.a = (byte) 22;
        Charset charset = e36.a;
        this.b = mo2Var;
        mo2Var.a = this;
    }

    public sud(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        a36[] a36VarArr = new a36[(iArr.length / 2) + 1];
        this.b = a36VarArr;
        a36 a36Var = new a36(i, i2);
        int i3 = 0;
        a36VarArr[0] = a36Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((a36[]) this.b)[i4] = new a36(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public /* synthetic */ sud(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public sud(TextView textView) {
        this.a = (byte) 29;
        this.b = new v44(textView);
    }

    @Override // ve2
    public final void X(bf2 bf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // ve2
    public final void o0(bf2 bf2Var, float f, float f2, boolean z) {
    }

    @Override // ve2
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // ve2
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    public sud(Context context, f6c f6cVar) {
        this.a = (byte) 12;
        jz0 jz0Var = new jz0(1, f6cVar, context, false);
        this.b = jz0Var;
        jz0Var.D();
    }

    @Override // ve2
    public final void H(bf2 bf2Var, int i, float f, float f2, boolean z) {
    }

    @Override // ve2
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // ve2
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // ve2
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // x32
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    @Override // ve2
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // x32
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}

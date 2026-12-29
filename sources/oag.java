// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oag implements bc1, ue6, sx2, do8, wd6, cua, f91, vob, id2, ak1, a42, yd5, ok, eef, p5a, y53, qh6, vk2 {
    public static oag b;
    public static final zz4 c;
    public static final nki d;
    public final Object a;

    static {
        byte b2 = 1;
        c = new zz4(b2);
        d = new nki(b2);
    }

    public oag(byte b2) {
        xli xliVar;
        pb7 pb7Var;
        switch (b2) {
            case 2:
                try {
                    xliVar = (xli) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    xliVar = d;
                }
                uli uliVar = new uli(nki.b, xliVar);
                Charset charset = yki.a;
                this.a = uliVar;
                break;
            case 25:
                this.a = new h39(e05.l, (byte) 4);
                break;
            case 27:
                this.a = new ConcurrentHashMap(16);
                break;
            default:
                x69 x69Var = x69.c;
                try {
                    pb7Var = (pb7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    pb7Var = c;
                }
                pb7[] pb7VarArr = {zz4.b, pb7Var};
                tr6 tr6Var = new tr6();
                tr6Var.a = pb7VarArr;
                Charset charset2 = qy5.a;
                this.a = tr6Var;
                break;
        }
    }

    public static synchronized oag u1(Context context) {
        oag w1;
        synchronized (oag.class) {
            w1 = w1(context.getApplicationContext());
        }
        return w1;
    }

    public static synchronized oag w1(Context context) {
        oag oagVar;
        synchronized (oag.class) {
            oagVar = b;
            if (oagVar == null) {
                oagVar = new oag(context);
                b = oagVar;
            }
        }
        return oagVar;
    }

    @Override // yd5
    public final void A0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.a).T.drawChild(canvas, view, j);
    }

    @Override // id2
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        i92 i92Var = (i92) this.a;
        i92Var.X(z, i, i2, 0L, false);
        be7 be7Var = i92Var.o0;
        if (be7Var != null) {
            be7Var.g();
            i92Var.o0 = null;
        }
    }

    @Override // id2
    public final boolean C0(long j) {
        return false;
    }

    @Override // bc1
    public final void D(String str) {
        v8 v8Var = (v8) this.a;
        v8Var.finishFragment(false);
        jx3 jx3Var = v8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) jx3Var.b;
        v8 v8Var2 = (v8) jx3Var.c;
        String str2 = LaunchActivity.I1;
        ze zeVar = new ze(3, null, launchActivity);
        zeVar.m0 = false;
        zeVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        erd erdVar = new erd();
        erdVar.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(erdVar, new j04(zeVar, v8Var2, (byte) 14));
    }

    @Override // ak1
    public final void D0(boolean z) {
        ((vof) this.a).setEditPillHidden(z);
    }

    @Override // cua
    public final float E0() {
        ex5 ex5Var;
        ex5Var = ((e) ((ru0) this.a)).mSystemInsets;
        return h50.d(9.66f, di0.h(ex5Var.b), 0);
    }

    @Override // id2
    public final boolean E1() {
        return false;
    }

    @Override // vk2
    public final boolean F0(float f, float f2) {
        return ((tm3) this.a).i0.isInPreviewMode();
    }

    @Override // vob
    public final long G(int i) {
        wyh.f(i == 0);
        return 0L;
    }

    @Override // vk2
    public final void I(float f, float f2) {
        lr5 lr5Var;
        lr5Var = ((e) ((tm3) this.a).i0).parentLayout;
        ((ActionBarLayout) lr5Var).p();
    }

    @Override // cua
    public final int I0() {
        ex5 ex5Var;
        ex5Var = ((e) ((ru0) this.a)).mSystemInsets;
        return ex5Var.d;
    }

    @Override // vk2
    public final boolean I1() {
        return false;
    }

    @Override // id2
    public final boolean J() {
        return false;
    }

    @Override // vk2
    public final boolean J0(View view, float f, float f2) {
        return false;
    }

    @Override // wd6
    public final void K0() {
        ((ke0) this.a).a.invalidate();
    }

    @Override // id2
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override // id2
    public final boolean L() {
        return false;
    }

    @Override // ak1
    public final void L0(RectF rectF) {
        ((vof) this.a).l(rectF);
    }

    @Override // do8
    public final TextureView M() {
        return null;
    }

    @Override // f91
    public final void M0() {
        t81 t81Var = (t81) this.a;
        x81 x81Var = t81Var.h0;
        if (x81Var == null || x81Var.j.size() <= 0) {
            return;
        }
        t81Var.h0.d();
        e81 e81Var = t81Var.Q;
        if (e81Var != null) {
            e81Var.f(false);
            t81Var.Q.e();
        }
    }

    @Override // id2
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override // id2
    public final int N() {
        return 0;
    }

    @Override // ue6
    public final void O0(int i, int i2) {
        ((gh9) this.a).n(i, i2, null);
    }

    @Override // id2
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override // id2
    public final hw1 R() {
        return null;
    }

    @Override // a42
    public final void R0(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        yv1 yv1Var = (yv1) ((w22) this.a).n1;
        if (yv1Var.y5()) {
            mha b2 = mha.b(tL_userContact_old2, yv1Var.q6, yv1Var.K5, yv1Var.q4, null, null, z, i, 0);
            b2.K = yv1Var.h7();
            b2.Q = 0L;
            b2.L = false;
            b2.S = j;
            b2.T = yv1Var.t7();
            b2.V = yv1Var.D5;
            yv1Var.getSendMessagesHelper().q0(b2);
            yv1Var.K4();
        }
    }

    @Override // id2
    public final go8 R1() {
        return null;
    }

    @Override // bc1
    public final boolean T(String str, ub1 ub1Var) {
        return false;
    }

    @Override // id2
    public final boolean T1(long j) {
        return false;
    }

    @Override // vk2
    public final boolean U() {
        return true;
    }

    @Override // id2
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    @Override // vob
    public final List V(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // id2
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override // id2
    public final boolean X() {
        return false;
    }

    @Override // p5a
    public final sp6 X0() {
        return null;
    }

    @Override // id2
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override // id2
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override // ue6
    public final void Z(int i, int i2) {
        ((gh9) this.a).p(i, i2);
    }

    @Override // ak1
    public final View Z0() {
        return (vof) this.a;
    }

    @Override // id2
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override // f91
    public final void a(m81 m81Var, w81 w81Var, boolean z) {
        HashSet hashSet;
        int i;
        t81 t81Var = (t81) this.a;
        if (m81Var == null) {
            if (w81Var != null) {
                t81Var.h0.i(w81Var);
                t81Var.Q.e();
                t81Var.F0();
                return;
            }
            return;
        }
        boolean z2 = false;
        if (t81Var.h0.j.size() > 0 || z) {
            x81 x81Var = t81Var.h0;
            HashSet hashSet2 = x81Var.j;
            HashSet hashSet3 = x81Var.l;
            long j = m81Var.a;
            SparseArray sparseArray = m81Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((n81) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        w81 w81Var2 = (w81) obj;
                        if (hashSet2.remove(w81Var2)) {
                            x81Var.k -= w81Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((n81) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        w81 w81Var3 = (w81) obj2;
                        if (hashSet2.add(w81Var3)) {
                            x81Var.k += w81Var3.c;
                        }
                    }
                }
            }
            x81Var.c();
            t81Var.Q.e();
            t81Var.F0();
            return;
        }
        if (t81Var.K <= 0 || t81Var.getParentActivity() == null) {
            return;
        }
        m81Var.getClass();
        x81 x81Var2 = new x81(true);
        SparseArray sparseArray2 = m81Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = x81Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((n81) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((n81) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = x81Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((n81) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = x81Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((n81) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = x81Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((n81) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = x81Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((w81) arrayList3.get(i6));
            if (((w81) arrayList3.get(i6)).d == 0) {
                x81Var2.r += ((w81) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                x81Var2.s += ((w81) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((w81) arrayList4.get(i7));
            x81Var2.t += ((w81) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((w81) arrayList5.get(i8));
            x81Var2.u += ((w81) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((w81) arrayList6.get(i9));
            x81Var2.v += ((w81) arrayList6.get(i9)).c;
        }
        x81Var2.m = true;
        x81Var2.n = true;
        x81Var2.o = true;
        x81Var2.p = true;
        x81Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new ua(b2));
        Collections.sort(arrayList4, new ua(b2));
        Collections.sort(arrayList5, new ua(b2));
        Collections.sort(arrayList6, new ua(b2));
        Collections.sort(x81Var2.h, new ua(b2));
        oi3 oi3Var = new oi3(t81Var, m81Var, x81Var2, new c57(t81Var, m81Var, z2, (byte) 11));
        t81Var.d0 = oi3Var;
        t81Var.showDialog(oi3Var);
    }

    @Override // id2
    public final boolean a0() {
        return false;
    }

    @Override // id2
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // id2
    public final boolean c() {
        return false;
    }

    @Override // f91
    public final void clear() {
        ((t81) this.a).q0();
    }

    @Override // yd5
    public final int d(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // qh6
    public final void e() {
        j83 j83Var = (j83) this.a;
        j83Var.F.e();
        IOException iOException = j83Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // ue6
    public final void f(int i, int i2) {
        ((gh9) this.a).j(i, i2);
    }

    @Override // vob
    public final int g(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // id2
    public final boolean g2(int i) {
        return false;
    }

    @Override // vk2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // yd5
    public final void h(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.a).i0.k(canvas, f, f2, f3, f4, z);
    }

    @Override // id2
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x01c5, code lost:
    
        if (r1 == r3) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0348, code lost:
    
        throw ft4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x034d, code lost:
    
        throw ft4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x035b, code lost:
    
        throw ft4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x03d2, code lost:
    
        throw ft4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x03d7, code lost:
    
        throw ft4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0402, code lost:
    
        throw ft4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x01c8, code lost:
    
        if (r1 != r3) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x01d7, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x01d3, code lost:
    
        if (r2 != 1) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03c9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ac3 h1(tm4 tm4Var) {
        int i;
        jo7 jo7Var;
        int d2;
        int d3;
        fdf H = tm4Var.H();
        y74 y74Var = tm4Var.G().a;
        gt4 G = tm4Var.G();
        fdf H2 = tm4Var.H();
        int i2 = nu8.G(8)[G.b];
        ol0 ol0Var = (ol0) tm4Var.c;
        int i3 = ol0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (eu2.a(i2, i5, i6)) {
                    ol0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = H2.a << 2;
        int i9 = i8 + 17;
        int i10 = H2.d;
        ol0 ol0Var2 = new ol0(i9, i9);
        ol0Var2.e(0, 0, 9, 9);
        int i11 = i8 + 9;
        ol0Var2.e(i11, 0, 8, 9);
        ol0Var2.e(0, i11, 9, 8);
        int[] iArr = H2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    ol0Var2.e(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        byte b2 = 1;
        ol0Var2.e(6, 9, 1, i8);
        ol0Var2.e(9, 6, i8, 1);
        if (H2.a > 6) {
            int i18 = i8 + 6;
            ol0Var2.e(i18, 0, 3, 6);
            ol0Var2.e(0, i18, 6, 3);
        }
        byte[] bArr = new byte[i10];
        int i19 = i3 - 1;
        int i20 = i19;
        boolean z = true;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i20 > 0) {
            if (i20 == i17) {
                i20--;
            }
            int i24 = 0;
            while (i24 < i3) {
                int i25 = z ? i19 - i24 : i24;
                byte b3 = b2;
                int i26 = 0;
                for (int i27 = i16; i26 < i27; i27 = 2) {
                    int i28 = i20 - i26;
                    if (!ol0Var2.b(i28, i25)) {
                        i22++;
                        i23 <<= 1;
                        if (ol0Var.b(i28, i25)) {
                            i23 |= 1;
                        }
                        if (i22 == 8) {
                            bArr[i21] = (byte) i23;
                            i21++;
                            i22 = 0;
                            i23 = 0;
                        }
                    }
                    i26++;
                }
                i24++;
                b2 = b3;
                i16 = 2;
            }
            z = !z;
            i20 -= 2;
            i16 = 2;
            i17 = 6;
        }
        byte b4 = b2;
        if (i21 != i10) {
            throw ft4.a();
        }
        if (i10 != H.d) {
            s98.d();
            return null;
        }
        nlg nlgVar = H.c[y74Var.ordinal()];
        edf[] edfVarArr = (edf[]) nlgVar.b;
        byte b5 = nlgVar.a;
        int i29 = 0;
        for (edf edfVar : edfVarArr) {
            i29 += edfVar.a;
        }
        nlg[] nlgVarArr = new nlg[i29];
        int i30 = 0;
        for (edf edfVar2 : edfVarArr) {
            int i31 = 0;
            while (i31 < edfVar2.a) {
                byte b6 = edfVar2.b;
                nlgVarArr[i30] = new nlg(b6, new byte[b5 + b6]);
                i31++;
                i30++;
            }
        }
        int length2 = ((byte[]) nlgVarArr[0].b).length;
        int i32 = i29 - 1;
        while (i32 >= 0 && ((byte[]) nlgVarArr[i32].b).length != length2) {
            i32--;
        }
        int i33 = i32 + 1;
        int i34 = length2 - b5;
        int i35 = 0;
        for (int i36 = 0; i36 < i34; i36++) {
            int i37 = 0;
            while (i37 < i30) {
                ((byte[]) nlgVarArr[i37].b)[i36] = bArr[i35];
                i37++;
                i35++;
            }
        }
        int i38 = i33;
        while (i38 < i30) {
            ((byte[]) nlgVarArr[i38].b)[i34] = bArr[i35];
            i38++;
            i35++;
        }
        int length3 = ((byte[]) nlgVarArr[0].b).length;
        while (i34 < length3) {
            int i39 = i35;
            int i40 = 0;
            while (i40 < i30) {
                ((byte[]) nlgVarArr[i40].b)[i40 < i33 ? i34 : i34 + 1] = bArr[i39];
                i40++;
                i39++;
            }
            i34++;
            i35 = i39;
        }
        int i41 = 0;
        for (int i42 = 0; i42 < i29; i42++) {
            i41 += nlgVarArr[i42].a;
        }
        byte[] bArr2 = new byte[i41];
        byte b7 = H.a;
        if (b7 != b4) {
            y74 y74Var2 = y74.b;
            if (b7 != 2) {
                if (b7 == 3) {
                }
            }
            i = 0;
        } else {
            int ordinal = y74Var.ordinal();
            if (ordinal == 0) {
                i = 3;
            }
        }
        int i43 = 0;
        int i44 = 0;
        for (int i45 = 0; i45 < i29; i45++) {
            nlg nlgVar2 = nlgVarArr[i45];
            byte[] bArr3 = (byte[]) nlgVar2.b;
            byte b8 = nlgVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i46 = 0; i46 < length4; i46++) {
                iArr2[i46] = bArr3[i46] & 255;
            }
            int length5 = bArr3.length - b8;
            try {
                int v0 = ((h39) this.a).v0(iArr2, length5);
                if ((v0 << 1) > length5 - i) {
                    qi2 qi2Var = qi2.c;
                    if (ff9.a) {
                        throw new qi2();
                    }
                    throw qi2.c;
                }
                if (v0 > 0) {
                    for (int i47 = 0; i47 < b8; i47++) {
                        bArr3[i47] = (byte) iArr2[i47];
                    }
                }
                i43 += v0;
                System.arraycopy(bArr3, 0, bArr2, i44, b8);
                i44 += b8;
            } catch (ii9 unused) {
                qi2 qi2Var2 = qi2.c;
                if (ff9.a) {
                    throw new qi2();
                }
                throw qi2.c;
            }
        }
        pl0 pl0Var = new pl0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        zl1 zl1Var = null;
        int i48 = -1;
        int i49 = -1;
        while (true) {
            try {
                int a = pl0Var.a();
                jo7 jo7Var2 = jo7.c;
                y74 y74Var3 = y74Var;
                if (a < 4 || (d3 = pl0Var.d(4)) == 0) {
                    jo7Var = jo7Var2;
                } else if (d3 == 1) {
                    jo7Var = jo7.d;
                } else if (d3 == 2) {
                    jo7Var = jo7.e;
                } else if (d3 == 3) {
                    jo7Var = jo7.f;
                } else if (d3 == 4) {
                    jo7Var = jo7.h;
                } else if (d3 == 5) {
                    jo7Var = jo7.s;
                } else if (d3 == 7) {
                    jo7Var = jo7.n;
                } else if (d3 == 8) {
                    jo7Var = jo7.r;
                } else if (d3 == 9) {
                    jo7Var = jo7.w;
                } else {
                    if (d3 != 13) {
                        throw new IllegalArgumentException();
                    }
                    jo7Var = jo7.x;
                }
                int ordinal2 = jo7Var.ordinal();
                int i50 = i43;
                if (ordinal2 != 0) {
                    if (ordinal2 == 3) {
                        if (i48 != -1 || pl0Var.a() < 16) {
                            break;
                        }
                        i48 = pl0Var.d(8);
                        if ((i48 >>> 4) > (i48 & 15)) {
                            throw ft4.a();
                        }
                        i49 = pl0Var.d(8);
                    } else if (ordinal2 == 5) {
                        int d4 = pl0Var.d(8);
                        if ((d4 & 128) != 0) {
                            if ((d4 & ex7.V2) != 128) {
                                if ((d4 & ex7.A3) != 192) {
                                    throw ft4.a();
                                }
                                d2 = ((d4 & 31) << 16) | pl0Var.d(16);
                                if (d2 < 16384 || d2 > 999999) {
                                    break;
                                }
                            } else {
                                d2 = ((d4 & 63) << 8) | pl0Var.d(8);
                                if (d2 < 128) {
                                    throw ft4.a();
                                }
                            }
                        } else {
                            d2 = d4 & ex7.K1;
                        }
                        HashMap hashMap = zl1.d;
                        if (d2 < 0 || d2 >= 900) {
                            break;
                        }
                        zl1 zl1Var2 = (zl1) zl1.d.get(Integer.valueOf(d2));
                        if (zl1Var2 != null) {
                            if (!(zl1Var2.b != null || Charset.isSupported(zl1Var2.name()))) {
                                zl1Var = null;
                                if (zl1Var == null) {
                                    throw ft4.a();
                                }
                            }
                        }
                        zl1Var = zl1Var2;
                        if (zl1Var == null) {
                        }
                    } else if (ordinal2 == 7) {
                        if (z2 || z3) {
                            break;
                        }
                        z2 = true;
                        z4 = true;
                    } else if (ordinal2 == 8) {
                        if (z2 || z3) {
                            break;
                        }
                        int d5 = pl0Var.d(8);
                        if (d5 < 100) {
                            sb.append((char) ((d5 / 10) + 48));
                            sb.append((char) ((d5 % 10) + 48));
                        } else {
                            int i51 = d5 - 100;
                            if ((i51 < 65 || i51 > 90) && (i51 < 97 || i51 > 122)) {
                                break;
                            }
                            sb.append((char) i51);
                        }
                        z2 = true;
                        z5 = true;
                    } else if (ordinal2 != 9) {
                        int d6 = pl0Var.d(jo7Var.a(H));
                        int ordinal3 = jo7Var.ordinal();
                        if (ordinal3 == 1) {
                            rw7.e(pl0Var, sb, d6);
                        } else if (ordinal3 == 2) {
                            rw7.a(pl0Var, sb, d6, z2);
                        } else if (ordinal3 == 4) {
                            rw7.b(pl0Var, sb, d6, zl1Var, arrayList);
                        } else {
                            if (ordinal3 != 6) {
                                throw ft4.a();
                            }
                            rw7.d(pl0Var, sb, d6);
                        }
                        z3 = true;
                    } else {
                        if (pl0Var.d(4) != 1) {
                            throw ft4.a();
                        }
                        rw7.c(pl0Var, sb, pl0Var.d(jo7Var.a(H)));
                        z3 = true;
                    }
                }
                if (jo7Var == jo7Var2) {
                    ac3 ac3Var = new ac3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, y74Var3.toString(), i48, i49, zl1Var != null ? z4 ? 4 : z5 ? 6 : 2 : z4 ? 3 : z5 ? 5 : 1);
                    ac3Var.d = Integer.valueOf(i50);
                    return ac3Var;
                }
                y74Var = y74Var3;
                i43 = i50;
            } catch (IllegalArgumentException unused2) {
                throw ft4.a();
            }
        }
    }

    @Override // id2
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override // do8
    public final void i(dc7 dc7Var) {
        k kVar = ((l) this.a).y0[0];
        if (kVar != null) {
            kVar.b.P0(true);
        }
    }

    @Override // eef
    public final void invalidate() {
        ((pd2) ((gd2) this.a).b).invalidate();
    }

    @Override // id2
    public final boolean j() {
        return true;
    }

    @Override // yd5
    public final int k0() {
        return nm.M(16.0f);
    }

    @Override // id2
    public final zje k2() {
        return null;
    }

    @Override // yd5
    public final int l() {
        return ((ChatAttachAlertPhotoLayout) this.a).d.i4;
    }

    public final void l1(int i, Object obj, e4a e4aVar) {
        sm2 sm2Var = (sm2) this.a;
        sm2Var.A(i, 3);
        e4aVar.g((p3) obj, sm2Var.a);
        sm2Var.A(i, 4);
    }

    @Override // y53
    public final void m0() {
        ((j53) this.a).d.invalidate();
    }

    @Override // id2
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    @Override // id2
    public final void n() {
        a.t();
        boolean z = z21.a;
        a.q();
        f21.u(((ih1) this.a).n.getParentActivity(), z21.g);
    }

    @Override // id2
    public final boolean n1() {
        return false;
    }

    @Override // vob
    public final int o0() {
        return 1;
    }

    @Override // id2
    public final /* synthetic */ boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override // a42
    public final void p0(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((yv1) ((w22) this.a).n1).Mb(arrayList, str, z, i, j, z2);
    }

    @Override // id2
    public final boolean p1(pd2 pd2Var, int i) {
        return false;
    }

    @Override // p5a
    public final void q(int i) {
        nm.h3(new wa2(this, (byte) 7));
    }

    @Override // bc1
    public final String q0() {
        return null;
    }

    @Override // p5a
    public final boolean q1(int i) {
        return true;
    }

    @Override // wd6
    public final boolean s() {
        return false;
    }

    @Override // p5a
    public final sp6 t0() {
        return null;
    }

    @Override // id2
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final synchronized void v1() {
        teb tebVar = (teb) this.a;
        ReentrantLock reentrantLock = tebVar.a;
        reentrantLock.lock();
        try {
            tebVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // id2
    public final String w(long j) {
        return null;
    }

    @Override // cua
    public final void x(boolean z) {
        fo0 fo0Var = ((ru0) this.a).s;
        if (fo0Var != null) {
            fo0Var.a(z, true);
        }
    }

    @Override // id2
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override // wd6
    public final boolean y(float f) {
        return false;
    }

    @Override // id2
    public final int y0() {
        return 0;
    }

    @Override // ue6
    public final void z0(int i, int i2) {
        ((gh9) this.a).q(i, i2);
    }

    @Override // id2
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override // wd6
    public final void B() {
    }

    @Override // id2
    public final void J1() {
    }

    @Override // wd6
    public final void b() {
    }

    @Override // id2
    public final void b1() {
    }

    @Override // id2
    public final void d2() {
    }

    @Override // f91
    public final void dismiss() {
    }

    @Override // vk2
    public final void i0() {
    }

    @Override // y53
    public final void i1() {
    }

    @Override // id2
    public final void i2() {
    }

    @Override // vk2
    public final void n0() {
    }

    @Override // bc1
    public final void onDismiss() {
    }

    @Override // id2
    public final void s0() {
    }

    @Override // id2
    public final void t() {
    }

    @Override // id2
    public final void A(pd2 pd2Var) {
    }

    @Override // y53
    public final void B0(boolean z) {
    }

    @Override // id2
    public final void D1(pd2 pd2Var) {
    }

    @Override // id2
    public final void F(pd2 pd2Var) {
    }

    @Override // id2
    public final void H0(pd2 pd2Var) {
    }

    @Override // p5a
    public final void H1(ArrayList arrayList) {
    }

    @Override // bc1
    public final void N0(yp7 yp7Var) {
    }

    @Override // id2
    public final void O(pd2 pd2Var) {
    }

    @Override // id2
    public final void P1(pd2 pd2Var) {
    }

    @Override // id2
    public final void Q(pd2 pd2Var) {
    }

    @Override // y53
    public final void Q0(boolean z) {
    }

    @Override // id2
    public final void Q1(pd2 pd2Var) {
    }

    @Override // id2
    public final void S(dc7 dc7Var) {
    }

    @Override // id2
    public final void S0(pd2 pd2Var) {
    }

    @Override // id2
    public final void V1(pd2 pd2Var) {
    }

    @Override // id2
    public final void W(int i) {
    }

    @Override // id2
    public final void Y0(pd2 pd2Var) {
    }

    @Override // id2
    public final void c0(dc7 dc7Var) {
    }

    @Override // id2
    public final void c1(pd2 pd2Var) {
    }

    @Override // id2
    public final void d0(String str) {
    }

    @Override // id2
    public final void e1(pd2 pd2Var) {
    }

    @Override // id2
    public final void e2(pd2 pd2Var) {
    }

    @Override // do8
    public final void f0(dc7 dc7Var) {
    }

    @Override // id2
    public final void f1(pd2 pd2Var) {
    }

    @Override // id2
    public final void g0(pd2 pd2Var) {
    }

    @Override // id2
    public final void k1(pd2 pd2Var) {
    }

    @Override // id2
    public final void l2(pd2 pd2Var) {
    }

    @Override // wd6
    public final void o(boolean z) {
    }

    @Override // id2
    public final void p(pd2 pd2Var) {
    }

    @Override // id2
    public final void t1(zb7 zb7Var) {
    }

    @Override // id2
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override // id2
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // id2
    public final void S1(String str, String str2) {
    }

    @Override // id2
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // id2
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override // id2
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vk2
    public final void m(float f, float f2) {
    }

    @Override // id2
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override // id2
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override // id2
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override // id2
    public final void x1(pd2 pd2Var, int i) {
    }

    @Override // id2
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // id2
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // id2
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override // id2
    public final void T0(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void b2(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void j1(pd2 pd2Var, float f, float f2) {
    }

    @Override // vk2
    public final void k(View view, float f, float f2) {
    }

    @Override // id2
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override // vk2
    public final void r1(View view, float f, float f2) {
    }

    @Override // vk2
    public final void v(View view, float f, float f2) {
    }

    @Override // id2
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void z(pd2 pd2Var, float f, float f2) {
    }

    public oag(pr5 pr5Var) {
        ryh.h(pr5Var);
        this.a = pr5Var;
    }

    public oag(Context context) {
        String e;
        teb a = teb.a(context);
        this.a = a;
        a.b();
        String e2 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e2) || (e = a.e(teb.f("googleSignInOptions", e2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e);
        } catch (JSONException unused) {
        }
    }

    public oag(sm2 sm2Var) {
        Charset charset = qy5.a;
        this.a = sm2Var;
        sm2Var.a = this;
    }

    public oag(boolean z) {
        this.a = new AtomicBoolean(z);
    }

    public /* synthetic */ oag(Object obj) {
        this.a = obj;
    }

    public oag(EditText editText) {
        this.a = new ey3(editText);
    }

    @Override // id2
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override // id2
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
    }

    @Override // id2
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // id2
    public final void r0(pd2 pd2Var, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void H(pd2 pd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // id2
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // id2
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}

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
import org.telegram.tlgen.TLMethod_auth_acceptLoginToken;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fxd implements od1, bl6, s03, zu8, b78, fda, u42, hwb, of1, xf2, cl, f14, ji5, hg4, vda, c93, zn6 {
    public static fxd c;
    public static final e45 d;
    public static final f7g e;
    public final /* synthetic */ byte a;
    public final Object b;

    static {
        byte b = 1;
        d = new e45(b);
        e = new f7g(b);
    }

    public fxd(byte b) {
        p8g p8gVar;
        rh7 rh7Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    p8gVar = (p8g) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    p8gVar = e;
                }
                m8g m8gVar = new m8g(f7g.b, p8gVar);
                Charset charset = q7g.a;
                this.b = m8gVar;
                break;
            case 7:
                this.b = new AtomicInteger(0);
                break;
            case 25:
                this.b = new r39((Object) j45.l, (byte) 6);
                break;
            case 27:
                this.b = new ConcurrentHashMap(16);
                break;
            default:
                ge9 ge9Var = ge9.c;
                try {
                    rh7Var = (rh7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    rh7Var = d;
                }
                rh7[] rh7VarArr = {e45.b, rh7Var};
                rx6 rx6Var = new rx6();
                rx6Var.a = rh7VarArr;
                Charset charset2 = l46.a;
                this.b = rx6Var;
                break;
        }
    }

    public static synchronized fxd A1(Context context) {
        fxd D1;
        synchronized (fxd.class) {
            D1 = D1(context.getApplicationContext());
        }
        return D1;
    }

    public static synchronized fxd D1(Context context) {
        fxd fxdVar;
        synchronized (fxd.class) {
            fxdVar = c;
            if (fxdVar == null) {
                fxdVar = new fxd(context);
                c = fxdVar;
            }
        }
        return fxdVar;
    }

    public static fxd b1(int i) {
        Point point = cn.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new fxd(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new fxd(i2, i3, new int[]{i3, i2});
        }
        return (i == 1) == (i2 < i3) ? new fxd(i2, i3, new int[0]) : new fxd(i3, i2, new int[0]);
    }

    @Override // xf2
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        ((fz1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final synchronized void B1() {
        qob qobVar = (qob) this.b;
        ReentrantLock reentrantLock = qobVar.a;
        reentrantLock.lock();
        try {
            qobVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // od1
    public final void C(String str) {
        x8 x8Var = (x8) this.b;
        x8Var.finishFragment(false);
        x44 x44Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) x44Var.b;
        x8 x8Var2 = (x8) x44Var.c;
        String str2 = LaunchActivity.J1;
        ef efVar = new ef(3, null, launchActivity);
        efVar.m0 = false;
        efVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLMethod_auth_acceptLoginToken tLMethod_auth_acceptLoginToken = new TLMethod_auth_acceptLoginToken();
        tLMethod_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(tLMethod_auth_acceptLoginToken, new q34(efVar, x8Var2, (byte) 14));
    }

    @Override // bl6
    public final void D0(int i, int i2) {
        ((zo9) this.b).q(i, i2);
    }

    @Override // ji5
    public final void E0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).T.drawChild(canvas, view, j);
    }

    @Override // xf2
    public final boolean G() {
        return false;
    }

    @Override // xf2
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // vda
    public final mv6 H0() {
        byte b = this.a;
        return null;
    }

    @Override // xf2
    public final cv8 H1() {
        return null;
    }

    @Override // xf2
    public final boolean I() {
        return false;
    }

    @Override // zu8
    public final TextureView J() {
        return null;
    }

    @Override // xf2
    public final boolean J1(long j) {
        return false;
    }

    @Override // u42
    public final boolean K() {
        return false;
    }

    @Override // od1
    public final boolean L(String str, hd1 hd1Var) {
        return false;
    }

    @Override // bl6
    public final void M(int i, int i2) {
        ((zo9) this.b).p(i, i2);
    }

    @Override // xf2
    public final int N() {
        return 0;
    }

    @Override // u42
    public final boolean N0() {
        return false;
    }

    @Override // xf2
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override // xf2
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override // xf2
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // xf2
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override // xf2
    public final iy1 R() {
        return null;
    }

    @Override // xf2
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        return false;
    }

    @Override // xf2
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override // bl6
    public final void W0(int i, int i2) {
        ((zo9) this.b).n(i, i2, null);
    }

    @Override // xf2
    public final boolean X() {
        return false;
    }

    @Override // xf2
    public final CharacterStyle Y(eg2 eg2Var) {
        return null;
    }

    @Override // fda
    public final boolean Y0(int i, View view) {
        return false;
    }

    @Override // hwb
    public final void a0(long j, int i, tm8 tm8Var) {
        ob1 ob1Var = (ob1) this.b;
        if (ob1Var.b == null) {
            tm8Var.run();
        }
        ob1Var.b.post(tm8Var);
    }

    @Override // xf2
    public final boolean b() {
        return false;
    }

    @Override // xf2
    public final boolean b0() {
        return false;
    }

    @Override // ji5
    public final int c(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // fda
    public final void d(int i, boolean z) {
        kr0 kr0Var = ((dr0) this.b).d;
        kr0Var.h0 = i;
        kr0Var.R0(true);
    }

    @Override // xf2
    public final boolean e1() {
        return false;
    }

    @Override // xf2
    public final boolean e2(int i) {
        return false;
    }

    @Override // xf2
    public final boolean f() {
        return true;
    }

    @Override // ji5
    public final int f0() {
        return cn.M(16.0f);
    }

    @Override // xf2
    public final /* synthetic */ boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override // xf2
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        return false;
    }

    @Override // zn6
    public final void g() {
        nb3 nb3Var = (nb3) this.b;
        nb3Var.F.g();
        IOException iOException = nb3Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // xf2
    public final boolean g1(eg2 eg2Var, int i) {
        return false;
    }

    @Override // xf2
    public final n6c h2() {
        return null;
    }

    @Override // ji5
    public final int i() {
        return ((ChatAttachAlertPhotoLayout) this.b).d.i4;
    }

    @Override // xf2
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    @Override // vda
    public final boolean i1(int i) {
        switch (this.a) {
            case 21:
                break;
            default:
                if (i != ((lfa) this.b).h0) {
                }
                break;
        }
        return true;
    }

    @Override // xf2
    public final void j() {
        a.t();
        boolean z = g41.a;
        a.q();
        m31.u(((xi1) this.b).n.getParentActivity(), g41.g);
    }

    @Override // b78
    public final void k1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        wl0 wl0Var = (wl0) this.b;
        if (charSequence != null) {
            if (wl0Var.S()) {
                wl0Var.X(charSequence);
            }
            hm0 hm0Var = wl0Var.p0;
            px7 px7Var = hm0Var.q;
            if (px7Var == null) {
                px7Var = new px7();
                hm0Var.q = px7Var;
            }
            hm0.f(px7Var, null);
        }
    }

    @Override // vda
    public final void l(int i) {
        switch (this.a) {
            case 21:
                cn.g3(new mg2(this, (byte) 6));
                break;
            default:
                lfa lfaVar = (lfa) this.b;
                lfaVar.H0--;
                lfaVar.i0 = i;
                if (lfaVar.j0 != i) {
                    lfaVar.s.clear();
                }
                if (lfaVar.k0 != i) {
                    lfaVar.M.clear();
                }
                lfaVar.R = true;
                pp3 pp3Var = lfaVar.Y;
                if (pp3Var != null) {
                    pp3Var.d(lfaVar.H0 > 0, true);
                }
                lfaVar.f();
                pp3 pp3Var2 = lfaVar.Y;
                if (pp3Var2 != null) {
                    pp3Var2.c();
                    break;
                }
                break;
        }
    }

    @Override // vda
    public final void l1(ArrayList arrayList) {
        switch (this.a) {
            case 21:
                break;
            default:
                lfa lfaVar = (lfa) this.b;
                for (int i = 0; i < arrayList.size(); i++) {
                    lfaVar.N.add(((uda) arrayList.get(i)).a);
                }
                pp3 pp3Var = lfaVar.Y;
                if (pp3Var != null) {
                    pp3Var.d(lfaVar.H0 > 0, false);
                }
                lfaVar.f();
                break;
        }
    }

    @Override // ji5
    public final void m(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).i0.k(canvas, f, f2, f3, f4, z);
    }

    @Override // xf2
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw jx4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ef3 n(vq4 vq4Var) {
        lu7 lu7Var;
        tb4 tb4Var;
        int i;
        int d2;
        int d3;
        vzc A = vq4Var.A();
        tb4 tb4Var2 = vq4Var.z().a;
        kx4 z = vq4Var.z();
        vzc A2 = vq4Var.A();
        int i2 = j19.G(8)[z.b];
        mm0 mm0Var = (mm0) vq4Var.b;
        int i3 = mm0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (ax2.a(i2, i5, i6)) {
                    mm0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = A2.a << 2;
        int i9 = i8 + 17;
        int i10 = A2.d;
        mm0 mm0Var2 = new mm0(i9, i9);
        mm0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        mm0Var2.d(i11, 0, 8, 9);
        mm0Var2.d(0, i11, 9, 8);
        int[] iArr = A2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    mm0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        mm0Var2.d(6, 9, 1, i8);
        mm0Var2.d(9, 6, i8, 1);
        if (A2.a > 6) {
            int i19 = i8 + 6;
            mm0Var2.d(i19, 0, 3, 6);
            mm0Var2.d(0, i19, 6, 3);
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
                    if (!mm0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (mm0Var.b(i30, i26)) {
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
            throw jx4.a();
        }
        if (i10 != A.d) {
            qf8.d();
            return null;
        }
        e8e e8eVar = A.c[tb4Var2.ordinal()];
        uzc[] uzcVarArr = (uzc[]) e8eVar.b;
        byte b = e8eVar.a;
        int i32 = 0;
        for (uzc uzcVar : uzcVarArr) {
            i32 += uzcVar.a;
        }
        e8e[] e8eVarArr = new e8e[i32];
        int i33 = 0;
        for (uzc uzcVar2 : uzcVarArr) {
            int i34 = 0;
            while (i34 < uzcVar2.a) {
                byte b2 = uzcVar2.b;
                e8eVarArr[i33] = new e8e(b2, new byte[b + b2]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) e8eVarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) e8eVarArr[i35].b).length != length2) {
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
                ((byte[]) e8eVarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) e8eVarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z3 = false;
        int length3 = ((byte[]) e8eVarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) e8eVarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += e8eVarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            e8e e8eVar2 = e8eVarArr[i48];
            byte[] bArr3 = (byte[]) e8eVar2.b;
            byte b3 = e8eVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int b4 = ((r39) this.b).b(iArr2, bArr3.length - b3);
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
            } catch (bq9 unused) {
                ll2 ll2Var = ll2.c;
                if (um9.a) {
                    throw new ll2();
                }
                throw ll2.c;
            }
        }
        nm0 nm0Var = new nm0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z4 = false;
        boolean z5 = false;
        pn1 pn1Var = null;
        while (true) {
            try {
                int a = nm0Var.a();
                lu7 lu7Var2 = lu7.c;
                if (a < 4 || (d3 = nm0Var.d(4)) == 0) {
                    lu7Var = lu7Var2;
                } else if (d3 == 1) {
                    lu7Var = lu7.d;
                } else if (d3 == 2) {
                    lu7Var = lu7.e;
                } else if (d3 == 3) {
                    lu7Var = lu7.f;
                } else if (d3 == 4) {
                    lu7Var = lu7.h;
                } else if (d3 == 5) {
                    lu7Var = lu7.s;
                } else if (d3 == 7) {
                    lu7Var = lu7.n;
                } else if (d3 == 8) {
                    lu7Var = lu7.r;
                } else if (d3 == 9) {
                    lu7Var = lu7.w;
                } else {
                    if (d3 != 13) {
                        throw new IllegalArgumentException();
                    }
                    lu7Var = lu7.x;
                }
                int ordinal = lu7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        tb4Var = tb4Var2;
                        i = 1;
                        if (nm0Var.a() < 16) {
                            throw jx4.a();
                        }
                        i54 = nm0Var.d(8);
                        i55 = nm0Var.d(8);
                    } else if (ordinal == 5) {
                        tb4Var = tb4Var2;
                        i = 1;
                        int d4 = nm0Var.d(8);
                        if ((d4 & 128) == 0) {
                            d2 = d4 & j38.K1;
                        } else if ((d4 & j38.V2) == 128) {
                            d2 = ((d4 & 63) << 8) | nm0Var.d(8);
                        } else {
                            if ((d4 & j38.A3) != 192) {
                                throw jx4.a();
                            }
                            d2 = ((d4 & 31) << 16) | nm0Var.d(16);
                        }
                        HashMap hashMap = pn1.c;
                        if (d2 < 0 || d2 >= 900) {
                            break;
                        }
                        pn1Var = (pn1) pn1.c.get(Integer.valueOf(d2));
                        if (pn1Var == null) {
                            throw jx4.a();
                        }
                    } else if (ordinal == 7) {
                        tb4Var = tb4Var2;
                        i = 1;
                        z4 = true;
                        z3 = true;
                    } else if (ordinal == 8) {
                        tb4Var = tb4Var2;
                        i = 1;
                        z4 = true;
                        z5 = true;
                    } else if (ordinal != 9) {
                        int d5 = nm0Var.d(lu7Var.a(A));
                        int ordinal2 = lu7Var.ordinal();
                        tb4Var = tb4Var2;
                        if (ordinal2 == 1) {
                            ty6.e(nm0Var, sb, d5);
                        } else if (ordinal2 == 2) {
                            ty6.a(nm0Var, sb, d5, z4);
                        } else if (ordinal2 == 4) {
                            ty6.b(nm0Var, sb, d5, pn1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw jx4.a();
                            }
                            ty6.d(nm0Var, sb, d5);
                        }
                    } else {
                        tb4Var = tb4Var2;
                        int d6 = nm0Var.d(4);
                        int d7 = nm0Var.d(lu7Var.a(A));
                        i = 1;
                        if (d6 == 1) {
                            ty6.c(nm0Var, sb, d7);
                        }
                    }
                    if (lu7Var != lu7Var2) {
                        ef3 ef3Var = new ef3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, tb4Var.toString(), i54, i55, pn1Var != null ? z3 ? 4 : z5 ? 6 : 2 : z3 ? 3 : z5 ? 5 : i);
                        ef3Var.d = Integer.valueOf(i47);
                        return ef3Var;
                    }
                    tb4Var2 = tb4Var;
                } else {
                    tb4Var = tb4Var2;
                }
                i = 1;
                if (lu7Var != lu7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw jx4.a();
            }
        }
    }

    public final void n1() {
        ((i01) this.b).q0 = false;
    }

    public final int p(boolean z) {
        a52 a52Var = (a52) this.b;
        int i = a52Var.o() ? a52Var.F3 : a52Var.E3;
        if (i <= 0) {
            i = pq7.e1().getInt(a52Var.o() ? "kbd_height_land3" : "kbd_height", cn.M(200.0f));
        }
        int i2 = i + a52Var.W.e;
        if (z) {
            i2 += cn.M(200.0f);
        }
        int i3 = a52Var.k0;
        if (i3 <= 0) {
            return i2;
        }
        g14 i0 = a52Var.i0();
        return Math.max(cn.M(100.0f), Math.min(i2, ((i3 - a52Var.W.c) - a52Var.N0()) - (i0 != null ? i0.getMeasuredHeight() : 0)));
    }

    @Override // xf2
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // c93
    public final void q0() {
        ((n83) this.b).d.invalidate();
    }

    @Override // hwb
    public final boolean r(long j, int i, int i2, int i3, iwb iwbVar) {
        ob1 ob1Var = (ob1) this.b;
        if (ob1Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= ob1Var.b.getChildCount()) {
                    break;
                }
                View childAt = ob1Var.b.getChildAt(i4);
                if (childAt instanceof lb1) {
                    lb1 lb1Var = (lb1) childAt;
                    if (lb1Var.n != null) {
                        for (int i5 = 0; i5 < lb1Var.n.size(); i5++) {
                            ArrayList arrayList = ((mb1) lb1Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = lb1Var.n.keyAt(i5);
                                ob1Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) lb1Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    iwbVar.c = imageReceiver;
                                    wg0 wg0Var = ob1Var.m0;
                                    if (wg0Var == null) {
                                        wg0Var = new wg0(this, (byte) 27);
                                        ob1Var.m0 = wg0Var;
                                    }
                                    iwbVar.e = wg0Var;
                                    iwbVar.a = lb1Var;
                                    iwbVar.g = ob1Var.fragmentView;
                                    iwbVar.h = cn.M(36.0f);
                                    iwbVar.i = ob1Var.fragmentView.getBottom();
                                    iwbVar.b = null;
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

    @Override // xf2
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override // xf2
    public final String s(long j) {
        return null;
    }

    @Override // xf2
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override // zu8
    public final void t(fi7 fi7Var) {
        m mVar = ((o) this.b).y0[0];
        if (mVar != null) {
            mVar.b.P0(true);
        }
    }

    @Override // xf2
    public final int t0() {
        return 0;
    }

    @Override // xf2
    public final boolean t1() {
        return false;
    }

    @Override // u42
    public final void u(o1 o1Var) {
        int i;
        i = ((e) ((g71) this.b)).currentAccount;
        j38.f(i).d(o1Var);
    }

    @Override // vda
    public final mv6 u0() {
        byte b = this.a;
        return null;
    }

    @Override // hg4
    public final void v0(float f, int i) {
        vc2 vc2Var = (vc2) this.b;
        vc2Var.c.setLayerType(0, null);
        if (f == 0.0f && !vc2Var.S) {
            vc2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                vc2Var.I.setFocusableInTouchMode(false);
            }
        }
        j38.e().k(j38.m1, 512);
    }

    public final void v1(ko1 ko1Var) {
        ((i01) this.b).J0 = ko1Var;
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        ((vc2) this.b).q0(f);
    }

    @Override // od1
    public final String w0() {
        return null;
    }

    public final void w1() {
        ((i01) this.b).show();
    }

    @Override // bl6
    public final void x(int i, int i2) {
        ((zo9) this.b).j(i, i2);
    }

    @Override // xf2
    public final boolean x0(long j) {
        return false;
    }

    @Override // xf2
    public final boolean y1(co coVar) {
        return false;
    }

    public final void z1(int i, Object obj, jca jcaVar) {
        op2 op2Var = (op2) this.b;
        op2Var.A(i, 3);
        jcaVar.g((p3) obj, op2Var.a);
        op2Var.A(i, 4);
    }

    @Override // xf2
    public final void R0() {
    }

    @Override // c93
    public final void a1() {
    }

    @Override // xf2
    public final void a2() {
    }

    @Override // fda
    public final void e() {
    }

    @Override // xf2
    public final void g2() {
    }

    @Override // u42
    public final void h0() {
    }

    @Override // u42
    public final void k0() {
    }

    @Override // xf2
    public final void o0() {
    }

    @Override // od1
    public final void onDismiss() {
    }

    @Override // xf2
    public final void q() {
    }

    @Override // xf2
    public final void x1() {
    }

    private final void m1(ArrayList arrayList) {
    }

    @Override // u42
    public final void B0(TLRPC.User user) {
    }

    @Override // xf2
    public final void C0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void E(eg2 eg2Var) {
    }

    @Override // xf2
    public final void E1(eg2 eg2Var) {
    }

    @Override // c93
    public final void F0(boolean z) {
    }

    @Override // xf2
    public final void G1(eg2 eg2Var) {
    }

    @Override // od1
    public final void K0(bw7 bw7Var) {
    }

    @Override // xf2
    public final void L0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void M1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void O(eg2 eg2Var) {
    }

    @Override // xf2
    public final void P0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void Q(eg2 eg2Var) {
    }

    @Override // xf2
    public final void S(fi7 fi7Var) {
    }

    @Override // xf2
    public final void S0(eg2 eg2Var) {
    }

    @Override // c93
    public final void U0(boolean z) {
    }

    @Override // xf2
    public final void V0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void W(int i) {
    }

    @Override // xf2
    public final void X0(eg2 eg2Var) {
    }

    @Override // zu8
    public final void Z(fi7 fi7Var) {
    }

    @Override // fda
    public final void a(float f) {
    }

    @Override // xf2
    public final void b2(eg2 eg2Var) {
    }

    @Override // xf2
    public final void c0(fi7 fi7Var) {
    }

    @Override // xf2
    public final void d0(String str) {
    }

    @Override // xf2
    public final void d1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void g0(eg2 eg2Var) {
    }

    @Override // hwb
    public final void h(boolean z) {
    }

    @Override // xf2
    public final void i2(eg2 eg2Var) {
    }

    @Override // xf2
    public final void j1(ci7 ci7Var) {
    }

    @Override // xf2
    public final void k(eg2 eg2Var) {
    }

    @Override // xf2
    public final void s1(eg2 eg2Var) {
    }

    @Override // u42
    public final void y0(Object obj) {
    }

    @Override // xf2
    public final void z(eg2 eg2Var) {
    }

    @Override // xf2
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override // xf2
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // xf2
    public final void I1(String str, String str2) {
    }

    @Override // xf2
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // xf2
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // xf2
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override // xf2
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override // xf2
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override // xf2
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // xf2
    public final void o1(eg2 eg2Var, int i) {
    }

    @Override // xf2
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override // xf2
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    @Override // xf2
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override // xf2
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // xf2
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // xf2
    public final void M0(eg2 eg2Var, float f, float f2) {
    }

    @Override // xf2
    public final void Z1(eg2 eg2Var, float f, float f2) {
    }

    @Override // xf2
    public final void c1(eg2 eg2Var, float f, float f2) {
    }

    @Override // xf2
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override // xf2
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override // xf2
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override // xf2
    public final void v(eg2 eg2Var, float f, float f2) {
    }

    public fxd(Context context) {
        String e2;
        this.a = (byte) 0;
        qob a = qob.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(qob.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public fxd(op2 op2Var) {
        this.a = (byte) 22;
        Charset charset = l46.a;
        this.b = op2Var;
        op2Var.a = this;
    }

    public fxd(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        h46[] h46VarArr = new h46[(iArr.length / 2) + 1];
        this.b = h46VarArr;
        h46 h46Var = new h46(i, i2);
        int i3 = 0;
        h46VarArr[0] = h46Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((h46[]) this.b)[i4] = new h46(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public /* synthetic */ fxd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fxd(TextView textView) {
        this.a = (byte) 29;
        this.b = new c64(textView);
    }

    public fxd(Context context, h8c h8cVar) {
        this.a = (byte) 12;
        i01 i01Var = new i01(1, h8cVar, context, false);
        this.b = i01Var;
        i01Var.E();
    }

    @Override // xf2
    public final void V(eg2 eg2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // xf2
    public final void n0(eg2 eg2Var, float f, float f2, boolean z) {
    }

    @Override // xf2
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // xf2
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // xf2
    public final void F(eg2 eg2Var, int i, float f, float f2, boolean z) {
    }

    @Override // xf2
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // xf2
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // xf2
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // u42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // xf2
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // u42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}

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
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class mnd implements vb1, af6, hy2, no8, p08, v5a, o22, mob, ud1, rd2, bk, mx3, sc5, nb4, l6a, q63, yh6, e8a {
    public static mnd c;
    public static final dz4 d;
    public static final vxf e;
    public final /* synthetic */ byte a;
    public final Object b;

    static {
        byte b = 1;
        d = new dz4(b);
        e = new vxf(b);
    }

    public mnd(byte b) {
        fzf fzfVar;
        rb7 rb7Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    fzfVar = (fzf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    fzfVar = e;
                }
                czf czfVar = new czf(vxf.b, fzfVar);
                Charset charset = gyf.a;
                this.b = czfVar;
                break;
            case 7:
                this.b = new AtomicInteger(0);
                break;
            case 25:
                this.b = new en4((Object) iz4.l, (byte) 29);
                break;
            default:
                q79 q79Var = q79.c;
                try {
                    rb7Var = (rb7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    rb7Var = d;
                }
                rb7[] rb7VarArr = {dz4.b, rb7Var};
                pr6 pr6Var = new pr6();
                pr6Var.a = rb7VarArr;
                Charset charset2 = my5.a;
                this.b = pr6Var;
                break;
        }
    }

    public static mnd S0(int i) {
        Point point = bm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new mnd(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new mnd(i2, i3, new int[]{i3, i2});
        }
        return (i == 1) == (i2 < i3) ? new mnd(i2, i3, new int[0]) : new mnd(i3, i2, new int[0]);
    }

    public static synchronized mnd l1(Context context) {
        mnd u1;
        synchronized (mnd.class) {
            u1 = u1(context.getApplicationContext());
        }
        return u1;
    }

    public static synchronized mnd u1(Context context) {
        mnd mndVar;
        synchronized (mnd.class) {
            mndVar = c;
            if (mndVar == null) {
                mndVar = new mnd(context);
                c = mndVar;
            }
        }
        return mndVar;
    }

    @Override // sc5
    public final int A() {
        return bm.M(16.0f);
    }

    @Override // rd2
    public final boolean A0(yd2 yd2Var) {
        return false;
    }

    @Override // rd2
    public final int B0() {
        return 0;
    }

    @Override // no8
    public final TextureView D() {
        return null;
    }

    @Override // vb1
    public final String D0() {
        return null;
    }

    @Override // rd2
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        s11.u(yd2Var.getContext(), str);
    }

    @Override // rd2
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        ((cx1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // rd2
    public final boolean F1() {
        return false;
    }

    @Override // rd2
    public final boolean G0(long j) {
        return false;
    }

    @Override // v5a
    public final boolean H0(int i, View view) {
        byte b = this.a;
        return false;
    }

    @Override // o22
    public final boolean I() {
        return false;
    }

    @Override // o22
    public final boolean I0() {
        return false;
    }

    @Override // vb1
    public final boolean J(String str, ob1 ob1Var) {
        return false;
    }

    @Override // af6
    public final void K(int i, int i2) {
        ((gi9) this.b).p(i, i2);
    }

    @Override // af6
    public final void K0(int i, int i2) {
        ((gi9) this.b).n(i, i2, null);
    }

    @Override // rd2
    public final boolean K1(bn bnVar) {
        return false;
    }

    @Override // e8a
    public final void M(ii3 ii3Var) {
        ((om3) this.b).d5(ii3Var);
    }

    @Override // l6a
    public final boolean M1(int i) {
        return true;
    }

    @Override // rd2
    public final boolean N() {
        return false;
    }

    @Override // l6a
    public final kp6 N0() {
        return null;
    }

    @Override // rd2
    public final boolean P() {
        return false;
    }

    @Override // p08
    public final void P0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        kk0 kk0Var = (kk0) this.b;
        if (charSequence != null) {
            if (kk0Var.S()) {
                kk0Var.X(charSequence);
            }
            vk0 vk0Var = kk0Var.m0;
            hr7 hr7Var = vk0Var.q;
            if (hr7Var == null) {
                hr7Var = new hr7();
                vk0Var.q = hr7Var;
            }
            vk0.f(hr7Var, null);
        }
    }

    @Override // rd2
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // q63
    public final void S() {
        ((b63) this.b).d.invalidate();
    }

    @Override // rd2
    public final int U() {
        return 0;
    }

    @Override // rd2
    public final qo8 V1() {
        return null;
    }

    @Override // rd2
    public final int W(yd2 yd2Var) {
        return 0;
    }

    @Override // rd2
    public final String X0(yd2 yd2Var) {
        return null;
    }

    @Override // rd2
    public final boolean X1(long j) {
        return false;
    }

    @Override // rd2
    public final jw1 Y() {
        return null;
    }

    @Override // rd2
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // v5a
    public final void a(float f) {
        switch (this.a) {
            case 11:
                break;
            default:
                vi3 vi3Var = (vi3) this.b;
                ui3[] ui3VarArr = vi3Var.f;
                if (f != 1.0f || ui3VarArr[1].getVisibility() == 0) {
                    if (vi3Var.r) {
                        ui3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                        ui3VarArr[1].setTranslationX(ui3VarArr[0].getMeasuredWidth() - (f * ui3VarArr[0].getMeasuredWidth()));
                    } else {
                        ui3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                        ui3VarArr[1].setTranslationX((f * ui3VarArr[0].getMeasuredWidth()) - ui3VarArr[0].getMeasuredWidth());
                    }
                    if (f == 1.0f) {
                        ui3 ui3Var = ui3VarArr[0];
                        ui3VarArr[0] = ui3VarArr[1];
                        ui3VarArr[1] = ui3Var;
                        ui3Var.setVisibility(8);
                        break;
                    }
                }
                break;
        }
    }

    @Override // rd2
    public final boolean b() {
        return false;
    }

    @Override // v5a
    public final void c(int i, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                sp0 sp0Var = ((lp0) obj).d;
                sp0Var.e0 = i;
                sp0Var.K0(true);
                break;
            default:
                vi3 vi3Var = (vi3) obj;
                ui3[] ui3VarArr = vi3Var.f;
                if (ui3VarArr[0].f != i) {
                    vi3Var.x = i == vi3Var.e.getFirstTabId();
                    ui3 ui3Var = ui3VarArr[1];
                    ui3Var.f = i;
                    ui3Var.setVisibility(0);
                    vi3Var.s0(true);
                    vi3Var.r = z;
                    break;
                }
                break;
        }
    }

    @Override // sc5
    public final int d(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // v5a
    public final void e() {
        byte b = this.a;
    }

    @Override // rd2
    public final boolean e0() {
        return false;
    }

    @Override // rd2
    public final boolean e2(fc7 fc7Var) {
        return true;
    }

    @Override // yh6
    public final void f() {
        y83 y83Var = (y83) this.b;
        y83Var.F.f();
        IOException iOException = y83Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // rd2
    public final CharacterStyle f0(yd2 yd2Var) {
        return null;
    }

    public final void f1() {
        ((ry0) this.b).n0 = false;
    }

    @Override // e8a
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((om3) this.b).finishPreviewFragment();
        }
    }

    @Override // no8
    public final void g(fc7 fc7Var) {
        m mVar = ((o) this.b).v0[0];
        if (mVar != null) {
            mVar.b.P0(true);
        }
    }

    @Override // mob
    public final void g0(long j, int i, fg8 fg8Var) {
        v91 v91Var = (v91) this.b;
        if (v91Var.b == null) {
            fg8Var.run();
        }
        v91Var.b.post(fg8Var);
    }

    @Override // rd2
    public final boolean h0() {
        return false;
    }

    public final void h1(nm1 nm1Var) {
        ((ry0) this.b).G0 = nm1Var;
    }

    @Override // rd2
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override // rd2
    public final boolean i() {
        return true;
    }

    public final void i1() {
        ((ry0) this.b).show();
    }

    @Override // sc5
    public final int j() {
        return ((ChatAttachAlertPhotoLayout) this.b).d.f4;
    }

    @Override // rd2
    public final boolean j2(yd2 yd2Var) {
        return false;
    }

    @Override // rd2
    public final void k() {
        a.t();
        boolean z = l21.a;
        a.q();
        s11.u(((ch1) this.b).n.getParentActivity(), l21.g);
    }

    public final void k1(int i, Object obj, z4a z4aVar) {
        hn2 hn2Var = (hn2) this.b;
        hn2Var.A(i, 3);
        z4aVar.g((p3) obj, hn2Var.a);
        hn2Var.A(i, 4);
    }

    @Override // sc5
    public final void l(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).f0.k(canvas, f, f2, f3, f4, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw js4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lc3 m(sl4 sl4Var) {
        ko7 ko7Var;
        o74 o74Var;
        int i;
        int d2;
        int d3;
        nrc C = sl4Var.C();
        o74 o74Var2 = sl4Var.B().a;
        ks4 B = sl4Var.B();
        nrc C2 = sl4Var.C();
        int i2 = vu8.G(8)[B.b];
        al0 al0Var = (al0) sl4Var.b;
        int i3 = al0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (xu2.a(i2, i5, i6)) {
                    al0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = C2.a << 2;
        int i9 = i8 + 17;
        int i10 = C2.d;
        al0 al0Var2 = new al0(i9, i9);
        al0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        al0Var2.d(i11, 0, 8, 9);
        al0Var2.d(0, i11, 9, 8);
        int[] iArr = C2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    al0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        al0Var2.d(6, 9, 1, i8);
        al0Var2.d(9, 6, i8, 1);
        if (C2.a > 6) {
            int i19 = i8 + 6;
            al0Var2.d(i19, 0, 3, 6);
            al0Var2.d(0, i19, 6, 3);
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
                    if (!al0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (al0Var.b(i30, i26)) {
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
            throw js4.a();
        }
        if (i10 != C.d) {
            ze8.h();
            return null;
        }
        syd sydVar = C.c[o74Var2.ordinal()];
        mrc[] mrcVarArr = (mrc[]) sydVar.b;
        byte b = sydVar.a;
        int i32 = 0;
        for (mrc mrcVar : mrcVarArr) {
            i32 += mrcVar.a;
        }
        syd[] sydVarArr = new syd[i32];
        int i33 = 0;
        for (mrc mrcVar2 : mrcVarArr) {
            int i34 = 0;
            while (i34 < mrcVar2.a) {
                byte b2 = mrcVar2.b;
                sydVarArr[i33] = new syd(b2, new byte[b + b2]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) sydVarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) sydVarArr[i35].b).length != length2) {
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
                ((byte[]) sydVarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) sydVarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) sydVarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) sydVarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += sydVarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            syd sydVar2 = sydVarArr[i48];
            byte[] bArr3 = (byte[]) sydVar2.b;
            byte b3 = sydVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int F = ((en4) this.b).F(iArr2, bArr3.length - b3);
                for (int i51 = 0; i51 < b3; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += F;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b3) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (ij9 unused) {
                fj2 fj2Var = fj2.c;
                if (ag9.a) {
                    throw new fj2();
                }
                throw fj2.c;
            }
        }
        bl0 bl0Var = new bl0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        sl1 sl1Var = null;
        while (true) {
            try {
                int a = bl0Var.a();
                ko7 ko7Var2 = ko7.c;
                if (a < 4 || (d3 = bl0Var.d(4)) == 0) {
                    ko7Var = ko7Var2;
                } else if (d3 == 1) {
                    ko7Var = ko7.d;
                } else if (d3 == 2) {
                    ko7Var = ko7.e;
                } else if (d3 == 3) {
                    ko7Var = ko7.f;
                } else if (d3 == 4) {
                    ko7Var = ko7.h;
                } else if (d3 == 5) {
                    ko7Var = ko7.s;
                } else if (d3 == 7) {
                    ko7Var = ko7.n;
                } else if (d3 == 8) {
                    ko7Var = ko7.r;
                } else if (d3 == 9) {
                    ko7Var = ko7.w;
                } else {
                    if (d3 != 13) {
                        throw new IllegalArgumentException();
                    }
                    ko7Var = ko7.x;
                }
                int ordinal = ko7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        o74Var = o74Var2;
                        i = 1;
                        if (bl0Var.a() < 16) {
                            throw js4.a();
                        }
                        i54 = bl0Var.d(8);
                        i55 = bl0Var.d(8);
                    } else if (ordinal == 5) {
                        o74Var = o74Var2;
                        i = 1;
                        int d4 = bl0Var.d(8);
                        if ((d4 & 128) == 0) {
                            d2 = d4 & xw7.K1;
                        } else if ((d4 & xw7.V2) == 128) {
                            d2 = ((d4 & 63) << 8) | bl0Var.d(8);
                        } else {
                            if ((d4 & xw7.A3) != 192) {
                                throw js4.a();
                            }
                            d2 = ((d4 & 31) << 16) | bl0Var.d(16);
                        }
                        HashMap hashMap = sl1.c;
                        if (d2 < 0 || d2 >= 900) {
                            break;
                        }
                        sl1Var = (sl1) sl1.c.get(Integer.valueOf(d2));
                        if (sl1Var == null) {
                            throw js4.a();
                        }
                    } else if (ordinal == 7) {
                        o74Var = o74Var2;
                        i = 1;
                        z3 = true;
                        z2 = true;
                    } else if (ordinal == 8) {
                        o74Var = o74Var2;
                        i = 1;
                        z3 = true;
                        z4 = true;
                    } else if (ordinal != 9) {
                        int d5 = bl0Var.d(ko7Var.a(C));
                        int ordinal2 = ko7Var.ordinal();
                        o74Var = o74Var2;
                        if (ordinal2 == 1) {
                            rs6.e(bl0Var, sb, d5);
                        } else if (ordinal2 == 2) {
                            rs6.a(bl0Var, sb, d5, z3);
                        } else if (ordinal2 == 4) {
                            rs6.b(bl0Var, sb, d5, sl1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw js4.a();
                            }
                            rs6.d(bl0Var, sb, d5);
                        }
                    } else {
                        o74Var = o74Var2;
                        int d6 = bl0Var.d(4);
                        int d7 = bl0Var.d(ko7Var.a(C));
                        i = 1;
                        if (d6 == 1) {
                            rs6.c(bl0Var, sb, d7);
                        }
                    }
                    if (ko7Var != ko7Var2) {
                        lc3 lc3Var = new lc3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, o74Var.toString(), i54, i55, sl1Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        lc3Var.d = Integer.valueOf(i47);
                        return lc3Var;
                    }
                    o74Var2 = o74Var;
                } else {
                    o74Var = o74Var2;
                }
                i = 1;
                if (ko7Var != ko7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw js4.a();
            }
        }
    }

    @Override // l6a
    public final kp6 m1() {
        return null;
    }

    @Override // e8a
    public final void n(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((om3) this.b).movePreviewFragment(f);
        }
    }

    public final synchronized void n1() {
        vgb vgbVar = (vgb) this.b;
        ReentrantLock reentrantLock = vgbVar.a;
        reentrantLock.lock();
        try {
            vgbVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // nb4
    public final void o0(float f, int i) {
        qa2 qa2Var = (qa2) this.b;
        qa2Var.c.setLayerType(0, null);
        if (f == 0.0f && !qa2Var.P) {
            qa2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                qa2Var.F.setFocusableInTouchMode(false);
            }
        }
        xw7.e().k(xw7.m1, 512);
    }

    public final int p(boolean z) {
        u22 u22Var = (u22) this.b;
        int i = u22Var.o() ? u22Var.C3 : u22Var.B3;
        if (i <= 0) {
            i = pk7.d1().getInt(u22Var.o() ? "kbd_height_land3" : "kbd_height", bm.M(200.0f));
        }
        int i2 = i + u22Var.T.e;
        if (z) {
            i2 += bm.M(200.0f);
        }
        int i3 = u22Var.h0;
        if (i3 <= 0) {
            return i2;
        }
        nx3 i0 = u22Var.i0();
        return Math.max(bm.M(100.0f), Math.min(i2, ((i3 - u22Var.T.c) - u22Var.N0()) - (i0 != null ? i0.getMeasuredHeight() : 0)));
    }

    @Override // rd2
    public final boolean p0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override // l6a
    public final void q(int i) {
        bm.g3(new pe2(this, (byte) 5));
    }

    @Override // rd2
    public final boolean q1() {
        return false;
    }

    @Override // sc5
    public final void r0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).Q.drawChild(canvas, view, j);
    }

    @Override // rd2
    public final /* synthetic */ boolean r1(fc7 fc7Var) {
        return xr1.a(fc7Var);
    }

    @Override // o22
    public final void s(p1 p1Var) {
        int i;
        i = ((e) ((m51) this.b)).currentAccount;
        xw7.f(i).d(p1Var);
    }

    @Override // rd2
    public final boolean s1(yd2 yd2Var, int i) {
        return false;
    }

    @Override // rd2
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // af6
    public final void u(int i, int i2) {
        ((gi9) this.b).j(i, i2);
    }

    @Override // rd2
    public final boolean u2(int i) {
        return false;
    }

    @Override // mob
    public final boolean v(long j, int i, int i2, int i3, nob nobVar) {
        v91 v91Var = (v91) this.b;
        if (v91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= v91Var.b.getChildCount()) {
                    break;
                }
                View childAt = v91Var.b.getChildAt(i4);
                if (childAt instanceof s91) {
                    s91 s91Var = (s91) childAt;
                    if (s91Var.n != null) {
                        for (int i5 = 0; i5 < s91Var.n.size(); i5++) {
                            ArrayList arrayList = ((t91) s91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = s91Var.n.keyAt(i5);
                                v91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) s91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    nobVar.c = imageReceiver;
                                    mh0 mh0Var = v91Var.j0;
                                    if (mh0Var == null) {
                                        mh0Var = new mh0(this, (byte) 25);
                                        v91Var.j0 = mh0Var;
                                    }
                                    nobVar.e = mh0Var;
                                    nobVar.a = s91Var;
                                    nobVar.g = v91Var.fragmentView;
                                    nobVar.h = bm.M(36.0f);
                                    nobVar.i = v91Var.fragmentView.getBottom();
                                    nobVar.b = null;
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

    @Override // rd2
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        return false;
    }

    @Override // rd2
    public final String w(long j) {
        return null;
    }

    @Override // vb1
    public final void x(String str) {
        x8 x8Var = (x8) this.b;
        x8Var.finishFragment(false);
        t64 t64Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) t64Var.b;
        x8 x8Var2 = (x8) t64Var.c;
        String str2 = LaunchActivity.G1;
        de deVar = new de(3, null, launchActivity);
        deVar.j0 = false;
        deVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLMethod_auth_acceptLoginToken tLMethod_auth_acceptLoginToken = new TLMethod_auth_acceptLoginToken();
        tLMethod_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tLMethod_auth_acceptLoginToken, new oz3(deVar, x8Var2, (byte) 14));
    }

    @Override // rd2
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // rd2
    public final ryb x2() {
        return null;
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        ((qa2) this.b).j0(f);
    }

    @Override // af6
    public final void y0(int i, int i2) {
        ((gi9) this.b).q(i, i2);
    }

    private final void W0() {
    }

    private final void d1() {
    }

    @Override // rd2
    public final void J1() {
    }

    @Override // q63
    public final void O0() {
    }

    @Override // o22
    public final void Q() {
    }

    @Override // o22
    public final void T() {
    }

    @Override // rd2
    public final void a1() {
    }

    @Override // vb1
    public final void onDismiss() {
    }

    @Override // rd2
    public final void q2() {
    }

    @Override // rd2
    public final void t() {
    }

    @Override // rd2
    public final void w0() {
    }

    @Override // rd2
    public final void w2() {
    }

    private final void T0(float f) {
    }

    @Override // rd2
    public final void C(yd2 yd2Var) {
    }

    @Override // q63
    public final void C0(boolean z) {
    }

    @Override // rd2
    public final void E1(yd2 yd2Var) {
    }

    @Override // vb1
    public final void F0(wp7 wp7Var) {
    }

    @Override // rd2
    public final void H(yd2 yd2Var) {
    }

    @Override // rd2
    public final void L0(yd2 yd2Var) {
    }

    @Override // q63
    public final void M0(boolean z) {
    }

    @Override // no8
    public final void R(fc7 fc7Var) {
    }

    @Override // rd2
    public final void S1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void U0(yd2 yd2Var) {
    }

    @Override // rd2
    public final void U1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void V(yd2 yd2Var) {
    }

    @Override // rd2
    public final void X(yd2 yd2Var) {
    }

    @Override // rd2
    public final void Y0(yd2 yd2Var) {
    }

    @Override // rd2
    public final void Z(fc7 fc7Var) {
    }

    @Override // rd2
    public final void a2(yd2 yd2Var) {
    }

    @Override // rd2
    public final void b1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void d0(int i) {
    }

    @Override // rd2
    public final void e1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void g1(yd2 yd2Var) {
    }

    @Override // mob
    public final void h(boolean z) {
    }

    @Override // rd2
    public final void i0(fc7 fc7Var) {
    }

    @Override // o22
    public final void j0(Object obj) {
    }

    @Override // rd2
    public final void k0(String str) {
    }

    @Override // l6a
    public final void k2(ArrayList arrayList) {
    }

    @Override // rd2
    public final void n0(yd2 yd2Var) {
    }

    @Override // rd2
    public final void o(yd2 yd2Var) {
    }

    @Override // rd2
    public final void p1(yd2 yd2Var) {
    }

    @Override // rd2
    public final void r2(yd2 yd2Var) {
    }

    @Override // o22
    public final void u0(TLRPC.User user) {
    }

    @Override // rd2
    public final void v1(cc7 cc7Var) {
    }

    @Override // rd2
    public final void y2(yd2 yd2Var) {
    }

    @Override // rd2
    public final void A1(yd2 yd2Var, int i) {
    }

    @Override // rd2
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
    }

    @Override // rd2
    public final void J0(yd2 yd2Var, boolean z) {
    }

    @Override // rd2
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // rd2
    public final void W1(String str, String str2) {
    }

    @Override // rd2
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // rd2
    public final void b0(yd2 yd2Var, n68 n68Var) {
    }

    @Override // rd2
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // rd2
    public final void l0(yd2 yd2Var, int i) {
    }

    @Override // rd2
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // rd2
    public final void t1(yd2 yd2Var, boolean z) {
    }

    @Override // rd2
    public final void z0(yd2 yd2Var, long j) {
    }

    @Override // rd2
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // rd2
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // rd2
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // rd2
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override // rd2
    public final void V0(yd2 yd2Var, float f, float f2) {
    }

    @Override // rd2
    public final void o1(yd2 yd2Var, float f, float f2) {
    }

    @Override // rd2
    public final void p2(yd2 yd2Var, float f, float f2) {
    }

    @Override // rd2
    public final void s0(yd2 yd2Var, int i, int i2) {
    }

    @Override // rd2
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // rd2
    public final void z(yd2 yd2Var, float f, float f2) {
    }

    public mnd(Context context) {
        String e2;
        this.a = (byte) 0;
        vgb a = vgb.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(vgb.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public mnd(hn2 hn2Var) {
        this.a = (byte) 22;
        Charset charset = my5.a;
        this.b = hn2Var;
        hn2Var.a = this;
    }

    public mnd(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        iy5[] iy5VarArr = new iy5[(iArr.length / 2) + 1];
        this.b = iy5VarArr;
        iy5 iy5Var = new iy5(i, i2);
        int i3 = 0;
        iy5VarArr[0] = iy5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((iy5[]) this.b)[i4] = new iy5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public /* synthetic */ mnd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mnd(Context context, k0c k0cVar) {
        this.a = (byte) 12;
        ry0 ry0Var = new ry0(1, k0cVar, context, false);
        this.b = ry0Var;
        ry0Var.F();
    }

    @Override // rd2
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // rd2
    public final void c0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // rd2
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // rd2
    public final void v0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override // rd2
    public final void L(yd2 yd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // rd2
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // rd2
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // rd2
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // o22
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // rd2
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // o22
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}

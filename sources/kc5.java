// default package

import android.content.ComponentName;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kc5 implements vk6, qqa, df1, ag4, ud8, m60, ike, z23, yr9, zp8, xca, nme, hwd, ene, nw9, sz9, hx9 {
    public final /* synthetic */ byte a;
    public Object b;

    public kc5() {
        this.a = (byte) 21;
        this.b = new g4a((byte) 28);
    }

    public static boolean W0(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    public static String h1(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    @Override // df1
    public final FrameLayout A() {
        return ((bt8) this.b).Y1.i0;
    }

    @Override // sz9
    public final void A0() {
        ey9 ey9Var = (ey9) this.b;
        ey9Var.M0();
        jo3 jo3Var = ey9Var.C0;
        if (jo3Var == null) {
            return;
        }
        jo3Var.setLocked(ey9Var.r0());
    }

    @Override // df1
    public final krd B() {
        return ((bt8) this.b).v1;
    }

    @Override // yr9
    public final void B0() {
        qub qubVar = (qub) this.b;
        qubVar.h0.a.g();
        qubVar.H0.setViewHidden(false);
    }

    @Override // hwd
    public final void C(long j, boolean z) {
        n39 n39Var = (n39) this.b;
        if (!z) {
            n39Var.m(j);
            return;
        }
        rle rleVar = n39Var.e;
        if (rleVar != null) {
            rleVar.p0(j, true);
            return;
        }
        if (n39Var.i()) {
            n39Var.I.m(j, true);
            return;
        }
        rle rleVar2 = n39Var.H;
        if (rleVar2 != null) {
            rleVar2.p0(j, false);
        }
    }

    @Override // hwd
    public final void C0(float f, int i) {
        ArrayList arrayList;
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null || (arrayList = urbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((urb) n39Var.d.T.get(i)).P = f;
    }

    @Override // nw9
    public final void C1() {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null) {
                    uz9 uz9Var = oz9Var.a;
                    iy9 iy9Var = uz9Var.U3;
                    if (iy9Var != null) {
                        iy9Var.g();
                    }
                    uz9Var.s3.onContentChanged();
                    break;
                }
                break;
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null) {
                    uz9 uz9Var2 = nz9Var.a;
                    iy9 iy9Var2 = uz9Var2.U3;
                    if (iy9Var2 != null) {
                        iy9Var2.g();
                    }
                    uz9Var2.s3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // m60
    public final void D() {
        ((d07) this.b).q1 = true;
    }

    @Override // z23
    public final void D0(w23 w23Var) {
        rz7 rz7Var = (rz7) this.b;
        rz7Var.w1 = true;
        String str = w23Var.c;
        rz7Var.G1.setText(str);
        rz7Var.C0(str, w23Var);
        rz7Var.w1 = false;
        an.i3(new c57(this, (byte) 20), 300L);
        rz7Var.I1.requestFocus();
        qz7 qz7Var = rz7Var.I1;
        qz7Var.setSelection(qz7Var.length());
    }

    @Override // hwd
    public final void D1(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.E = f;
        urbVar.j = true;
        n39Var.w(true);
    }

    @Override // df1
    public final jf1 E() {
        return ((bt8) this.b).W();
    }

    @Override // sz9
    public final void E0(rz9 rz9Var, View view) {
        ey9 ey9Var = (ey9) this.b;
        y66 K = y66.K(ey9Var, view);
        K.h0 = true;
        ey9Var.B0 = h0a.c(K, ey9Var, ey9Var.getParentActivity(), ey9Var.getResourceProvider(), rz9Var, false);
    }

    @Override // nw9
    public final qpd F0() {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null) {
                    return oz9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null) {
                    return nz9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // hx9
    public final void G(ix9 ix9Var, int i, int i2) {
        cz9 cz9Var;
        qpd textSelectionHelper;
        c3a c3aVar = (c3a) this.b;
        if (c3aVar.K || i == i2 || (cz9Var = c3aVar.I) == null || (textSelectionHelper = cz9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == c3aVar) {
            return;
        }
        c3aVar.post(new a21((Object) this, (Object) ix9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // vk6
    public final void G0(int i, int i2) {
        ((to9) this.b).q(i, i2);
    }

    @Override // hwd
    public final void G1(float f, int i) {
        ArrayList arrayList;
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null || (arrayList = urbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((urb) n39Var.d.T.get(i)).W = f;
    }

    @Override // yr9
    public final void H() {
        wb wbVar = ((qub) this.b).t0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // hwd
    public final void H0(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.P = f;
        n39Var.b();
    }

    @Override // ene
    public final int I(View view) {
        return ap9.y(view) - ((ViewGroup.MarginLayoutParams) ((bp9) view.getLayoutParams())).topMargin;
    }

    @Override // m60
    public final void I0() {
        xd4 xd4Var = ((d07) this.b).b0;
        if (xd4Var != null) {
            xd4Var.a();
        }
    }

    @Override // yr9
    public final void J() {
        qub qubVar = (qub) this.b;
        if (qubVar.G0) {
            qubVar.G0 = false;
        } else {
            qubVar.O0.b(1);
            qubVar.s((p31) p31.a.get(0));
        }
    }

    @Override // df1
    public final void J0(long j) {
        td4 td4Var;
        PhotoViewer photoViewer = ((bt8) this.b).Y1;
        rle rleVar = photoViewer.J2;
        if (rleVar == null || (td4Var = rleVar.d) == null || !td4Var.c0()) {
            return;
        }
        photoViewer.J2.o0(j);
    }

    @Override // m60
    public final void K() {
        xd4 xd4Var = ((d07) this.b).b0;
        if (xd4Var != null) {
            xd4Var.a.m0 = true;
        }
    }

    @Override // df1
    public final void K0(db4 db4Var) {
        ((bt8) this.b).n0(db4Var);
    }

    @Override // sz9
    public final void L(int i) {
        ((ey9) this.b).y0(74, i);
    }

    @Override // yr9
    public final void L0() {
        qub qubVar = (qub) this.b;
        if (qubVar.n0 != null) {
            qubVar.x0(null, true);
        }
        qubVar.H0.setViewHidden(true);
    }

    @Override // hx9
    public final boolean M(ix9 ix9Var) {
        return false;
    }

    @Override // m60
    public final void M0(long j, int i, long j2) {
        sa7 sa7Var = ((d07) this.b).e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new c60((Object) sa7Var, i, j, j2, (byte) 0));
        }
    }

    @Override // df1
    public final jf1 N() {
        lb6 lb6Var = ((bt8) this.b).D0;
        for (int i = 0; i < lb6Var.getChildCount(); i++) {
            if (lb6Var.getChildAt(i) instanceof jf1) {
                return (jf1) lb6Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // nw9
    public final void N0(CharSequence charSequence) {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null && charSequence != null && charSequence.length() > 0) {
                    oz9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null && charSequence != null && charSequence.length() > 0) {
                    nz9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // ud8
    public final void N1(float f) {
        at8 at8Var = (at8) this.b;
        rn8.e(at8Var.a).k("-1", f);
        at8Var.e.setBrushSize(f);
    }

    @Override // sz9
    public final void O() {
        ey9 ey9Var = (ey9) this.b;
        iz9 iz9Var = ey9Var.T.y3;
        ey9Var.K0((iz9Var != null && iz9Var.w() && ey9Var.T.N4()) ? 1 : 0, true);
        ey9Var.L0();
        ey9Var.J0();
    }

    public final void O0(StringBuilder sb, Iterator it) {
        dw3 dw3Var = (dw3) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(dw3.c(entry.getKey()));
            sb.append("=");
            sb.append(dw3.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) dw3Var.a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(dw3.c(entry2.getKey()));
                sb.append("=");
                sb.append(dw3.c(entry2.getValue()));
            }
        }
    }

    @Override // ene
    public final View O1(int i) {
        return ((ap9) this.b).q(i);
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        ((bk6) this.b).c(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05d9 A[Catch: cl2 | dx4 -> 0x0668, TryCatch #4 {cl2 | dx4 -> 0x0668, blocks: (B:296:0x05bf, B:297:0x05d5, B:299:0x05d9, B:300:0x05dc, B:302:0x05e0, B:304:0x05ea, B:306:0x05f0, B:311:0x05f5), top: B:295:0x05bf }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sh8 P0(sa7 sa7Var) {
        int i;
        kq4 kq4Var;
        kq4 kq4Var2;
        kq4 kq4Var3;
        float f;
        float f2;
        fl flVar;
        float f3;
        float f4;
        float f5;
        byte b;
        sv9[] sv9VarArr;
        cl2 cl2Var;
        jm0 jm0Var;
        int i2;
        we3 we3Var;
        int i3;
        yhg yhgVar;
        sh8 sh8Var;
        ArrayList arrayList;
        String str;
        int i4;
        double d;
        double abs;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        g4a g4aVar = (g4a) this.b;
        jm0 jm0Var2 = (jm0) sa7Var.c;
        if (jm0Var2 == null) {
            jm0Var2 = ((ta7) sa7Var.b).G();
            sa7Var.c = jm0Var2;
        }
        kb5 kb5Var = new kb5(jm0Var2);
        int i11 = 0;
        mq4 mq4Var = new mq4(jm0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) mq4Var.c;
        int i12 = jm0Var2.b;
        int i13 = jm0Var2.a;
        int i14 = (i12 * 3) / 388;
        int i15 = 3;
        if (i14 < 3) {
            i14 = 3;
        }
        char c = 5;
        int[] iArr = new int[5];
        int i16 = i14 - 1;
        boolean z = false;
        while (true) {
            char c2 = c;
            int i17 = -1;
            i = i15;
            int i18 = 4;
            if (i16 >= i12 || z) {
                break;
            }
            int i19 = i11;
            int c3 = jm0Var2.c(i11, i16, i11);
            int i20 = i19;
            while (true) {
                if (c3 < i13) {
                    int c4 = jm0Var2.c(c3, i16, i17);
                    iArr[i19] = c4 - c3;
                    if (i19 != i18) {
                        i5 = i18;
                        i6 = i20;
                        if (c4 != i13) {
                            i7 = i19 + 1;
                            int c5 = jm0Var2.c(c4, i16, i6);
                            iArr[i7] = c5 - c4;
                            i19 = i7 + 1;
                            c3 = c5;
                            i18 = i5;
                            i17 = -1;
                            i20 = 0;
                        }
                    } else if (c4 == i13) {
                        if (mq4.o(iArr) && mq4Var.s(i16, i13, iArr)) {
                            i14 = iArr[i20];
                            if (mq4Var.a) {
                                z = mq4Var.t();
                            }
                        }
                    } else if (mq4.o(iArr) && mq4Var.s(i16, c4, iArr)) {
                        if (!mq4Var.a) {
                            if (arrayList2.size() > 1) {
                                int size = arrayList2.size();
                                int i21 = i20;
                                kq4 kq4Var4 = null;
                                while (true) {
                                    if (i21 >= size) {
                                        i8 = i18;
                                        i9 = 2;
                                        i10 = i20;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i21);
                                    i21++;
                                    i8 = i18;
                                    kq4 kq4Var5 = (kq4) obj;
                                    int i22 = size;
                                    if (kq4Var5.d >= 2) {
                                        if (kq4Var4 != null) {
                                            mq4Var.a = true;
                                            i9 = 2;
                                            i10 = ((int) (Math.abs(kq4Var4.a - kq4Var5.a) - Math.abs(kq4Var4.b - kq4Var5.b))) / 2;
                                            break;
                                        }
                                        kq4Var4 = kq4Var5;
                                    }
                                    i18 = i8;
                                    size = i22;
                                }
                            } else {
                                i8 = i18;
                                i10 = i20;
                                i9 = 2;
                            }
                            if (i10 > iArr[i9]) {
                                i16 += (i10 - r8) - 2;
                                i14 = i9;
                                break;
                            }
                        } else {
                            z = mq4Var.t();
                            i8 = i18;
                            i9 = 2;
                        }
                        int i23 = i20;
                        i19 = i23;
                        i20 = i19;
                        c3 = jm0Var2.c(c4, i16, i23);
                        i14 = i9;
                        i18 = i8;
                        i17 = -1;
                    } else {
                        i5 = i18;
                        i6 = i20;
                        iArr[i6] = iArr[2];
                        iArr[1] = iArr[i];
                        iArr[2] = iArr[i5];
                        i7 = i;
                        int c52 = jm0Var2.c(c4, i16, i6);
                        iArr[i7] = c52 - c4;
                        i19 = i7 + 1;
                        c3 = c52;
                        i18 = i5;
                        i17 = -1;
                        i20 = 0;
                    }
                }
            }
            i16 += i14;
            c = c2;
            i15 = i;
            i11 = 0;
        }
        int size2 = arrayList2.size();
        if (size2 < i) {
            throw m28.a();
        }
        int size3 = arrayList2.size();
        int i24 = 0;
        int i25 = 0;
        while (i25 < size3) {
            Object obj2 = arrayList2.get(i25);
            i25++;
            if (((kq4) obj2).d >= 2) {
                i24++;
            }
        }
        if (i24 >= 3 || size2 > 25) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((kq4) it.next()).d < 2) {
                    it.remove();
                }
            }
        }
        Collections.sort(arrayList2, mq4.e);
        kq4[] kq4VarArr = new kq4[3];
        int i26 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i27 = 2; i26 < arrayList2.size() - i27; i27 = 2) {
            kq4 kq4Var6 = (kq4) arrayList2.get(i26);
            float f6 = kq4Var6.c;
            i26++;
            int i28 = i26;
            while (i28 < arrayList2.size() - 1) {
                kq4 kq4Var7 = (kq4) arrayList2.get(i28);
                double I = mq4.I(kq4Var6, kq4Var7);
                i28++;
                for (int i29 = i28; i29 < arrayList2.size(); i29++) {
                    kq4 kq4Var8 = (kq4) arrayList2.get(i29);
                    if (kq4Var8.c <= 1.4f * f6) {
                        double I2 = mq4.I(kq4Var7, kq4Var8);
                        double I3 = mq4.I(kq4Var6, kq4Var8);
                        if (I < I2) {
                            if (I2 <= I3) {
                                I3 = I2;
                                I2 = I3;
                            } else if (I >= I3) {
                                d = I3;
                                I3 = I;
                                abs = Math.abs(I2 - (d * 2.0d)) + Math.abs(I2 - (I3 * 2.0d));
                                if (abs >= d2) {
                                    kq4VarArr[0] = kq4Var6;
                                    kq4VarArr[1] = kq4Var7;
                                    kq4VarArr[2] = kq4Var8;
                                    d2 = abs;
                                }
                            }
                            d = I;
                            abs = Math.abs(I2 - (d * 2.0d)) + Math.abs(I2 - (I3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (I2 < I3) {
                                d = I2;
                                if (I < I3) {
                                    I2 = I3;
                                    I3 = I;
                                    abs = Math.abs(I2 - (d * 2.0d)) + Math.abs(I2 - (I3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = I3;
                                I3 = I2;
                            }
                            I2 = I;
                            abs = Math.abs(I2 - (d * 2.0d)) + Math.abs(I2 - (I3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw m28.a();
        }
        float a = sv9.a(kq4VarArr[0], kq4VarArr[1]);
        float a2 = sv9.a(kq4VarArr[1], kq4VarArr[2]);
        float a3 = sv9.a(kq4VarArr[0], kq4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            kq4Var = kq4VarArr[0];
            kq4Var2 = kq4VarArr[1];
            kq4Var3 = kq4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            kq4Var = kq4VarArr[2];
            kq4Var2 = kq4VarArr[0];
            kq4Var3 = kq4VarArr[1];
        } else {
            kq4Var = kq4VarArr[1];
            kq4Var2 = kq4VarArr[0];
            kq4Var3 = kq4VarArr[2];
        }
        float f7 = kq4Var.a;
        float f8 = kq4Var.b;
        if (de9.d(kq4Var2.a, f7, kq4Var3.b - f8, (kq4Var2.b - f8) * (kq4Var3.a - f7)) < 0.0f) {
            kq4 kq4Var9 = kq4Var3;
            kq4Var3 = kq4Var2;
            kq4Var2 = kq4Var9;
        }
        kq4VarArr[0] = kq4Var2;
        kq4VarArr[1] = kq4Var;
        kq4VarArr[2] = kq4Var3;
        float O0 = kb5Var.O0(kq4Var, kq4Var3);
        float f9 = kq4Var.a;
        float f10 = kq4Var3.b;
        float f11 = kq4Var3.a;
        float O02 = kb5Var.O0(kq4Var, kq4Var2);
        float f12 = kq4Var2.b;
        float f13 = kq4Var2.a;
        float f14 = (O02 + O0) / 2.0f;
        if (Float.isNaN(f14) || f14 < 1.0f) {
            throw m28.a();
        }
        float a4 = sv9.a(kq4Var, kq4Var3) / f14;
        int i30 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = sv9.a(kq4Var, kq4Var2) / f14;
        int i31 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i30) / 2;
        int i32 = i31 + 7;
        int i33 = i32 & 3;
        if (i33 == 0) {
            i32 = i31 + 8;
        } else if (i33 == 2) {
            i32 = i31 + 6;
        } else if (i33 == 3) {
            i32 = i31 + 5;
        }
        int i34 = i32;
        int[] iArr2 = bje.e;
        if (i34 % 4 != 1) {
            throw dx4.a();
        }
        try {
            bje c6 = bje.c((i34 - 17) / 4);
            int i35 = (c6.a << 2) + 10;
            if (c6.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i35);
                int z2 = (int) kl4.z(f15, f9, f17, f9);
                int z3 = (int) kl4.z(f16, f8, f17, f8);
                f = f9;
                for (int i36 = 4; i36 <= 16; i36 <<= 1) {
                    try {
                        flVar = kb5Var.P0(f14, i36, z2, z3);
                        break;
                    } catch (m28 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            flVar = null;
            float f18 = i34 - 3.5f;
            if (flVar != null) {
                f3 = flVar.a;
                f4 = flVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = kq4Var.a;
            float f21 = kq4Var.b;
            float f22 = kq4Var3.a;
            float f23 = kq4Var3.b;
            float f24 = kq4Var2.a;
            float f25 = kq4Var2.b;
            tn8 a6 = tn8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            fl flVar2 = flVar;
            float f26 = a6.e;
            float f27 = a6.i;
            float f28 = f26 * f27;
            float f29 = a6.f;
            float f30 = a6.h;
            float f31 = f28 - (f29 * f30);
            float f32 = a6.g;
            float f33 = f29 * f32;
            float f34 = a6.d;
            float f35 = f33 - (f34 * f27);
            float f36 = (f34 * f30) - (f26 * f32);
            float f37 = a6.c;
            float f38 = f37 * f30;
            float f39 = a6.b;
            float f40 = f38 - (f39 * f27);
            float f41 = a6.a;
            float f42 = (f27 * f41) - (f37 * f32);
            float f43 = (f32 * f39) - (f30 * f41);
            float f44 = (f39 * f29) - (f37 * f26);
            float f45 = (f37 * f34) - (f29 * f41);
            float f46 = (f41 * f26) - (f39 * f34);
            tn8 a7 = tn8.a(f20, f21, f22, f23, f3, f19, f24, f25);
            float f47 = a7.a;
            float f48 = a7.d;
            float f49 = a7.g;
            float f50 = (f49 * f44) + (f48 * f40) + (f47 * f31);
            float f51 = (f49 * f45) + (f48 * f42) + (f47 * f35);
            float f52 = (f49 * f46) + (f48 * f43) + (f47 * f36);
            float f53 = a7.b;
            float f54 = a7.e;
            float f55 = a7.h;
            float f56 = (f55 * f44) + (f54 * f40) + (f53 * f31);
            float f57 = (f55 * f45) + (f54 * f42) + (f53 * f35);
            float f58 = (f55 * f46) + (f54 * f43) + (f53 * f36);
            float f59 = a7.c;
            float f60 = a7.f;
            float f61 = a7.i;
            float f62 = (f44 * f61) + (f40 * f60) + (f31 * f59);
            float f63 = (f45 * f61) + (f42 * f60) + (f35 * f59);
            float f64 = (f61 * f46) + (f60 * f43) + (f59 * f36);
            if (i34 <= 0 || i34 <= 0) {
                throw m28.a();
            }
            jm0 jm0Var3 = new jm0(i34, i34);
            int[] iArr3 = jm0Var3.d;
            int i37 = jm0Var3.c;
            int i38 = i34 << 1;
            kq4 kq4Var10 = kq4Var;
            float[] fArr = new float[i38];
            int i39 = 0;
            while (i39 < i34) {
                int i40 = i34;
                float f65 = i39 + 0.5f;
                float f66 = (f51 * f65) + f52;
                int i41 = i39;
                float f67 = (f57 * f65) + f58;
                float f68 = (f63 * f65) + f64;
                kq4 kq4Var11 = kq4Var2;
                int i42 = i38 - 1;
                kq4 kq4Var12 = kq4Var3;
                float f69 = f52;
                float f70 = 0.5f;
                int i43 = 0;
                while (i43 < i42) {
                    int i44 = i43;
                    float f71 = 1.0f / ((f62 * f70) + f68);
                    fArr[i44] = ayb.A(f50, f70, f66, f71);
                    fArr[i44 + 1] = ayb.A(f56, f70, f67, f71);
                    i43 = i44 + 2;
                    f70 += 1.0f;
                }
                int i45 = jm0Var2.b;
                int i46 = 0;
                boolean z4 = true;
                while (i46 < i42 && z4) {
                    int i47 = (int) fArr[i46];
                    int i48 = i46 + 1;
                    int i49 = i46;
                    int i50 = (int) fArr[i48];
                    int i51 = i42;
                    if (i47 < -1 || i47 > i13 || i50 < -1 || i50 > i45) {
                        throw m28.a();
                    }
                    if (i47 == -1) {
                        fArr[i49] = 0.0f;
                    } else if (i47 == i13) {
                        fArr[i49] = i13 - 1;
                    } else {
                        z4 = false;
                        if (i50 != -1) {
                            fArr[i48] = 0.0f;
                        } else if (i50 == i45) {
                            fArr[i48] = i45 - 1;
                        } else {
                            i46 = i49 + 2;
                            i42 = i51;
                        }
                        z4 = true;
                        i46 = i49 + 2;
                        i42 = i51;
                    }
                    z4 = true;
                    if (i50 != -1) {
                    }
                    z4 = true;
                    i46 = i49 + 2;
                    i42 = i51;
                }
                int i52 = i38 - 2;
                boolean z5 = true;
                while (i52 >= 0 && z5) {
                    int i53 = (int) fArr[i52];
                    int i54 = i52 + 1;
                    int i55 = (int) fArr[i54];
                    int i56 = i52;
                    if (i53 < -1 || i53 > i13 || i55 < -1 || i55 > i45) {
                        throw m28.a();
                    }
                    if (i53 == -1) {
                        fArr[i56] = 0.0f;
                    } else if (i53 == i13) {
                        fArr[i56] = i13 - 1;
                    } else {
                        z5 = false;
                        if (i55 != -1) {
                            fArr[i54] = 0.0f;
                        } else if (i55 == i45) {
                            fArr[i54] = i45 - 1;
                        } else {
                            i52 = i56 - 2;
                        }
                        z5 = true;
                        i52 = i56 - 2;
                    }
                    z5 = true;
                    if (i55 != -1) {
                    }
                    z5 = true;
                    i52 = i56 - 2;
                }
                int i57 = i41 * i37;
                int i58 = 0;
                int i59 = 0;
                int i60 = 0;
                while (i58 < i38) {
                    try {
                        int i61 = i38;
                        if (jm0Var2.b((int) fArr[i58], (int) fArr[i58 + 1])) {
                            i59 |= 1 << i60;
                        }
                        if ((i60 & 31) == 31) {
                            iArr3[(i60 >>> 5) + i57] = i59;
                            i59 = 0;
                        }
                        i58 += 2;
                        i60++;
                        i38 = i61;
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw m28.a();
                    }
                }
                int i62 = i38;
                if (i59 != 0) {
                    iArr3[i57 + ((i40 - 1) >>> 5)] = i59;
                }
                i39 = i41 + 1;
                i34 = i40;
                kq4Var2 = kq4Var11;
                kq4Var3 = kq4Var12;
                f52 = f69;
                i38 = i62;
            }
            kq4 kq4Var13 = kq4Var2;
            kq4 kq4Var14 = kq4Var3;
            if (flVar2 == null) {
                b = 3;
                sv9VarArr = new sv9[]{kq4Var13, kq4Var10, kq4Var14};
            } else {
                b = 3;
                sv9VarArr = new sv9[]{kq4Var13, kq4Var10, kq4Var14, flVar2};
            }
            sv9[] sv9VarArr2 = sv9VarArr;
            mq4 mq4Var2 = new mq4(jm0Var3, b);
            try {
                we3Var = g4aVar.y(mq4Var2);
            } catch (cl2 e) {
                cl2Var = e;
                e = null;
                try {
                    mq4Var2.C();
                    mq4Var2.c = null;
                    mq4Var2.d = null;
                    mq4Var2.a = true;
                    mq4Var2.B();
                    mq4Var2.A();
                    jm0Var = (jm0) mq4Var2.b;
                    i2 = 0;
                    while (i2 < jm0Var.a) {
                        int i63 = i2 + 1;
                        for (int i64 = i63; i64 < jm0Var.b; i64++) {
                            if (jm0Var.b(i2, i64) != jm0Var.b(i64, i2)) {
                                jm0Var.a(i64, i2);
                                jm0Var.a(i2, i64);
                            }
                        }
                        i2 = i63;
                    }
                    we3 y = g4aVar.y(mq4Var2);
                    y.e = new yhg();
                    we3Var = y;
                    i3 = we3Var.f;
                    yhgVar = we3Var.e;
                    if (yhgVar != null) {
                    }
                    sh8Var = new sh8(we3Var.a, sv9VarArr2);
                    arrayList = we3Var.b;
                    if (arrayList != null) {
                    }
                    str = we3Var.c;
                    if (str != null) {
                    }
                    if (i3 >= 0) {
                        sh8Var.W(rv9.d, Integer.valueOf(i4));
                        sh8Var.W(rv9.e, Integer.valueOf(i3));
                    }
                    sh8Var.W(rv9.c, we3Var.d);
                    sh8Var.W(rv9.f, "]Q" + ((int) we3Var.h));
                    return sh8Var;
                } catch (cl2 | dx4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw cl2Var;
                }
            } catch (dx4 e2) {
                e = e2;
                cl2Var = null;
                mq4Var2.C();
                mq4Var2.c = null;
                mq4Var2.d = null;
                mq4Var2.a = true;
                mq4Var2.B();
                mq4Var2.A();
                jm0Var = (jm0) mq4Var2.b;
                i2 = 0;
                while (i2 < jm0Var.a) {
                }
                we3 y2 = g4aVar.y(mq4Var2);
                y2.e = new yhg();
                we3Var = y2;
                i3 = we3Var.f;
                yhgVar = we3Var.e;
                if (yhgVar != null) {
                }
                sh8Var = new sh8(we3Var.a, sv9VarArr2);
                arrayList = we3Var.b;
                if (arrayList != null) {
                }
                str = we3Var.c;
                if (str != null) {
                }
                if (i3 >= 0) {
                }
                sh8Var.W(rv9.c, we3Var.d);
                sh8Var.W(rv9.f, "]Q" + ((int) we3Var.h));
                return sh8Var;
            }
            i3 = we3Var.f;
            yhgVar = we3Var.e;
            if (yhgVar != null) {
                yhgVar.getClass();
                if (sv9VarArr2.length >= 3) {
                    sv9 sv9Var = sv9VarArr2[0];
                    sv9VarArr2[0] = sv9VarArr2[2];
                    sv9VarArr2[2] = sv9Var;
                }
            }
            sh8Var = new sh8(we3Var.a, sv9VarArr2);
            arrayList = we3Var.b;
            if (arrayList != null) {
                sh8Var.W(rv9.a, arrayList);
            }
            str = we3Var.c;
            if (str != null) {
                sh8Var.W(rv9.b, str);
            }
            if (i3 >= 0 && (i4 = we3Var.g) >= 0) {
                sh8Var.W(rv9.d, Integer.valueOf(i4));
                sh8Var.W(rv9.e, Integer.valueOf(i3));
            }
            sh8Var.W(rv9.c, we3Var.d);
            sh8Var.W(rv9.f, "]Q" + ((int) we3Var.h));
            return sh8Var;
        } catch (IllegalArgumentException unused4) {
            throw dx4.a();
        }
    }

    public final boolean Q0(String str) {
        String U0 = U0(str);
        return "1".equals(U0) || Boolean.parseBoolean(U0);
    }

    @Override // hx9
    public final boolean Q1(boolean z) {
        return false;
    }

    @Override // df1
    public final long R() {
        return ((bt8) this.b).getCaptionsVideoPosition();
    }

    public final Integer R0(String str) {
        String U0 = U0(str);
        if (TextUtils.isEmpty(U0)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(U0));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + h1(str) + "(" + U0 + ") into an int");
            return null;
        }
    }

    @Override // hwd
    public final void R1(float f) {
        urb urbVar = ((n39) this.b).d;
        if (urbVar == null) {
            return;
        }
        urbVar.a0 = f;
        urbVar.j = true;
    }

    @Override // hwd
    public final void S() {
        n39 n39Var = (n39) this.b;
        n39Var.s(null, null, true);
        lvb lvbVar = ((bvb) n39Var).G0;
        bvb bvbVar = lvbVar.b1;
        if (bvbVar != null) {
            bvbVar.s(null, null, true);
        }
        qub qubVar = lvbVar.z1;
        if (qubVar != null) {
            qubVar.h0();
        }
        cvb cvbVar = lvbVar.g1;
        if (cvbVar != null) {
            cvbVar.setHasRoundVideo(false);
        }
        urb urbVar = lvbVar.O1;
        if (urbVar != null) {
            File file = urbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                urbVar = lvbVar.O1;
                urbVar.o0 = null;
            }
            if (urbVar.p0 != null) {
                try {
                    new File(lvbVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                lvbVar.O1.p0 = null;
            }
        }
    }

    public final JSONArray S0(String str) {
        String U0 = U0(str);
        if (TextUtils.isEmpty(U0)) {
            return null;
        }
        try {
            return new JSONArray(U0);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + h1(str) + ": " + U0 + ", falling back to default");
            return null;
        }
    }

    @Override // yr9
    public final boolean T() {
        qub qubVar = (qub) this.b;
        boolean z = qubVar.n0 == null;
        if (!z) {
            qubVar.x0(null, true);
        }
        return z;
    }

    public final String T0(Resources resources, String str, String str2) {
        String[] strArr;
        String U0 = U0(str2);
        if (!TextUtils.isEmpty(U0)) {
            return U0;
        }
        String U02 = U0(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(U02)) {
            return null;
        }
        int identifier = resources.getIdentifier(U02, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", h1(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        JSONArray S0 = S0(str2.concat("_loc_args"));
        if (S0 == null) {
            strArr = null;
        } else {
            int length = S0.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = S0.optString(i);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException e) {
            Log.w("NotificationParams", "Missing format argument for " + h1(str2) + ": " + Arrays.toString(strArr) + " Default value will be used.", e);
            return null;
        }
    }

    @Override // hwd
    public final void T1() {
        ((n39) this.b).p(null);
    }

    @Override // zp8
    public final void U(int i, boolean z, boolean z2) {
        no8 no8Var = (no8) this.b;
        no8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        no8Var.i0(no8Var.b, no8Var.c, z2, i);
    }

    public final String U0(String str) {
        Bundle bundle = (Bundle) this.b;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String replace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(replace)) {
                str = replace;
            }
        }
        return bundle.getString(str);
    }

    @Override // sz9
    public final void V() {
        ey9 ey9Var = (ey9) this.b;
        ey9Var.M0 = ey9Var.O0;
        ey9Var.H0(false, false);
        ey9Var.K0(2, true);
    }

    @Override // ene
    public final int V0() {
        ap9 ap9Var = (ap9) this.b;
        return ap9Var.n - ap9Var.B();
    }

    @Override // df1
    public final FrameLayout W() {
        return (bt8) this.b;
    }

    @Override // hwd
    public final void X0(long j) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.r0 = j;
        urbVar.j = true;
        n39Var.y(true);
    }

    @Override // ene
    public final int X1(View view) {
        return ap9.v(view) + ((ViewGroup.MarginLayoutParams) ((bp9) view.getLayoutParams())).bottomMargin;
    }

    @Override // hwd
    public final void Y(boolean z, float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar != null) {
            urbVar.Z = f;
            urbVar.j = true;
            rle rleVar = n39Var.e;
            if (rleVar == null || rleVar.U() == -9223372036854775807L) {
                return;
            }
            n39Var.m((long) (f * n39Var.e.U()));
        }
    }

    @Override // nw9
    public final ppd Y0() {
        switch (this.a) {
            case 26:
                return (ew9) this.b;
            default:
                return (r0a) this.b;
        }
    }

    @Override // m60
    public final void Z(yhg yhgVar) {
        sa7 sa7Var = ((d07) this.b).e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new d60(sa7Var, yhgVar, (byte) 1));
        }
    }

    public final void Z0(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.U0) {
            return;
        }
        pVar.V0(true, false);
        pVar.R0(false);
        if ((exc instanceof e1) || (exc instanceof f1)) {
            dl.t0(qo6.M0(2131746969, null), pVar);
        } else {
            dl.t0(exc.getMessage(), pVar);
        }
    }

    @Override // hwd
    public final void Z1(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.t0 = f;
        urbVar.j = true;
        n39Var.y(true);
    }

    @Override // xca
    public final void a(float f) {
        jq8 jq8Var = (jq8) this.b;
        iq8[] iq8VarArr = jq8Var.n;
        if (f != 1.0f || iq8VarArr[1].getVisibility() == 0) {
            if (jq8Var.w) {
                iq8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                iq8VarArr[1].setTranslationX(iq8VarArr[0].getMeasuredWidth() - (f * iq8VarArr[0].getMeasuredWidth()));
            } else {
                iq8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                iq8VarArr[1].setTranslationX((f * iq8VarArr[0].getMeasuredWidth()) - iq8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                iq8 iq8Var = iq8VarArr[0];
                iq8VarArr[0] = iq8VarArr[1];
                iq8VarArr[1] = iq8Var;
                iq8Var.setVisibility(8);
            }
        }
    }

    @Override // df1
    public final long a0() {
        return ((bt8) this.b).getCaptionsTrimEnd();
    }

    @Override // hx9
    public final void a1(CharSequence charSequence) {
        cz9 cz9Var = ((c3a) this.b).I;
        if (cz9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        cz9Var.a.D4(charSequence.toString());
    }

    @Override // nme
    public final void b(rme rmeVar) {
        Iterator it = ((tw8) this.b).h.iterator();
        while (it.hasNext()) {
            qw8 qw8Var = (qw8) it.next();
            qw8Var.i.execute(new wi8(qw8Var.h, rmeVar, (byte) 19));
        }
    }

    @Override // qqa
    public final void b0(rqa rqaVar) {
        ys5 ys5Var = (ys5) this.b;
        ys5Var.K.b0(ys5Var);
    }

    public final void b1() {
        ys5 ys5Var = (ys5) this.b;
        int i = ys5Var.L - 1;
        ys5Var.L = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (xt5 xt5Var : ys5Var.N) {
            xt5Var.b();
            i2 += xt5Var.c0.a;
        }
        v5e[] v5eVarArr = new v5e[i2];
        int i3 = 0;
        for (xt5 xt5Var2 : ys5Var.N) {
            xt5Var2.b();
            int i4 = xt5Var2.c0.a;
            int i5 = 0;
            while (i5 < i4) {
                xt5Var2.b();
                v5eVarArr[i3] = xt5Var2.c0.a(i5);
                i5++;
                i3++;
            }
        }
        ys5Var.M = new w5e(v5eVarArr);
        ys5Var.K.w(ys5Var);
    }

    @Override // hwd
    public final void b2(int i, long j) {
        ArrayList arrayList;
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null || (arrayList = urbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((urb) n39Var.d.T.get(i)).X = j;
    }

    @Override // ike
    public final void c(ake akeVar) {
        bx7 bx7Var = (bx7) this.b;
        bx7Var.e.execute(new vq7(bx7Var, akeVar, (byte) 15));
    }

    @Override // hwd
    public final void c0(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.s0 = f;
        urbVar.j = true;
        n39Var.y(true);
    }

    @Override // nw9
    public final jn0 c1() {
        switch (this.a) {
            case 26:
                return ((ew9) this.b).a;
            default:
                return ((r0a) this.b).a;
        }
    }

    @Override // xca
    public final void d(int i, boolean z) {
        jq8 jq8Var = (jq8) this.b;
        iq8[] iq8VarArr = jq8Var.n;
        if (iq8VarArr[0].e == i) {
            return;
        }
        jq8Var.e = i == jq8Var.h.getFirstTabId();
        iq8 iq8Var = iq8VarArr[1];
        iq8Var.e = i;
        iq8Var.setVisibility(0);
        jq8Var.w0(true);
        jq8Var.w = z;
        t7 t7Var = jq8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(qo6.M0(2131745323, null));
        } else {
            t7Var.setSearchFieldHint(qo6.M0(2131745326, null));
        }
    }

    @Override // nw9
    public final boolean d1() {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null && oz9Var.a.e5()) {
                    break;
                }
                break;
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null && nz9Var.a.e5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // nw9, hx9
    public final void e(ix9 ix9Var) {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null) {
                    uz9 uz9Var = oz9Var.a;
                    uz9Var.r4(ix9Var);
                    uz9Var.s3.X(ix9Var, true);
                    break;
                }
                break;
            case 27:
            default:
                cz9 cz9Var = ((c3a) this.b).I;
                if (cz9Var != null) {
                    uz9 uz9Var2 = cz9Var.a;
                    uz9Var2.r4(ix9Var);
                    uz9Var2.s3.X(ix9Var, true);
                    break;
                }
                break;
            case 28:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null) {
                    uz9 uz9Var3 = nz9Var.a;
                    uz9Var3.r4(ix9Var);
                    uz9Var3.s3.X(ix9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // ag4
    public final void e0(float f, int i) {
        ((bk6) this.b).c(f);
    }

    @Override // hwd
    public final void e1(boolean z) {
        k7a k7aVar;
        lvb lvbVar = ((bvb) ((n39) this.b)).G0;
        qub qubVar = lvbVar.z1;
        if (qubVar != null) {
            k7a k7aVar2 = null;
            if (!z) {
                if (qubVar.getSelectedEntity() instanceof k7a) {
                    lvbVar.z1.x0(null, true);
                    return;
                }
                return;
            }
            if (qubVar.getSelectedEntity() instanceof k7a) {
                return;
            }
            od8 od8Var = lvbVar.z1.v0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= od8Var.getChildCount()) {
                    k7aVar = null;
                    break;
                }
                View childAt = od8Var.getChildAt(i2);
                if (childAt instanceof k7a) {
                    k7aVar = (k7a) childAt;
                    break;
                }
                i2++;
            }
            if (k7aVar != null) {
                qub qubVar2 = lvbVar.z1;
                od8 od8Var2 = qubVar2.v0;
                while (true) {
                    if (i >= od8Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = od8Var2.getChildAt(i);
                    if (childAt2 instanceof k7a) {
                        k7aVar2 = (k7a) childAt2;
                        break;
                    }
                    i++;
                }
                qubVar2.x0(k7aVar2, true);
            }
        }
    }

    @Override // sz9
    public final void f0(jn0 jn0Var) {
        ey9 ey9Var = (ey9) this.b;
        if (jn0Var != null && (jn0Var.b instanceof TL_iv.pageBlockMap) && an.L1(ey9Var)) {
            t42 t42Var = new t42(ey9Var.getParentActivity(), ey9Var, false, false, false, ey9Var.getResourceProvider());
            t42Var.g3 = new wph((byte) 25);
            t42Var.T0 = true;
            t42Var.E2.setVisibility(8);
            t42Var.y4 = new fl8((Object) ey9Var, (Object) jn0Var, (Object) t42Var, (byte) 6);
            t42Var.v0();
            t42Var.show();
        }
    }

    public final Bundle f1() {
        Bundle bundle = (Bundle) this.b;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    @Override // nw9
    public final void f2() {
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null) {
                    oz9Var.a.f4();
                    break;
                }
                break;
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null) {
                    nz9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // zp8
    public final boolean g() {
        return true;
    }

    public final void g1(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // hwd
    public final void g2(long j) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.D = j;
        urbVar.j = true;
        n39Var.w(true);
    }

    @Override // ud8
    public final float get() {
        at8 at8Var = (at8) this.b;
        p31 currentBrush = at8Var.e.getCurrentBrush();
        int i = at8Var.a;
        return currentBrush == null ? rn8.e(i).i : rn8.e(i).f("-1", currentBrush.c());
    }

    @Override // m60
    public final void h(int i) {
        lv6 lv6Var;
        d07 d07Var = (d07) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (lv6Var = d07Var.g1) != null) {
            lv6Var.d(i);
        }
        sa7 sa7Var = d07Var.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new bf((Object) sa7Var, i, (byte) 5));
        }
    }

    @Override // vk6
    public final void h0(int i, int i2) {
        ((to9) this.b).p(i, i2);
    }

    @Override // ike
    public final void i(int i, int i2) {
        ((bx7) this.b).e.execute(new av((Object) this, i, i2, (byte) 12));
    }

    @Override // ike
    public final void i0() {
        ((bx7) this.b).b();
    }

    @Override // ike
    public final void j(long j, boolean z) {
        if (j == 0) {
            ((bx7) this.b).t = true;
        }
        bx7 bx7Var = (bx7) this.b;
        bx7Var.s = j;
        bx7Var.e.execute(new ot2((Object) this, j, z, (byte) 1));
    }

    @Override // ene
    public final int j0() {
        return ((ap9) this.b).F();
    }

    @Override // m60
    public final void k(boolean z) {
        sa7 sa7Var = ((d07) this.b).e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new lfe((byte) 3, sa7Var, z));
        }
    }

    @Override // m60
    public final void k0() {
        ((d07) this.b).u();
    }

    @Override // ike
    public final void l(float f) {
        ((bx7) this.b).e.execute(new gv(this, f, (byte) 3));
    }

    @Override // nme
    public final void l0() {
        Iterator it = ((tw8) this.b).h.iterator();
        while (it.hasNext()) {
            qw8 qw8Var = (qw8) it.next();
            qw8Var.i.execute(new pw8(qw8Var.h, (byte) 1));
        }
    }

    @Override // hwd
    public final void m(int i) {
        tp2 tp2Var = ((n39) this.b).I;
        if (tp2Var != null) {
            ArrayList arrayList = tp2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                sp2 sp2Var = (sp2) obj;
                if (sp2Var.a == i) {
                    sp2Var.b.f(true, 1.0f);
                    tp2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // sz9
    public final void m0(tz9 tz9Var, View view) {
        ey9 ey9Var = (ey9) this.b;
        y66 K = y66.K(ey9Var, view);
        K.h0 = true;
        ey9Var.getParentActivity();
        ey9Var.getResourceProvider();
        ey9Var.B0 = h0a.b(K, ey9Var, tz9Var, false);
    }

    @Override // m60
    public final void n(long j) {
        d07 d07Var = (d07) this.b;
        d07Var.r1 = true;
        sa7 sa7Var = d07Var.e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new hv((Object) sa7Var, j, (byte) 2));
        }
    }

    @Override // m60
    public final void n0(Exception exc) {
        rmf.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        sa7 sa7Var = ((d07) this.b).e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new a60(sa7Var, exc, (byte) 1));
        }
    }

    @Override // nw9
    public final void n1(int i, int i2) {
        iy9 iy9Var;
        iy9 iy9Var2;
        switch (this.a) {
            case 26:
                oz9 oz9Var = ((ew9) this.b).S;
                if (oz9Var != null && (iy9Var = oz9Var.a.U3) != null) {
                    iy9Var.f(i, i2);
                    break;
                }
                break;
            default:
                nz9 nz9Var = ((r0a) this.b).R;
                if (nz9Var != null && (iy9Var2 = nz9Var.a.U3) != null) {
                    iy9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // sz9
    public final boolean o(float f) {
        ey9 ey9Var = (ey9) this.b;
        FrameLayout frameLayout = ey9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        ey9Var.H0(z, true);
        return z;
    }

    @Override // m60
    public final void o0() {
        ((d07) this.b).o1 = true;
    }

    @Override // vk6
    public final void o1(int i, int i2) {
        ((to9) this.b).n(i, i2, null);
    }

    @Override // sz9
    public final void onContentChanged() {
        ey9 ey9Var = (ey9) this.b;
        if (ey9Var.C0 != null) {
            boolean r3 = ey9Var.T.r3();
            ey9Var.P0 = r3;
            ey9Var.C0.h(r3);
            ey9Var.C0.invalidate();
        }
        jo3 jo3Var = ey9Var.C0;
        if (jo3Var != null) {
            jo3Var.setLocked(ey9Var.r0());
        }
        Runnable runnable = ey9Var.Q0;
        an.r(runnable);
        an.i3(runnable, 1000L);
    }

    @Override // nme
    public final void onFirstFrameRendered() {
        Iterator it = ((tw8) this.b).h.iterator();
        while (it.hasNext()) {
            qw8 qw8Var = (qw8) it.next();
            qw8Var.i.execute(new pw8(qw8Var.h, (byte) 2));
        }
    }

    @Override // hx9
    public final boolean p() {
        c3a c3aVar = (c3a) this.b;
        cz9 cz9Var = c3aVar.I;
        if (cz9Var == null || c3aVar.a == null) {
            return false;
        }
        return cz9Var.a.e5();
    }

    @Override // sz9
    public final void p0() {
        ey9 ey9Var = (ey9) this.b;
        ey9Var.H0(false, true);
        int i = ey9Var.M0;
        ey9Var.K0(i != 2 ? i : 0, true);
    }

    @Override // xca
    public final boolean p1(int i, View view) {
        return false;
    }

    @Override // sz9
    public final void q(p3a p3aVar, String str) {
        ey9 ey9Var = (ey9) this.b;
        r1e r1eVar = ey9Var.D0;
        if (r1eVar == null) {
            r1eVar = new r1e(new ui9((Object) this, (byte) 8), ey9Var.getResourceProvider());
            ey9Var.D0 = r1eVar;
        }
        r1eVar.k(p3aVar, str);
    }

    @Override // ike
    public final void q0() {
        ((bx7) this.b).e.execute(new c57(this, (byte) 15));
    }

    @Override // hwd
    public final void q1(float f, int i) {
        ArrayList arrayList;
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null || (arrayList = urbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((urb) n39Var.d.T.get(i)).V = f;
    }

    @Override // df1
    public final void r(boolean z) {
        bt8 bt8Var = (bt8) this.b;
        PhotoViewer photoViewer = bt8Var.Y1;
        rle rleVar = photoViewer.J2;
        if (rleVar != null) {
            if (z) {
                if (rleVar.c0()) {
                    bt8Var.X1 = true;
                    photoViewer.n();
                    photoViewer.J2.f0();
                    return;
                }
                return;
            }
            if (bt8Var.X1) {
                bt8Var.X1 = false;
                if (photoViewer.K2 || photoViewer.U0()) {
                    return;
                }
                photoViewer.J2.g0();
            }
        }
    }

    @Override // m60
    public final void r0(yhg yhgVar) {
        sa7 sa7Var = ((d07) this.b).e1;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new d60(sa7Var, yhgVar, (byte) 0));
        }
    }

    @Override // nw9
    public final void s() {
        switch (this.a) {
            case 26:
                ew9 ew9Var = (ew9) this.b;
                oz9 oz9Var = ew9Var.S;
                if (oz9Var != null) {
                    oz9Var.a.c4(ew9Var.a);
                    break;
                }
                break;
            default:
                r0a r0aVar = (r0a) this.b;
                nz9 nz9Var = r0aVar.R;
                if (nz9Var != null) {
                    nz9Var.a.c4(r0aVar.a);
                    break;
                }
                break;
        }
    }

    @Override // hwd
    public final void s0(boolean z) {
        n39 n39Var = (n39) this.b;
        if (n39Var.i()) {
            n39Var.I.getClass();
        }
        n39Var.x(-4, z);
    }

    @Override // hwd
    public final void t(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.u0 = f;
        urbVar.j = true;
        n39Var.b();
    }

    @Override // nme
    public final void t0(pme pmeVar) {
        Iterator it = ((tw8) this.b).h.iterator();
        while (it.hasNext()) {
            qw8 qw8Var = (qw8) it.next();
            ake a = ake.a(pmeVar, -9223372036854775807L);
            qw8Var.i.execute(new m98((Object) qw8Var, (Object) qw8Var.h, (Object) a, (byte) 19));
        }
    }

    @Override // hwd
    public final void t1(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.F = f;
        urbVar.j = true;
        n39Var.w(true);
    }

    public final String toString() {
        switch (this.a) {
            case 10:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // zp8
    public final void u() {
        no8 no8Var = (no8) this.b;
        int size = no8Var.b.size();
        wb wbVar = no8Var.W;
        if (size != 0) {
            wbVar.invalidate();
            no8Var.j0(true);
        } else {
            wbVar.setPivotX(0.0f);
            no8Var.W.setPivotY(0.0f);
            no8Var.j0(false);
        }
    }

    @Override // hx9
    public final void v(int i, int i2) {
        iy9 iy9Var;
        c3a c3aVar = (c3a) this.b;
        cz9 cz9Var = c3aVar.I;
        if (cz9Var == null || c3aVar.a == null || (iy9Var = cz9Var.a.U3) == null) {
            return;
        }
        iy9Var.f(i, i2);
    }

    @Override // df1
    public final long v0() {
        return ((bt8) this.b).getCaptionsTrimStart();
    }

    @Override // hx9
    public final boolean w0(ix9 ix9Var) {
        return false;
    }

    @Override // zp8
    public final void x(Editable editable) {
        no8 no8Var = (no8) this.b;
        b14 b14Var = no8Var.S;
        no8Var.a = editable;
        b14Var.setText(editable);
    }

    @Override // vk6
    public final void y(int i, int i2) {
        ((to9) this.b).j(i, i2);
    }

    @Override // df1
    public final void y0(jf1 jf1Var) {
        ((bt8) this.b).U(jf1Var);
    }

    @Override // hwd
    public final void z(float f) {
        n39 n39Var = (n39) this.b;
        urb urbVar = n39Var.d;
        if (urbVar == null) {
            return;
        }
        urbVar.G = f;
        urbVar.j = true;
        n39Var.b();
    }

    @Override // sz9
    public final y66 z0(View view) {
        return y66.K((ey9) this.b, view);
    }

    @Override // hx9
    public final void z1(Editable editable) {
        c3a c3aVar = (c3a) this.b;
        jn0 jn0Var = c3aVar.a;
        if (jn0Var != null) {
            jn0Var.s = true;
            jn0Var.r = c3aVar.r.u2;
        }
        c3aVar.w();
        cz9 cz9Var = c3aVar.I;
        if (cz9Var == null || c3aVar.a == null) {
            return;
        }
        cz9Var.a();
    }

    public /* synthetic */ kc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ kc5(byte b) {
        this.a = b;
    }

    public kc5(Bundle bundle) {
        this.a = (byte) 14;
        this.b = new Bundle(bundle);
    }

    @Override // yr9
    public final void F() {
    }

    @Override // zp8
    public final void Q() {
    }

    @Override // sz9
    public final void d0() {
    }

    @Override // xca
    public final void f() {
    }

    @Override // nme
    public final void u0() {
    }

    @Override // hx9
    public final void x0() {
    }

    @Override // hx9
    public final void I1(ix9 ix9Var) {
    }

    @Override // sz9
    public final void g0(int i) {
    }

    @Override // sz9
    public final void X(ix9 ix9Var, boolean z) {
    }
}

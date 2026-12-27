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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jc5 implements tk6, rpa, cf1, zf4, uc8, m60, tie, y23, zq9, zo8, yba, yke, uud, ple, ov9, sy9, iw9 {
    public final /* synthetic */ byte a;
    public Object b;

    public jc5() {
        this.a = (byte) 21;
        this.b = new h3a((byte) 28);
    }

    public static boolean Y0(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    public static String h1(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    @Override // cf1
    public final FrameLayout A() {
        return ((bs8) this.b).Y1.i0;
    }

    @Override // sy9
    public final void A0() {
        fx9 fx9Var = (fx9) this.b;
        fx9Var.M0();
        io3 io3Var = fx9Var.C0;
        if (io3Var == null) {
            return;
        }
        io3Var.setLocked(fx9Var.r0());
    }

    @Override // cf1
    public final bqd B() {
        return ((bs8) this.b).v1;
    }

    @Override // uud
    public final void B0(float f, int i) {
        ArrayList arrayList;
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null || (arrayList = vqbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((vqb) n29Var.d.T.get(i)).P = f;
    }

    @Override // ov9
    public final void B1() {
        switch (this.a) {
            case 26:
                oy9 oy9Var = ((fv9) this.b).S;
                if (oy9Var != null) {
                    uy9 uy9Var = oy9Var.a;
                    jx9 jx9Var = uy9Var.U3;
                    if (jx9Var != null) {
                        jx9Var.g();
                    }
                    uy9Var.s3.onContentChanged();
                    break;
                }
                break;
            default:
                ny9 ny9Var = ((rz9) this.b).R;
                if (ny9Var != null) {
                    uy9 uy9Var2 = ny9Var.a;
                    jx9 jx9Var2 = uy9Var2.U3;
                    if (jx9Var2 != null) {
                        jx9Var2.g();
                    }
                    uy9Var2.s3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // uud
    public final void C(long j, boolean z) {
        n29 n29Var = (n29) this.b;
        if (!z) {
            n29Var.m(j);
            return;
        }
        cke ckeVar = n29Var.e;
        if (ckeVar != null) {
            ckeVar.p0(j, true);
            return;
        }
        if (n29Var.i()) {
            n29Var.I.m(j, true);
            return;
        }
        cke ckeVar2 = n29Var.H;
        if (ckeVar2 != null) {
            ckeVar2.p0(j, false);
        }
    }

    @Override // zq9
    public final void C0() {
        rtb rtbVar = (rtb) this.b;
        rtbVar.h0.a.a();
        rtbVar.H0.setViewHidden(false);
    }

    @Override // uud
    public final void C1(float f) {
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null) {
            return;
        }
        vqbVar.E = f;
        vqbVar.j = true;
        n29Var.w(true);
    }

    @Override // m60
    public final void D() {
        ((pz6) this.b).q1 = true;
    }

    @Override // y23
    public final void D0(v23 v23Var) {
        dz7 dz7Var = (dz7) this.b;
        dz7Var.w1 = true;
        String str = v23Var.c;
        dz7Var.G1.setText(str);
        dz7Var.C0(str, v23Var);
        dz7Var.w1 = false;
        an.i3(new o47(this, (byte) 20), 300L);
        dz7Var.I1.requestFocus();
        cz7 cz7Var = dz7Var.I1;
        cz7Var.setSelection(cz7Var.length());
    }

    @Override // cf1
    public final if1 E() {
        return ((bs8) this.b).W();
    }

    @Override // ov9
    public final hod E0() {
        switch (this.a) {
            case 26:
                oy9 oy9Var = ((fv9) this.b).S;
                if (oy9Var != null) {
                    return oy9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                ny9 ny9Var = ((rz9) this.b).R;
                if (ny9Var != null) {
                    return ny9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // tk6
    public final void F0(int i, int i2) {
        ((un9) this.b).q(i, i2);
    }

    @Override // uud
    public final void F1(float f, int i) {
        ArrayList arrayList;
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null || (arrayList = vqbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((vqb) n29Var.d.T.get(i)).W = f;
    }

    @Override // iw9
    public final void G(jw9 jw9Var, int i, int i2) {
        cy9 cy9Var;
        hod textSelectionHelper;
        d2a d2aVar = (d2a) this.b;
        if (d2aVar.K || i == i2 || (cy9Var = d2aVar.I) == null || (textSelectionHelper = cy9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == d2aVar) {
            return;
        }
        d2aVar.post(new z11((Object) this, (Object) jw9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // uud
    public final void G0(float f) {
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null) {
            return;
        }
        vqbVar.P = f;
        n29Var.b();
    }

    @Override // zq9
    public final void H() {
        wb wbVar = ((rtb) this.b).t0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // sy9
    public final void H0(ry9 ry9Var, View view) {
        fx9 fx9Var = (fx9) this.b;
        w66 K = w66.K(fx9Var, view);
        K.h0 = true;
        fx9Var.B0 = hz9.c(K, fx9Var, fx9Var.getParentActivity(), fx9Var.getResourceProvider(), ry9Var, false);
    }

    @Override // ple
    public final int I(View view) {
        return bo9.y(view) - ((ViewGroup.MarginLayoutParams) ((co9) view.getLayoutParams())).topMargin;
    }

    @Override // cf1
    public final void I0(long j) {
        sd4 sd4Var;
        PhotoViewer photoViewer = ((bs8) this.b).Y1;
        cke ckeVar = photoViewer.J2;
        if (ckeVar == null || (sd4Var = ckeVar.d) == null || !sd4Var.c0()) {
            return;
        }
        photoViewer.J2.o0(j);
    }

    @Override // zq9
    public final void J() {
        rtb rtbVar = (rtb) this.b;
        if (rtbVar.G0) {
            rtbVar.G0 = false;
        } else {
            rtbVar.O0.b(1);
            rtbVar.s((o31) o31.a.get(0));
        }
    }

    @Override // cf1
    public final void J0(cb4 cb4Var) {
        ((bs8) this.b).n0(cb4Var);
    }

    @Override // m60
    public final void K() {
        wd4 wd4Var = ((pz6) this.b).b0;
        if (wd4Var != null) {
            wd4Var.a.m0 = true;
        }
    }

    @Override // m60
    public final void K0() {
        wd4 wd4Var = ((pz6) this.b).b0;
        if (wd4Var != null) {
            wd4Var.a();
        }
    }

    @Override // sy9
    public final void L(int i) {
        ((fx9) this.b).y0(74, i);
    }

    @Override // zq9
    public final void L0() {
        rtb rtbVar = (rtb) this.b;
        if (rtbVar.n0 != null) {
            rtbVar.x0(null, true);
        }
        rtbVar.H0.setViewHidden(true);
    }

    @Override // iw9
    public final boolean M(jw9 jw9Var) {
        return false;
    }

    @Override // ov9
    public final void M0(CharSequence charSequence) {
        switch (this.a) {
            case 26:
                oy9 oy9Var = ((fv9) this.b).S;
                if (oy9Var != null && charSequence != null && charSequence.length() > 0) {
                    oy9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
            default:
                ny9 ny9Var = ((rz9) this.b).R;
                if (ny9Var != null && charSequence != null && charSequence.length() > 0) {
                    ny9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // uc8
    public final void M1(float f) {
        as8 as8Var = (as8) this.b;
        rm8.e(as8Var.a).k("-1", f);
        as8Var.e.setBrushSize(f);
    }

    @Override // cf1
    public final if1 N() {
        jb6 jb6Var = ((bs8) this.b).D0;
        for (int i = 0; i < jb6Var.getChildCount(); i++) {
            if (jb6Var.getChildAt(i) instanceof if1) {
                return (if1) jb6Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // m60
    public final void N0(long j, int i, long j2) {
        ea7 ea7Var = ((pz6) this.b).e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new c60((Object) ea7Var, i, j, j2, (byte) 0));
        }
    }

    @Override // sy9
    public final void O() {
        fx9 fx9Var = (fx9) this.b;
        iy9 iy9Var = fx9Var.T.y3;
        fx9Var.K0((iy9Var != null && iy9Var.w() && fx9Var.T.N4()) ? 1 : 0, true);
        fx9Var.L0();
        fx9Var.J0();
    }

    public final void O0(StringBuilder sb, Iterator it) {
        cw3 cw3Var = (cw3) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(cw3.c(entry.getKey()));
            sb.append("=");
            sb.append(cw3.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) cw3Var.a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(cw3.c(entry2.getKey()));
                sb.append("=");
                sb.append(cw3.c(entry2.getValue()));
            }
        }
    }

    @Override // ple
    public final View O1(int i) {
        return ((bo9) this.b).q(i);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        ((zj6) this.b).c(f);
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
    /* JADX WARN: Removed duplicated region for block: B:299:0x05d9 A[Catch: bl2 | cx4 -> 0x0668, TryCatch #2 {bl2 | cx4 -> 0x0668, blocks: (B:296:0x05bf, B:297:0x05d5, B:299:0x05d9, B:300:0x05dc, B:302:0x05e0, B:304:0x05ea, B:306:0x05f0, B:311:0x05f5), top: B:295:0x05bf }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sg8 P0(ea7 ea7Var) {
        int i;
        jq4 jq4Var;
        jq4 jq4Var2;
        jq4 jq4Var3;
        float f;
        float f2;
        fl flVar;
        float f3;
        float f4;
        float f5;
        byte b;
        tu9[] tu9VarArr;
        bl2 bl2Var;
        jm0 jm0Var;
        int i2;
        ve3 ve3Var;
        int i3;
        jgg jggVar;
        sg8 sg8Var;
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
        h3a h3aVar = (h3a) this.b;
        jm0 jm0Var2 = (jm0) ea7Var.c;
        if (jm0Var2 == null) {
            jm0Var2 = ((fa7) ea7Var.b).G();
            ea7Var.c = jm0Var2;
        }
        jb5 jb5Var = new jb5(jm0Var2);
        int i11 = 0;
        lq4 lq4Var = new lq4(jm0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) lq4Var.c;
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
                        if (lq4.o(iArr) && lq4Var.s(i16, i13, iArr)) {
                            i14 = iArr[i20];
                            if (lq4Var.a) {
                                z = lq4Var.t();
                            }
                        }
                    } else if (lq4.o(iArr) && lq4Var.s(i16, c4, iArr)) {
                        if (!lq4Var.a) {
                            if (arrayList2.size() > 1) {
                                int size = arrayList2.size();
                                int i21 = i20;
                                jq4 jq4Var4 = null;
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
                                    jq4 jq4Var5 = (jq4) obj;
                                    int i22 = size;
                                    if (jq4Var5.d >= 2) {
                                        if (jq4Var4 != null) {
                                            lq4Var.a = true;
                                            i9 = 2;
                                            i10 = ((int) (Math.abs(jq4Var4.a - jq4Var5.a) - Math.abs(jq4Var4.b - jq4Var5.b))) / 2;
                                            break;
                                        }
                                        jq4Var4 = jq4Var5;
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
                            z = lq4Var.t();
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
            throw y18.a();
        }
        int size3 = arrayList2.size();
        int i24 = 0;
        int i25 = 0;
        while (i25 < size3) {
            Object obj2 = arrayList2.get(i25);
            i25++;
            if (((jq4) obj2).d >= 2) {
                i24++;
            }
        }
        if (i24 >= 3 || size2 > 25) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((jq4) it.next()).d < 2) {
                    it.remove();
                }
            }
        }
        Collections.sort(arrayList2, lq4.e);
        jq4[] jq4VarArr = new jq4[3];
        int i26 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i27 = 2; i26 < arrayList2.size() - i27; i27 = 2) {
            jq4 jq4Var6 = (jq4) arrayList2.get(i26);
            float f6 = jq4Var6.c;
            i26++;
            int i28 = i26;
            while (i28 < arrayList2.size() - 1) {
                jq4 jq4Var7 = (jq4) arrayList2.get(i28);
                double I = lq4.I(jq4Var6, jq4Var7);
                i28++;
                for (int i29 = i28; i29 < arrayList2.size(); i29++) {
                    jq4 jq4Var8 = (jq4) arrayList2.get(i29);
                    if (jq4Var8.c <= 1.4f * f6) {
                        double I2 = lq4.I(jq4Var7, jq4Var8);
                        double I3 = lq4.I(jq4Var6, jq4Var8);
                        if (I < I2) {
                            if (I2 <= I3) {
                                I3 = I2;
                                I2 = I3;
                            } else if (I >= I3) {
                                d = I3;
                                I3 = I;
                                abs = Math.abs(I2 - (d * 2.0d)) + Math.abs(I2 - (I3 * 2.0d));
                                if (abs >= d2) {
                                    jq4VarArr[0] = jq4Var6;
                                    jq4VarArr[1] = jq4Var7;
                                    jq4VarArr[2] = jq4Var8;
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
            throw y18.a();
        }
        float a = tu9.a(jq4VarArr[0], jq4VarArr[1]);
        float a2 = tu9.a(jq4VarArr[1], jq4VarArr[2]);
        float a3 = tu9.a(jq4VarArr[0], jq4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            jq4Var = jq4VarArr[0];
            jq4Var2 = jq4VarArr[1];
            jq4Var3 = jq4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            jq4Var = jq4VarArr[2];
            jq4Var2 = jq4VarArr[0];
            jq4Var3 = jq4VarArr[1];
        } else {
            jq4Var = jq4VarArr[1];
            jq4Var2 = jq4VarArr[0];
            jq4Var3 = jq4VarArr[2];
        }
        float f7 = jq4Var.a;
        float f8 = jq4Var.b;
        if (dd9.d(jq4Var2.a, f7, jq4Var3.b - f8, (jq4Var2.b - f8) * (jq4Var3.a - f7)) < 0.0f) {
            jq4 jq4Var9 = jq4Var3;
            jq4Var3 = jq4Var2;
            jq4Var2 = jq4Var9;
        }
        jq4VarArr[0] = jq4Var2;
        jq4VarArr[1] = jq4Var;
        jq4VarArr[2] = jq4Var3;
        float O0 = jb5Var.O0(jq4Var, jq4Var3);
        float f9 = jq4Var.a;
        float f10 = jq4Var3.b;
        float f11 = jq4Var3.a;
        float O02 = jb5Var.O0(jq4Var, jq4Var2);
        float f12 = jq4Var2.b;
        float f13 = jq4Var2.a;
        float f14 = (O02 + O0) / 2.0f;
        if (Float.isNaN(f14) || f14 < 1.0f) {
            throw y18.a();
        }
        float a4 = tu9.a(jq4Var, jq4Var3) / f14;
        int i30 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = tu9.a(jq4Var, jq4Var2) / f14;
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
        int[] iArr2 = mhe.e;
        if (i34 % 4 != 1) {
            throw cx4.a();
        }
        try {
            mhe c6 = mhe.c((i34 - 17) / 4);
            int i35 = (c6.a << 2) + 10;
            if (c6.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i35);
                int z2 = (int) jl4.z(f15, f9, f17, f9);
                int z3 = (int) jl4.z(f16, f8, f17, f8);
                f = f9;
                for (int i36 = 4; i36 <= 16; i36 <<= 1) {
                    try {
                        flVar = jb5Var.P0(f14, i36, z2, z3);
                        break;
                    } catch (y18 unused) {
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
            float f20 = jq4Var.a;
            float f21 = jq4Var.b;
            float f22 = jq4Var3.a;
            float f23 = jq4Var3.b;
            float f24 = jq4Var2.a;
            float f25 = jq4Var2.b;
            tm8 a6 = tm8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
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
            tm8 a7 = tm8.a(f20, f21, f22, f23, f3, f19, f24, f25);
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
                throw y18.a();
            }
            jm0 jm0Var3 = new jm0(i34, i34);
            int[] iArr3 = jm0Var3.d;
            int i37 = jm0Var3.c;
            int i38 = i34 << 1;
            jq4 jq4Var10 = jq4Var;
            float[] fArr = new float[i38];
            int i39 = 0;
            while (i39 < i34) {
                int i40 = i34;
                float f65 = i39 + 0.5f;
                float f66 = (f51 * f65) + f52;
                int i41 = i39;
                float f67 = (f57 * f65) + f58;
                float f68 = (f63 * f65) + f64;
                jq4 jq4Var11 = jq4Var2;
                int i42 = i38 - 1;
                jq4 jq4Var12 = jq4Var3;
                float f69 = f52;
                float f70 = 0.5f;
                int i43 = 0;
                while (i43 < i42) {
                    int i44 = i43;
                    float f71 = 1.0f / ((f62 * f70) + f68);
                    fArr[i44] = uwb.A(f50, f70, f66, f71);
                    fArr[i44 + 1] = uwb.A(f56, f70, f67, f71);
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
                        throw y18.a();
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
                        throw y18.a();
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
                        throw y18.a();
                    }
                }
                int i62 = i38;
                if (i59 != 0) {
                    iArr3[i57 + ((i40 - 1) >>> 5)] = i59;
                }
                i39 = i41 + 1;
                i34 = i40;
                jq4Var2 = jq4Var11;
                jq4Var3 = jq4Var12;
                f52 = f69;
                i38 = i62;
            }
            jq4 jq4Var13 = jq4Var2;
            jq4 jq4Var14 = jq4Var3;
            if (flVar2 == null) {
                b = 3;
                tu9VarArr = new tu9[]{jq4Var13, jq4Var10, jq4Var14};
            } else {
                b = 3;
                tu9VarArr = new tu9[]{jq4Var13, jq4Var10, jq4Var14, flVar2};
            }
            tu9[] tu9VarArr2 = tu9VarArr;
            lq4 lq4Var2 = new lq4(jm0Var3, b);
            try {
                ve3Var = h3aVar.y(lq4Var2);
            } catch (bl2 e) {
                bl2Var = e;
                e = null;
                try {
                    lq4Var2.C();
                    lq4Var2.c = null;
                    lq4Var2.d = null;
                    lq4Var2.a = true;
                    lq4Var2.B();
                    lq4Var2.A();
                    jm0Var = (jm0) lq4Var2.b;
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
                    ve3 y = h3aVar.y(lq4Var2);
                    y.e = new jgg();
                    ve3Var = y;
                    i3 = ve3Var.f;
                    jggVar = ve3Var.e;
                    if (jggVar != null) {
                    }
                    sg8Var = new sg8(ve3Var.a, tu9VarArr2);
                    arrayList = ve3Var.b;
                    if (arrayList != null) {
                    }
                    str = ve3Var.c;
                    if (str != null) {
                    }
                    if (i3 >= 0) {
                        sg8Var.W(su9.d, Integer.valueOf(i4));
                        sg8Var.W(su9.e, Integer.valueOf(i3));
                    }
                    sg8Var.W(su9.c, ve3Var.d);
                    sg8Var.W(su9.f, "]Q" + ((int) ve3Var.h));
                    return sg8Var;
                } catch (bl2 | cx4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw bl2Var;
                }
            } catch (cx4 e2) {
                e = e2;
                bl2Var = null;
                lq4Var2.C();
                lq4Var2.c = null;
                lq4Var2.d = null;
                lq4Var2.a = true;
                lq4Var2.B();
                lq4Var2.A();
                jm0Var = (jm0) lq4Var2.b;
                i2 = 0;
                while (i2 < jm0Var.a) {
                }
                ve3 y2 = h3aVar.y(lq4Var2);
                y2.e = new jgg();
                ve3Var = y2;
                i3 = ve3Var.f;
                jggVar = ve3Var.e;
                if (jggVar != null) {
                }
                sg8Var = new sg8(ve3Var.a, tu9VarArr2);
                arrayList = ve3Var.b;
                if (arrayList != null) {
                }
                str = ve3Var.c;
                if (str != null) {
                }
                if (i3 >= 0) {
                }
                sg8Var.W(su9.c, ve3Var.d);
                sg8Var.W(su9.f, "]Q" + ((int) ve3Var.h));
                return sg8Var;
            }
            i3 = ve3Var.f;
            jggVar = ve3Var.e;
            if (jggVar != null) {
                jggVar.getClass();
                if (tu9VarArr2.length >= 3) {
                    tu9 tu9Var = tu9VarArr2[0];
                    tu9VarArr2[0] = tu9VarArr2[2];
                    tu9VarArr2[2] = tu9Var;
                }
            }
            sg8Var = new sg8(ve3Var.a, tu9VarArr2);
            arrayList = ve3Var.b;
            if (arrayList != null) {
                sg8Var.W(su9.a, arrayList);
            }
            str = ve3Var.c;
            if (str != null) {
                sg8Var.W(su9.b, str);
            }
            if (i3 >= 0 && (i4 = ve3Var.g) >= 0) {
                sg8Var.W(su9.d, Integer.valueOf(i4));
                sg8Var.W(su9.e, Integer.valueOf(i3));
            }
            sg8Var.W(su9.c, ve3Var.d);
            sg8Var.W(su9.f, "]Q" + ((int) ve3Var.h));
            return sg8Var;
        } catch (IllegalArgumentException unused4) {
            throw cx4.a();
        }
    }

    public final boolean Q0(String str) {
        String V0 = V0(str);
        return "1".equals(V0) || Boolean.parseBoolean(V0);
    }

    @Override // iw9
    public final boolean Q1(boolean z) {
        return false;
    }

    @Override // cf1
    public final long R() {
        return ((bs8) this.b).getCaptionsVideoPosition();
    }

    public final Integer R0(String str) {
        String V0 = V0(str);
        if (TextUtils.isEmpty(V0)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(V0));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + h1(str) + "(" + V0 + ") into an int");
            return null;
        }
    }

    @Override // uud
    public final void R1(float f) {
        vqb vqbVar = ((n29) this.b).d;
        if (vqbVar == null) {
            return;
        }
        vqbVar.a0 = f;
        vqbVar.j = true;
    }

    @Override // uud
    public final void S() {
        n29 n29Var = (n29) this.b;
        n29Var.s(null, null, true);
        nub nubVar = ((cub) n29Var).G0;
        cub cubVar = nubVar.b1;
        if (cubVar != null) {
            cubVar.s(null, null, true);
        }
        rtb rtbVar = nubVar.z1;
        if (rtbVar != null) {
            rtbVar.h0();
        }
        dub dubVar = nubVar.g1;
        if (dubVar != null) {
            dubVar.setHasRoundVideo(false);
        }
        vqb vqbVar = nubVar.O1;
        if (vqbVar != null) {
            File file = vqbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                vqbVar = nubVar.O1;
                vqbVar.o0 = null;
            }
            if (vqbVar.p0 != null) {
                try {
                    new File(nubVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                nubVar.O1.p0 = null;
            }
        }
    }

    public final JSONArray S0(String str) {
        String V0 = V0(str);
        if (TextUtils.isEmpty(V0)) {
            return null;
        }
        try {
            return new JSONArray(V0);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + h1(str) + ": " + V0 + ", falling back to default");
            return null;
        }
    }

    @Override // zq9
    public final boolean T() {
        rtb rtbVar = (rtb) this.b;
        boolean z = rtbVar.n0 == null;
        if (!z) {
            rtbVar.x0(null, true);
        }
        return z;
    }

    public final String T0(Resources resources, String str, String str2) {
        String[] strArr;
        String V0 = V0(str2);
        if (!TextUtils.isEmpty(V0)) {
            return V0;
        }
        String V02 = V0(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(V02)) {
            return null;
        }
        int identifier = resources.getIdentifier(V02, "string", str);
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

    @Override // uud
    public final void T1() {
        ((n29) this.b).p(null);
    }

    @Override // zo8
    public final void U(int i, boolean z, boolean z2) {
        nn8 nn8Var = (nn8) this.b;
        nn8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        nn8Var.i0(nn8Var.b, nn8Var.c, z2, i);
    }

    @Override // ple
    public final int U0() {
        bo9 bo9Var = (bo9) this.b;
        return bo9Var.n - bo9Var.B();
    }

    @Override // sy9
    public final void V() {
        fx9 fx9Var = (fx9) this.b;
        fx9Var.M0 = fx9Var.O0;
        fx9Var.H0(false, false);
        fx9Var.K0(2, true);
    }

    public final String V0(String str) {
        Bundle bundle = (Bundle) this.b;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String replace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(replace)) {
                str = replace;
            }
        }
        return bundle.getString(str);
    }

    @Override // cf1
    public final FrameLayout W() {
        return (bs8) this.b;
    }

    @Override // uud
    public final void W0(long j) {
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null) {
            return;
        }
        vqbVar.r0 = j;
        vqbVar.j = true;
        n29Var.y(true);
    }

    @Override // uud
    public final void X(boolean z, float f) {
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar != null) {
            vqbVar.Z = f;
            vqbVar.j = true;
            cke ckeVar = n29Var.e;
            if (ckeVar == null || ckeVar.U() == -9223372036854775807L) {
                return;
            }
            n29Var.m((long) (f * n29Var.e.U()));
        }
    }

    @Override // ov9
    public final god X0() {
        switch (this.a) {
            case 26:
                return (fv9) this.b;
            default:
                return (rz9) this.b;
        }
    }

    @Override // ple
    public final int X1(View view) {
        return bo9.v(view) + ((ViewGroup.MarginLayoutParams) ((co9) view.getLayoutParams())).bottomMargin;
    }

    @Override // m60
    public final void Z(jgg jggVar) {
        ea7 ea7Var = ((pz6) this.b).e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new d60(ea7Var, jggVar, (byte) 1));
        }
    }

    @Override // iw9
    public final void Z0(CharSequence charSequence) {
        cy9 cy9Var = ((d2a) this.b).I;
        if (cy9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        cy9Var.a.D4(charSequence.toString());
    }

    @Override // uud
    public final void Z1(float f) {
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null) {
            return;
        }
        vqbVar.t0 = f;
        vqbVar.j = true;
        n29Var.y(true);
    }

    @Override // yba, one
    public final void a(float f) {
        jp8 jp8Var = (jp8) this.b;
        ip8[] ip8VarArr = jp8Var.n;
        if (f != 1.0f || ip8VarArr[1].getVisibility() == 0) {
            if (jp8Var.w) {
                ip8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                ip8VarArr[1].setTranslationX(ip8VarArr[0].getMeasuredWidth() - (f * ip8VarArr[0].getMeasuredWidth()));
            } else {
                ip8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                ip8VarArr[1].setTranslationX((f * ip8VarArr[0].getMeasuredWidth()) - ip8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                ip8 ip8Var = ip8VarArr[0];
                ip8VarArr[0] = ip8VarArr[1];
                ip8VarArr[1] = ip8Var;
                ip8Var.setVisibility(8);
            }
        }
    }

    @Override // cf1
    public final long a0() {
        return ((bs8) this.b).getCaptionsTrimEnd();
    }

    public final void a1(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.U0) {
            return;
        }
        pVar.V0(true, false);
        pVar.R0(false);
        if ((exc instanceof e1) || (exc instanceof f1)) {
            dl.t0(oo6.M0(2131746969, null), pVar);
        } else {
            dl.t0(exc.getMessage(), pVar);
        }
    }

    @Override // yke
    public final void b(cle cleVar) {
        Iterator it = ((tv8) this.b).h.iterator();
        while (it.hasNext()) {
            qv8 qv8Var = (qv8) it.next();
            qv8Var.i.execute(new qk8(qv8Var.h, cleVar, (byte) 16));
        }
    }

    @Override // uud
    public final void b0(float f) {
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null) {
            return;
        }
        vqbVar.s0 = f;
        vqbVar.j = true;
        n29Var.y(true);
    }

    @Override // ov9
    public final jn0 b1() {
        switch (this.a) {
            case 26:
                return ((fv9) this.b).a;
            default:
                return ((rz9) this.b).a;
        }
    }

    @Override // uud
    public final void b2(int i, long j) {
        ArrayList arrayList;
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null || (arrayList = vqbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((vqb) n29Var.d.T.get(i)).X = j;
    }

    @Override // tie
    public final void c(lie lieVar) {
        nw7 nw7Var = (nw7) this.b;
        nw7Var.e.execute(new qq7(nw7Var, lieVar, (byte) 14));
    }

    @Override // rpa
    public final void c0(spa spaVar) {
        ws5 ws5Var = (ws5) this.b;
        ws5Var.K.c0(ws5Var);
    }

    @Override // ov9
    public final boolean c1() {
        switch (this.a) {
            case 26:
                oy9 oy9Var = ((fv9) this.b).S;
                if (oy9Var != null && oy9Var.a.e5()) {
                    break;
                }
                break;
            default:
                ny9 ny9Var = ((rz9) this.b).R;
                if (ny9Var != null && ny9Var.a.e5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // yba, one
    public final void d(int i, boolean z) {
        jp8 jp8Var = (jp8) this.b;
        ip8[] ip8VarArr = jp8Var.n;
        if (ip8VarArr[0].e == i) {
            return;
        }
        jp8Var.e = i == jp8Var.h.getFirstTabId();
        ip8 ip8Var = ip8VarArr[1];
        ip8Var.e = i;
        ip8Var.setVisibility(0);
        jp8Var.w0(true);
        jp8Var.w = z;
        t7 t7Var = jp8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(oo6.M0(2131745323, null));
        } else {
            t7Var.setSearchFieldHint(oo6.M0(2131745326, null));
        }
    }

    @Override // uud
    public final void d1(boolean z) {
        l6a l6aVar;
        nub nubVar = ((cub) ((n29) this.b)).G0;
        rtb rtbVar = nubVar.z1;
        if (rtbVar != null) {
            l6a l6aVar2 = null;
            if (!z) {
                if (rtbVar.getSelectedEntity() instanceof l6a) {
                    nubVar.z1.x0(null, true);
                    return;
                }
                return;
            }
            if (rtbVar.getSelectedEntity() instanceof l6a) {
                return;
            }
            oc8 oc8Var = nubVar.z1.v0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= oc8Var.getChildCount()) {
                    l6aVar = null;
                    break;
                }
                View childAt = oc8Var.getChildAt(i2);
                if (childAt instanceof l6a) {
                    l6aVar = (l6a) childAt;
                    break;
                }
                i2++;
            }
            if (l6aVar != null) {
                rtb rtbVar2 = nubVar.z1;
                oc8 oc8Var2 = rtbVar2.v0;
                while (true) {
                    if (i >= oc8Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = oc8Var2.getChildAt(i);
                    if (childAt2 instanceof l6a) {
                        l6aVar2 = (l6a) childAt2;
                        break;
                    }
                    i++;
                }
                rtbVar2.x0(l6aVar2, true);
            }
        }
    }

    @Override // ov9, iw9
    public final void e(jw9 jw9Var) {
        switch (this.a) {
            case 26:
                oy9 oy9Var = ((fv9) this.b).S;
                if (oy9Var != null) {
                    uy9 uy9Var = oy9Var.a;
                    uy9Var.r4(jw9Var);
                    uy9Var.s3.Y(jw9Var, true);
                    break;
                }
                break;
            case 27:
            default:
                cy9 cy9Var = ((d2a) this.b).I;
                if (cy9Var != null) {
                    uy9 uy9Var2 = cy9Var.a;
                    uy9Var2.r4(jw9Var);
                    uy9Var2.s3.Y(jw9Var, true);
                    break;
                }
                break;
            case 28:
                ny9 ny9Var = ((rz9) this.b).R;
                if (ny9Var != null) {
                    uy9 uy9Var3 = ny9Var.a;
                    uy9Var3.r4(jw9Var);
                    uy9Var3.s3.Y(jw9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
        ((zj6) this.b).c(f);
    }

    public final void e1() {
        ws5 ws5Var = (ws5) this.b;
        int i = ws5Var.L - 1;
        ws5Var.L = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (vt5 vt5Var : ws5Var.N) {
            vt5Var.b();
            i2 += vt5Var.c0.a;
        }
        i4e[] i4eVarArr = new i4e[i2];
        int i3 = 0;
        for (vt5 vt5Var2 : ws5Var.N) {
            vt5Var2.b();
            int i4 = vt5Var2.c0.a;
            int i5 = 0;
            while (i5 < i4) {
                vt5Var2.b();
                i4eVarArr[i3] = vt5Var2.c0.a(i5);
                i5++;
                i3++;
            }
        }
        ws5Var.M = new j4e(i4eVarArr);
        ws5Var.K.w(ws5Var);
    }

    @Override // sy9
    public final void f0(jn0 jn0Var) {
        fx9 fx9Var = (fx9) this.b;
        if (jn0Var != null && (jn0Var.b instanceof TL_iv.pageBlockMap) && an.L1(fx9Var)) {
            s42 s42Var = new s42(fx9Var.getParentActivity(), fx9Var, false, false, false, fx9Var.getResourceProvider());
            s42Var.g3 = new hoh((byte) 25);
            s42Var.T0 = true;
            s42Var.E2.setVisibility(8);
            s42Var.y4 = new ek8((Object) fx9Var, (Object) jn0Var, (Object) s42Var, (byte) 6);
            s42Var.v0();
            s42Var.show();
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

    @Override // ov9
    public final void f2() {
        switch (this.a) {
            case 26:
                oy9 oy9Var = ((fv9) this.b).S;
                if (oy9Var != null) {
                    oy9Var.a.f4();
                    break;
                }
                break;
            default:
                ny9 ny9Var = ((rz9) this.b).R;
                if (ny9Var != null) {
                    ny9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // zo8
    public final boolean g() {
        return true;
    }

    @Override // tk6
    public final void g0(int i, int i2) {
        ((un9) this.b).p(i, i2);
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

    @Override // uud
    public final void g2(long j) {
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null) {
            return;
        }
        vqbVar.D = j;
        vqbVar.j = true;
        n29Var.w(true);
    }

    @Override // uc8
    public final float get() {
        as8 as8Var = (as8) this.b;
        o31 currentBrush = as8Var.e.getCurrentBrush();
        int i = as8Var.a;
        return currentBrush == null ? rm8.e(i).i : rm8.e(i).f("-1", currentBrush.c());
    }

    @Override // m60
    public final void h(int i) {
        jv6 jv6Var;
        pz6 pz6Var = (pz6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (jv6Var = pz6Var.g1) != null) {
            jv6Var.d(i);
        }
        ea7 ea7Var = pz6Var.e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new bf((Object) ea7Var, i, (byte) 5));
        }
    }

    @Override // tie
    public final void i(int i, int i2) {
        ((nw7) this.b).e.execute(new av((Object) this, i, i2, (byte) 12));
    }

    @Override // ple
    public final int i0() {
        return ((bo9) this.b).F();
    }

    @Override // tie
    public final void j(long j, boolean z) {
        if (j == 0) {
            ((nw7) this.b).t = true;
        }
        nw7 nw7Var = (nw7) this.b;
        nw7Var.s = j;
        nw7Var.e.execute(new nt2((Object) this, j, z, (byte) 1));
    }

    @Override // tie
    public final void j0() {
        ((nw7) this.b).b();
    }

    @Override // m60
    public final void k(boolean z) {
        ea7 ea7Var = ((pz6) this.b).e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new zde((byte) 3, ea7Var, z));
        }
    }

    @Override // m60
    public final void k0() {
        ((pz6) this.b).u();
    }

    @Override // tie
    public final void l(float f) {
        ((nw7) this.b).e.execute(new gv(this, f, (byte) 3));
    }

    @Override // sy9
    public final void l0(ty9 ty9Var, View view) {
        fx9 fx9Var = (fx9) this.b;
        w66 K = w66.K(fx9Var, view);
        K.h0 = true;
        fx9Var.getParentActivity();
        fx9Var.getResourceProvider();
        fx9Var.B0 = hz9.b(K, fx9Var, ty9Var, false);
    }

    @Override // uud
    public final void m(int i) {
        sp2 sp2Var = ((n29) this.b).I;
        if (sp2Var != null) {
            ArrayList arrayList = sp2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                rp2 rp2Var = (rp2) obj;
                if (rp2Var.a == i) {
                    rp2Var.b.f(true, 1.0f);
                    sp2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // yke
    public final void m0() {
        Iterator it = ((tv8) this.b).h.iterator();
        while (it.hasNext()) {
            qv8 qv8Var = (qv8) it.next();
            qv8Var.i.execute(new pv8(qv8Var.h, (byte) 1));
        }
    }

    @Override // ov9
    public final void m1(int i, int i2) {
        jx9 jx9Var;
        jx9 jx9Var2;
        switch (this.a) {
            case 26:
                oy9 oy9Var = ((fv9) this.b).S;
                if (oy9Var != null && (jx9Var = oy9Var.a.U3) != null) {
                    jx9Var.f(i, i2);
                    break;
                }
                break;
            default:
                ny9 ny9Var = ((rz9) this.b).R;
                if (ny9Var != null && (jx9Var2 = ny9Var.a.U3) != null) {
                    jx9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // m60
    public final void n(long j) {
        pz6 pz6Var = (pz6) this.b;
        pz6Var.r1 = true;
        ea7 ea7Var = pz6Var.e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new hv((Object) ea7Var, j, (byte) 2));
        }
    }

    @Override // m60
    public final void n0(Exception exc) {
        flf.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        ea7 ea7Var = ((pz6) this.b).e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new a60(ea7Var, exc, (byte) 1));
        }
    }

    @Override // tk6
    public final void n1(int i, int i2) {
        ((un9) this.b).n(i, i2, null);
    }

    @Override // sy9
    public final boolean o(float f) {
        fx9 fx9Var = (fx9) this.b;
        FrameLayout frameLayout = fx9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        fx9Var.H0(z, true);
        return z;
    }

    @Override // m60
    public final void o0() {
        ((pz6) this.b).o1 = true;
    }

    @Override // yba
    public final boolean o1(int i, View view) {
        return false;
    }

    @Override // sy9
    public final void onContentChanged() {
        fx9 fx9Var = (fx9) this.b;
        if (fx9Var.C0 != null) {
            boolean r3 = fx9Var.T.r3();
            fx9Var.P0 = r3;
            fx9Var.C0.h(r3);
            fx9Var.C0.invalidate();
        }
        io3 io3Var = fx9Var.C0;
        if (io3Var != null) {
            io3Var.setLocked(fx9Var.r0());
        }
        Runnable runnable = fx9Var.Q0;
        an.r(runnable);
        an.i3(runnable, 1000L);
    }

    @Override // yke
    public final void onFirstFrameRendered() {
        Iterator it = ((tv8) this.b).h.iterator();
        while (it.hasNext()) {
            qv8 qv8Var = (qv8) it.next();
            qv8Var.i.execute(new pv8(qv8Var.h, (byte) 2));
        }
    }

    @Override // iw9
    public final boolean p() {
        d2a d2aVar = (d2a) this.b;
        cy9 cy9Var = d2aVar.I;
        if (cy9Var == null || d2aVar.a == null) {
            return false;
        }
        return cy9Var.a.e5();
    }

    @Override // sy9
    public final void p0() {
        fx9 fx9Var = (fx9) this.b;
        fx9Var.H0(false, true);
        int i = fx9Var.M0;
        fx9Var.K0(i != 2 ? i : 0, true);
    }

    @Override // uud
    public final void p1(float f, int i) {
        ArrayList arrayList;
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null || (arrayList = vqbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((vqb) n29Var.d.T.get(i)).V = f;
    }

    @Override // sy9
    public final void q(q2a q2aVar, String str) {
        fx9 fx9Var = (fx9) this.b;
        f0e f0eVar = fx9Var.D0;
        if (f0eVar == null) {
            f0eVar = new f0e(new uj9((Object) this, (byte) 6), fx9Var.getResourceProvider());
            fx9Var.D0 = f0eVar;
        }
        f0eVar.k(q2aVar, str);
    }

    @Override // tie
    public final void q0() {
        ((nw7) this.b).e.execute(new o47(this, (byte) 15));
    }

    @Override // cf1
    public final void r(boolean z) {
        bs8 bs8Var = (bs8) this.b;
        PhotoViewer photoViewer = bs8Var.Y1;
        cke ckeVar = photoViewer.J2;
        if (ckeVar != null) {
            if (z) {
                if (ckeVar.c0()) {
                    bs8Var.X1 = true;
                    photoViewer.n();
                    photoViewer.J2.f0();
                    return;
                }
                return;
            }
            if (bs8Var.X1) {
                bs8Var.X1 = false;
                if (photoViewer.K2 || photoViewer.U0()) {
                    return;
                }
                photoViewer.J2.g0();
            }
        }
    }

    @Override // uud
    public final void r0(boolean z) {
        n29 n29Var = (n29) this.b;
        if (n29Var.i()) {
            n29Var.I.getClass();
        }
        n29Var.x(-4, z);
    }

    @Override // ov9
    public final void s() {
        switch (this.a) {
            case 26:
                fv9 fv9Var = (fv9) this.b;
                oy9 oy9Var = fv9Var.S;
                if (oy9Var != null) {
                    oy9Var.a.c4(fv9Var.a);
                    break;
                }
                break;
            default:
                rz9 rz9Var = (rz9) this.b;
                ny9 ny9Var = rz9Var.R;
                if (ny9Var != null) {
                    ny9Var.a.c4(rz9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // m60
    public final void s0(jgg jggVar) {
        ea7 ea7Var = ((pz6) this.b).e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new d60(ea7Var, jggVar, (byte) 0));
        }
    }

    @Override // uud
    public final void s1(float f) {
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null) {
            return;
        }
        vqbVar.F = f;
        vqbVar.j = true;
        n29Var.w(true);
    }

    @Override // uud
    public final void t(float f) {
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null) {
            return;
        }
        vqbVar.u0 = f;
        vqbVar.j = true;
        n29Var.b();
    }

    @Override // yke
    public final void t0(ale aleVar) {
        Iterator it = ((tv8) this.b).h.iterator();
        while (it.hasNext()) {
            qv8 qv8Var = (qv8) it.next();
            lie a = lie.a(aleVar, -9223372036854775807L);
            qv8Var.i.execute(new h98((Object) qv8Var, (Object) qv8Var.h, (Object) a, (byte) 18));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 10:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // zo8
    public final void u() {
        nn8 nn8Var = (nn8) this.b;
        int size = nn8Var.b.size();
        wb wbVar = nn8Var.W;
        if (size != 0) {
            wbVar.invalidate();
            nn8Var.j0(true);
        } else {
            wbVar.setPivotX(0.0f);
            nn8Var.W.setPivotY(0.0f);
            nn8Var.j0(false);
        }
    }

    @Override // iw9
    public final void v(int i, int i2) {
        jx9 jx9Var;
        d2a d2aVar = (d2a) this.b;
        cy9 cy9Var = d2aVar.I;
        if (cy9Var == null || d2aVar.a == null || (jx9Var = cy9Var.a.U3) == null) {
            return;
        }
        jx9Var.f(i, i2);
    }

    @Override // iw9
    public final boolean v0(jw9 jw9Var) {
        return false;
    }

    @Override // zo8
    public final void x(Editable editable) {
        nn8 nn8Var = (nn8) this.b;
        a14 a14Var = nn8Var.S;
        nn8Var.a = editable;
        a14Var.setText(editable);
    }

    @Override // cf1
    public final long x0() {
        return ((bs8) this.b).getCaptionsTrimStart();
    }

    @Override // tk6
    public final void y(int i, int i2) {
        ((un9) this.b).j(i, i2);
    }

    @Override // cf1
    public final void y0(if1 if1Var) {
        ((bs8) this.b).U(if1Var);
    }

    @Override // iw9
    public final void y1(Editable editable) {
        d2a d2aVar = (d2a) this.b;
        jn0 jn0Var = d2aVar.a;
        if (jn0Var != null) {
            jn0Var.s = true;
            jn0Var.r = d2aVar.r.u2;
        }
        d2aVar.w();
        cy9 cy9Var = d2aVar.I;
        if (cy9Var == null || d2aVar.a == null) {
            return;
        }
        cy9Var.a();
    }

    @Override // uud
    public final void z(float f) {
        n29 n29Var = (n29) this.b;
        vqb vqbVar = n29Var.d;
        if (vqbVar == null) {
            return;
        }
        vqbVar.G = f;
        vqbVar.j = true;
        n29Var.b();
    }

    @Override // sy9
    public final w66 z0(View view) {
        return w66.K((fx9) this.b, view);
    }

    public /* synthetic */ jc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ jc5(byte b) {
        this.a = b;
    }

    public jc5(Bundle bundle) {
        this.a = (byte) 14;
        this.b = new Bundle(bundle);
    }

    @Override // zq9
    public final void F() {
    }

    @Override // zo8
    public final void Q() {
    }

    @Override // sy9
    public final void d0() {
    }

    @Override // yba
    public final void f() {
    }

    @Override // yke
    public final void u0() {
    }

    @Override // iw9
    public final void w0() {
    }

    @Override // iw9
    public final void H1(jw9 jw9Var) {
    }

    @Override // sy9
    public final void h0(int i) {
    }

    @Override // sy9
    public final void Y(jw9 jw9Var, boolean z) {
    }
}

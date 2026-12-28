// default package

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p77 implements u3a, nw3, ud1, ac1, lb8, lm8, x53, f3a, adf, jne, mkb, rdf, ok, du5, yb4, acf, rfa, x65 {
    public final /* synthetic */ byte a;
    public final Object b;

    public p77(String str, Charset charset) {
        int i;
        this.a = (byte) 1;
        mw3 mw3Var = new mw3(str, charset);
        int i2 = 0;
        int i3 = -1;
        if (!str.isEmpty()) {
            CharsetEncoder[] charsetEncoderArr = mw3Var.a;
            if (charsetEncoderArr.length != 1) {
                int length = str.length();
                tm7[][] tm7VarArr = (tm7[][]) Array.newInstance((Class<?>) tm7.class, length + 1, charsetEncoderArr.length);
                G(str, mw3Var, tm7VarArr, 0, null);
                for (int i4 = 1; i4 <= length; i4++) {
                    for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                        tm7 tm7Var = tm7VarArr[i4][i5];
                        if (tm7Var != null && i4 < length) {
                            G(str, mw3Var, tm7VarArr, i4, tm7Var);
                        }
                    }
                    for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                        tm7VarArr[i4 - 1][i6] = null;
                    }
                }
                int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
                    tm7 tm7Var2 = tm7VarArr[length][i8];
                    if (tm7Var2 != null && (i = tm7Var2.f) < i7) {
                        i3 = i8;
                        i7 = i;
                    }
                }
                if (i3 < 0) {
                    vce.b(ss6.o("Failed to encode \"", str, "\""));
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                tm7 tm7Var3 = tm7VarArr[length][i3];
                while (tm7Var3 != null) {
                    tm7 tm7Var4 = tm7Var3.e;
                    int i9 = tm7Var3.d;
                    if (tm7Var3.c) {
                        arrayList.add(0, 1000);
                    } else {
                        byte b = tm7Var3.b;
                        int i10 = tm7Var3.a;
                        byte[] bytes = b == 2 ? str.substring(i10, i10 + 2).getBytes(charsetEncoderArr[i9].charset()) : String.valueOf(str.charAt(i10)).getBytes(charsetEncoderArr[i9].charset());
                        for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                            arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                        }
                    }
                    if ((tm7Var4 == null ? 0 : tm7Var4.d) != i9) {
                        arrayList.add(0, Integer.valueOf(yl1.a(charsetEncoderArr[i9].charset()).a[0] + 256));
                    }
                    tm7Var3 = tm7Var4;
                }
                int size = arrayList.size();
                int[] iArr = new int[size];
                while (i2 < size) {
                    iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
                    i2++;
                }
                this.b = iArr;
                return;
            }
        }
        this.b = new int[str.length()];
        while (i2 < ((int[]) this.b).length) {
            char charAt = str.charAt(i2);
            int[] iArr2 = (int[]) this.b;
            if (charAt == 65535) {
                charAt = 1000;
            }
            iArr2[i2] = charAt;
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void G(String str, mw3 mw3Var, tm7[][] tm7VarArr, int i, tm7 tm7Var) {
        tm7 tm7Var2;
        tm7 tm7Var3;
        int i2 = i;
        CharsetEncoder[] charsetEncoderArr = mw3Var.a;
        char charAt = str.charAt(i2);
        String substring = mw3.c(i2, str) ? str.substring(i2, i2 + 2) : null;
        int i3 = mw3Var.b;
        int length = charsetEncoderArr.length;
        if (i3 < 0 || (substring == null ? !(charAt == 65535 || mw3.b(charsetEncoderArr[i3], charAt)) : !mw3Var.a(i3, substring))) {
            i3 = 0;
        } else {
            length = i3 + 1;
        }
        int i4 = length;
        int i5 = i3;
        while (i5 < i4) {
            if (substring != null) {
                if (!mw3Var.a(i5, substring)) {
                    i5++;
                    i2 = i;
                }
                int i6 = substring == null ? 2 : 1;
                tm7Var2 = new tm7(str, i2, i6, mw3Var, i5, tm7Var);
                tm7[] tm7VarArr2 = tm7VarArr[i2 + i6];
                int i7 = tm7Var2.d;
                tm7Var3 = tm7VarArr2[i7];
                if (tm7Var3 != null || tm7Var3.f > tm7Var2.f) {
                    tm7VarArr2[i7] = tm7Var2;
                }
                i5++;
                i2 = i;
            } else {
                if (charAt != 65535 && !mw3.b(charsetEncoderArr[i5], charAt)) {
                    i5++;
                    i2 = i;
                }
                int i62 = substring == null ? 2 : 1;
                tm7Var2 = new tm7(str, i2, i62, mw3Var, i5, tm7Var);
                tm7[] tm7VarArr22 = tm7VarArr[i2 + i62];
                int i72 = tm7Var2.d;
                tm7Var3 = tm7VarArr22[i72];
                if (tm7Var3 != null) {
                }
                tm7VarArr22[i72] = tm7Var2;
                i5++;
                i2 = i;
            }
        }
    }

    @Override // x65
    public final long B() {
        return ((wn7) this.b).i0;
    }

    @Override // ac1
    public final String B0() {
        return null;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        ((xo9) this.b).E0(i, i2, z);
    }

    @Override // rdf
    public final int E() {
        return ((vf9) this.b).C();
    }

    @Override // ud1
    public final long E0() {
        kgb kgbVar = ((bjb) this.b).R1;
        if (kgbVar == null) {
            return 0L;
        }
        return (long) (kgbVar.Z * kgbVar.h0);
    }

    @Override // jne
    public final void F(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.s0 = f;
        kgbVar.j = true;
        av8Var.y(true);
    }

    @Override // ud1
    public final void F0(ae1 ae1Var) {
        ((bjb) this.b).U(ae1Var);
    }

    @Override // u3a
    public final void F1(ArrayList arrayList) {
        x77 x77Var = (x77) this.b;
        String str = x77Var.d0;
        if (str != null) {
            x77Var.U(str, x77Var.g0, x77Var.h0, x77Var.f0, x77Var.e0);
        }
    }

    @Override // jne
    public final void H(boolean z) {
        av8 av8Var = (av8) this.b;
        if (av8Var.i()) {
            av8Var.I.getClass();
        }
        av8Var.x(-4, z);
    }

    @Override // ud1
    public final ae1 I() {
        u58 u58Var = ((bjb) this.b).v0;
        for (int i = 0; i < u58Var.getChildCount(); i++) {
            if (u58Var.getChildAt(i) instanceof ae1) {
                return (ae1) u58Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // jne
    public final void K(float f, int i) {
        ArrayList arrayList;
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null || (arrayList = kgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((kgb) av8Var.d.T.get(i)).P = f;
    }

    @Override // ud1
    public final void K0(long j) {
        ea4 ea4Var;
        mjb mjbVar = ((bjb) this.b).M1;
        if (mjbVar != null) {
            ccf ccfVar = mjbVar.e;
            if (ccfVar == null || ((ea4Var = ccfVar.d) != null && ea4Var.c0())) {
                mjbVar.m(j);
            }
        }
    }

    @Override // rdf
    public final int L() {
        vf9 vf9Var = (vf9) this.b;
        return vf9Var.m - vf9Var.D();
    }

    @Override // u3a
    public final xo6 L0() {
        return null;
    }

    @Override // lm8
    public final TextureView M() {
        return null;
    }

    @Override // ud1
    public final void M0(n74 n74Var) {
        ((bjb) this.b).v0(n74Var);
    }

    @Override // lb8
    public final void N(h7e h7eVar) {
        m mVar = (m) this.b;
        mVar.M0 = h7eVar;
        mVar.P0(h7eVar.info);
    }

    @Override // ac1
    public final void N0(to7 to7Var) {
        u98 u98Var = (u98) this.b;
        if (!TextUtils.isEmpty(to7Var.b)) {
            u98Var.c0[0].setText(to7Var.b);
        }
        if (!TextUtils.isEmpty(to7Var.d)) {
            u98Var.c0[1].setText(to7Var.d);
        }
        if (!TextUtils.isEmpty(to7Var.c)) {
            u98Var.c0[2].setText(to7Var.c);
        }
        int i = to7Var.n;
        if (i != 0) {
            if (i == 1) {
                u98Var.x = "male";
                u98Var.c0[4].setText(ki6.M0(2131747073, null));
            } else if (i == 2) {
                u98Var.x = "female";
                u98Var.c0[4].setText(ki6.M0(2131747134, null));
            }
        }
        if (!TextUtils.isEmpty(to7Var.m)) {
            String str = to7Var.m;
            u98Var.s = str;
            String str2 = (String) u98Var.c1.get(str);
            if (str2 != null) {
                u98Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(to7Var.l)) {
            String str3 = to7Var.l;
            u98Var.w = str3;
            String str4 = (String) u98Var.c1.get(str3);
            if (str4 != null) {
                u98Var.c0[6].setText(str4);
            }
        }
        int i2 = to7Var.k;
        if (i2 <= 0 || to7Var.j <= 0 || to7Var.i <= 0) {
            return;
        }
        u98Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(to7Var.j), Integer.valueOf(to7Var.i)));
    }

    @Override // jne
    public final void O(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.P = f;
        av8Var.b();
    }

    @Override // rfa
    public final void P() {
        vfa vfaVar = (vfa) this.b;
        HashMap hashMap = vfaVar.n;
        vfaVar.getNotificationCenter().k(yv7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override // rfa
    public final void Q(Location location) {
        vfa vfaVar = (vfa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        u0c u0cVar = new u0c();
        tL_messageMediaGeo.geo = u0cVar;
        u0cVar.lat = nm.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = nm.c0(location.getLongitude());
        HashMap hashMap = vfaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            xa7 xa7Var = (xa7) ((Map.Entry) it.next()).getValue();
            vfaVar.q0(tfa.e(tL_messageMediaGeo, xa7.E0(xa7Var.k), xa7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // x53
    public final void Q0(boolean z) {
        rg8 rg8Var = ((sg8) this.b).a;
        if (rg8Var != null) {
            ((dj8) rg8Var).b(z);
        }
    }

    @Override // rdf
    public final View R(int i) {
        return ((vf9) this.b).q(i);
    }

    @Override // ud1
    public final long S() {
        mjb mjbVar = ((bjb) this.b).M1;
        if (mjbVar != null) {
            return mjbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // jne
    public final void T(long j) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.r0 = j;
        kgbVar.j = true;
        av8Var.y(true);
    }

    @Override // ac1
    public final boolean U(String str, tb1 tb1Var) {
        return false;
    }

    @Override // ud1
    public final FrameLayout V() {
        return (bjb) this.b;
    }

    @Override // x65
    public final void W(int i, int i2, float f, float f2, Matrix matrix) {
        Object obj = this.b;
        wn7 wn7Var = (wn7) obj;
        if (!(wn7Var.t != null)) {
            wn7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = wn7Var.getIntrinsicWidth();
        float intrinsicHeight = wn7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((wn7) obj).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // jne
    public final void X(boolean z) {
        by9 by9Var;
        xjb xjbVar = ((mjb) ((av8) this.b)).G0;
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null) {
            by9 by9Var2 = null;
            if (!z) {
                if (bjbVar.getSelectedEntity() instanceof by9) {
                    xjbVar.z1.x0(null, true);
                    return;
                }
                return;
            }
            if (bjbVar.getSelectedEntity() instanceof by9) {
                return;
            }
            u58 u58Var = xjbVar.z1.v0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= u58Var.getChildCount()) {
                    by9Var = null;
                    break;
                }
                View childAt = u58Var.getChildAt(i2);
                if (childAt instanceof by9) {
                    by9Var = (by9) childAt;
                    break;
                }
                i2++;
            }
            if (by9Var != null) {
                bjb bjbVar2 = xjbVar.z1;
                u58 u58Var2 = bjbVar2.v0;
                while (true) {
                    if (i >= u58Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = u58Var2.getChildAt(i);
                    if (childAt2 instanceof by9) {
                        by9Var2 = (by9) childAt2;
                        break;
                    }
                    i++;
                }
                bjbVar2.x0(by9Var2, true);
            }
        }
    }

    @Override // yb4
    public final axe X0(int i, int i2) {
        axe X0 = ((yb4) this.b).X0(i, i2);
        return i2 != 1 ? X0 : new rz9(X0);
    }

    @Override // jne
    public final void Y(float f, int i) {
        ArrayList arrayList;
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null || (arrayList = kgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((kgb) av8Var.d.T.get(i)).V = f;
    }

    @Override // jne
    public final void Z(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.F = f;
        kgbVar.j = true;
        av8Var.w(true);
    }

    @Override // yb4
    public final void Z0(f7a f7aVar) {
        ((yb4) this.b).Z0(f7aVar);
    }

    @Override // f3a, vk4
    public final void a(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ai8 ai8Var = (ai8) obj;
                zh8[] zh8VarArr = ai8Var.n;
                if (f != 1.0f || zh8VarArr[1].getVisibility() == 0) {
                    if (ai8Var.w) {
                        zh8VarArr[0].setTranslationX((-f) * r10.getMeasuredWidth());
                        zh8VarArr[1].setTranslationX(zh8VarArr[0].getMeasuredWidth() - (f * zh8VarArr[0].getMeasuredWidth()));
                    } else {
                        zh8VarArr[0].setTranslationX(r10.getMeasuredWidth() * f);
                        zh8VarArr[1].setTranslationX((f * zh8VarArr[0].getMeasuredWidth()) - zh8VarArr[0].getMeasuredWidth());
                    }
                    if (f == 1.0f) {
                        zh8 zh8Var = zh8VarArr[0];
                        zh8VarArr[0] = zh8VarArr[1];
                        zh8VarArr[1] = zh8Var;
                        zh8Var.setVisibility(8);
                        break;
                    }
                }
                break;
            default:
                uqa uqaVar = (uqa) obj;
                r7 r7Var = uqaVar.e0;
                spa[] spaVarArr = uqaVar.b0;
                if (f != 1.0f || spaVarArr[1].getVisibility() == 0) {
                    if (uqaVar.a1) {
                        spaVarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                        spaVarArr[1].setTranslationX(spaVarArr[0].getMeasuredWidth() - (spaVarArr[0].getMeasuredWidth() * f));
                    } else {
                        spaVarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                        spaVarArr[1].setTranslationX((spaVarArr[0].getMeasuredWidth() * f) - spaVarArr[0].getMeasuredWidth());
                    }
                    uqaVar.a1(uqaVar.getTabProgress());
                    float W = uqaVar.W(f);
                    uqaVar.g0 = W;
                    uqaVar.i0.setVisibility((W == 0.0f || !uqaVar.q() || uqaVar.o0()) ? 4 : 0);
                    if (r7Var == null || uqaVar.q()) {
                        uqaVar.f0 = uqaVar.X(f);
                        uqaVar.R1();
                    } else {
                        uqaVar.setSearchItemVisibility(uqaVar.z0() ? 8 : 4);
                        uqaVar.f0 = 0.0f;
                    }
                    uqaVar.M1(false);
                    if (f == 1.0f) {
                        spa spaVar = spaVarArr[0];
                        spaVarArr[0] = spaVarArr[1];
                        spaVarArr[1] = spaVar;
                        spaVar.setVisibility(8);
                        if (r7Var != null && uqaVar.o0 == 2) {
                            uqaVar.setSearchItemVisibility(uqaVar.z0() ? 8 : 4);
                        }
                        uqaVar.o0 = (byte) 0;
                        uqaVar.w1();
                        break;
                    }
                }
                break;
        }
    }

    @Override // lm8
    public final void a0(xa7 xa7Var) {
        ((hkb) ((bf8) this.b).u1).f(false);
    }

    @Override // f3a
    public final void b(int i, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ai8 ai8Var = (ai8) obj;
                zh8[] zh8VarArr = ai8Var.n;
                if (zh8VarArr[0].e != i) {
                    ai8Var.e = i == ai8Var.h.getFirstTabId();
                    zh8 zh8Var = zh8VarArr[1];
                    zh8Var.e = i;
                    zh8Var.setVisibility(0);
                    ai8Var.w0(true);
                    ai8Var.w = z;
                    r7 r7Var = ai8Var.c;
                    if (i != 0) {
                        r7Var.setSearchFieldHint(ki6.M0(2131745326, null));
                        break;
                    } else {
                        r7Var.setSearchFieldHint(ki6.M0(2131745323, null));
                        break;
                    }
                }
                break;
            default:
                uqa uqaVar = (uqa) obj;
                uqaVar.R0 = true;
                spa[] spaVarArr = uqaVar.b0;
                if (spaVarArr[0].y != i) {
                    noa noaVar = uqaVar.P;
                    if (noaVar != null && i == 8) {
                        noaVar.b.h(1.0f, 0);
                    }
                    spa spaVar = spaVarArr[1];
                    spaVar.y = i;
                    spaVar.setVisibility(0);
                    uqaVar.k0();
                    uqaVar.E1(true);
                    uqaVar.a1 = z;
                    uqaVar.Z0();
                    uqaVar.m(!uqaVar.w0(i));
                    uqaVar.M1(true);
                    break;
                }
                break;
        }
    }

    @Override // rdf
    public final int b0(View view) {
        return vf9.x(view) + ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).rightMargin;
    }

    @Override // jne
    public final void c0(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.E = f;
        kgbVar.j = true;
        av8Var.w(true);
    }

    @Override // nw3
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            as3.f(String.valueOf(i));
            return (char) 0;
        }
        if (l(i)) {
            ji6.l(rh4.p(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        if (i < 0 || i >= iArr.length) {
            as3.f(String.valueOf(i));
            return (char) 0;
        }
        int i2 = iArr[i];
        if (i2 == 1000) {
            return (char) 65535;
        }
        return (char) i2;
    }

    @Override // jne
    public final void d(int i) {
        en2 en2Var = ((av8) this.b).I;
        if (en2Var != null) {
            ArrayList arrayList = en2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                dn2 dn2Var = (dn2) obj;
                if (dn2Var.a == i) {
                    dn2Var.b.f(true, 1.0f);
                    en2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // jne
    public final void d0(float f, int i) {
        ArrayList arrayList;
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null || (arrayList = kgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((kgb) av8Var.d.T.get(i)).W = f;
    }

    @Override // adf
    public final void e(edf edfVar) {
        Iterator it = ((jo8) this.b).h.iterator();
        while (it.hasNext()) {
            go8 go8Var = (go8) it.next();
            go8Var.i.execute(new nd8(go8Var.h, edfVar, (byte) 16));
        }
    }

    public final void e0() {
        si9 si9Var = ((ui9) this.b).d;
        if (si9Var != null) {
            ri9 ri9Var = si9Var.s;
            if (ri9Var != null) {
                si9Var.cancelRunnable(ri9Var);
                si9Var.s = null;
            }
            ri9 ri9Var2 = new ri9(si9Var, (byte) 2);
            si9Var.s = ri9Var2;
            si9Var.postRunnable(ri9Var2, 1L);
        }
    }

    @Override // f3a, vk4
    public final void f() {
        int a;
        switch (this.a) {
            case 9:
                break;
            default:
                uqa uqaVar = (uqa) this.b;
                uqaVar.R0 = true;
                uqaVar.w();
                spa[] spaVarArr = uqaVar.b0;
                int i = spaVarArr[0].y;
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i == 3) {
                            a = nm.M(100.0f);
                        } else if (i != 4) {
                            a = i != 5 ? nm.M(58.0f) : nm.M(60.0f);
                        }
                    }
                    a = nm.M(56.0f);
                } else {
                    a = yqa.a(1);
                }
                spa spaVar = spaVarArr[0];
                int i2 = spaVar.y;
                poa poaVar = spaVar.s;
                if ((i2 == 0 ? (poaVar.K0() / uqaVar.f1[0]) * a : poaVar.K0() * a) < spaVarArr[0].h.getMeasuredHeight() * 1.2f) {
                    spaVarArr[0].h.E0(0);
                    break;
                } else {
                    m27 m27Var = spaVarArr[0].x;
                    m27Var.b = 1;
                    m27Var.d(0, 0, false, false);
                    break;
                }
                break;
        }
    }

    @Override // jne
    public final void f0(float f) {
        kgb kgbVar = ((av8) this.b).d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.a0 = f;
        kgbVar.j = true;
    }

    @Override // jne
    public final void g(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.u0 = f;
        kgbVar.j = true;
        av8Var.b();
    }

    @Override // ud1
    public final long g0() {
        kgb kgbVar = ((bjb) this.b).R1;
        if (kgbVar == null) {
            return 0L;
        }
        return (long) (kgbVar.a0 * kgbVar.h0);
    }

    @Override // mkb
    public final boolean h(long j, int i, int i2, int i3, nkb nkbVar) {
        ImageReceiver imageReceiver;
        z39 z39Var;
        z39 z39Var2;
        nkbVar.b = null;
        nkbVar.c = null;
        az8 az8Var = (az8) this.b;
        yy8 yy8Var = az8Var.h;
        ArrayList arrayList = az8Var.x;
        if (az8Var.R < 0.2f) {
            nkbVar.b = yy8Var.getImageReceiver();
            nkbVar.c = null;
            nkbVar.a = yy8Var;
            nkbVar.h = 0.0f;
            nkbVar.i = nm.q.y;
            nkbVar.g = (View) az8Var.getParent();
            nkbVar.d = az8Var.H;
            nkbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                z39Var = null;
                z39Var2 = null;
                break;
            }
            z39 z39Var3 = (z39) arrayList.get(i4);
            if (z39Var3.e < 1.0f || z39Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                z39 d = ProfileStoriesView.d(i5 >= 0 ? (z39) arrayList.get(i5) : null, i6 >= 0 ? (z39) arrayList.get(i6) : null, z39Var3);
                imageReceiver = z39Var3.b;
                z39Var2 = d;
                z39Var = z39Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        nkbVar.c = imageReceiver;
        nkbVar.b = null;
        nkbVar.a = az8Var;
        nkbVar.h = 0.0f;
        nkbVar.i = nm.q.y;
        nkbVar.g = (View) az8Var.getParent();
        if (z39Var == null || z39Var2 == null) {
            nkbVar.f = null;
            return true;
        }
        nkbVar.f = new qi(this, new RectF(z39Var.m), z39Var, new RectF(z39Var2.m), z39Var2);
        return true;
    }

    @Override // jne
    public final void h0() {
        ((av8) this.b).p(null);
    }

    @Override // x53
    public final void h1() {
        rg8 rg8Var = ((sg8) this.b).a;
        if (rg8Var != null) {
            PhotoViewer photoViewer = ((dj8) rg8Var).a;
            if (photoViewer.g2 == 1) {
                photoViewer.K2 = true;
                photoViewer.C2();
            }
        }
    }

    @Override // lm8
    public final void i(xa7 xa7Var) {
        ((hkb) ((bf8) this.b).u1).f(true);
    }

    @Override // rdf
    public final int j(View view) {
        return vf9.w(view) - ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).leftMargin;
    }

    public final nja j0(JSONObject jSONObject) {
        eka gn7Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            gn7Var = new q7i((byte) 18);
        } else {
            gn7Var = new gn7();
        }
        return gn7Var.M0((q7i) this.b, jSONObject);
    }

    @Override // nw3
    public final int k(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            as3.f(String.valueOf(i));
            return 0;
        }
        if (l(i)) {
            return iArr[i] - 256;
        }
        ji6.l(rh4.p(i, "value at ", " is not an ECI but a character"));
        return 0;
    }

    @Override // jne
    public final void k0(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.t0 = f;
        kgbVar.j = true;
        av8Var.y(true);
    }

    @Override // nw3
    public final boolean l(int i) {
        if (i >= 0) {
            int[] iArr = (int[]) this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        as3.f(String.valueOf(i));
        return false;
    }

    @Override // x53
    public final void l0() {
        rg8 rg8Var = ((sg8) this.b).a;
        if (rg8Var != null) {
            ((dj8) rg8Var).a.i0.invalidate();
        }
    }

    @Override // u3a
    public final boolean l1(int i) {
        return true;
    }

    @Override // nw3
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override // ud1
    public final void m(boolean z) {
        mjb mjbVar = ((bjb) this.b).M1;
        if (mjbVar != null) {
            mjbVar.x(-8713, z);
        }
    }

    @Override // jne
    public final void m0(int i, long j) {
        ArrayList arrayList;
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null || (arrayList = kgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((kgb) av8Var.d.T.get(i)).X = j;
    }

    @Override // jne
    public final void n(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.G = f;
        kgbVar.j = true;
        av8Var.b();
    }

    @Override // yb4
    public final void n0() {
        ((yb4) this.b).n0();
    }

    @Override // ud1
    public final FrameLayout o() {
        return ((bjb) this.b).s1;
    }

    public final void o0(kg9 kg9Var, b99 b99Var, b99 b99Var2) {
        int i;
        int i2;
        boolean z;
        kg9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(kg9Var);
        recyclerView.h(kg9Var);
        kg9Var.q(false);
        fua fuaVar = (fua) recyclerView.g0;
        fuaVar.getClass();
        int i4 = b99Var.b;
        int i5 = b99Var.c;
        View view = kg9Var.a;
        if (b99Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = b99Var2.b;
            i = b99Var2.c;
            i2 = i6;
        }
        if (kg9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = kg9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            kg9Var.i = (kg9Var.h - i8) + (i8 * 1000);
            fuaVar.s(kg9Var, b99Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = fuaVar.r(kg9Var, b99Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override // adf
    public final void onFirstFrameRendered() {
        Iterator it = ((jo8) this.b).h.iterator();
        while (it.hasNext()) {
            go8 go8Var = (go8) it.next();
            go8Var.i.execute(new fo8(go8Var.h, (byte) 2));
        }
    }

    @Override // acf
    public final void onRenderedFirstFrame() {
        nm.h3(new vm9(this, (byte) 27));
    }

    @Override // acf
    public final void onStateChanged(boolean z, int i) {
        n6a n6aVar = (n6a) this.b;
        if (i == 4) {
            n6aVar.dismiss();
        } else {
            nm.r(n6aVar.e0);
            nm.i3(n6aVar.e0, 16L);
        }
    }

    @Override // acf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
        ((ns9) this.b).u0(true);
    }

    @Override // adf
    public final void p0() {
        Iterator it = ((jo8) this.b).h.iterator();
        while (it.hasNext()) {
            go8 go8Var = (go8) it.next();
            go8Var.i.execute(new fo8(go8Var.h, (byte) 1));
        }
    }

    @Override // u3a
    public final void q(int i) {
        ((x77) this.b).f();
    }

    public final void q0(kg9 kg9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        vf9 vf9Var = recyclerView.y;
        View view = kg9Var.a;
        ij2 ij2Var = recyclerView.b;
        w37 w37Var = vf9Var.a;
        f98 f98Var = (f98) w37Var.b;
        int indexOfChild = ((RecyclerView) f98Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((ti2) w37Var.c).I(indexOfChild)) {
                w37Var.s0(view);
            }
            f98Var.B(indexOfChild);
        }
        ij2Var.h(view);
    }

    @Override // jne
    public final void r(long j, boolean z) {
        av8 av8Var = (av8) this.b;
        if (!z) {
            av8Var.m(j);
            return;
        }
        ccf ccfVar = av8Var.e;
        if (ccfVar != null) {
            ccfVar.p0(j, true);
            return;
        }
        if (av8Var.i()) {
            av8Var.I.m(j, true);
            return;
        }
        ccf ccfVar2 = av8Var.H;
        if (ccfVar2 != null) {
            ccfVar2.p0(j, false);
        }
    }

    @Override // u3a
    public final xo6 r0() {
        return null;
    }

    @Override // mkb
    public final void s(long j, int i, le8 le8Var) {
        az8 az8Var = (az8) this.b;
        int i2 = ProfileStoriesView.w0;
        az8Var.f(true, false);
        le8Var.run();
    }

    @Override // jne
    public final void s0(long j) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.D = j;
        kgbVar.j = true;
        av8Var.w(true);
    }

    @Override // nw3
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > ((int[]) this.b).length) {
            as3.f(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (l(i)) {
                ji6.l(rh4.p(i, "value at ", " is not a character but an ECI"));
                return null;
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    @Override // f3a
    public final boolean t0(int i, View view) {
        rzc rzcVar;
        xkc xkcVar;
        switch (this.a) {
            case 9:
                return false;
            default:
                uqa uqaVar = (uqa) this.b;
                e eVar = uqaVar.k1;
                if (eVar == null) {
                    return false;
                }
                boolean q0 = uqaVar.q0();
                if (uqa.a0(i, q0) == null) {
                    return false;
                }
                byte b = 5;
                if (q0) {
                    if (!pe2.w(5, eVar.getMessagesController().O0(Long.valueOf(uqaVar.W0.id)))) {
                        return false;
                    }
                    xkcVar = uqaVar.W0.main_tab;
                } else {
                    if (uqaVar.c1 != eVar.getUserConfig().e() || (rzcVar = uqaVar.X0) == null) {
                        return false;
                    }
                    xkcVar = rzcVar.main_tab;
                }
                if (xkcVar != null && (i == uqa.b0(xkcVar) || uqaVar.I1 == i)) {
                    return false;
                }
                g16 K = g16.K(eVar, view);
                K.Z(aje.Z(nm.M(24.0f), aje.u0(aje.X5, uqaVar.u1)));
                K.b(R.drawable.tabs_reorder, ki6.M0(2131746186, null), new fa4(this, q0, i, b), false);
                K.c0();
                return true;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (l(i)) {
                        sb.append("ECI(");
                        sb.append(k(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // jne
    public final void u() {
        av8 av8Var = (av8) this.b;
        av8Var.s(null, null, true);
        xjb xjbVar = ((mjb) av8Var).G0;
        mjb mjbVar = xjbVar.b1;
        if (mjbVar != null) {
            mjbVar.s(null, null, true);
        }
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null) {
            bjbVar.h0();
        }
        njb njbVar = xjbVar.g1;
        if (njbVar != null) {
            njbVar.setHasRoundVideo(false);
        }
        kgb kgbVar = xjbVar.O1;
        if (kgbVar != null) {
            File file = kgbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                kgbVar = xjbVar.O1;
                kgbVar.o0 = null;
            }
            if (kgbVar.p0 != null) {
                try {
                    new File(xjbVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                xjbVar.O1.p0 = null;
            }
        }
    }

    @Override // adf
    public final void u0(cdf cdfVar) {
        Iterator it = ((jo8) this.b).h.iterator();
        while (it.hasNext()) {
            go8 go8Var = (go8) it.next();
            laf a = laf.a(cdfVar, -9223372036854775807L);
            go8Var.i.execute(new o28((Object) go8Var, (Object) go8Var.h, (Object) a, (byte) 18));
        }
    }

    @Override // lb8
    public final boolean v(String str, String str2, boolean z, n5c n5cVar, bic bicVar) {
        return false;
    }

    @Override // ud1
    public final wie x() {
        return ((bjb) this.b).m1;
    }

    @Override // ud1
    public final ae1 y() {
        bjb bjbVar = (bjb) this.b;
        bjbVar.V1 = true;
        return bjbVar.Y();
    }

    @Override // jne
    public final void z(boolean z, float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar != null) {
            kgbVar.Z = f;
            kgbVar.j = true;
            ccf ccfVar = av8Var.e;
            if (ccfVar == null || ccfVar.U() == -9223372036854775807L) {
                return;
            }
            av8Var.m((long) (f * av8Var.e.U()));
        }
    }

    @Override // x53
    public final void z0(boolean z) {
        ((sg8) this.b).c.setAspectLock(z);
    }

    @Override // acf
    public final void onRenderedFirstFrame(al alVar) {
    }

    private final void i0() {
    }

    @Override // adf
    public final void A0() {
    }

    @Override // ac1
    public final void onDismiss() {
    }

    @Override // lb8
    public final void t() {
    }

    @Override // ac1
    public final void D(String str) {
    }

    @Override // mkb
    public final void c(boolean z) {
    }

    @Override // acf
    public final void onSeekFinished(al alVar) {
    }

    @Override // acf
    public final void onSeekStarted(al alVar) {
    }

    @Override // acf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // lb8
    public final void w(p3d p3dVar) {
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
    }

    @Override // acf
    public final void onError(ccf ccfVar, Exception exc) {
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override // acf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    public p77(View view) {
        this.a = (byte) 29;
        if (Build.VERSION.SDK_INT >= 30) {
            dwa dwaVar = new dwa(view, (byte) 20);
            dwaVar.c = view;
            this.b = dwaVar;
            return;
        }
        this.b = new ph8((Object) view, (byte) 20);
    }

    public /* synthetic */ p77(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

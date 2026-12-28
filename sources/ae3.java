// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.Rating;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ae3 implements f3a, jna, iaf, iq5, b90, nga, mfe, z6a, uk2, ti9, xmb, vk4, a68 {
    public final /* synthetic */ byte a;
    public Object b;

    public ae3(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new tw4(5, 1.0f, false, (byte) 0);
                break;
            case 16:
                this.b = dv5.p();
                break;
            case 23:
                this.b = new Bundle();
                break;
            case 25:
                this.b = new z68();
                break;
            default:
                this.b = new xo6();
                break;
        }
    }

    public final void A() {
        ((bu4) this.b).d.R();
    }

    public final void B(eo6 eo6Var) {
        oo6 oo6Var = (oo6) this.b;
        boolean z = true;
        oo6Var.R = true;
        po6 po6Var = oo6Var.m0;
        po6Var.N = false;
        po6Var.R1(0, false);
        if (nm.P1()) {
            boolean z2 = po6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = po6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || po6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || po6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            mo6 mo6Var = oo6Var.a;
            if (mo6Var != null && "888".equals(mo6Var.getText().toString())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (po6Var.w) {
                po6Var.r.clear();
                if (!z2) {
                    po6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    po6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    po6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    po6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!po6Var.r.isEmpty()) {
                    SharedPreferences g1 = gj7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !po6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !po6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            po6Var.getParentActivity().requestPermissions((String[]) po6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131751694, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    ze zeVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        zeVar.X = ki6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        zeVar.X = ki6.M0(2131754228, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        zeVar.X = ki6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = aje.F5;
                    alertDialog$Builder.l(i2, 46, aje.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    po6Var.h = po6Var.showDialog(zeVar);
                    oo6Var.R = true;
                    return;
                }
            }
            z = true;
        }
        no6 no6Var = new no6((byte) 0, this, eo6Var);
        int i4 = eo6.J;
        eo6Var.h.b.a(z, z);
        nm.i3(no6Var, 400L);
    }

    @Override // ti9
    public final void C() {
        qk8 qk8Var = (qk8) this.b;
        qk8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new ja6(qk8Var, (byte) 7)).setInterpolator(h63.h);
    }

    @Override // uk2
    public final boolean E0(float f, float f2) {
        fq6 fq6Var = (fq6) this.b;
        View view = null;
        fq6Var.S = null;
        int childCount = fq6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = fq6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || fq6Var.T.contains(view)) ? false : true;
    }

    public final void F() {
        jn5 jn5Var = (jn5) this.b;
        int i = jn5Var.L - 1;
        jn5Var.L = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (io5 io5Var : jn5Var.N) {
            io5Var.d();
            i2 += io5Var.c0.a;
        }
        wwe[] wweVarArr = new wwe[i2];
        int i3 = 0;
        for (io5 io5Var2 : jn5Var.N) {
            io5Var2.d();
            int i4 = io5Var2.c0.a;
            int i5 = 0;
            while (i5 < i4) {
                io5Var2.d();
                wweVarArr[i3] = io5Var2.c0.a(i5);
                i5++;
                i3++;
            }
        }
        jn5Var.M = new xwe(wweVarArr);
        jn5Var.K.d(jn5Var);
    }

    @Override // uk2
    public final boolean H1() {
        return true;
    }

    @Override // uk2
    public final boolean I0(View view, float f, float f2) {
        fq6 fq6Var = (fq6) this.b;
        fq6.n(view, f, f2);
        nm.r(fq6Var.L);
        fq6Var.setSkipDrawSelector(true);
        fq6Var.m(true, false, f);
        fq6Var.invalidate();
        fq6Var.U.a(true, true);
        return true;
    }

    public final void J(String str, Bitmap bitmap) {
        Integer num = (Integer) xz6.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            ji6.l(ss6.o("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public final void K(long j, String str) {
        Integer num = (Integer) xz6.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.b).putLong(str, j);
        } else {
            ji6.l(ss6.o("The ", str, " key cannot be used to put a long"));
        }
    }

    @Override // a68
    public final void K0(float f) {
        bjb bjbVar = (bjb) this.b;
        nf8.e(bjbVar.l1).k(String.valueOf(n21.a.indexOf(bjbVar.s0.getCurrentBrush())), f);
        nob nobVar = bjbVar.g1;
        nobVar.c = f;
        bjbVar.y0(nobVar, null, false);
    }

    public final void L(String str, jb9 jb9Var) {
        Rating rating;
        float f = jb9Var.b;
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            ji6.l(ss6.o("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.b;
        Rating rating2 = jb9Var.c;
        if (rating2 == null) {
            boolean b = jb9Var.b();
            int i = jb9Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        jb9Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        jb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, jb9Var.a());
                        jb9Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !jb9Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        jb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            jb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void M(String str, String str2) {
        Integer num = (Integer) xz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            ji6.l(ss6.o("The ", str, " key cannot be used to put a String"));
        }
    }

    public final void N(CharSequence charSequence, String str) {
        Integer num = (Integer) xz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, charSequence);
        } else {
            ji6.l(ss6.o("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    @Override // ti9
    public final void N0() {
        ((qk8) this.b).x.setViewHidden(true);
    }

    @Override // ti9
    public final boolean U() {
        return true;
    }

    @Override // uk2
    public final boolean V() {
        return false;
    }

    @Override // f3a, vk4
    public final void a(float f) {
        switch (this.a) {
            case 2:
                kj3 kj3Var = (kj3) this.b;
                jj3[] jj3VarArr = kj3Var.f;
                if (f != 1.0f || jj3VarArr[1].getVisibility() == 0) {
                    if (kj3Var.r) {
                        jj3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                        jj3VarArr[1].setTranslationX(jj3VarArr[0].getMeasuredWidth() - (f * jj3VarArr[0].getMeasuredWidth()));
                    } else {
                        jj3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                        jj3VarArr[1].setTranslationX((f * jj3VarArr[0].getMeasuredWidth()) - jj3VarArr[0].getMeasuredWidth());
                    }
                    if (f == 1.0f) {
                        jj3 jj3Var = jj3VarArr[0];
                        jj3VarArr[0] = jj3VarArr[1];
                        jj3VarArr[1] = jj3Var;
                        jj3Var.setVisibility(8);
                        break;
                    }
                }
                break;
        }
    }

    @Override // f3a
    public final void b(int i, boolean z) {
        kj3 kj3Var = (kj3) this.b;
        jj3[] jj3VarArr = kj3Var.f;
        if (jj3VarArr[0].f == i) {
            return;
        }
        kj3Var.x = i == kj3Var.e.getFirstTabId();
        jj3 jj3Var = jj3VarArr[1];
        jj3Var.f = i;
        jj3Var.setVisibility(0);
        kj3Var.z0(true);
        kj3Var.r = z;
    }

    @Override // jna, vk4
    public final boolean c() {
        boolean q;
        switch (this.a) {
            case 5:
                q = ((rl4) this.b).w.s0.q();
                break;
            default:
                q = ((st7) this.b).Q;
                break;
        }
        return !q;
    }

    @Override // b90
    public final void dismiss() {
        ((nj5) this.b).closeOpenMenuOverlay(true);
    }

    @Override // jna
    public final void e(String str, boolean z) {
        ul4 ul4Var = ((rl4) this.b).w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = ul4.w0;
            ul4Var.g(str);
            return;
        }
        dz0 j = vs8.j(ul4Var.O, false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {ki6.M0(2131747382, null), ki6.M0(2131751690, null)};
        zi ziVar = new zi((Object) this, (Object) str, (byte) 5);
        j.O = charSequenceArr;
        j.N = ziVar;
        ul4Var.P.showDialog(j);
    }

    @Override // f3a, vk4
    public final void f() {
        switch (this.a) {
            case 2:
                break;
            default:
                ((st7) this.b).y();
                break;
        }
    }

    @Override // vk4
    public final boolean g(yk4 yk4Var) {
        return false;
    }

    @Override // z6a
    public final int g0() {
        return 0;
    }

    @Override // a68
    public final float get() {
        bjb bjbVar = (bjb) this.b;
        n21 currentBrush = bjbVar.s0.getCurrentBrush();
        int i = bjbVar.l1;
        return currentBrush == null ? nf8.e(i).i : nf8.e(i).f(String.valueOf(n21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // z6a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // uk2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // vk4
    public final boolean h() {
        return false;
    }

    @Override // iaf
    public final void invalidate() {
        ((oq4) this.b).p.invalidate();
    }

    @Override // uk2
    public final void k(View view, float f, float f2) {
        fq6 fq6Var = (fq6) this.b;
        fq6.n(view, f, f2);
        fq6Var.m(false, true, f);
        nm.i3(fq6Var.L, 450L);
        View view2 = fq6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        fq6Var.S = null;
        fq6Var.invalidate();
        fq6Var.U.a(false, true);
    }

    @Override // vk4
    public final int l(int i) {
        return 0;
    }

    @Override // xmb
    public final void l0(byte[] bArr, int i, int i2, wmb wmbVar, nv2 nv2Var) {
        j63 a;
        z68 z68Var = (z68) this.b;
        z68Var.L(i2 + i, bArr);
        z68Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (z68Var.a() > 0) {
            evh.e("Incomplete Mp4Webvtt Top Level box header found.", z68Var.a() >= 8);
            int m = z68Var.m() - 8;
            if (z68Var.m() == 1987343459) {
                CharSequence charSequence = null;
                i63 i63Var = null;
                while (m > 0) {
                    evh.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = z68Var.m();
                    int m3 = z68Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = z68Var.a;
                    int i4 = z68Var.b;
                    String str = t7f.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    z68Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        jxf jxfVar = new jxf();
                        kxf.e(str2, jxfVar);
                        i63Var = jxfVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = kxf.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (i63Var != null) {
                    i63Var.a = charSequence;
                    i63Var.b = null;
                    a = i63Var.a();
                } else {
                    Pattern pattern = kxf.a;
                    jxf jxfVar2 = new jxf();
                    jxfVar2.c = charSequence;
                    a = jxfVar2.a().a();
                }
                arrayList.add(a);
            } else {
                z68Var.O(m);
            }
        }
        nv2Var.accept(new m63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // jna
    public final void n(j2d j2dVar, xa7 xa7Var) {
        ul4 ul4Var = ((rl4) this.b).w;
        SpannableStringBuilder[] spannableStringBuilderArr = ul4.w0;
        gz3.E0(ul4Var.P, xa7Var, ul4Var.k0, j2dVar.site_name, j2dVar.description, j2dVar.url, j2dVar.embed_url, j2dVar.embed_width, j2dVar.embed_height, -1, false);
    }

    @Override // z6a
    public final void o(boolean z, float f) {
        if6 if6Var = (if6) this.b;
        kf6 kf6Var = if6Var.H;
        int round = Math.round(f * 100.0f);
        if (round != crh.c()) {
            crh.g = trh.b(round, 0, 100);
            crh.k();
            crh.d(false);
            kf6Var.l0();
            ArrayList arrayList = kf6Var.s;
            if (arrayList.isEmpty()) {
                kf6Var.k0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new ef6(2, 0, 0, 0, crh.c() <= 0 ? ki6.M0(2131748510, null) : crh.c() >= 100 ? ki6.M0(2131748509, null) : ki6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(crh.c())))));
                kf6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    if6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // nga
    public final void p(oga ogaVar) {
        jn5 jn5Var = (jn5) this.b;
        jn5Var.K.p(jn5Var);
    }

    @Override // xmb
    public final /* synthetic */ nmb q(int i, int i2, byte[] bArr) {
        return emb.e(this, bArr, i2);
    }

    @Override // vk4
    public final void r(wk4 wk4Var, boolean z) {
        ms1 ms1Var = ((st7) this.b).x;
        if (ms1Var != null) {
            ms1Var.E(wk4Var.a);
        }
    }

    @Override // xmb
    public final int r0() {
        return 2;
    }

    @Override // uk2
    public final void r1(View view, float f, float f2) {
        fq6 fq6Var = (fq6) this.b;
        fq6.n(view, f, f2);
        fq6Var.m(false, false, f);
        fq6Var.invalidate();
    }

    public final h85 s() {
        n66 n66Var = (n66) this.b;
        dvh.j("no included points", !Double.isNaN(n66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(n66Var.b, n66Var.d), new LatLng(n66Var.c, n66Var.e));
        h85 h85Var = new h85();
        h85Var.a = latLngBounds;
        return h85Var;
    }

    public final SparseIntArray t(long j) {
        return (SparseIntArray) ((xo6) this.b).f(j);
    }

    @Override // f3a
    public final boolean t0(int i, View view) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 15:
                dlb dlbVar = dlb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ja) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    public final StringBuilder u() {
        x1 x1Var = (x1) this.b;
        if (!(x1Var instanceof w68)) {
            return null;
        }
        StringBuilder sb = ((w68) x1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    @Override // uk2
    public final void v(View view, float f, float f2) {
        fq6 fq6Var = (fq6) this.b;
        fq6.n(view, f, f2);
        fq6Var.m(false, true, f);
        nm.i3(fq6Var.L, 450L);
        fq6Var.S = null;
        fq6Var.invalidate();
        fq6Var.U.a(false, true);
    }

    public final ae3 w(nq5 nq5Var) {
        n66 n66Var = (n66) this.b;
        LatLng latLng = new LatLng(nq5Var.a, nq5Var.b);
        n66Var.getClass();
        double d = n66Var.b;
        double d2 = latLng.a;
        n66Var.b = Math.min(d, d2);
        n66Var.c = Math.max(n66Var.c, d2);
        boolean isNaN = Double.isNaN(n66Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            n66Var.d = d3;
            n66Var.e = d3;
            return this;
        }
        double d4 = n66Var.d;
        double d5 = n66Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                n66Var.d = d3;
                return this;
            }
            n66Var.e = d3;
        }
        return this;
    }

    @Override // b90
    public final void x(int i, int i2) {
        nj5 nj5Var = (nj5) this.b;
        nj5Var.Y = i;
        nm.a4(nj5Var.b);
    }

    @Override // ti9
    public final void z0() {
        qk8 qk8Var = (qk8) this.b;
        qk8Var.b.a.W();
        qk8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = qk8Var.O;
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.h2(true, true);
    }

    private final void H() {
    }

    @Override // ti9
    public final void D() {
    }

    @Override // ti9
    public final void G() {
    }

    @Override // uk2
    public final void j0() {
    }

    @Override // uk2
    public final void o0() {
    }

    @Override // xmb
    public final void reset() {
    }

    @Override // z6a
    public final void y() {
    }

    @Override // b90
    public final void z() {
    }

    private final void E(float f) {
    }

    @Override // vk4
    public final void i(int i) {
    }

    @Override // uk2
    public final void I(float f, float f2) {
    }

    @Override // vk4
    public final void j(int i, int i2) {
    }

    @Override // uk2
    public final void m(float f, float f2) {
    }

    public /* synthetic */ ae3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ ae3(byte b, boolean z) {
        this.a = b;
    }
}

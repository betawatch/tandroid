// default package

import android.app.Activity;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.Editable;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.q;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dk8 implements i14, ynf, rm0, zo5, qpf, gy9, qk, jg9, g84, q6a, my8, ub6, cda, s08, lze, OnCompleteListener, ul2, gb2, h9, f2b {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ dk8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gb2
    public final boolean A0() {
        return ((txe) this.b).a();
    }

    @Override // qpf
    public final int B(View view) {
        return k89.y(view) - ((ViewGroup.MarginLayoutParams) ((l89) view.getLayoutParams())).topMargin;
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    @Override // jg9
    public final void C(kg9 kg9Var, int i, int i2) {
        yh9 yh9Var;
        fte textSelectionHelper;
        nl9 nl9Var = (nl9) this.b;
        if (nl9Var.K || i == i2 || (yh9Var = nl9Var.I) == null || (textSelectionHelper = yh9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == nl9Var) {
            return;
        }
        nl9Var.post(new j01((Object) this, (Object) kg9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // gb2
    public final String D(long j) {
        return null;
    }

    @Override // i14
    public final void D0(String str) {
        EditTextBoldCursor editField = ((gk8) this.b).f0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = lw3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // g84
    public final p8f D1(int i, int i2) {
        p8f D1 = ((g84) this.b).D1(i, i2);
        return i2 != 1 ? D1 : new dr9(D1);
    }

    @Override // i14
    public final int G() {
        return 0;
    }

    @Override // qpf
    public final View G1(int i) {
        return ((k89) this.b).q(i);
    }

    @Override // ub6
    public final void H(xb6 xb6Var, long j, long j2) {
        boolean z;
        m53 m53Var = (m53) this.b;
        synchronized (uqg.b) {
            z = uqg.c;
        }
        if (z) {
            m53Var.a();
        } else {
            m53Var.a.y(new IOException(new ConcurrentModificationException()));
        }
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        return false;
    }

    @Override // g84
    public final void I1(qy9 qy9Var) {
        ((g84) this.b).I1(qy9Var);
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return true;
    }

    public final rm0 J() {
        o37 o37Var = ((bka) this.b).d;
        if (o37Var != null) {
            return o37Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // g84
    public final void J0() {
        ((g84) this.b).J0();
    }

    @Override // jg9
    public final boolean J1(boolean z) {
        return false;
    }

    @Override // i14
    public final boolean J2() {
        return ((gk8) this.b).F0;
    }

    @Override // jg9
    public final boolean K(kg9 kg9Var) {
        return false;
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        return false;
    }

    @Override // qpf
    public final int L1(View view) {
        return k89.v(view) + ((ViewGroup.MarginLayoutParams) ((l89) view.getLayoutParams())).bottomMargin;
    }

    @Override // rm0
    public final float M0() {
        switch (this.a) {
            case 2:
                rm0 q0 = q0();
                if (q0 != null) {
                    return q0.M0();
                }
                return -1.0f;
            default:
                bka bkaVar = (bka) this.b;
                rm0 J = J();
                rm0 x0 = x0();
                float M0 = J != null ? J.M0() : -1.0f;
                float M02 = x0 != null ? x0.M0() : M0;
                return (M02 < 0.0f || M0 < 0.0f) ? bkaVar.a < 0.5f ? M02 : M0 : pm.V1(M02, M0, bkaVar.a);
        }
    }

    @Override // qpf
    public final int N() {
        return ((k89) this.b).F();
    }

    @Override // rm0
    public final float N0() {
        switch (this.a) {
            case 2:
                rm0 q0 = q0();
                if (q0 != null) {
                    return q0.N0();
                }
                return -1.0f;
            default:
                bka bkaVar = (bka) this.b;
                rm0 J = J();
                rm0 x0 = x0();
                float N0 = J != null ? J.N0() : -1.0f;
                float N02 = x0 != null ? x0.N0() : N0;
                return (N02 < 0.0f || N0 < 0.0f) ? bkaVar.a < 0.5f ? N02 : N0 : pm.V1(N02, N0, bkaVar.a);
        }
    }

    @Override // q6a
    public final void O0() {
        u6a u6aVar = (u6a) this.b;
        HashMap hashMap = u6aVar.n;
        u6aVar.getNotificationCenter().k(jq7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        return false;
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    @Override // i14
    public final boolean P2() {
        return false;
    }

    @Override // lze
    public final void Q(boolean z, float f) {
        ((kxa) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // jg9
    public final void Q0(CharSequence charSequence) {
        yh9 yh9Var = ((nl9) this.b).I;
        if (yh9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        yh9Var.a.D4(charSequence.toString());
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    @Override // rm0
    public final float R0() {
        switch (this.a) {
            case 2:
                rm0 q0 = q0();
                if (q0 != null) {
                    return q0.R0();
                }
                return 0.0f;
            default:
                rm0 J = J();
                rm0 x0 = x0();
                float R0 = J != null ? J.R0() : 0.0f;
                return x0 != null ? pm.V1(x0.R0(), R0, ((bka) this.b).a) : R0;
        }
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return i == ((txe) this.b).H;
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    @Override // rm0
    public final int T() {
        sja sjaVar;
        sja sjaVar2;
        int i = 0;
        switch (this.a) {
            case 2:
                rm0 q0 = q0();
                if (q0 == null) {
                    return 0;
                }
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                sjaVar = ((e) profileActivity).simpleActionBar;
                if (sjaVar == null) {
                    return 0;
                }
                sjaVar2 = ((e) profileActivity).simpleActionBar;
                if (sjaVar2.D0) {
                    return q0.T();
                }
                return 0;
            default:
                bka bkaVar = (bka) this.b;
                rm0 J = J();
                if (J != null && bkaVar.d.h()) {
                    i = J.T();
                }
                rm0 x0 = x0();
                if (x0 == null) {
                    return i;
                }
                return im2.f(bkaVar.a, x0.T(), i);
        }
    }

    @Override // cda
    public final boolean W() {
        w31 k = ((bta) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        return false;
    }

    @Override // jg9
    public final boolean Y(kg9 kg9Var) {
        return false;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f, float f2, boolean z) {
        txe txeVar = (txe) this.b;
        x7b x7bVar = txeVar.I;
        if (txeVar.a()) {
            txeVar.H = 0;
            nb2Var.invalidate();
            pm.r(x7bVar);
            pm.i3(x7bVar, 5000L);
        }
    }

    @Override // gb2
    public final int Z0() {
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        return null;
    }

    @Override // i14
    public final long a() {
        return 0L;
    }

    @Override // i14
    public final boolean a0() {
        return false;
    }

    @Override // rm0
    public final int a1() {
        switch (this.a) {
            case 2:
                rm0 q0 = q0();
                if (q0 != null) {
                    return q0.a1();
                }
                return 0;
            default:
                rm0 J = J();
                rm0 x0 = x0();
                int a1 = J != null ? J.a1() : 0;
                if (x0 != null) {
                    return im2.f(((bka) this.b).a, x0.a1(), a1);
                }
                return a1;
        }
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
        txe txeVar = (txe) this.b;
        x7b x7bVar = txeVar.I;
        if (txeVar.a()) {
            txeVar.H = 2;
            nb2Var.invalidate();
            pm.r(x7bVar);
            pm.i3(x7bVar, 5000L);
        }
    }

    @Override // i14, f2b
    public final boolean b() {
        switch (this.a) {
            case 0:
                return false;
            default:
                return ((ddf) this.b).b.a();
        }
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 3:
                su8 su8Var = ((vu8) this.b).h.K0;
                if (su8Var != null) {
                    su8Var.d();
                    break;
                }
                break;
            default:
                qj9 qj9Var = (qj9) this.b;
                qj9Var.m(qj9Var.W, true);
                break;
        }
    }

    @Override // gb2
    public final boolean c() {
        return ((txe) this.b).a();
    }

    @Override // gb2
    public final boolean c0() {
        return false;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // jg9
    public final void d(kg9 kg9Var) {
        yh9 yh9Var = ((nl9) this.b).I;
        if (yh9Var != null) {
            ni9 ni9Var = yh9Var.a;
            ni9Var.r4(kg9Var);
            ni9Var.s3.q(kg9Var, true);
        }
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    @Override // gy9
    public final void e(float f) {
        kf9 kf9Var = (kf9) this.b;
        n57 n57Var = kf9Var.T;
        if (n57Var == null) {
            return;
        }
        n57Var.b0 = f;
        MediaController.x().f0(kf9Var.T, f);
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
        txe txeVar = (txe) this.b;
        x7b x7bVar = txeVar.I;
        if (txeVar.a()) {
            txeVar.H = 2;
            pm.r(x7bVar);
            pm.i3(x7bVar, 5000L);
        }
    }

    @Override // i14, f2b
    public final boolean f() {
        switch (this.a) {
            case 0:
                return false;
            default:
                return ((ddf) this.b).b.f();
        }
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    public final void f3(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // ul2
    public final void g(boolean z) {
        int i;
        int i2;
        oxe oxeVar = (oxe) this.b;
        cve cveVar = oxeVar.w;
        if (!z) {
            sk.T(oxeVar, 1, null, null);
            return;
        }
        if (cveVar.r == null) {
            oxeVar.finishFragment();
            i2 = ((e) oxeVar).currentAccount;
            rd7.w1(i2).O4(cveVar.b, cveVar);
            jq7.e().k(jq7.B4, cveVar.b, cveVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) oxeVar).currentAccount;
        sb.append(rd7.w1(i).S2);
        sb.append("/addtheme/");
        sb.append(cveVar.r.slug);
        String sb2 = sb.toString();
        oxeVar.showDialog(new lda(oxeVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    @Override // ny8
    public final Object get() {
        return new daa((qha) ((my8) this.b).get());
    }

    @Override // gy9
    public final void h(float f) {
        n57 n57Var = ((kf9) this.b).T;
        if (n57Var == null) {
            return;
        }
        n57Var.b0 = f;
    }

    @Override // ub6
    public final vb6 h2(xb6 xb6Var, long j, long j2, IOException iOException, int i) {
        ((m53) this.b).a.y(iOException);
        return yy6.y;
    }

    @Override // ul2
    public final void i() {
        oxe oxeVar = (oxe) this.b;
        if (oxeVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oxeVar.getParentActivity());
            String M0 = md6.M0(2131751407, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131751408, null);
            alertDialog$Builder.j(md6.M0(2131751521, null), new d4b((Object) this, (byte) 8));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            oxeVar.showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                fwe.X(textView, eve.k7, oxeVar.a);
            }
        }
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // i14
    public final void i1() {
        ave aveVar;
        gk8 gk8Var = (gk8) this.b;
        Activity parentActivity = gk8Var.getParentActivity();
        aveVar = ((e) gk8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, parentActivity);
        String M0 = md6.M0(2131751991, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131751992, null);
        alertDialog$Builder.j(md6.M0(2131752022, null), new ws7(this, (byte) 20));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // q6a
    public final void k1(Location location) {
        u6a u6aVar = (u6a) this.b;
        pec pecVar = new pec();
        fwb fwbVar = new fwb();
        pecVar.geo = fwbVar;
        fwbVar.lat = pm.c0(location.getLatitude());
        pecVar.geo._long = pm.c0(location.getLongitude());
        HashMap hashMap = u6aVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            n57 n57Var = (n57) ((Map.Entry) it.next()).getValue();
            u6aVar.q0(s6a.d(pecVar, n57.E0(n57Var.k), n57Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // gb2
    public final boolean l() {
        return true;
    }

    @Override // rm0
    public final int l0() {
        switch (this.a) {
            case 2:
                rm0 q0 = q0();
                if (q0 != null) {
                    return q0.l0();
                }
                return 0;
            default:
                rm0 J = J();
                rm0 x0 = x0();
                int l0 = J != null ? J.l0() : 0;
                if (x0 != null) {
                    return im2.f(((bka) this.b).a, x0.l0(), l0);
                }
                return l0;
        }
    }

    @Override // i14
    public final void l1(long j, dsb dsbVar, String str, boolean z) {
        gk8 gk8Var = (gk8) this.b;
        EditTextBoldCursor editField = gk8Var.f0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            pn pnVar = dsbVar != null ? new pn(dsbVar, editField.getPaint().getFontMetricsInt()) : new pn(j, editField.getPaint().getFontMetricsInt());
            pnVar.cacheType = gk8Var.V.c;
            spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // rm0
    public final int m() {
        o37 o37Var;
        switch (this.a) {
            case 2:
                rm0 q0 = q0();
                return q0 != null ? q0.m() : eve.u0(eve.A8, ((ProfileActivity) this.b).D0);
            default:
                bka bkaVar = (bka) this.b;
                rm0 J = J();
                int m = J != null ? J.m() : 0;
                return (bkaVar.a >= 1.0f || (o37Var = bkaVar.d) == null) ? m : im2.f(bkaVar.a, o37Var.getButtonsGlassBackgroundColor(), m);
        }
    }

    @Override // i14
    public final void m0(int i) {
        gk8 gk8Var = (gk8) this.b;
        gk8Var.F0 = i != 0;
        gk8Var.e.requestLayout();
    }

    @Override // jg9
    public final void m1(Editable editable) {
        nl9 nl9Var = (nl9) this.b;
        em0 em0Var = nl9Var.a;
        if (em0Var != null) {
            em0Var.s = true;
            em0Var.r = nl9Var.r.u2;
        }
        nl9Var.w();
        yh9 yh9Var = nl9Var.I;
        if (yh9Var == null || nl9Var.a == null) {
            return;
        }
        yh9Var.a();
    }

    @Override // ul2
    public final void n(int i, int i2, boolean z) {
        oxe oxeVar = (oxe) this.b;
        if (oxeVar.b == 2) {
            oxeVar.n1(i, i2, true);
            return;
        }
        Runnable runnable = oxeVar.d0;
        cve cveVar = oxeVar.w;
        if (i2 != -1) {
            int i3 = oxeVar.c0;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            oxeVar.b0 = i;
            oxeVar.c0 = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (oxeVar.e0) {
                    return;
                }
                oxeVar.e0 = true;
                oxeVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = oxeVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = oxeVar.N;
            if (j != 0) {
                cveVar.j = j;
            } else {
                cveVar.j = 0L;
            }
            long j2 = oxeVar.O;
            if (j2 != 0) {
                cveVar.k = j2;
            } else {
                cveVar.k = 0L;
            }
            long j3 = oxeVar.P;
            if (j3 != 0) {
                cveVar.l = j3;
            } else {
                cveVar.l = 0L;
            }
            long j4 = oxeVar.Q;
            if (j4 != 0) {
                cveVar.m = j4;
            } else {
                cveVar.m = 0L;
            }
            cveVar.n = oxeVar.T;
            if (i4 == 2) {
                int C0 = eve.C0(eve.ye);
                int C02 = eve.C0(eve.ze);
                int C03 = eve.C0(eve.Ae);
                int C04 = eve.C0(eve.Be);
                int i5 = (int) cveVar.k;
                int i6 = (int) cveVar.l;
                int i7 = (int) cveVar.m;
                int i8 = (int) cveVar.j;
                q qVar = oxeVar.a0;
                if (i7 != 0) {
                    C04 = i7;
                }
                qVar.e(C04, 3);
                q qVar2 = oxeVar.a0;
                if (i6 != 0) {
                    C03 = i6;
                }
                qVar2.e(C03, 2);
                q qVar3 = oxeVar.a0;
                if (i5 != 0) {
                    C02 = i5;
                }
                qVar3.e(C02, 1);
                q qVar4 = oxeVar.a0;
                if (i8 != 0) {
                    C0 = i8;
                }
                qVar4.e(C0, 0);
            }
        }
        int i9 = oxeVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = oxeVar.I;
            if (i10 != 0) {
                cveVar.e = i10;
            } else {
                cveVar.e = 0;
            }
            int i11 = oxeVar.J;
            if (i11 != 0) {
                cveVar.f = i11;
            } else {
                cveVar.f = 0;
            }
            int i12 = oxeVar.K;
            if (i12 != 0) {
                cveVar.g = i12;
            } else {
                cveVar.g = 0;
            }
            int i13 = oxeVar.L;
            if (i13 != 0) {
                cveVar.h = i13;
            } else {
                cveVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                oxeVar.a0.e(i13, 3);
                oxeVar.a0.e(cveVar.g, 2);
                oxeVar.a0.e(cveVar.f, 1);
                q qVar5 = oxeVar.a0;
                int i14 = cveVar.e;
                if (i14 == 0) {
                    i14 = cveVar.c;
                }
                qVar5.e(i14, 0);
            }
        }
        eve.s1(false, false);
        oxeVar.z0.n1();
    }

    @Override // s08
    public final void n1(float f) {
        ((e1b) this.b).setOutlineWidth(f);
    }

    @Override // jg9
    public final boolean o() {
        nl9 nl9Var = (nl9) this.b;
        yh9 yh9Var = nl9Var.I;
        if (yh9Var == null || nl9Var.a == null) {
            return false;
        }
        return yh9Var.a.e5();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        rb1 rb1Var = (rb1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            rb1Var.resumeWith(new te9(exception));
        } else if (task.isCanceled()) {
            rb1Var.m(null);
        } else {
            rb1Var.resumeWith(task.getResult());
        }
    }

    @Override // ynf
    public final void onError(aof aofVar, Exception exc) {
        byte b = this.a;
    }

    @Override // ynf
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 1:
                break;
            default:
                pm.h3(new vf9(this, (byte) 25));
                break;
        }
    }

    @Override // ynf
    public final void onSeekFinished(cl clVar) {
        byte b = this.a;
    }

    @Override // ynf
    public final void onSeekStarted(cl clVar) {
        byte b = this.a;
    }

    @Override // ynf
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                ro8 ro8Var = (ro8) this.b;
                qo8 qo8Var = ro8Var.P;
                pm.r(qo8Var);
                aof aofVar = ro8Var.H;
                if (aofVar != null && aofVar.c0()) {
                    pm.h3(qo8Var);
                    break;
                }
                break;
            default:
                yx9 yx9Var = (yx9) this.b;
                if (i != 4) {
                    pm.r(yx9Var.e0);
                    pm.i3(yx9Var.e0, 16L);
                    break;
                } else {
                    yx9Var.dismiss();
                    break;
                }
        }
    }

    @Override // ynf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override // ynf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 1:
                ((ro8) this.b).h();
                break;
        }
    }

    @Override // ynf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        byte b = this.a;
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    public final rm0 q0() {
        sja sjaVar;
        sja sjaVar2;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        sjaVar = ((e) profileActivity).simpleActionBar;
        if (sjaVar == null) {
            return null;
        }
        sjaVar2 = ((e) profileActivity).simpleActionBar;
        return sjaVar2.getMenuGlassColorProvider();
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // f2b
    public final void r(dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, boolean z2, int i, int i2) {
        ((ddf) this.b).b.i(i, dsbVar, obj, z2);
    }

    @Override // rm0
    public final int r0() {
        sja sjaVar;
        sja sjaVar2;
        int i = 0;
        switch (this.a) {
            case 2:
                rm0 q0 = q0();
                if (q0 == null) {
                    return 0;
                }
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                sjaVar = ((e) profileActivity).simpleActionBar;
                if (sjaVar == null) {
                    return 0;
                }
                sjaVar2 = ((e) profileActivity).simpleActionBar;
                if (sjaVar2.D0) {
                    return q0.r0();
                }
                return 0;
            default:
                bka bkaVar = (bka) this.b;
                rm0 J = J();
                if (J != null && bkaVar.d.h()) {
                    i = J.r0();
                }
                rm0 x0 = x0();
                if (x0 == null) {
                    return i;
                }
                return im2.f(bkaVar.a, x0.r0(), i);
        }
    }

    @Override // i14
    public final boolean s0() {
        return false;
    }

    @Override // qpf
    public final int t0() {
        k89 k89Var = (k89) this.b;
        return k89Var.n - k89Var.B();
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    @Override // jg9
    public final void u(int i, int i2) {
        gh9 gh9Var;
        nl9 nl9Var = (nl9) this.b;
        yh9 yh9Var = nl9Var.I;
        if (yh9Var == null || nl9Var.a == null || (gh9Var = yh9Var.a.U3) == null) {
            return;
        }
        gh9Var.f(i, i2);
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u2(int i) {
        kvb c;
        l19 l19Var = ((h19) this.b).e;
        if (l19Var == null || l19Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (l19Var.c.d && i == 2) {
            b = 1;
        }
        l19Var.d = b;
        l19Var.f().edit().putBoolean("qrNoPaidPermanent", l19Var.d == 2).apply();
        byte b2 = l19Var.d;
        if (b2 == 0) {
            if (l19Var.n != 0) {
                ConnectionsManager.getInstance(l19Var.a).cancelRequest(l19Var.n, true);
                l19Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = l19Var.c()) != null) {
            l19Var.f = c;
            l19Var.b.setFreeLink(l19Var.d(c));
        }
        l19Var.n(false, l19Var.d == 1);
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    @Override // ul2
    public final int w(int i) {
        cve cveVar;
        oxe oxeVar = (oxe) this.b;
        if (oxeVar.n != 3) {
            return 0;
        }
        dve dveVar = oxeVar.j0;
        if (dveVar.W && i == 0 && (cveVar = (cve) dveVar.e0.get(eve.n)) != null) {
            return cveVar.e;
        }
        return 0;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    @Override // rm0
    public final int w1() {
        switch (this.a) {
            case 2:
                rm0 q0 = q0();
                if (q0 != null) {
                    return q0.w1();
                }
                return 0;
            default:
                rm0 J = J();
                rm0 x0 = x0();
                int w1 = J != null ? J.w1() : 0;
                if (x0 != null) {
                    return im2.f(((bka) this.b).a, x0.w1(), w1);
                }
                return w1;
        }
    }

    public final rm0 x0() {
        o37 o37Var;
        bka bkaVar = (bka) this.b;
        if (bkaVar.a >= 1.0f || (o37Var = bkaVar.d) == null) {
            return null;
        }
        return o37Var.getButtonsGlassColorProvider();
    }

    @Override // i14
    public final float x1() {
        return 0.0f;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        ((ch9) this.b).E0(i, i2, z);
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
    }

    @Override // i14
    public final boolean z0() {
        EditTextBoldCursor editField = ((gk8) this.b).f0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    public /* synthetic */ dk8() {
        this.a = (byte) 5;
    }

    @Override // s08
    public final float get() {
        return ((e1b) this.b).J;
    }

    @Override // ynf
    public final void onRenderedFirstFrame(cl clVar) {
        byte b = this.a;
    }

    private final void y2() {
    }

    @Override // i14
    public final void B1() {
    }

    @Override // cda
    public final void F() {
    }

    @Override // lze
    public final void M() {
    }

    @Override // gb2
    public final void T2() {
    }

    @Override // gb2
    public final void U0() {
    }

    @Override // lze
    public final void X1() {
    }

    @Override // i14
    public final void Y1() {
    }

    @Override // gb2
    public final void Y2() {
    }

    @Override // jg9
    public final void f0() {
    }

    @Override // i14
    public final void o2() {
    }

    @Override // gb2
    public final void p() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // gb2
    public final void y1() {
    }

    @Override // gb2
    public final void z() {
    }

    private final void C2(cl clVar) {
    }

    private final void L2(cl clVar) {
    }

    private final void N2(cl clVar) {
    }

    private final void R2(cl clVar) {
    }

    private final void S2(cl clVar) {
    }

    private final void b3(cl clVar) {
    }

    private final void c3(SurfaceTexture surfaceTexture) {
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void E0(String str) {
    }

    @Override // jg9
    public final void E1(kg9 kg9Var) {
    }

    @Override // lze
    public final void G0(float f) {
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
    }

    @Override // i14
    public final void H1(int i) {
    }

    @Override // i14
    public final void H2(long j) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // i14
    public final void M2(vzc vzcVar) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // i14
    public final void R(ddf ddfVar) {
    }

    @Override // lze
    public final void S1(float f) {
    }

    @Override // lze
    public final void U(float f) {
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
    }

    @Override // lze
    public final void V0(long j) {
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
    }

    @Override // i14
    public final void W1(ArrayList arrayList) {
    }

    @Override // lze
    public final void X(boolean z) {
    }

    @Override // lze
    public final void Z1(float f) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // lze
    public final void b1(boolean z) {
    }

    @Override // i14
    public final void e1(vzc vzcVar) {
    }

    @Override // lze
    public final void g1(float f) {
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
    }

    @Override // lze
    public final void j(int i) {
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
    }

    @Override // lze
    public final void k(float f) {
    }

    @Override // lze
    public final void l2(long j) {
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
    }

    @Override // lze
    public final void o1(float f) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // lze
    public final void t(float f) {
    }

    @Override // gb2
    public final void u0(int i) {
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
    }

    private final void m2(int i, Drawable drawable) {
    }

    private final void n2(int i, Drawable drawable) {
    }

    private final void r2(aof aofVar, Exception exc) {
    }

    private final void s2(aof aofVar, Exception exc) {
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
    }

    @Override // gb2
    public final void A2(String str, String str2) {
    }

    @Override // i14
    public final void E(Object obj, Object obj2) {
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // lze
    public final void N1(float f, int i) {
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
    }

    @Override // lze
    public final void c1(float f, int i) {
    }

    @Override // lze
    public final void f2(int i, long j) {
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // lze
    public final void o0(float f, int i) {
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // lze
    public final void x(long j, boolean z) {
    }

    @Override // i14
    public final void G2(uzc uzcVar, a5c a5cVar, boolean z) {
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    private final void T1(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    private final void d1(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    private final void d3(int i, int i2, float f, int i3) {
    }

    private final void e3(int i, int i2, float f, int i3) {
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f, float f2) {
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    @Override // ub6
    public final void S(xb6 xb6Var, long j, long j2, int i) {
    }

    @Override // gb2
    public final void T0(nb2 nb2Var, float f, float f2, boolean z) {
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    @Override // ub6
    public final void v(xb6 xb6Var, long j, long j2, boolean z) {
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f, float f2) {
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f, float f2, boolean z) {
    }

    @Override // i14
    public final void O(View view, dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, int i) {
    }

    @Override // i14
    public final void k2(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }
}

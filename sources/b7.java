// default package

import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b7 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        fb fbVar;
        int i;
        boolean z;
        kbb kbbVar;
        int i2;
        int i3;
        ArrayList arrayList;
        int[] iArr;
        int i4;
        int i5;
        int currentTop;
        int currentTop2;
        cpa cpaVar;
        cpa cpaVar2;
        cpa cpaVar3;
        boolean z2 = false;
        r12 = false;
        boolean z3 = false;
        int i6 = 0;
        z2 = false;
        z2 = false;
        byte b = 1;
        switch (this.a) {
            case 1:
                o oVar = (o) this.b;
                if (oVar.i0.a0 && (fbVar = oVar.j0) != null) {
                    fbVar.setInput(editable != null ? editable.toString() : null);
                    break;
                }
                break;
            case 2:
                at0 at0Var = (at0) this.b;
                ms0 ms0Var = at0Var.t0;
                i = ((e) at0Var).currentAccount;
                TLRPC.TL_payments_starsRevenueStats h = kt0.g(i).h(at0Var.b, false);
                long j = h == null ? 0L : h.status.available_balance.amount;
                long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
                at0Var.Z = parseLong;
                if (parseLong > j) {
                    at0Var.Z = j;
                    z = true;
                    at0Var.X = true;
                    at0Var.a0.setText(Long.toString(j));
                    xs0 xs0Var = at0Var.a0;
                    xs0Var.setSelection(xs0Var.getText().length());
                    at0Var.X = false;
                } else {
                    z = true;
                }
                at0Var.Y = at0Var.Z == j ? z : false;
                hl.r(ms0Var);
                ms0Var.run();
                if (!at0Var.X) {
                    at0Var.Y = false;
                    break;
                }
                break;
            case 3:
                wb1 wb1Var = (wb1) this.b;
                if (wb1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                wb1Var.F(z2);
                break;
            case 4:
                nc1 nc1Var = (nc1) this.b;
                if (!nc1Var.H0 && nc1Var.G0 && (kbbVar = nc1Var.E0) != null) {
                    kbbVar.c = new SpannableStringBuilder(editable);
                    kbb kbbVar2 = nc1Var.E0;
                    ArrayList arrayList2 = new ArrayList();
                    int i7 = -1;
                    for (int i8 = 0; i8 <= editable.length(); i8++) {
                        if (i8 == editable.length() || Character.isWhitespace(editable.charAt(i8))) {
                            if (i7 >= 0) {
                                arrayList2.add(Integer.valueOf(i7));
                                arrayList2.add(Integer.valueOf(i8));
                                i7 = -1;
                            }
                        } else if (i7 < 0) {
                            i7 = i8;
                        }
                    }
                    int size = arrayList2.size() / 2;
                    int[] iArr2 = kbbVar2.d;
                    Object[] objArr = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? kbbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? kbbVar2.b : iArr2[iArr2.length - 1]);
                    int[] iArr3 = new int[size << 2];
                    while (i6 < size) {
                        int i9 = i6 << 2;
                        int i10 = i6 << 1;
                        iArr3[i9] = ((Integer) arrayList2.get(i10)).intValue();
                        iArr3[i9 + 1] = ((Integer) arrayList2.get(i10 + b)).intValue();
                        int i11 = i9 + 2;
                        if (objArr == true) {
                            i3 = iArr2[i11];
                            i2 = i11;
                        } else {
                            i2 = i11;
                            i3 = (int) ((((max - j2) * i6) / size) + j2);
                        }
                        iArr3[i2] = i3;
                        int i12 = i9 + 3;
                        if (objArr == true) {
                            i4 = iArr2[i12];
                            arrayList = arrayList2;
                            iArr = iArr2;
                        } else {
                            arrayList = arrayList2;
                            iArr = iArr2;
                            i4 = (int) ((((max - j2) * (i6 + 1)) / size) + j2);
                        }
                        iArr3[i12] = i4;
                        i6++;
                        arrayList2 = arrayList;
                        iArr2 = iArr;
                        b = 1;
                    }
                    kbbVar2.d = iArr3;
                    nc1Var.E0.e = true;
                    break;
                }
                break;
            case 5:
                xe1 xe1Var = ((re1) this.b).c;
                if (xe1Var.r.startsWith("@")) {
                    xe1Var.r = xe1Var.r.substring(1);
                }
                if (xe1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i5 = ((e) xe1Var).currentAccount;
                    sb.append(ef7.s1(i5).N2);
                    sb.append("/");
                    sb.append(xe1Var.r);
                    String sb2 = sb.toString();
                    String a0 = xd6.a0("UsernameHelpLink", null, 2131743306, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1(b, sb2, xe1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 7:
                TextUtils.isEmpty(((c22) this.b).E);
                ((c22) this.b).E = editable.toString().trim();
                hl.r(((c22) this.b).b0);
                if (!TextUtils.isEmpty(((c22) this.b).E)) {
                    c22 c22Var = (c22) this.b;
                    String str = c22Var.E;
                    c22Var.a0 = str != null && str.length() >= 0;
                    c22 c22Var2 = (c22) this.b;
                    if (!TextUtils.equals(c22Var2.W, c22Var2.E)) {
                        ((c22) this.b).M.clear();
                        c22 c22Var3 = (c22) this.b;
                        c22Var3.c0 = 0;
                        c22Var3.d0 = false;
                    }
                    hl.e3(((c22) this.b).b0, 1500L);
                }
                hl.r(((c22) this.b).g0);
                if (!TextUtils.isEmpty(((c22) this.b).E)) {
                    c22 c22Var4 = (c22) this.b;
                    String str2 = c22Var4.E;
                    c22Var4.n0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty(ef7.s1(((c22) this.b).b.G3).l4.Q.f)) ? false : true;
                    c22 c22Var5 = (c22) this.b;
                    if (!TextUtils.equals(c22Var5.f0, c22Var5.E)) {
                        ((c22) this.b).N.clear();
                        ((c22) this.b).h0 = false;
                    }
                    hl.e3(((c22) this.b).g0, 1500L);
                }
                ((c22) this.b).S();
                break;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                g32 g32Var = (g32) this.b;
                if (isEmpty) {
                    xa9 adapter = g32Var.s.getAdapter();
                    g32 g32Var2 = (g32) this.b;
                    if (adapter != g32Var2.F) {
                        currentTop = g32Var2.getCurrentTop();
                        ((g32) this.b).H.setText(xd6.M0(2131747946, null));
                        ((g32) this.b).H.c();
                        g32 g32Var3 = (g32) this.b;
                        g32Var3.s.setAdapter(g32Var3.F);
                        ((g32) this.b).F.f();
                        if (currentTop > 0) {
                            ((g32) this.b).w.g1(0, -currentTop);
                        }
                    }
                } else {
                    n34 n34Var = g32Var.H;
                    if (n34Var != null) {
                        n34Var.setText(xd6.M0(2131747890, null));
                    }
                }
                c32 c32Var = ((g32) this.b).G;
                if (c32Var != null) {
                    if (c32Var.f != null) {
                        Utilities.g.a(c32Var.f);
                        c32Var.f = null;
                    }
                    int i13 = c32Var.h + 1;
                    c32Var.h = i13;
                    gp3 gp3Var = Utilities.g;
                    b32 b32Var = new b32(c32Var, obj, i13, false ? (byte) 1 : (byte) 0);
                    c32Var.f = b32Var;
                    gp3Var.d(b32Var, 300L);
                    break;
                }
                break;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                m72 m72Var = (m72) this.b;
                fu fuVar = m72Var.s;
                n34 n34Var2 = m72Var.F;
                j72 j72Var = m72Var.y;
                if (isEmpty2) {
                    if (fuVar.getAdapter() != j72Var) {
                        currentTop2 = m72Var.getCurrentTop();
                        n34Var2.c();
                        fuVar.setAdapter(j72Var);
                        j72Var.f();
                        if (currentTop2 > 0) {
                            m72Var.w.g1(0, -currentTop2);
                        }
                    }
                } else if (n34Var2 != null) {
                    n34Var2.setText(xd6.M0(2131747890, null));
                }
                k72 k72Var = m72Var.E;
                if (k72Var != null) {
                    m72 m72Var2 = k72Var.f;
                    fu fuVar2 = m72Var2.s;
                    ArrayList arrayList3 = k72Var.d;
                    arrayList3.clear();
                    k72Var.e = obj2;
                    String J3 = hl.J3(obj2);
                    if (J3.startsWith("/")) {
                        J3 = J3.substring(1);
                    }
                    ArrayList arrayList4 = p49.f(wec.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        o49 o49Var = (o49) arrayList4.get(i14);
                        if (!p49.g(o49Var.b)) {
                            String J32 = hl.J3(o49Var.b);
                            if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                arrayList3.add(o49Var);
                            }
                        }
                    }
                    xa9 adapter2 = fuVar2.getAdapter();
                    k72 k72Var2 = m72Var2.E;
                    if (adapter2 != k72Var2) {
                        fuVar2.setAdapter(k72Var2);
                    }
                    k72Var.f();
                    break;
                }
                break;
            case 10:
                n92 n92Var = (n92) this.b;
                n92Var.r.j(5L, n92Var.w.getText().toString(), null, null);
                mb0 mb0Var = n92Var.e;
                if (mb0Var != null) {
                    mb0Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((ca2) this.b).a0();
                break;
            case 12:
                yd2 yd2Var = (yd2) this.b;
                zd2 zd2Var = yd2Var.e;
                if (!yd2Var.d) {
                    zd2Var.T = editable.toString();
                    ub9 L = zd2Var.b.L(zd2Var.v0);
                    if (L != null) {
                        zd2Var.q0(L.a);
                        break;
                    }
                }
                break;
            case 13:
                wg2 wg2Var = (wg2) this.b;
                wg2Var.y = false;
                pg2 pg2Var = wg2Var.G;
                hl.r(pg2Var);
                if (TextUtils.isEmpty(wg2Var.f.getText())) {
                    wg2Var.E = null;
                    wg2Var.d.b();
                } else {
                    wg2Var.y = true;
                    hl.e3(pg2Var, 800L);
                }
                wg2Var.c.g3.O(true);
                wg2Var.f0();
                break;
            case 15:
                ((ho2) this.b).Y();
                break;
            case 16:
                cz2 cz2Var = (cz2) this.b;
                cz2Var.T0();
                cz2Var.X1 = editable.toString();
                cz2Var.Y1.O(true);
                break;
            case 17:
                on3 on3Var = (on3) this.b;
                if (!on3Var.M) {
                    byte b2 = on3Var.r;
                    if (b2 == 1) {
                        on3Var.O = on3Var.N.length();
                        on3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z3 = true;
                        }
                        on3Var.P = z3;
                        break;
                    } else if (b2 == 3 && TextUtils.isEmpty(editable)) {
                        on3Var.o();
                        break;
                    }
                }
                break;
            case 18:
                lu3 lu3Var = (lu3) this.b;
                if (lu3Var.Y1 != lu3Var.getLineCount()) {
                    if (!lu3Var.Z1 && lu3Var.getMeasuredWidth() > 0) {
                        lu3Var.G(lu3Var.Y1, lu3Var.getLineCount());
                    }
                    lu3Var.Y1 = lu3Var.getLineCount();
                    break;
                }
                break;
            case 19:
                ((fd7) this.b).run();
                break;
            case 20:
                ex3 ex3Var = (ex3) this.b;
                ImageView imageView = ex3Var.r;
                l7 l7Var = ex3Var.e;
                if (!ex3Var.s) {
                    ex3Var.d(false);
                    String obj3 = l7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj3) ? null : obj3;
                    ggc ggcVar = ex3Var.x;
                    if (ggcVar != null) {
                        ggcVar.a(str3, -1);
                    }
                    dx3 dx3Var = ex3Var.h;
                    if (dx3Var != null) {
                        dx3Var.L1(null);
                        ex3Var.h.M1(TextUtils.isEmpty(obj3), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        v43 v43Var = v43.h;
                        translationX.setInterpolator(v43Var).start();
                        if (imageView != null && ex3Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            ex3Var.n = !ex3Var.n;
                            imageView.animate().cancel();
                            if (ex3Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(ex3Var.n ? 1.0f : 0.7f).scaleY(ex3Var.n ? 1.0f : 0.7f).alpha(ex3Var.n ? 1.0f : 0.0f).withEndAction(new xw3(this, b)).setInterpolator(v43Var).setDuration(320L).setStartDelay(ex3Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 21:
                o24 o24Var = (o24) this.b;
                o24Var.g(false);
                m24 m24Var = o24Var.d;
                String obj4 = m24Var.getText().toString();
                o24Var.b(obj4, true);
                n24 n24Var = o24Var.r;
                if (n24Var != null) {
                    n24Var.L1(null);
                    n24Var.M1(TextUtils.isEmpty(obj4), true);
                }
                o24Var.f(!TextUtils.isEmpty(obj4));
                if (m24Var != null) {
                    m24Var.clearAnimation();
                    m24Var.animate().translationX(0.0f).setInterpolator(v43.h).start();
                }
                o24Var.c(false);
                break;
            case 22:
                j44 j44Var = ((k44) this.b).c;
                if (j44Var != null) {
                    String trim = editable.toString().trim();
                    ao0 ao0Var = ((sn0) j44Var).a;
                    ao0Var.q2 = trim;
                    ao0Var.g1(false, false);
                    ao0Var.g1(true, true);
                    break;
                }
                break;
            case 23:
                qg4 qg4Var = ((ng4) this.b).e;
                if (!TextUtils.equals(editable, qg4Var.x)) {
                    qg4Var.n = !TextUtils.isEmpty(editable);
                    qg4Var.x = hm.onlyEmojiSpans(editable);
                    fg4 fg4Var = qg4Var.J;
                    if (fg4Var != null) {
                        fg4Var.e(hm.cloneSpans(qg4Var.x, -1, fg4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    gg4 gg4Var = qg4Var.K;
                    if (gg4Var != null) {
                        gg4Var.r.setText(qg4.m0(qg4Var.x) ? xd6.M0(qg4Var.y ? 2131750692 : 2131750691, null) : null);
                    }
                    if (qg4Var.s && TextUtils.isEmpty(qg4Var.x)) {
                        cpaVar3 = ((e) qg4Var).simpleActionBar;
                        cpaVar3.setTitle(xd6.M0(2131750685, null));
                    } else {
                        cpaVar = ((e) qg4Var).simpleActionBar;
                        CharSequence charSequence = qg4Var.x;
                        cpaVar2 = ((e) qg4Var).simpleActionBar;
                        cpaVar.setTitle(hm.cloneSpans(charSequence, -1, cpaVar2.getTitleFontMetricsInt()));
                    }
                }
                qg4Var.k0(true);
                break;
            case 24:
                tr4 tr4Var = (tr4) this.b;
                if (!tr4Var.H.isEmpty() && editable.length() > 0 && tr4Var.K >= 0) {
                    tr4Var.K = -1;
                    tr4Var.f();
                }
                tr4Var.b();
                break;
            case 25:
                te5 te5Var = (te5) this.b;
                if (te5Var.f.r.length() != 0) {
                    re5 re5Var = te5Var.w;
                    boolean z4 = re5Var.n;
                    if (!z4) {
                        te5Var.U = true;
                        te5Var.T = true;
                        if (!z4) {
                            re5Var.n = true;
                            re5Var.f();
                        }
                        te5Var.n.setFastScrollVisible(false);
                        te5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    te5Var.w.L(te5Var.f.r.getText().toString());
                    te5Var.s.e(true, false);
                    break;
                } else {
                    te5Var.U = false;
                    te5Var.T = false;
                    re5 re5Var2 = te5Var.w;
                    if (re5Var2.n) {
                        re5Var2.n = false;
                        re5Var2.f();
                    }
                    te5Var.w.L(null);
                    te5Var.n.setFastScrollVisible(true);
                    te5Var.n.setVerticalScrollBarEnabled(false);
                    te5Var.t0(0);
                    break;
                }
            case 26:
                cf6 cf6Var = (cf6) this.b;
                if (!cf6Var.c) {
                    cf6Var.E = false;
                    cf6Var.y = editable.toString();
                    cf6Var.Y(true);
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                re1 re1Var = (re1) obj;
                xe1 xe1Var = re1Var.c;
                String str = xe1Var.r;
                xe1Var.r = charSequence == null ? "" : charSequence.toString();
                xe1 xe1Var2 = re1Var.c;
                te1 te1Var = xe1Var2.F;
                if (te1Var != null && str != null) {
                    te1Var.b(xe1Var2.r);
                    break;
                }
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            case 14:
                ik2 ik2Var = (ik2) obj;
                ik2Var.Y1 = charSequence.length() != 0;
                ik2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ik2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new dz1(ik2Var, (byte) 12));
                boolean z = ik2Var.Y1;
                ValueAnimator valueAnimator = ik2Var.b2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    b00.o(1.5f, valueAnimator);
                    ik2Var.b2.setDuration(350L);
                }
                ik2Var.b2.start();
                ik2Var.m();
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                break;
            case 27:
                nh6 nh6Var = (nh6) obj;
                hh6 hh6Var = nh6Var.T;
                if (nh6Var.S) {
                    nh6Var.removeCallbacks(hh6Var);
                    hh6Var.run();
                    break;
                }
                break;
            default:
                fi6 fi6Var = (fi6) obj;
                di6 di6Var = fi6Var.y;
                if (fi6Var.x) {
                    fi6Var.removeCallbacks(di6Var);
                    di6Var.run();
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                n7 n7Var = r7Var.I;
                if (n7Var != null) {
                    n7Var.l(r7Var.e);
                }
                r7Var.k();
                if (!r7Var.h0.isEmpty() && !TextUtils.isEmpty(r7Var.e.getText()) && r7Var.i0 >= 0) {
                    r7Var.i0 = -1;
                    r7Var.E();
                    break;
                }
                break;
            case 5:
                re1 re1Var = (re1) obj;
                xe1 xe1Var = re1Var.c;
                String str = xe1Var.r;
                xe1Var.r = charSequence == null ? "" : charSequence.toString();
                xe1 xe1Var2 = re1Var.c;
                te1 te1Var = xe1Var2.F;
                if (te1Var != null && str != null) {
                    te1Var.b(xe1Var2.r);
                }
                if (!xe1Var.n) {
                    xe1Var.b0(xe1Var.r);
                    break;
                }
                break;
            case 6:
                ii1 ii1Var = (ii1) obj;
                ii1Var.d0(ii1Var.y.getText().toString());
                break;
            case 11:
                ca2 ca2Var = (ca2) obj;
                if (!ca2Var.n0) {
                    String obj2 = ca2Var.b.getText().toString();
                    te1 te1Var2 = ca2Var.P;
                    if (te1Var2 != null) {
                        te1Var2.b(obj2);
                    }
                    ca2Var.b0(obj2);
                    break;
                }
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
    }

    private final void e(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void D(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void E(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void F(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void G(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void H(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void I(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void J(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void K(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void L(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void M(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void N(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void O(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void P(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void R(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void S(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void T(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void U(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void V(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void W(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void X(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Z(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void a0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}

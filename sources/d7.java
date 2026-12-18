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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d7 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ib ibVar;
        int i;
        boolean z;
        mpb mpbVar;
        int i2;
        int i3;
        ArrayList arrayList;
        int[] iArr;
        int i4;
        int i5;
        int currentTop;
        int currentTop2;
        z2b z2bVar;
        z2b z2bVar2;
        z2b z2bVar3;
        byte b = 2;
        boolean z2 = false;
        r12 = false;
        boolean z3 = false;
        int i6 = 0;
        z2 = false;
        z2 = false;
        byte b2 = 1;
        switch (this.a) {
            case 1:
                o oVar = (o) this.b;
                if (oVar.l0.d0 && (ibVar = oVar.m0) != null) {
                    ibVar.setInput(editable != null ? editable.toString() : null);
                    break;
                }
                break;
            case 2:
                xu0 xu0Var = (xu0) this.b;
                ju0 ju0Var = xu0Var.w0;
                i = ((e) xu0Var).currentAccount;
                TLRPC.TL_payments_starsRevenueStats h = hv0.g(i).h(xu0Var.b, false);
                long j = h == null ? 0L : h.status.available_balance.amount;
                long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
                xu0Var.c0 = parseLong;
                if (parseLong > j) {
                    xu0Var.c0 = j;
                    z = true;
                    xu0Var.a0 = true;
                    xu0Var.d0.setText(Long.toString(j));
                    uu0 uu0Var = xu0Var.d0;
                    uu0Var.setSelection(uu0Var.getText().length());
                    xu0Var.a0 = false;
                } else {
                    z = true;
                }
                xu0Var.b0 = xu0Var.c0 == j ? z : false;
                cm.r(ju0Var);
                ju0Var.run();
                if (!xu0Var.a0) {
                    xu0Var.b0 = false;
                    break;
                }
                break;
            case 3:
                yd1 yd1Var = (yd1) this.b;
                if (yd1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                yd1Var.F(z2);
                break;
            case 4:
                pe1 pe1Var = (pe1) this.b;
                if (!pe1Var.K0 && pe1Var.J0 && (mpbVar = pe1Var.H0) != null) {
                    mpbVar.c = new SpannableStringBuilder(editable);
                    mpb mpbVar2 = pe1Var.H0;
                    long[] jArr = ppb.K;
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
                    int[] iArr2 = mpbVar2.d;
                    Object[] objArr = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? mpbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? mpbVar2.b : iArr2[iArr2.length - 1]);
                    int[] iArr3 = new int[size << 2];
                    while (i6 < size) {
                        int i9 = i6 << 2;
                        int i10 = i6 << 1;
                        iArr3[i9] = ((Integer) arrayList2.get(i10)).intValue();
                        iArr3[i9 + 1] = ((Integer) arrayList2.get(i10 + b2)).intValue();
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
                        b2 = 1;
                    }
                    mpbVar2.d = iArr3;
                    pe1Var.H0.e = true;
                    break;
                }
                break;
            case 5:
                ch1 ch1Var = ((wg1) this.b).c;
                if (ch1Var.r.startsWith("@")) {
                    ch1Var.r = ch1Var.r.substring(1);
                }
                if (ch1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i5 = ((e) ch1Var).currentAccount;
                    sb.append(ep7.s1(i5).S2);
                    sb.append("/");
                    sb.append(ch1Var.r);
                    String sb2 = sb.toString();
                    String a0 = on6.a0("UsernameHelpLink", null, 2131743181, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new q1(b2, sb2, ch1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 6:
                TextUtils.isEmpty(((n42) this.b).S);
                ((n42) this.b).S = editable.toString().trim();
                cm.r(((n42) this.b).p0);
                if (!TextUtils.isEmpty(((n42) this.b).S)) {
                    n42 n42Var = (n42) this.b;
                    String str = n42Var.S;
                    n42Var.o0 = str != null && str.length() >= 0;
                    n42 n42Var2 = (n42) this.b;
                    if (!TextUtils.equals(n42Var2.n0, n42Var2.S)) {
                        ((n42) this.b).d0.clear();
                        n42 n42Var3 = (n42) this.b;
                        n42Var3.q0 = 0;
                        n42Var3.r0 = false;
                    }
                    cm.g3(((n42) this.b).p0, 1500L);
                }
                cm.r(((n42) this.b).u0);
                if (!TextUtils.isEmpty(((n42) this.b).S)) {
                    n42 n42Var4 = (n42) this.b;
                    String str2 = n42Var4.S;
                    n42Var4.B0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty(ep7.s1(((n42) this.b).d.Q2).q4.T.f)) ? false : true;
                    n42 n42Var5 = (n42) this.b;
                    if (!TextUtils.equals(n42Var5.t0, n42Var5.S)) {
                        ((n42) this.b).e0.clear();
                        ((n42) this.b).v0 = false;
                    }
                    cm.g3(((n42) this.b).u0, 1500L);
                }
                ((n42) this.b).g0();
                break;
            case 7:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                q52 q52Var = (q52) this.b;
                if (isEmpty) {
                    gn9 adapter = q52Var.O.getAdapter();
                    q52 q52Var2 = (q52) this.b;
                    if (adapter != q52Var2.T) {
                        currentTop = q52Var2.getCurrentTop();
                        ((q52) this.b).V.setText(on6.M0(2131747833, null));
                        ((q52) this.b).V.c();
                        q52 q52Var3 = (q52) this.b;
                        q52Var3.O.setAdapter(q52Var3.T);
                        ((q52) this.b).T.f();
                        if (currentTop > 0) {
                            ((q52) this.b).P.g1(0, -currentTop);
                        }
                    }
                } else {
                    v84 v84Var = q52Var.V;
                    if (v84Var != null) {
                        v84Var.setText(on6.M0(2131747777, null));
                    }
                }
                m52 m52Var = ((q52) this.b).U;
                if (m52Var != null) {
                    if (m52Var.f != null) {
                        Utilities.g.a(m52Var.f);
                        m52Var.f = null;
                    }
                    int i13 = m52Var.h + 1;
                    m52Var.h = i13;
                    iu3 iu3Var = Utilities.g;
                    l52 l52Var = new l52(m52Var, obj, i13, false ? (byte) 1 : (byte) 0);
                    m52Var.f = l52Var;
                    iu3Var.c(l52Var, 300L);
                    break;
                }
                break;
            case 8:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                da2 da2Var = (da2) this.b;
                ev evVar = da2Var.O;
                v84 v84Var2 = da2Var.T;
                aa2 aa2Var = da2Var.R;
                if (isEmpty2) {
                    if (evVar.getAdapter() != aa2Var) {
                        currentTop2 = da2Var.getCurrentTop();
                        v84Var2.c();
                        evVar.setAdapter(aa2Var);
                        aa2Var.f();
                        if (currentTop2 > 0) {
                            da2Var.P.g1(0, -currentTop2);
                        }
                    }
                } else if (v84Var2 != null) {
                    v84Var2.setText(on6.M0(2131747777, null));
                }
                ba2 ba2Var = da2Var.S;
                if (ba2Var != null) {
                    da2 da2Var2 = ba2Var.f;
                    ev evVar2 = da2Var2.O;
                    ArrayList arrayList3 = ba2Var.d;
                    arrayList3.clear();
                    ba2Var.e = obj2;
                    String L3 = cm.L3(obj2);
                    if (L3.startsWith("/")) {
                        L3 = L3.substring(1);
                    }
                    ArrayList arrayList4 = bh9.f(ztc.w0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        ah9 ah9Var = (ah9) arrayList4.get(i14);
                        if (!bh9.g(ah9Var.b)) {
                            String L32 = cm.L3(ah9Var.b);
                            if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                arrayList3.add(ah9Var);
                            }
                        }
                    }
                    gn9 adapter2 = evVar2.getAdapter();
                    ba2 ba2Var2 = da2Var2.S;
                    if (adapter2 != ba2Var2) {
                        evVar2.setAdapter(ba2Var2);
                    }
                    ba2Var.f();
                    break;
                }
                break;
            case 9:
                ic2 ic2Var = (ic2) this.b;
                ic2Var.r.j(5L, ic2Var.w.getText().toString(), null, null);
                gd0 gd0Var = ic2Var.e;
                if (gd0Var != null) {
                    gd0Var.invalidate();
                    break;
                }
                break;
            case 10:
                ((xc2) this.b).i0();
                break;
            case 11:
                zg2 zg2Var = (zg2) this.b;
                ah2 ah2Var = zg2Var.e;
                if (!zg2Var.d) {
                    ah2Var.W = editable.toString();
                    co9 N = ah2Var.b.N(ah2Var.y0);
                    if (N != null) {
                        ah2Var.y0(N.a);
                        break;
                    }
                }
                break;
            case 12:
                zj2 zj2Var = (zj2) this.b;
                zj2Var.y = false;
                sj2 sj2Var = zj2Var.J;
                cm.r(sj2Var);
                if (TextUtils.isEmpty(zj2Var.f.getText())) {
                    zj2Var.H = null;
                    zj2Var.d.b();
                } else {
                    zj2Var.y = true;
                    cm.g3(sj2Var, 800L);
                }
                zj2Var.c.k3.O(true);
                zj2Var.n0();
                break;
            case 14:
                ((nr2) this.b).g0();
                break;
            case 15:
                n23 n23Var = (n23) this.b;
                n23Var.N0();
                n23Var.W1 = editable.toString();
                n23Var.X1.O(true);
                break;
            case 16:
                ns3 ns3Var = (ns3) this.b;
                if (!ns3Var.P) {
                    byte b3 = ns3Var.r;
                    if (b3 == 1) {
                        ns3Var.R = ns3Var.Q.length();
                        ns3Var.L = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z3 = true;
                        }
                        ns3Var.S = z3;
                        break;
                    } else if (b3 == 3 && TextUtils.isEmpty(editable)) {
                        ns3Var.o();
                        break;
                    }
                }
                break;
            case 17:
                lz3 lz3Var = (lz3) this.b;
                if (lz3Var.b2 != lz3Var.getLineCount()) {
                    if (!lz3Var.c2 && lz3Var.getMeasuredWidth() > 0) {
                        lz3Var.H(lz3Var.b2, lz3Var.getLineCount());
                    }
                    lz3Var.b2 = lz3Var.getLineCount();
                    break;
                }
                break;
            case 18:
                ((bn7) this.b).run();
                break;
            case 19:
                o24 o24Var = (o24) this.b;
                ImageView imageView = o24Var.r;
                n7 n7Var = o24Var.e;
                if (!o24Var.s) {
                    o24Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj3) ? null : obj3;
                    rvc rvcVar = o24Var.x;
                    if (rvcVar != null) {
                        rvcVar.a(str3, -1);
                    }
                    n24 n24Var = o24Var.h;
                    if (n24Var != null) {
                        n24Var.P1(null);
                        o24Var.h.Q1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        i83 i83Var = i83.h;
                        translationX.setInterpolator(i83Var).start();
                        if (imageView != null && o24Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            o24Var.n = !o24Var.n;
                            imageView.animate().cancel();
                            if (o24Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(o24Var.n ? 1.0f : 0.7f).scaleY(o24Var.n ? 1.0f : 0.7f).alpha(o24Var.n ? 1.0f : 0.0f).withEndAction(new b24(this, b)).setInterpolator(i83Var).setDuration(320L).setStartDelay(o24Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 20:
                w74 w74Var = (w74) this.b;
                w74Var.g(false);
                u74 u74Var = w74Var.d;
                String obj4 = u74Var.getText().toString();
                w74Var.b(obj4, true);
                v74 v74Var = w74Var.r;
                if (v74Var != null) {
                    v74Var.P1(null);
                    v74Var.Q1(TextUtils.isEmpty(obj4), true);
                }
                w74Var.f(!TextUtils.isEmpty(obj4));
                if (u74Var != null) {
                    u74Var.clearAnimation();
                    u74Var.animate().translationX(0.0f).setInterpolator(i83.h).start();
                }
                w74Var.c(false);
                break;
            case 21:
                s94 s94Var = ((t94) this.b).c;
                if (s94Var != null) {
                    String trim = editable.toString().trim();
                    zp0 zp0Var = ((rp0) s94Var).a;
                    zp0Var.p2 = trim;
                    zp0Var.a1(false, false);
                    zp0Var.a1(true, true);
                    break;
                }
                break;
            case 22:
                bn4 bn4Var = ((ym4) this.b).e;
                if (!TextUtils.equals(editable, bn4Var.x)) {
                    bn4Var.n = !TextUtils.isEmpty(editable);
                    bn4Var.x = cn.onlyEmojiSpans(editable);
                    rm4 rm4Var = bn4Var.M;
                    if (rm4Var != null) {
                        rm4Var.e(cn.cloneSpans(bn4Var.x, -1, rm4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    sm4 sm4Var = bn4Var.N;
                    if (sm4Var != null) {
                        sm4Var.r.setText(bn4.u0(bn4Var.x) ? on6.M0(bn4Var.y ? 2131750694 : 2131750693, null) : null);
                    }
                    if (bn4Var.s && TextUtils.isEmpty(bn4Var.x)) {
                        z2bVar3 = ((e) bn4Var).simpleActionBar;
                        z2bVar3.setTitle(on6.M0(2131750687, null));
                    } else {
                        z2bVar = ((e) bn4Var).simpleActionBar;
                        CharSequence charSequence = bn4Var.x;
                        z2bVar2 = ((e) bn4Var).simpleActionBar;
                        z2bVar.setTitle(cn.cloneSpans(charSequence, -1, z2bVar2.getTitleFontMetricsInt()));
                    }
                }
                bn4Var.s0(true);
                break;
            case 23:
                ky4 ky4Var = (ky4) this.b;
                if (!ky4Var.K.isEmpty() && editable.length() > 0 && ky4Var.N >= 0) {
                    ky4Var.N = -1;
                    ky4Var.f();
                }
                ky4Var.b();
                break;
            case 24:
                String lowerCase = editable.toString().trim().toLowerCase();
                c55 c55Var = (c55) this.b;
                if (!lowerCase.equals(c55Var.x1)) {
                    char c = c55Var.L1 > 0 ? (char) 0 : (char) 1;
                    c55Var.x1 = lowerCase;
                    c55Var.y0();
                    ug6 ug6Var = c55Var.J1;
                    if (ug6Var != null) {
                        int i15 = c55Var.F1;
                        if (c == 0) {
                            i15 -= c55Var.L1;
                        }
                        ug6Var.g1(0, -i15);
                        break;
                    }
                }
                break;
            case 25:
                m55 m55Var = (m55) this.b;
                m55Var.y = editable.toString();
                d55 d55Var = m55Var.J;
                cm.r(d55Var);
                cm.g3(d55Var, 250L);
                m55Var.m();
                break;
            case 26:
                xn5 xn5Var = (xn5) this.b;
                if (xn5Var.f.r.length() != 0) {
                    vn5 vn5Var = xn5Var.w;
                    boolean z4 = vn5Var.n;
                    if (!z4) {
                        xn5Var.X = true;
                        xn5Var.W = true;
                        if (!z4) {
                            vn5Var.n = true;
                            vn5Var.f();
                        }
                        xn5Var.n.setFastScrollVisible(false);
                        xn5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    xn5Var.w.L(xn5Var.f.r.getText().toString());
                    xn5Var.s.e(true, false);
                    break;
                } else {
                    xn5Var.X = false;
                    xn5Var.W = false;
                    vn5 vn5Var2 = xn5Var.w;
                    if (vn5Var2.n) {
                        vn5Var2.n = false;
                        vn5Var2.f();
                    }
                    xn5Var.w.L(null);
                    xn5Var.n.setFastScrollVisible(true);
                    xn5Var.n.setVerticalScrollBarEnabled(false);
                    xn5Var.C0(0);
                    break;
                }
            case 27:
                ((co5) this.b).w.a(editable.length() > 0, true);
                break;
            case 28:
                uo6 uo6Var = (uo6) this.b;
                if (!uo6Var.c) {
                    uo6Var.H = false;
                    uo6Var.y = editable.toString();
                    uo6Var.g0(true);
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
                wg1 wg1Var = (wg1) obj;
                ch1 ch1Var = wg1Var.c;
                String str = ch1Var.r;
                ch1Var.r = charSequence == null ? "" : charSequence.toString();
                ch1 ch1Var2 = wg1Var.c;
                yg1 yg1Var = ch1Var2.I;
                if (yg1Var != null && str != null) {
                    yg1Var.b(ch1Var2.r);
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
                break;
            case 13:
                mn2 mn2Var = (mn2) obj;
                mn2Var.b2 = charSequence.length() != 0;
                mn2Var.Z1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                mn2Var.e2 = ofFloat;
                ofFloat.addUpdateListener(new h12(mn2Var, (byte) 15));
                boolean z = mn2Var.b2;
                ValueAnimator valueAnimator = mn2Var.e2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    y40.p(1.5f, valueAnimator);
                    mn2Var.e2.setDuration(350L);
                }
                mn2Var.e2.start();
                mn2Var.m();
                break;
            case 14:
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
            case 27:
            case 28:
                break;
            default:
                fr6 fr6Var = (fr6) obj;
                zq6 zq6Var = fr6Var.W;
                if (fr6Var.V) {
                    fr6Var.removeCallbacks(zq6Var);
                    zq6Var.run();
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
                t7 t7Var = (t7) obj;
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.l(t7Var.e);
                }
                t7Var.k();
                if (!t7Var.k0.isEmpty() && !TextUtils.isEmpty(t7Var.e.getText()) && t7Var.l0 >= 0) {
                    t7Var.l0 = -1;
                    t7Var.E();
                    break;
                }
                break;
            case 5:
                wg1 wg1Var = (wg1) obj;
                ch1 ch1Var = wg1Var.c;
                String str = ch1Var.r;
                ch1Var.r = charSequence == null ? "" : charSequence.toString();
                ch1 ch1Var2 = wg1Var.c;
                yg1 yg1Var = ch1Var2.I;
                if (yg1Var != null && str != null) {
                    yg1Var.b(ch1Var2.r);
                }
                if (!ch1Var.n) {
                    ch1Var.j0(ch1Var.r);
                    break;
                }
                break;
            case 10:
                xc2 xc2Var = (xc2) obj;
                if (!xc2Var.q0) {
                    String obj2 = xc2Var.b.getText().toString();
                    yg1 yg1Var2 = xc2Var.S;
                    if (yg1Var2 != null) {
                        yg1Var2.b(obj2);
                    }
                    xc2Var.j0(obj2);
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

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e0(int i, int i2, int i3, CharSequence charSequence) {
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

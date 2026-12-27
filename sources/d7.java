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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        hqb hqbVar;
        ArrayList arrayList;
        int[] iArr;
        int i2;
        int i3;
        int currentTop;
        int currentTop2;
        o3b o3bVar;
        o3b o3bVar2;
        o3b o3bVar3;
        boolean z = false;
        r14 = false;
        boolean z2 = false;
        int i4 = 0;
        z = false;
        z = false;
        switch (this.a) {
            case 0:
                break;
            case 1:
                String trim = editable.toString().trim();
                fd fdVar = ((bd) this.b).w;
                if (!TextUtils.equals(trim, fdVar.K)) {
                    fdVar.K = trim;
                    an.r(fdVar.U);
                    an.i3(fdVar.U, 300L);
                    break;
                }
                break;
            case 2:
                o oVar = (o) this.b;
                if (oVar.l0.d0 && (ibVar = oVar.m0) != null) {
                    ibVar.setInput(editable != null ? editable.toString() : null);
                    break;
                }
                break;
            case 3:
                rv0 rv0Var = (rv0) this.b;
                ev0 ev0Var = rv0Var.w0;
                i = ((e) rv0Var).currentAccount;
                TLRPC.TL_payments_starsRevenueStats h = bw0.g(i).h(rv0Var.b, false);
                long j = h == null ? 0L : h.status.available_balance.amount;
                long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
                rv0Var.c0 = parseLong;
                if (parseLong > j) {
                    rv0Var.c0 = j;
                    rv0Var.a0 = true;
                    rv0Var.d0.setText(Long.toString(j));
                    ad adVar = rv0Var.d0;
                    adVar.setSelection(adVar.getText().length());
                    rv0Var.a0 = false;
                }
                rv0Var.b0 = rv0Var.c0 == j;
                an.r(ev0Var);
                ev0Var.run();
                if (!rv0Var.a0) {
                    rv0Var.b0 = false;
                    break;
                }
                break;
            case 4:
                qe1 qe1Var = (qe1) this.b;
                if (qe1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z = true;
                }
                qe1Var.F(z);
                break;
            case 5:
                if1 if1Var = (if1) this.b;
                if (!if1Var.K0 && if1Var.J0 && (hqbVar = if1Var.H0) != null) {
                    hqbVar.c = new SpannableStringBuilder(editable);
                    hqb hqbVar2 = if1Var.H0;
                    long[] jArr = kqb.L;
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = -1;
                    for (int i6 = 0; i6 <= editable.length(); i6++) {
                        if (i6 == editable.length() || Character.isWhitespace(editable.charAt(i6))) {
                            if (i5 >= 0) {
                                arrayList2.add(Integer.valueOf(i5));
                                arrayList2.add(Integer.valueOf(i6));
                                i5 = -1;
                            }
                        } else if (i5 < 0) {
                            i5 = i6;
                        }
                    }
                    int size = arrayList2.size() / 2;
                    int[] iArr2 = hqbVar2.d;
                    Object[] objArr = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? hqbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? hqbVar2.b : iArr2[iArr2.length - 1]);
                    int[] iArr3 = new int[size << 2];
                    while (i4 < size) {
                        int i7 = i4 << 2;
                        int i8 = i4 << 1;
                        iArr3[i7] = ((Integer) arrayList2.get(i8)).intValue();
                        iArr3[i7 + 1] = ((Integer) arrayList2.get(i8 + 1)).intValue();
                        int i9 = i7 + 2;
                        if (objArr == true) {
                            arrayList = arrayList2;
                            i2 = iArr2[i9];
                            iArr = iArr2;
                        } else {
                            arrayList = arrayList2;
                            iArr = iArr2;
                            i2 = (int) ((((max - j2) * i4) / size) + j2);
                        }
                        iArr3[i9] = i2;
                        int i10 = i7 + 3;
                        iArr3[i10] = objArr != false ? iArr[i10] : (int) ((((i4 + 1) * (max - j2)) / size) + j2);
                        i4++;
                        arrayList2 = arrayList;
                        iArr2 = iArr;
                    }
                    hqbVar2.d = iArr3;
                    if1Var.H0.e = true;
                    break;
                }
                break;
            case 6:
                th1 th1Var = ((nh1) this.b).c;
                if (th1Var.r.startsWith("@")) {
                    th1Var.r = th1Var.r.substring(1);
                }
                if (th1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i3 = ((e) th1Var).currentAccount;
                    sb.append(wp7.w1(i3).S2);
                    sb.append("/");
                    sb.append(th1Var.r);
                    String sb2 = sb.toString();
                    String a0 = oo6.a0("UsernameHelpLink", null, 2131743108, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new q1(true ? (byte) 1 : (byte) 0, sb2, th1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 7:
                TextUtils.isEmpty(((c52) this.b).S);
                ((c52) this.b).S = editable.toString().trim();
                an.r(((c52) this.b).p0);
                if (!TextUtils.isEmpty(((c52) this.b).S)) {
                    c52 c52Var = (c52) this.b;
                    String str = c52Var.S;
                    c52Var.o0 = str != null && str.length() >= 0;
                    c52 c52Var2 = (c52) this.b;
                    if (!TextUtils.equals(c52Var2.n0, c52Var2.S)) {
                        ((c52) this.b).d0.clear();
                        c52 c52Var3 = (c52) this.b;
                        c52Var3.q0 = 0;
                        c52Var3.r0 = false;
                    }
                    an.i3(((c52) this.b).p0, 1500L);
                }
                an.r(((c52) this.b).u0);
                if (!TextUtils.isEmpty(((c52) this.b).S)) {
                    c52 c52Var4 = (c52) this.b;
                    String str2 = c52Var4.S;
                    c52Var4.B0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty(wp7.w1(((c52) this.b).d.Q2).r4.W.f)) ? false : true;
                    c52 c52Var5 = (c52) this.b;
                    if (!TextUtils.equals(c52Var5.t0, c52Var5.S)) {
                        ((c52) this.b).e0.clear();
                        ((c52) this.b).v0 = false;
                    }
                    an.i3(((c52) this.b).u0, 1500L);
                }
                ((c52) this.b).h0();
                break;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                f62 f62Var = (f62) this.b;
                if (isEmpty) {
                    un9 adapter = f62Var.O.getAdapter();
                    f62 f62Var2 = (f62) this.b;
                    if (adapter != f62Var2.T) {
                        currentTop = f62Var2.getCurrentTop();
                        ((f62) this.b).V.setText(oo6.M0(2131747792, null));
                        ((f62) this.b).V.c();
                        f62 f62Var3 = (f62) this.b;
                        f62Var3.O.setAdapter(f62Var3.T);
                        ((f62) this.b).T.f();
                        if (currentTop > 0) {
                            ((f62) this.b).P.g1(0, -currentTop);
                        }
                    }
                } else {
                    v94 v94Var = f62Var.V;
                    if (v94Var != null) {
                        v94Var.setText(oo6.M0(2131747736, null));
                    }
                }
                b62 b62Var = ((f62) this.b).U;
                if (b62Var != null) {
                    if (b62Var.f != null) {
                        Utilities.g.a(b62Var.f);
                        b62Var.f = null;
                    }
                    int i11 = b62Var.h + 1;
                    b62Var.h = i11;
                    iv3 iv3Var = Utilities.g;
                    a62 a62Var = new a62(b62Var, obj, i11, false ? (byte) 1 : (byte) 0);
                    b62Var.f = a62Var;
                    iv3Var.c(a62Var, 300L);
                    break;
                }
                break;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                sa2 sa2Var = (sa2) this.b;
                cw cwVar = sa2Var.O;
                v94 v94Var2 = sa2Var.T;
                pa2 pa2Var = sa2Var.R;
                if (isEmpty2) {
                    if (cwVar.getAdapter() != pa2Var) {
                        currentTop2 = sa2Var.getCurrentTop();
                        v94Var2.c();
                        cwVar.setAdapter(pa2Var);
                        pa2Var.f();
                        if (currentTop2 > 0) {
                            sa2Var.P.g1(0, -currentTop2);
                        }
                    }
                } else if (v94Var2 != null) {
                    v94Var2.setText(oo6.M0(2131747736, null));
                }
                qa2 qa2Var = sa2Var.S;
                if (qa2Var != null) {
                    sa2 sa2Var2 = qa2Var.f;
                    cw cwVar2 = sa2Var2.O;
                    ArrayList arrayList3 = qa2Var.d;
                    arrayList3.clear();
                    qa2Var.e = obj2;
                    String N3 = an.N3(obj2);
                    if (N3.startsWith("/")) {
                        N3 = N3.substring(1);
                    }
                    ArrayList arrayList4 = qh9.f(aee.w0).b;
                    for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                        ph9 ph9Var = (ph9) arrayList4.get(i12);
                        if (!qh9.g(ph9Var.b)) {
                            String N32 = an.N3(ph9Var.b);
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                arrayList3.add(ph9Var);
                            }
                        }
                    }
                    un9 adapter2 = cwVar2.getAdapter();
                    qa2 qa2Var2 = sa2Var2.S;
                    if (adapter2 != qa2Var2) {
                        cwVar2.setAdapter(qa2Var2);
                    }
                    qa2Var.f();
                    break;
                }
                break;
            case 10:
                bd2 bd2Var = (bd2) this.b;
                bd2Var.r.j(5L, bd2Var.w.getText().toString(), null, null);
                ee0 ee0Var = bd2Var.e;
                if (ee0Var != null) {
                    ee0Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((pd2) this.b).j0();
                break;
            case 12:
                sh2 sh2Var = (sh2) this.b;
                th2 th2Var = sh2Var.e;
                if (!sh2Var.d) {
                    th2Var.W = editable.toString();
                    qo9 N = th2Var.b.N(th2Var.y0);
                    if (N != null) {
                        th2Var.z0(N.a);
                        break;
                    }
                }
                break;
            case 13:
                tk2 tk2Var = (tk2) this.b;
                tk2Var.y = false;
                mk2 mk2Var = tk2Var.J;
                an.r(mk2Var);
                if (TextUtils.isEmpty(tk2Var.f.getText())) {
                    tk2Var.H = null;
                    tk2Var.d.b();
                } else {
                    tk2Var.y = true;
                    an.i3(mk2Var, 800L);
                }
                tk2Var.c.j3.O(true);
                tk2Var.o0();
                break;
            case 14:
                break;
            case 15:
                ((hs2) this.b).h0();
                break;
            case 16:
                g33 g33Var = (g33) this.b;
                g33Var.O0();
                g33Var.W1 = editable.toString();
                g33Var.X1.O(true);
                break;
            case 17:
                mt3 mt3Var = (mt3) this.b;
                if (!mt3Var.P) {
                    byte b = mt3Var.r;
                    if (b == 1) {
                        mt3Var.R = mt3Var.Q.length();
                        mt3Var.L = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z2 = true;
                        }
                        mt3Var.S = z2;
                        break;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        mt3Var.o();
                        break;
                    }
                }
                break;
            case 18:
                n04 n04Var = (n04) this.b;
                if (n04Var.b2 != n04Var.getLineCount()) {
                    if (!n04Var.c2 && n04Var.getMeasuredWidth() > 0) {
                        n04Var.H(n04Var.b2, n04Var.getLineCount());
                    }
                    n04Var.b2 = n04Var.getLineCount();
                    break;
                }
                break;
            case 19:
                ((un7) this.b).run();
                break;
            case 20:
                q34 q34Var = (q34) this.b;
                ImageView imageView = q34Var.r;
                n7 n7Var = q34Var.e;
                if (!q34Var.s) {
                    q34Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj3) ? null : obj3;
                    xfe xfeVar = q34Var.x;
                    if (xfeVar != null) {
                        xfeVar.a(str3, -1);
                    }
                    p34 p34Var = q34Var.h;
                    if (p34Var != null) {
                        p34Var.R1(null);
                        q34Var.h.S1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        c93 c93Var = c93.h;
                        translationX.setInterpolator(c93Var).start();
                        if (imageView != null && q34Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            q34Var.n = !q34Var.n;
                            imageView.animate().cancel();
                            if (q34Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(q34Var.n ? 1.0f : 0.7f).scaleY(q34Var.n ? 1.0f : 0.7f).alpha(q34Var.n ? 1.0f : 0.0f).withEndAction(new f24((Object) this, (byte) 5)).setInterpolator(c93Var).setDuration(320L).setStartDelay(q34Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 21:
                w84 w84Var = (w84) this.b;
                w84Var.g(false);
                u84 u84Var = w84Var.d;
                String obj4 = u84Var.getText().toString();
                w84Var.b(obj4, true);
                v84 v84Var = w84Var.r;
                if (v84Var != null) {
                    v84Var.R1(null);
                    v84Var.S1(TextUtils.isEmpty(obj4), true);
                }
                w84Var.f(!TextUtils.isEmpty(obj4));
                if (u84Var != null) {
                    u84Var.clearAnimation();
                    u84Var.animate().translationX(0.0f).setInterpolator(c93.h).start();
                }
                w84Var.c(false);
                break;
            case 22:
                sa4 sa4Var = ((ta4) this.b).c;
                if (sa4Var != null) {
                    String trim2 = editable.toString().trim();
                    vq0 vq0Var = ((nq0) sa4Var).a;
                    vq0Var.p2 = trim2;
                    vq0Var.b1(false, false);
                    vq0Var.b1(true, true);
                    break;
                }
                break;
            case 23:
                yn4 yn4Var = ((vn4) this.b).e;
                if (!TextUtils.equals(editable, yn4Var.x)) {
                    yn4Var.n = !TextUtils.isEmpty(editable);
                    yn4Var.x = ao.onlyEmojiSpans(editable);
                    on4 on4Var = yn4Var.M;
                    if (on4Var != null) {
                        on4Var.e(ao.cloneSpans(yn4Var.x, -1, on4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    pn4 pn4Var = yn4Var.N;
                    if (pn4Var != null) {
                        pn4Var.r.setText(yn4.v0(yn4Var.x) ? oo6.M0(yn4Var.y ? 2131750658 : 2131750657, null) : null);
                    }
                    if (yn4Var.s && TextUtils.isEmpty(yn4Var.x)) {
                        o3bVar3 = ((e) yn4Var).simpleActionBar;
                        o3bVar3.setTitle(oo6.M0(2131750651, null));
                    } else {
                        o3bVar = ((e) yn4Var).simpleActionBar;
                        CharSequence charSequence = yn4Var.x;
                        o3bVar2 = ((e) yn4Var).simpleActionBar;
                        o3bVar.setTitle(ao.cloneSpans(charSequence, -1, o3bVar2.getTitleFontMetricsInt()));
                    }
                }
                yn4Var.t0(true);
                break;
            case 24:
                hz4 hz4Var = (hz4) this.b;
                if (!hz4Var.K.isEmpty() && editable.length() > 0 && hz4Var.N >= 0) {
                    hz4Var.N = -1;
                    hz4Var.f();
                }
                hz4Var.b();
                break;
            case 25:
                String lowerCase = editable.toString().trim().toLowerCase();
                c65 c65Var = (c65) this.b;
                if (!lowerCase.equals(c65Var.u1)) {
                    char c = c65Var.O1 > 0 ? (char) 0 : (char) 1;
                    c65Var.u1 = lowerCase;
                    c65Var.A0();
                    vh6 vh6Var = c65Var.M1;
                    if (vh6Var != null) {
                        int i13 = c65Var.C1;
                        if (c == 0) {
                            i13 -= c65Var.O1;
                        }
                        vh6Var.g1(0, -i13);
                        break;
                    }
                }
                break;
            case 26:
                m65 m65Var = (m65) this.b;
                m65Var.y = editable.toString();
                d65 d65Var = m65Var.J;
                an.r(d65Var);
                an.i3(d65Var, 250L);
                m65Var.m();
                break;
            case 27:
                to5 to5Var = (to5) this.b;
                if (to5Var.f.r.length() != 0) {
                    ro5 ro5Var = to5Var.w;
                    boolean z3 = ro5Var.n;
                    if (!z3) {
                        to5Var.X = true;
                        to5Var.W = true;
                        if (!z3) {
                            ro5Var.n = true;
                            ro5Var.f();
                        }
                        to5Var.n.setFastScrollVisible(false);
                        to5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    to5Var.w.L(to5Var.f.r.getText().toString());
                    to5Var.s.e(true, false);
                    break;
                } else {
                    to5Var.X = false;
                    to5Var.W = false;
                    ro5 ro5Var2 = to5Var.w;
                    if (ro5Var2.n) {
                        ro5Var2.n = false;
                        ro5Var2.f();
                    }
                    to5Var.w.L(null);
                    to5Var.n.setFastScrollVisible(true);
                    to5Var.n.setVerticalScrollBarEnabled(false);
                    to5Var.C0(0);
                    break;
                }
            case 28:
                ((yo5) this.b).w.a(editable.length() > 0, true);
                break;
            default:
                up6 up6Var = (up6) this.b;
                if (!up6Var.c) {
                    up6Var.H = false;
                    up6Var.y = editable.toString();
                    up6Var.h0(true);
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
            case 6:
                nh1 nh1Var = (nh1) obj;
                th1 th1Var = nh1Var.c;
                String str = th1Var.r;
                th1Var.r = charSequence == null ? "" : charSequence.toString();
                th1 th1Var2 = nh1Var.c;
                ph1 ph1Var = th1Var2.I;
                if (ph1Var != null && str != null) {
                    ph1Var.b(th1Var2.r);
                    break;
                }
                break;
            case 14:
                go2 go2Var = (go2) obj;
                go2Var.b2 = charSequence.length() != 0;
                go2Var.Z1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                go2Var.e2 = ofFloat;
                ofFloat.addUpdateListener(new uu1(go2Var, (byte) 16));
                boolean z = go2Var.b2;
                ValueAnimator valueAnimator = go2Var.e2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    w50.p(1.5f, valueAnimator);
                    go2Var.e2.setDuration(350L);
                }
                go2Var.e2.start();
                go2Var.m();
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
            case 6:
                nh1 nh1Var = (nh1) obj;
                th1 th1Var = nh1Var.c;
                String str = th1Var.r;
                th1Var.r = charSequence == null ? "" : charSequence.toString();
                th1 th1Var2 = nh1Var.c;
                ph1 ph1Var = th1Var2.I;
                if (ph1Var != null && str != null) {
                    ph1Var.b(th1Var2.r);
                }
                if (!th1Var.n) {
                    th1Var.k0(th1Var.r);
                    break;
                }
                break;
            case 11:
                pd2 pd2Var = (pd2) obj;
                if (!pd2Var.q0) {
                    String obj2 = pd2Var.b.getText().toString();
                    ph1 ph1Var2 = pd2Var.S;
                    if (ph1Var2 != null) {
                        ph1Var2.b(obj2);
                    }
                    pd2Var.k0(obj2);
                    break;
                }
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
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

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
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

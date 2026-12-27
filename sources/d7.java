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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        grb grbVar;
        ArrayList arrayList;
        int[] iArr;
        int i2;
        int i3;
        int currentTop;
        int currentTop2;
        n4b n4bVar;
        n4b n4bVar2;
        n4b n4bVar3;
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
                re1 re1Var = (re1) this.b;
                if (re1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z = true;
                }
                re1Var.F(z);
                break;
            case 5:
                jf1 jf1Var = (jf1) this.b;
                if (!jf1Var.K0 && jf1Var.J0 && (grbVar = jf1Var.H0) != null) {
                    grbVar.c = new SpannableStringBuilder(editable);
                    grb grbVar2 = jf1Var.H0;
                    long[] jArr = jrb.L;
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
                    int[] iArr2 = grbVar2.d;
                    Object[] objArr = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? grbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? grbVar2.b : iArr2[iArr2.length - 1]);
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
                    grbVar2.d = iArr3;
                    jf1Var.H0.e = true;
                    break;
                }
                break;
            case 6:
                uh1 uh1Var = ((oh1) this.b).c;
                if (uh1Var.r.startsWith("@")) {
                    uh1Var.r = uh1Var.r.substring(1);
                }
                if (uh1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i3 = ((e) uh1Var).currentAccount;
                    sb.append(kq7.w1(i3).S2);
                    sb.append("/");
                    sb.append(uh1Var.r);
                    String sb2 = sb.toString();
                    String a0 = qo6.a0("UsernameHelpLink", null, 2131743108, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new q1(true ? (byte) 1 : (byte) 0, sb2, uh1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 7:
                TextUtils.isEmpty(((d52) this.b).S);
                ((d52) this.b).S = editable.toString().trim();
                an.r(((d52) this.b).p0);
                if (!TextUtils.isEmpty(((d52) this.b).S)) {
                    d52 d52Var = (d52) this.b;
                    String str = d52Var.S;
                    d52Var.o0 = str != null && str.length() >= 0;
                    d52 d52Var2 = (d52) this.b;
                    if (!TextUtils.equals(d52Var2.n0, d52Var2.S)) {
                        ((d52) this.b).d0.clear();
                        d52 d52Var3 = (d52) this.b;
                        d52Var3.q0 = 0;
                        d52Var3.r0 = false;
                    }
                    an.i3(((d52) this.b).p0, 1500L);
                }
                an.r(((d52) this.b).u0);
                if (!TextUtils.isEmpty(((d52) this.b).S)) {
                    d52 d52Var4 = (d52) this.b;
                    String str2 = d52Var4.S;
                    d52Var4.B0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty(kq7.w1(((d52) this.b).d.Q2).r4.X.f)) ? false : true;
                    d52 d52Var5 = (d52) this.b;
                    if (!TextUtils.equals(d52Var5.t0, d52Var5.S)) {
                        ((d52) this.b).e0.clear();
                        ((d52) this.b).v0 = false;
                    }
                    an.i3(((d52) this.b).u0, 1500L);
                }
                ((d52) this.b).h0();
                break;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                g62 g62Var = (g62) this.b;
                if (isEmpty) {
                    to9 adapter = g62Var.O.getAdapter();
                    g62 g62Var2 = (g62) this.b;
                    if (adapter != g62Var2.T) {
                        currentTop = g62Var2.getCurrentTop();
                        ((g62) this.b).V.setText(qo6.M0(2131747792, null));
                        ((g62) this.b).V.c();
                        g62 g62Var3 = (g62) this.b;
                        g62Var3.O.setAdapter(g62Var3.T);
                        ((g62) this.b).T.f();
                        if (currentTop > 0) {
                            ((g62) this.b).P.g1(0, -currentTop);
                        }
                    }
                } else {
                    w94 w94Var = g62Var.V;
                    if (w94Var != null) {
                        w94Var.setText(qo6.M0(2131747736, null));
                    }
                }
                c62 c62Var = ((g62) this.b).U;
                if (c62Var != null) {
                    if (c62Var.f != null) {
                        Utilities.g.a(c62Var.f);
                        c62Var.f = null;
                    }
                    int i11 = c62Var.h + 1;
                    c62Var.h = i11;
                    jv3 jv3Var = Utilities.g;
                    b62 b62Var = new b62(c62Var, obj, i11, false ? (byte) 1 : (byte) 0);
                    c62Var.f = b62Var;
                    jv3Var.c(b62Var, 300L);
                    break;
                }
                break;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                ta2 ta2Var = (ta2) this.b;
                cw cwVar = ta2Var.O;
                w94 w94Var2 = ta2Var.T;
                qa2 qa2Var = ta2Var.R;
                if (isEmpty2) {
                    if (cwVar.getAdapter() != qa2Var) {
                        currentTop2 = ta2Var.getCurrentTop();
                        w94Var2.c();
                        cwVar.setAdapter(qa2Var);
                        qa2Var.f();
                        if (currentTop2 > 0) {
                            ta2Var.P.g1(0, -currentTop2);
                        }
                    }
                } else if (w94Var2 != null) {
                    w94Var2.setText(qo6.M0(2131747736, null));
                }
                ra2 ra2Var = ta2Var.S;
                if (ra2Var != null) {
                    ta2 ta2Var2 = ra2Var.f;
                    cw cwVar2 = ta2Var2.O;
                    ArrayList arrayList3 = ra2Var.d;
                    arrayList3.clear();
                    ra2Var.e = obj2;
                    String N3 = an.N3(obj2);
                    if (N3.startsWith("/")) {
                        N3 = N3.substring(1);
                    }
                    ArrayList arrayList4 = pi9.f(mfe.w0).b;
                    for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                        oi9 oi9Var = (oi9) arrayList4.get(i12);
                        if (!pi9.g(oi9Var.b)) {
                            String N32 = an.N3(oi9Var.b);
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                arrayList3.add(oi9Var);
                            }
                        }
                    }
                    to9 adapter2 = cwVar2.getAdapter();
                    ra2 ra2Var2 = ta2Var2.S;
                    if (adapter2 != ra2Var2) {
                        cwVar2.setAdapter(ra2Var2);
                    }
                    ra2Var.f();
                    break;
                }
                break;
            case 10:
                cd2 cd2Var = (cd2) this.b;
                cd2Var.r.j(5L, cd2Var.w.getText().toString(), null, null);
                ee0 ee0Var = cd2Var.e;
                if (ee0Var != null) {
                    ee0Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((qd2) this.b).j0();
                break;
            case 12:
                th2 th2Var = (th2) this.b;
                uh2 uh2Var = th2Var.e;
                if (!th2Var.d) {
                    uh2Var.W = editable.toString();
                    pp9 N = uh2Var.b.N(uh2Var.y0);
                    if (N != null) {
                        uh2Var.z0(N.a);
                        break;
                    }
                }
                break;
            case 13:
                uk2 uk2Var = (uk2) this.b;
                uk2Var.y = false;
                nk2 nk2Var = uk2Var.J;
                an.r(nk2Var);
                if (TextUtils.isEmpty(uk2Var.f.getText())) {
                    uk2Var.H = null;
                    uk2Var.d.b();
                } else {
                    uk2Var.y = true;
                    an.i3(nk2Var, 800L);
                }
                uk2Var.c.j3.O(true);
                uk2Var.o0();
                break;
            case 14:
                break;
            case 15:
                ((is2) this.b).h0();
                break;
            case 16:
                h33 h33Var = (h33) this.b;
                h33Var.O0();
                h33Var.W1 = editable.toString();
                h33Var.X1.O(true);
                break;
            case 17:
                nt3 nt3Var = (nt3) this.b;
                if (!nt3Var.P) {
                    byte b = nt3Var.r;
                    if (b == 1) {
                        nt3Var.R = nt3Var.Q.length();
                        nt3Var.L = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z2 = true;
                        }
                        nt3Var.S = z2;
                        break;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        nt3Var.o();
                        break;
                    }
                }
                break;
            case 18:
                o04 o04Var = (o04) this.b;
                if (o04Var.b2 != o04Var.getLineCount()) {
                    if (!o04Var.c2 && o04Var.getMeasuredWidth() > 0) {
                        o04Var.H(o04Var.b2, o04Var.getLineCount());
                    }
                    o04Var.b2 = o04Var.getLineCount();
                    break;
                }
                break;
            case 19:
                ((io7) this.b).run();
                break;
            case 20:
                r34 r34Var = (r34) this.b;
                ImageView imageView = r34Var.r;
                n7 n7Var = r34Var.e;
                if (!r34Var.s) {
                    r34Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj3) ? null : obj3;
                    jhe jheVar = r34Var.x;
                    if (jheVar != null) {
                        jheVar.a(str3, -1);
                    }
                    q34 q34Var = r34Var.h;
                    if (q34Var != null) {
                        q34Var.R1(null);
                        r34Var.h.S1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        d93 d93Var = d93.h;
                        translationX.setInterpolator(d93Var).start();
                        if (imageView != null && r34Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            r34Var.n = !r34Var.n;
                            imageView.animate().cancel();
                            if (r34Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(r34Var.n ? 1.0f : 0.7f).scaleY(r34Var.n ? 1.0f : 0.7f).alpha(r34Var.n ? 1.0f : 0.0f).withEndAction(new g24((Object) this, (byte) 5)).setInterpolator(d93Var).setDuration(320L).setStartDelay(r34Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 21:
                x84 x84Var = (x84) this.b;
                x84Var.g(false);
                v84 v84Var = x84Var.d;
                String obj4 = v84Var.getText().toString();
                x84Var.b(obj4, true);
                w84 w84Var = x84Var.r;
                if (w84Var != null) {
                    w84Var.R1(null);
                    w84Var.S1(TextUtils.isEmpty(obj4), true);
                }
                x84Var.f(!TextUtils.isEmpty(obj4));
                if (v84Var != null) {
                    v84Var.clearAnimation();
                    v84Var.animate().translationX(0.0f).setInterpolator(d93.h).start();
                }
                x84Var.c(false);
                break;
            case 22:
                ta4 ta4Var = ((ua4) this.b).c;
                if (ta4Var != null) {
                    String trim2 = editable.toString().trim();
                    vq0 vq0Var = ((nq0) ta4Var).a;
                    vq0Var.p2 = trim2;
                    vq0Var.b1(false, false);
                    vq0Var.b1(true, true);
                    break;
                }
                break;
            case 23:
                zn4 zn4Var = ((wn4) this.b).e;
                if (!TextUtils.equals(editable, zn4Var.x)) {
                    zn4Var.n = !TextUtils.isEmpty(editable);
                    zn4Var.x = ao.onlyEmojiSpans(editable);
                    pn4 pn4Var = zn4Var.M;
                    if (pn4Var != null) {
                        pn4Var.e(ao.cloneSpans(zn4Var.x, -1, pn4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    qn4 qn4Var = zn4Var.N;
                    if (qn4Var != null) {
                        qn4Var.r.setText(zn4.v0(zn4Var.x) ? qo6.M0(zn4Var.y ? 2131750658 : 2131750657, null) : null);
                    }
                    if (zn4Var.s && TextUtils.isEmpty(zn4Var.x)) {
                        n4bVar3 = ((e) zn4Var).simpleActionBar;
                        n4bVar3.setTitle(qo6.M0(2131750651, null));
                    } else {
                        n4bVar = ((e) zn4Var).simpleActionBar;
                        CharSequence charSequence = zn4Var.x;
                        n4bVar2 = ((e) zn4Var).simpleActionBar;
                        n4bVar.setTitle(ao.cloneSpans(charSequence, -1, n4bVar2.getTitleFontMetricsInt()));
                    }
                }
                zn4Var.t0(true);
                break;
            case 24:
                iz4 iz4Var = (iz4) this.b;
                if (!iz4Var.K.isEmpty() && editable.length() > 0 && iz4Var.N >= 0) {
                    iz4Var.N = -1;
                    iz4Var.f();
                }
                iz4Var.b();
                break;
            case 25:
                String lowerCase = editable.toString().trim().toLowerCase();
                d65 d65Var = (d65) this.b;
                if (!lowerCase.equals(d65Var.u1)) {
                    char c = d65Var.O1 > 0 ? (char) 0 : (char) 1;
                    d65Var.u1 = lowerCase;
                    d65Var.A0();
                    xh6 xh6Var = d65Var.M1;
                    if (xh6Var != null) {
                        int i13 = d65Var.C1;
                        if (c == 0) {
                            i13 -= d65Var.O1;
                        }
                        xh6Var.g1(0, -i13);
                        break;
                    }
                }
                break;
            case 26:
                n65 n65Var = (n65) this.b;
                n65Var.y = editable.toString();
                e65 e65Var = n65Var.J;
                an.r(e65Var);
                an.i3(e65Var, 250L);
                n65Var.m();
                break;
            case 27:
                vo5 vo5Var = (vo5) this.b;
                if (vo5Var.f.r.length() != 0) {
                    to5 to5Var = vo5Var.w;
                    boolean z3 = to5Var.n;
                    if (!z3) {
                        vo5Var.X = true;
                        vo5Var.W = true;
                        if (!z3) {
                            to5Var.n = true;
                            to5Var.f();
                        }
                        vo5Var.n.setFastScrollVisible(false);
                        vo5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    vo5Var.w.L(vo5Var.f.r.getText().toString());
                    vo5Var.s.e(true, false);
                    break;
                } else {
                    vo5Var.X = false;
                    vo5Var.W = false;
                    to5 to5Var2 = vo5Var.w;
                    if (to5Var2.n) {
                        to5Var2.n = false;
                        to5Var2.f();
                    }
                    vo5Var.w.L(null);
                    vo5Var.n.setFastScrollVisible(true);
                    vo5Var.n.setVerticalScrollBarEnabled(false);
                    vo5Var.C0(0);
                    break;
                }
            case 28:
                ((ap5) this.b).w.a(editable.length() > 0, true);
                break;
            default:
                wp6 wp6Var = (wp6) this.b;
                if (!wp6Var.c) {
                    wp6Var.H = false;
                    wp6Var.y = editable.toString();
                    wp6Var.h0(true);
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
                oh1 oh1Var = (oh1) obj;
                uh1 uh1Var = oh1Var.c;
                String str = uh1Var.r;
                uh1Var.r = charSequence == null ? "" : charSequence.toString();
                uh1 uh1Var2 = oh1Var.c;
                qh1 qh1Var = uh1Var2.I;
                if (qh1Var != null && str != null) {
                    qh1Var.b(uh1Var2.r);
                    break;
                }
                break;
            case 14:
                ho2 ho2Var = (ho2) obj;
                ho2Var.b2 = charSequence.length() != 0;
                ho2Var.Z1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ho2Var.e2 = ofFloat;
                ofFloat.addUpdateListener(new vu1(ho2Var, (byte) 16));
                boolean z = ho2Var.b2;
                ValueAnimator valueAnimator = ho2Var.e2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    w50.p(1.5f, valueAnimator);
                    ho2Var.e2.setDuration(350L);
                }
                ho2Var.e2.start();
                ho2Var.m();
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
                oh1 oh1Var = (oh1) obj;
                uh1 uh1Var = oh1Var.c;
                String str = uh1Var.r;
                uh1Var.r = charSequence == null ? "" : charSequence.toString();
                uh1 uh1Var2 = oh1Var.c;
                qh1 qh1Var = uh1Var2.I;
                if (qh1Var != null && str != null) {
                    qh1Var.b(uh1Var2.r);
                }
                if (!uh1Var.n) {
                    uh1Var.k0(uh1Var.r);
                    break;
                }
                break;
            case 11:
                qd2 qd2Var = (qd2) obj;
                if (!qd2Var.q0) {
                    String obj2 = qd2Var.b.getText().toString();
                    qh1 qh1Var2 = qd2Var.S;
                    if (qh1Var2 != null) {
                        qh1Var2.b(obj2);
                    }
                    qd2Var.k0(obj2);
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

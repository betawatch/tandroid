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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        z0 z0Var;
        gb gbVar;
        int i;
        qhb qhbVar;
        ArrayList arrayList;
        int[] iArr;
        int i2;
        int i3;
        int currentTop;
        int currentTop2;
        gva gvaVar;
        gva gvaVar2;
        gva gvaVar3;
        r14 = false;
        boolean z = false;
        int i4 = 0;
        r14 = false;
        r14 = false;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                z0 z0Var2 = a1Var.s2;
                if ((z0Var2 != null ? z0Var2.getSelectedTab() : (byte) 0) == 1 && (z0Var = a1Var.t2) != null && (z0Var.getSelectedTone() instanceof t0)) {
                    a1Var.W0();
                    a1Var.q1();
                    a1Var.p1(true);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                kc kcVar = (kc) this.b;
                kcVar.g2.setVisibility((editable == null || editable.length() == 0) ? 0 : 8);
                kcVar.Y0(false);
                kcVar.Z0();
                break;
            case 3:
                String trim = editable.toString().trim();
                bd bdVar = ((xc) this.b).w;
                if (!TextUtils.equals(trim, bdVar.K)) {
                    bdVar.K = trim;
                    nm.r(bdVar.U);
                    nm.i3(bdVar.U, 300L);
                    break;
                }
                break;
            case 4:
                l lVar = (l) this.b;
                if (lVar.l0.d0 && (gbVar = lVar.m0) != null) {
                    gbVar.setInput(editable != null ? editable.toString() : null);
                    break;
                }
                break;
            case 5:
                ru0 ru0Var = (ru0) this.b;
                eu0 eu0Var = ru0Var.w0;
                i = ((e) ru0Var).currentAccount;
                yid h = bv0.g(i).h(ru0Var.b, false);
                long j = h == null ? 0L : h.status.available_balance.amount;
                long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
                ru0Var.c0 = parseLong;
                if (parseLong > j) {
                    ru0Var.c0 = j;
                    ru0Var.a0 = true;
                    ru0Var.d0.setText(Long.toString(j));
                    wc wcVar = ru0Var.d0;
                    wcVar.setSelection(wcVar.getText().length());
                    ru0Var.a0 = false;
                }
                ru0Var.b0 = ru0Var.c0 == j;
                nm.r(eu0Var);
                eu0Var.run();
                if (!ru0Var.a0) {
                    ru0Var.b0 = false;
                    break;
                }
                break;
            case 6:
                jd1 jd1Var = (jd1) this.b;
                if (jd1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                jd1Var.F(z2);
                break;
            case 7:
                be1 be1Var = (be1) this.b;
                if (!be1Var.K0 && be1Var.J0 && (qhbVar = be1Var.H0) != null) {
                    qhbVar.c = new SpannableStringBuilder(editable);
                    qhb qhbVar2 = be1Var.H0;
                    long[] jArr = uhb.S;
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
                    int[] iArr2 = qhbVar2.d;
                    boolean z3 = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? qhbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? qhbVar2.b : iArr2[iArr2.length - 1]);
                    int[] iArr3 = new int[size << 2];
                    while (i4 < size) {
                        int i7 = i4 << 2;
                        int i8 = i4 << 1;
                        iArr3[i7] = ((Integer) arrayList2.get(i8)).intValue();
                        iArr3[i7 + 1] = ((Integer) arrayList2.get(i8 + 1)).intValue();
                        int i9 = i7 + 2;
                        if (z3) {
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
                        iArr3[i10] = z3 ? iArr[i10] : (int) ((((i4 + 1) * (max - j2)) / size) + j2);
                        i4++;
                        arrayList2 = arrayList;
                        iArr2 = iArr;
                    }
                    qhbVar2.d = iArr3;
                    be1Var.H0.e = true;
                    break;
                }
                break;
            case 8:
                ng1 ng1Var = ((hg1) this.b).c;
                if (ng1Var.r.startsWith("@")) {
                    ng1Var.r = ng1Var.r.substring(1);
                }
                if (ng1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i3 = ((e) ng1Var).currentAccount;
                    sb.append(mk7.w1(i3).S2);
                    sb.append("/");
                    sb.append(ng1Var.r);
                    String sb2 = sb.toString();
                    String a0 = fj6.a0("UsernameHelpLink", null, 2131743074, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new q1(true ? (byte) 1 : (byte) 0, sb2, ng1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 9:
                TextUtils.isEmpty(((g32) this.b).S);
                ((g32) this.b).S = editable.toString().trim();
                nm.r(((g32) this.b).p0);
                if (!TextUtils.isEmpty(((g32) this.b).S)) {
                    g32 g32Var = (g32) this.b;
                    String str = g32Var.S;
                    g32Var.o0 = str != null && str.length() >= 0;
                    g32 g32Var2 = (g32) this.b;
                    if (!TextUtils.equals(g32Var2.n0, g32Var2.S)) {
                        ((g32) this.b).d0.clear();
                        g32 g32Var3 = (g32) this.b;
                        g32Var3.q0 = 0;
                        g32Var3.r0 = false;
                    }
                    nm.i3(((g32) this.b).p0, 1500L);
                }
                nm.r(((g32) this.b).u0);
                if (!TextUtils.isEmpty(((g32) this.b).S)) {
                    g32 g32Var4 = (g32) this.b;
                    String str2 = g32Var4.S;
                    g32Var4.B0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty((String) mk7.w1(((g32) this.b).d.Q2).r4.X.g)) ? false : true;
                    g32 g32Var5 = (g32) this.b;
                    if (!TextUtils.equals(g32Var5.t0, g32Var5.S)) {
                        ((g32) this.b).e0.clear();
                        ((g32) this.b).v0 = false;
                    }
                    nm.i3(((g32) this.b).u0, 1500L);
                }
                ((g32) this.b).h0();
                break;
            case 10:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                j42 j42Var = (j42) this.b;
                if (isEmpty) {
                    gh9 adapter = j42Var.O.getAdapter();
                    j42 j42Var2 = (j42) this.b;
                    if (adapter != j42Var2.T) {
                        currentTop = j42Var2.getCurrentTop();
                        ((j42) this.b).V.setText(fj6.M0(2131747759, null));
                        ((j42) this.b).V.c();
                        j42 j42Var3 = (j42) this.b;
                        j42Var3.O.setAdapter(j42Var3.T);
                        ((j42) this.b).T.f();
                        if (currentTop > 0) {
                            ((j42) this.b).P.g1(0, -currentTop);
                        }
                    }
                } else {
                    h64 h64Var = j42Var.V;
                    if (h64Var != null) {
                        h64Var.setText(fj6.M0(2131747703, null));
                    }
                }
                f42 f42Var = ((j42) this.b).U;
                if (f42Var != null) {
                    if (((e42) f42Var.n) != null) {
                        Utilities.g.a((e42) f42Var.n);
                        f42Var.n = null;
                    }
                    int i11 = f42Var.f + 1;
                    f42Var.f = i11;
                    js3 js3Var = Utilities.g;
                    e42 e42Var = new e42(f42Var, obj, i11, r14);
                    f42Var.n = e42Var;
                    js3Var.c(e42Var, 300L);
                    break;
                }
                break;
            case 11:
                ((n52) this.b).x0();
                break;
            case 12:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                u82 u82Var = (u82) this.b;
                ov ovVar = u82Var.O;
                h64 h64Var2 = u82Var.T;
                r82 r82Var = u82Var.R;
                if (isEmpty2) {
                    if (ovVar.getAdapter() != r82Var) {
                        currentTop2 = u82Var.getCurrentTop();
                        h64Var2.c();
                        ovVar.setAdapter(r82Var);
                        r82Var.f();
                        if (currentTop2 > 0) {
                            u82Var.P.g1(0, -currentTop2);
                        }
                    }
                } else if (h64Var2 != null) {
                    h64Var2.setText(fj6.M0(2131747703, null));
                }
                s82 s82Var = u82Var.S;
                if (s82Var != null) {
                    u82 u82Var2 = (u82) s82Var.h;
                    ov ovVar2 = u82Var2.O;
                    ArrayList arrayList3 = (ArrayList) s82Var.e;
                    arrayList3.clear();
                    s82Var.f = obj2;
                    String N3 = nm.N3(obj2);
                    if (N3.startsWith("/")) {
                        N3 = N3.substring(1);
                    }
                    ArrayList arrayList4 = jb9.f(t9f.w0).b;
                    for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                        ib9 ib9Var = (ib9) arrayList4.get(i12);
                        if (!jb9.g(ib9Var.b)) {
                            String N32 = nm.N3(ib9Var.b);
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                arrayList3.add(ib9Var);
                            }
                        }
                    }
                    gh9 adapter2 = ovVar2.getAdapter();
                    s82 s82Var2 = u82Var2.S;
                    if (adapter2 != s82Var2) {
                        ovVar2.setAdapter(s82Var2);
                    }
                    s82Var.f();
                    break;
                }
                break;
            case 13:
                bb2 bb2Var = (bb2) this.b;
                bb2Var.r.j(5L, bb2Var.w.getText().toString(), null, null);
                od0 od0Var = bb2Var.e;
                if (od0Var != null) {
                    od0Var.invalidate();
                    break;
                }
                break;
            case 14:
                ((ob2) this.b).j0();
                break;
            case 15:
                lf2 lf2Var = (lf2) this.b;
                mf2 mf2Var = lf2Var.e;
                if (!lf2Var.d) {
                    mf2Var.W = editable.toString();
                    ci9 N = mf2Var.b.N(mf2Var.y0);
                    if (N != null) {
                        mf2Var.z0(N.a);
                        break;
                    }
                }
                break;
            case 16:
                ii2 ii2Var = (ii2) this.b;
                ii2Var.y = false;
                bi2 bi2Var = ii2Var.J;
                nm.r(bi2Var);
                if (TextUtils.isEmpty(ii2Var.f.getText())) {
                    ii2Var.H = null;
                    ii2Var.d.b();
                } else {
                    ii2Var.y = true;
                    nm.i3(bi2Var, 800L);
                }
                ii2Var.c.j3.O(true);
                ii2Var.o0();
                break;
            case 17:
                break;
            case 18:
                ((up2) this.b).h0();
                break;
            case 19:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                try {
                    String obj3 = editable.toString();
                    if (!obj3.isEmpty()) {
                        int intValue = Utilities.A(obj3).intValue();
                        if (intValue < 0) {
                            editTextBoldCursor.setText("0");
                            editTextBoldCursor.setSelection(editTextBoldCursor.length());
                        } else if (intValue > 300) {
                            editTextBoldCursor.setText("300");
                            editTextBoldCursor.setSelection(editTextBoldCursor.length());
                        } else if (!obj3.equals(String.valueOf(intValue))) {
                            editTextBoldCursor.setText(String.valueOf(intValue));
                            editTextBoldCursor.setSelection(editTextBoldCursor.length());
                        }
                    }
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 20:
                o03 o03Var = (o03) this.b;
                o03Var.O0();
                o03Var.W1 = editable.toString();
                o03Var.X1.O(true);
                break;
            case 21:
                nq3 nq3Var = (nq3) this.b;
                if (!nq3Var.P) {
                    byte b = nq3Var.r;
                    if (b == 1) {
                        nq3Var.R = nq3Var.Q.length();
                        nq3Var.L = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z = true;
                        }
                        nq3Var.S = z;
                        break;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        nq3Var.m();
                        break;
                    }
                }
                break;
            case 22:
                ox3 ox3Var = (ox3) this.b;
                if (ox3Var.b2 != ox3Var.getLineCount()) {
                    if (!ox3Var.c2 && ox3Var.getMeasuredWidth() > 0) {
                        ox3Var.H(ox3Var.b2, ox3Var.getLineCount());
                    }
                    ox3Var.b2 = ox3Var.getLineCount();
                    break;
                }
                break;
            case 23:
                ((li7) this.b).run();
                break;
            case 24:
                p04 p04Var = (p04) this.b;
                ImageView imageView = p04Var.r;
                l7 l7Var = p04Var.e;
                if (!p04Var.s) {
                    p04Var.d(false);
                    String obj4 = l7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj4) ? null : obj4;
                    nbf nbfVar = p04Var.x;
                    if (nbfVar != null) {
                        nbfVar.a(str3, -1);
                    }
                    o04 o04Var = p04Var.h;
                    if (o04Var != null) {
                        o04Var.R1(null);
                        p04Var.h.S1(TextUtils.isEmpty(obj4), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        i63 i63Var = i63.h;
                        translationX.setInterpolator(i63Var).start();
                        if (imageView != null && p04Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            p04Var.n = !p04Var.n;
                            imageView.animate().cancel();
                            if (p04Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(p04Var.n ? 1.0f : 0.7f).scaleY(p04Var.n ? 1.0f : 0.7f).alpha(p04Var.n ? 1.0f : 0.0f).withEndAction(new xy3((Object) this, (byte) 7)).setInterpolator(i63Var).setDuration(320L).setStartDelay(p04Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 25:
                i34 i34Var = (i34) this.b;
                i34Var.g(false);
                h54 h54Var = i34Var.d;
                String obj5 = h54Var.getText().toString();
                i34Var.b(obj5, true);
                i54 i54Var = i34Var.r;
                if (i54Var != null) {
                    i54Var.R1(null);
                    i54Var.S1(TextUtils.isEmpty(obj5), true);
                }
                i34Var.f(!TextUtils.isEmpty(obj5));
                if (h54Var != null) {
                    h54Var.clearAnimation();
                    h54Var.animate().translationX(0.0f).setInterpolator(i63.h).start();
                }
                i34Var.c(false);
                break;
            case 26:
                e74 e74Var = ((f74) this.b).c;
                if (e74Var != null) {
                    String trim2 = editable.toString().trim();
                    yp0 yp0Var = ((qp0) e74Var).a;
                    yp0Var.p2 = trim2;
                    yp0Var.b1(false, false);
                    yp0Var.b1(true, true);
                    break;
                }
                break;
            case 27:
                ik4 ik4Var = ((fk4) this.b).e;
                if (!TextUtils.equals(editable, ik4Var.x)) {
                    ik4Var.n = !TextUtils.isEmpty(editable);
                    ik4Var.x = nn.onlyEmojiSpans(editable);
                    yj4 yj4Var = ik4Var.M;
                    if (yj4Var != null) {
                        yj4Var.e(nn.cloneSpans(ik4Var.x, -1, yj4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    zj4 zj4Var = ik4Var.N;
                    if (zj4Var != null) {
                        zj4Var.r.setText(ik4.v0(ik4Var.x) ? fj6.M0(ik4Var.y ? 2131750658 : 2131750657, null) : null);
                    }
                    if (ik4Var.s && TextUtils.isEmpty(ik4Var.x)) {
                        gvaVar3 = ((e) ik4Var).simpleActionBar;
                        gvaVar3.setTitle(fj6.M0(2131750651, null));
                    } else {
                        gvaVar = ((e) ik4Var).simpleActionBar;
                        CharSequence charSequence = ik4Var.x;
                        gvaVar2 = ((e) ik4Var).simpleActionBar;
                        gvaVar.setTitle(nn.cloneSpans(charSequence, -1, gvaVar2.getTitleFontMetricsInt()));
                    }
                }
                ik4Var.t0(true);
                break;
            case 28:
                jv4 jv4Var = (jv4) this.b;
                if (!jv4Var.K.isEmpty() && editable.length() > 0 && jv4Var.N >= 0) {
                    jv4Var.N = -1;
                    jv4Var.f();
                }
                jv4Var.b();
                break;
            default:
                String lowerCase = editable.toString().trim().toLowerCase();
                c25 c25Var = (c25) this.b;
                if (!lowerCase.equals(c25Var.u1)) {
                    boolean z4 = c25Var.O1 <= 0;
                    c25Var.u1 = lowerCase;
                    c25Var.A0();
                    xb6 xb6Var = c25Var.M1;
                    if (xb6Var != null) {
                        int i13 = c25Var.C1;
                        if (!z4) {
                            i13 -= c25Var.O1;
                        }
                        xb6Var.g1(0, -i13);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                hg1 hg1Var = (hg1) obj;
                ng1 ng1Var = hg1Var.c;
                String str = ng1Var.r;
                ng1Var.r = charSequence == null ? "" : charSequence.toString();
                ng1 ng1Var2 = hg1Var.c;
                jg1 jg1Var = ng1Var2.I;
                if (jg1Var != null && str != null) {
                    jg1Var.b(ng1Var2.r);
                    break;
                }
                break;
            case 17:
                tl2 tl2Var = (tl2) obj;
                tl2Var.b2 = charSequence.length() != 0;
                tl2Var.Z1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                tl2Var.e2 = ofFloat;
                ofFloat.addUpdateListener(new jt1(tl2Var, (byte) 16));
                boolean z = tl2Var.b2;
                ValueAnimator valueAnimator = tl2Var.e2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    h50.p(1.5f, valueAnimator);
                    tl2Var.e2.setDuration(350L);
                }
                tl2Var.e2.start();
                tl2Var.m();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                r7 r7Var = (r7) obj;
                n7 n7Var = r7Var.L;
                if (n7Var != null) {
                    n7Var.l(r7Var.e);
                }
                r7Var.k();
                if (!r7Var.k0.isEmpty() && !TextUtils.isEmpty(r7Var.e.getText()) && r7Var.l0 >= 0) {
                    r7Var.l0 = -1;
                    r7Var.F();
                    break;
                }
                break;
            case 8:
                hg1 hg1Var = (hg1) obj;
                ng1 ng1Var = hg1Var.c;
                String str = ng1Var.r;
                ng1Var.r = charSequence == null ? "" : charSequence.toString();
                ng1 ng1Var2 = hg1Var.c;
                jg1 jg1Var = ng1Var2.I;
                if (jg1Var != null && str != null) {
                    jg1Var.b(ng1Var2.r);
                }
                if (!ng1Var.n) {
                    ng1Var.k0(ng1Var.r);
                    break;
                }
                break;
            case 14:
                ob2 ob2Var = (ob2) obj;
                if (!ob2Var.q0) {
                    String obj2 = ob2Var.b.getText().toString();
                    jg1 jg1Var2 = ob2Var.S;
                    if (jg1Var2 != null) {
                        jg1Var2.b(obj2);
                    }
                    ob2Var.k0(obj2);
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

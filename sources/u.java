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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        ib ibVar;
        int i;
        f5b f5bVar;
        int i2;
        int i3;
        ArrayList arrayList;
        int[] iArr;
        int i4;
        int i5;
        int currentTop;
        int currentTop2;
        sja sjaVar;
        sja sjaVar2;
        sja sjaVar3;
        byte b = 4;
        r15 = false;
        boolean z = false;
        int i6 = 0;
        r15 = false;
        r15 = false;
        boolean z2 = false;
        byte b2 = 1;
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
                lc lcVar = (lc) this.b;
                lcVar.g2.setVisibility((editable == null || editable.length() == 0) ? 0 : 8);
                lcVar.Y0(false);
                lcVar.Z0();
                break;
            case 3:
                String trim = editable.toString().trim();
                dd ddVar = ((zc) this.b).w;
                if (!TextUtils.equals(trim, ddVar.K)) {
                    ddVar.K = trim;
                    pm.r(ddVar.U);
                    pm.i3(ddVar.U, 300L);
                    break;
                }
                break;
            case 4:
                l lVar = (l) this.b;
                if (lVar.l0.d0 && (ibVar = lVar.m0) != null) {
                    ibVar.setInput(editable != null ? editable.toString() : null);
                    break;
                }
                break;
            case 5:
                du0 du0Var = (du0) this.b;
                qt0 qt0Var = du0Var.w0;
                i = ((e) du0Var).currentAccount;
                wrd h = nu0.g(i).h(du0Var.b, false);
                long j = h == null ? 0L : h.status.available_balance.amount;
                long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
                du0Var.c0 = parseLong;
                if (parseLong > j) {
                    du0Var.c0 = j;
                    du0Var.a0 = true;
                    du0Var.d0.setText(Long.toString(j));
                    yc ycVar = du0Var.d0;
                    ycVar.setSelection(ycVar.getText().length());
                    du0Var.a0 = false;
                }
                du0Var.b0 = du0Var.c0 == j;
                pm.r(qt0Var);
                qt0Var.run();
                if (!du0Var.a0) {
                    du0Var.b0 = false;
                    break;
                }
                break;
            case 6:
                oc1 oc1Var = (oc1) this.b;
                if (oc1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                oc1Var.F(z2);
                break;
            case 7:
                gd1 gd1Var = (gd1) this.b;
                if (!gd1Var.K0 && gd1Var.J0 && (f5bVar = gd1Var.H0) != null) {
                    f5bVar.c = new SpannableStringBuilder(editable);
                    f5b f5bVar2 = gd1Var.H0;
                    long[] jArr = j5b.S;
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
                    int[] iArr2 = f5bVar2.d;
                    boolean z3 = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? f5bVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? f5bVar2.b : iArr2[iArr2.length - 1]);
                    int[] iArr3 = new int[size << 2];
                    while (i6 < size) {
                        int i9 = i6 << 2;
                        int i10 = i6 << 1;
                        iArr3[i9] = ((Integer) arrayList2.get(i10)).intValue();
                        iArr3[i9 + 1] = ((Integer) arrayList2.get(i10 + b2)).intValue();
                        int i11 = i9 + 2;
                        if (z3) {
                            i3 = iArr2[i11];
                            i2 = i9;
                        } else {
                            i2 = i9;
                            i3 = (int) ((((max - j2) * i6) / size) + j2);
                        }
                        iArr3[i11] = i3;
                        int i12 = i2 + 3;
                        if (z3) {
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
                    f5bVar2.d = iArr3;
                    gd1Var.H0.e = true;
                    break;
                }
                break;
            case 8:
                sf1 sf1Var = ((mf1) this.b).c;
                if (sf1Var.r.startsWith("@")) {
                    sf1Var.r = sf1Var.r.substring(1);
                }
                if (sf1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i5 = ((e) sf1Var).currentAccount;
                    sb.append(rd7.w1(i5).S2);
                    sb.append("/");
                    sb.append(sf1Var.r);
                    String sb2 = sb.toString();
                    String a0 = md6.a0("UsernameHelpLink", null, 2131743010, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new q1(b2, sb2, sf1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 9:
                zj1 zj1Var = (zj1) this.b;
                gj1 gj1Var = zj1Var.i1;
                yc ycVar2 = zj1Var.R0;
                if (!zj1Var.O0) {
                    long parseLong2 = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
                    zj1Var.Q0 = parseLong2;
                    long j3 = zj1Var.G0.amount;
                    if (parseLong2 > j3) {
                        zj1Var.Q0 = j3;
                        zj1Var.O0 = true;
                        ycVar2.setText(Long.toString(j3));
                        ycVar2.setSelection(ycVar2.getText().length());
                        zj1Var.O0 = false;
                    }
                    zj1Var.P0 = zj1Var.Q0 == zj1Var.G0.amount;
                    pm.r(gj1Var);
                    gj1Var.run();
                    zj1Var.P0 = false;
                    break;
                }
                break;
            case 10:
                TextUtils.isEmpty(((p12) this.b).S);
                ((p12) this.b).S = editable.toString().trim();
                pm.r(((p12) this.b).p0);
                if (!TextUtils.isEmpty(((p12) this.b).S)) {
                    p12 p12Var = (p12) this.b;
                    String str = p12Var.S;
                    p12Var.o0 = str != null && str.length() >= 0;
                    p12 p12Var2 = (p12) this.b;
                    if (!TextUtils.equals(p12Var2.n0, p12Var2.S)) {
                        ((p12) this.b).d0.clear();
                        p12 p12Var3 = (p12) this.b;
                        p12Var3.q0 = 0;
                        p12Var3.r0 = false;
                    }
                    pm.i3(((p12) this.b).p0, 1500L);
                }
                pm.r(((p12) this.b).u0);
                if (!TextUtils.isEmpty(((p12) this.b).S)) {
                    p12 p12Var4 = (p12) this.b;
                    String str2 = p12Var4.S;
                    p12Var4.B0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty((String) rd7.w1(((p12) this.b).d.Q2).r4.X.g)) ? false : true;
                    p12 p12Var5 = (p12) this.b;
                    if (!TextUtils.equals(p12Var5.t0, p12Var5.S)) {
                        ((p12) this.b).e0.clear();
                        ((p12) this.b).v0 = false;
                    }
                    pm.i3(((p12) this.b).u0, 1500L);
                }
                ((p12) this.b).h0();
                break;
            case 11:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                s22 s22Var = (s22) this.b;
                if (isEmpty) {
                    d89 adapter = s22Var.O.getAdapter();
                    s22 s22Var2 = (s22) this.b;
                    if (adapter != s22Var2.T) {
                        currentTop = s22Var2.getCurrentTop();
                        ((s22) this.b).V.setText(md6.M0(2131747759, null));
                        ((s22) this.b).V.c();
                        s22 s22Var3 = (s22) this.b;
                        s22Var3.O.setAdapter(s22Var3.T);
                        ((s22) this.b).T.f();
                        if (currentTop > 0) {
                            ((s22) this.b).P.g1(0, -currentTop);
                        }
                    }
                } else {
                    q24 q24Var = s22Var.V;
                    if (q24Var != null) {
                        q24Var.setText(md6.M0(2131747703, null));
                    }
                }
                o22 o22Var = ((s22) this.b).U;
                if (o22Var != null) {
                    if (((n22) o22Var.n) != null) {
                        Utilities.g.a((n22) o22Var.n);
                        o22Var.n = null;
                    }
                    int i13 = o22Var.f + 1;
                    o22Var.f = i13;
                    kp3 kp3Var = Utilities.g;
                    n22 n22Var = new n22(o22Var, obj, i13, r15);
                    o22Var.n = n22Var;
                    kp3Var.c(n22Var, 300L);
                    break;
                }
                break;
            case 12:
                ((w32) this.b).x0();
                break;
            case 13:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                x62 x62Var = (x62) this.b;
                pv pvVar = x62Var.O;
                q24 q24Var2 = x62Var.T;
                u62 u62Var = x62Var.R;
                if (isEmpty2) {
                    if (pvVar.getAdapter() != u62Var) {
                        currentTop2 = x62Var.getCurrentTop();
                        q24Var2.c();
                        pvVar.setAdapter(u62Var);
                        u62Var.f();
                        if (currentTop2 > 0) {
                            x62Var.P.g1(0, -currentTop2);
                        }
                    }
                } else if (q24Var2 != null) {
                    q24Var2.setText(md6.M0(2131747703, null));
                }
                v62 v62Var = x62Var.S;
                if (v62Var != null) {
                    x62 x62Var2 = (x62) v62Var.h;
                    pv pvVar2 = x62Var2.O;
                    ArrayList arrayList3 = (ArrayList) v62Var.e;
                    arrayList3.clear();
                    v62Var.f = obj2;
                    String N3 = pm.N3(obj2);
                    if (N3.startsWith("/")) {
                        N3 = N3.substring(1);
                    }
                    ArrayList arrayList4 = p29.f(yhf.w0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        o29 o29Var = (o29) arrayList4.get(i14);
                        if (!p29.g(o29Var.b)) {
                            String N32 = pm.N3(o29Var.b);
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                arrayList3.add(o29Var);
                            }
                        }
                    }
                    d89 adapter2 = pvVar2.getAdapter();
                    v62 v62Var2 = x62Var2.S;
                    if (adapter2 != v62Var2) {
                        pvVar2.setAdapter(v62Var2);
                    }
                    v62Var.f();
                    break;
                }
                break;
            case 14:
                b92 b92Var = (b92) this.b;
                b92Var.r.j(5L, b92Var.w.getText().toString(), null, null);
                id0 id0Var = b92Var.e;
                if (id0Var != null) {
                    id0Var.invalidate();
                    break;
                }
                break;
            case 15:
                ((m92) this.b).h0();
                break;
            case 16:
                gd2 gd2Var = (gd2) this.b;
                hd2 hd2Var = (hd2) gd2Var.f;
                if (!gd2Var.e) {
                    hd2Var.W = editable.toString();
                    z89 N = hd2Var.b.N(hd2Var.y0);
                    if (N != null) {
                        hd2Var.z0(N.a);
                        break;
                    }
                }
                break;
            case 17:
                ag2 ag2Var = (ag2) this.b;
                ag2Var.y = false;
                tf2 tf2Var = ag2Var.J;
                pm.r(tf2Var);
                if (TextUtils.isEmpty(ag2Var.f.getText())) {
                    ag2Var.H = null;
                    ag2Var.d.b();
                } else {
                    ag2Var.y = true;
                    pm.i3(tf2Var, 800L);
                }
                ag2Var.c.j3.O(true);
                ag2Var.m0();
                break;
            case 18:
                break;
            case 19:
                ((kn2) this.b).e0();
                break;
            case 20:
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
                    xc4.g(e, true);
                    return;
                }
            case 21:
                zx2 zx2Var = (zx2) this.b;
                zx2Var.O0();
                zx2Var.W1 = editable.toString();
                zx2Var.X1.O(true);
                break;
            case 22:
                on3 on3Var = (on3) this.b;
                if (!on3Var.P) {
                    byte b3 = on3Var.r;
                    if (b3 == 1) {
                        on3Var.R = on3Var.Q.length();
                        on3Var.L = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z = true;
                        }
                        on3Var.S = z;
                        break;
                    } else if (b3 == 3 && TextUtils.isEmpty(editable)) {
                        on3Var.n();
                        break;
                    }
                }
                break;
            case 23:
                ou3 ou3Var = (ou3) this.b;
                if (ou3Var.b2 != ou3Var.getLineCount()) {
                    if (!ou3Var.c2 && ou3Var.getMeasuredWidth() > 0) {
                        ou3Var.H(ou3Var.b2, ou3Var.getLineCount());
                    }
                    ou3Var.b2 = ou3Var.getLineCount();
                    break;
                }
                break;
            case 24:
                ((fb7) this.b).run();
                break;
            case 25:
                lx3 lx3Var = (lx3) this.b;
                ImageView imageView = lx3Var.r;
                n7 n7Var = lx3Var.e;
                if (!lx3Var.s) {
                    lx3Var.d(false);
                    String obj4 = n7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj4) ? null : obj4;
                    qjf qjfVar = lx3Var.x;
                    if (qjfVar != null) {
                        qjfVar.a(str3, -1);
                    }
                    kx3 kx3Var = lx3Var.h;
                    if (kx3Var != null) {
                        kx3Var.R1(null);
                        lx3Var.h.S1(TextUtils.isEmpty(obj4), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        q33 q33Var = q33.h;
                        translationX.setInterpolator(q33Var).start();
                        if (imageView != null && lx3Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            lx3Var.n = !lx3Var.n;
                            imageView.animate().cancel();
                            if (lx3Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(lx3Var.n ? 1.0f : 0.7f).scaleY(lx3Var.n ? 1.0f : 0.7f).alpha(lx3Var.n ? 1.0f : 0.0f).withEndAction(new mw3(this, b)).setInterpolator(q33Var).setDuration(320L).setStartDelay(lx3Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 26:
                yz3 yz3Var = (yz3) this.b;
                yz3Var.g(false);
                r14 r14Var = yz3Var.d;
                String obj5 = r14Var.getText().toString();
                yz3Var.b(obj5, true);
                s14 s14Var = yz3Var.r;
                if (s14Var != null) {
                    s14Var.R1(null);
                    s14Var.S1(TextUtils.isEmpty(obj5), true);
                }
                yz3Var.f(!TextUtils.isEmpty(obj5));
                if (r14Var != null) {
                    r14Var.clearAnimation();
                    r14Var.animate().translationX(0.0f).setInterpolator(q33.h).start();
                }
                yz3Var.c(false);
                break;
            case 27:
                o34 o34Var = ((p34) this.b).c;
                if (o34Var != null) {
                    String trim2 = editable.toString().trim();
                    op0 op0Var = ((gp0) o34Var).a;
                    op0Var.p2 = trim2;
                    op0Var.b1(false, false);
                    op0Var.b1(true, true);
                    break;
                }
                break;
            case 28:
                fg4 fg4Var = (fg4) ((z71) this.b).f;
                if (!TextUtils.equals(editable, fg4Var.x)) {
                    fg4Var.n = !TextUtils.isEmpty(editable);
                    fg4Var.x = pn.onlyEmojiSpans(editable);
                    yf4 yf4Var = fg4Var.M;
                    if (yf4Var != null) {
                        yf4Var.e(pn.cloneSpans(fg4Var.x, -1, yf4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    zf4 zf4Var = fg4Var.N;
                    if (zf4Var != null) {
                        zf4Var.r.setText(fg4.v0(fg4Var.x) ? md6.M0(fg4Var.y ? 2131750658 : 2131750657, null) : null);
                    }
                    if (fg4Var.s && TextUtils.isEmpty(fg4Var.x)) {
                        sjaVar3 = ((e) fg4Var).simpleActionBar;
                        sjaVar3.setTitle(md6.M0(2131750651, null));
                    } else {
                        sjaVar = ((e) fg4Var).simpleActionBar;
                        CharSequence charSequence = fg4Var.x;
                        sjaVar2 = ((e) fg4Var).simpleActionBar;
                        sjaVar.setTitle(pn.cloneSpans(charSequence, -1, sjaVar2.getTitleFontMetricsInt()));
                    }
                }
                fg4Var.t0(true);
                break;
            default:
                br4 br4Var = (br4) this.b;
                if (!br4Var.K.isEmpty() && editable.length() > 0 && br4Var.N >= 0) {
                    br4Var.N = -1;
                    br4Var.f();
                }
                br4Var.b();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                mf1 mf1Var = (mf1) obj;
                sf1 sf1Var = mf1Var.c;
                String str = sf1Var.r;
                sf1Var.r = charSequence == null ? "" : charSequence.toString();
                sf1 sf1Var2 = mf1Var.c;
                of1 of1Var = sf1Var2.I;
                if (of1Var != null && str != null) {
                    of1Var.b(sf1Var2.r);
                    break;
                }
                break;
            case 18:
                kj2 kj2Var = (kj2) obj;
                kj2Var.b2 = charSequence.length() != 0;
                kj2Var.Z1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                kj2Var.e2 = ofFloat;
                ofFloat.addUpdateListener(new ds1(kj2Var, (byte) 16));
                boolean z = kj2Var.b2;
                ValueAnimator valueAnimator = kj2Var.e2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    b50.p(1.5f, valueAnimator);
                    kj2Var.e2.setDuration(350L);
                }
                kj2Var.e2.start();
                kj2Var.m();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                t7 t7Var = (t7) obj;
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.l(t7Var.e);
                }
                t7Var.k();
                if (!t7Var.k0.isEmpty() && !TextUtils.isEmpty(t7Var.e.getText()) && t7Var.l0 >= 0) {
                    t7Var.l0 = -1;
                    t7Var.F();
                    break;
                }
                break;
            case 8:
                mf1 mf1Var = (mf1) obj;
                sf1 sf1Var = mf1Var.c;
                String str = sf1Var.r;
                sf1Var.r = charSequence == null ? "" : charSequence.toString();
                sf1 sf1Var2 = mf1Var.c;
                of1 of1Var = sf1Var2.I;
                if (of1Var != null && str != null) {
                    of1Var.b(sf1Var2.r);
                }
                if (!sf1Var.n) {
                    sf1Var.i0(sf1Var.r);
                    break;
                }
                break;
            case 15:
                m92 m92Var = (m92) obj;
                if (!m92Var.q0) {
                    String obj2 = m92Var.b.getText().toString();
                    of1 of1Var2 = m92Var.S;
                    if (of1Var2 != null) {
                        of1Var2.b(obj2);
                    }
                    m92Var.i0(obj2);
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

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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        shb shbVar;
        int i2;
        int i3;
        ArrayList arrayList;
        int[] iArr;
        int i4;
        int i5;
        int currentTop;
        int currentTop2;
        cva cvaVar;
        cva cvaVar2;
        cva cvaVar3;
        byte b = 3;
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
                if (oVar.i0.a0 && (ibVar = oVar.j0) != null) {
                    ibVar.setInput(editable != null ? editable.toString() : null);
                    break;
                }
                break;
            case 2:
                ju0 ju0Var = (ju0) this.b;
                vt0 vt0Var = ju0Var.t0;
                i = ((e) ju0Var).currentAccount;
                TLRPC.TL_payments_starsRevenueStats h = tu0.g(i).h(ju0Var.b, false);
                long j = h == null ? 0L : h.status.available_balance.amount;
                long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
                ju0Var.Z = parseLong;
                if (parseLong > j) {
                    ju0Var.Z = j;
                    z = true;
                    ju0Var.X = true;
                    ju0Var.a0.setText(Long.toString(j));
                    gu0 gu0Var = ju0Var.a0;
                    gu0Var.setSelection(gu0Var.getText().length());
                    ju0Var.X = false;
                } else {
                    z = true;
                }
                ju0Var.Y = ju0Var.Z == j ? z : false;
                bm.r(vt0Var);
                vt0Var.run();
                if (!ju0Var.X) {
                    ju0Var.Y = false;
                    break;
                }
                break;
            case 3:
                hd1 hd1Var = (hd1) this.b;
                if (hd1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                hd1Var.F(z2);
                break;
            case 4:
                yd1 yd1Var = (yd1) this.b;
                if (!yd1Var.H0 && yd1Var.G0 && (shbVar = yd1Var.E0) != null) {
                    shbVar.c = new SpannableStringBuilder(editable);
                    shb shbVar2 = yd1Var.E0;
                    long[] jArr = vhb.K;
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
                    int[] iArr2 = shbVar2.d;
                    Object[] objArr = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? shbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? shbVar2.b : iArr2[iArr2.length - 1]);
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
                    shbVar2.d = iArr3;
                    yd1Var.E0.e = true;
                    break;
                }
                break;
            case 5:
                ig1 ig1Var = ((cg1) this.b).c;
                if (ig1Var.r.startsWith("@")) {
                    ig1Var.r = ig1Var.r.substring(1);
                }
                if (ig1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i5 = ((e) ig1Var).currentAccount;
                    sb.append(mj7.s1(i5).P2);
                    sb.append("/");
                    sb.append(ig1Var.r);
                    String sb2 = sb.toString();
                    String a0 = ii6.a0("UsernameHelpLink", null, 2131743217, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1(b2, sb2, ig1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 6:
                TextUtils.isEmpty(((l32) this.b).P);
                ((l32) this.b).P = editable.toString().trim();
                bm.r(((l32) this.b).m0);
                if (!TextUtils.isEmpty(((l32) this.b).P)) {
                    l32 l32Var = (l32) this.b;
                    String str = l32Var.P;
                    l32Var.l0 = str != null && str.length() >= 0;
                    l32 l32Var2 = (l32) this.b;
                    if (!TextUtils.equals(l32Var2.k0, l32Var2.P)) {
                        ((l32) this.b).a0.clear();
                        l32 l32Var3 = (l32) this.b;
                        l32Var3.n0 = 0;
                        l32Var3.o0 = false;
                    }
                    bm.g3(((l32) this.b).m0, 1500L);
                }
                bm.r(((l32) this.b).r0);
                if (!TextUtils.isEmpty(((l32) this.b).P)) {
                    l32 l32Var4 = (l32) this.b;
                    String str2 = l32Var4.P;
                    l32Var4.y0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty(mj7.s1(((l32) this.b).d.N2).n4.S.f)) ? false : true;
                    l32 l32Var5 = (l32) this.b;
                    if (!TextUtils.equals(l32Var5.q0, l32Var5.P)) {
                        ((l32) this.b).b0.clear();
                        ((l32) this.b).s0 = false;
                    }
                    bm.g3(((l32) this.b).r0, 1500L);
                }
                ((l32) this.b).h0();
                break;
            case 7:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                o42 o42Var = (o42) this.b;
                if (isEmpty) {
                    jg9 adapter = o42Var.L.getAdapter();
                    o42 o42Var2 = (o42) this.b;
                    if (adapter != o42Var2.Q) {
                        currentTop = o42Var2.getCurrentTop();
                        ((o42) this.b).S.setText(ii6.M0(2131747869, null));
                        ((o42) this.b).S.c();
                        o42 o42Var3 = (o42) this.b;
                        o42Var3.L.setAdapter(o42Var3.Q);
                        ((o42) this.b).Q.f();
                        if (currentTop > 0) {
                            ((o42) this.b).M.g1(0, -currentTop);
                        }
                    }
                } else {
                    c64 c64Var = o42Var.S;
                    if (c64Var != null) {
                        c64Var.setText(ii6.M0(2131747813, null));
                    }
                }
                k42 k42Var = ((o42) this.b).R;
                if (k42Var != null) {
                    if (k42Var.f != null) {
                        Utilities.g.a(k42Var.f);
                        k42Var.f = null;
                    }
                    int i13 = k42Var.h + 1;
                    k42Var.h = i13;
                    tr3 tr3Var = Utilities.g;
                    j42 j42Var = new j42(k42Var, obj, i13, false ? (byte) 1 : (byte) 0);
                    k42Var.f = j42Var;
                    tr3Var.c(j42Var, 300L);
                    break;
                }
                break;
            case 8:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                a92 a92Var = (a92) this.b;
                cv cvVar = a92Var.L;
                c64 c64Var2 = a92Var.Q;
                x82 x82Var = a92Var.O;
                if (isEmpty2) {
                    if (cvVar.getAdapter() != x82Var) {
                        currentTop2 = a92Var.getCurrentTop();
                        c64Var2.c();
                        cvVar.setAdapter(x82Var);
                        x82Var.f();
                        if (currentTop2 > 0) {
                            a92Var.M.g1(0, -currentTop2);
                        }
                    }
                } else if (c64Var2 != null) {
                    c64Var2.setText(ii6.M0(2131747813, null));
                }
                y82 y82Var = a92Var.P;
                if (y82Var != null) {
                    a92 a92Var2 = y82Var.f;
                    cv cvVar2 = a92Var2.L;
                    ArrayList arrayList3 = y82Var.d;
                    arrayList3.clear();
                    y82Var.e = obj2;
                    String L3 = bm.L3(obj2);
                    if (L3.startsWith("/")) {
                        L3 = L3.substring(1);
                    }
                    ArrayList arrayList4 = ea9.f(glc.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        da9 da9Var = (da9) arrayList4.get(i14);
                        if (!ea9.g(da9Var.b)) {
                            String L32 = bm.L3(da9Var.b);
                            if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                arrayList3.add(da9Var);
                            }
                        }
                    }
                    jg9 adapter2 = cvVar2.getAdapter();
                    y82 y82Var2 = a92Var2.P;
                    if (adapter2 != y82Var2) {
                        cvVar2.setAdapter(y82Var2);
                    }
                    y82Var.f();
                    break;
                }
                break;
            case 9:
                fb2 fb2Var = (fb2) this.b;
                fb2Var.r.j(5L, fb2Var.w.getText().toString(), null, null);
                vc0 vc0Var = fb2Var.e;
                if (vc0Var != null) {
                    vc0Var.invalidate();
                    break;
                }
                break;
            case 10:
                ((ub2) this.b).c0();
                break;
            case 11:
                wf2 wf2Var = (wf2) this.b;
                xf2 xf2Var = wf2Var.e;
                if (!wf2Var.d) {
                    xf2Var.T = editable.toString();
                    fh9 M = xf2Var.b.M(xf2Var.v0);
                    if (M != null) {
                        xf2Var.s0(M.a);
                        break;
                    }
                }
                break;
            case 12:
                wi2 wi2Var = (wi2) this.b;
                wi2Var.y = false;
                pi2 pi2Var = wi2Var.G;
                bm.r(pi2Var);
                if (TextUtils.isEmpty(wi2Var.f.getText())) {
                    wi2Var.E = null;
                    wi2Var.d.b();
                } else {
                    wi2Var.y = true;
                    bm.g3(pi2Var, 800L);
                }
                wi2Var.c.h3.O(true);
                wi2Var.h0();
                break;
            case 14:
                ((iq2) this.b).a0();
                break;
            case 15:
                i13 i13Var = (i13) this.b;
                i13Var.N0();
                i13Var.T1 = editable.toString();
                i13Var.U1.O(true);
                break;
            case 16:
                zp3 zp3Var = (zp3) this.b;
                if (!zp3Var.M) {
                    byte b3 = zp3Var.r;
                    if (b3 == 1) {
                        zp3Var.O = zp3Var.N.length();
                        zp3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z3 = true;
                        }
                        zp3Var.P = z3;
                        break;
                    } else if (b3 == 3 && TextUtils.isEmpty(editable)) {
                        zp3Var.o();
                        break;
                    }
                }
                break;
            case 17:
                yw3 yw3Var = (yw3) this.b;
                if (yw3Var.Y1 != yw3Var.getLineCount()) {
                    if (!yw3Var.Z1 && yw3Var.getMeasuredWidth() > 0) {
                        yw3Var.H(yw3Var.Y1, yw3Var.getLineCount());
                    }
                    yw3Var.Y1 = yw3Var.getLineCount();
                    break;
                }
                break;
            case 18:
                ((jh7) this.b).run();
                break;
            case 19:
                uz3 uz3Var = (uz3) this.b;
                ImageView imageView = uz3Var.r;
                n7 n7Var = uz3Var.e;
                if (!uz3Var.s) {
                    uz3Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj3) ? null : obj3;
                    smc smcVar = uz3Var.x;
                    if (smcVar != null) {
                        smcVar.a(str3, -1);
                    }
                    tz3 tz3Var = uz3Var.h;
                    if (tz3Var != null) {
                        tz3Var.P1(null);
                        uz3Var.h.Q1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        f73 f73Var = f73.h;
                        translationX.setInterpolator(f73Var).start();
                        if (imageView != null && uz3Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            uz3Var.n = !uz3Var.n;
                            imageView.animate().cancel();
                            if (uz3Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(uz3Var.n ? 1.0f : 0.7f).scaleY(uz3Var.n ? 1.0f : 0.7f).alpha(uz3Var.n ? 1.0f : 0.0f).withEndAction(new wy3(this, b)).setInterpolator(f73Var).setDuration(320L).setStartDelay(uz3Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 20:
                d54 d54Var = (d54) this.b;
                d54Var.g(false);
                b54 b54Var = d54Var.d;
                String obj4 = b54Var.getText().toString();
                d54Var.b(obj4, true);
                c54 c54Var = d54Var.r;
                if (c54Var != null) {
                    c54Var.P1(null);
                    c54Var.Q1(TextUtils.isEmpty(obj4), true);
                }
                d54Var.f(!TextUtils.isEmpty(obj4));
                if (b54Var != null) {
                    b54Var.clearAnimation();
                    b54Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                }
                d54Var.c(false);
                break;
            case 21:
                y64 y64Var = ((z64) this.b).c;
                if (y64Var != null) {
                    String trim = editable.toString().trim();
                    jp0 jp0Var = ((bp0) y64Var).a;
                    jp0Var.m2 = trim;
                    jp0Var.a1(false, false);
                    jp0Var.a1(true, true);
                    break;
                }
                break;
            case 22:
                nj4 nj4Var = ((kj4) this.b).e;
                if (!TextUtils.equals(editable, nj4Var.x)) {
                    nj4Var.n = !TextUtils.isEmpty(editable);
                    nj4Var.x = bn.onlyEmojiSpans(editable);
                    cj4 cj4Var = nj4Var.J;
                    if (cj4Var != null) {
                        cj4Var.e(bn.cloneSpans(nj4Var.x, -1, cj4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    dj4 dj4Var = nj4Var.K;
                    if (dj4Var != null) {
                        dj4Var.r.setText(nj4.o0(nj4Var.x) ? ii6.M0(nj4Var.y ? 2131750694 : 2131750693, null) : null);
                    }
                    if (nj4Var.s && TextUtils.isEmpty(nj4Var.x)) {
                        cvaVar3 = ((e) nj4Var).simpleActionBar;
                        cvaVar3.setTitle(ii6.M0(2131750687, null));
                    } else {
                        cvaVar = ((e) nj4Var).simpleActionBar;
                        CharSequence charSequence = nj4Var.x;
                        cvaVar2 = ((e) nj4Var).simpleActionBar;
                        cvaVar.setTitle(bn.cloneSpans(charSequence, -1, cvaVar2.getTitleFontMetricsInt()));
                    }
                }
                nj4Var.m0(true);
                break;
            case 23:
                pu4 pu4Var = (pu4) this.b;
                if (!pu4Var.H.isEmpty() && editable.length() > 0 && pu4Var.K >= 0) {
                    pu4Var.K = -1;
                    pu4Var.f();
                }
                pu4Var.b();
                break;
            case 24:
                String lowerCase = editable.toString().trim().toLowerCase();
                z05 z05Var = (z05) this.b;
                if (!lowerCase.equals(z05Var.u1)) {
                    char c = z05Var.I1 > 0 ? (char) 0 : (char) 1;
                    z05Var.u1 = lowerCase;
                    z05Var.z0();
                    ob6 ob6Var = z05Var.G1;
                    if (ob6Var != null) {
                        int i15 = z05Var.C1;
                        if (c == 0) {
                            i15 -= z05Var.I1;
                        }
                        ob6Var.g1(0, -i15);
                        break;
                    }
                }
                break;
            case 25:
                j15 j15Var = (j15) this.b;
                j15Var.y = editable.toString();
                a15 a15Var = j15Var.J;
                bm.r(a15Var);
                bm.g3(a15Var, 250L);
                j15Var.m();
                break;
            case 26:
                cj5 cj5Var = (cj5) this.b;
                if (cj5Var.f.r.length() != 0) {
                    aj5 aj5Var = cj5Var.w;
                    boolean z4 = aj5Var.n;
                    if (!z4) {
                        cj5Var.U = true;
                        cj5Var.T = true;
                        if (!z4) {
                            aj5Var.n = true;
                            aj5Var.f();
                        }
                        cj5Var.n.setFastScrollVisible(false);
                        cj5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    cj5Var.w.L(cj5Var.f.r.getText().toString());
                    cj5Var.s.e(true, false);
                    break;
                } else {
                    cj5Var.U = false;
                    cj5Var.T = false;
                    aj5 aj5Var2 = cj5Var.w;
                    if (aj5Var2.n) {
                        aj5Var2.n = false;
                        aj5Var2.f();
                    }
                    cj5Var.w.L(null);
                    cj5Var.n.setFastScrollVisible(true);
                    cj5Var.n.setVerticalScrollBarEnabled(false);
                    cj5Var.v0(0);
                    break;
                }
            case 27:
                ((hj5) this.b).w.a(editable.length() > 0, true);
                break;
            case 28:
                nj6 nj6Var = (nj6) this.b;
                if (!nj6Var.c) {
                    nj6Var.E = false;
                    nj6Var.y = editable.toString();
                    nj6Var.a0(true);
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
                cg1 cg1Var = (cg1) obj;
                ig1 ig1Var = cg1Var.c;
                String str = ig1Var.r;
                ig1Var.r = charSequence == null ? "" : charSequence.toString();
                ig1 ig1Var2 = cg1Var.c;
                eg1 eg1Var = ig1Var2.F;
                if (eg1Var != null && str != null) {
                    eg1Var.b(ig1Var2.r);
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
                jm2 jm2Var = (jm2) obj;
                jm2Var.Y1 = charSequence.length() != 0;
                jm2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                jm2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new h02(jm2Var, (byte) 14));
                boolean z = jm2Var.Y1;
                ValueAnimator valueAnimator = jm2Var.b2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    o40.p(1.5f, valueAnimator);
                    jm2Var.b2.setDuration(350L);
                }
                jm2Var.b2.start();
                jm2Var.m();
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
                yl6 yl6Var = (yl6) obj;
                sl6 sl6Var = yl6Var.T;
                if (yl6Var.S) {
                    yl6Var.removeCallbacks(sl6Var);
                    sl6Var.run();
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
                p7 p7Var = t7Var.I;
                if (p7Var != null) {
                    p7Var.l(t7Var.e);
                }
                t7Var.k();
                if (!t7Var.h0.isEmpty() && !TextUtils.isEmpty(t7Var.e.getText()) && t7Var.i0 >= 0) {
                    t7Var.i0 = -1;
                    t7Var.E();
                    break;
                }
                break;
            case 5:
                cg1 cg1Var = (cg1) obj;
                ig1 ig1Var = cg1Var.c;
                String str = ig1Var.r;
                ig1Var.r = charSequence == null ? "" : charSequence.toString();
                ig1 ig1Var2 = cg1Var.c;
                eg1 eg1Var = ig1Var2.F;
                if (eg1Var != null && str != null) {
                    eg1Var.b(ig1Var2.r);
                }
                if (!ig1Var.n) {
                    ig1Var.d0(ig1Var.r);
                    break;
                }
                break;
            case 10:
                ub2 ub2Var = (ub2) obj;
                if (!ub2Var.n0) {
                    String obj2 = ub2Var.b.getText().toString();
                    eg1 eg1Var2 = ub2Var.P;
                    if (eg1Var2 != null) {
                        eg1Var2.b(obj2);
                    }
                    ub2Var.d0(obj2);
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

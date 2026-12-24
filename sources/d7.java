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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        tjb tjbVar;
        int i2;
        int i3;
        ArrayList arrayList;
        int[] iArr;
        int i4;
        int i5;
        int currentTop;
        int currentTop2;
        dxa dxaVar;
        dxa dxaVar2;
        dxa dxaVar3;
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
                if (oVar.i0.a0 && (ibVar = oVar.j0) != null) {
                    ibVar.setInput(editable != null ? editable.toString() : null);
                    break;
                }
                break;
            case 2:
                fu0 fu0Var = (fu0) this.b;
                rt0 rt0Var = fu0Var.t0;
                i = ((e) fu0Var).currentAccount;
                TLRPC.TL_payments_starsRevenueStats h = pu0.g(i).h(fu0Var.b, false);
                long j = h == null ? 0L : h.status.available_balance.amount;
                long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
                fu0Var.Z = parseLong;
                if (parseLong > j) {
                    fu0Var.Z = j;
                    z = true;
                    fu0Var.X = true;
                    fu0Var.a0.setText(Long.toString(j));
                    cu0 cu0Var = fu0Var.a0;
                    cu0Var.setSelection(cu0Var.getText().length());
                    fu0Var.X = false;
                } else {
                    z = true;
                }
                fu0Var.Y = fu0Var.Z == j ? z : false;
                bm.r(rt0Var);
                rt0Var.run();
                if (!fu0Var.X) {
                    fu0Var.Y = false;
                    break;
                }
                break;
            case 3:
                ed1 ed1Var = (ed1) this.b;
                if (ed1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                ed1Var.F(z2);
                break;
            case 4:
                vd1 vd1Var = (vd1) this.b;
                if (!vd1Var.H0 && vd1Var.G0 && (tjbVar = vd1Var.E0) != null) {
                    tjbVar.c = new SpannableStringBuilder(editable);
                    tjb tjbVar2 = vd1Var.E0;
                    long[] jArr = wjb.L;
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
                    int[] iArr2 = tjbVar2.d;
                    Object[] objArr = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? tjbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? tjbVar2.b : iArr2[iArr2.length - 1]);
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
                    tjbVar2.d = iArr3;
                    vd1Var.E0.e = true;
                    break;
                }
                break;
            case 5:
                fg1 fg1Var = ((zf1) this.b).c;
                if (fg1Var.r.startsWith("@")) {
                    fg1Var.r = fg1Var.r.substring(1);
                }
                if (fg1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i5 = ((e) fg1Var).currentAccount;
                    sb.append(pk7.u1(i5).P2);
                    sb.append("/");
                    sb.append(fg1Var.r);
                    String sb2 = sb.toString();
                    String a0 = wi6.a0("UsernameHelpLink", null, 2131743136, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1(b, sb2, fg1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 6:
                TextUtils.isEmpty(((e32) this.b).P);
                ((e32) this.b).P = editable.toString().trim();
                bm.r(((e32) this.b).m0);
                if (!TextUtils.isEmpty(((e32) this.b).P)) {
                    e32 e32Var = (e32) this.b;
                    String str = e32Var.P;
                    e32Var.l0 = str != null && str.length() >= 0;
                    e32 e32Var2 = (e32) this.b;
                    if (!TextUtils.equals(e32Var2.k0, e32Var2.P)) {
                        ((e32) this.b).a0.clear();
                        e32 e32Var3 = (e32) this.b;
                        e32Var3.n0 = 0;
                        e32Var3.o0 = false;
                    }
                    bm.h3(((e32) this.b).m0, 1500L);
                }
                bm.r(((e32) this.b).r0);
                if (!TextUtils.isEmpty(((e32) this.b).P)) {
                    e32 e32Var4 = (e32) this.b;
                    String str2 = e32Var4.P;
                    e32Var4.y0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty(pk7.u1(((e32) this.b).d.N2).n4.X.f)) ? false : true;
                    e32 e32Var5 = (e32) this.b;
                    if (!TextUtils.equals(e32Var5.q0, e32Var5.P)) {
                        ((e32) this.b).b0.clear();
                        ((e32) this.b).s0 = false;
                    }
                    bm.h3(((e32) this.b).r0, 1500L);
                }
                ((e32) this.b).g0();
                break;
            case 7:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                i42 i42Var = (i42) this.b;
                if (isEmpty) {
                    gi9 adapter = i42Var.L.getAdapter();
                    i42 i42Var2 = (i42) this.b;
                    if (adapter != i42Var2.Q) {
                        currentTop = i42Var2.getCurrentTop();
                        ((i42) this.b).S.setText(wi6.M0(2131747820, null));
                        ((i42) this.b).S.c();
                        i42 i42Var3 = (i42) this.b;
                        i42Var3.L.setAdapter(i42Var3.Q);
                        ((i42) this.b).Q.f();
                        if (currentTop > 0) {
                            ((i42) this.b).M.g1(0, -currentTop);
                        }
                    }
                } else {
                    a64 a64Var = i42Var.S;
                    if (a64Var != null) {
                        a64Var.setText(wi6.M0(2131747764, null));
                    }
                }
                e42 e42Var = ((i42) this.b).R;
                if (e42Var != null) {
                    if (e42Var.f != null) {
                        Utilities.g.a(e42Var.f);
                        e42Var.f = null;
                    }
                    int i13 = e42Var.h + 1;
                    e42Var.h = i13;
                    wr3 wr3Var = Utilities.g;
                    d42 d42Var = new d42(e42Var, obj, i13, false ? (byte) 1 : (byte) 0);
                    e42Var.f = d42Var;
                    wr3Var.c(d42Var, 300L);
                    break;
                }
                break;
            case 8:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                v82 v82Var = (v82) this.b;
                cv cvVar = v82Var.L;
                a64 a64Var2 = v82Var.Q;
                s82 s82Var = v82Var.O;
                if (isEmpty2) {
                    if (cvVar.getAdapter() != s82Var) {
                        currentTop2 = v82Var.getCurrentTop();
                        a64Var2.c();
                        cvVar.setAdapter(s82Var);
                        s82Var.f();
                        if (currentTop2 > 0) {
                            v82Var.M.g1(0, -currentTop2);
                        }
                    }
                } else if (a64Var2 != null) {
                    a64Var2.setText(wi6.M0(2131747764, null));
                }
                t82 t82Var = v82Var.P;
                if (t82Var != null) {
                    v82 v82Var2 = t82Var.f;
                    cv cvVar2 = v82Var2.L;
                    ArrayList arrayList3 = t82Var.d;
                    arrayList3.clear();
                    t82Var.e = obj2;
                    String M3 = bm.M3(obj2);
                    if (M3.startsWith("/")) {
                        M3 = M3.substring(1);
                    }
                    ArrayList arrayList4 = bc9.f(znc.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        ac9 ac9Var = (ac9) arrayList4.get(i14);
                        if (!bc9.g(ac9Var.b)) {
                            String M32 = bm.M3(ac9Var.b);
                            if (M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                                arrayList3.add(ac9Var);
                            }
                        }
                    }
                    gi9 adapter2 = cvVar2.getAdapter();
                    t82 t82Var2 = v82Var2.P;
                    if (adapter2 != t82Var2) {
                        cvVar2.setAdapter(t82Var2);
                    }
                    t82Var.f();
                    break;
                }
                break;
            case 9:
                eb2 eb2Var = (eb2) this.b;
                eb2Var.r.j(5L, eb2Var.w.getText().toString(), null, null);
                vc0 vc0Var = eb2Var.e;
                if (vc0Var != null) {
                    vc0Var.invalidate();
                    break;
                }
                break;
            case 10:
                ((tb2) this.b).b0();
                break;
            case 11:
                wf2 wf2Var = (wf2) this.b;
                xf2 xf2Var = wf2Var.e;
                if (!wf2Var.d) {
                    xf2Var.T = editable.toString();
                    cj9 N = xf2Var.b.N(xf2Var.v0);
                    if (N != null) {
                        xf2Var.s0(N.a);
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
                    bm.h3(pi2Var, 800L);
                }
                wi2Var.c.g3.O(true);
                wi2Var.g0();
                break;
            case 14:
                ((gq2) this.b).Z();
                break;
            case 15:
                f13 f13Var = (f13) this.b;
                f13Var.O0();
                f13Var.T1 = editable.toString();
                f13Var.U1.O(true);
                break;
            case 16:
                cq3 cq3Var = (cq3) this.b;
                if (!cq3Var.M) {
                    byte b2 = cq3Var.r;
                    if (b2 == 1) {
                        cq3Var.O = cq3Var.N.length();
                        cq3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z3 = true;
                        }
                        cq3Var.P = z3;
                        break;
                    } else if (b2 == 3 && TextUtils.isEmpty(editable)) {
                        cq3Var.o();
                        break;
                    }
                }
                break;
            case 17:
                zw3 zw3Var = (zw3) this.b;
                if (zw3Var.Y1 != zw3Var.getLineCount()) {
                    if (!zw3Var.Z1 && zw3Var.getMeasuredWidth() > 0) {
                        zw3Var.H(zw3Var.Y1, zw3Var.getLineCount());
                    }
                    zw3Var.Y1 = zw3Var.getLineCount();
                    break;
                }
                break;
            case 18:
                ((oi7) this.b).run();
                break;
            case 19:
                uz3 uz3Var = (uz3) this.b;
                ImageView imageView = uz3Var.r;
                n7 n7Var = uz3Var.e;
                if (!uz3Var.s) {
                    uz3Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj3) ? null : obj3;
                    vpc vpcVar = uz3Var.x;
                    if (vpcVar != null) {
                        vpcVar.a(str3, -1);
                    }
                    tz3 tz3Var = uz3Var.h;
                    if (tz3Var != null) {
                        tz3Var.Q1(null);
                        uz3Var.h.R1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        a73 a73Var = a73.h;
                        translationX.setInterpolator(a73Var).start();
                        if (imageView != null && uz3Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            uz3Var.n = !uz3Var.n;
                            imageView.animate().cancel();
                            if (uz3Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(uz3Var.n ? 1.0f : 0.7f).scaleY(uz3Var.n ? 1.0f : 0.7f).alpha(uz3Var.n ? 1.0f : 0.0f).withEndAction(new nz3(this, b)).setInterpolator(a73Var).setDuration(320L).setStartDelay(uz3Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 20:
                b54 b54Var = (b54) this.b;
                b54Var.g(false);
                z44 z44Var = b54Var.d;
                String obj4 = z44Var.getText().toString();
                b54Var.b(obj4, true);
                a54 a54Var = b54Var.r;
                if (a54Var != null) {
                    a54Var.Q1(null);
                    a54Var.R1(TextUtils.isEmpty(obj4), true);
                }
                b54Var.f(!TextUtils.isEmpty(obj4));
                if (z44Var != null) {
                    z44Var.clearAnimation();
                    z44Var.animate().translationX(0.0f).setInterpolator(a73.h).start();
                }
                b54Var.c(false);
                break;
            case 21:
                v64 v64Var = ((w64) this.b).c;
                if (v64Var != null) {
                    String trim = editable.toString().trim();
                    hp0 hp0Var = ((zo0) v64Var).a;
                    hp0Var.m2 = trim;
                    hp0Var.b1(false, false);
                    hp0Var.b1(true, true);
                    break;
                }
                break;
            case 22:
                kj4 kj4Var = ((hj4) this.b).e;
                if (!TextUtils.equals(editable, kj4Var.x)) {
                    kj4Var.n = !TextUtils.isEmpty(editable);
                    kj4Var.x = bn.onlyEmojiSpans(editable);
                    aj4 aj4Var = kj4Var.J;
                    if (aj4Var != null) {
                        aj4Var.e(bn.cloneSpans(kj4Var.x, -1, aj4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    bj4 bj4Var = kj4Var.K;
                    if (bj4Var != null) {
                        bj4Var.r.setText(kj4.n0(kj4Var.x) ? wi6.M0(kj4Var.y ? 2131750691 : 2131750690, null) : null);
                    }
                    if (kj4Var.s && TextUtils.isEmpty(kj4Var.x)) {
                        dxaVar3 = ((e) kj4Var).simpleActionBar;
                        dxaVar3.setTitle(wi6.M0(2131750684, null));
                    } else {
                        dxaVar = ((e) kj4Var).simpleActionBar;
                        CharSequence charSequence = kj4Var.x;
                        dxaVar2 = ((e) kj4Var).simpleActionBar;
                        dxaVar.setTitle(bn.cloneSpans(charSequence, -1, dxaVar2.getTitleFontMetricsInt()));
                    }
                }
                kj4Var.l0(true);
                break;
            case 23:
                ou4 ou4Var = (ou4) this.b;
                if (!ou4Var.H.isEmpty() && editable.length() > 0 && ou4Var.K >= 0) {
                    ou4Var.K = -1;
                    ou4Var.f();
                }
                ou4Var.b();
                break;
            case 24:
                String lowerCase = editable.toString().trim().toLowerCase();
                i15 i15Var = (i15) this.b;
                if (!lowerCase.equals(i15Var.u1)) {
                    char c = i15Var.I1 > 0 ? (char) 0 : (char) 1;
                    i15Var.u1 = lowerCase;
                    i15Var.A0();
                    cc6 cc6Var = i15Var.G1;
                    if (cc6Var != null) {
                        int i15 = i15Var.C1;
                        if (c == 0) {
                            i15 -= i15Var.I1;
                        }
                        cc6Var.g1(0, -i15);
                        break;
                    }
                }
                break;
            case 25:
                s15 s15Var = (s15) this.b;
                s15Var.y = editable.toString();
                j15 j15Var = s15Var.J;
                bm.r(j15Var);
                bm.h3(j15Var, 250L);
                s15Var.m();
                break;
            case 26:
                pj5 pj5Var = (pj5) this.b;
                if (pj5Var.f.r.length() != 0) {
                    nj5 nj5Var = pj5Var.w;
                    boolean z4 = nj5Var.n;
                    if (!z4) {
                        pj5Var.U = true;
                        pj5Var.T = true;
                        if (!z4) {
                            nj5Var.n = true;
                            nj5Var.f();
                        }
                        pj5Var.n.setFastScrollVisible(false);
                        pj5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    pj5Var.w.L(pj5Var.f.r.getText().toString());
                    pj5Var.s.e(true, false);
                    break;
                } else {
                    pj5Var.U = false;
                    pj5Var.T = false;
                    nj5 nj5Var2 = pj5Var.w;
                    if (nj5Var2.n) {
                        nj5Var2.n = false;
                        nj5Var2.f();
                    }
                    pj5Var.w.L(null);
                    pj5Var.n.setFastScrollVisible(true);
                    pj5Var.n.setVerticalScrollBarEnabled(false);
                    pj5Var.v0(0);
                    break;
                }
            case 27:
                ((uj5) this.b).w.a(editable.length() > 0, true);
                break;
            case 28:
                bk6 bk6Var = (bk6) this.b;
                if (!bk6Var.c) {
                    bk6Var.E = false;
                    bk6Var.y = editable.toString();
                    bk6Var.Z(true);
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
                zf1 zf1Var = (zf1) obj;
                fg1 fg1Var = zf1Var.c;
                String str = fg1Var.r;
                fg1Var.r = charSequence == null ? "" : charSequence.toString();
                fg1 fg1Var2 = zf1Var.c;
                bg1 bg1Var = fg1Var2.F;
                if (bg1Var != null && str != null) {
                    bg1Var.b(fg1Var2.r);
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
                ofFloat.addUpdateListener(new a02(jm2Var, (byte) 14));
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
                nm6 nm6Var = (nm6) obj;
                hm6 hm6Var = nm6Var.T;
                if (nm6Var.S) {
                    nm6Var.removeCallbacks(hm6Var);
                    hm6Var.run();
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
                zf1 zf1Var = (zf1) obj;
                fg1 fg1Var = zf1Var.c;
                String str = fg1Var.r;
                fg1Var.r = charSequence == null ? "" : charSequence.toString();
                fg1 fg1Var2 = zf1Var.c;
                bg1 bg1Var = fg1Var2.F;
                if (bg1Var != null && str != null) {
                    bg1Var.b(fg1Var2.r);
                }
                if (!fg1Var.n) {
                    fg1Var.c0(fg1Var.r);
                    break;
                }
                break;
            case 10:
                tb2 tb2Var = (tb2) obj;
                if (!tb2Var.n0) {
                    String obj2 = tb2Var.b.getText().toString();
                    bg1 bg1Var2 = tb2Var.P;
                    if (bg1Var2 != null) {
                        bg1Var2.b(obj2);
                    }
                    tb2Var.c0(obj2);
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

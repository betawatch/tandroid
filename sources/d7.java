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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        bgb bgbVar;
        int i2;
        int i3;
        ArrayList arrayList;
        int[] iArr;
        int i4;
        int i5;
        int currentTop;
        int currentTop2;
        xta xtaVar;
        xta xtaVar2;
        xta xtaVar3;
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
                ed1 ed1Var = (ed1) this.b;
                if (ed1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                ed1Var.F(z2);
                break;
            case 4:
                vd1 vd1Var = (vd1) this.b;
                if (!vd1Var.H0 && vd1Var.G0 && (bgbVar = vd1Var.E0) != null) {
                    bgbVar.c = new SpannableStringBuilder(editable);
                    bgb bgbVar2 = vd1Var.E0;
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
                    int[] iArr2 = bgbVar2.d;
                    Object[] objArr = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? bgbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? bgbVar2.b : iArr2[iArr2.length - 1]);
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
                    bgbVar2.d = iArr3;
                    vd1Var.E0.e = true;
                    break;
                }
                break;
            case 5:
                gg1 gg1Var = ((ag1) this.b).c;
                if (gg1Var.r.startsWith("@")) {
                    gg1Var.r = gg1Var.r.substring(1);
                }
                if (gg1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i5 = ((e) gg1Var).currentAccount;
                    sb.append(xi7.s1(i5).P2);
                    sb.append("/");
                    sb.append(gg1Var.r);
                    String sb2 = sb.toString();
                    String a0 = kh6.a0("UsernameHelpLink", null, 2131743247, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1(b, sb2, gg1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 7:
                TextUtils.isEmpty(((p32) this.b).P);
                ((p32) this.b).P = editable.toString().trim();
                bm.r(((p32) this.b).m0);
                if (!TextUtils.isEmpty(((p32) this.b).P)) {
                    p32 p32Var = (p32) this.b;
                    String str = p32Var.P;
                    p32Var.l0 = str != null && str.length() >= 0;
                    p32 p32Var2 = (p32) this.b;
                    if (!TextUtils.equals(p32Var2.k0, p32Var2.P)) {
                        ((p32) this.b).a0.clear();
                        p32 p32Var3 = (p32) this.b;
                        p32Var3.n0 = 0;
                        p32Var3.o0 = false;
                    }
                    bm.g3(((p32) this.b).m0, 1500L);
                }
                bm.r(((p32) this.b).r0);
                if (!TextUtils.isEmpty(((p32) this.b).P)) {
                    p32 p32Var4 = (p32) this.b;
                    String str2 = p32Var4.P;
                    p32Var4.y0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty(xi7.s1(((p32) this.b).d.N2).n4.S.f)) ? false : true;
                    p32 p32Var5 = (p32) this.b;
                    if (!TextUtils.equals(p32Var5.q0, p32Var5.P)) {
                        ((p32) this.b).b0.clear();
                        ((p32) this.b).s0 = false;
                    }
                    bm.g3(((p32) this.b).r0, 1500L);
                }
                ((p32) this.b).g0();
                break;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                s42 s42Var = (s42) this.b;
                if (isEmpty) {
                    mf9 adapter = s42Var.L.getAdapter();
                    s42 s42Var2 = (s42) this.b;
                    if (adapter != s42Var2.Q) {
                        currentTop = s42Var2.getCurrentTop();
                        ((s42) this.b).S.setText(kh6.M0(2131747893, null));
                        ((s42) this.b).S.c();
                        s42 s42Var3 = (s42) this.b;
                        s42Var3.L.setAdapter(s42Var3.Q);
                        ((s42) this.b).Q.f();
                        if (currentTop > 0) {
                            ((s42) this.b).M.g1(0, -currentTop);
                        }
                    }
                } else {
                    n54 n54Var = s42Var.S;
                    if (n54Var != null) {
                        n54Var.setText(kh6.M0(2131747837, null));
                    }
                }
                o42 o42Var = ((s42) this.b).R;
                if (o42Var != null) {
                    if (o42Var.f != null) {
                        Utilities.g.a(o42Var.f);
                        o42Var.f = null;
                    }
                    int i13 = o42Var.h + 1;
                    o42Var.h = i13;
                    dr3 dr3Var = Utilities.g;
                    n42 n42Var = new n42(o42Var, obj, i13, false ? (byte) 1 : (byte) 0);
                    o42Var.f = n42Var;
                    dr3Var.c(n42Var, 300L);
                    break;
                }
                break;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                c92 c92Var = (c92) this.b;
                cv cvVar = c92Var.L;
                n54 n54Var2 = c92Var.Q;
                z82 z82Var = c92Var.O;
                if (isEmpty2) {
                    if (cvVar.getAdapter() != z82Var) {
                        currentTop2 = c92Var.getCurrentTop();
                        n54Var2.c();
                        cvVar.setAdapter(z82Var);
                        z82Var.f();
                        if (currentTop2 > 0) {
                            c92Var.M.g1(0, -currentTop2);
                        }
                    }
                } else if (n54Var2 != null) {
                    n54Var2.setText(kh6.M0(2131747837, null));
                }
                a92 a92Var = c92Var.P;
                if (a92Var != null) {
                    c92 c92Var2 = a92Var.f;
                    cv cvVar2 = c92Var2.L;
                    ArrayList arrayList3 = a92Var.d;
                    arrayList3.clear();
                    a92Var.e = obj2;
                    String L3 = bm.L3(obj2);
                    if (L3.startsWith("/")) {
                        L3 = L3.substring(1);
                    }
                    ArrayList arrayList4 = i99.f(njc.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        h99 h99Var = (h99) arrayList4.get(i14);
                        if (!i99.g(h99Var.b)) {
                            String L32 = bm.L3(h99Var.b);
                            if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                arrayList3.add(h99Var);
                            }
                        }
                    }
                    mf9 adapter2 = cvVar2.getAdapter();
                    a92 a92Var2 = c92Var2.P;
                    if (adapter2 != a92Var2) {
                        cvVar2.setAdapter(a92Var2);
                    }
                    a92Var.f();
                    break;
                }
                break;
            case 10:
                eb2 eb2Var = (eb2) this.b;
                eb2Var.r.j(5L, eb2Var.w.getText().toString(), null, null);
                uc0 uc0Var = eb2Var.e;
                if (uc0Var != null) {
                    uc0Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((tb2) this.b).b0();
                break;
            case 12:
                of2 of2Var = (of2) this.b;
                pf2 pf2Var = of2Var.e;
                if (!of2Var.d) {
                    pf2Var.T = editable.toString();
                    ig9 L = pf2Var.b.L(pf2Var.v0);
                    if (L != null) {
                        pf2Var.r0(L.a);
                        break;
                    }
                }
                break;
            case 13:
                ki2 ki2Var = (ki2) this.b;
                ki2Var.y = false;
                ei2 ei2Var = ki2Var.G;
                bm.r(ei2Var);
                if (TextUtils.isEmpty(ki2Var.f.getText())) {
                    ki2Var.E = null;
                    ki2Var.d.b();
                } else {
                    ki2Var.y = true;
                    bm.g3(ei2Var, 800L);
                }
                ki2Var.c.h3.O(true);
                ki2Var.g0();
                break;
            case 15:
                ((xp2) this.b).Z();
                break;
            case 16:
                y03 y03Var = (y03) this.b;
                y03Var.N0();
                y03Var.T1 = editable.toString();
                y03Var.U1.O(true);
                break;
            case 17:
                lp3 lp3Var = (lp3) this.b;
                if (!lp3Var.M) {
                    byte b2 = lp3Var.r;
                    if (b2 == 1) {
                        lp3Var.O = lp3Var.N.length();
                        lp3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z3 = true;
                        }
                        lp3Var.P = z3;
                        break;
                    } else if (b2 == 3 && TextUtils.isEmpty(editable)) {
                        lp3Var.o();
                        break;
                    }
                }
                break;
            case 18:
                jw3 jw3Var = (jw3) this.b;
                if (jw3Var.Y1 != jw3Var.getLineCount()) {
                    if (!jw3Var.Z1 && jw3Var.getMeasuredWidth() > 0) {
                        jw3Var.H(jw3Var.Y1, jw3Var.getLineCount());
                    }
                    jw3Var.Y1 = jw3Var.getLineCount();
                    break;
                }
                break;
            case 19:
                ((vg7) this.b).run();
                break;
            case 20:
                fz3 fz3Var = (fz3) this.b;
                ImageView imageView = fz3Var.r;
                n7 n7Var = fz3Var.e;
                if (!fz3Var.s) {
                    fz3Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj3) ? null : obj3;
                    zkc zkcVar = fz3Var.x;
                    if (zkcVar != null) {
                        zkcVar.a(str3, -1);
                    }
                    ez3 ez3Var = fz3Var.h;
                    if (ez3Var != null) {
                        ez3Var.P1(null);
                        fz3Var.h.Q1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        t63 t63Var = t63.h;
                        translationX.setInterpolator(t63Var).start();
                        if (imageView != null && fz3Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            fz3Var.n = !fz3Var.n;
                            imageView.animate().cancel();
                            if (fz3Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(fz3Var.n ? 1.0f : 0.7f).scaleY(fz3Var.n ? 1.0f : 0.7f).alpha(fz3Var.n ? 1.0f : 0.0f).withEndAction(new ux3((Object) this, (byte) 5)).setInterpolator(t63Var).setDuration(320L).setStartDelay(fz3Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 21:
                o44 o44Var = (o44) this.b;
                o44Var.g(false);
                m44 m44Var = o44Var.d;
                String obj4 = m44Var.getText().toString();
                o44Var.b(obj4, true);
                n44 n44Var = o44Var.r;
                if (n44Var != null) {
                    n44Var.P1(null);
                    n44Var.Q1(TextUtils.isEmpty(obj4), true);
                }
                o44Var.f(!TextUtils.isEmpty(obj4));
                if (m44Var != null) {
                    m44Var.clearAnimation();
                    m44Var.animate().translationX(0.0f).setInterpolator(t63.h).start();
                }
                o44Var.c(false);
                break;
            case 22:
                i64 i64Var = ((j64) this.b).c;
                if (i64Var != null) {
                    String trim = editable.toString().trim();
                    ip0 ip0Var = ((ap0) i64Var).a;
                    ip0Var.m2 = trim;
                    ip0Var.a1(false, false);
                    ip0Var.a1(true, true);
                    break;
                }
                break;
            case 23:
                zi4 zi4Var = ((wi4) this.b).e;
                if (!TextUtils.equals(editable, zi4Var.x)) {
                    zi4Var.n = !TextUtils.isEmpty(editable);
                    zi4Var.x = bn.onlyEmojiSpans(editable);
                    oi4 oi4Var = zi4Var.J;
                    if (oi4Var != null) {
                        oi4Var.e(bn.cloneSpans(zi4Var.x, -1, oi4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    pi4 pi4Var = zi4Var.K;
                    if (pi4Var != null) {
                        pi4Var.r.setText(zi4.n0(zi4Var.x) ? kh6.M0(zi4Var.y ? 2131750693 : 2131750692, null) : null);
                    }
                    if (zi4Var.s && TextUtils.isEmpty(zi4Var.x)) {
                        xtaVar3 = ((e) zi4Var).simpleActionBar;
                        xtaVar3.setTitle(kh6.M0(2131750686, null));
                    } else {
                        xtaVar = ((e) zi4Var).simpleActionBar;
                        CharSequence charSequence = zi4Var.x;
                        xtaVar2 = ((e) zi4Var).simpleActionBar;
                        xtaVar.setTitle(bn.cloneSpans(charSequence, -1, xtaVar2.getTitleFontMetricsInt()));
                    }
                }
                zi4Var.l0(true);
                break;
            case 24:
                bu4 bu4Var = (bu4) this.b;
                if (!bu4Var.H.isEmpty() && editable.length() > 0 && bu4Var.K >= 0) {
                    bu4Var.K = -1;
                    bu4Var.f();
                }
                bu4Var.b();
                break;
            case 25:
                String lowerCase = editable.toString().trim().toLowerCase();
                g05 g05Var = (g05) this.b;
                if (!lowerCase.equals(g05Var.t1)) {
                    char c = g05Var.H1 > 0 ? (char) 0 : (char) 1;
                    g05Var.t1 = lowerCase;
                    g05Var.z0();
                    ra6 ra6Var = g05Var.F1;
                    if (ra6Var != null) {
                        int i15 = g05Var.B1;
                        if (c == 0) {
                            i15 -= g05Var.H1;
                        }
                        ra6Var.g1(0, -i15);
                        break;
                    }
                }
                break;
            case 26:
                q05 q05Var = (q05) this.b;
                q05Var.y = editable.toString();
                i05 i05Var = q05Var.J;
                bm.r(i05Var);
                bm.g3(i05Var, 250L);
                q05Var.m();
                break;
            case 27:
                ei5 ei5Var = (ei5) this.b;
                if (ei5Var.f.r.length() != 0) {
                    ci5 ci5Var = ei5Var.w;
                    boolean z4 = ci5Var.n;
                    if (!z4) {
                        ei5Var.U = true;
                        ei5Var.T = true;
                        if (!z4) {
                            ci5Var.n = true;
                            ci5Var.f();
                        }
                        ei5Var.n.setFastScrollVisible(false);
                        ei5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    ei5Var.w.L(ei5Var.f.r.getText().toString());
                    ei5Var.s.e(true, false);
                    break;
                } else {
                    ei5Var.U = false;
                    ei5Var.T = false;
                    ci5 ci5Var2 = ei5Var.w;
                    if (ci5Var2.n) {
                        ci5Var2.n = false;
                        ci5Var2.f();
                    }
                    ei5Var.w.L(null);
                    ei5Var.n.setFastScrollVisible(true);
                    ei5Var.n.setVerticalScrollBarEnabled(false);
                    ei5Var.u0(0);
                    break;
                }
            case 28:
                pi6 pi6Var = (pi6) this.b;
                if (!pi6Var.c) {
                    pi6Var.E = false;
                    pi6Var.y = editable.toString();
                    pi6Var.Z(true);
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
                ag1 ag1Var = (ag1) obj;
                gg1 gg1Var = ag1Var.c;
                String str = gg1Var.r;
                gg1Var.r = charSequence == null ? "" : charSequence.toString();
                gg1 gg1Var2 = ag1Var.c;
                cg1 cg1Var = gg1Var2.F;
                if (cg1Var != null && str != null) {
                    cg1Var.b(gg1Var2.r);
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
                xl2 xl2Var = (xl2) obj;
                xl2Var.Y1 = charSequence.length() != 0;
                xl2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                xl2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new eq1(xl2Var, (byte) 16));
                boolean z = xl2Var.Y1;
                ValueAnimator valueAnimator = xl2Var.b2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    k10.o(1.5f, valueAnimator);
                    xl2Var.b2.setDuration(350L);
                }
                xl2Var.b2.start();
                xl2Var.m();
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
            case 27:
            case 28:
                break;
            default:
                al6 al6Var = (al6) obj;
                uk6 uk6Var = al6Var.T;
                if (al6Var.S) {
                    al6Var.removeCallbacks(uk6Var);
                    uk6Var.run();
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
                ag1 ag1Var = (ag1) obj;
                gg1 gg1Var = ag1Var.c;
                String str = gg1Var.r;
                gg1Var.r = charSequence == null ? "" : charSequence.toString();
                gg1 gg1Var2 = ag1Var.c;
                cg1 cg1Var = gg1Var2.F;
                if (cg1Var != null && str != null) {
                    cg1Var.b(gg1Var2.r);
                }
                if (!gg1Var.n) {
                    gg1Var.c0(gg1Var.r);
                    break;
                }
                break;
            case 6:
                rj1 rj1Var = (rj1) obj;
                rj1Var.e0(rj1Var.y.getText().toString());
                break;
            case 11:
                tb2 tb2Var = (tb2) obj;
                if (!tb2Var.n0) {
                    String obj2 = tb2Var.b.getText().toString();
                    cg1 cg1Var2 = tb2Var.P;
                    if (cg1Var2 != null) {
                        cg1Var2.b(obj2);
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

    private final void d(Editable editable) {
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

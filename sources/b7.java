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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        idb idbVar;
        int i2;
        int i3;
        ArrayList arrayList;
        int[] iArr;
        int i4;
        int i5;
        int currentTop;
        int currentTop2;
        bra braVar;
        bra braVar2;
        bra braVar3;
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
                if (oVar.i0.a0 && (fbVar = oVar.j0) != null) {
                    fbVar.setInput(editable != null ? editable.toString() : null);
                    break;
                }
                break;
            case 2:
                yt0 yt0Var = (yt0) this.b;
                kt0 kt0Var = yt0Var.t0;
                i = ((e) yt0Var).currentAccount;
                TLRPC.TL_payments_starsRevenueStats h = iu0.g(i).h(yt0Var.b, false);
                long j = h == null ? 0L : h.status.available_balance.amount;
                long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
                yt0Var.Z = parseLong;
                if (parseLong > j) {
                    yt0Var.Z = j;
                    z = true;
                    yt0Var.X = true;
                    yt0Var.a0.setText(Long.toString(j));
                    vt0 vt0Var = yt0Var.a0;
                    vt0Var.setSelection(vt0Var.getText().length());
                    yt0Var.X = false;
                } else {
                    z = true;
                }
                yt0Var.Y = yt0Var.Z == j ? z : false;
                ol.r(kt0Var);
                kt0Var.run();
                if (!yt0Var.X) {
                    yt0Var.Y = false;
                    break;
                }
                break;
            case 3:
                tc1 tc1Var = (tc1) this.b;
                if (tc1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                tc1Var.F(z2);
                break;
            case 4:
                kd1 kd1Var = (kd1) this.b;
                if (!kd1Var.H0 && kd1Var.G0 && (idbVar = kd1Var.E0) != null) {
                    idbVar.c = new SpannableStringBuilder(editable);
                    idb idbVar2 = kd1Var.E0;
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
                    int[] iArr2 = idbVar2.d;
                    Object[] objArr = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? idbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? idbVar2.b : iArr2[iArr2.length - 1]);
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
                    idbVar2.d = iArr3;
                    kd1Var.E0.e = true;
                    break;
                }
                break;
            case 5:
                wf1 wf1Var = ((qf1) this.b).c;
                if (wf1Var.r.startsWith("@")) {
                    wf1Var.r = wf1Var.r.substring(1);
                }
                if (wf1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i5 = ((e) wf1Var).currentAccount;
                    sb.append(zg7.s1(i5).N2);
                    sb.append("/");
                    sb.append(wf1Var.r);
                    String sb2 = sb.toString();
                    String a0 = pf6.a0("UsernameHelpLink", null, 2131743300, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1(b2, sb2, wf1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 7:
                TextUtils.isEmpty(((g32) this.b).P);
                ((g32) this.b).P = editable.toString().trim();
                ol.r(((g32) this.b).m0);
                if (!TextUtils.isEmpty(((g32) this.b).P)) {
                    g32 g32Var = (g32) this.b;
                    String str = g32Var.P;
                    g32Var.l0 = str != null && str.length() >= 0;
                    g32 g32Var2 = (g32) this.b;
                    if (!TextUtils.equals(g32Var2.k0, g32Var2.P)) {
                        ((g32) this.b).a0.clear();
                        g32 g32Var3 = (g32) this.b;
                        g32Var3.n0 = 0;
                        g32Var3.o0 = false;
                    }
                    ol.e3(((g32) this.b).m0, 1500L);
                }
                ol.r(((g32) this.b).r0);
                if (!TextUtils.isEmpty(((g32) this.b).P)) {
                    g32 g32Var4 = (g32) this.b;
                    String str2 = g32Var4.P;
                    g32Var4.y0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty(zg7.s1(((g32) this.b).d.N2).l4.Q.f)) ? false : true;
                    g32 g32Var5 = (g32) this.b;
                    if (!TextUtils.equals(g32Var5.q0, g32Var5.P)) {
                        ((g32) this.b).b0.clear();
                        ((g32) this.b).s0 = false;
                    }
                    ol.e3(((g32) this.b).r0, 1500L);
                }
                ((g32) this.b).g0();
                break;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                j42 j42Var = (j42) this.b;
                if (isEmpty) {
                    sc9 adapter = j42Var.L.getAdapter();
                    j42 j42Var2 = (j42) this.b;
                    if (adapter != j42Var2.Q) {
                        currentTop = j42Var2.getCurrentTop();
                        ((j42) this.b).S.setText(pf6.M0(2131747941, null));
                        ((j42) this.b).S.c();
                        j42 j42Var3 = (j42) this.b;
                        j42Var3.L.setAdapter(j42Var3.Q);
                        ((j42) this.b).Q.f();
                        if (currentTop > 0) {
                            ((j42) this.b).M.g1(0, -currentTop);
                        }
                    }
                } else {
                    e54 e54Var = j42Var.S;
                    if (e54Var != null) {
                        e54Var.setText(pf6.M0(2131747885, null));
                    }
                }
                f42 f42Var = ((j42) this.b).R;
                if (f42Var != null) {
                    if (f42Var.f != null) {
                        Utilities.g.a(f42Var.f);
                        f42Var.f = null;
                    }
                    int i13 = f42Var.h + 1;
                    f42Var.h = i13;
                    uq3 uq3Var = Utilities.g;
                    e42 e42Var = new e42(f42Var, obj, i13, false ? (byte) 1 : (byte) 0);
                    f42Var.f = e42Var;
                    uq3Var.d(e42Var, 300L);
                    break;
                }
                break;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                t82 t82Var = (t82) this.b;
                ru ruVar = t82Var.L;
                e54 e54Var2 = t82Var.Q;
                q82 q82Var = t82Var.O;
                if (isEmpty2) {
                    if (ruVar.getAdapter() != q82Var) {
                        currentTop2 = t82Var.getCurrentTop();
                        e54Var2.c();
                        ruVar.setAdapter(q82Var);
                        q82Var.f();
                        if (currentTop2 > 0) {
                            t82Var.M.g1(0, -currentTop2);
                        }
                    }
                } else if (e54Var2 != null) {
                    e54Var2.setText(pf6.M0(2131747885, null));
                }
                r82 r82Var = t82Var.P;
                if (r82Var != null) {
                    t82 t82Var2 = r82Var.f;
                    ru ruVar2 = t82Var2.L;
                    ArrayList arrayList3 = r82Var.d;
                    arrayList3.clear();
                    r82Var.e = obj2;
                    String J3 = ol.J3(obj2);
                    if (J3.startsWith("/")) {
                        J3 = J3.substring(1);
                    }
                    ArrayList arrayList4 = l69.f(ygc.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        k69 k69Var = (k69) arrayList4.get(i14);
                        if (!l69.g(k69Var.b)) {
                            String J32 = ol.J3(k69Var.b);
                            if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                arrayList3.add(k69Var);
                            }
                        }
                    }
                    sc9 adapter2 = ruVar2.getAdapter();
                    r82 r82Var2 = t82Var2.P;
                    if (adapter2 != r82Var2) {
                        ruVar2.setAdapter(r82Var2);
                    }
                    r82Var.f();
                    break;
                }
                break;
            case 10:
                ua2 ua2Var = (ua2) this.b;
                ua2Var.r.j(5L, ua2Var.w.getText().toString(), null, null);
                jc0 jc0Var = ua2Var.e;
                if (jc0Var != null) {
                    jc0Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((jb2) this.b).b0();
                break;
            case 12:
                ff2 ff2Var = (ff2) this.b;
                gf2 gf2Var = ff2Var.e;
                if (!ff2Var.d) {
                    gf2Var.T = editable.toString();
                    pd9 L = gf2Var.b.L(gf2Var.v0);
                    if (L != null) {
                        gf2Var.r0(L.a);
                        break;
                    }
                }
                break;
            case 13:
                bi2 bi2Var = (bi2) this.b;
                bi2Var.y = false;
                vh2 vh2Var = bi2Var.G;
                ol.r(vh2Var);
                if (TextUtils.isEmpty(bi2Var.f.getText())) {
                    bi2Var.E = null;
                    bi2Var.d.b();
                } else {
                    bi2Var.y = true;
                    ol.e3(vh2Var, 800L);
                }
                bi2Var.c.g3.O(true);
                bi2Var.g0();
                break;
            case 15:
                ((np2) this.b).Z();
                break;
            case 16:
                o03 o03Var = (o03) this.b;
                o03Var.N0();
                o03Var.T1 = editable.toString();
                o03Var.U1.O(true);
                break;
            case 17:
                cp3 cp3Var = (cp3) this.b;
                if (!cp3Var.M) {
                    byte b3 = cp3Var.r;
                    if (b3 == 1) {
                        cp3Var.O = cp3Var.N.length();
                        cp3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z3 = true;
                        }
                        cp3Var.P = z3;
                        break;
                    } else if (b3 == 3 && TextUtils.isEmpty(editable)) {
                        cp3Var.o();
                        break;
                    }
                }
                break;
            case 18:
                zv3 zv3Var = (zv3) this.b;
                if (zv3Var.Y1 != zv3Var.getLineCount()) {
                    if (!zv3Var.Z1 && zv3Var.getMeasuredWidth() > 0) {
                        zv3Var.H(zv3Var.Y1, zv3Var.getLineCount());
                    }
                    zv3Var.Y1 = zv3Var.getLineCount();
                    break;
                }
                break;
            case 19:
                ((ze7) this.b).run();
                break;
            case 20:
                vy3 vy3Var = (vy3) this.b;
                ImageView imageView = vy3Var.r;
                l7 l7Var = vy3Var.e;
                if (!vy3Var.s) {
                    vy3Var.d(false);
                    String obj3 = l7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj3) ? null : obj3;
                    jic jicVar = vy3Var.x;
                    if (jicVar != null) {
                        jicVar.a(str3, -1);
                    }
                    uy3 uy3Var = vy3Var.h;
                    if (uy3Var != null) {
                        uy3Var.P1(null);
                        vy3Var.h.Q1(TextUtils.isEmpty(obj3), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        j63 j63Var = j63.h;
                        translationX.setInterpolator(j63Var).start();
                        if (imageView != null && vy3Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            vy3Var.n = !vy3Var.n;
                            imageView.animate().cancel();
                            if (vy3Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(vy3Var.n ? 1.0f : 0.7f).scaleY(vy3Var.n ? 1.0f : 0.7f).alpha(vy3Var.n ? 1.0f : 0.0f).withEndAction(new xx3(this, b)).setInterpolator(j63Var).setDuration(320L).setStartDelay(vy3Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 21:
                f44 f44Var = (f44) this.b;
                f44Var.g(false);
                d44 d44Var = f44Var.d;
                String obj4 = d44Var.getText().toString();
                f44Var.b(obj4, true);
                e44 e44Var = f44Var.r;
                if (e44Var != null) {
                    e44Var.P1(null);
                    e44Var.Q1(TextUtils.isEmpty(obj4), true);
                }
                f44Var.f(!TextUtils.isEmpty(obj4));
                if (d44Var != null) {
                    d44Var.clearAnimation();
                    d44Var.animate().translationX(0.0f).setInterpolator(j63.h).start();
                }
                f44Var.c(false);
                break;
            case 22:
                z54 z54Var = ((a64) this.b).c;
                if (z54Var != null) {
                    String trim = editable.toString().trim();
                    xo0 xo0Var = ((po0) z54Var).a;
                    xo0Var.m2 = trim;
                    xo0Var.a1(false, false);
                    xo0Var.a1(true, true);
                    break;
                }
                break;
            case 23:
                hi4 hi4Var = ((ei4) this.b).e;
                if (!TextUtils.equals(editable, hi4Var.x)) {
                    hi4Var.n = !TextUtils.isEmpty(editable);
                    hi4Var.x = om.onlyEmojiSpans(editable);
                    vh4 vh4Var = hi4Var.J;
                    if (vh4Var != null) {
                        vh4Var.e(om.cloneSpans(hi4Var.x, -1, vh4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    wh4 wh4Var = hi4Var.K;
                    if (wh4Var != null) {
                        wh4Var.r.setText(hi4.n0(hi4Var.x) ? pf6.M0(hi4Var.y ? 2131750692 : 2131750691, null) : null);
                    }
                    if (hi4Var.s && TextUtils.isEmpty(hi4Var.x)) {
                        braVar3 = ((e) hi4Var).simpleActionBar;
                        braVar3.setTitle(pf6.M0(2131750685, null));
                    } else {
                        braVar = ((e) hi4Var).simpleActionBar;
                        CharSequence charSequence = hi4Var.x;
                        braVar2 = ((e) hi4Var).simpleActionBar;
                        braVar.setTitle(om.cloneSpans(charSequence, -1, braVar2.getTitleFontMetricsInt()));
                    }
                }
                hi4Var.l0(true);
                break;
            case 24:
                jt4 jt4Var = (jt4) this.b;
                if (!jt4Var.H.isEmpty() && editable.length() > 0 && jt4Var.K >= 0) {
                    jt4Var.K = -1;
                    jt4Var.f();
                }
                jt4Var.b();
                break;
            case 25:
                mg5 mg5Var = (mg5) this.b;
                if (mg5Var.f.r.length() != 0) {
                    kg5 kg5Var = mg5Var.w;
                    boolean z4 = kg5Var.n;
                    if (!z4) {
                        mg5Var.U = true;
                        mg5Var.T = true;
                        if (!z4) {
                            kg5Var.n = true;
                            kg5Var.f();
                        }
                        mg5Var.n.setFastScrollVisible(false);
                        mg5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    mg5Var.w.L(mg5Var.f.r.getText().toString());
                    mg5Var.s.e(true, false);
                    break;
                } else {
                    mg5Var.U = false;
                    mg5Var.T = false;
                    kg5 kg5Var2 = mg5Var.w;
                    if (kg5Var2.n) {
                        kg5Var2.n = false;
                        kg5Var2.f();
                    }
                    mg5Var.w.L(null);
                    mg5Var.n.setFastScrollVisible(true);
                    mg5Var.n.setVerticalScrollBarEnabled(false);
                    mg5Var.u0(0);
                    break;
                }
            case 26:
                ug6 ug6Var = (ug6) this.b;
                if (!ug6Var.c) {
                    ug6Var.E = false;
                    ug6Var.y = editable.toString();
                    ug6Var.Z(true);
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
                qf1 qf1Var = (qf1) obj;
                wf1 wf1Var = qf1Var.c;
                String str = wf1Var.r;
                wf1Var.r = charSequence == null ? "" : charSequence.toString();
                wf1 wf1Var2 = qf1Var.c;
                sf1 sf1Var = wf1Var2.F;
                if (sf1Var != null && str != null) {
                    sf1Var.b(wf1Var2.r);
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
                ol2 ol2Var = (ol2) obj;
                ol2Var.Y1 = charSequence.length() != 0;
                ol2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ol2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new gt1(ol2Var, (byte) 15));
                boolean z = ol2Var.Y1;
                ValueAnimator valueAnimator = ol2Var.b2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    z00.o(1.5f, valueAnimator);
                    ol2Var.b2.setDuration(350L);
                }
                ol2Var.b2.start();
                ol2Var.m();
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
                fj6 fj6Var = (fj6) obj;
                zi6 zi6Var = fj6Var.T;
                if (fj6Var.S) {
                    fj6Var.removeCallbacks(zi6Var);
                    zi6Var.run();
                    break;
                }
                break;
            default:
                xj6 xj6Var = (xj6) obj;
                vj6 vj6Var = xj6Var.y;
                if (xj6Var.x) {
                    xj6Var.removeCallbacks(vj6Var);
                    vj6Var.run();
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
                qf1 qf1Var = (qf1) obj;
                wf1 wf1Var = qf1Var.c;
                String str = wf1Var.r;
                wf1Var.r = charSequence == null ? "" : charSequence.toString();
                wf1 wf1Var2 = qf1Var.c;
                sf1 sf1Var = wf1Var2.F;
                if (sf1Var != null && str != null) {
                    sf1Var.b(wf1Var2.r);
                }
                if (!wf1Var.n) {
                    wf1Var.c0(wf1Var.r);
                    break;
                }
                break;
            case 6:
                hj1 hj1Var = (hj1) obj;
                hj1Var.e0(hj1Var.y.getText().toString());
                break;
            case 11:
                jb2 jb2Var = (jb2) obj;
                if (!jb2Var.n0) {
                    String obj2 = jb2Var.b.getText().toString();
                    sf1 sf1Var2 = jb2Var.P;
                    if (sf1Var2 != null) {
                        sf1Var2.b(obj2);
                    }
                    jb2Var.c0(obj2);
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

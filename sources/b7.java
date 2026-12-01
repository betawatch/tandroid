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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        eb ebVar;
        int i;
        boolean z;
        ocb ocbVar;
        int i2;
        int i3;
        ArrayList arrayList;
        int[] iArr;
        int i4;
        int i5;
        int currentTop;
        int currentTop2;
        kqa kqaVar;
        kqa kqaVar2;
        kqa kqaVar3;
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
                if (oVar.i0.a0 && (ebVar = oVar.j0) != null) {
                    ebVar.setInput(editable != null ? editable.toString() : null);
                    break;
                }
                break;
            case 2:
                mt0 mt0Var = (mt0) this.b;
                ys0 ys0Var = mt0Var.t0;
                i = ((e) mt0Var).currentAccount;
                TLRPC.TL_payments_starsRevenueStats h = wt0.g(i).h(mt0Var.b, false);
                long j = h == null ? 0L : h.status.available_balance.amount;
                long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
                mt0Var.Z = parseLong;
                if (parseLong > j) {
                    mt0Var.Z = j;
                    z = true;
                    mt0Var.X = true;
                    mt0Var.a0.setText(Long.toString(j));
                    jt0 jt0Var = mt0Var.a0;
                    jt0Var.setSelection(jt0Var.getText().length());
                    mt0Var.X = false;
                } else {
                    z = true;
                }
                mt0Var.Y = mt0Var.Z == j ? z : false;
                gl.r(ys0Var);
                ys0Var.run();
                if (!mt0Var.X) {
                    mt0Var.Y = false;
                    break;
                }
                break;
            case 3:
                hc1 hc1Var = (hc1) this.b;
                if (hc1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                hc1Var.F(z2);
                break;
            case 4:
                yc1 yc1Var = (yc1) this.b;
                if (!yc1Var.H0 && yc1Var.G0 && (ocbVar = yc1Var.E0) != null) {
                    ocbVar.c = new SpannableStringBuilder(editable);
                    ocb ocbVar2 = yc1Var.E0;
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
                    int[] iArr2 = ocbVar2.d;
                    Object[] objArr = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? ocbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? ocbVar2.b : iArr2[iArr2.length - 1]);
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
                    ocbVar2.d = iArr3;
                    yc1Var.E0.e = true;
                    break;
                }
                break;
            case 5:
                jf1 jf1Var = ((df1) this.b).c;
                if (jf1Var.r.startsWith("@")) {
                    jf1Var.r = jf1Var.r.substring(1);
                }
                if (jf1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i5 = ((e) jf1Var).currentAccount;
                    sb.append(fg7.s1(i5).N2);
                    sb.append("/");
                    sb.append(jf1Var.r);
                    String sb2 = sb.toString();
                    String a0 = ve6.a0("UsernameHelpLink", null, 2131743306, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1(b2, sb2, jf1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 7:
                TextUtils.isEmpty(((t22) this.b).P);
                ((t22) this.b).P = editable.toString().trim();
                gl.r(((t22) this.b).m0);
                if (!TextUtils.isEmpty(((t22) this.b).P)) {
                    t22 t22Var = (t22) this.b;
                    String str = t22Var.P;
                    t22Var.l0 = str != null && str.length() >= 0;
                    t22 t22Var2 = (t22) this.b;
                    if (!TextUtils.equals(t22Var2.k0, t22Var2.P)) {
                        ((t22) this.b).a0.clear();
                        t22 t22Var3 = (t22) this.b;
                        t22Var3.n0 = 0;
                        t22Var3.o0 = false;
                    }
                    gl.e3(((t22) this.b).m0, 1500L);
                }
                gl.r(((t22) this.b).r0);
                if (!TextUtils.isEmpty(((t22) this.b).P)) {
                    t22 t22Var4 = (t22) this.b;
                    String str2 = t22Var4.P;
                    t22Var4.y0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty(fg7.s1(((t22) this.b).d.N2).l4.Q.f)) ? false : true;
                    t22 t22Var5 = (t22) this.b;
                    if (!TextUtils.equals(t22Var5.q0, t22Var5.P)) {
                        ((t22) this.b).b0.clear();
                        ((t22) this.b).s0 = false;
                    }
                    gl.e3(((t22) this.b).r0, 1500L);
                }
                ((t22) this.b).g0();
                break;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                w32 w32Var = (w32) this.b;
                if (isEmpty) {
                    bc9 adapter = w32Var.L.getAdapter();
                    w32 w32Var2 = (w32) this.b;
                    if (adapter != w32Var2.Q) {
                        currentTop = w32Var2.getCurrentTop();
                        ((w32) this.b).S.setText(ve6.M0(2131747946, null));
                        ((w32) this.b).S.c();
                        w32 w32Var3 = (w32) this.b;
                        w32Var3.L.setAdapter(w32Var3.Q);
                        ((w32) this.b).Q.f();
                        if (currentTop > 0) {
                            ((w32) this.b).M.g1(0, -currentTop);
                        }
                    }
                } else {
                    k44 k44Var = w32Var.S;
                    if (k44Var != null) {
                        k44Var.setText(ve6.M0(2131747890, null));
                    }
                }
                s32 s32Var = ((w32) this.b).R;
                if (s32Var != null) {
                    if (s32Var.f != null) {
                        Utilities.g.a(s32Var.f);
                        s32Var.f = null;
                    }
                    int i13 = s32Var.h + 1;
                    s32Var.h = i13;
                    aq3 aq3Var = Utilities.g;
                    r32 r32Var = new r32(s32Var, obj, i13, false ? (byte) 1 : (byte) 0);
                    s32Var.f = r32Var;
                    aq3Var.d(r32Var, 300L);
                    break;
                }
                break;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                g82 g82Var = (g82) this.b;
                eu euVar = g82Var.L;
                k44 k44Var2 = g82Var.Q;
                d82 d82Var = g82Var.O;
                if (isEmpty2) {
                    if (euVar.getAdapter() != d82Var) {
                        currentTop2 = g82Var.getCurrentTop();
                        k44Var2.c();
                        euVar.setAdapter(d82Var);
                        d82Var.f();
                        if (currentTop2 > 0) {
                            g82Var.M.g1(0, -currentTop2);
                        }
                    }
                } else if (k44Var2 != null) {
                    k44Var2.setText(ve6.M0(2131747890, null));
                }
                e82 e82Var = g82Var.P;
                if (e82Var != null) {
                    g82 g82Var2 = e82Var.f;
                    eu euVar2 = g82Var2.L;
                    ArrayList arrayList3 = e82Var.d;
                    arrayList3.clear();
                    e82Var.e = obj2;
                    String J3 = gl.J3(obj2);
                    if (J3.startsWith("/")) {
                        J3 = J3.substring(1);
                    }
                    ArrayList arrayList4 = r59.f(bgc.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        q59 q59Var = (q59) arrayList4.get(i14);
                        if (!r59.g(q59Var.b)) {
                            String J32 = gl.J3(q59Var.b);
                            if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                arrayList3.add(q59Var);
                            }
                        }
                    }
                    bc9 adapter2 = euVar2.getAdapter();
                    e82 e82Var2 = g82Var2.P;
                    if (adapter2 != e82Var2) {
                        euVar2.setAdapter(e82Var2);
                    }
                    e82Var.f();
                    break;
                }
                break;
            case 10:
                ha2 ha2Var = (ha2) this.b;
                ha2Var.r.j(5L, ha2Var.w.getText().toString(), null, null);
                wb0 wb0Var = ha2Var.e;
                if (wb0Var != null) {
                    wb0Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((wa2) this.b).a0();
                break;
            case 12:
                se2 se2Var = (se2) this.b;
                te2 te2Var = se2Var.e;
                if (!se2Var.d) {
                    te2Var.T = editable.toString();
                    yc9 L = te2Var.b.L(te2Var.v0);
                    if (L != null) {
                        te2Var.q0(L.a);
                        break;
                    }
                }
                break;
            case 13:
                oh2 oh2Var = (oh2) this.b;
                oh2Var.y = false;
                ih2 ih2Var = oh2Var.G;
                gl.r(ih2Var);
                if (TextUtils.isEmpty(oh2Var.f.getText())) {
                    oh2Var.E = null;
                    oh2Var.d.b();
                } else {
                    oh2Var.y = true;
                    gl.e3(ih2Var, 800L);
                }
                oh2Var.c.g3.O(true);
                oh2Var.f0();
                break;
            case 15:
                ((ap2) this.b).Y();
                break;
            case 16:
                vz2 vz2Var = (vz2) this.b;
                vz2Var.N0();
                vz2Var.T1 = editable.toString();
                vz2Var.U1.O(true);
                break;
            case 17:
                io3 io3Var = (io3) this.b;
                if (!io3Var.M) {
                    byte b3 = io3Var.r;
                    if (b3 == 1) {
                        io3Var.O = io3Var.N.length();
                        io3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z3 = true;
                        }
                        io3Var.P = z3;
                        break;
                    } else if (b3 == 3 && TextUtils.isEmpty(editable)) {
                        io3Var.o();
                        break;
                    }
                }
                break;
            case 18:
                gv3 gv3Var = (gv3) this.b;
                if (gv3Var.Y1 != gv3Var.getLineCount()) {
                    if (!gv3Var.Z1 && gv3Var.getMeasuredWidth() > 0) {
                        gv3Var.G(gv3Var.Y1, gv3Var.getLineCount());
                    }
                    gv3Var.Y1 = gv3Var.getLineCount();
                    break;
                }
                break;
            case 19:
                ((ge7) this.b).run();
                break;
            case 20:
                cy3 cy3Var = (cy3) this.b;
                ImageView imageView = cy3Var.r;
                l7 l7Var = cy3Var.e;
                if (!cy3Var.s) {
                    cy3Var.d(false);
                    String obj3 = l7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj3) ? null : obj3;
                    lhc lhcVar = cy3Var.x;
                    if (lhcVar != null) {
                        lhcVar.a(str3, -1);
                    }
                    by3 by3Var = cy3Var.h;
                    if (by3Var != null) {
                        by3Var.O1(null);
                        cy3Var.h.P1(TextUtils.isEmpty(obj3), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        q53 q53Var = q53.h;
                        translationX.setInterpolator(q53Var).start();
                        if (imageView != null && cy3Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            cy3Var.n = !cy3Var.n;
                            imageView.animate().cancel();
                            if (cy3Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(cy3Var.n ? 1.0f : 0.7f).scaleY(cy3Var.n ? 1.0f : 0.7f).alpha(cy3Var.n ? 1.0f : 0.0f).withEndAction(new px3(this, b)).setInterpolator(q53Var).setDuration(320L).setStartDelay(cy3Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 21:
                l34 l34Var = (l34) this.b;
                l34Var.g(false);
                j34 j34Var = l34Var.d;
                String obj4 = j34Var.getText().toString();
                l34Var.b(obj4, true);
                k34 k34Var = l34Var.r;
                if (k34Var != null) {
                    k34Var.O1(null);
                    k34Var.P1(TextUtils.isEmpty(obj4), true);
                }
                l34Var.f(!TextUtils.isEmpty(obj4));
                if (j34Var != null) {
                    j34Var.clearAnimation();
                    j34Var.animate().translationX(0.0f).setInterpolator(q53.h).start();
                }
                l34Var.c(false);
                break;
            case 22:
                f54 f54Var = ((g54) this.b).c;
                if (f54Var != null) {
                    String trim = editable.toString().trim();
                    lo0 lo0Var = ((do0) f54Var).a;
                    lo0Var.m2 = trim;
                    lo0Var.a1(false, false);
                    lo0Var.a1(true, true);
                    break;
                }
                break;
            case 23:
                mh4 mh4Var = ((jh4) this.b).e;
                if (!TextUtils.equals(editable, mh4Var.x)) {
                    mh4Var.n = !TextUtils.isEmpty(editable);
                    mh4Var.x = gm.onlyEmojiSpans(editable);
                    ah4 ah4Var = mh4Var.J;
                    if (ah4Var != null) {
                        ah4Var.e(gm.cloneSpans(mh4Var.x, -1, ah4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    bh4 bh4Var = mh4Var.K;
                    if (bh4Var != null) {
                        bh4Var.r.setText(mh4.m0(mh4Var.x) ? ve6.M0(mh4Var.y ? 2131750692 : 2131750691, null) : null);
                    }
                    if (mh4Var.s && TextUtils.isEmpty(mh4Var.x)) {
                        kqaVar3 = ((e) mh4Var).simpleActionBar;
                        kqaVar3.setTitle(ve6.M0(2131750685, null));
                    } else {
                        kqaVar = ((e) mh4Var).simpleActionBar;
                        CharSequence charSequence = mh4Var.x;
                        kqaVar2 = ((e) mh4Var).simpleActionBar;
                        kqaVar.setTitle(gm.cloneSpans(charSequence, -1, kqaVar2.getTitleFontMetricsInt()));
                    }
                }
                mh4Var.k0(true);
                break;
            case 24:
                qs4 qs4Var = (qs4) this.b;
                if (!qs4Var.H.isEmpty() && editable.length() > 0 && qs4Var.K >= 0) {
                    qs4Var.K = -1;
                    qs4Var.f();
                }
                qs4Var.b();
                break;
            case 25:
                sf5 sf5Var = (sf5) this.b;
                if (sf5Var.f.r.length() != 0) {
                    qf5 qf5Var = sf5Var.w;
                    boolean z4 = qf5Var.n;
                    if (!z4) {
                        sf5Var.U = true;
                        sf5Var.T = true;
                        if (!z4) {
                            qf5Var.n = true;
                            qf5Var.f();
                        }
                        sf5Var.n.setFastScrollVisible(false);
                        sf5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    sf5Var.w.L(sf5Var.f.r.getText().toString());
                    sf5Var.s.e(true, false);
                    break;
                } else {
                    sf5Var.U = false;
                    sf5Var.T = false;
                    qf5 qf5Var2 = sf5Var.w;
                    if (qf5Var2.n) {
                        qf5Var2.n = false;
                        qf5Var2.f();
                    }
                    sf5Var.w.L(null);
                    sf5Var.n.setFastScrollVisible(true);
                    sf5Var.n.setVerticalScrollBarEnabled(false);
                    sf5Var.t0(0);
                    break;
                }
            case 26:
                ag6 ag6Var = (ag6) this.b;
                if (!ag6Var.c) {
                    ag6Var.E = false;
                    ag6Var.y = editable.toString();
                    ag6Var.Y(true);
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
                df1 df1Var = (df1) obj;
                jf1 jf1Var = df1Var.c;
                String str = jf1Var.r;
                jf1Var.r = charSequence == null ? "" : charSequence.toString();
                jf1 jf1Var2 = df1Var.c;
                ff1 ff1Var = jf1Var2.F;
                if (ff1Var != null && str != null) {
                    ff1Var.b(jf1Var2.r);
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
                bl2 bl2Var = (bl2) obj;
                bl2Var.Y1 = charSequence.length() != 0;
                bl2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                bl2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new ts1(bl2Var, (byte) 15));
                boolean z = bl2Var.Y1;
                ValueAnimator valueAnimator = bl2Var.b2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    m00.o(1.5f, valueAnimator);
                    bl2Var.b2.setDuration(350L);
                }
                bl2Var.b2.start();
                bl2Var.m();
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
                li6 li6Var = (li6) obj;
                fi6 fi6Var = li6Var.T;
                if (li6Var.S) {
                    li6Var.removeCallbacks(fi6Var);
                    fi6Var.run();
                    break;
                }
                break;
            default:
                dj6 dj6Var = (dj6) obj;
                bj6 bj6Var = dj6Var.y;
                if (dj6Var.x) {
                    dj6Var.removeCallbacks(bj6Var);
                    bj6Var.run();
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
                df1 df1Var = (df1) obj;
                jf1 jf1Var = df1Var.c;
                String str = jf1Var.r;
                jf1Var.r = charSequence == null ? "" : charSequence.toString();
                jf1 jf1Var2 = df1Var.c;
                ff1 ff1Var = jf1Var2.F;
                if (ff1Var != null && str != null) {
                    ff1Var.b(jf1Var2.r);
                }
                if (!jf1Var.n) {
                    jf1Var.b0(jf1Var.r);
                    break;
                }
                break;
            case 6:
                ui1 ui1Var = (ui1) obj;
                ui1Var.d0(ui1Var.y.getText().toString());
                break;
            case 11:
                wa2 wa2Var = (wa2) obj;
                if (!wa2Var.n0) {
                    String obj2 = wa2Var.b.getText().toString();
                    ff1 ff1Var2 = wa2Var.P;
                    if (ff1Var2 != null) {
                        ff1Var2.b(obj2);
                    }
                    wa2Var.b0(obj2);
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

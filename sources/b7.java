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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
        pcb pcbVar;
        ArrayList arrayList;
        int[] iArr;
        int i2;
        int i3;
        int currentTop;
        int currentTop2;
        lqa lqaVar;
        lqa lqaVar2;
        lqa lqaVar3;
        byte b = 4;
        boolean z2 = false;
        r13 = false;
        boolean z3 = false;
        int i4 = 0;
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
                if (!yc1Var.H0 && yc1Var.G0 && (pcbVar = yc1Var.E0) != null) {
                    pcbVar.c = new SpannableStringBuilder(editable);
                    pcb pcbVar2 = yc1Var.E0;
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
                    int[] iArr2 = pcbVar2.d;
                    Object[] objArr = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? pcbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? pcbVar2.b : iArr2[iArr2.length - 1]);
                    int[] iArr3 = new int[size << 2];
                    while (i4 < size) {
                        int i7 = i4 << 2;
                        int i8 = i4 << 1;
                        iArr3[i7] = ((Integer) arrayList2.get(i8)).intValue();
                        iArr3[i7 + 1] = ((Integer) arrayList2.get(i8 + b2)).intValue();
                        int i9 = i7 + 2;
                        if (objArr == true) {
                            i2 = iArr2[i9];
                            arrayList = arrayList2;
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
                        b2 = 1;
                    }
                    pcbVar2.d = iArr3;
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
                    i3 = ((e) jf1Var).currentAccount;
                    sb.append(fg7.s1(i3).N2);
                    sb.append("/");
                    sb.append(jf1Var.r);
                    String sb2 = sb.toString();
                    String a0 = ue6.a0("UsernameHelpLink", null, 2131743304, sb2);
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
                    cc9 adapter = w32Var.L.getAdapter();
                    w32 w32Var2 = (w32) this.b;
                    if (adapter != w32Var2.Q) {
                        currentTop = w32Var2.getCurrentTop();
                        ((w32) this.b).S.setText(ue6.M0(2131747944, null));
                        ((w32) this.b).S.c();
                        w32 w32Var3 = (w32) this.b;
                        w32Var3.L.setAdapter(w32Var3.Q);
                        ((w32) this.b).Q.f();
                        if (currentTop > 0) {
                            ((w32) this.b).M.g1(0, -currentTop);
                        }
                    }
                } else {
                    j44 j44Var = w32Var.S;
                    if (j44Var != null) {
                        j44Var.setText(ue6.M0(2131747888, null));
                    }
                }
                s32 s32Var = ((w32) this.b).R;
                if (s32Var != null) {
                    if (s32Var.f != null) {
                        Utilities.g.a(s32Var.f);
                        s32Var.f = null;
                    }
                    int i11 = s32Var.h + 1;
                    s32Var.h = i11;
                    zp3 zp3Var = Utilities.g;
                    r32 r32Var = new r32(s32Var, obj, i11, false ? (byte) 1 : (byte) 0);
                    s32Var.f = r32Var;
                    zp3Var.d(r32Var, 300L);
                    break;
                }
                break;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                g82 g82Var = (g82) this.b;
                eu euVar = g82Var.L;
                j44 j44Var2 = g82Var.Q;
                d82 d82Var = g82Var.O;
                if (isEmpty2) {
                    if (euVar.getAdapter() != d82Var) {
                        currentTop2 = g82Var.getCurrentTop();
                        j44Var2.c();
                        euVar.setAdapter(d82Var);
                        d82Var.f();
                        if (currentTop2 > 0) {
                            g82Var.M.g1(0, -currentTop2);
                        }
                    }
                } else if (j44Var2 != null) {
                    j44Var2.setText(ue6.M0(2131747888, null));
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
                    ArrayList arrayList4 = t59.f(dgc.t0).b;
                    for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                        s59 s59Var = (s59) arrayList4.get(i12);
                        if (!t59.g(s59Var.b)) {
                            String J32 = gl.J3(s59Var.b);
                            if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                arrayList3.add(s59Var);
                            }
                        }
                    }
                    cc9 adapter2 = euVar2.getAdapter();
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
                ((wa2) this.b).b0();
                break;
            case 12:
                se2 se2Var = (se2) this.b;
                te2 te2Var = se2Var.e;
                if (!se2Var.d) {
                    te2Var.T = editable.toString();
                    zc9 L = te2Var.b.L(te2Var.v0);
                    if (L != null) {
                        te2Var.r0(L.a);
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
                oh2Var.g0();
                break;
            case 15:
                ((ap2) this.b).Z();
                break;
            case 16:
                vz2 vz2Var = (vz2) this.b;
                vz2Var.N0();
                vz2Var.T1 = editable.toString();
                vz2Var.U1.O(true);
                break;
            case 17:
                ho3 ho3Var = (ho3) this.b;
                if (!ho3Var.M) {
                    byte b3 = ho3Var.r;
                    if (b3 == 1) {
                        ho3Var.O = ho3Var.N.length();
                        ho3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z3 = true;
                        }
                        ho3Var.P = z3;
                        break;
                    } else if (b3 == 3 && TextUtils.isEmpty(editable)) {
                        ho3Var.o();
                        break;
                    }
                }
                break;
            case 18:
                fv3 fv3Var = (fv3) this.b;
                if (fv3Var.Y1 != fv3Var.getLineCount()) {
                    if (!fv3Var.Z1 && fv3Var.getMeasuredWidth() > 0) {
                        fv3Var.G(fv3Var.Y1, fv3Var.getLineCount());
                    }
                    fv3Var.Y1 = fv3Var.getLineCount();
                    break;
                }
                break;
            case 19:
                ((ge7) this.b).run();
                break;
            case 20:
                by3 by3Var = (by3) this.b;
                ImageView imageView = by3Var.r;
                l7 l7Var = by3Var.e;
                if (!by3Var.s) {
                    by3Var.d(false);
                    String obj3 = l7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj3) ? null : obj3;
                    ohc ohcVar = by3Var.x;
                    if (ohcVar != null) {
                        ohcVar.a(str3, -1);
                    }
                    ay3 ay3Var = by3Var.h;
                    if (ay3Var != null) {
                        ay3Var.O1(null);
                        by3Var.h.P1(TextUtils.isEmpty(obj3), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        q53 q53Var = q53.h;
                        translationX.setInterpolator(q53Var).start();
                        if (imageView != null && by3Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            by3Var.n = !by3Var.n;
                            imageView.animate().cancel();
                            if (by3Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(by3Var.n ? 1.0f : 0.7f).scaleY(by3Var.n ? 1.0f : 0.7f).alpha(by3Var.n ? 1.0f : 0.0f).withEndAction(new zw3(this, b)).setInterpolator(q53Var).setDuration(320L).setStartDelay(by3Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 21:
                k34 k34Var = (k34) this.b;
                k34Var.g(false);
                i34 i34Var = k34Var.d;
                String obj4 = i34Var.getText().toString();
                k34Var.b(obj4, true);
                j34 j34Var = k34Var.r;
                if (j34Var != null) {
                    j34Var.O1(null);
                    j34Var.P1(TextUtils.isEmpty(obj4), true);
                }
                k34Var.f(!TextUtils.isEmpty(obj4));
                if (i34Var != null) {
                    i34Var.clearAnimation();
                    i34Var.animate().translationX(0.0f).setInterpolator(q53.h).start();
                }
                k34Var.c(false);
                break;
            case 22:
                e54 e54Var = ((f54) this.b).c;
                if (e54Var != null) {
                    String trim = editable.toString().trim();
                    lo0 lo0Var = ((do0) e54Var).a;
                    lo0Var.m2 = trim;
                    lo0Var.a1(false, false);
                    lo0Var.a1(true, true);
                    break;
                }
                break;
            case 23:
                lh4 lh4Var = ((ih4) this.b).e;
                if (!TextUtils.equals(editable, lh4Var.x)) {
                    lh4Var.n = !TextUtils.isEmpty(editable);
                    lh4Var.x = gm.onlyEmojiSpans(editable);
                    zg4 zg4Var = lh4Var.J;
                    if (zg4Var != null) {
                        zg4Var.e(gm.cloneSpans(lh4Var.x, -1, zg4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    ah4 ah4Var = lh4Var.K;
                    if (ah4Var != null) {
                        ah4Var.r.setText(lh4.n0(lh4Var.x) ? ue6.M0(lh4Var.y ? 2131750692 : 2131750691, null) : null);
                    }
                    if (lh4Var.s && TextUtils.isEmpty(lh4Var.x)) {
                        lqaVar3 = ((e) lh4Var).simpleActionBar;
                        lqaVar3.setTitle(ue6.M0(2131750685, null));
                    } else {
                        lqaVar = ((e) lh4Var).simpleActionBar;
                        CharSequence charSequence = lh4Var.x;
                        lqaVar2 = ((e) lh4Var).simpleActionBar;
                        lqaVar.setTitle(gm.cloneSpans(charSequence, -1, lqaVar2.getTitleFontMetricsInt()));
                    }
                }
                lh4Var.l0(true);
                break;
            case 24:
                ps4 ps4Var = (ps4) this.b;
                if (!ps4Var.H.isEmpty() && editable.length() > 0 && ps4Var.K >= 0) {
                    ps4Var.K = -1;
                    ps4Var.f();
                }
                ps4Var.b();
                break;
            case 25:
                rf5 rf5Var = (rf5) this.b;
                if (rf5Var.f.r.length() != 0) {
                    pf5 pf5Var = rf5Var.w;
                    boolean z4 = pf5Var.n;
                    if (!z4) {
                        rf5Var.U = true;
                        rf5Var.T = true;
                        if (!z4) {
                            pf5Var.n = true;
                            pf5Var.f();
                        }
                        rf5Var.n.setFastScrollVisible(false);
                        rf5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    rf5Var.w.L(rf5Var.f.r.getText().toString());
                    rf5Var.s.e(true, false);
                    break;
                } else {
                    rf5Var.U = false;
                    rf5Var.T = false;
                    pf5 pf5Var2 = rf5Var.w;
                    if (pf5Var2.n) {
                        pf5Var2.n = false;
                        pf5Var2.f();
                    }
                    rf5Var.w.L(null);
                    rf5Var.n.setFastScrollVisible(true);
                    rf5Var.n.setVerticalScrollBarEnabled(false);
                    rf5Var.u0(0);
                    break;
                }
            case 26:
                zf6 zf6Var = (zf6) this.b;
                if (!zf6Var.c) {
                    zf6Var.E = false;
                    zf6Var.y = editable.toString();
                    zf6Var.Z(true);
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
                ki6 ki6Var = (ki6) obj;
                ei6 ei6Var = ki6Var.T;
                if (ki6Var.S) {
                    ki6Var.removeCallbacks(ei6Var);
                    ei6Var.run();
                    break;
                }
                break;
            default:
                cj6 cj6Var = (cj6) obj;
                aj6 aj6Var = cj6Var.y;
                if (cj6Var.x) {
                    cj6Var.removeCallbacks(aj6Var);
                    aj6Var.run();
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
                    jf1Var.c0(jf1Var.r);
                    break;
                }
                break;
            case 6:
                ui1 ui1Var = (ui1) obj;
                ui1Var.e0(ui1Var.y.getText().toString());
                break;
            case 11:
                wa2 wa2Var = (wa2) obj;
                if (!wa2Var.n0) {
                    String obj2 = wa2Var.b.getText().toString();
                    ff1 ff1Var2 = wa2Var.P;
                    if (ff1Var2 != null) {
                        ff1Var2.b(obj2);
                    }
                    wa2Var.c0(obj2);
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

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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        hb hbVar;
        int i;
        boolean z;
        gfb gfbVar;
        int i2;
        int i3;
        ArrayList arrayList;
        int[] iArr;
        int i4;
        int i5;
        int currentTop;
        int currentTop2;
        ata ataVar;
        ata ataVar2;
        ata ataVar3;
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
                if (oVar.i0.a0 && (hbVar = oVar.j0) != null) {
                    hbVar.setInput(editable != null ? editable.toString() : null);
                    break;
                }
                break;
            case 2:
                eu0 eu0Var = (eu0) this.b;
                qt0 qt0Var = eu0Var.t0;
                i = ((e) eu0Var).currentAccount;
                TLRPC.TL_payments_starsRevenueStats h = ou0.g(i).h(eu0Var.b, false);
                long j = h == null ? 0L : h.status.available_balance.amount;
                long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
                eu0Var.Z = parseLong;
                if (parseLong > j) {
                    eu0Var.Z = j;
                    z = true;
                    eu0Var.X = true;
                    eu0Var.a0.setText(Long.toString(j));
                    bu0 bu0Var = eu0Var.a0;
                    bu0Var.setSelection(bu0Var.getText().length());
                    eu0Var.X = false;
                } else {
                    z = true;
                }
                eu0Var.Y = eu0Var.Z == j ? z : false;
                ul.r(qt0Var);
                qt0Var.run();
                if (!eu0Var.X) {
                    eu0Var.Y = false;
                    break;
                }
                break;
            case 3:
                zc1 zc1Var = (zc1) this.b;
                if (zc1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                zc1Var.F(z2);
                break;
            case 4:
                qd1 qd1Var = (qd1) this.b;
                if (!qd1Var.H0 && qd1Var.G0 && (gfbVar = qd1Var.E0) != null) {
                    gfbVar.c = new SpannableStringBuilder(editable);
                    gfb gfbVar2 = qd1Var.E0;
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
                    int[] iArr2 = gfbVar2.d;
                    Object[] objArr = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? gfbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? gfbVar2.b : iArr2[iArr2.length - 1]);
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
                    gfbVar2.d = iArr3;
                    qd1Var.E0.e = true;
                    break;
                }
                break;
            case 5:
                cg1 cg1Var = ((wf1) this.b).c;
                if (cg1Var.r.startsWith("@")) {
                    cg1Var.r = cg1Var.r.substring(1);
                }
                if (cg1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i5 = ((e) cg1Var).currentAccount;
                    sb.append(qh7.s1(i5).P2);
                    sb.append("/");
                    sb.append(cg1Var.r);
                    String sb2 = sb.toString();
                    String a0 = fg6.a0("UsernameHelpLink", null, 2131743256, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1(b2, sb2, cg1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 7:
                TextUtils.isEmpty(((l32) this.b).P);
                ((l32) this.b).P = editable.toString().trim();
                ul.r(((l32) this.b).m0);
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
                    ul.f3(((l32) this.b).m0, 1500L);
                }
                ul.r(((l32) this.b).r0);
                if (!TextUtils.isEmpty(((l32) this.b).P)) {
                    l32 l32Var4 = (l32) this.b;
                    String str2 = l32Var4.P;
                    l32Var4.y0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty(qh7.s1(((l32) this.b).d.N2).n4.S.f)) ? false : true;
                    l32 l32Var5 = (l32) this.b;
                    if (!TextUtils.equals(l32Var5.q0, l32Var5.P)) {
                        ((l32) this.b).b0.clear();
                        ((l32) this.b).s0 = false;
                    }
                    ul.f3(((l32) this.b).r0, 1500L);
                }
                ((l32) this.b).g0();
                break;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                o42 o42Var = (o42) this.b;
                if (isEmpty) {
                    ie9 adapter = o42Var.L.getAdapter();
                    o42 o42Var2 = (o42) this.b;
                    if (adapter != o42Var2.Q) {
                        currentTop = o42Var2.getCurrentTop();
                        ((o42) this.b).S.setText(fg6.M0(2131747902, null));
                        ((o42) this.b).S.c();
                        o42 o42Var3 = (o42) this.b;
                        o42Var3.L.setAdapter(o42Var3.Q);
                        ((o42) this.b).Q.f();
                        if (currentTop > 0) {
                            ((o42) this.b).M.g1(0, -currentTop);
                        }
                    }
                } else {
                    j54 j54Var = o42Var.S;
                    if (j54Var != null) {
                        j54Var.setText(fg6.M0(2131747846, null));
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
                    ar3 ar3Var = Utilities.g;
                    j42 j42Var = new j42(k42Var, obj, i13, false ? (byte) 1 : (byte) 0);
                    k42Var.f = j42Var;
                    ar3Var.c(j42Var, 300L);
                    break;
                }
                break;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                y82 y82Var = (y82) this.b;
                xu xuVar = y82Var.L;
                j54 j54Var2 = y82Var.Q;
                v82 v82Var = y82Var.O;
                if (isEmpty2) {
                    if (xuVar.getAdapter() != v82Var) {
                        currentTop2 = y82Var.getCurrentTop();
                        j54Var2.c();
                        xuVar.setAdapter(v82Var);
                        v82Var.f();
                        if (currentTop2 > 0) {
                            y82Var.M.g1(0, -currentTop2);
                        }
                    }
                } else if (j54Var2 != null) {
                    j54Var2.setText(fg6.M0(2131747846, null));
                }
                w82 w82Var = y82Var.P;
                if (w82Var != null) {
                    y82 y82Var2 = w82Var.f;
                    xu xuVar2 = y82Var2.L;
                    ArrayList arrayList3 = w82Var.d;
                    arrayList3.clear();
                    w82Var.e = obj2;
                    String K3 = ul.K3(obj2);
                    if (K3.startsWith("/")) {
                        K3 = K3.substring(1);
                    }
                    ArrayList arrayList4 = d89.f(uic.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        c89 c89Var = (c89) arrayList4.get(i14);
                        if (!d89.g(c89Var.b)) {
                            String K32 = ul.K3(c89Var.b);
                            if (K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                                arrayList3.add(c89Var);
                            }
                        }
                    }
                    ie9 adapter2 = xuVar2.getAdapter();
                    w82 w82Var2 = y82Var2.P;
                    if (adapter2 != w82Var2) {
                        xuVar2.setAdapter(w82Var2);
                    }
                    w82Var.f();
                    break;
                }
                break;
            case 10:
                za2 za2Var = (za2) this.b;
                za2Var.r.j(5L, za2Var.w.getText().toString(), null, null);
                pc0 pc0Var = za2Var.e;
                if (pc0Var != null) {
                    pc0Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((ob2) this.b).b0();
                break;
            case 12:
                kf2 kf2Var = (kf2) this.b;
                lf2 lf2Var = kf2Var.e;
                if (!kf2Var.d) {
                    lf2Var.T = editable.toString();
                    ef9 L = lf2Var.b.L(lf2Var.v0);
                    if (L != null) {
                        lf2Var.r0(L.a);
                        break;
                    }
                }
                break;
            case 13:
                gi2 gi2Var = (gi2) this.b;
                gi2Var.y = false;
                ai2 ai2Var = gi2Var.G;
                ul.r(ai2Var);
                if (TextUtils.isEmpty(gi2Var.f.getText())) {
                    gi2Var.E = null;
                    gi2Var.d.b();
                } else {
                    gi2Var.y = true;
                    ul.f3(ai2Var, 800L);
                }
                gi2Var.c.h3.O(true);
                gi2Var.g0();
                break;
            case 15:
                ((sp2) this.b).Z();
                break;
            case 16:
                t03 t03Var = (t03) this.b;
                t03Var.N0();
                t03Var.T1 = editable.toString();
                t03Var.U1.O(true);
                break;
            case 17:
                ip3 ip3Var = (ip3) this.b;
                if (!ip3Var.M) {
                    byte b3 = ip3Var.r;
                    if (b3 == 1) {
                        ip3Var.O = ip3Var.N.length();
                        ip3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z3 = true;
                        }
                        ip3Var.P = z3;
                        break;
                    } else if (b3 == 3 && TextUtils.isEmpty(editable)) {
                        ip3Var.o();
                        break;
                    }
                }
                break;
            case 18:
                fw3 fw3Var = (fw3) this.b;
                if (fw3Var.Y1 != fw3Var.getLineCount()) {
                    if (!fw3Var.Z1 && fw3Var.getMeasuredWidth() > 0) {
                        fw3Var.H(fw3Var.Y1, fw3Var.getLineCount());
                    }
                    fw3Var.Y1 = fw3Var.getLineCount();
                    break;
                }
                break;
            case 19:
                ((pf7) this.b).run();
                break;
            case 20:
                bz3 bz3Var = (bz3) this.b;
                ImageView imageView = bz3Var.r;
                n7 n7Var = bz3Var.e;
                if (!bz3Var.s) {
                    bz3Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj3) ? null : obj3;
                    fkc fkcVar = bz3Var.x;
                    if (fkcVar != null) {
                        fkcVar.a(str3, -1);
                    }
                    az3 az3Var = bz3Var.h;
                    if (az3Var != null) {
                        az3Var.P1(null);
                        bz3Var.h.Q1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        n63 n63Var = n63.h;
                        translationX.setInterpolator(n63Var).start();
                        if (imageView != null && bz3Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            bz3Var.n = !bz3Var.n;
                            imageView.animate().cancel();
                            if (bz3Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(bz3Var.n ? 1.0f : 0.7f).scaleY(bz3Var.n ? 1.0f : 0.7f).alpha(bz3Var.n ? 1.0f : 0.0f).withEndAction(new dy3(this, b)).setInterpolator(n63Var).setDuration(320L).setStartDelay(bz3Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 21:
                k44 k44Var = (k44) this.b;
                k44Var.g(false);
                i44 i44Var = k44Var.d;
                String obj4 = i44Var.getText().toString();
                k44Var.b(obj4, true);
                j44 j44Var = k44Var.r;
                if (j44Var != null) {
                    j44Var.P1(null);
                    j44Var.Q1(TextUtils.isEmpty(obj4), true);
                }
                k44Var.f(!TextUtils.isEmpty(obj4));
                if (i44Var != null) {
                    i44Var.clearAnimation();
                    i44Var.animate().translationX(0.0f).setInterpolator(n63.h).start();
                }
                k44Var.c(false);
                break;
            case 22:
                e64 e64Var = ((f64) this.b).c;
                if (e64Var != null) {
                    String trim = editable.toString().trim();
                    dp0 dp0Var = ((vo0) e64Var).a;
                    dp0Var.m2 = trim;
                    dp0Var.a1(false, false);
                    dp0Var.a1(true, true);
                    break;
                }
                break;
            case 23:
                vi4 vi4Var = ((si4) this.b).e;
                if (!TextUtils.equals(editable, vi4Var.x)) {
                    vi4Var.n = !TextUtils.isEmpty(editable);
                    vi4Var.x = um.onlyEmojiSpans(editable);
                    ki4 ki4Var = vi4Var.J;
                    if (ki4Var != null) {
                        ki4Var.e(um.cloneSpans(vi4Var.x, -1, ki4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    li4 li4Var = vi4Var.K;
                    if (li4Var != null) {
                        li4Var.r.setText(vi4.n0(vi4Var.x) ? fg6.M0(vi4Var.y ? 2131750693 : 2131750692, null) : null);
                    }
                    if (vi4Var.s && TextUtils.isEmpty(vi4Var.x)) {
                        ataVar3 = ((e) vi4Var).simpleActionBar;
                        ataVar3.setTitle(fg6.M0(2131750686, null));
                    } else {
                        ataVar = ((e) vi4Var).simpleActionBar;
                        CharSequence charSequence = vi4Var.x;
                        ataVar2 = ((e) vi4Var).simpleActionBar;
                        ataVar.setTitle(um.cloneSpans(charSequence, -1, ataVar2.getTitleFontMetricsInt()));
                    }
                }
                vi4Var.l0(true);
                break;
            case 24:
                wt4 wt4Var = (wt4) this.b;
                if (!wt4Var.H.isEmpty() && editable.length() > 0 && wt4Var.K >= 0) {
                    wt4Var.K = -1;
                    wt4Var.f();
                }
                wt4Var.b();
                break;
            case 25:
                ah5 ah5Var = (ah5) this.b;
                if (ah5Var.f.r.length() != 0) {
                    yg5 yg5Var = ah5Var.w;
                    boolean z4 = yg5Var.n;
                    if (!z4) {
                        ah5Var.U = true;
                        ah5Var.T = true;
                        if (!z4) {
                            yg5Var.n = true;
                            yg5Var.f();
                        }
                        ah5Var.n.setFastScrollVisible(false);
                        ah5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    ah5Var.w.L(ah5Var.f.r.getText().toString());
                    ah5Var.s.e(true, false);
                    break;
                } else {
                    ah5Var.U = false;
                    ah5Var.T = false;
                    yg5 yg5Var2 = ah5Var.w;
                    if (yg5Var2.n) {
                        yg5Var2.n = false;
                        yg5Var2.f();
                    }
                    ah5Var.w.L(null);
                    ah5Var.n.setFastScrollVisible(true);
                    ah5Var.n.setVerticalScrollBarEnabled(false);
                    ah5Var.u0(0);
                    break;
                }
            case 26:
                kh6 kh6Var = (kh6) this.b;
                if (!kh6Var.c) {
                    kh6Var.E = false;
                    kh6Var.y = editable.toString();
                    kh6Var.Z(true);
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
                wf1 wf1Var = (wf1) obj;
                cg1 cg1Var = wf1Var.c;
                String str = cg1Var.r;
                cg1Var.r = charSequence == null ? "" : charSequence.toString();
                cg1 cg1Var2 = wf1Var.c;
                yf1 yf1Var = cg1Var2.F;
                if (yf1Var != null && str != null) {
                    yf1Var.b(cg1Var2.r);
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
                tl2 tl2Var = (tl2) obj;
                tl2Var.Y1 = charSequence.length() != 0;
                tl2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                tl2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new lt1(tl2Var, (byte) 15));
                boolean z = tl2Var.Y1;
                ValueAnimator valueAnimator = tl2Var.b2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    f10.o(1.5f, valueAnimator);
                    tl2Var.b2.setDuration(350L);
                }
                tl2Var.b2.start();
                tl2Var.m();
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
                vj6 vj6Var = (vj6) obj;
                pj6 pj6Var = vj6Var.T;
                if (vj6Var.S) {
                    vj6Var.removeCallbacks(pj6Var);
                    pj6Var.run();
                    break;
                }
                break;
            default:
                nk6 nk6Var = (nk6) obj;
                lk6 lk6Var = nk6Var.y;
                if (nk6Var.x) {
                    nk6Var.removeCallbacks(lk6Var);
                    lk6Var.run();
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
                wf1 wf1Var = (wf1) obj;
                cg1 cg1Var = wf1Var.c;
                String str = cg1Var.r;
                cg1Var.r = charSequence == null ? "" : charSequence.toString();
                cg1 cg1Var2 = wf1Var.c;
                yf1 yf1Var = cg1Var2.F;
                if (yf1Var != null && str != null) {
                    yf1Var.b(cg1Var2.r);
                }
                if (!cg1Var.n) {
                    cg1Var.c0(cg1Var.r);
                    break;
                }
                break;
            case 6:
                nj1 nj1Var = (nj1) obj;
                nj1Var.e0(nj1Var.y.getText().toString());
                break;
            case 11:
                ob2 ob2Var = (ob2) obj;
                if (!ob2Var.n0) {
                    String obj2 = ob2Var.b.getText().toString();
                    yf1 yf1Var2 = ob2Var.P;
                    if (yf1Var2 != null) {
                        yf1Var2.b(obj2);
                    }
                    ob2Var.c0(obj2);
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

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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
        wfb wfbVar;
        ArrayList arrayList;
        int[] iArr;
        int i2;
        int i3;
        int currentTop;
        int currentTop2;
        mta mtaVar;
        mta mtaVar2;
        mta mtaVar3;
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
                egd h = bv0.g(i).h(ru0Var.b, false);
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
                id1 id1Var = (id1) this.b;
                if (id1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                id1Var.F(z2);
                break;
            case 7:
                ae1 ae1Var = (ae1) this.b;
                if (!ae1Var.K0 && ae1Var.J0 && (wfbVar = ae1Var.H0) != null) {
                    wfbVar.c = new SpannableStringBuilder(editable);
                    wfb wfbVar2 = ae1Var.H0;
                    long[] jArr = zfb.L;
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
                    int[] iArr2 = wfbVar2.d;
                    boolean z3 = iArr2 != null && iArr2.length == (size << 2);
                    long j2 = (iArr2 == null || iArr2.length < 4) ? wfbVar2.a : iArr2[2];
                    long max = Math.max(j2, (iArr2 == null || iArr2.length < 4) ? wfbVar2.b : iArr2[iArr2.length - 1]);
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
                    wfbVar2.d = iArr3;
                    ae1Var.H0.e = true;
                    break;
                }
                break;
            case 8:
                mg1 mg1Var = ((gg1) this.b).c;
                if (mg1Var.r.startsWith("@")) {
                    mg1Var.r = mg1Var.r.substring(1);
                }
                if (mg1Var.r.length() > 0) {
                    StringBuilder sb = new StringBuilder("https://");
                    i3 = ((e) mg1Var).currentAccount;
                    sb.append(gj7.w1(i3).S2);
                    sb.append("/");
                    sb.append(mg1Var.r);
                    String sb2 = sb.toString();
                    String a0 = ki6.a0("UsernameHelpLink", null, 2131743108, sb2);
                    int indexOf = a0.indexOf(sb2);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new q1(true ? (byte) 1 : (byte) 0, sb2, mg1Var), indexOf, sb2.length() + indexOf, 33);
                        break;
                    }
                }
                break;
            case 9:
                TextUtils.isEmpty(((f32) this.b).S);
                ((f32) this.b).S = editable.toString().trim();
                nm.r(((f32) this.b).p0);
                if (!TextUtils.isEmpty(((f32) this.b).S)) {
                    f32 f32Var = (f32) this.b;
                    String str = f32Var.S;
                    f32Var.o0 = str != null && str.length() >= 0;
                    f32 f32Var2 = (f32) this.b;
                    if (!TextUtils.equals(f32Var2.n0, f32Var2.S)) {
                        ((f32) this.b).d0.clear();
                        f32 f32Var3 = (f32) this.b;
                        f32Var3.q0 = 0;
                        f32Var3.r0 = false;
                    }
                    nm.i3(((f32) this.b).p0, 1500L);
                }
                nm.r(((f32) this.b).u0);
                if (!TextUtils.isEmpty(((f32) this.b).S)) {
                    f32 f32Var4 = (f32) this.b;
                    String str2 = f32Var4.S;
                    f32Var4.B0 = (str2 == null || str2.length() < 3 || TextUtils.isEmpty((String) gj7.w1(((f32) this.b).d.Q2).r4.W.g)) ? false : true;
                    f32 f32Var5 = (f32) this.b;
                    if (!TextUtils.equals(f32Var5.t0, f32Var5.S)) {
                        ((f32) this.b).e0.clear();
                        ((f32) this.b).v0 = false;
                    }
                    nm.i3(((f32) this.b).u0, 1500L);
                }
                ((f32) this.b).h0();
                break;
            case 10:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                i42 i42Var = (i42) this.b;
                if (isEmpty) {
                    of9 adapter = i42Var.O.getAdapter();
                    i42 i42Var2 = (i42) this.b;
                    if (adapter != i42Var2.T) {
                        currentTop = i42Var2.getCurrentTop();
                        ((i42) this.b).V.setText(ki6.M0(2131747792, null));
                        ((i42) this.b).V.c();
                        i42 i42Var3 = (i42) this.b;
                        i42Var3.O.setAdapter(i42Var3.T);
                        ((i42) this.b).T.f();
                        if (currentTop > 0) {
                            ((i42) this.b).P.g1(0, -currentTop);
                        }
                    }
                } else {
                    g64 g64Var = i42Var.V;
                    if (g64Var != null) {
                        g64Var.setText(ki6.M0(2131747736, null));
                    }
                }
                e42 e42Var = ((i42) this.b).U;
                if (e42Var != null) {
                    if (((d42) e42Var.n) != null) {
                        Utilities.g.a((d42) e42Var.n);
                        e42Var.n = null;
                    }
                    int i11 = e42Var.f + 1;
                    e42Var.f = i11;
                    is3 is3Var = Utilities.g;
                    d42 d42Var = new d42(e42Var, obj, i11, r14);
                    e42Var.n = d42Var;
                    is3Var.c(d42Var, 300L);
                    break;
                }
                break;
            case 11:
                ((m52) this.b).x0();
                break;
            case 12:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                t82 t82Var = (t82) this.b;
                ov ovVar = t82Var.O;
                g64 g64Var2 = t82Var.T;
                q82 q82Var = t82Var.R;
                if (isEmpty2) {
                    if (ovVar.getAdapter() != q82Var) {
                        currentTop2 = t82Var.getCurrentTop();
                        g64Var2.c();
                        ovVar.setAdapter(q82Var);
                        q82Var.f();
                        if (currentTop2 > 0) {
                            t82Var.P.g1(0, -currentTop2);
                        }
                    }
                } else if (g64Var2 != null) {
                    g64Var2.setText(ki6.M0(2131747736, null));
                }
                r82 r82Var = t82Var.S;
                if (r82Var != null) {
                    t82 t82Var2 = (t82) r82Var.h;
                    ov ovVar2 = t82Var2.O;
                    ArrayList arrayList3 = (ArrayList) r82Var.e;
                    arrayList3.clear();
                    r82Var.f = obj2;
                    String N3 = nm.N3(obj2);
                    if (N3.startsWith("/")) {
                        N3 = N3.substring(1);
                    }
                    ArrayList arrayList4 = q99.f(b6f.w0).b;
                    for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                        p99 p99Var = (p99) arrayList4.get(i12);
                        if (!q99.g(p99Var.b)) {
                            String N32 = nm.N3(p99Var.b);
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                arrayList3.add(p99Var);
                            }
                        }
                    }
                    of9 adapter2 = ovVar2.getAdapter();
                    r82 r82Var2 = t82Var2.S;
                    if (adapter2 != r82Var2) {
                        ovVar2.setAdapter(r82Var2);
                    }
                    r82Var.f();
                    break;
                }
                break;
            case 13:
                ab2 ab2Var = (ab2) this.b;
                ab2Var.r.j(5L, ab2Var.w.getText().toString(), null, null);
                od0 od0Var = ab2Var.e;
                if (od0Var != null) {
                    od0Var.invalidate();
                    break;
                }
                break;
            case 14:
                ((nb2) this.b).j0();
                break;
            case 15:
                kf2 kf2Var = (kf2) this.b;
                lf2 lf2Var = kf2Var.e;
                if (!kf2Var.d) {
                    lf2Var.W = editable.toString();
                    kg9 N = lf2Var.b.N(lf2Var.y0);
                    if (N != null) {
                        lf2Var.z0(N.a);
                        break;
                    }
                }
                break;
            case 16:
                hi2 hi2Var = (hi2) this.b;
                hi2Var.y = false;
                ai2 ai2Var = hi2Var.J;
                nm.r(ai2Var);
                if (TextUtils.isEmpty(hi2Var.f.getText())) {
                    hi2Var.H = null;
                    hi2Var.d.b();
                } else {
                    hi2Var.y = true;
                    nm.i3(ai2Var, 800L);
                }
                hi2Var.c.j3.O(true);
                hi2Var.o0();
                break;
            case 17:
                break;
            case 18:
                ((tp2) this.b).h0();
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
                    tg4.g(e, true);
                    return;
                }
            case 20:
                m03 m03Var = (m03) this.b;
                m03Var.O0();
                m03Var.W1 = editable.toString();
                m03Var.X1.O(true);
                break;
            case 21:
                mq3 mq3Var = (mq3) this.b;
                if (!mq3Var.P) {
                    byte b = mq3Var.r;
                    if (b == 1) {
                        mq3Var.R = mq3Var.Q.length();
                        mq3Var.L = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z = true;
                        }
                        mq3Var.S = z;
                        break;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        mq3Var.l();
                        break;
                    }
                }
                break;
            case 22:
                nx3 nx3Var = (nx3) this.b;
                if (nx3Var.b2 != nx3Var.getLineCount()) {
                    if (!nx3Var.c2 && nx3Var.getMeasuredWidth() > 0) {
                        nx3Var.H(nx3Var.b2, nx3Var.getLineCount());
                    }
                    nx3Var.b2 = nx3Var.getLineCount();
                    break;
                }
                break;
            case 23:
                ((gh7) this.b).run();
                break;
            case 24:
                o04 o04Var = (o04) this.b;
                ImageView imageView = o04Var.r;
                l7 l7Var = o04Var.e;
                if (!o04Var.s) {
                    o04Var.d(false);
                    String obj4 = l7Var.getText().toString();
                    String str3 = TextUtils.isEmpty(obj4) ? null : obj4;
                    w7f w7fVar = o04Var.x;
                    if (w7fVar != null) {
                        w7fVar.a(str3, -1);
                    }
                    n04 n04Var = o04Var.h;
                    if (n04Var != null) {
                        n04Var.R1(null);
                        o04Var.h.S1(TextUtils.isEmpty(obj4), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        h63 h63Var = h63.h;
                        translationX.setInterpolator(h63Var).start();
                        if (imageView != null && o04Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            o04Var.n = !o04Var.n;
                            imageView.animate().cancel();
                            if (o04Var.n) {
                                imageView.setVisibility(0);
                            }
                            imageView.animate().scaleX(o04Var.n ? 1.0f : 0.7f).scaleY(o04Var.n ? 1.0f : 0.7f).alpha(o04Var.n ? 1.0f : 0.0f).withEndAction(new wy3((Object) this, (byte) 7)).setInterpolator(h63Var).setDuration(320L).setStartDelay(o04Var.n ? 240L : 0L).start();
                            break;
                        }
                    }
                }
                break;
            case 25:
                h34 h34Var = (h34) this.b;
                h34Var.g(false);
                g54 g54Var = h34Var.d;
                String obj5 = g54Var.getText().toString();
                h34Var.b(obj5, true);
                h54 h54Var = h34Var.r;
                if (h54Var != null) {
                    h54Var.R1(null);
                    h54Var.S1(TextUtils.isEmpty(obj5), true);
                }
                h34Var.f(!TextUtils.isEmpty(obj5));
                if (g54Var != null) {
                    g54Var.clearAnimation();
                    g54Var.animate().translationX(0.0f).setInterpolator(h63.h).start();
                }
                h34Var.c(false);
                break;
            case 26:
                d74 d74Var = ((e74) this.b).c;
                if (d74Var != null) {
                    String trim2 = editable.toString().trim();
                    yp0 yp0Var = ((qp0) d74Var).a;
                    yp0Var.p2 = trim2;
                    yp0Var.b1(false, false);
                    yp0Var.b1(true, true);
                    break;
                }
                break;
            case 27:
                hk4 hk4Var = ((ek4) this.b).e;
                if (!TextUtils.equals(editable, hk4Var.x)) {
                    hk4Var.n = !TextUtils.isEmpty(editable);
                    hk4Var.x = nn.onlyEmojiSpans(editable);
                    xj4 xj4Var = hk4Var.M;
                    if (xj4Var != null) {
                        xj4Var.e(nn.cloneSpans(hk4Var.x, -1, xj4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    yj4 yj4Var = hk4Var.N;
                    if (yj4Var != null) {
                        yj4Var.r.setText(hk4.v0(hk4Var.x) ? ki6.M0(hk4Var.y ? 2131750658 : 2131750657, null) : null);
                    }
                    if (hk4Var.s && TextUtils.isEmpty(hk4Var.x)) {
                        mtaVar3 = ((e) hk4Var).simpleActionBar;
                        mtaVar3.setTitle(ki6.M0(2131750651, null));
                    } else {
                        mtaVar = ((e) hk4Var).simpleActionBar;
                        CharSequence charSequence = hk4Var.x;
                        mtaVar2 = ((e) hk4Var).simpleActionBar;
                        mtaVar.setTitle(nn.cloneSpans(charSequence, -1, mtaVar2.getTitleFontMetricsInt()));
                    }
                }
                hk4Var.t0(true);
                break;
            case 28:
                iv4 iv4Var = (iv4) this.b;
                if (!iv4Var.K.isEmpty() && editable.length() > 0 && iv4Var.N >= 0) {
                    iv4Var.N = -1;
                    iv4Var.f();
                }
                iv4Var.b();
                break;
            default:
                String lowerCase = editable.toString().trim().toLowerCase();
                b25 b25Var = (b25) this.b;
                if (!lowerCase.equals(b25Var.u1)) {
                    boolean z4 = b25Var.O1 <= 0;
                    b25Var.u1 = lowerCase;
                    b25Var.A0();
                    tb6 tb6Var = b25Var.M1;
                    if (tb6Var != null) {
                        int i13 = b25Var.C1;
                        if (!z4) {
                            i13 -= b25Var.O1;
                        }
                        tb6Var.g1(0, -i13);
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
                gg1 gg1Var = (gg1) obj;
                mg1 mg1Var = gg1Var.c;
                String str = mg1Var.r;
                mg1Var.r = charSequence == null ? "" : charSequence.toString();
                mg1 mg1Var2 = gg1Var.c;
                ig1 ig1Var = mg1Var2.I;
                if (ig1Var != null && str != null) {
                    ig1Var.b(mg1Var2.r);
                    break;
                }
                break;
            case 17:
                sl2 sl2Var = (sl2) obj;
                sl2Var.b2 = charSequence.length() != 0;
                sl2Var.Z1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                sl2Var.e2 = ofFloat;
                ofFloat.addUpdateListener(new ht1(sl2Var, (byte) 16));
                boolean z = sl2Var.b2;
                ValueAnimator valueAnimator = sl2Var.e2;
                if (z) {
                    valueAnimator.setDuration(220L);
                } else {
                    h50.p(1.5f, valueAnimator);
                    sl2Var.e2.setDuration(350L);
                }
                sl2Var.e2.start();
                sl2Var.m();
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
                    r7Var.E();
                    break;
                }
                break;
            case 8:
                gg1 gg1Var = (gg1) obj;
                mg1 mg1Var = gg1Var.c;
                String str = mg1Var.r;
                mg1Var.r = charSequence == null ? "" : charSequence.toString();
                mg1 mg1Var2 = gg1Var.c;
                ig1 ig1Var = mg1Var2.I;
                if (ig1Var != null && str != null) {
                    ig1Var.b(mg1Var2.r);
                }
                if (!mg1Var.n) {
                    mg1Var.k0(mg1Var.r);
                    break;
                }
                break;
            case 14:
                nb2 nb2Var = (nb2) obj;
                if (!nb2Var.q0) {
                    String obj2 = nb2Var.b.getText().toString();
                    ig1 ig1Var2 = nb2Var.S;
                    if (ig1Var2 != null) {
                        ig1Var2.b(obj2);
                    }
                    nb2Var.k0(obj2);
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

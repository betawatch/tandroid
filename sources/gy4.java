// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gy4 extends nx0 {
    public static final int[] G1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public oj A1;
    public int B1;
    public int C1;
    public final dva D1;
    public final gn2[] E1;
    public final gn2[] F1;
    public final ie0 l1;
    public final TL_stars.TL_starGiftUnique m1;
    public final String n1;
    public final long o1;
    public final ck5 p1;
    public final TextView q1;
    public final EditTextBoldCursor r1;
    public final TextView s1;
    public final TextView t1;
    public final TextView u1;
    public final d51 v1;
    public final in w1;
    public final ImageView x1;
    public final ImageView y1;
    public final rq9 z1;

    public gy4(final int i, final long j, dva dvaVar, final trb trbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, trbVar, context, true);
        long j2;
        boolean z;
        TLRPC.User X1;
        rq9 rq9Var = new rq9((byte) 5);
        uh2[] uh2VarArr = (uh2[]) rq9Var.b;
        this.z1 = rq9Var;
        this.E1 = new gn2[1];
        this.F1 = new gn2[1];
        this.a = i;
        this.o1 = j;
        this.m1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.n1 = uv6.m(tL_starGiftUnique.num, ',', sb);
        this.D1 = dvaVar;
        this.E = true;
        this.Q0 = true;
        int i2 = xrb.a7;
        u0(i2);
        L(i2);
        this.b0 = i2;
        e1b v = e1b.v(i, true);
        if (v.b) {
            a.t();
            if (g11.a()) {
                j2 = 0;
            } else {
                a.q();
                TL_stars.StarsAmount m = v.m();
                j2 = 0;
                if (m.nanos == 0 && m.amount == 0) {
                    z = false;
                }
            }
            z = true;
        } else {
            z = false;
            j2 = 0;
        }
        if (j > j2 && ef7.s1(i).Y1(j) == null && (X1 = ef7.s1(i).X1(Long.valueOf(j))) != null) {
            ef7.s1(i).f3(X1, 0, false, null);
        }
        gr grVar = ef7.s1(i).l4;
        long j3 = tL_starGiftUnique.offer_min_stars;
        pj pjVar = pj.a;
        oj h = oj.h(j3, pjVar);
        boolean z2 = z;
        oj h2 = oj.h(Math.max(h.a() << 1, grVar.p.f()), pjVar);
        pj pjVar2 = pj.b;
        oj j4 = oj.j(Math.max(h.e(pjVar2).o(2).b, grVar.q.f()), pjVar2);
        oj j5 = oj.j(Math.max(j4.b << 1, grVar.r.f()), pjVar2);
        pj pjVar3 = h.a;
        byte b = 4;
        if (pjVar3 == h2.a) {
            uh2VarArr[pjVar3.ordinal()] = new uh2(h, h2, b);
        }
        pj pjVar4 = j4.a;
        if (pjVar4 == j5.a) {
            uh2VarArr[pjVar4.ordinal()] = new uh2(j4, j5, b);
        }
        LinearLayout i3 = jl9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(8388627);
        int i4 = xrb.G6;
        vsb.X(textView, i4, trbVar);
        i3.addView(textView, rwe.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r1 = editTextBoldCursor;
        if (z2) {
            ck5 ck5Var = new ck5(context, trbVar);
            this.p1 = ck5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(xd6.M0(2131744022, null));
            arrayList.add(xd6.M0(2131744021, null));
            ck5Var.b(arrayList, new bf1(this, (byte) 2));
            i3.addView(ck5Var, rwe.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.p1 = null;
        }
        LinearLayout E0 = rw7.E0(context, trbVar);
        i3.addView(E0, rwe.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.q1 = textView2;
        ls2.s(textView2, 1, 15.0f);
        vsb.X(textView2, xrb.L6, trbVar);
        E0.addView(textView2, rwe.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        E0.addView(frameLayout, rwe.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.x1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        frameLayout.addView(imageView, rwe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.y1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView2, rwe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(hl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i5 = xrb.o6;
        editTextBoldCursor.setCursorColor(xrb.v0(i5, trbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(xrb.v0(xrb.H6, trbVar));
        vsb.X(editTextBoldCursor, i4, trbVar);
        frameLayout.addView(editTextBoldCursor, rwe.d(-1, -1.0f, lq7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        in inVar = new in(context, false, false, false);
        this.w1 = inVar;
        int i6 = xrb.y6;
        vsb.U(inVar, i6, trbVar);
        inVar.setTextSize(hl.M(17.0f));
        inVar.setGravity(5);
        frameLayout.addView(inVar, rwe.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.s1 = textView3;
        textView3.setTextSize(1, 14.0f);
        i3.addView(textView3, rwe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout E02 = rw7.E0(context, trbVar);
        E02.setOrientation(0);
        E02.setGravity(16);
        i3.addView(E02, rwe.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        se4.v(16.0f, 2131749667, 1, textView4, null);
        vsb.X(textView4, i4, trbVar);
        TextView m2 = tn8.m(E02, textView4, rwe.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(hl.M(4.0f));
        vsb.X(m2, i5, trbVar);
        E02.addView(m2, rwe.t(-2, -1, 16, 0, 0, 14, 0));
        E02.setOnClickListener(new yh3(this, (byte) 24));
        TextView textView5 = new TextView(context);
        this.u1 = textView5;
        textView5.setTextSize(1, 14.0f);
        vsb.X(textView5, i6, trbVar);
        i3.addView(textView5, rwe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        d51 i7 = irb.i(24, trbVar, context, true);
        this.v1 = i7;
        i7.setOnClickListener(new View.OnClickListener() { // from class: cy4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8;
                gy4 gy4Var;
                int i9;
                gy4 gy4Var2 = gy4.this;
                if (gy4Var2.v1.e0) {
                    int i10 = i;
                    if (ef7.s1(i10).x2()) {
                        i5.b(i10);
                        return;
                    }
                    e1b u = e1b.u(i10, gy4Var2.A1.a);
                    oj m3 = u.e ? oj.m(u.m()) : null;
                    pj pjVar5 = pj.a;
                    pj pjVar6 = pj.b;
                    if (m3 != null) {
                        long j6 = m3.b;
                        oj ojVar = gy4Var2.A1;
                        if (j6 >= ojVar.b) {
                            String str = gy4Var2.n1;
                            long j7 = gy4Var2.o1;
                            String d = ojVar.d();
                            final boolean z3 = gy4Var2.A1.a == pjVar6;
                            LinearLayout linearLayout = new LinearLayout(gy4Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(gy4Var2.getContext());
                            textView6.setText(xd6.M0(2131749669, null));
                            int i11 = xrb.j5;
                            se4.x(textView6, i11, gy4Var2.J0, 1, 20.0f);
                            linearLayout.addView(textView6, rwe.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(gy4Var2.getContext());
                            vsb.X(textView7, i11, gy4Var2.J0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(hl.T2(gy4Var2.A1.a == pjVar5 ? xd6.a0(null, null, 2131749620, d, ig3.s(j7), str) : xd6.a0(null, null, 2131749619, d, ig3.s(j7), str)));
                            linearLayout.addView(textView7, rwe.t(-1, -2, 48, 24, 4, 24, 4));
                            fnb fnbVar = new fnb(gy4Var2.getContext(), gy4Var2.J0);
                            final long M1 = ef7.s1(gy4Var2.a).M1(j7);
                            final oj h3 = oj.h(M1, pjVar5);
                            fnbVar.g(xd6.M0(2131749641, null), h3b.a1(z3, xd6.a0(null, null, 2131749677, d), 0.8f, null), null, null);
                            if (M1 > 0) {
                                i8 = 0;
                                fnbVar.g(xd6.M0(2131749642, null), h3b.a1(false, xd6.a0(null, null, 2131749677, h3.d()), 0.8f, null), null, null);
                            } else {
                                i8 = 0;
                            }
                            fnbVar.g(xd6.M0(2131749643, null), xd6.G(gy4Var2.B1 / 3600, "GiftOfferHours", new Object[i8]), null, null);
                            linearLayout.addView(fnbVar, rwe.t(-1, -2, 48, 23, 16, 23, 4));
                            kba.B(gy4Var2.a);
                            final long D = kba.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (M1 == 0) {
                                spannableStringBuilder.append((CharSequence) h3b.U0(xd6.a0(null, null, 2131749649, d), z3));
                                gy4Var = gy4Var2;
                                i9 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(xd6.V(null, null, 2131749648, h3b.U0(xd6.a0(null, null, 2131749647, d), true), h3b.S0(xd6.a0(null, null, 2131749647, h3.d()))));
                                gy4Var = gy4Var2;
                                i9 = 0;
                            } else {
                                gy4Var = gy4Var2;
                                String d2 = oj.j(gy4Var2.A1.b + h3.b, pjVar5).d();
                                i9 = 0;
                                spannableStringBuilder.append((CharSequence) h3b.S0(xd6.a0(null, null, 2131749649, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i9, gy4Var.J0, gy4Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final gy4 gy4Var3 = gy4Var;
                            alertDialog$Builder.j(spannableStringBuilder, new fd() { // from class: ey4
                                @Override // fd
                                public final void u(id idVar, int i12) {
                                    long j8 = M1;
                                    gy4 gy4Var4 = gy4.this;
                                    if (j8 > 0) {
                                        int i13 = gy4Var4.a;
                                        pj pjVar7 = pj.a;
                                        e1b u2 = e1b.u(i13, pjVar7);
                                        oj m4 = u2.e ? oj.m(u2.m()) : null;
                                        oj h4 = z3 ? oj.h(j8, pjVar7) : oj.j(gy4Var4.A1.b + h3.b, pjVar7);
                                        if (m4 == null || m4.b < h4.b) {
                                            new x2b(gy4Var4.getContext(), gy4Var4.J0, h4.a(), 14, null, null, gy4Var4.o1).show();
                                            return;
                                        }
                                    }
                                    m01 g = idVar.g(-1, true, true);
                                    g.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = gy4Var4.A1.q();
                                    tL_sendStarGiftOffer.peer = ef7.s1(gy4Var4.a).j1(gy4Var4.o1);
                                    tL_sendStarGiftOffer.duration = gy4Var4.B1;
                                    tL_sendStarGiftOffer.slug = gy4Var4.m1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (j8 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(gy4Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p((Object) gy4Var4, (Object) g, (Object) idVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            id idVar = alertDialog$Builder.a;
                            idVar.Y0 = true;
                            idVar.show();
                            return;
                        }
                    }
                    oj ojVar2 = gy4Var2.A1;
                    pj pjVar7 = ojVar2.a;
                    Context context2 = context;
                    trb trbVar2 = trbVar;
                    if (pjVar7 == pjVar5) {
                        new x2b(context2, trbVar2, ojVar2.a(), 14, null, null, j).show();
                    } else if (pjVar7 == pjVar6) {
                        new plb(context2, trbVar2, ojVar2, null).show();
                    }
                }
            }
        });
        i3.addView(i7, rwe.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.O = i3;
        ie0 ie0Var = new ie0(i, trbVar, context);
        this.l1 = ie0Var;
        c3f.a(ie0Var);
        ie0Var.setOnClickListener(new dy4(this, context, trbVar, (byte) 0));
        this.c.addView(ie0Var, rwe.d(-2, -2.0f, 49, 0.0f, (hl.m / hl.p) + 8.0f, 0.0f, 0.0f));
        F0(oj.j(0L, pjVar), false, true, false);
        G0(86400, false);
        editTextBoldCursor.addTextChangedListener(new fy4(this));
    }

    public final void E0(boolean z) {
        boolean z2 = this.C1 == 0 && this.A1.b > 0;
        d51 d51Var = this.v1;
        if (d51Var.e0 != z2) {
            d51Var.setEnabled(z2);
            d51Var.setClickable(z2);
            if (z) {
                tn8.s(d51Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                d51Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void F0(oj ojVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        oj ojVar2 = ojVar;
        pj pjVar = pj.a;
        pj pjVar2 = pj.b;
        oj ojVar3 = this.A1;
        int i = this.C1;
        this.C1 = 0;
        if (ojVar2 != null) {
            this.A1 = ojVar2;
        } else {
            ojVar2 = oj.j(0L, ojVar3.a);
            this.A1 = ojVar2;
            this.C1 |= 1;
        }
        long j = ((oj) ((uh2[]) this.z1.b)[ojVar2.a.ordinal()].c).b;
        oj ojVar4 = this.A1;
        if (j < ojVar4.b) {
            this.C1 |= 4;
        }
        if (!ojVar4.l() && ((oj) ((uh2[]) this.z1.b)[this.A1.a.ordinal()].b).b > this.A1.b) {
            this.C1 |= 2;
        }
        boolean z5 = z2 || ojVar3.a != this.A1.a;
        boolean z6 = z2 || ojVar3.b != this.A1.b;
        boolean z7 = z2 || i != this.C1;
        if (z5) {
            ImageView imageView = this.y1;
            rq9 rq9Var = this.z1;
            TextView textView = this.u1;
            EditTextBoldCursor editTextBoldCursor = this.r1;
            ck5 ck5Var = this.p1;
            boolean z8 = false;
            if (ck5Var != null) {
                ck5Var.a(this.A1.a == pjVar ? 0 : 1, z3);
            }
            String s = ig3.s(this.o1);
            pj pjVar3 = this.A1.a;
            if (pjVar3 == pjVar) {
                jl9.q(null, null, 2131749666, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((oj) ((uh2[]) rq9Var.b)[this.A1.a.ordinal()].c).a()).length())});
            } else if (pjVar3 == pjVar2) {
                jl9.q(null, null, 2131749665, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((oj) ((uh2[]) rq9Var.b)[this.A1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.x1;
            if (z3) {
                imageView2.animate().alpha(this.A1.a == pjVar ? 1.0f : 0.0f).scaleX(this.A1.a == pjVar ? 1.0f : 0.0f).scaleY(this.A1.a == pjVar ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.A1.a == pjVar2 ? 1.0f : 0.0f).scaleX(this.A1.a == pjVar2 ? 1.0f : 0.0f).scaleY(this.A1.a == pjVar2 ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.A1.a == pjVar ? 1.0f : 0.0f);
                imageView.setAlpha(this.A1.a == pjVar2 ? 1.0f : 0.0f);
            }
            ie0 ie0Var = this.l1;
            z4 = z8;
            if (ie0Var != null) {
                pj pjVar4 = this.A1.a;
                z4 = z8;
                if (ie0Var.e != pjVar4) {
                    ie0Var.e = pjVar4;
                    ie0Var.b();
                    z4 = z8;
                }
            }
        } else {
            z4 = 0;
        }
        if (z5 || z7) {
            this.q1.setText(xd6.M0(this.A1.a == pjVar ? 2131749636 : 2131749628, null));
            rq9 rq9Var2 = this.z1;
            String str = this.n1;
            TextView textView2 = this.s1;
            pj pjVar5 = this.A1.a;
            int i2 = this.C1;
            if ((i2 & 4) != 0) {
                int i3 = pjVar5 == pjVar ? 2131749634 : 2131749626;
                String d = ((oj) ((uh2[]) rq9Var2.b)[pjVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                jl9.q(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = pjVar5 == pjVar ? 2131749633 : 2131749625;
                String d2 = ((oj) ((uh2[]) rq9Var2.b)[pjVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                jl9.q(null, null, i4, objArr2, textView2);
            } else {
                int i5 = pjVar5 == pjVar ? 2131749635 : 2131749627;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                jl9.q(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.C1 & (-9)) != 0 ? true : z4;
            vsb.X(textView2, z9 ? xrb.q7 : xrb.y6, this.J0);
            vsb.X(this.r1, z9 ? xrb.q7 : xrb.G6, this.J0);
        }
        if (z5 || z6 || z7) {
            oj ojVar5 = this.A1;
            boolean z10 = ojVar5.a == pjVar2 ? true : z4;
            d51 d51Var = this.v1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? ojVar5.b() : xd6.E(ojVar5.a(), ',');
            d51Var.i(h3b.s1(h3b.Y0(z10, xd6.a0(null, null, 2131749670, objArr4), z10 ? this.F1 : this.E1), z10), z3, true);
            E0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            pj pjVar6 = this.A1.a;
            int i6 = this.a;
            double d3 = pjVar6 == pjVar2 ? ef7.s1(i6).l4.k.i : ef7.s1(i6).l4.B3.i * 1.0E-5d;
            di0.h();
            sb.append(di0.f("USD", 2, (long) (this.A1.c() * d3 * 100.0d), z4));
            this.w1.c(sb, z3, true);
        }
        if (z && z6) {
            String b = this.A1.b();
            this.r1.setText(b);
            this.r1.setSelection(b.length());
        }
    }

    public final void G0(int i, boolean z) {
        if (this.B1 != i) {
            this.B1 = i;
            String G = xd6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.t1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.o6, this.J0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        E0(z);
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        hl.e3(new qm4(this, (byte) 15), 50L);
    }
}

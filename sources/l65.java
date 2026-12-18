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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l65 extends jz0 {
    public static final int[] F1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public int A1;
    public int B1;
    public final u8b C1;
    public final mq2[] D1;
    public final mq2[] E1;
    public final cg0 k1;
    public final TL_stars.TL_starGiftUnique l1;
    public final String m1;
    public final long n1;
    public final dt5 o1;
    public final TextView p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final TextView s1;
    public final TextView t1;
    public final f71 u1;
    public final ko v1;
    public final ImageView w1;
    public final ImageView x1;
    public final y2a y1;
    public jk z1;

    public l65(final int i, final long j, u8b u8bVar, final f6c f6cVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, f6cVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        y2a y2aVar = new y2a((byte) 4);
        yk2[] yk2VarArr = (yk2[]) y2aVar.b;
        this.y1 = y2aVar;
        this.D1 = new mq2[1];
        this.E1 = new mq2[1];
        this.a = i;
        this.n1 = j;
        this.l1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.m1 = ny6.k(tL_starGiftUnique.num, ',', sb);
        this.C1 = u8bVar;
        this.y = true;
        this.R0 = true;
        int i2 = j6c.U6;
        o0(i2);
        G(i2);
        this.d0 = i2;
        afb v = afb.v(i, true);
        if (v.b) {
            a.t();
            if (g31.a()) {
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
        if (j > j2 && ep7.s1(i).Y1(j) == null && (X1 = ep7.s1(i).X1(Long.valueOf(j))) != null) {
            ep7.s1(i).f3(X1, 0, false, null);
        }
        hs hsVar = ep7.s1(i).q4;
        long j3 = tL_starGiftUnique.offer_min_stars;
        kk kkVar = kk.a;
        jk h = jk.h(j3, kkVar);
        boolean z2 = z;
        jk h2 = jk.h(Math.max(h.a() << 1, hsVar.p.f()), kkVar);
        kk kkVar2 = kk.b;
        jk j4 = jk.j(Math.max(h.e(kkVar2).o(2).b, hsVar.q.f()), kkVar2);
        jk j5 = jk.j(Math.max(j4.b << 1, hsVar.r.f()), kkVar2);
        kk kkVar3 = h.a;
        if (kkVar3 != h2.a) {
            b = 4;
        } else {
            b = 4;
            yk2VarArr[kkVar3.ordinal()] = new yk2(h, h2, b);
        }
        kk kkVar4 = j4.a;
        if (kkVar4 == j5.a) {
            yk2VarArr[kkVar4.ordinal()] = new yk2(j4, j5, b);
        }
        LinearLayout k = le9.k(context, 1);
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131749577, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(8388627);
        int i3 = j6c.A6;
        m7c.X(textView, i3, f6cVar);
        k.addView(textView, zdf.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.q1 = editTextBoldCursor;
        if (z2) {
            dt5 dt5Var = new dt5(context, f6cVar);
            this.o1 = dt5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(on6.M0(2131743897, null));
            arrayList.add(on6.M0(2131743896, null));
            dt5Var.b(arrayList, new gh1(this, (byte) 2));
            k.addView(dt5Var, zdf.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.o1 = null;
        }
        LinearLayout x0 = o88.x0(context, f6cVar);
        k.addView(x0, zdf.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.p1 = textView2;
        xv2.t(textView2, 1, 15.0f);
        m7c.X(textView2, j6c.F6, f6cVar);
        x0.addView(textView2, zdf.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        x0.addView(frameLayout, zdf.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.w1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        frameLayout.addView(imageView, zdf.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.x1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView2, zdf.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(cm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i4 = j6c.i6;
        editTextBoldCursor.setCursorColor(j6c.u0(i4, f6cVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(j6c.u0(j6c.B6, f6cVar));
        m7c.X(editTextBoldCursor, i3, f6cVar);
        frameLayout.addView(editTextBoldCursor, zdf.d(-1, -1.0f, v18.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        ko koVar = new ko(context, false, false, false);
        this.v1 = koVar;
        int i5 = j6c.s6;
        m7c.U(koVar, i5, f6cVar);
        koVar.setTextSize(cm.M(17.0f));
        koVar.setGravity(5);
        frameLayout.addView(koVar, zdf.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.r1 = textView3;
        textView3.setTextSize(1, 14.0f);
        k.addView(textView3, zdf.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout x02 = o88.x0(context, f6cVar);
        x02.setOrientation(0);
        x02.setGravity(16);
        k.addView(x02, zdf.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        nk4.u(16.0f, 2131749621, 1, textView4, null);
        m7c.X(textView4, i3, f6cVar);
        TextView m2 = wz8.m(x02, textView4, zdf.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.s1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(cm.M(4.0f));
        m7c.X(m2, i4, f6cVar);
        x02.addView(m2, zdf.t(-2, -1, 16, 0, 0, 14, 0));
        x02.setOnClickListener(new kk3(this, (byte) 27));
        TextView textView5 = new TextView(context);
        this.t1 = textView5;
        textView5.setTextSize(1, 14.0f);
        m7c.X(textView5, i5, f6cVar);
        k.addView(textView5, zdf.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        f71 f = cyb.f(24, f6cVar, context, true);
        this.u1 = f;
        f.setOnClickListener(new View.OnClickListener() { // from class: h65
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6;
                l65 l65Var;
                int i7;
                l65 l65Var2 = l65.this;
                if (l65Var2.u1.h0) {
                    int i8 = i;
                    if (ep7.s1(i8).x2()) {
                        i5.b(i8);
                        return;
                    }
                    afb u = afb.u(i8, l65Var2.z1.a);
                    jk m3 = u.e ? jk.m(u.m()) : null;
                    kk kkVar5 = kk.a;
                    kk kkVar6 = kk.b;
                    if (m3 != null) {
                        long j6 = m3.b;
                        jk jkVar = l65Var2.z1;
                        if (j6 >= jkVar.b) {
                            String str = l65Var2.m1;
                            long j7 = l65Var2.n1;
                            String d = jkVar.d();
                            final boolean z3 = l65Var2.z1.a == kkVar6;
                            LinearLayout linearLayout = new LinearLayout(l65Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(l65Var2.getContext());
                            textView6.setText(on6.M0(2131749623, null));
                            int i9 = j6c.d5;
                            nk4.w(textView6, i9, l65Var2.K0, 1, 20.0f);
                            linearLayout.addView(textView6, zdf.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(l65Var2.getContext());
                            m7c.X(textView7, i9, l65Var2.K0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(cm.V2(l65Var2.z1.a == kkVar5 ? on6.a0(null, null, 2131749574, d, gl3.s(j7), str) : on6.a0(null, null, 2131749573, d, gl3.s(j7), str)));
                            linearLayout.addView(textView7, zdf.t(-1, -2, 48, 24, 4, 24, 4));
                            q1c q1cVar = new q1c(l65Var2.getContext(), l65Var2.K0);
                            final long M1 = ep7.s1(l65Var2.a).M1(j7);
                            final jk h3 = jk.h(M1, kkVar5);
                            q1cVar.g(on6.M0(2131749595, null), fhb.j1(z3, on6.a0(null, null, 2131749631, d), 0.8f, null), null, null);
                            if (M1 > 0) {
                                i6 = 0;
                                q1cVar.g(on6.M0(2131749596, null), fhb.j1(false, on6.a0(null, null, 2131749631, h3.d()), 0.8f, null), null, null);
                            } else {
                                i6 = 0;
                            }
                            q1cVar.g(on6.M0(2131749597, null), on6.G(l65Var2.A1 / 3600, "GiftOfferHours", new Object[i6]), null, null);
                            linearLayout.addView(q1cVar, zdf.t(-1, -2, 48, 23, 16, 23, 4));
                            noa.B(l65Var2.a);
                            final long D = noa.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (M1 == 0) {
                                spannableStringBuilder.append((CharSequence) fhb.d1(on6.a0(null, null, 2131749603, d), z3));
                                l65Var = l65Var2;
                                i7 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(on6.V(null, null, 2131749602, fhb.d1(on6.a0(null, null, 2131749601, d), true), fhb.b1(on6.a0(null, null, 2131749601, h3.d()))));
                                l65Var = l65Var2;
                                i7 = 0;
                            } else {
                                l65Var = l65Var2;
                                String d2 = jk.j(l65Var2.z1.b + h3.b, kkVar5).d();
                                i7 = 0;
                                spannableStringBuilder.append((CharSequence) fhb.b1(on6.a0(null, null, 2131749603, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, l65Var.K0, l65Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final l65 l65Var3 = l65Var;
                            alertDialog$Builder.j(spannableStringBuilder, new wd() { // from class: j65
                                @Override // wd
                                public final void p(ee eeVar, int i10) {
                                    long j8 = M1;
                                    l65 l65Var4 = l65.this;
                                    if (j8 > 0) {
                                        int i11 = l65Var4.a;
                                        kk kkVar7 = kk.a;
                                        afb u2 = afb.u(i11, kkVar7);
                                        jk m4 = u2.e ? jk.m(u2.m()) : null;
                                        jk h4 = z3 ? jk.h(j8, kkVar7) : jk.j(l65Var4.z1.b + h3.b, kkVar7);
                                        if (m4 == null || m4.b < h4.b) {
                                            new ugb(l65Var4.getContext(), l65Var4.K0, h4.a(), 14, null, null, l65Var4.n1).show();
                                            return;
                                        }
                                    }
                                    k21 h5 = eeVar.h(-1, true, true);
                                    h5.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = l65Var4.z1.q();
                                    tL_sendStarGiftOffer.peer = ep7.s1(l65Var4.a).j1(l65Var4.n1);
                                    tL_sendStarGiftOffer.duration = l65Var4.A1;
                                    tL_sendStarGiftOffer.slug = l65Var4.l1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (j8 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(l65Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new o((Object) l65Var4, (Object) h5, (Object) eeVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.Y0 = true;
                            eeVar.show();
                            return;
                        }
                    }
                    jk jkVar2 = l65Var2.z1;
                    kk kkVar7 = jkVar2.a;
                    Context context2 = context;
                    f6c f6cVar2 = f6cVar;
                    if (kkVar7 == kkVar5) {
                        new ugb(context2, f6cVar2, jkVar2.a(), 14, null, null, j).show();
                    } else if (kkVar7 == kkVar6) {
                        new b0c(context2, f6cVar2, jkVar2, null).show();
                    }
                }
            }
        });
        k.addView(f, zdf.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = k;
        cg0 cg0Var = new cg0(i, f6cVar, context);
        this.k1 = cg0Var;
        nkf.a(cg0Var);
        cg0Var.setOnClickListener(new i65(this, context, f6cVar, (byte) 0));
        this.c.addView(cg0Var, zdf.d(-2, -2.0f, 49, 0.0f, (cm.m / cm.p) + 8.0f, 0.0f, 0.0f));
        y0(jk.j(0L, kkVar), false, true, false);
        A0(86400, false);
        editTextBoldCursor.addTextChangedListener(new k65(this));
    }

    public final void A0(int i, boolean z) {
        if (this.A1 != i) {
            this.A1 = i;
            String G = on6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.s1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.i6, this.K0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        x0(z);
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        super.show();
        cm.g3(new cp4(this, (byte) 20), 50L);
    }

    public final void x0(boolean z) {
        boolean z2 = this.B1 == 0 && this.z1.b > 0;
        f71 f71Var = this.u1;
        if (f71Var.h0 != z2) {
            f71Var.setEnabled(z2);
            f71Var.setClickable(z2);
            if (z) {
                wz8.t(f71Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                f71Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void y0(jk jkVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        jk jkVar2 = jkVar;
        kk kkVar = kk.a;
        kk kkVar2 = kk.b;
        jk jkVar3 = this.z1;
        int i = this.B1;
        this.B1 = 0;
        if (jkVar2 != null) {
            this.z1 = jkVar2;
        } else {
            jkVar2 = jk.j(0L, jkVar3.a);
            this.z1 = jkVar2;
            this.B1 |= 1;
        }
        long j = ((jk) ((yk2[]) this.y1.b)[jkVar2.a.ordinal()].c).b;
        jk jkVar4 = this.z1;
        if (j < jkVar4.b) {
            this.B1 |= 4;
        }
        if (!jkVar4.l() && ((jk) ((yk2[]) this.y1.b)[this.z1.a.ordinal()].b).b > this.z1.b) {
            this.B1 |= 2;
        }
        boolean z5 = z2 || jkVar3.a != this.z1.a;
        boolean z6 = z2 || jkVar3.b != this.z1.b;
        boolean z7 = z2 || i != this.B1;
        if (z5) {
            ImageView imageView = this.x1;
            y2a y2aVar = this.y1;
            TextView textView = this.t1;
            EditTextBoldCursor editTextBoldCursor = this.q1;
            dt5 dt5Var = this.o1;
            boolean z8 = false;
            if (dt5Var != null) {
                dt5Var.a(this.z1.a == kkVar ? 0 : 1, z3);
            }
            String s = gl3.s(this.n1);
            kk kkVar3 = this.z1.a;
            if (kkVar3 == kkVar) {
                le9.r(null, null, 2131749620, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((jk) ((yk2[]) y2aVar.b)[this.z1.a.ordinal()].c).a()).length())});
            } else if (kkVar3 == kkVar2) {
                le9.r(null, null, 2131749619, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((jk) ((yk2[]) y2aVar.b)[this.z1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.w1;
            if (z3) {
                imageView2.animate().alpha(this.z1.a == kkVar ? 1.0f : 0.0f).scaleX(this.z1.a == kkVar ? 1.0f : 0.0f).scaleY(this.z1.a == kkVar ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.z1.a == kkVar2 ? 1.0f : 0.0f).scaleX(this.z1.a == kkVar2 ? 1.0f : 0.0f).scaleY(this.z1.a == kkVar2 ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.z1.a == kkVar ? 1.0f : 0.0f);
                imageView.setAlpha(this.z1.a == kkVar2 ? 1.0f : 0.0f);
            }
            cg0 cg0Var = this.k1;
            z4 = z8;
            if (cg0Var != null) {
                kk kkVar4 = this.z1.a;
                z4 = z8;
                if (cg0Var.e != kkVar4) {
                    cg0Var.e = kkVar4;
                    cg0Var.b();
                    z4 = z8;
                }
            }
        } else {
            z4 = 0;
        }
        if (z5 || z7) {
            this.p1.setText(on6.M0(this.z1.a == kkVar ? 2131749590 : 2131749582, null));
            y2a y2aVar2 = this.y1;
            String str = this.m1;
            TextView textView2 = this.r1;
            kk kkVar5 = this.z1.a;
            int i2 = this.B1;
            if ((i2 & 4) != 0) {
                int i3 = kkVar5 == kkVar ? 2131749588 : 2131749580;
                String d = ((jk) ((yk2[]) y2aVar2.b)[kkVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                le9.r(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = kkVar5 == kkVar ? 2131749587 : 2131749579;
                String d2 = ((jk) ((yk2[]) y2aVar2.b)[kkVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                le9.r(null, null, i4, objArr2, textView2);
            } else {
                int i5 = kkVar5 == kkVar ? 2131749589 : 2131749581;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                le9.r(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.B1 & (-9)) != 0 ? true : z4;
            m7c.X(textView2, z9 ? j6c.k7 : j6c.s6, this.K0);
            m7c.X(this.q1, z9 ? j6c.k7 : j6c.A6, this.K0);
        }
        if (z5 || z6 || z7) {
            jk jkVar5 = this.z1;
            boolean z10 = jkVar5.a == kkVar2 ? true : z4;
            f71 f71Var = this.u1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? jkVar5.b() : on6.E(jkVar5.a(), ',');
            f71Var.i(fhb.B1(fhb.h1(z10, on6.a0(null, null, 2131749624, objArr4), z10 ? this.E1 : this.D1), z10), z3, true);
            x0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            kk kkVar6 = this.z1.a;
            int i6 = this.a;
            double d3 = kkVar6 == kkVar2 ? ep7.s1(i6).q4.k.i : ep7.s1(i6).q4.C3.i * 1.0E-5d;
            yj0.h();
            sb.append(yj0.f("USD", 2, (long) (this.z1.c() * d3 * 100.0d), z4));
            this.v1.c(sb, z3, true);
        }
        if (z && z6) {
            String b = this.z1.b();
            this.q1.setText(b);
            this.q1.setSelection(b.length());
        }
    }
}

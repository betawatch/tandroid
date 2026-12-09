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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q15 extends vy0 {
    public static final int[] C1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final wo2[] A1;
    public final wo2[] B1;
    public final qf0 h1;
    public final TL_stars.TL_starGiftUnique i1;
    public final String j1;
    public final long k1;
    public final mn5 l1;
    public final TextView m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final TextView q1;
    public final l61 r1;
    public final io s1;
    public final ImageView t1;
    public final ImageView u1;
    public final xu9 v1;
    public ik w1;
    public int x1;
    public int y1;
    public final tza z1;

    public q15(final int i, final long j, tza tzaVar, final iwb iwbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, iwbVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        xu9 xu9Var = new xu9((byte) 4);
        jj2[] jj2VarArr = (jj2[]) xu9Var.b;
        this.v1 = xu9Var;
        this.A1 = new wo2[1];
        this.B1 = new wo2[1];
        this.a = i;
        this.k1 = j;
        this.i1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.j1 = j07.m(tL_starGiftUnique.num, ',', sb);
        this.z1 = tzaVar;
        this.y = true;
        this.O0 = true;
        int i2 = nwb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        s5b v = s5b.v(i, true);
        if (v.b) {
            a.t();
            if (o21.a()) {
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
        if (j > j2 && xi7.s1(i).Y1(j) == null && (X1 = xi7.s1(i).X1(Long.valueOf(j))) != null) {
            xi7.s1(i).f3(X1, 0, false, null);
        }
        fs fsVar = xi7.s1(i).n4;
        long j3 = tL_starGiftUnique.offer_min_stars;
        jk jkVar = jk.a;
        ik h = ik.h(j3, jkVar);
        boolean z2 = z;
        ik h2 = ik.h(Math.max(h.a() << 1, fsVar.p.f()), jkVar);
        jk jkVar2 = jk.b;
        ik j4 = ik.j(Math.max(h.e(jkVar2).o(2).b, fsVar.q.f()), jkVar2);
        ik j5 = ik.j(Math.max(j4.b << 1, fsVar.r.f()), jkVar2);
        jk jkVar3 = h.a;
        if (jkVar3 != h2.a) {
            b = 4;
        } else {
            b = 4;
            jj2VarArr[jkVar3.ordinal()] = new jj2(h, h2, b);
        }
        jk jkVar4 = j4.a;
        if (jkVar4 == j5.a) {
            jj2VarArr[jkVar4.ordinal()] = new jj2(j4, j5, b);
        }
        LinearLayout j6 = op9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131749615, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(8388627);
        int i3 = nwb.G6;
        lxb.X(textView, i3, iwbVar);
        j6.addView(textView, k1f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        if (z2) {
            mn5 mn5Var = new mn5(context, iwbVar);
            this.l1 = mn5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(kh6.M0(2131743963, null));
            arrayList.add(kh6.M0(2131743962, null));
            mn5Var.b(arrayList, new kg1(this, (byte) 2));
            j6.addView(mn5Var, k1f.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.l1 = null;
        }
        LinearLayout y0 = g18.y0(context, iwbVar);
        j6.addView(y0, k1f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        lu2.s(textView2, 1, 15.0f);
        lxb.X(textView2, nwb.L6, iwbVar);
        y0.addView(textView2, k1f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, k1f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.t1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        frameLayout.addView(imageView, k1f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.u1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView2, k1f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(bm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i4 = nwb.o6;
        editTextBoldCursor.setCursorColor(nwb.w0(i4, iwbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(nwb.w0(nwb.H6, iwbVar));
        lxb.X(editTextBoldCursor, i3, iwbVar);
        frameLayout.addView(editTextBoldCursor, k1f.d(-1, -1.0f, dv7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        io ioVar = new io(context, false, false, false);
        this.s1 = ioVar;
        int i5 = nwb.y6;
        lxb.U(ioVar, i5, iwbVar);
        ioVar.setTextSize(bm.M(17.0f));
        ioVar.setGravity(5);
        frameLayout.addView(ioVar, k1f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 14.0f);
        j6.addView(textView3, k1f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = g18.y0(context, iwbVar);
        y02.setOrientation(0);
        y02.setGravity(16);
        j6.addView(y02, k1f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        bh4.u(16.0f, 2131749659, 1, textView4, null);
        lxb.X(textView4, i3, iwbVar);
        TextView m2 = js8.m(y02, textView4, k1f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.p1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(bm.M(4.0f));
        lxb.X(m2, i4, iwbVar);
        y02.addView(m2, k1f.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new kh3(this, (byte) 26));
        TextView textView5 = new TextView(context);
        this.q1 = textView5;
        textView5.setTextSize(1, 14.0f);
        lxb.X(textView5, i5, iwbVar);
        j6.addView(textView5, k1f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        l61 i6 = kwb.i(24, iwbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new View.OnClickListener() { // from class: m15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7;
                q15 q15Var;
                int i8;
                q15 q15Var2 = q15.this;
                if (q15Var2.r1.e0) {
                    int i9 = i;
                    if (xi7.s1(i9).x2()) {
                        i5.b(i9);
                        return;
                    }
                    s5b u = s5b.u(i9, q15Var2.w1.a);
                    ik m3 = u.e ? ik.m(u.m()) : null;
                    jk jkVar5 = jk.a;
                    jk jkVar6 = jk.b;
                    if (m3 != null) {
                        long j7 = m3.b;
                        ik ikVar = q15Var2.w1;
                        if (j7 >= ikVar.b) {
                            String str = q15Var2.j1;
                            long j8 = q15Var2.k1;
                            String d = ikVar.d();
                            final boolean z3 = q15Var2.w1.a == jkVar6;
                            LinearLayout linearLayout = new LinearLayout(q15Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(q15Var2.getContext());
                            textView6.setText(kh6.M0(2131749661, null));
                            int i10 = nwb.j5;
                            bh4.w(textView6, i10, q15Var2.H0, 1, 20.0f);
                            linearLayout.addView(textView6, k1f.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(q15Var2.getContext());
                            lxb.X(textView7, i10, q15Var2.H0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(bm.V2(q15Var2.w1.a == jkVar5 ? kh6.a0(null, null, 2131749612, d, gi3.s(j8), str) : kh6.a0(null, null, 2131749611, d, gi3.s(j8), str)));
                            linearLayout.addView(textView7, k1f.t(-1, -2, 48, 24, 4, 24, 4));
                            urb urbVar = new urb(q15Var2.getContext(), q15Var2.H0);
                            final long M1 = xi7.s1(q15Var2.a).M1(j8);
                            final ik h3 = ik.h(M1, jkVar5);
                            urbVar.g(kh6.M0(2131749633, null), y7b.b1(z3, kh6.a0(null, null, 2131749669, d), 0.8f, null), null, null);
                            if (M1 > 0) {
                                i7 = 0;
                                urbVar.g(kh6.M0(2131749634, null), y7b.b1(false, kh6.a0(null, null, 2131749669, h3.d()), 0.8f, null), null, null);
                            } else {
                                i7 = 0;
                            }
                            urbVar.g(kh6.M0(2131749635, null), kh6.G(q15Var2.x1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                            linearLayout.addView(urbVar, k1f.t(-1, -2, 48, 23, 16, 23, 4));
                            qfa.B(q15Var2.a);
                            final long D = qfa.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (M1 == 0) {
                                spannableStringBuilder.append((CharSequence) y7b.V0(kh6.a0(null, null, 2131749641, d), z3));
                                q15Var = q15Var2;
                                i8 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(kh6.V(null, null, 2131749640, y7b.V0(kh6.a0(null, null, 2131749639, d), true), y7b.T0(kh6.a0(null, null, 2131749639, h3.d()))));
                                q15Var = q15Var2;
                                i8 = 0;
                            } else {
                                q15Var = q15Var2;
                                String d2 = ik.j(q15Var2.w1.b + h3.b, jkVar5).d();
                                i8 = 0;
                                spannableStringBuilder.append((CharSequence) y7b.T0(kh6.a0(null, null, 2131749641, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, q15Var.H0, q15Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final q15 q15Var3 = q15Var;
                            alertDialog$Builder.j(spannableStringBuilder, new vd() { // from class: o15
                                @Override // vd
                                public final void m(de deVar, int i11) {
                                    long j9 = M1;
                                    q15 q15Var4 = q15.this;
                                    if (j9 > 0) {
                                        int i12 = q15Var4.a;
                                        jk jkVar7 = jk.a;
                                        s5b u2 = s5b.u(i12, jkVar7);
                                        ik m4 = u2.e ? ik.m(u2.m()) : null;
                                        ik h4 = z3 ? ik.h(j9, jkVar7) : ik.j(q15Var4.w1.b + h3.b, jkVar7);
                                        if (m4 == null || m4.b < h4.b) {
                                            new m7b(q15Var4.getContext(), q15Var4.H0, h4.a(), 14, null, null, q15Var4.k1).show();
                                            return;
                                        }
                                    }
                                    u11 h5 = deVar.h(-1, true, true);
                                    h5.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = q15Var4.w1.q();
                                    tL_sendStarGiftOffer.peer = xi7.s1(q15Var4.a).j1(q15Var4.k1);
                                    tL_sendStarGiftOffer.duration = q15Var4.x1;
                                    tL_sendStarGiftOffer.slug = q15Var4.i1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (j9 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j9;
                                    }
                                    ConnectionsManager.getInstance(q15Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p((Object) q15Var4, (Object) h5, (Object) deVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            de deVar = alertDialog$Builder.a;
                            deVar.V0 = true;
                            deVar.show();
                            return;
                        }
                    }
                    ik ikVar2 = q15Var2.w1;
                    jk jkVar7 = ikVar2.a;
                    Context context2 = context;
                    iwb iwbVar2 = iwbVar;
                    if (jkVar7 == jkVar5) {
                        new m7b(context2, iwbVar2, ikVar2.a(), 14, null, null, j).show();
                    } else if (jkVar7 == jkVar6) {
                        new fqb(context2, iwbVar2, ikVar2, null).show();
                    }
                }
            }
        });
        j6.addView(i6, k1f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j6;
        qf0 qf0Var = new qf0(i, iwbVar, context);
        this.h1 = qf0Var;
        w7f.a(qf0Var);
        qf0Var.setOnClickListener(new n15(this, context, iwbVar, (byte) 0));
        this.c.addView(qf0Var, k1f.d(-2, -2.0f, 49, 0.0f, (bm.m / bm.p) + 8.0f, 0.0f, 0.0f));
        z0(ik.j(0L, jkVar), false, true, false);
        A0(86400, false);
        editTextBoldCursor.addTextChangedListener(new p15(this));
    }

    public final void A0(int i, boolean z) {
        if (this.x1 != i) {
            this.x1 = i;
            String G = kh6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.p1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.o6, this.H0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        bm.g3(new ok4(this, (byte) 22), 50L);
    }

    public final void y0(boolean z) {
        boolean z2 = this.y1 == 0 && this.w1.b > 0;
        l61 l61Var = this.r1;
        if (l61Var.e0 != z2) {
            l61Var.setEnabled(z2);
            l61Var.setClickable(z2);
            if (z) {
                js8.s(l61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                l61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void z0(ik ikVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        ik ikVar2 = ikVar;
        jk jkVar = jk.a;
        jk jkVar2 = jk.b;
        ik ikVar3 = this.w1;
        int i = this.y1;
        this.y1 = 0;
        if (ikVar2 != null) {
            this.w1 = ikVar2;
        } else {
            ikVar2 = ik.j(0L, ikVar3.a);
            this.w1 = ikVar2;
            this.y1 |= 1;
        }
        long j = ((ik) ((jj2[]) this.v1.b)[ikVar2.a.ordinal()].c).b;
        ik ikVar4 = this.w1;
        if (j < ikVar4.b) {
            this.y1 |= 4;
        }
        if (!ikVar4.l() && ((ik) ((jj2[]) this.v1.b)[this.w1.a.ordinal()].b).b > this.w1.b) {
            this.y1 |= 2;
        }
        boolean z5 = z2 || ikVar3.a != this.w1.a;
        boolean z6 = z2 || ikVar3.b != this.w1.b;
        boolean z7 = z2 || i != this.y1;
        if (z5) {
            ImageView imageView = this.u1;
            xu9 xu9Var = this.v1;
            TextView textView = this.q1;
            EditTextBoldCursor editTextBoldCursor = this.n1;
            mn5 mn5Var = this.l1;
            boolean z8 = false;
            if (mn5Var != null) {
                mn5Var.a(this.w1.a == jkVar ? 0 : 1, z3);
            }
            String s = gi3.s(this.k1);
            jk jkVar3 = this.w1.a;
            if (jkVar3 == jkVar) {
                op9.r(null, null, 2131749658, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ik) ((jj2[]) xu9Var.b)[this.w1.a.ordinal()].c).a()).length())});
            } else if (jkVar3 == jkVar2) {
                op9.r(null, null, 2131749657, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ik) ((jj2[]) xu9Var.b)[this.w1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.t1;
            if (z3) {
                imageView2.animate().alpha(this.w1.a == jkVar ? 1.0f : 0.0f).scaleX(this.w1.a == jkVar ? 1.0f : 0.0f).scaleY(this.w1.a == jkVar ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.w1.a == jkVar2 ? 1.0f : 0.0f).scaleX(this.w1.a == jkVar2 ? 1.0f : 0.0f).scaleY(this.w1.a == jkVar2 ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.w1.a == jkVar ? 1.0f : 0.0f);
                imageView.setAlpha(this.w1.a == jkVar2 ? 1.0f : 0.0f);
            }
            qf0 qf0Var = this.h1;
            z4 = z8;
            if (qf0Var != null) {
                jk jkVar4 = this.w1.a;
                z4 = z8;
                if (qf0Var.e != jkVar4) {
                    qf0Var.e = jkVar4;
                    qf0Var.b();
                    z4 = z8;
                }
            }
        } else {
            z4 = 0;
        }
        if (z5 || z7) {
            this.m1.setText(kh6.M0(this.w1.a == jkVar ? 2131749628 : 2131749620, null));
            xu9 xu9Var2 = this.v1;
            String str = this.j1;
            TextView textView2 = this.o1;
            jk jkVar5 = this.w1.a;
            int i2 = this.y1;
            if ((i2 & 4) != 0) {
                int i3 = jkVar5 == jkVar ? 2131749626 : 2131749618;
                String d = ((ik) ((jj2[]) xu9Var2.b)[jkVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                op9.r(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = jkVar5 == jkVar ? 2131749625 : 2131749617;
                String d2 = ((ik) ((jj2[]) xu9Var2.b)[jkVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                op9.r(null, null, i4, objArr2, textView2);
            } else {
                int i5 = jkVar5 == jkVar ? 2131749627 : 2131749619;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                op9.r(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.y1 & (-9)) != 0 ? true : z4;
            lxb.X(textView2, z9 ? nwb.q7 : nwb.y6, this.H0);
            lxb.X(this.n1, z9 ? nwb.q7 : nwb.G6, this.H0);
        }
        if (z5 || z6 || z7) {
            ik ikVar5 = this.w1;
            boolean z10 = ikVar5.a == jkVar2 ? true : z4;
            l61 l61Var = this.r1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? ikVar5.b() : kh6.E(ikVar5.a(), ',');
            l61Var.i(y7b.t1(y7b.Z0(z10, kh6.a0(null, null, 2131749662, objArr4), z10 ? this.B1 : this.A1), z10), z3, true);
            y0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            jk jkVar6 = this.w1.a;
            int i6 = this.a;
            double d3 = jkVar6 == jkVar2 ? xi7.s1(i6).n4.k.i : xi7.s1(i6).n4.D3.i * 1.0E-5d;
            lj0.h();
            sb.append(lj0.f("USD", 2, (long) (this.w1.c() * d3 * 100.0d), z4));
            this.s1.c(sb, z3, true);
        }
        if (z && z6) {
            String b = this.w1.b();
            this.n1.setText(b);
            this.n1.setSelection(b.length());
        }
    }
}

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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_sendStarGiftOffer;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class s25 extends ry0 {
    public static final int[] C1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final gp2[] A1;
    public final gp2[] B1;
    public final rf0 h1;
    public final TL_stars.TL_starGiftUnique i1;
    public final String j1;
    public final long k1;
    public final wo5 l1;
    public final TextView m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final TextView q1;
    public final l61 r1;
    public final jo s1;
    public final ImageView t1;
    public final ImageView u1;
    public final vx9 v1;
    public ik w1;
    public int x1;
    public int y1;
    public final y2b z1;

    public s25(final int i, final long j, y2b y2bVar, final k0c k0cVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, k0cVar, context, true);
        long j2;
        boolean z;
        TLRPC.User Z1;
        vx9 vx9Var = new vx9((byte) 5);
        vj2[] vj2VarArr = (vj2[]) vx9Var.b;
        this.v1 = vx9Var;
        this.A1 = new gp2[1];
        this.B1 = new gp2[1];
        this.a = i;
        this.k1 = j;
        this.i1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.j1 = j47.m(tL_starGiftUnique.num, ',', sb);
        this.z1 = y2bVar;
        this.y = true;
        this.O0 = true;
        int i2 = p0c.U6;
        q0(i2);
        H(i2);
        this.a0 = i2;
        a9b v = a9b.v(i, true);
        if (v.b) {
            a.t();
            if (l21.a()) {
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
        if (j > j2 && pk7.u1(i).a2(j) == null && (Z1 = pk7.u1(i).Z1(Long.valueOf(j))) != null) {
            pk7.u1(i).h3(Z1, 0, false, null);
        }
        gs gsVar = pk7.u1(i).n4;
        long j3 = tL_starGiftUnique.offer_min_stars;
        jk jkVar = jk.a;
        ik h = ik.h(j3, jkVar);
        boolean z2 = z;
        ik h2 = ik.h(Math.max(h.a() << 1, gsVar.p.f()), jkVar);
        jk jkVar2 = jk.b;
        ik j4 = ik.j(Math.max(h.e(jkVar2).o(2).b, gsVar.q.f()), jkVar2);
        ik j5 = ik.j(Math.max(j4.b << 1, gsVar.r.f()), jkVar2);
        jk jkVar3 = h.a;
        byte b = 4;
        if (jkVar3 == h2.a) {
            vj2VarArr[jkVar3.ordinal()] = new vj2(h, h2, b);
        }
        jk jkVar4 = j4.a;
        if (jkVar4 == j5.a) {
            vj2VarArr[jkVar4.ordinal()] = new vj2(j4, j5, b);
        }
        LinearLayout i3 = nu9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131749564, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(8388627);
        int i4 = p0c.A6;
        r1c.X(textView, i4, k0cVar);
        i3.addView(textView, o6f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        if (z2) {
            wo5 wo5Var = new wo5(context, k0cVar);
            this.l1 = wo5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(wi6.M0(2131743854, null));
            arrayList.add(wi6.M0(2131743853, null));
            wo5Var.b(arrayList, new jg1(this, (byte) 2));
            i3.addView(wo5Var, o6f.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.l1 = null;
        }
        LinearLayout z0 = q38.z0(context, k0cVar);
        i3.addView(z0, o6f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        xu2.r(textView2, 1, 15.0f);
        r1c.X(textView2, p0c.F6, k0cVar);
        z0.addView(textView2, o6f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, o6f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.t1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        frameLayout.addView(imageView, o6f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.u1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView2, o6f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(bm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i5 = p0c.i6;
        editTextBoldCursor.setCursorColor(p0c.u0(i5, k0cVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(p0c.u0(p0c.B6, k0cVar));
        r1c.X(editTextBoldCursor, i4, k0cVar);
        frameLayout.addView(editTextBoldCursor, o6f.d(-1, -1.0f, xw7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.s1 = joVar;
        int i6 = p0c.s6;
        r1c.U(joVar, i6, k0cVar);
        joVar.setTextSize(bm.M(17.0f));
        joVar.setGravity(5);
        frameLayout.addView(joVar, o6f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 14.0f);
        i3.addView(textView3, o6f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z02 = q38.z0(context, k0cVar);
        z02.setOrientation(0);
        z02.setGravity(16);
        i3.addView(z02, o6f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        ho4.u(16.0f, 2131749608, 1, textView4, null);
        r1c.X(textView4, i4, k0cVar);
        TextView j6 = nu9.j(z02, textView4, o6f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.p1 = j6;
        j6.setTextSize(1, 16.0f);
        j6.setGravity(16);
        j6.setCompoundDrawablePadding(bm.M(4.0f));
        r1c.X(j6, i5, k0cVar);
        z02.addView(j6, o6f.t(-2, -1, 16, 0, 0, 14, 0));
        z02.setOnClickListener(new th3(this, (byte) 27));
        TextView textView5 = new TextView(context);
        this.q1 = textView5;
        textView5.setTextSize(1, 14.0f);
        r1c.X(textView5, i6, k0cVar);
        i3.addView(textView5, o6f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        l61 i7 = m0c.i(24, k0cVar, context, true);
        this.r1 = i7;
        i7.setOnClickListener(new View.OnClickListener() { // from class: o25
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8;
                s25 s25Var;
                int i9;
                s25 s25Var2 = s25.this;
                if (s25Var2.r1.e0) {
                    int i10 = i;
                    if (pk7.u1(i10).y2()) {
                        i5.b(i10);
                        return;
                    }
                    a9b u = a9b.u(i10, s25Var2.w1.a);
                    ik m2 = u.e ? ik.m(u.m()) : null;
                    jk jkVar5 = jk.a;
                    jk jkVar6 = jk.b;
                    if (m2 != null) {
                        long j7 = m2.b;
                        ik ikVar = s25Var2.w1;
                        if (j7 >= ikVar.b) {
                            String str = s25Var2.j1;
                            long j8 = s25Var2.k1;
                            String d = ikVar.d();
                            final boolean z3 = s25Var2.w1.a == jkVar6;
                            LinearLayout linearLayout = new LinearLayout(s25Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(s25Var2.getContext());
                            textView6.setText(wi6.M0(2131749610, null));
                            int i11 = p0c.d5;
                            xu2.s(textView6, i11, s25Var2.H0, 1, 20.0f);
                            linearLayout.addView(textView6, o6f.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(s25Var2.getContext());
                            r1c.X(textView7, i11, s25Var2.H0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(bm.W2(s25Var2.w1.a == jkVar5 ? wi6.a0(null, null, 2131749561, d, qi3.s(j8), str) : wi6.a0(null, null, 2131749560, d, qi3.s(j8), str)));
                            linearLayout.addView(textView7, o6f.t(-1, -2, 48, 24, 4, 24, 4));
                            vvb vvbVar = new vvb(s25Var2.getContext(), s25Var2.H0);
                            final long O1 = pk7.u1(s25Var2.a).O1(j8);
                            final ik h3 = ik.h(O1, jkVar5);
                            vvbVar.g(wi6.M0(2131749582, null), fbb.c1(z3, wi6.a0(null, null, 2131749618, d), 0.8f, null), null, null);
                            if (O1 > 0) {
                                i8 = 0;
                                vvbVar.g(wi6.M0(2131749583, null), fbb.c1(false, wi6.a0(null, null, 2131749618, h3.d()), 0.8f, null), null, null);
                            } else {
                                i8 = 0;
                            }
                            vvbVar.g(wi6.M0(2131749584, null), wi6.G(s25Var2.x1 / 3600, "GiftOfferHours", new Object[i8]), null, null);
                            linearLayout.addView(vvbVar, o6f.t(-1, -2, 48, 23, 16, 23, 4));
                            pia.B(s25Var2.a);
                            final long D = pia.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (O1 == 0) {
                                spannableStringBuilder.append((CharSequence) fbb.W0(wi6.a0(null, null, 2131749590, d), z3));
                                s25Var = s25Var2;
                                i9 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(wi6.V(null, null, 2131749589, fbb.W0(wi6.a0(null, null, 2131749588, d), true), fbb.U0(wi6.a0(null, null, 2131749588, h3.d()))));
                                s25Var = s25Var2;
                                i9 = 0;
                            } else {
                                s25Var = s25Var2;
                                String d2 = ik.j(s25Var2.w1.b + h3.b, jkVar5).d();
                                i9 = 0;
                                spannableStringBuilder.append((CharSequence) fbb.U0(wi6.a0(null, null, 2131749590, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i9, s25Var.H0, s25Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final s25 s25Var3 = s25Var;
                            alertDialog$Builder.j(spannableStringBuilder, new vd() { // from class: q25
                                @Override // vd
                                public final void u(de deVar, int i12) {
                                    long j9 = O1;
                                    s25 s25Var4 = s25.this;
                                    if (j9 > 0) {
                                        int i13 = s25Var4.a;
                                        jk jkVar7 = jk.a;
                                        a9b u2 = a9b.u(i13, jkVar7);
                                        ik m3 = u2.e ? ik.m(u2.m()) : null;
                                        ik h4 = z3 ? ik.h(j9, jkVar7) : ik.j(s25Var4.w1.b + h3.b, jkVar7);
                                        if (m3 == null || m3.b < h4.b) {
                                            new uab(s25Var4.getContext(), s25Var4.H0, h4.a(), 14, null, null, s25Var4.k1).show();
                                            return;
                                        }
                                    }
                                    r11 h5 = deVar.h(-1, true, true);
                                    h5.d();
                                    TLMethod_payments_sendStarGiftOffer tLMethod_payments_sendStarGiftOffer = new TLMethod_payments_sendStarGiftOffer();
                                    tLMethod_payments_sendStarGiftOffer.price = s25Var4.w1.q();
                                    tLMethod_payments_sendStarGiftOffer.peer = pk7.u1(s25Var4.a).l1(s25Var4.k1);
                                    tLMethod_payments_sendStarGiftOffer.duration = s25Var4.x1;
                                    tLMethod_payments_sendStarGiftOffer.slug = s25Var4.i1.slug;
                                    tLMethod_payments_sendStarGiftOffer.random_id = D;
                                    if (j9 > 0) {
                                        tLMethod_payments_sendStarGiftOffer.flags |= 1;
                                        tLMethod_payments_sendStarGiftOffer.allow_paid_stars = j9;
                                    }
                                    ConnectionsManager.getInstance(s25Var4.a).sendRequestTyped(tLMethod_payments_sendStarGiftOffer, new p((Object) s25Var4, (Object) h5, (Object) deVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            de deVar = alertDialog$Builder.a;
                            deVar.V0 = true;
                            deVar.show();
                            return;
                        }
                    }
                    ik ikVar2 = s25Var2.w1;
                    jk jkVar7 = ikVar2.a;
                    Context context2 = context;
                    k0c k0cVar2 = k0cVar;
                    if (jkVar7 == jkVar5) {
                        new uab(context2, k0cVar2, ikVar2.a(), 14, null, null, j).show();
                    } else if (jkVar7 == jkVar6) {
                        new gub(context2, k0cVar2, ikVar2, null).show();
                    }
                }
            }
        });
        i3.addView(i7, o6f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        rf0 rf0Var = new rf0(i, k0cVar, context);
        this.h1 = rf0Var;
        cdf.a(rf0Var);
        rf0Var.setOnClickListener(new p25(this, context, k0cVar, (byte) 0));
        this.c.addView(rf0Var, o6f.d(-2, -2.0f, 49, 0.0f, (bm.m / bm.p) + 8.0f, 0.0f, 0.0f));
        A0(ik.j(0L, jkVar), false, true, false);
        B0(86400, false);
        editTextBoldCursor.addTextChangedListener(new r25(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void A0(ik ikVar, boolean z, boolean z2, boolean z3) {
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
        long j = ((ik) ((vj2[]) this.v1.b)[ikVar2.a.ordinal()].c).b;
        ik ikVar4 = this.w1;
        if (j < ikVar4.b) {
            this.y1 |= 4;
        }
        if (!ikVar4.l() && ((ik) ((vj2[]) this.v1.b)[this.w1.a.ordinal()].b).b > this.w1.b) {
            this.y1 |= 2;
        }
        boolean z5 = z2 || ikVar3.a != this.w1.a;
        boolean z6 = z2 || ikVar3.b != this.w1.b;
        boolean z7 = z2 || i != this.y1;
        if (z5) {
            ImageView imageView = this.u1;
            vx9 vx9Var = this.v1;
            TextView textView = this.q1;
            EditTextBoldCursor editTextBoldCursor = this.n1;
            wo5 wo5Var = this.l1;
            boolean z8 = false;
            if (wo5Var != null) {
                wo5Var.a(this.w1.a == jkVar ? 0 : 1, z3);
            }
            String s = qi3.s(this.k1);
            jk jkVar3 = this.w1.a;
            if (jkVar3 == jkVar) {
                nu9.r(null, null, 2131749607, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ik) ((vj2[]) vx9Var.b)[this.w1.a.ordinal()].c).a()).length())});
            } else if (jkVar3 == jkVar2) {
                nu9.r(null, null, 2131749606, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ik) ((vj2[]) vx9Var.b)[this.w1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.t1;
            if (z3) {
                imageView2.animate().alpha(this.w1.a == jkVar ? 1.0f : 0.0f).scaleX(this.w1.a == jkVar ? 1.0f : 0.0f).scaleY(this.w1.a == jkVar ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.w1.a == jkVar2 ? 1.0f : 0.0f).scaleX(this.w1.a == jkVar2 ? 1.0f : 0.0f).scaleY(this.w1.a == jkVar2 ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.w1.a == jkVar ? 1.0f : 0.0f);
                imageView.setAlpha(this.w1.a == jkVar2 ? 1.0f : 0.0f);
            }
            rf0 rf0Var = this.h1;
            z4 = z8;
            if (rf0Var != null) {
                jk jkVar4 = this.w1.a;
                z4 = z8;
                if (rf0Var.e != jkVar4) {
                    rf0Var.e = jkVar4;
                    rf0Var.b();
                    z4 = z8;
                }
            }
        } else {
            z4 = 0;
        }
        if (z5 || z7) {
            this.m1.setText(wi6.M0(this.w1.a == jkVar ? 2131749577 : 2131749569, null));
            vx9 vx9Var2 = this.v1;
            String str = this.j1;
            TextView textView2 = this.o1;
            jk jkVar5 = this.w1.a;
            int i2 = this.y1;
            if ((i2 & 4) != 0) {
                int i3 = jkVar5 == jkVar ? 2131749575 : 2131749567;
                String d = ((ik) ((vj2[]) vx9Var2.b)[jkVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                nu9.r(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = jkVar5 == jkVar ? 2131749574 : 2131749566;
                String d2 = ((ik) ((vj2[]) vx9Var2.b)[jkVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                nu9.r(null, null, i4, objArr2, textView2);
            } else {
                int i5 = jkVar5 == jkVar ? 2131749576 : 2131749568;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                nu9.r(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.y1 & (-9)) != 0 ? true : z4;
            r1c.X(textView2, z9 ? p0c.k7 : p0c.s6, this.H0);
            r1c.X(this.n1, z9 ? p0c.k7 : p0c.A6, this.H0);
        }
        if (z5 || z6 || z7) {
            ik ikVar5 = this.w1;
            boolean z10 = ikVar5.a == jkVar2 ? true : z4;
            l61 l61Var = this.r1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? ikVar5.b() : wi6.E(ikVar5.a(), ',');
            l61Var.i(fbb.u1(fbb.a1(z10, wi6.a0(null, null, 2131749611, objArr4), z10 ? this.B1 : this.A1), z10), z3, true);
            z0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            jk jkVar6 = this.w1.a;
            int i6 = this.a;
            double d3 = jkVar6 == jkVar2 ? pk7.u1(i6).n4.k.i : pk7.u1(i6).n4.H3.i * 1.0E-5d;
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (this.w1.c() * d3 * 100.0d), z4));
            this.s1.c(sb, z3, true);
        }
        if (z && z6) {
            String b = this.w1.b();
            this.n1.setText(b);
            this.n1.setSelection(b.length());
        }
    }

    public final void B0(int i, boolean z) {
        if (this.x1 != i) {
            this.x1 = i;
            String G = wi6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.p1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.i6, this.H0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        z0(z);
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        super.show();
        bm.h3(new mn4(this, (byte) 19), 50L);
    }

    public final void z0(boolean z) {
        boolean z2 = this.y1 == 0 && this.w1.b > 0;
        l61 l61Var = this.r1;
        if (l61Var.e0 != z2) {
            l61Var.setEnabled(z2);
            l61Var.setClickable(z2);
            if (z) {
                vu8.t(l61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                l61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}

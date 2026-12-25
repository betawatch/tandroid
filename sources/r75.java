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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class r75 extends h01 {
    public static final int[] F1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public int A1;
    public int B1;
    public final u9b C1;
    public final nr2[] D1;
    public final nr2[] E1;
    public final dh0 k1;
    public final TL_stars.TL_starGiftUnique l1;
    public final String m1;
    public final long n1;
    public final gu5 o1;
    public final TextView p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final TextView s1;
    public final TextView t1;
    public final d81 u1;
    public final kp v1;
    public final ImageView w1;
    public final ImageView x1;
    public final m3a y1;
    public jl z1;

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0079, code lost:
    
        if (r8.amount == 0) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r75(final int i, final long j, u9b u9bVar, final z6c z6cVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, z6cVar, context, true);
        boolean z;
        boolean z2;
        jl h;
        jl j2;
        kl klVar;
        kl klVar2;
        TLRPC.User b2;
        m3a m3aVar = new m3a((byte) 4);
        la7[] la7VarArr = (la7[]) m3aVar.b;
        this.y1 = m3aVar;
        this.D1 = new nr2[1];
        this.E1 = new nr2[1];
        this.a = i;
        this.n1 = j;
        this.l1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.m1 = jz6.l(tL_starGiftUnique.num, ',', sb);
        this.C1 = u9bVar;
        this.y = true;
        this.R0 = true;
        int i2 = d7c.U6;
        p0(i2);
        H(i2);
        this.d0 = i2;
        zfb v = zfb.v(i, true);
        if (v.b) {
            a.t();
            if (!e41.a()) {
                a.q();
                TL_stars.StarsAmount m = v.m();
                if (m.nanos == 0) {
                }
            }
            z = true;
            if (j > 0 && cq7.w1(i).c2(j) == null && (b2 = cq7.w1(i).b2(Long.valueOf(j))) != null) {
                cq7.w1(i).k3(b2, 0, false, null);
            }
            ht htVar = cq7.w1(i).r4;
            long j3 = tL_starGiftUnique.offer_min_stars;
            kl klVar3 = kl.a;
            jl h2 = jl.h(j3, klVar3);
            z2 = z;
            h = jl.h(Math.max(h2.a() << 1, htVar.p.f()), klVar3);
            kl klVar4 = kl.b;
            jl j4 = jl.j(Math.max(h2.e(klVar4).o(2).b, htVar.q.f()), klVar4);
            j2 = jl.j(Math.max(j4.b << 1, htVar.r.f()), klVar4);
            klVar = h2.a;
            byte b = 3;
            if (klVar == h.a) {
                la7VarArr[klVar.ordinal()] = new la7(h2, h, b);
            }
            klVar2 = j4.a;
            if (klVar2 == j2.a) {
                la7VarArr[klVar2.ordinal()] = new la7(j4, j2, b);
            }
            LinearLayout j5 = hd9.j(context, 1);
            TextView textView = new TextView(context);
            textView.setText(uo6.M0(2131749534, null));
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(cn.o());
            textView.setGravity(8388627);
            int i3 = d7c.A6;
            f8c.X(textView, i3, z6cVar);
            j5.addView(textView, eff.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.q1 = editTextBoldCursor;
            if (z2) {
                this.o1 = null;
            } else {
                gu5 gu5Var = new gu5(context, z6cVar);
                this.o1 = gu5Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(uo6.M0(2131743826, null));
                arrayList.add(uo6.M0(2131743825, null));
                gu5Var.b(arrayList, new ci1(this, (byte) 2));
                j5.addView(gu5Var, eff.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
            }
            LinearLayout z0 = g98.z0(context, z6cVar);
            j5.addView(z0, eff.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(context);
            this.p1 = textView2;
            yw2.t(textView2, 1, 15.0f);
            f8c.X(textView2, d7c.F6, z6cVar);
            z0.addView(textView2, eff.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            z0.addView(frameLayout, eff.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
            ImageView imageView = new ImageView(context);
            this.w1 = imageView;
            imageView.setImageResource(R.drawable.star_small_inner);
            frameLayout.addView(imageView, eff.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.x1 = imageView2;
            imageView2.setImageResource(R.drawable.mini_gram_72);
            frameLayout.addView(imageView2, eff.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            editTextBoldCursor.setCursorSize(cn.M(22.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setImeOptions(268435462);
            editTextBoldCursor.setTextSize(1, 20.0f);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setBackground(null);
            editTextBoldCursor.setPadding(0, 0, 0, 0);
            int i4 = d7c.i6;
            editTextBoldCursor.setCursorColor(d7c.u0(i4, z6cVar));
            editTextBoldCursor.setHintText("0");
            editTextBoldCursor.setHintColor(d7c.u0(d7c.B6, z6cVar));
            f8c.X(editTextBoldCursor, i3, z6cVar);
            frameLayout.addView(editTextBoldCursor, eff.d(-1, -1.0f, v28.D1, 50.0f, 0.0f, 120.0f, 0.0f));
            kp kpVar = new kp(context, false, false, false);
            this.v1 = kpVar;
            int i5 = d7c.s6;
            f8c.U(kpVar, i5, z6cVar);
            kpVar.setTextSize(cn.M(17.0f));
            kpVar.setGravity(5);
            frameLayout.addView(kpVar, eff.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r1 = textView3;
            textView3.setTextSize(1, 14.0f);
            j5.addView(textView3, eff.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            LinearLayout z02 = g98.z0(context, z6cVar);
            z02.setOrientation(0);
            z02.setGravity(16);
            j5.addView(z02, eff.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
            TextView textView4 = new TextView(context);
            pl4.u(16.0f, 2131749578, 1, textView4, null);
            f8c.X(textView4, i3, z6cVar);
            TextView l = hd9.l(z02, textView4, eff.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
            this.s1 = l;
            l.setTextSize(1, 16.0f);
            l.setGravity(16);
            l.setCompoundDrawablePadding(cn.M(4.0f));
            f8c.X(l, i4, z6cVar);
            z02.addView(l, eff.t(-2, -1, 16, 0, 0, 14, 0));
            z02.setOnClickListener(new vk3(this, (byte) 29));
            TextView textView5 = new TextView(context);
            this.t1 = textView5;
            textView5.setTextSize(1, 14.0f);
            f8c.X(textView5, i5, z6cVar);
            j5.addView(textView5, eff.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            d81 g = bxb.g(24, z6cVar, context, true);
            this.u1 = g;
            g.setOnClickListener(new View.OnClickListener() { // from class: n75
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6;
                    r75 r75Var;
                    int i7;
                    r75 r75Var2 = r75.this;
                    if (r75Var2.u1.h0) {
                        int i8 = i;
                        if (cq7.w1(i8).B2()) {
                            i5.b(i8);
                            return;
                        }
                        zfb u = zfb.u(i8, r75Var2.z1.a);
                        jl m2 = u.e ? jl.m(u.m()) : null;
                        kl klVar5 = kl.a;
                        kl klVar6 = kl.b;
                        if (m2 != null) {
                            long j6 = m2.b;
                            jl jlVar = r75Var2.z1;
                            if (j6 >= jlVar.b) {
                                String str = r75Var2.m1;
                                long j7 = r75Var2.n1;
                                String d = jlVar.d();
                                final boolean z3 = r75Var2.z1.a == klVar6;
                                LinearLayout linearLayout = new LinearLayout(r75Var2.getContext());
                                linearLayout.setOrientation(1);
                                TextView textView6 = new TextView(r75Var2.getContext());
                                textView6.setText(uo6.M0(2131749580, null));
                                int i9 = d7c.d5;
                                pl4.w(textView6, i9, r75Var2.K0, 1, 20.0f);
                                linearLayout.addView(textView6, eff.t(-1, -2, 48, 24, 4, 24, 14));
                                TextView textView7 = new TextView(r75Var2.getContext());
                                f8c.X(textView7, i9, r75Var2.K0);
                                textView7.setTextSize(1, 16.0f);
                                textView7.setText(cn.W2(r75Var2.z1.a == klVar5 ? uo6.a0(null, null, 2131749531, d, im3.s(j7), str) : uo6.a0(null, null, 2131749530, d, im3.s(j7), str)));
                                linearLayout.addView(textView7, eff.t(-1, -2, 48, 24, 4, 24, 4));
                                l2c l2cVar = new l2c(r75Var2.getContext(), r75Var2.K0);
                                final long Q1 = cq7.w1(r75Var2.a).Q1(j7);
                                final jl h3 = jl.h(Q1, klVar5);
                                l2cVar.g(uo6.M0(2131749552, null), eib.j1(z3, uo6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                                if (Q1 > 0) {
                                    i6 = 0;
                                    l2cVar.g(uo6.M0(2131749553, null), eib.j1(false, uo6.a0(null, null, 2131749588, h3.d()), 0.8f, null), null, null);
                                } else {
                                    i6 = 0;
                                }
                                l2cVar.g(uo6.M0(2131749554, null), uo6.G(r75Var2.A1 / 3600, "GiftOfferHours", new Object[i6]), null, null);
                                linearLayout.addView(l2cVar, eff.t(-1, -2, 48, 23, 16, 23, 4));
                                epa.B(r75Var2.a);
                                final long D = epa.D();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                if (Q1 == 0) {
                                    spannableStringBuilder.append((CharSequence) eib.d1(uo6.a0(null, null, 2131749560, d), z3));
                                    r75Var = r75Var2;
                                    i7 = 0;
                                } else if (z3) {
                                    spannableStringBuilder.append(uo6.V(null, null, 2131749559, eib.d1(uo6.a0(null, null, 2131749558, d), true), eib.b1(uo6.a0(null, null, 2131749558, h3.d()))));
                                    r75Var = r75Var2;
                                    i7 = 0;
                                } else {
                                    r75Var = r75Var2;
                                    String d2 = jl.j(r75Var2.z1.b + h3.b, klVar5).d();
                                    i7 = 0;
                                    spannableStringBuilder.append((CharSequence) eib.b1(uo6.a0(null, null, 2131749560, d2)));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, r75Var.K0, r75Var.getContext());
                                alertDialog$Builder.n(linearLayout);
                                final r75 r75Var3 = r75Var;
                                alertDialog$Builder.j(spannableStringBuilder, new we() { // from class: p75
                                    @Override // we
                                    public final void y(ef efVar, int i10) {
                                        long j8 = Q1;
                                        r75 r75Var4 = r75.this;
                                        if (j8 > 0) {
                                            int i11 = r75Var4.a;
                                            kl klVar7 = kl.a;
                                            zfb u2 = zfb.u(i11, klVar7);
                                            jl m3 = u2.e ? jl.m(u2.m()) : null;
                                            jl h4 = z3 ? jl.h(j8, klVar7) : jl.j(r75Var4.z1.b + h3.b, klVar7);
                                            if (m3 == null || m3.b < h4.b) {
                                                new thb(r75Var4.getContext(), r75Var4.K0, h4.a(), 14, null, null, r75Var4.n1).show();
                                                return;
                                            }
                                        }
                                        j31 h5 = efVar.h(-1, true, true);
                                        h5.d();
                                        TLMethod_payments_sendStarGiftOffer tLMethod_payments_sendStarGiftOffer = new TLMethod_payments_sendStarGiftOffer();
                                        tLMethod_payments_sendStarGiftOffer.price = r75Var4.z1.q();
                                        tLMethod_payments_sendStarGiftOffer.peer = cq7.w1(r75Var4.a).n1(r75Var4.n1);
                                        tLMethod_payments_sendStarGiftOffer.duration = r75Var4.A1;
                                        tLMethod_payments_sendStarGiftOffer.slug = r75Var4.l1.slug;
                                        tLMethod_payments_sendStarGiftOffer.random_id = D;
                                        if (j8 > 0) {
                                            tLMethod_payments_sendStarGiftOffer.flags |= 1;
                                            tLMethod_payments_sendStarGiftOffer.allow_paid_stars = j8;
                                        }
                                        ConnectionsManager.getInstance(r75Var4.a).sendRequestTyped(tLMethod_payments_sendStarGiftOffer, new o((Object) r75Var4, (Object) h5, (Object) efVar, (byte) 11));
                                    }
                                });
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.Y0 = true;
                                efVar.show();
                                return;
                            }
                        }
                        jl jlVar2 = r75Var2.z1;
                        kl klVar7 = jlVar2.a;
                        Context context2 = context;
                        z6c z6cVar2 = z6cVar;
                        if (klVar7 == klVar5) {
                            new thb(context2, z6cVar2, jlVar2.a(), 14, null, null, j).show();
                        } else if (klVar7 == klVar6) {
                            new w0c(context2, z6cVar2, jlVar2, null).show();
                        }
                    }
                }
            });
            j5.addView(g, eff.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
            this.Q = j5;
            dh0 dh0Var = new dh0(i, z6cVar, context);
            this.k1 = dh0Var;
            slf.a(dh0Var);
            dh0Var.setOnClickListener(new o75(this, context, z6cVar, (byte) 0));
            this.c.addView(dh0Var, eff.d(-2, -2.0f, 49, 0.0f, (cn.m / cn.p) + 8.0f, 0.0f, 0.0f));
            A0(jl.j(0L, klVar3), false, true, false);
            B0(86400, false);
            editTextBoldCursor.addTextChangedListener(new q75(this));
        }
        z = false;
        if (j > 0) {
            cq7.w1(i).k3(b2, 0, false, null);
        }
        ht htVar2 = cq7.w1(i).r4;
        long j32 = tL_starGiftUnique.offer_min_stars;
        kl klVar32 = kl.a;
        jl h22 = jl.h(j32, klVar32);
        z2 = z;
        h = jl.h(Math.max(h22.a() << 1, htVar2.p.f()), klVar32);
        kl klVar42 = kl.b;
        jl j42 = jl.j(Math.max(h22.e(klVar42).o(2).b, htVar2.q.f()), klVar42);
        j2 = jl.j(Math.max(j42.b << 1, htVar2.r.f()), klVar42);
        klVar = h22.a;
        byte b3 = 3;
        if (klVar == h.a) {
        }
        klVar2 = j42.a;
        if (klVar2 == j2.a) {
        }
        LinearLayout j52 = hd9.j(context, 1);
        TextView textView6 = new TextView(context);
        textView6.setText(uo6.M0(2131749534, null));
        textView6.setTextSize(1, 20.0f);
        textView6.setTypeface(cn.o());
        textView6.setGravity(8388627);
        int i32 = d7c.A6;
        f8c.X(textView6, i32, z6cVar);
        j52.addView(textView6, eff.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.q1 = editTextBoldCursor2;
        if (z2) {
        }
        LinearLayout z03 = g98.z0(context, z6cVar);
        j52.addView(z03, eff.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView22 = new TextView(context);
        this.p1 = textView22;
        yw2.t(textView22, 1, 15.0f);
        f8c.X(textView22, d7c.F6, z6cVar);
        z03.addView(textView22, eff.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        z03.addView(frameLayout2, eff.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView3 = new ImageView(context);
        this.w1 = imageView3;
        imageView3.setImageResource(R.drawable.star_small_inner);
        frameLayout2.addView(imageView3, eff.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView22 = new ImageView(context);
        this.x1 = imageView22;
        imageView22.setImageResource(R.drawable.mini_gram_72);
        frameLayout2.addView(imageView22, eff.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor2.setCursorSize(cn.M(22.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 20.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setSingleLine(true);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(0, 0, 0, 0);
        int i42 = d7c.i6;
        editTextBoldCursor2.setCursorColor(d7c.u0(i42, z6cVar));
        editTextBoldCursor2.setHintText("0");
        editTextBoldCursor2.setHintColor(d7c.u0(d7c.B6, z6cVar));
        f8c.X(editTextBoldCursor2, i32, z6cVar);
        frameLayout2.addView(editTextBoldCursor2, eff.d(-1, -1.0f, v28.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        kp kpVar2 = new kp(context, false, false, false);
        this.v1 = kpVar2;
        int i52 = d7c.s6;
        f8c.U(kpVar2, i52, z6cVar);
        kpVar2.setTextSize(cn.M(17.0f));
        kpVar2.setGravity(5);
        frameLayout2.addView(kpVar2, eff.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView32 = new TextView(context);
        this.r1 = textView32;
        textView32.setTextSize(1, 14.0f);
        j52.addView(textView32, eff.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z022 = g98.z0(context, z6cVar);
        z022.setOrientation(0);
        z022.setGravity(16);
        j52.addView(z022, eff.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView42 = new TextView(context);
        pl4.u(16.0f, 2131749578, 1, textView42, null);
        f8c.X(textView42, i32, z6cVar);
        TextView l2 = hd9.l(z022, textView42, eff.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.s1 = l2;
        l2.setTextSize(1, 16.0f);
        l2.setGravity(16);
        l2.setCompoundDrawablePadding(cn.M(4.0f));
        f8c.X(l2, i42, z6cVar);
        z022.addView(l2, eff.t(-2, -1, 16, 0, 0, 14, 0));
        z022.setOnClickListener(new vk3(this, (byte) 29));
        TextView textView52 = new TextView(context);
        this.t1 = textView52;
        textView52.setTextSize(1, 14.0f);
        f8c.X(textView52, i52, z6cVar);
        j52.addView(textView52, eff.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        d81 g2 = bxb.g(24, z6cVar, context, true);
        this.u1 = g2;
        g2.setOnClickListener(new View.OnClickListener() { // from class: n75
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6;
                r75 r75Var;
                int i7;
                r75 r75Var2 = r75.this;
                if (r75Var2.u1.h0) {
                    int i8 = i;
                    if (cq7.w1(i8).B2()) {
                        i5.b(i8);
                        return;
                    }
                    zfb u = zfb.u(i8, r75Var2.z1.a);
                    jl m2 = u.e ? jl.m(u.m()) : null;
                    kl klVar5 = kl.a;
                    kl klVar6 = kl.b;
                    if (m2 != null) {
                        long j6 = m2.b;
                        jl jlVar = r75Var2.z1;
                        if (j6 >= jlVar.b) {
                            String str = r75Var2.m1;
                            long j7 = r75Var2.n1;
                            String d = jlVar.d();
                            final boolean z3 = r75Var2.z1.a == klVar6;
                            LinearLayout linearLayout = new LinearLayout(r75Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView62 = new TextView(r75Var2.getContext());
                            textView62.setText(uo6.M0(2131749580, null));
                            int i9 = d7c.d5;
                            pl4.w(textView62, i9, r75Var2.K0, 1, 20.0f);
                            linearLayout.addView(textView62, eff.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(r75Var2.getContext());
                            f8c.X(textView7, i9, r75Var2.K0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(cn.W2(r75Var2.z1.a == klVar5 ? uo6.a0(null, null, 2131749531, d, im3.s(j7), str) : uo6.a0(null, null, 2131749530, d, im3.s(j7), str)));
                            linearLayout.addView(textView7, eff.t(-1, -2, 48, 24, 4, 24, 4));
                            l2c l2cVar = new l2c(r75Var2.getContext(), r75Var2.K0);
                            final long Q1 = cq7.w1(r75Var2.a).Q1(j7);
                            final jl h3 = jl.h(Q1, klVar5);
                            l2cVar.g(uo6.M0(2131749552, null), eib.j1(z3, uo6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                            if (Q1 > 0) {
                                i6 = 0;
                                l2cVar.g(uo6.M0(2131749553, null), eib.j1(false, uo6.a0(null, null, 2131749588, h3.d()), 0.8f, null), null, null);
                            } else {
                                i6 = 0;
                            }
                            l2cVar.g(uo6.M0(2131749554, null), uo6.G(r75Var2.A1 / 3600, "GiftOfferHours", new Object[i6]), null, null);
                            linearLayout.addView(l2cVar, eff.t(-1, -2, 48, 23, 16, 23, 4));
                            epa.B(r75Var2.a);
                            final long D = epa.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (Q1 == 0) {
                                spannableStringBuilder.append((CharSequence) eib.d1(uo6.a0(null, null, 2131749560, d), z3));
                                r75Var = r75Var2;
                                i7 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(uo6.V(null, null, 2131749559, eib.d1(uo6.a0(null, null, 2131749558, d), true), eib.b1(uo6.a0(null, null, 2131749558, h3.d()))));
                                r75Var = r75Var2;
                                i7 = 0;
                            } else {
                                r75Var = r75Var2;
                                String d2 = jl.j(r75Var2.z1.b + h3.b, klVar5).d();
                                i7 = 0;
                                spannableStringBuilder.append((CharSequence) eib.b1(uo6.a0(null, null, 2131749560, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, r75Var.K0, r75Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final r75 r75Var3 = r75Var;
                            alertDialog$Builder.j(spannableStringBuilder, new we() { // from class: p75
                                @Override // we
                                public final void y(ef efVar, int i10) {
                                    long j8 = Q1;
                                    r75 r75Var4 = r75.this;
                                    if (j8 > 0) {
                                        int i11 = r75Var4.a;
                                        kl klVar7 = kl.a;
                                        zfb u2 = zfb.u(i11, klVar7);
                                        jl m3 = u2.e ? jl.m(u2.m()) : null;
                                        jl h4 = z3 ? jl.h(j8, klVar7) : jl.j(r75Var4.z1.b + h3.b, klVar7);
                                        if (m3 == null || m3.b < h4.b) {
                                            new thb(r75Var4.getContext(), r75Var4.K0, h4.a(), 14, null, null, r75Var4.n1).show();
                                            return;
                                        }
                                    }
                                    j31 h5 = efVar.h(-1, true, true);
                                    h5.d();
                                    TLMethod_payments_sendStarGiftOffer tLMethod_payments_sendStarGiftOffer = new TLMethod_payments_sendStarGiftOffer();
                                    tLMethod_payments_sendStarGiftOffer.price = r75Var4.z1.q();
                                    tLMethod_payments_sendStarGiftOffer.peer = cq7.w1(r75Var4.a).n1(r75Var4.n1);
                                    tLMethod_payments_sendStarGiftOffer.duration = r75Var4.A1;
                                    tLMethod_payments_sendStarGiftOffer.slug = r75Var4.l1.slug;
                                    tLMethod_payments_sendStarGiftOffer.random_id = D;
                                    if (j8 > 0) {
                                        tLMethod_payments_sendStarGiftOffer.flags |= 1;
                                        tLMethod_payments_sendStarGiftOffer.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(r75Var4.a).sendRequestTyped(tLMethod_payments_sendStarGiftOffer, new o((Object) r75Var4, (Object) h5, (Object) efVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.Y0 = true;
                            efVar.show();
                            return;
                        }
                    }
                    jl jlVar2 = r75Var2.z1;
                    kl klVar7 = jlVar2.a;
                    Context context2 = context;
                    z6c z6cVar2 = z6cVar;
                    if (klVar7 == klVar5) {
                        new thb(context2, z6cVar2, jlVar2.a(), 14, null, null, j).show();
                    } else if (klVar7 == klVar6) {
                        new w0c(context2, z6cVar2, jlVar2, null).show();
                    }
                }
            }
        });
        j52.addView(g2, eff.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j52;
        dh0 dh0Var2 = new dh0(i, z6cVar, context);
        this.k1 = dh0Var2;
        slf.a(dh0Var2);
        dh0Var2.setOnClickListener(new o75(this, context, z6cVar, (byte) 0));
        this.c.addView(dh0Var2, eff.d(-2, -2.0f, 49, 0.0f, (cn.m / cn.p) + 8.0f, 0.0f, 0.0f));
        A0(jl.j(0L, klVar32), false, true, false);
        B0(86400, false);
        editTextBoldCursor2.addTextChangedListener(new q75(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void A0(jl jlVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        jl jlVar2 = jlVar;
        kl klVar = kl.a;
        kl klVar2 = kl.b;
        jl jlVar3 = this.z1;
        int i = this.B1;
        this.B1 = 0;
        if (jlVar2 != null) {
            this.z1 = jlVar2;
        } else {
            jlVar2 = jl.j(0L, jlVar3.a);
            this.z1 = jlVar2;
            this.B1 |= 1;
        }
        long j = ((jl) ((la7[]) this.y1.b)[jlVar2.a.ordinal()].c).b;
        jl jlVar4 = this.z1;
        if (j < jlVar4.b) {
            this.B1 |= 4;
        }
        if (!jlVar4.l() && ((jl) ((la7[]) this.y1.b)[this.z1.a.ordinal()].b).b > this.z1.b) {
            this.B1 |= 2;
        }
        boolean z5 = z2 || jlVar3.a != this.z1.a;
        boolean z6 = z2 || jlVar3.b != this.z1.b;
        boolean z7 = z2 || i != this.B1;
        if (z5) {
            ImageView imageView = this.x1;
            m3a m3aVar = this.y1;
            TextView textView = this.t1;
            EditTextBoldCursor editTextBoldCursor = this.q1;
            gu5 gu5Var = this.o1;
            boolean z8 = false;
            if (gu5Var != null) {
                gu5Var.a(this.z1.a == klVar ? 0 : 1, z3);
            }
            String s = im3.s(this.n1);
            kl klVar3 = this.z1.a;
            if (klVar3 == klVar) {
                hd9.q(null, null, 2131749577, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((jl) ((la7[]) m3aVar.b)[this.z1.a.ordinal()].c).a()).length())});
            } else if (klVar3 == klVar2) {
                hd9.q(null, null, 2131749576, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((jl) ((la7[]) m3aVar.b)[this.z1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.w1;
            if (z3) {
                imageView2.animate().alpha(this.z1.a == klVar ? 1.0f : 0.0f).scaleX(this.z1.a == klVar ? 1.0f : 0.0f).scaleY(this.z1.a == klVar ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.z1.a == klVar2 ? 1.0f : 0.0f).scaleX(this.z1.a == klVar2 ? 1.0f : 0.0f).scaleY(this.z1.a == klVar2 ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.z1.a == klVar ? 1.0f : 0.0f);
                imageView.setAlpha(this.z1.a == klVar2 ? 1.0f : 0.0f);
            }
            dh0 dh0Var = this.k1;
            z4 = z8;
            if (dh0Var != null) {
                kl klVar4 = this.z1.a;
                z4 = z8;
                if (dh0Var.e != klVar4) {
                    dh0Var.e = klVar4;
                    dh0Var.b();
                    z4 = z8;
                }
            }
        } else {
            z4 = 0;
        }
        if (z5 || z7) {
            this.p1.setText(uo6.M0(this.z1.a == klVar ? 2131749547 : 2131749539, null));
            m3a m3aVar2 = this.y1;
            String str = this.m1;
            TextView textView2 = this.r1;
            kl klVar5 = this.z1.a;
            int i2 = this.B1;
            if ((i2 & 4) != 0) {
                int i3 = klVar5 == klVar ? 2131749545 : 2131749537;
                String d = ((jl) ((la7[]) m3aVar2.b)[klVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                hd9.q(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = klVar5 == klVar ? 2131749544 : 2131749536;
                String d2 = ((jl) ((la7[]) m3aVar2.b)[klVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                hd9.q(null, null, i4, objArr2, textView2);
            } else {
                int i5 = klVar5 == klVar ? 2131749546 : 2131749538;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                hd9.q(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.B1 & (-9)) != 0 ? true : z4;
            f8c.X(textView2, z9 ? d7c.k7 : d7c.s6, this.K0);
            f8c.X(this.q1, z9 ? d7c.k7 : d7c.A6, this.K0);
        }
        if (z5 || z6 || z7) {
            jl jlVar5 = this.z1;
            boolean z10 = jlVar5.a == klVar2 ? true : z4;
            d81 d81Var = this.u1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? jlVar5.b() : uo6.E(jlVar5.a(), ',');
            d81Var.i(eib.B1(eib.h1(z10, uo6.a0(null, null, 2131749581, objArr4), z10 ? this.E1 : this.D1), z10), z3, true);
            z0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            kl klVar6 = this.z1.a;
            int i6 = this.a;
            double d3 = klVar6 == klVar2 ? cq7.w1(i6).r4.k.i : cq7.w1(i6).r4.H3.i * 1.0E-5d;
            yk0.h();
            sb.append(yk0.f("USD", 2, (long) (this.z1.c() * d3 * 100.0d), z4));
            this.v1.c(sb, z3, true);
        }
        if (z && z6) {
            String b = this.z1.b();
            this.q1.setText(b);
            this.q1.setSelection(b.length());
        }
    }

    public final void B0(int i, boolean z) {
        if (this.A1 != i) {
            this.A1 = i;
            String G = uo6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.s1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.i6, this.K0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        z0(z);
    }

    @Override // h01, android.app.Dialog
    public final void show() {
        super.show();
        cn.h3(new yo4(this, (byte) 27), 50L);
    }

    public final void z0(boolean z) {
        boolean z2 = this.B1 == 0 && this.z1.b > 0;
        d81 d81Var = this.u1;
        if (d81Var.h0 != z2) {
            d81Var.setEnabled(z2);
            d81Var.setClickable(z2);
            if (z) {
                k09.t(d81Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                d81Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}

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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n35 extends dz0 {
    public static final int[] F1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public int A1;
    public int B1;
    public final lza C1;
    public final so2[] D1;
    public final so2[] E1;
    public final hg0 k1;
    public final TL_stars.TL_starGiftUnique l1;
    public final String m1;
    public final long n1;
    public final mo5 o1;
    public final TextView p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final TextView s1;
    public final TextView t1;
    public final v61 u1;
    public final vo v1;
    public final ImageView w1;
    public final ImageView x1;
    public final yu9 y1;
    public uk z1;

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
    public n35(final int i, final long j, lza lzaVar, final wie wieVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, wieVar, context, true);
        boolean z;
        boolean z2;
        uk h;
        uk j2;
        vk vkVar;
        vk vkVar2;
        qzc b2;
        yu9 yu9Var = new yu9((byte) 4);
        v37[] v37VarArr = (v37[]) yu9Var.b;
        this.y1 = yu9Var;
        this.D1 = new so2[1];
        this.E1 = new so2[1];
        this.a = i;
        this.n1 = j;
        this.l1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.m1 = ss6.m(tL_starGiftUnique.num, ',', sb);
        this.C1 = lzaVar;
        this.y = true;
        this.R0 = true;
        int i2 = aje.U6;
        q0(i2);
        F(i2);
        this.d0 = i2;
        o5b v = o5b.v(i, true);
        if (v.b) {
            a.t();
            if (!y21.a()) {
                a.q();
                TL_stars.StarsAmount m = v.m();
                if (m.nanos == 0) {
                }
            }
            z = true;
            if (j > 0 && gj7.w1(i).c2(j) == null && (b2 = gj7.w1(i).b2(Long.valueOf(j))) != null) {
                gj7.w1(i).k3(b2, 0, false, null);
            }
            ss ssVar = gj7.w1(i).r4;
            long j3 = tL_starGiftUnique.offer_min_stars;
            vk vkVar3 = vk.a;
            uk h2 = uk.h(j3, vkVar3);
            z2 = z;
            h = uk.h(Math.max(h2.a() << 1, ssVar.p.f()), vkVar3);
            vk vkVar4 = vk.b;
            uk j4 = uk.j(Math.max(h2.e(vkVar4).o(2).b, ssVar.q.f()), vkVar4);
            j2 = uk.j(Math.max(j4.b << 1, ssVar.r.f()), vkVar4);
            vkVar = h2.a;
            byte b = 3;
            if (vkVar == h.a) {
                v37VarArr[vkVar.ordinal()] = new v37(h2, h, b);
            }
            vkVar2 = j4.a;
            if (vkVar2 == j2.a) {
                v37VarArr[vkVar2.ordinal()] = new v37(j4, j2, b);
            }
            LinearLayout j5 = g59.j(context, 1);
            TextView textView = new TextView(context);
            textView.setText(ki6.M0(2131749534, null));
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(nm.o());
            textView.setGravity(8388627);
            int i3 = aje.A6;
            cke.X(textView, i3, wieVar);
            j5.addView(textView, nqh.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.q1 = editTextBoldCursor;
            if (z2) {
                this.o1 = null;
            } else {
                mo5 mo5Var = new mo5(context, wieVar);
                this.o1 = mo5Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(ki6.M0(2131743826, null));
                arrayList.add(ki6.M0(2131743825, null));
                mo5Var.b(arrayList, new qg1(this, (byte) 2));
                j5.addView(mo5Var, nqh.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
            }
            LinearLayout z0 = i28.z0(context, wieVar);
            j5.addView(z0, nqh.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(context);
            this.p1 = textView2;
            du2.t(textView2, 1, 15.0f);
            cke.X(textView2, aje.F6, wieVar);
            z0.addView(textView2, nqh.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            z0.addView(frameLayout, nqh.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
            ImageView imageView = new ImageView(context);
            this.w1 = imageView;
            imageView.setImageResource(R.drawable.star_small_inner);
            frameLayout.addView(imageView, nqh.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.x1 = imageView2;
            imageView2.setImageResource(R.drawable.mini_gram_72);
            frameLayout.addView(imageView2, nqh.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            editTextBoldCursor.setCursorSize(nm.M(22.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setImeOptions(268435462);
            editTextBoldCursor.setTextSize(1, 20.0f);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setBackground(null);
            editTextBoldCursor.setPadding(0, 0, 0, 0);
            int i4 = aje.i6;
            editTextBoldCursor.setCursorColor(aje.u0(i4, wieVar));
            editTextBoldCursor.setHintText("0");
            editTextBoldCursor.setHintColor(aje.u0(aje.B6, wieVar));
            cke.X(editTextBoldCursor, i3, wieVar);
            frameLayout.addView(editTextBoldCursor, nqh.d(-1, -1.0f, yv7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
            vo voVar = new vo(context, false, false, false);
            this.v1 = voVar;
            int i5 = aje.s6;
            cke.U(voVar, i5, wieVar);
            voVar.setTextSize(nm.M(17.0f));
            voVar.setGravity(5);
            frameLayout.addView(voVar, nqh.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r1 = textView3;
            textView3.setTextSize(1, 14.0f);
            j5.addView(textView3, nqh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            LinearLayout z02 = i28.z0(context, wieVar);
            z02.setOrientation(0);
            z02.setGravity(16);
            j5.addView(z02, nqh.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
            TextView textView4 = new TextView(context);
            rh4.u(16.0f, 2131749578, 1, textView4, null);
            cke.X(textView4, i3, wieVar);
            TextView l = g59.l(z02, textView4, nqh.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
            this.s1 = l;
            l.setTextSize(1, 16.0f);
            l.setGravity(16);
            l.setCompoundDrawablePadding(nm.M(4.0f));
            cke.X(l, i4, wieVar);
            z02.addView(l, nqh.t(-2, -1, 16, 0, 0, 14, 0));
            z02.setOnClickListener(new th3(this, (byte) 29));
            TextView textView5 = new TextView(context);
            this.t1 = textView5;
            textView5.setTextSize(1, 14.0f);
            cke.X(textView5, i5, wieVar);
            j5.addView(textView5, nqh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            v61 h3 = emb.h(24, wieVar, context, true);
            this.u1 = h3;
            h3.setOnClickListener(new View.OnClickListener() { // from class: j35
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6;
                    n35 n35Var;
                    int i7;
                    n35 n35Var2 = n35.this;
                    if (n35Var2.u1.h0) {
                        int i8 = i;
                        if (gj7.w1(i8).B2()) {
                            jog.b(i8);
                            return;
                        }
                        o5b u = o5b.u(i8, n35Var2.z1.a);
                        uk m2 = u.e ? uk.m(u.m()) : null;
                        vk vkVar5 = vk.a;
                        vk vkVar6 = vk.b;
                        if (m2 != null) {
                            long j6 = m2.b;
                            uk ukVar = n35Var2.z1;
                            if (j6 >= ukVar.b) {
                                String str = n35Var2.m1;
                                long j7 = n35Var2.n1;
                                String d = ukVar.d();
                                final boolean z3 = n35Var2.z1.a == vkVar6;
                                LinearLayout linearLayout = new LinearLayout(n35Var2.getContext());
                                linearLayout.setOrientation(1);
                                TextView textView6 = new TextView(n35Var2.getContext());
                                textView6.setText(ki6.M0(2131749580, null));
                                int i9 = aje.d5;
                                rh4.w(textView6, i9, n35Var2.K0, 1, 20.0f);
                                linearLayout.addView(textView6, nqh.t(-1, -2, 48, 24, 4, 24, 14));
                                TextView textView7 = new TextView(n35Var2.getContext());
                                cke.X(textView7, i9, n35Var2.K0);
                                textView7.setTextSize(1, 16.0f);
                                textView7.setText(nm.X2(n35Var2.z1.a == vkVar5 ? ki6.a0(null, null, 2131749531, d, fj3.s(j7), str) : ki6.a0(null, null, 2131749530, d, fj3.s(j7), str)));
                                linearLayout.addView(textView7, nqh.t(-1, -2, 48, 24, 4, 24, 4));
                                nee neeVar = new nee(n35Var2.getContext(), n35Var2.K0);
                                final long Q1 = gj7.w1(n35Var2.a).Q1(j7);
                                final uk h4 = uk.h(Q1, vkVar5);
                                neeVar.g(ki6.M0(2131749552, null), s7b.j1(z3, ki6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                                if (Q1 > 0) {
                                    i6 = 0;
                                    neeVar.g(ki6.M0(2131749553, null), s7b.j1(false, ki6.a0(null, null, 2131749588, h4.d()), 0.8f, null), null, null);
                                } else {
                                    i6 = 0;
                                }
                                neeVar.g(ki6.M0(2131749554, null), ki6.G(n35Var2.A1 / 3600, "GiftOfferHours", new Object[i6]), null, null);
                                linearLayout.addView(neeVar, nqh.t(-1, -2, 48, 23, 16, 23, 4));
                                vfa.B(n35Var2.a);
                                final long D = vfa.D();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                if (Q1 == 0) {
                                    spannableStringBuilder.append((CharSequence) s7b.d1(ki6.a0(null, null, 2131749560, d), z3));
                                    n35Var = n35Var2;
                                    i7 = 0;
                                } else if (z3) {
                                    spannableStringBuilder.append(ki6.V(null, null, 2131749559, s7b.d1(ki6.a0(null, null, 2131749558, d), true), s7b.b1(ki6.a0(null, null, 2131749558, h4.d()))));
                                    n35Var = n35Var2;
                                    i7 = 0;
                                } else {
                                    n35Var = n35Var2;
                                    String d2 = uk.j(n35Var2.z1.b + h4.b, vkVar5).d();
                                    i7 = 0;
                                    spannableStringBuilder.append((CharSequence) s7b.b1(ki6.a0(null, null, 2131749560, d2)));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, n35Var.K0, n35Var.getContext());
                                alertDialog$Builder.n(linearLayout);
                                final n35 n35Var3 = n35Var;
                                alertDialog$Builder.j(spannableStringBuilder, new re() { // from class: l35
                                    @Override // re
                                    public final void u(ze zeVar, int i10) {
                                        long j8 = Q1;
                                        n35 n35Var4 = n35.this;
                                        if (j8 > 0) {
                                            int i11 = n35Var4.a;
                                            vk vkVar7 = vk.a;
                                            o5b u2 = o5b.u(i11, vkVar7);
                                            uk m3 = u2.e ? uk.m(u2.m()) : null;
                                            uk h5 = z3 ? uk.h(j8, vkVar7) : uk.j(n35Var4.z1.b + h4.b, vkVar7);
                                            if (m3 == null || m3.b < h5.b) {
                                                new h7b(n35Var4.getContext(), n35Var4.K0, h5.a(), 14, null, null, n35Var4.n1).show();
                                                return;
                                            }
                                        }
                                        d21 h6 = zeVar.h(-1, true, true);
                                        h6.d();
                                        x6e x6eVar = new x6e();
                                        x6eVar.price = n35Var4.z1.q();
                                        x6eVar.peer = gj7.w1(n35Var4.a).n1(n35Var4.n1);
                                        x6eVar.duration = n35Var4.A1;
                                        x6eVar.slug = n35Var4.l1.slug;
                                        x6eVar.random_id = D;
                                        if (j8 > 0) {
                                            x6eVar.flags |= 1;
                                            x6eVar.allow_paid_stars = j8;
                                        }
                                        ConnectionsManager.getInstance(n35Var4.a).sendRequestTyped(x6eVar, new p((Object) n35Var4, (Object) h6, (Object) zeVar, (byte) 11));
                                    }
                                });
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.Y0 = true;
                                zeVar.show();
                                return;
                            }
                        }
                        uk ukVar2 = n35Var2.z1;
                        vk vkVar7 = ukVar2.a;
                        Context context2 = context;
                        wie wieVar2 = wieVar;
                        if (vkVar7 == vkVar5) {
                            new h7b(context2, wieVar2, ukVar2.a(), 14, null, null, j).show();
                        } else if (vkVar7 == vkVar6) {
                            new zce(context2, wieVar2, ukVar2, null).show();
                        }
                    }
                }
            });
            j5.addView(h3, nqh.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
            this.Q = j5;
            hg0 hg0Var = new hg0(i, wieVar, context);
            this.k1 = hg0Var;
            cxh.a(hg0Var);
            hg0Var.setOnClickListener(new k35(this, context, wieVar, (byte) 0));
            this.c.addView(hg0Var, nqh.d(-2, -2.0f, 49, 0.0f, (nm.m / nm.p) + 8.0f, 0.0f, 0.0f));
            A0(uk.j(0L, vkVar3), false, true, false);
            B0(86400, false);
            editTextBoldCursor.addTextChangedListener(new m35(this));
        }
        z = false;
        if (j > 0) {
            gj7.w1(i).k3(b2, 0, false, null);
        }
        ss ssVar2 = gj7.w1(i).r4;
        long j32 = tL_starGiftUnique.offer_min_stars;
        vk vkVar32 = vk.a;
        uk h22 = uk.h(j32, vkVar32);
        z2 = z;
        h = uk.h(Math.max(h22.a() << 1, ssVar2.p.f()), vkVar32);
        vk vkVar42 = vk.b;
        uk j42 = uk.j(Math.max(h22.e(vkVar42).o(2).b, ssVar2.q.f()), vkVar42);
        j2 = uk.j(Math.max(j42.b << 1, ssVar2.r.f()), vkVar42);
        vkVar = h22.a;
        byte b3 = 3;
        if (vkVar == h.a) {
        }
        vkVar2 = j42.a;
        if (vkVar2 == j2.a) {
        }
        LinearLayout j52 = g59.j(context, 1);
        TextView textView6 = new TextView(context);
        textView6.setText(ki6.M0(2131749534, null));
        textView6.setTextSize(1, 20.0f);
        textView6.setTypeface(nm.o());
        textView6.setGravity(8388627);
        int i32 = aje.A6;
        cke.X(textView6, i32, wieVar);
        j52.addView(textView6, nqh.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.q1 = editTextBoldCursor2;
        if (z2) {
        }
        LinearLayout z03 = i28.z0(context, wieVar);
        j52.addView(z03, nqh.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView22 = new TextView(context);
        this.p1 = textView22;
        du2.t(textView22, 1, 15.0f);
        cke.X(textView22, aje.F6, wieVar);
        z03.addView(textView22, nqh.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        z03.addView(frameLayout2, nqh.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView3 = new ImageView(context);
        this.w1 = imageView3;
        imageView3.setImageResource(R.drawable.star_small_inner);
        frameLayout2.addView(imageView3, nqh.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView22 = new ImageView(context);
        this.x1 = imageView22;
        imageView22.setImageResource(R.drawable.mini_gram_72);
        frameLayout2.addView(imageView22, nqh.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor2.setCursorSize(nm.M(22.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 20.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setSingleLine(true);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(0, 0, 0, 0);
        int i42 = aje.i6;
        editTextBoldCursor2.setCursorColor(aje.u0(i42, wieVar));
        editTextBoldCursor2.setHintText("0");
        editTextBoldCursor2.setHintColor(aje.u0(aje.B6, wieVar));
        cke.X(editTextBoldCursor2, i32, wieVar);
        frameLayout2.addView(editTextBoldCursor2, nqh.d(-1, -1.0f, yv7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        vo voVar2 = new vo(context, false, false, false);
        this.v1 = voVar2;
        int i52 = aje.s6;
        cke.U(voVar2, i52, wieVar);
        voVar2.setTextSize(nm.M(17.0f));
        voVar2.setGravity(5);
        frameLayout2.addView(voVar2, nqh.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView32 = new TextView(context);
        this.r1 = textView32;
        textView32.setTextSize(1, 14.0f);
        j52.addView(textView32, nqh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z022 = i28.z0(context, wieVar);
        z022.setOrientation(0);
        z022.setGravity(16);
        j52.addView(z022, nqh.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView42 = new TextView(context);
        rh4.u(16.0f, 2131749578, 1, textView42, null);
        cke.X(textView42, i32, wieVar);
        TextView l2 = g59.l(z022, textView42, nqh.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.s1 = l2;
        l2.setTextSize(1, 16.0f);
        l2.setGravity(16);
        l2.setCompoundDrawablePadding(nm.M(4.0f));
        cke.X(l2, i42, wieVar);
        z022.addView(l2, nqh.t(-2, -1, 16, 0, 0, 14, 0));
        z022.setOnClickListener(new th3(this, (byte) 29));
        TextView textView52 = new TextView(context);
        this.t1 = textView52;
        textView52.setTextSize(1, 14.0f);
        cke.X(textView52, i52, wieVar);
        j52.addView(textView52, nqh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        v61 h32 = emb.h(24, wieVar, context, true);
        this.u1 = h32;
        h32.setOnClickListener(new View.OnClickListener() { // from class: j35
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6;
                n35 n35Var;
                int i7;
                n35 n35Var2 = n35.this;
                if (n35Var2.u1.h0) {
                    int i8 = i;
                    if (gj7.w1(i8).B2()) {
                        jog.b(i8);
                        return;
                    }
                    o5b u = o5b.u(i8, n35Var2.z1.a);
                    uk m2 = u.e ? uk.m(u.m()) : null;
                    vk vkVar5 = vk.a;
                    vk vkVar6 = vk.b;
                    if (m2 != null) {
                        long j6 = m2.b;
                        uk ukVar = n35Var2.z1;
                        if (j6 >= ukVar.b) {
                            String str = n35Var2.m1;
                            long j7 = n35Var2.n1;
                            String d = ukVar.d();
                            final boolean z3 = n35Var2.z1.a == vkVar6;
                            LinearLayout linearLayout = new LinearLayout(n35Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView62 = new TextView(n35Var2.getContext());
                            textView62.setText(ki6.M0(2131749580, null));
                            int i9 = aje.d5;
                            rh4.w(textView62, i9, n35Var2.K0, 1, 20.0f);
                            linearLayout.addView(textView62, nqh.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(n35Var2.getContext());
                            cke.X(textView7, i9, n35Var2.K0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(nm.X2(n35Var2.z1.a == vkVar5 ? ki6.a0(null, null, 2131749531, d, fj3.s(j7), str) : ki6.a0(null, null, 2131749530, d, fj3.s(j7), str)));
                            linearLayout.addView(textView7, nqh.t(-1, -2, 48, 24, 4, 24, 4));
                            nee neeVar = new nee(n35Var2.getContext(), n35Var2.K0);
                            final long Q1 = gj7.w1(n35Var2.a).Q1(j7);
                            final uk h4 = uk.h(Q1, vkVar5);
                            neeVar.g(ki6.M0(2131749552, null), s7b.j1(z3, ki6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                            if (Q1 > 0) {
                                i6 = 0;
                                neeVar.g(ki6.M0(2131749553, null), s7b.j1(false, ki6.a0(null, null, 2131749588, h4.d()), 0.8f, null), null, null);
                            } else {
                                i6 = 0;
                            }
                            neeVar.g(ki6.M0(2131749554, null), ki6.G(n35Var2.A1 / 3600, "GiftOfferHours", new Object[i6]), null, null);
                            linearLayout.addView(neeVar, nqh.t(-1, -2, 48, 23, 16, 23, 4));
                            vfa.B(n35Var2.a);
                            final long D = vfa.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (Q1 == 0) {
                                spannableStringBuilder.append((CharSequence) s7b.d1(ki6.a0(null, null, 2131749560, d), z3));
                                n35Var = n35Var2;
                                i7 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(ki6.V(null, null, 2131749559, s7b.d1(ki6.a0(null, null, 2131749558, d), true), s7b.b1(ki6.a0(null, null, 2131749558, h4.d()))));
                                n35Var = n35Var2;
                                i7 = 0;
                            } else {
                                n35Var = n35Var2;
                                String d2 = uk.j(n35Var2.z1.b + h4.b, vkVar5).d();
                                i7 = 0;
                                spannableStringBuilder.append((CharSequence) s7b.b1(ki6.a0(null, null, 2131749560, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, n35Var.K0, n35Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final n35 n35Var3 = n35Var;
                            alertDialog$Builder.j(spannableStringBuilder, new re() { // from class: l35
                                @Override // re
                                public final void u(ze zeVar, int i10) {
                                    long j8 = Q1;
                                    n35 n35Var4 = n35.this;
                                    if (j8 > 0) {
                                        int i11 = n35Var4.a;
                                        vk vkVar7 = vk.a;
                                        o5b u2 = o5b.u(i11, vkVar7);
                                        uk m3 = u2.e ? uk.m(u2.m()) : null;
                                        uk h5 = z3 ? uk.h(j8, vkVar7) : uk.j(n35Var4.z1.b + h4.b, vkVar7);
                                        if (m3 == null || m3.b < h5.b) {
                                            new h7b(n35Var4.getContext(), n35Var4.K0, h5.a(), 14, null, null, n35Var4.n1).show();
                                            return;
                                        }
                                    }
                                    d21 h6 = zeVar.h(-1, true, true);
                                    h6.d();
                                    x6e x6eVar = new x6e();
                                    x6eVar.price = n35Var4.z1.q();
                                    x6eVar.peer = gj7.w1(n35Var4.a).n1(n35Var4.n1);
                                    x6eVar.duration = n35Var4.A1;
                                    x6eVar.slug = n35Var4.l1.slug;
                                    x6eVar.random_id = D;
                                    if (j8 > 0) {
                                        x6eVar.flags |= 1;
                                        x6eVar.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(n35Var4.a).sendRequestTyped(x6eVar, new p((Object) n35Var4, (Object) h6, (Object) zeVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.Y0 = true;
                            zeVar.show();
                            return;
                        }
                    }
                    uk ukVar2 = n35Var2.z1;
                    vk vkVar7 = ukVar2.a;
                    Context context2 = context;
                    wie wieVar2 = wieVar;
                    if (vkVar7 == vkVar5) {
                        new h7b(context2, wieVar2, ukVar2.a(), 14, null, null, j).show();
                    } else if (vkVar7 == vkVar6) {
                        new zce(context2, wieVar2, ukVar2, null).show();
                    }
                }
            }
        });
        j52.addView(h32, nqh.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j52;
        hg0 hg0Var2 = new hg0(i, wieVar, context);
        this.k1 = hg0Var2;
        cxh.a(hg0Var2);
        hg0Var2.setOnClickListener(new k35(this, context, wieVar, (byte) 0));
        this.c.addView(hg0Var2, nqh.d(-2, -2.0f, 49, 0.0f, (nm.m / nm.p) + 8.0f, 0.0f, 0.0f));
        A0(uk.j(0L, vkVar32), false, true, false);
        B0(86400, false);
        editTextBoldCursor2.addTextChangedListener(new m35(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void A0(uk ukVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        uk ukVar2 = ukVar;
        vk vkVar = vk.a;
        vk vkVar2 = vk.b;
        uk ukVar3 = this.z1;
        int i = this.B1;
        this.B1 = 0;
        if (ukVar2 != null) {
            this.z1 = ukVar2;
        } else {
            ukVar2 = uk.j(0L, ukVar3.a);
            this.z1 = ukVar2;
            this.B1 |= 1;
        }
        long j = ((uk) ((v37[]) this.y1.b)[ukVar2.a.ordinal()].c).b;
        uk ukVar4 = this.z1;
        if (j < ukVar4.b) {
            this.B1 |= 4;
        }
        if (!ukVar4.l() && ((uk) ((v37[]) this.y1.b)[this.z1.a.ordinal()].b).b > this.z1.b) {
            this.B1 |= 2;
        }
        boolean z5 = z2 || ukVar3.a != this.z1.a;
        boolean z6 = z2 || ukVar3.b != this.z1.b;
        boolean z7 = z2 || i != this.B1;
        if (z5) {
            ImageView imageView = this.x1;
            yu9 yu9Var = this.y1;
            TextView textView = this.t1;
            EditTextBoldCursor editTextBoldCursor = this.q1;
            mo5 mo5Var = this.o1;
            boolean z8 = false;
            if (mo5Var != null) {
                mo5Var.a(this.z1.a == vkVar ? 0 : 1, z3);
            }
            String s = fj3.s(this.n1);
            vk vkVar3 = this.z1.a;
            if (vkVar3 == vkVar) {
                g59.q(null, null, 2131749577, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((uk) ((v37[]) yu9Var.b)[this.z1.a.ordinal()].c).a()).length())});
            } else if (vkVar3 == vkVar2) {
                g59.q(null, null, 2131749576, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((uk) ((v37[]) yu9Var.b)[this.z1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.w1;
            if (z3) {
                imageView2.animate().alpha(this.z1.a == vkVar ? 1.0f : 0.0f).scaleX(this.z1.a == vkVar ? 1.0f : 0.0f).scaleY(this.z1.a == vkVar ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.z1.a == vkVar2 ? 1.0f : 0.0f).scaleX(this.z1.a == vkVar2 ? 1.0f : 0.0f).scaleY(this.z1.a == vkVar2 ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.z1.a == vkVar ? 1.0f : 0.0f);
                imageView.setAlpha(this.z1.a == vkVar2 ? 1.0f : 0.0f);
            }
            hg0 hg0Var = this.k1;
            z4 = z8;
            if (hg0Var != null) {
                vk vkVar4 = this.z1.a;
                z4 = z8;
                if (hg0Var.e != vkVar4) {
                    hg0Var.e = vkVar4;
                    hg0Var.b();
                    z4 = z8;
                }
            }
        } else {
            z4 = 0;
        }
        if (z5 || z7) {
            this.p1.setText(ki6.M0(this.z1.a == vkVar ? 2131749547 : 2131749539, null));
            yu9 yu9Var2 = this.y1;
            String str = this.m1;
            TextView textView2 = this.r1;
            vk vkVar5 = this.z1.a;
            int i2 = this.B1;
            if ((i2 & 4) != 0) {
                int i3 = vkVar5 == vkVar ? 2131749545 : 2131749537;
                String d = ((uk) ((v37[]) yu9Var2.b)[vkVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                g59.q(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = vkVar5 == vkVar ? 2131749544 : 2131749536;
                String d2 = ((uk) ((v37[]) yu9Var2.b)[vkVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                g59.q(null, null, i4, objArr2, textView2);
            } else {
                int i5 = vkVar5 == vkVar ? 2131749546 : 2131749538;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                g59.q(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.B1 & (-9)) != 0 ? true : z4;
            cke.X(textView2, z9 ? aje.k7 : aje.s6, this.K0);
            cke.X(this.q1, z9 ? aje.k7 : aje.A6, this.K0);
        }
        if (z5 || z6 || z7) {
            uk ukVar5 = this.z1;
            boolean z10 = ukVar5.a == vkVar2 ? true : z4;
            v61 v61Var = this.u1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? ukVar5.b() : ki6.E(ukVar5.a(), ',');
            v61Var.i(s7b.B1(s7b.h1(z10, ki6.a0(null, null, 2131749581, objArr4), z10 ? this.E1 : this.D1), z10), z3, true);
            z0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            vk vkVar6 = this.z1.a;
            int i6 = this.a;
            double d3 = vkVar6 == vkVar2 ? gj7.w1(i6).r4.k.i : gj7.w1(i6).r4.I3.i * 1.0E-5d;
            ck0.h();
            sb.append(ck0.f("USD", 2, (long) (this.z1.c() * d3 * 100.0d), z4));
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
            String G = ki6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.s1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.i6, this.K0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        z0(z);
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        nm.i3(new zk4(this, (byte) 27), 50L);
    }

    public final void z0(boolean z) {
        boolean z2 = this.B1 == 0 && this.z1.b > 0;
        v61 v61Var = this.u1;
        if (v61Var.h0 != z2) {
            v61Var.setEnabled(z2);
            v61Var.setClickable(z2);
            if (z) {
                vs8.t(v61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                v61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}

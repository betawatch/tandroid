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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class o35 extends dz0 {
    public static final int[] F1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public int A1;
    public int B1;
    public final f1b C1;
    public final to2[] D1;
    public final to2[] E1;
    public final hg0 k1;
    public final TL_stars.TL_starGiftUnique l1;
    public final String m1;
    public final long n1;
    public final oo5 o1;
    public final TextView p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final TextView s1;
    public final TextView t1;
    public final w61 u1;
    public final vo v1;
    public final ImageView w1;
    public final ImageView x1;
    public final sw9 y1;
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
    public o35(final int i, final long j, f1b f1bVar, final ule uleVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, uleVar, context, true);
        boolean z;
        boolean z2;
        uk h;
        uk j2;
        vk vkVar;
        vk vkVar2;
        k2d b2;
        sw9 sw9Var = new sw9((byte) 4);
        c57[] c57VarArr = (c57[]) sw9Var.b;
        this.y1 = sw9Var;
        this.D1 = new to2[1];
        this.E1 = new to2[1];
        this.a = i;
        this.n1 = j;
        this.l1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.m1 = zt6.m(tL_starGiftUnique.num, ',', sb);
        this.C1 = f1bVar;
        this.y = true;
        this.R0 = true;
        int i2 = yle.U6;
        q0(i2);
        F(i2);
        this.d0 = i2;
        h7b v = h7b.v(i, true);
        if (v.b) {
            a.t();
            if (!z21.a()) {
                a.q();
                TL_stars.StarsAmount m = v.m();
                if (m.nanos == 0) {
                }
            }
            z = true;
            if (j > 0 && mk7.w1(i).c2(j) == null && (b2 = mk7.w1(i).b2(Long.valueOf(j))) != null) {
                mk7.w1(i).i3(b2, 0, false, null);
            }
            ss ssVar = mk7.w1(i).r4;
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
                c57VarArr[vkVar.ordinal()] = new c57(h2, h, b);
            }
            vkVar2 = j4.a;
            if (vkVar2 == j2.a) {
                c57VarArr[vkVar2.ordinal()] = new c57(j4, j2, b);
            }
            LinearLayout j5 = y69.j(context, 1);
            TextView textView = new TextView(context);
            textView.setText(fj6.M0(2131749534, null));
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(nm.o());
            textView.setGravity(8388627);
            int i3 = yle.A6;
            ane.X(textView, i3, uleVar);
            j5.addView(textView, euh.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.q1 = editTextBoldCursor;
            if (z2) {
                this.o1 = null;
            } else {
                oo5 oo5Var = new oo5(context, uleVar);
                this.o1 = oo5Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(fj6.M0(2131743792, null));
                arrayList.add(fj6.M0(2131743791, null));
                oo5Var.b(arrayList, new rg1(this, (byte) 2));
                j5.addView(oo5Var, euh.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
            }
            LinearLayout z0 = a48.z0(context, uleVar);
            j5.addView(z0, euh.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(context);
            this.p1 = textView2;
            eu2.t(textView2, 1, 15.0f);
            ane.X(textView2, yle.F6, uleVar);
            z0.addView(textView2, euh.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            z0.addView(frameLayout, euh.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
            ImageView imageView = new ImageView(context);
            this.w1 = imageView;
            imageView.setImageResource(R.drawable.star_small_inner);
            frameLayout.addView(imageView, euh.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.x1 = imageView2;
            imageView2.setImageResource(R.drawable.mini_gram_72);
            frameLayout.addView(imageView2, euh.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            editTextBoldCursor.setCursorSize(nm.M(22.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setImeOptions(268435462);
            editTextBoldCursor.setTextSize(1, 20.0f);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setBackground(null);
            editTextBoldCursor.setPadding(0, 0, 0, 0);
            int i4 = yle.i6;
            editTextBoldCursor.setCursorColor(yle.u0(i4, uleVar));
            editTextBoldCursor.setHintText("0");
            editTextBoldCursor.setHintColor(yle.u0(yle.B6, uleVar));
            ane.X(editTextBoldCursor, i3, uleVar);
            frameLayout.addView(editTextBoldCursor, euh.d(-1, -1.0f, ex7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
            vo voVar = new vo(context, false, false, false);
            this.v1 = voVar;
            int i5 = yle.s6;
            ane.U(voVar, i5, uleVar);
            voVar.setTextSize(nm.M(17.0f));
            voVar.setGravity(5);
            frameLayout.addView(voVar, euh.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r1 = textView3;
            textView3.setTextSize(1, 14.0f);
            j5.addView(textView3, euh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            LinearLayout z02 = a48.z0(context, uleVar);
            z02.setOrientation(0);
            z02.setGravity(16);
            j5.addView(z02, euh.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
            TextView textView4 = new TextView(context);
            sh4.u(16.0f, 2131749578, 1, textView4, null);
            ane.X(textView4, i3, uleVar);
            TextView l = y69.l(z02, textView4, euh.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
            this.s1 = l;
            l.setTextSize(1, 16.0f);
            l.setGravity(16);
            l.setCompoundDrawablePadding(nm.M(4.0f));
            ane.X(l, i4, uleVar);
            z02.addView(l, euh.t(-2, -1, 16, 0, 0, 14, 0));
            z02.setOnClickListener(new uh3(this, (byte) 29));
            TextView textView5 = new TextView(context);
            this.t1 = textView5;
            textView5.setTextSize(1, 14.0f);
            ane.X(textView5, i5, uleVar);
            j5.addView(textView5, euh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            w61 h3 = mob.h(24, uleVar, context, true);
            this.u1 = h3;
            h3.setOnClickListener(new View.OnClickListener() { // from class: k35
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6;
                    o35 o35Var;
                    int i7;
                    o35 o35Var2 = o35.this;
                    if (o35Var2.u1.h0) {
                        int i8 = i;
                        if (mk7.w1(i8).B2()) {
                            csg.b(i8);
                            return;
                        }
                        h7b u = h7b.u(i8, o35Var2.z1.a);
                        uk m2 = u.e ? uk.m(u.m()) : null;
                        vk vkVar5 = vk.a;
                        vk vkVar6 = vk.b;
                        if (m2 != null) {
                            long j6 = m2.b;
                            uk ukVar = o35Var2.z1;
                            if (j6 >= ukVar.b) {
                                String str = o35Var2.m1;
                                long j7 = o35Var2.n1;
                                String d = ukVar.d();
                                final boolean z3 = o35Var2.z1.a == vkVar6;
                                LinearLayout linearLayout = new LinearLayout(o35Var2.getContext());
                                linearLayout.setOrientation(1);
                                TextView textView6 = new TextView(o35Var2.getContext());
                                textView6.setText(fj6.M0(2131749580, null));
                                int i9 = yle.d5;
                                sh4.w(textView6, i9, o35Var2.K0, 1, 20.0f);
                                linearLayout.addView(textView6, euh.t(-1, -2, 48, 24, 4, 24, 14));
                                TextView textView7 = new TextView(o35Var2.getContext());
                                ane.X(textView7, i9, o35Var2.K0);
                                textView7.setTextSize(1, 16.0f);
                                textView7.setText(nm.X2(o35Var2.z1.a == vkVar5 ? fj6.a0(null, null, 2131749531, d, gj3.s(j7), str) : fj6.a0(null, null, 2131749530, d, gj3.s(j7), str)));
                                linearLayout.addView(textView7, euh.t(-1, -2, 48, 24, 4, 24, 4));
                                jhe jheVar = new jhe(o35Var2.getContext(), o35Var2.K0);
                                final long Q1 = mk7.w1(o35Var2.a).Q1(j7);
                                final uk h4 = uk.h(Q1, vkVar5);
                                jheVar.g(fj6.M0(2131749552, null), l9b.j1(z3, fj6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                                if (Q1 > 0) {
                                    i6 = 0;
                                    jheVar.g(fj6.M0(2131749553, null), l9b.j1(false, fj6.a0(null, null, 2131749588, h4.d()), 0.8f, null), null, null);
                                } else {
                                    i6 = 0;
                                }
                                jheVar.g(fj6.M0(2131749554, null), fj6.G(o35Var2.A1 / 3600, "GiftOfferHours", new Object[i6]), null, null);
                                linearLayout.addView(jheVar, euh.t(-1, -2, 48, 23, 16, 23, 4));
                                oha.B(o35Var2.a);
                                final long D = oha.D();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                if (Q1 == 0) {
                                    spannableStringBuilder.append((CharSequence) l9b.d1(fj6.a0(null, null, 2131749560, d), z3));
                                    o35Var = o35Var2;
                                    i7 = 0;
                                } else if (z3) {
                                    spannableStringBuilder.append(fj6.V(null, null, 2131749559, l9b.d1(fj6.a0(null, null, 2131749558, d), true), l9b.b1(fj6.a0(null, null, 2131749558, h4.d()))));
                                    o35Var = o35Var2;
                                    i7 = 0;
                                } else {
                                    o35Var = o35Var2;
                                    String d2 = uk.j(o35Var2.z1.b + h4.b, vkVar5).d();
                                    i7 = 0;
                                    spannableStringBuilder.append((CharSequence) l9b.b1(fj6.a0(null, null, 2131749560, d2)));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, o35Var.K0, o35Var.getContext());
                                alertDialog$Builder.n(linearLayout);
                                final o35 o35Var3 = o35Var;
                                alertDialog$Builder.j(spannableStringBuilder, new re() { // from class: m35
                                    @Override // re
                                    public final void u(ze zeVar, int i10) {
                                        long j8 = Q1;
                                        o35 o35Var4 = o35.this;
                                        if (j8 > 0) {
                                            int i11 = o35Var4.a;
                                            vk vkVar7 = vk.a;
                                            h7b u2 = h7b.u(i11, vkVar7);
                                            uk m3 = u2.e ? uk.m(u2.m()) : null;
                                            uk h5 = z3 ? uk.h(j8, vkVar7) : uk.j(o35Var4.z1.b + h4.b, vkVar7);
                                            if (m3 == null || m3.b < h5.b) {
                                                new a9b(o35Var4.getContext(), o35Var4.K0, h5.a(), 14, null, null, o35Var4.n1).show();
                                                return;
                                            }
                                        }
                                        e21 h6 = zeVar.h(-1, true, true);
                                        h6.d();
                                        u9e u9eVar = new u9e();
                                        u9eVar.price = o35Var4.z1.q();
                                        u9eVar.peer = mk7.w1(o35Var4.a).n1(o35Var4.n1);
                                        u9eVar.duration = o35Var4.A1;
                                        u9eVar.slug = o35Var4.l1.slug;
                                        u9eVar.random_id = D;
                                        if (j8 > 0) {
                                            u9eVar.flags |= 1;
                                            u9eVar.allow_paid_stars = j8;
                                        }
                                        ConnectionsManager.getInstance(o35Var4.a).sendRequestTyped(u9eVar, new p((Object) o35Var4, (Object) h6, (Object) zeVar, (byte) 11));
                                    }
                                });
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.Y0 = true;
                                zeVar.show();
                                return;
                            }
                        }
                        uk ukVar2 = o35Var2.z1;
                        vk vkVar7 = ukVar2.a;
                        Context context2 = context;
                        ule uleVar2 = uleVar;
                        if (vkVar7 == vkVar5) {
                            new a9b(context2, uleVar2, ukVar2.a(), 14, null, null, j).show();
                        } else if (vkVar7 == vkVar6) {
                            new vfe(context2, uleVar2, ukVar2, null).show();
                        }
                    }
                }
            });
            j5.addView(h3, euh.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
            this.Q = j5;
            hg0 hg0Var = new hg0(i, uleVar, context);
            this.k1 = hg0Var;
            u0i.a(hg0Var);
            hg0Var.setOnClickListener(new l35(this, context, uleVar, (byte) 0));
            this.c.addView(hg0Var, euh.d(-2, -2.0f, 49, 0.0f, (nm.m / nm.p) + 8.0f, 0.0f, 0.0f));
            A0(uk.j(0L, vkVar3), false, true, false);
            B0(86400, false);
            editTextBoldCursor.addTextChangedListener(new n35(this));
        }
        z = false;
        if (j > 0) {
            mk7.w1(i).i3(b2, 0, false, null);
        }
        ss ssVar2 = mk7.w1(i).r4;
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
        LinearLayout j52 = y69.j(context, 1);
        TextView textView6 = new TextView(context);
        textView6.setText(fj6.M0(2131749534, null));
        textView6.setTextSize(1, 20.0f);
        textView6.setTypeface(nm.o());
        textView6.setGravity(8388627);
        int i32 = yle.A6;
        ane.X(textView6, i32, uleVar);
        j52.addView(textView6, euh.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.q1 = editTextBoldCursor2;
        if (z2) {
        }
        LinearLayout z03 = a48.z0(context, uleVar);
        j52.addView(z03, euh.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView22 = new TextView(context);
        this.p1 = textView22;
        eu2.t(textView22, 1, 15.0f);
        ane.X(textView22, yle.F6, uleVar);
        z03.addView(textView22, euh.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        z03.addView(frameLayout2, euh.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView3 = new ImageView(context);
        this.w1 = imageView3;
        imageView3.setImageResource(R.drawable.star_small_inner);
        frameLayout2.addView(imageView3, euh.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView22 = new ImageView(context);
        this.x1 = imageView22;
        imageView22.setImageResource(R.drawable.mini_gram_72);
        frameLayout2.addView(imageView22, euh.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor2.setCursorSize(nm.M(22.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 20.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setSingleLine(true);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(0, 0, 0, 0);
        int i42 = yle.i6;
        editTextBoldCursor2.setCursorColor(yle.u0(i42, uleVar));
        editTextBoldCursor2.setHintText("0");
        editTextBoldCursor2.setHintColor(yle.u0(yle.B6, uleVar));
        ane.X(editTextBoldCursor2, i32, uleVar);
        frameLayout2.addView(editTextBoldCursor2, euh.d(-1, -1.0f, ex7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        vo voVar2 = new vo(context, false, false, false);
        this.v1 = voVar2;
        int i52 = yle.s6;
        ane.U(voVar2, i52, uleVar);
        voVar2.setTextSize(nm.M(17.0f));
        voVar2.setGravity(5);
        frameLayout2.addView(voVar2, euh.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView32 = new TextView(context);
        this.r1 = textView32;
        textView32.setTextSize(1, 14.0f);
        j52.addView(textView32, euh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z022 = a48.z0(context, uleVar);
        z022.setOrientation(0);
        z022.setGravity(16);
        j52.addView(z022, euh.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView42 = new TextView(context);
        sh4.u(16.0f, 2131749578, 1, textView42, null);
        ane.X(textView42, i32, uleVar);
        TextView l2 = y69.l(z022, textView42, euh.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.s1 = l2;
        l2.setTextSize(1, 16.0f);
        l2.setGravity(16);
        l2.setCompoundDrawablePadding(nm.M(4.0f));
        ane.X(l2, i42, uleVar);
        z022.addView(l2, euh.t(-2, -1, 16, 0, 0, 14, 0));
        z022.setOnClickListener(new uh3(this, (byte) 29));
        TextView textView52 = new TextView(context);
        this.t1 = textView52;
        textView52.setTextSize(1, 14.0f);
        ane.X(textView52, i52, uleVar);
        j52.addView(textView52, euh.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        w61 h32 = mob.h(24, uleVar, context, true);
        this.u1 = h32;
        h32.setOnClickListener(new View.OnClickListener() { // from class: k35
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6;
                o35 o35Var;
                int i7;
                o35 o35Var2 = o35.this;
                if (o35Var2.u1.h0) {
                    int i8 = i;
                    if (mk7.w1(i8).B2()) {
                        csg.b(i8);
                        return;
                    }
                    h7b u = h7b.u(i8, o35Var2.z1.a);
                    uk m2 = u.e ? uk.m(u.m()) : null;
                    vk vkVar5 = vk.a;
                    vk vkVar6 = vk.b;
                    if (m2 != null) {
                        long j6 = m2.b;
                        uk ukVar = o35Var2.z1;
                        if (j6 >= ukVar.b) {
                            String str = o35Var2.m1;
                            long j7 = o35Var2.n1;
                            String d = ukVar.d();
                            final boolean z3 = o35Var2.z1.a == vkVar6;
                            LinearLayout linearLayout = new LinearLayout(o35Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView62 = new TextView(o35Var2.getContext());
                            textView62.setText(fj6.M0(2131749580, null));
                            int i9 = yle.d5;
                            sh4.w(textView62, i9, o35Var2.K0, 1, 20.0f);
                            linearLayout.addView(textView62, euh.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(o35Var2.getContext());
                            ane.X(textView7, i9, o35Var2.K0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(nm.X2(o35Var2.z1.a == vkVar5 ? fj6.a0(null, null, 2131749531, d, gj3.s(j7), str) : fj6.a0(null, null, 2131749530, d, gj3.s(j7), str)));
                            linearLayout.addView(textView7, euh.t(-1, -2, 48, 24, 4, 24, 4));
                            jhe jheVar = new jhe(o35Var2.getContext(), o35Var2.K0);
                            final long Q1 = mk7.w1(o35Var2.a).Q1(j7);
                            final uk h4 = uk.h(Q1, vkVar5);
                            jheVar.g(fj6.M0(2131749552, null), l9b.j1(z3, fj6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                            if (Q1 > 0) {
                                i6 = 0;
                                jheVar.g(fj6.M0(2131749553, null), l9b.j1(false, fj6.a0(null, null, 2131749588, h4.d()), 0.8f, null), null, null);
                            } else {
                                i6 = 0;
                            }
                            jheVar.g(fj6.M0(2131749554, null), fj6.G(o35Var2.A1 / 3600, "GiftOfferHours", new Object[i6]), null, null);
                            linearLayout.addView(jheVar, euh.t(-1, -2, 48, 23, 16, 23, 4));
                            oha.B(o35Var2.a);
                            final long D = oha.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (Q1 == 0) {
                                spannableStringBuilder.append((CharSequence) l9b.d1(fj6.a0(null, null, 2131749560, d), z3));
                                o35Var = o35Var2;
                                i7 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(fj6.V(null, null, 2131749559, l9b.d1(fj6.a0(null, null, 2131749558, d), true), l9b.b1(fj6.a0(null, null, 2131749558, h4.d()))));
                                o35Var = o35Var2;
                                i7 = 0;
                            } else {
                                o35Var = o35Var2;
                                String d2 = uk.j(o35Var2.z1.b + h4.b, vkVar5).d();
                                i7 = 0;
                                spannableStringBuilder.append((CharSequence) l9b.b1(fj6.a0(null, null, 2131749560, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, o35Var.K0, o35Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final o35 o35Var3 = o35Var;
                            alertDialog$Builder.j(spannableStringBuilder, new re() { // from class: m35
                                @Override // re
                                public final void u(ze zeVar, int i10) {
                                    long j8 = Q1;
                                    o35 o35Var4 = o35.this;
                                    if (j8 > 0) {
                                        int i11 = o35Var4.a;
                                        vk vkVar7 = vk.a;
                                        h7b u2 = h7b.u(i11, vkVar7);
                                        uk m3 = u2.e ? uk.m(u2.m()) : null;
                                        uk h5 = z3 ? uk.h(j8, vkVar7) : uk.j(o35Var4.z1.b + h4.b, vkVar7);
                                        if (m3 == null || m3.b < h5.b) {
                                            new a9b(o35Var4.getContext(), o35Var4.K0, h5.a(), 14, null, null, o35Var4.n1).show();
                                            return;
                                        }
                                    }
                                    e21 h6 = zeVar.h(-1, true, true);
                                    h6.d();
                                    u9e u9eVar = new u9e();
                                    u9eVar.price = o35Var4.z1.q();
                                    u9eVar.peer = mk7.w1(o35Var4.a).n1(o35Var4.n1);
                                    u9eVar.duration = o35Var4.A1;
                                    u9eVar.slug = o35Var4.l1.slug;
                                    u9eVar.random_id = D;
                                    if (j8 > 0) {
                                        u9eVar.flags |= 1;
                                        u9eVar.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(o35Var4.a).sendRequestTyped(u9eVar, new p((Object) o35Var4, (Object) h6, (Object) zeVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.Y0 = true;
                            zeVar.show();
                            return;
                        }
                    }
                    uk ukVar2 = o35Var2.z1;
                    vk vkVar7 = ukVar2.a;
                    Context context2 = context;
                    ule uleVar2 = uleVar;
                    if (vkVar7 == vkVar5) {
                        new a9b(context2, uleVar2, ukVar2.a(), 14, null, null, j).show();
                    } else if (vkVar7 == vkVar6) {
                        new vfe(context2, uleVar2, ukVar2, null).show();
                    }
                }
            }
        });
        j52.addView(h32, euh.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j52;
        hg0 hg0Var2 = new hg0(i, uleVar, context);
        this.k1 = hg0Var2;
        u0i.a(hg0Var2);
        hg0Var2.setOnClickListener(new l35(this, context, uleVar, (byte) 0));
        this.c.addView(hg0Var2, euh.d(-2, -2.0f, 49, 0.0f, (nm.m / nm.p) + 8.0f, 0.0f, 0.0f));
        A0(uk.j(0L, vkVar32), false, true, false);
        B0(86400, false);
        editTextBoldCursor2.addTextChangedListener(new n35(this));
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
        long j = ((uk) ((c57[]) this.y1.b)[ukVar2.a.ordinal()].c).b;
        uk ukVar4 = this.z1;
        if (j < ukVar4.b) {
            this.B1 |= 4;
        }
        if (!ukVar4.l() && ((uk) ((c57[]) this.y1.b)[this.z1.a.ordinal()].b).b > this.z1.b) {
            this.B1 |= 2;
        }
        boolean z5 = z2 || ukVar3.a != this.z1.a;
        boolean z6 = z2 || ukVar3.b != this.z1.b;
        boolean z7 = z2 || i != this.B1;
        if (z5) {
            ImageView imageView = this.x1;
            sw9 sw9Var = this.y1;
            TextView textView = this.t1;
            EditTextBoldCursor editTextBoldCursor = this.q1;
            oo5 oo5Var = this.o1;
            boolean z8 = false;
            if (oo5Var != null) {
                oo5Var.a(this.z1.a == vkVar ? 0 : 1, z3);
            }
            String s = gj3.s(this.n1);
            vk vkVar3 = this.z1.a;
            if (vkVar3 == vkVar) {
                y69.q(null, null, 2131749577, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((uk) ((c57[]) sw9Var.b)[this.z1.a.ordinal()].c).a()).length())});
            } else if (vkVar3 == vkVar2) {
                y69.q(null, null, 2131749576, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((uk) ((c57[]) sw9Var.b)[this.z1.a.ordinal()].c).a()).length() + 3)});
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
            this.p1.setText(fj6.M0(this.z1.a == vkVar ? 2131749547 : 2131749539, null));
            sw9 sw9Var2 = this.y1;
            String str = this.m1;
            TextView textView2 = this.r1;
            vk vkVar5 = this.z1.a;
            int i2 = this.B1;
            if ((i2 & 4) != 0) {
                int i3 = vkVar5 == vkVar ? 2131749545 : 2131749537;
                String d = ((uk) ((c57[]) sw9Var2.b)[vkVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                y69.q(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = vkVar5 == vkVar ? 2131749544 : 2131749536;
                String d2 = ((uk) ((c57[]) sw9Var2.b)[vkVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                y69.q(null, null, i4, objArr2, textView2);
            } else {
                int i5 = vkVar5 == vkVar ? 2131749546 : 2131749538;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                y69.q(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.B1 & (-9)) != 0 ? true : z4;
            ane.X(textView2, z9 ? yle.k7 : yle.s6, this.K0);
            ane.X(this.q1, z9 ? yle.k7 : yle.A6, this.K0);
        }
        if (z5 || z6 || z7) {
            uk ukVar5 = this.z1;
            boolean z10 = ukVar5.a == vkVar2 ? true : z4;
            w61 w61Var = this.u1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? ukVar5.b() : fj6.E(ukVar5.a(), ',');
            w61Var.i(l9b.B1(l9b.h1(z10, fj6.a0(null, null, 2131749581, objArr4), z10 ? this.E1 : this.D1), z10), z3, true);
            z0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            vk vkVar6 = this.z1.a;
            int i6 = this.a;
            double d3 = vkVar6 == vkVar2 ? mk7.w1(i6).r4.k.i : mk7.w1(i6).r4.K3.i * 1.0E-5d;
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
            String G = fj6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.s1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.i6, this.K0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        z0(z);
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        nm.i3(new al4(this, (byte) 27), 50L);
    }

    public final void z0(boolean z) {
        boolean z2 = this.B1 == 0 && this.z1.b > 0;
        w61 w61Var = this.u1;
        if (w61Var.h0 != z2) {
            w61Var.setEnabled(z2);
            w61Var.setClickable(z2);
            if (z) {
                nu8.t(w61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                w61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}

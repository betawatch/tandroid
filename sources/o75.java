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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class o75 extends d01 {
    public static final int[] F1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public int A1;
    public int B1;
    public final mab C1;
    public final hr2[] D1;
    public final hr2[] E1;
    public final ah0 k1;
    public final TL_stars.TL_starGiftUnique l1;
    public final String m1;
    public final long n1;
    public final bu5 o1;
    public final TextView p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final TextView s1;
    public final TextView t1;
    public final z71 u1;
    public final ip v1;
    public final ImageView w1;
    public final ImageView x1;
    public final g4a y1;
    public hl z1;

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
    public o75(final int i, final long j, mab mabVar, final krd krdVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, krdVar, context, true);
        boolean z;
        boolean z2;
        hl h;
        hl j2;
        il ilVar;
        il ilVar2;
        TLRPC.User b2;
        g4a g4aVar = new g4a((byte) 4);
        sa7[] sa7VarArr = (sa7[]) g4aVar.b;
        this.y1 = g4aVar;
        this.D1 = new hr2[1];
        this.E1 = new hr2[1];
        this.a = i;
        this.n1 = j;
        this.l1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.m1 = qz6.l(tL_starGiftUnique.num, ',', sb);
        this.C1 = mabVar;
        this.y = true;
        this.R0 = true;
        int i2 = ord.U6;
        q0(i2);
        G(i2);
        this.d0 = i2;
        sgb v = sgb.v(i, true);
        if (v.b) {
            a.t();
            if (!a41.a()) {
                a.q();
                TL_stars.StarsAmount m = v.m();
                if (m.nanos == 0) {
                }
            }
            z = true;
            if (j > 0 && kq7.w1(i).c2(j) == null && (b2 = kq7.w1(i).b2(Long.valueOf(j))) != null) {
                kq7.w1(i).k3(b2, 0, false, null);
            }
            ft ftVar = kq7.w1(i).r4;
            long j3 = tL_starGiftUnique.offer_min_stars;
            il ilVar3 = il.a;
            hl h2 = hl.h(j3, ilVar3);
            z2 = z;
            h = hl.h(Math.max(h2.a() << 1, ftVar.p.f()), ilVar3);
            il ilVar4 = il.b;
            hl j4 = hl.j(Math.max(h2.e(ilVar4).o(2).b, ftVar.q.f()), ilVar4);
            j2 = hl.j(Math.max(j4.b << 1, ftVar.r.f()), ilVar4);
            ilVar = h2.a;
            byte b = 3;
            if (ilVar == h.a) {
                sa7VarArr[ilVar.ordinal()] = new sa7(h2, h, b);
            }
            ilVar2 = j4.a;
            if (ilVar2 == j2.a) {
                sa7VarArr[ilVar2.ordinal()] = new sa7(j4, j2, b);
            }
            LinearLayout j5 = de9.j(context, 1);
            TextView textView = new TextView(context);
            textView.setText(qo6.M0(2131749534, null));
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(an.o());
            textView.setGravity(8388627);
            int i3 = ord.A6;
            qsd.X(textView, i3, krdVar);
            j5.addView(textView, tzg.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.q1 = editTextBoldCursor;
            if (z2) {
                this.o1 = null;
            } else {
                bu5 bu5Var = new bu5(context, krdVar);
                this.o1 = bu5Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(qo6.M0(2131743826, null));
                arrayList.add(qo6.M0(2131743825, null));
                bu5Var.b(arrayList, new yh1(this, (byte) 2));
                j5.addView(bu5Var, tzg.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
            }
            LinearLayout z0 = z98.z0(context, krdVar);
            j5.addView(z0, tzg.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(context);
            this.p1 = textView2;
            sw2.t(textView2, 1, 15.0f);
            qsd.X(textView2, ord.F6, krdVar);
            z0.addView(textView2, tzg.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            z0.addView(frameLayout, tzg.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
            ImageView imageView = new ImageView(context);
            this.w1 = imageView;
            imageView.setImageResource(R.drawable.star_small_inner);
            frameLayout.addView(imageView, tzg.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.x1 = imageView2;
            imageView2.setImageResource(R.drawable.mini_gram_72);
            frameLayout.addView(imageView2, tzg.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            editTextBoldCursor.setCursorSize(an.M(22.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setImeOptions(268435462);
            editTextBoldCursor.setTextSize(1, 20.0f);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setBackground(null);
            editTextBoldCursor.setPadding(0, 0, 0, 0);
            int i4 = ord.i6;
            editTextBoldCursor.setCursorColor(ord.u0(i4, krdVar));
            editTextBoldCursor.setHintText("0");
            editTextBoldCursor.setHintColor(ord.u0(ord.B6, krdVar));
            qsd.X(editTextBoldCursor, i3, krdVar);
            frameLayout.addView(editTextBoldCursor, tzg.d(-1, -1.0f, e38.D1, 50.0f, 0.0f, 120.0f, 0.0f));
            ip ipVar = new ip(context, false, false, false);
            this.v1 = ipVar;
            int i5 = ord.s6;
            qsd.U(ipVar, i5, krdVar);
            ipVar.setTextSize(an.M(17.0f));
            ipVar.setGravity(5);
            frameLayout.addView(ipVar, tzg.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r1 = textView3;
            textView3.setTextSize(1, 14.0f);
            j5.addView(textView3, tzg.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            LinearLayout z02 = z98.z0(context, krdVar);
            z02.setOrientation(0);
            z02.setGravity(16);
            j5.addView(z02, tzg.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
            TextView textView4 = new TextView(context);
            kl4.u(16.0f, 2131749578, 1, textView4, null);
            qsd.X(textView4, i3, krdVar);
            TextView l = de9.l(z02, textView4, tzg.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
            this.s1 = l;
            l.setTextSize(1, 16.0f);
            l.setGravity(16);
            l.setCompoundDrawablePadding(an.M(4.0f));
            qsd.X(l, i4, krdVar);
            z02.addView(l, tzg.t(-2, -1, 16, 0, 0, 14, 0));
            z02.setOnClickListener(new pk3(this, (byte) 29));
            TextView textView5 = new TextView(context);
            this.t1 = textView5;
            textView5.setTextSize(1, 14.0f);
            qsd.X(textView5, i5, krdVar);
            j5.addView(textView5, tzg.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            z71 g = ayb.g(24, krdVar, context, true);
            this.u1 = g;
            g.setOnClickListener(new View.OnClickListener() { // from class: k75
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6;
                    o75 o75Var;
                    int i7;
                    o75 o75Var2 = o75.this;
                    if (o75Var2.u1.h0) {
                        int i8 = i;
                        if (kq7.w1(i8).B2()) {
                            i5.b(i8);
                            return;
                        }
                        sgb u = sgb.u(i8, o75Var2.z1.a);
                        hl m2 = u.e ? hl.m(u.m()) : null;
                        il ilVar5 = il.a;
                        il ilVar6 = il.b;
                        if (m2 != null) {
                            long j6 = m2.b;
                            hl hlVar = o75Var2.z1;
                            if (j6 >= hlVar.b) {
                                String str = o75Var2.m1;
                                long j7 = o75Var2.n1;
                                String d = hlVar.d();
                                final boolean z3 = o75Var2.z1.a == ilVar6;
                                LinearLayout linearLayout = new LinearLayout(o75Var2.getContext());
                                linearLayout.setOrientation(1);
                                TextView textView6 = new TextView(o75Var2.getContext());
                                textView6.setText(qo6.M0(2131749580, null));
                                int i9 = ord.d5;
                                kl4.w(textView6, i9, o75Var2.K0, 1, 20.0f);
                                linearLayout.addView(textView6, tzg.t(-1, -2, 48, 24, 4, 24, 14));
                                TextView textView7 = new TextView(o75Var2.getContext());
                                qsd.X(textView7, i9, o75Var2.K0);
                                textView7.setTextSize(1, 16.0f);
                                textView7.setText(an.X2(o75Var2.z1.a == ilVar5 ? qo6.a0(null, null, 2131749531, d, dm3.s(j7), str) : qo6.a0(null, null, 2131749530, d, dm3.s(j7), str)));
                                linearLayout.addView(textView7, tzg.t(-1, -2, 48, 24, 4, 24, 4));
                                wmd wmdVar = new wmd(o75Var2.getContext(), o75Var2.K0);
                                final long Q1 = kq7.w1(o75Var2.a).Q1(j7);
                                final hl h3 = hl.h(Q1, ilVar5);
                                wmdVar.g(qo6.M0(2131749552, null), wib.j1(z3, qo6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                                if (Q1 > 0) {
                                    i6 = 0;
                                    wmdVar.g(qo6.M0(2131749553, null), wib.j1(false, qo6.a0(null, null, 2131749588, h3.d()), 0.8f, null), null, null);
                                } else {
                                    i6 = 0;
                                }
                                wmdVar.g(qo6.M0(2131749554, null), qo6.G(o75Var2.A1 / 3600, "GiftOfferHours", new Object[i6]), null, null);
                                linearLayout.addView(wmdVar, tzg.t(-1, -2, 48, 23, 16, 23, 4));
                                wpa.B(o75Var2.a);
                                final long D = wpa.D();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                if (Q1 == 0) {
                                    spannableStringBuilder.append((CharSequence) wib.d1(qo6.a0(null, null, 2131749560, d), z3));
                                    o75Var = o75Var2;
                                    i7 = 0;
                                } else if (z3) {
                                    spannableStringBuilder.append(qo6.V(null, null, 2131749559, wib.d1(qo6.a0(null, null, 2131749558, d), true), wib.b1(qo6.a0(null, null, 2131749558, h3.d()))));
                                    o75Var = o75Var2;
                                    i7 = 0;
                                } else {
                                    o75Var = o75Var2;
                                    String d2 = hl.j(o75Var2.z1.b + h3.b, ilVar5).d();
                                    i7 = 0;
                                    spannableStringBuilder.append((CharSequence) wib.b1(qo6.a0(null, null, 2131749560, d2)));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, o75Var.K0, o75Var.getContext());
                                alertDialog$Builder.n(linearLayout);
                                final o75 o75Var3 = o75Var;
                                alertDialog$Builder.j(spannableStringBuilder, new ve() { // from class: m75
                                    @Override // ve
                                    public final void o(df dfVar, int i10) {
                                        long j8 = Q1;
                                        o75 o75Var4 = o75.this;
                                        if (j8 > 0) {
                                            int i11 = o75Var4.a;
                                            il ilVar7 = il.a;
                                            sgb u2 = sgb.u(i11, ilVar7);
                                            hl m3 = u2.e ? hl.m(u2.m()) : null;
                                            hl h4 = z3 ? hl.h(j8, ilVar7) : hl.j(o75Var4.z1.b + h3.b, ilVar7);
                                            if (m3 == null || m3.b < h4.b) {
                                                new lib(o75Var4.getContext(), o75Var4.K0, h4.a(), 14, null, null, o75Var4.n1).show();
                                                return;
                                            }
                                        }
                                        f31 h5 = dfVar.h(-1, true, true);
                                        h5.d();
                                        zed zedVar = new zed();
                                        zedVar.price = o75Var4.z1.q();
                                        zedVar.peer = kq7.w1(o75Var4.a).n1(o75Var4.n1);
                                        zedVar.duration = o75Var4.A1;
                                        zedVar.slug = o75Var4.l1.slug;
                                        zedVar.random_id = D;
                                        if (j8 > 0) {
                                            zedVar.flags |= 1;
                                            zedVar.allow_paid_stars = j8;
                                        }
                                        ConnectionsManager.getInstance(o75Var4.a).sendRequestTyped(zedVar, new o((Object) o75Var4, (Object) h5, (Object) dfVar, (byte) 11));
                                    }
                                });
                                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.Y0 = true;
                                dfVar.show();
                                return;
                            }
                        }
                        hl hlVar2 = o75Var2.z1;
                        il ilVar7 = hlVar2.a;
                        Context context2 = context;
                        krd krdVar2 = krdVar;
                        if (ilVar7 == ilVar5) {
                            new lib(context2, krdVar2, hlVar2.a(), 14, null, null, j).show();
                        } else if (ilVar7 == ilVar6) {
                            new hld(context2, krdVar2, hlVar2, null).show();
                        }
                    }
                }
            });
            j5.addView(g, tzg.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
            this.Q = j5;
            ah0 ah0Var = new ah0(i, krdVar, context);
            this.k1 = ah0Var;
            m6h.a(ah0Var);
            ah0Var.setOnClickListener(new l75(this, context, krdVar, (byte) 0));
            this.c.addView(ah0Var, tzg.d(-2, -2.0f, 49, 0.0f, (an.m / an.p) + 8.0f, 0.0f, 0.0f));
            A0(hl.j(0L, ilVar3), false, true, false);
            B0(86400, false);
            editTextBoldCursor.addTextChangedListener(new n75(this));
        }
        z = false;
        if (j > 0) {
            kq7.w1(i).k3(b2, 0, false, null);
        }
        ft ftVar2 = kq7.w1(i).r4;
        long j32 = tL_starGiftUnique.offer_min_stars;
        il ilVar32 = il.a;
        hl h22 = hl.h(j32, ilVar32);
        z2 = z;
        h = hl.h(Math.max(h22.a() << 1, ftVar2.p.f()), ilVar32);
        il ilVar42 = il.b;
        hl j42 = hl.j(Math.max(h22.e(ilVar42).o(2).b, ftVar2.q.f()), ilVar42);
        j2 = hl.j(Math.max(j42.b << 1, ftVar2.r.f()), ilVar42);
        ilVar = h22.a;
        byte b3 = 3;
        if (ilVar == h.a) {
        }
        ilVar2 = j42.a;
        if (ilVar2 == j2.a) {
        }
        LinearLayout j52 = de9.j(context, 1);
        TextView textView6 = new TextView(context);
        textView6.setText(qo6.M0(2131749534, null));
        textView6.setTextSize(1, 20.0f);
        textView6.setTypeface(an.o());
        textView6.setGravity(8388627);
        int i32 = ord.A6;
        qsd.X(textView6, i32, krdVar);
        j52.addView(textView6, tzg.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.q1 = editTextBoldCursor2;
        if (z2) {
        }
        LinearLayout z03 = z98.z0(context, krdVar);
        j52.addView(z03, tzg.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView22 = new TextView(context);
        this.p1 = textView22;
        sw2.t(textView22, 1, 15.0f);
        qsd.X(textView22, ord.F6, krdVar);
        z03.addView(textView22, tzg.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        z03.addView(frameLayout2, tzg.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView3 = new ImageView(context);
        this.w1 = imageView3;
        imageView3.setImageResource(R.drawable.star_small_inner);
        frameLayout2.addView(imageView3, tzg.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView22 = new ImageView(context);
        this.x1 = imageView22;
        imageView22.setImageResource(R.drawable.mini_gram_72);
        frameLayout2.addView(imageView22, tzg.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor2.setCursorSize(an.M(22.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 20.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setSingleLine(true);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(0, 0, 0, 0);
        int i42 = ord.i6;
        editTextBoldCursor2.setCursorColor(ord.u0(i42, krdVar));
        editTextBoldCursor2.setHintText("0");
        editTextBoldCursor2.setHintColor(ord.u0(ord.B6, krdVar));
        qsd.X(editTextBoldCursor2, i32, krdVar);
        frameLayout2.addView(editTextBoldCursor2, tzg.d(-1, -1.0f, e38.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        ip ipVar2 = new ip(context, false, false, false);
        this.v1 = ipVar2;
        int i52 = ord.s6;
        qsd.U(ipVar2, i52, krdVar);
        ipVar2.setTextSize(an.M(17.0f));
        ipVar2.setGravity(5);
        frameLayout2.addView(ipVar2, tzg.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView32 = new TextView(context);
        this.r1 = textView32;
        textView32.setTextSize(1, 14.0f);
        j52.addView(textView32, tzg.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z022 = z98.z0(context, krdVar);
        z022.setOrientation(0);
        z022.setGravity(16);
        j52.addView(z022, tzg.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView42 = new TextView(context);
        kl4.u(16.0f, 2131749578, 1, textView42, null);
        qsd.X(textView42, i32, krdVar);
        TextView l2 = de9.l(z022, textView42, tzg.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.s1 = l2;
        l2.setTextSize(1, 16.0f);
        l2.setGravity(16);
        l2.setCompoundDrawablePadding(an.M(4.0f));
        qsd.X(l2, i42, krdVar);
        z022.addView(l2, tzg.t(-2, -1, 16, 0, 0, 14, 0));
        z022.setOnClickListener(new pk3(this, (byte) 29));
        TextView textView52 = new TextView(context);
        this.t1 = textView52;
        textView52.setTextSize(1, 14.0f);
        qsd.X(textView52, i52, krdVar);
        j52.addView(textView52, tzg.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        z71 g2 = ayb.g(24, krdVar, context, true);
        this.u1 = g2;
        g2.setOnClickListener(new View.OnClickListener() { // from class: k75
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6;
                o75 o75Var;
                int i7;
                o75 o75Var2 = o75.this;
                if (o75Var2.u1.h0) {
                    int i8 = i;
                    if (kq7.w1(i8).B2()) {
                        i5.b(i8);
                        return;
                    }
                    sgb u = sgb.u(i8, o75Var2.z1.a);
                    hl m2 = u.e ? hl.m(u.m()) : null;
                    il ilVar5 = il.a;
                    il ilVar6 = il.b;
                    if (m2 != null) {
                        long j6 = m2.b;
                        hl hlVar = o75Var2.z1;
                        if (j6 >= hlVar.b) {
                            String str = o75Var2.m1;
                            long j7 = o75Var2.n1;
                            String d = hlVar.d();
                            final boolean z3 = o75Var2.z1.a == ilVar6;
                            LinearLayout linearLayout = new LinearLayout(o75Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView62 = new TextView(o75Var2.getContext());
                            textView62.setText(qo6.M0(2131749580, null));
                            int i9 = ord.d5;
                            kl4.w(textView62, i9, o75Var2.K0, 1, 20.0f);
                            linearLayout.addView(textView62, tzg.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(o75Var2.getContext());
                            qsd.X(textView7, i9, o75Var2.K0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(an.X2(o75Var2.z1.a == ilVar5 ? qo6.a0(null, null, 2131749531, d, dm3.s(j7), str) : qo6.a0(null, null, 2131749530, d, dm3.s(j7), str)));
                            linearLayout.addView(textView7, tzg.t(-1, -2, 48, 24, 4, 24, 4));
                            wmd wmdVar = new wmd(o75Var2.getContext(), o75Var2.K0);
                            final long Q1 = kq7.w1(o75Var2.a).Q1(j7);
                            final hl h3 = hl.h(Q1, ilVar5);
                            wmdVar.g(qo6.M0(2131749552, null), wib.j1(z3, qo6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                            if (Q1 > 0) {
                                i6 = 0;
                                wmdVar.g(qo6.M0(2131749553, null), wib.j1(false, qo6.a0(null, null, 2131749588, h3.d()), 0.8f, null), null, null);
                            } else {
                                i6 = 0;
                            }
                            wmdVar.g(qo6.M0(2131749554, null), qo6.G(o75Var2.A1 / 3600, "GiftOfferHours", new Object[i6]), null, null);
                            linearLayout.addView(wmdVar, tzg.t(-1, -2, 48, 23, 16, 23, 4));
                            wpa.B(o75Var2.a);
                            final long D = wpa.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (Q1 == 0) {
                                spannableStringBuilder.append((CharSequence) wib.d1(qo6.a0(null, null, 2131749560, d), z3));
                                o75Var = o75Var2;
                                i7 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(qo6.V(null, null, 2131749559, wib.d1(qo6.a0(null, null, 2131749558, d), true), wib.b1(qo6.a0(null, null, 2131749558, h3.d()))));
                                o75Var = o75Var2;
                                i7 = 0;
                            } else {
                                o75Var = o75Var2;
                                String d2 = hl.j(o75Var2.z1.b + h3.b, ilVar5).d();
                                i7 = 0;
                                spannableStringBuilder.append((CharSequence) wib.b1(qo6.a0(null, null, 2131749560, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, o75Var.K0, o75Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final o75 o75Var3 = o75Var;
                            alertDialog$Builder.j(spannableStringBuilder, new ve() { // from class: m75
                                @Override // ve
                                public final void o(df dfVar, int i10) {
                                    long j8 = Q1;
                                    o75 o75Var4 = o75.this;
                                    if (j8 > 0) {
                                        int i11 = o75Var4.a;
                                        il ilVar7 = il.a;
                                        sgb u2 = sgb.u(i11, ilVar7);
                                        hl m3 = u2.e ? hl.m(u2.m()) : null;
                                        hl h4 = z3 ? hl.h(j8, ilVar7) : hl.j(o75Var4.z1.b + h3.b, ilVar7);
                                        if (m3 == null || m3.b < h4.b) {
                                            new lib(o75Var4.getContext(), o75Var4.K0, h4.a(), 14, null, null, o75Var4.n1).show();
                                            return;
                                        }
                                    }
                                    f31 h5 = dfVar.h(-1, true, true);
                                    h5.d();
                                    zed zedVar = new zed();
                                    zedVar.price = o75Var4.z1.q();
                                    zedVar.peer = kq7.w1(o75Var4.a).n1(o75Var4.n1);
                                    zedVar.duration = o75Var4.A1;
                                    zedVar.slug = o75Var4.l1.slug;
                                    zedVar.random_id = D;
                                    if (j8 > 0) {
                                        zedVar.flags |= 1;
                                        zedVar.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(o75Var4.a).sendRequestTyped(zedVar, new o((Object) o75Var4, (Object) h5, (Object) dfVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.Y0 = true;
                            dfVar.show();
                            return;
                        }
                    }
                    hl hlVar2 = o75Var2.z1;
                    il ilVar7 = hlVar2.a;
                    Context context2 = context;
                    krd krdVar2 = krdVar;
                    if (ilVar7 == ilVar5) {
                        new lib(context2, krdVar2, hlVar2.a(), 14, null, null, j).show();
                    } else if (ilVar7 == ilVar6) {
                        new hld(context2, krdVar2, hlVar2, null).show();
                    }
                }
            }
        });
        j52.addView(g2, tzg.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j52;
        ah0 ah0Var2 = new ah0(i, krdVar, context);
        this.k1 = ah0Var2;
        m6h.a(ah0Var2);
        ah0Var2.setOnClickListener(new l75(this, context, krdVar, (byte) 0));
        this.c.addView(ah0Var2, tzg.d(-2, -2.0f, 49, 0.0f, (an.m / an.p) + 8.0f, 0.0f, 0.0f));
        A0(hl.j(0L, ilVar32), false, true, false);
        B0(86400, false);
        editTextBoldCursor2.addTextChangedListener(new n75(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void A0(hl hlVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        hl hlVar2 = hlVar;
        il ilVar = il.a;
        il ilVar2 = il.b;
        hl hlVar3 = this.z1;
        int i = this.B1;
        this.B1 = 0;
        if (hlVar2 != null) {
            this.z1 = hlVar2;
        } else {
            hlVar2 = hl.j(0L, hlVar3.a);
            this.z1 = hlVar2;
            this.B1 |= 1;
        }
        long j = ((hl) ((sa7[]) this.y1.b)[hlVar2.a.ordinal()].c).b;
        hl hlVar4 = this.z1;
        if (j < hlVar4.b) {
            this.B1 |= 4;
        }
        if (!hlVar4.l() && ((hl) ((sa7[]) this.y1.b)[this.z1.a.ordinal()].b).b > this.z1.b) {
            this.B1 |= 2;
        }
        boolean z5 = z2 || hlVar3.a != this.z1.a;
        boolean z6 = z2 || hlVar3.b != this.z1.b;
        boolean z7 = z2 || i != this.B1;
        if (z5) {
            ImageView imageView = this.x1;
            g4a g4aVar = this.y1;
            TextView textView = this.t1;
            EditTextBoldCursor editTextBoldCursor = this.q1;
            bu5 bu5Var = this.o1;
            boolean z8 = false;
            if (bu5Var != null) {
                bu5Var.a(this.z1.a == ilVar ? 0 : 1, z3);
            }
            String s = dm3.s(this.n1);
            il ilVar3 = this.z1.a;
            if (ilVar3 == ilVar) {
                de9.q(null, null, 2131749577, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((hl) ((sa7[]) g4aVar.b)[this.z1.a.ordinal()].c).a()).length())});
            } else if (ilVar3 == ilVar2) {
                de9.q(null, null, 2131749576, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((hl) ((sa7[]) g4aVar.b)[this.z1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.w1;
            if (z3) {
                imageView2.animate().alpha(this.z1.a == ilVar ? 1.0f : 0.0f).scaleX(this.z1.a == ilVar ? 1.0f : 0.0f).scaleY(this.z1.a == ilVar ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.z1.a == ilVar2 ? 1.0f : 0.0f).scaleX(this.z1.a == ilVar2 ? 1.0f : 0.0f).scaleY(this.z1.a == ilVar2 ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.z1.a == ilVar ? 1.0f : 0.0f);
                imageView.setAlpha(this.z1.a == ilVar2 ? 1.0f : 0.0f);
            }
            ah0 ah0Var = this.k1;
            z4 = z8;
            if (ah0Var != null) {
                il ilVar4 = this.z1.a;
                z4 = z8;
                if (ah0Var.e != ilVar4) {
                    ah0Var.e = ilVar4;
                    ah0Var.b();
                    z4 = z8;
                }
            }
        } else {
            z4 = 0;
        }
        if (z5 || z7) {
            this.p1.setText(qo6.M0(this.z1.a == ilVar ? 2131749547 : 2131749539, null));
            g4a g4aVar2 = this.y1;
            String str = this.m1;
            TextView textView2 = this.r1;
            il ilVar5 = this.z1.a;
            int i2 = this.B1;
            if ((i2 & 4) != 0) {
                int i3 = ilVar5 == ilVar ? 2131749545 : 2131749537;
                String d = ((hl) ((sa7[]) g4aVar2.b)[ilVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                de9.q(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = ilVar5 == ilVar ? 2131749544 : 2131749536;
                String d2 = ((hl) ((sa7[]) g4aVar2.b)[ilVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                de9.q(null, null, i4, objArr2, textView2);
            } else {
                int i5 = ilVar5 == ilVar ? 2131749546 : 2131749538;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                de9.q(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.B1 & (-9)) != 0 ? true : z4;
            qsd.X(textView2, z9 ? ord.k7 : ord.s6, this.K0);
            qsd.X(this.q1, z9 ? ord.k7 : ord.A6, this.K0);
        }
        if (z5 || z6 || z7) {
            hl hlVar5 = this.z1;
            boolean z10 = hlVar5.a == ilVar2 ? true : z4;
            z71 z71Var = this.u1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? hlVar5.b() : qo6.E(hlVar5.a(), ',');
            z71Var.i(wib.B1(wib.h1(z10, qo6.a0(null, null, 2131749581, objArr4), z10 ? this.E1 : this.D1), z10), z3, true);
            z0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            il ilVar6 = this.z1.a;
            int i6 = this.a;
            double d3 = ilVar6 == ilVar2 ? kq7.w1(i6).r4.k.i : kq7.w1(i6).r4.J3.i * 1.0E-5d;
            vk0.h();
            sb.append(vk0.f("USD", 2, (long) (this.z1.c() * d3 * 100.0d), z4));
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
            String G = qo6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.s1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.i6, this.K0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        z0(z);
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        an.i3(new bp4(this, (byte) 25), 50L);
    }

    public final void z0(boolean z) {
        boolean z2 = this.B1 == 0 && this.z1.b > 0;
        z71 z71Var = this.u1;
        if (z71Var.h0 != z2) {
            z71Var.setEnabled(z2);
            z71Var.setClickable(z2);
            if (z) {
                g19.t(z71Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                z71Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}

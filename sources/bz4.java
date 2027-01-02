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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bz4 extends ny0 {
    public static final int[] F1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public int A1;
    public int B1;
    public final opa C1;
    public final jm2[] D1;
    public final jm2[] E1;
    public final ag0 k1;
    public final kxc l1;
    public final String m1;
    public final long n1;
    public final mj5 o1;
    public final TextView p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final TextView s1;
    public final TextView t1;
    public final e61 u1;
    public final xo v1;
    public final ImageView w1;
    public final ImageView x1;
    public final mm9 y1;
    public wk z1;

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
    public bz4(final int i, final long j, opa opaVar, kxc kxcVar, final ave aveVar, final Context context) {
        super(1, aveVar, context, true);
        boolean z;
        boolean z2;
        wk h;
        wk j2;
        xk xkVar;
        xk xkVar2;
        w8d b2;
        mm9 mm9Var = new mm9((byte) 4);
        xy6[] xy6VarArr = (xy6[]) mm9Var.b;
        this.y1 = mm9Var;
        this.D1 = new jm2[1];
        this.E1 = new jm2[1];
        this.a = i;
        this.n1 = j;
        this.l1 = kxcVar;
        StringBuilder sb = new StringBuilder();
        sb.append(kxcVar.title);
        sb.append(" #");
        this.m1 = tm6.n(kxcVar.num, ',', sb);
        this.C1 = opaVar;
        this.y = true;
        this.R0 = true;
        int i2 = eve.U6;
        q0(i2);
        G(i2);
        this.d0 = i2;
        nva v = nva.v(i, true);
        if (v.b) {
            a.t();
            if (!i21.a()) {
                a.q();
                ayc m = v.m();
                if (m.nanos == 0) {
                }
            }
            z = true;
            if (j > 0 && rd7.w1(i).c2(j) == null && (b2 = rd7.w1(i).b2(Long.valueOf(j))) != null) {
                rd7.w1(i).i3(b2, 0, false, null);
            }
            us usVar = rd7.w1(i).r4;
            long j3 = kxcVar.offer_min_stars;
            xk xkVar3 = xk.a;
            wk h2 = wk.h(j3, xkVar3);
            z2 = z;
            h = wk.h(Math.max(h2.a() << 1, usVar.p.f()), xkVar3);
            xk xkVar4 = xk.b;
            wk j4 = wk.j(Math.max(h2.e(xkVar4).o(2).b, usVar.q.f()), xkVar4);
            j2 = wk.j(Math.max(j4.b << 1, usVar.r.f()), xkVar4);
            xkVar = h2.a;
            if (xkVar == h.a) {
                xy6VarArr[xkVar.ordinal()] = new xy6(h2, h, (byte) 3);
            }
            xkVar2 = j4.a;
            if (xkVar2 == j2.a) {
                xy6VarArr[xkVar2.ordinal()] = new xy6(j4, j2, (byte) 3);
            }
            LinearLayout j5 = s98.j(context, 1);
            TextView textView = new TextView(context);
            textView.setText(md6.M0(2131749534, null));
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(pm.o());
            textView.setGravity(8388627);
            int i3 = eve.A6;
            fwe.X(textView, i3, aveVar);
            j5.addView(textView, f2i.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.q1 = editTextBoldCursor;
            if (z2) {
                this.o1 = null;
            } else {
                mj5 mj5Var = new mj5(context, aveVar);
                this.o1 = mj5Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(md6.M0(2131743728, null));
                arrayList.add(md6.M0(2131743727, null));
                mj5Var.b(arrayList, new vf1(this, (byte) 2));
                j5.addView(mj5Var, f2i.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
            }
            LinearLayout z0 = ax7.z0(context, aveVar);
            j5.addView(z0, f2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(context);
            this.p1 = textView2;
            sr2.s(textView2, 1, 15.0f);
            fwe.X(textView2, eve.F6, aveVar);
            z0.addView(textView2, f2i.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            z0.addView(frameLayout, f2i.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
            ImageView imageView = new ImageView(context);
            this.w1 = imageView;
            imageView.setImageResource(R.drawable.star_small_inner);
            frameLayout.addView(imageView, f2i.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.x1 = imageView2;
            imageView2.setImageResource(R.drawable.mini_gram_72);
            frameLayout.addView(imageView2, f2i.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
            editTextBoldCursor.setCursorSize(pm.M(22.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setImeOptions(268435462);
            editTextBoldCursor.setTextSize(1, 20.0f);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setBackground(null);
            editTextBoldCursor.setPadding(0, 0, 0, 0);
            int i4 = eve.i6;
            editTextBoldCursor.setCursorColor(eve.u0(i4, aveVar));
            editTextBoldCursor.setHintText("0");
            editTextBoldCursor.setHintColor(eve.u0(eve.B6, aveVar));
            fwe.X(editTextBoldCursor, i3, aveVar);
            frameLayout.addView(editTextBoldCursor, f2i.d(-1, -1.0f, jq7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
            xo xoVar = new xo(context, false, false, false);
            this.v1 = xoVar;
            int i5 = eve.s6;
            fwe.U(xoVar, i5, aveVar);
            xoVar.setTextSize(pm.M(17.0f));
            xoVar.setGravity(5);
            frameLayout.addView(xoVar, f2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r1 = textView3;
            textView3.setTextSize(1, 14.0f);
            j5.addView(textView3, f2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            LinearLayout z02 = ax7.z0(context, aveVar);
            z02.setOrientation(0);
            z02.setGravity(16);
            j5.addView(z02, f2i.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
            TextView textView4 = new TextView(context);
            vd4.v(16.0f, 2131749578, 1, textView4, null);
            fwe.X(textView4, i3, aveVar);
            TextView i6 = dja.i(z02, textView4, f2i.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
            this.s1 = i6;
            i6.setTextSize(1, 16.0f);
            i6.setGravity(16);
            i6.setCompoundDrawablePadding(pm.M(4.0f));
            fwe.X(i6, i4, aveVar);
            z02.addView(i6, f2i.t(-2, -1, 16, 0, 0, 14, 0));
            z02.setOnClickListener(new af3(this, (byte) 29));
            TextView textView5 = new TextView(context);
            this.t1 = textView5;
            textView5.setTextSize(1, 14.0f);
            fwe.X(textView5, i5, aveVar);
            j5.addView(textView5, f2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
            e61 g = dja.g(24, aveVar, context, true);
            this.u1 = g;
            g.setOnClickListener(new View.OnClickListener() { // from class: yy4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i7;
                    bz4 bz4Var;
                    int i8;
                    bz4 bz4Var2 = bz4.this;
                    if (bz4Var2.u1.h0) {
                        int i9 = i;
                        if (rd7.w1(i9).B2()) {
                            kzg.b(i9);
                            return;
                        }
                        nva u = nva.u(i9, bz4Var2.z1.a);
                        wk m2 = u.e ? wk.m(u.m()) : null;
                        xk xkVar5 = xk.a;
                        xk xkVar6 = xk.b;
                        if (m2 != null) {
                            long j6 = m2.b;
                            wk wkVar = bz4Var2.z1;
                            if (j6 >= wkVar.b) {
                                String str = bz4Var2.m1;
                                long j7 = bz4Var2.n1;
                                String d = wkVar.d();
                                final boolean z3 = bz4Var2.z1.a == xkVar6;
                                LinearLayout linearLayout = new LinearLayout(bz4Var2.getContext());
                                linearLayout.setOrientation(1);
                                TextView textView6 = new TextView(bz4Var2.getContext());
                                textView6.setText(md6.M0(2131749580, null));
                                int i10 = eve.d5;
                                vd4.x(textView6, i10, bz4Var2.K0, 1, 20.0f);
                                linearLayout.addView(textView6, f2i.t(-1, -2, 48, 24, 4, 24, 14));
                                TextView textView7 = new TextView(bz4Var2.getContext());
                                fwe.X(textView7, i10, bz4Var2.K0);
                                textView7.setTextSize(1, 16.0f);
                                textView7.setText(pm.X2(bz4Var2.z1.a == xkVar5 ? md6.a0(null, null, 2131749531, d, pth.s(j7), str) : md6.a0(null, null, 2131749530, d, pth.s(j7), str)));
                                linearLayout.addView(textView7, f2i.t(-1, -2, 48, 24, 4, 24, 4));
                                rqe rqeVar = new rqe(bz4Var2.getContext(), bz4Var2.K0);
                                final long Q1 = rd7.w1(bz4Var2.a).Q1(j7);
                                final wk h3 = wk.h(Q1, xkVar5);
                                rqeVar.g(md6.M0(2131749552, null), oxa.j1(z3, md6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                                if (Q1 > 0) {
                                    i7 = 0;
                                    rqeVar.g(md6.M0(2131749553, null), oxa.j1(false, md6.a0(null, null, 2131749588, h3.d()), 0.8f, null), null, null);
                                } else {
                                    i7 = 0;
                                }
                                rqeVar.g(md6.M0(2131749554, null), md6.G(bz4Var2.A1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                                linearLayout.addView(rqeVar, f2i.t(-1, -2, 48, 23, 16, 23, 4));
                                u6a.B(bz4Var2.a);
                                final long D = u6a.D();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                if (Q1 == 0) {
                                    spannableStringBuilder.append((CharSequence) oxa.e1(md6.a0(null, null, 2131749560, d), z3));
                                    bz4Var = bz4Var2;
                                    i8 = 0;
                                } else if (z3) {
                                    spannableStringBuilder.append(md6.V(null, null, 2131749559, oxa.e1(md6.a0(null, null, 2131749558, d), true), oxa.c1(md6.a0(null, null, 2131749558, h3.d()))));
                                    bz4Var = bz4Var2;
                                    i8 = 0;
                                } else {
                                    bz4Var = bz4Var2;
                                    String d2 = wk.j(bz4Var2.z1.b + h3.b, xkVar5).d();
                                    i8 = 0;
                                    spannableStringBuilder.append((CharSequence) oxa.c1(md6.a0(null, null, 2131749560, d2)));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, bz4Var.K0, bz4Var.getContext());
                                alertDialog$Builder.n(linearLayout);
                                final bz4 bz4Var3 = bz4Var;
                                alertDialog$Builder.j(spannableStringBuilder, new te() { // from class: az4
                                    @Override // te
                                    public final void r(bf bfVar, int i11) {
                                        long j8 = Q1;
                                        bz4 bz4Var4 = bz4.this;
                                        if (j8 > 0) {
                                            int i12 = bz4Var4.a;
                                            xk xkVar7 = xk.a;
                                            nva u2 = nva.u(i12, xkVar7);
                                            wk m3 = u2.e ? wk.m(u2.m()) : null;
                                            wk h4 = z3 ? wk.h(j8, xkVar7) : wk.j(bz4Var4.z1.b + h3.b, xkVar7);
                                            if (m3 == null || m3.b < h4.b) {
                                                new dxa(bz4Var4.getContext(), bz4Var4.K0, h4.a(), 14, null, null, bz4Var4.n1).show();
                                                return;
                                            }
                                        }
                                        o11 h5 = bfVar.h(-1, true, true);
                                        h5.d();
                                        dje djeVar = new dje();
                                        djeVar.price = bz4Var4.z1.q();
                                        djeVar.peer = rd7.w1(bz4Var4.a).n1(bz4Var4.n1);
                                        djeVar.duration = bz4Var4.A1;
                                        djeVar.slug = bz4Var4.l1.slug;
                                        djeVar.random_id = D;
                                        if (j8 > 0) {
                                            djeVar.flags |= 1;
                                            djeVar.allow_paid_stars = j8;
                                        }
                                        ConnectionsManager.getInstance(bz4Var4.a).sendRequestTyped(djeVar, new p(bz4Var4, h5, bfVar, (byte) 11));
                                    }
                                });
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.Y0 = true;
                                bfVar.show();
                                return;
                            }
                        }
                        wk wkVar2 = bz4Var2.z1;
                        xk xkVar7 = wkVar2.a;
                        Context context2 = context;
                        ave aveVar2 = aveVar;
                        if (xkVar7 == xkVar5) {
                            new dxa(context2, aveVar2, wkVar2.a(), 14, null, null, j).show();
                        } else if (xkVar7 == xkVar6) {
                            new dpe(context2, aveVar2, wkVar2, null).show();
                        }
                    }
                }
            });
            j5.addView(g, f2i.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
            this.Q = j5;
            ag0 ag0Var = new ag0(i, aveVar, context);
            this.k1 = ag0Var;
            bai.a(ag0Var);
            ag0Var.setOnClickListener(new zy4(this, context, aveVar, (byte) 0));
            this.c.addView(ag0Var, f2i.d(-2, -2.0f, 49, 0.0f, (pm.m / pm.p) + 8.0f, 0.0f, 0.0f));
            A0(wk.j(0L, xkVar3), false, true, false);
            B0(86400, false);
            editTextBoldCursor.addTextChangedListener(new jx4(this, (byte) 2));
        }
        z = false;
        if (j > 0) {
            rd7.w1(i).i3(b2, 0, false, null);
        }
        us usVar2 = rd7.w1(i).r4;
        long j32 = kxcVar.offer_min_stars;
        xk xkVar32 = xk.a;
        wk h22 = wk.h(j32, xkVar32);
        z2 = z;
        h = wk.h(Math.max(h22.a() << 1, usVar2.p.f()), xkVar32);
        xk xkVar42 = xk.b;
        wk j42 = wk.j(Math.max(h22.e(xkVar42).o(2).b, usVar2.q.f()), xkVar42);
        j2 = wk.j(Math.max(j42.b << 1, usVar2.r.f()), xkVar42);
        xkVar = h22.a;
        if (xkVar == h.a) {
        }
        xkVar2 = j42.a;
        if (xkVar2 == j2.a) {
        }
        LinearLayout j52 = s98.j(context, 1);
        TextView textView6 = new TextView(context);
        textView6.setText(md6.M0(2131749534, null));
        textView6.setTextSize(1, 20.0f);
        textView6.setTypeface(pm.o());
        textView6.setGravity(8388627);
        int i32 = eve.A6;
        fwe.X(textView6, i32, aveVar);
        j52.addView(textView6, f2i.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.q1 = editTextBoldCursor2;
        if (z2) {
        }
        LinearLayout z03 = ax7.z0(context, aveVar);
        j52.addView(z03, f2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView22 = new TextView(context);
        this.p1 = textView22;
        sr2.s(textView22, 1, 15.0f);
        fwe.X(textView22, eve.F6, aveVar);
        z03.addView(textView22, f2i.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        z03.addView(frameLayout2, f2i.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView3 = new ImageView(context);
        this.w1 = imageView3;
        imageView3.setImageResource(R.drawable.star_small_inner);
        frameLayout2.addView(imageView3, f2i.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView22 = new ImageView(context);
        this.x1 = imageView22;
        imageView22.setImageResource(R.drawable.mini_gram_72);
        frameLayout2.addView(imageView22, f2i.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor2.setCursorSize(pm.M(22.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 20.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setSingleLine(true);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(0, 0, 0, 0);
        int i42 = eve.i6;
        editTextBoldCursor2.setCursorColor(eve.u0(i42, aveVar));
        editTextBoldCursor2.setHintText("0");
        editTextBoldCursor2.setHintColor(eve.u0(eve.B6, aveVar));
        fwe.X(editTextBoldCursor2, i32, aveVar);
        frameLayout2.addView(editTextBoldCursor2, f2i.d(-1, -1.0f, jq7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        xo xoVar2 = new xo(context, false, false, false);
        this.v1 = xoVar2;
        int i52 = eve.s6;
        fwe.U(xoVar2, i52, aveVar);
        xoVar2.setTextSize(pm.M(17.0f));
        xoVar2.setGravity(5);
        frameLayout2.addView(xoVar2, f2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView32 = new TextView(context);
        this.r1 = textView32;
        textView32.setTextSize(1, 14.0f);
        j52.addView(textView32, f2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z022 = ax7.z0(context, aveVar);
        z022.setOrientation(0);
        z022.setGravity(16);
        j52.addView(z022, f2i.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView42 = new TextView(context);
        vd4.v(16.0f, 2131749578, 1, textView42, null);
        fwe.X(textView42, i32, aveVar);
        TextView i62 = dja.i(z022, textView42, f2i.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.s1 = i62;
        i62.setTextSize(1, 16.0f);
        i62.setGravity(16);
        i62.setCompoundDrawablePadding(pm.M(4.0f));
        fwe.X(i62, i42, aveVar);
        z022.addView(i62, f2i.t(-2, -1, 16, 0, 0, 14, 0));
        z022.setOnClickListener(new af3(this, (byte) 29));
        TextView textView52 = new TextView(context);
        this.t1 = textView52;
        textView52.setTextSize(1, 14.0f);
        fwe.X(textView52, i52, aveVar);
        j52.addView(textView52, f2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        e61 g2 = dja.g(24, aveVar, context, true);
        this.u1 = g2;
        g2.setOnClickListener(new View.OnClickListener() { // from class: yy4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7;
                bz4 bz4Var;
                int i8;
                bz4 bz4Var2 = bz4.this;
                if (bz4Var2.u1.h0) {
                    int i9 = i;
                    if (rd7.w1(i9).B2()) {
                        kzg.b(i9);
                        return;
                    }
                    nva u = nva.u(i9, bz4Var2.z1.a);
                    wk m2 = u.e ? wk.m(u.m()) : null;
                    xk xkVar5 = xk.a;
                    xk xkVar6 = xk.b;
                    if (m2 != null) {
                        long j6 = m2.b;
                        wk wkVar = bz4Var2.z1;
                        if (j6 >= wkVar.b) {
                            String str = bz4Var2.m1;
                            long j7 = bz4Var2.n1;
                            String d = wkVar.d();
                            final boolean z3 = bz4Var2.z1.a == xkVar6;
                            LinearLayout linearLayout = new LinearLayout(bz4Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView62 = new TextView(bz4Var2.getContext());
                            textView62.setText(md6.M0(2131749580, null));
                            int i10 = eve.d5;
                            vd4.x(textView62, i10, bz4Var2.K0, 1, 20.0f);
                            linearLayout.addView(textView62, f2i.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(bz4Var2.getContext());
                            fwe.X(textView7, i10, bz4Var2.K0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(pm.X2(bz4Var2.z1.a == xkVar5 ? md6.a0(null, null, 2131749531, d, pth.s(j7), str) : md6.a0(null, null, 2131749530, d, pth.s(j7), str)));
                            linearLayout.addView(textView7, f2i.t(-1, -2, 48, 24, 4, 24, 4));
                            rqe rqeVar = new rqe(bz4Var2.getContext(), bz4Var2.K0);
                            final long Q1 = rd7.w1(bz4Var2.a).Q1(j7);
                            final wk h3 = wk.h(Q1, xkVar5);
                            rqeVar.g(md6.M0(2131749552, null), oxa.j1(z3, md6.a0(null, null, 2131749588, d), 0.8f, null), null, null);
                            if (Q1 > 0) {
                                i7 = 0;
                                rqeVar.g(md6.M0(2131749553, null), oxa.j1(false, md6.a0(null, null, 2131749588, h3.d()), 0.8f, null), null, null);
                            } else {
                                i7 = 0;
                            }
                            rqeVar.g(md6.M0(2131749554, null), md6.G(bz4Var2.A1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                            linearLayout.addView(rqeVar, f2i.t(-1, -2, 48, 23, 16, 23, 4));
                            u6a.B(bz4Var2.a);
                            final long D = u6a.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (Q1 == 0) {
                                spannableStringBuilder.append((CharSequence) oxa.e1(md6.a0(null, null, 2131749560, d), z3));
                                bz4Var = bz4Var2;
                                i8 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(md6.V(null, null, 2131749559, oxa.e1(md6.a0(null, null, 2131749558, d), true), oxa.c1(md6.a0(null, null, 2131749558, h3.d()))));
                                bz4Var = bz4Var2;
                                i8 = 0;
                            } else {
                                bz4Var = bz4Var2;
                                String d2 = wk.j(bz4Var2.z1.b + h3.b, xkVar5).d();
                                i8 = 0;
                                spannableStringBuilder.append((CharSequence) oxa.c1(md6.a0(null, null, 2131749560, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, bz4Var.K0, bz4Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final bz4 bz4Var3 = bz4Var;
                            alertDialog$Builder.j(spannableStringBuilder, new te() { // from class: az4
                                @Override // te
                                public final void r(bf bfVar, int i11) {
                                    long j8 = Q1;
                                    bz4 bz4Var4 = bz4.this;
                                    if (j8 > 0) {
                                        int i12 = bz4Var4.a;
                                        xk xkVar7 = xk.a;
                                        nva u2 = nva.u(i12, xkVar7);
                                        wk m3 = u2.e ? wk.m(u2.m()) : null;
                                        wk h4 = z3 ? wk.h(j8, xkVar7) : wk.j(bz4Var4.z1.b + h3.b, xkVar7);
                                        if (m3 == null || m3.b < h4.b) {
                                            new dxa(bz4Var4.getContext(), bz4Var4.K0, h4.a(), 14, null, null, bz4Var4.n1).show();
                                            return;
                                        }
                                    }
                                    o11 h5 = bfVar.h(-1, true, true);
                                    h5.d();
                                    dje djeVar = new dje();
                                    djeVar.price = bz4Var4.z1.q();
                                    djeVar.peer = rd7.w1(bz4Var4.a).n1(bz4Var4.n1);
                                    djeVar.duration = bz4Var4.A1;
                                    djeVar.slug = bz4Var4.l1.slug;
                                    djeVar.random_id = D;
                                    if (j8 > 0) {
                                        djeVar.flags |= 1;
                                        djeVar.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(bz4Var4.a).sendRequestTyped(djeVar, new p(bz4Var4, h5, bfVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(md6.M0(2131752532, null), null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.Y0 = true;
                            bfVar.show();
                            return;
                        }
                    }
                    wk wkVar2 = bz4Var2.z1;
                    xk xkVar7 = wkVar2.a;
                    Context context2 = context;
                    ave aveVar2 = aveVar;
                    if (xkVar7 == xkVar5) {
                        new dxa(context2, aveVar2, wkVar2.a(), 14, null, null, j).show();
                    } else if (xkVar7 == xkVar6) {
                        new dpe(context2, aveVar2, wkVar2, null).show();
                    }
                }
            }
        });
        j52.addView(g2, f2i.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j52;
        ag0 ag0Var2 = new ag0(i, aveVar, context);
        this.k1 = ag0Var2;
        bai.a(ag0Var2);
        ag0Var2.setOnClickListener(new zy4(this, context, aveVar, (byte) 0));
        this.c.addView(ag0Var2, f2i.d(-2, -2.0f, 49, 0.0f, (pm.m / pm.p) + 8.0f, 0.0f, 0.0f));
        A0(wk.j(0L, xkVar32), false, true, false);
        B0(86400, false);
        editTextBoldCursor2.addTextChangedListener(new jx4(this, (byte) 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void A0(wk wkVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        wk wkVar2 = wkVar;
        xk xkVar = xk.a;
        xk xkVar2 = xk.b;
        wk wkVar3 = this.z1;
        int i = this.B1;
        this.B1 = 0;
        if (wkVar2 != null) {
            this.z1 = wkVar2;
        } else {
            wkVar2 = wk.j(0L, wkVar3.a);
            this.z1 = wkVar2;
            this.B1 |= 1;
        }
        long j = ((wk) ((xy6[]) this.y1.b)[wkVar2.a.ordinal()].c).b;
        wk wkVar4 = this.z1;
        if (j < wkVar4.b) {
            this.B1 |= 4;
        }
        if (!wkVar4.l() && ((wk) ((xy6[]) this.y1.b)[this.z1.a.ordinal()].b).b > this.z1.b) {
            this.B1 |= 2;
        }
        boolean z5 = z2 || wkVar3.a != this.z1.a;
        boolean z6 = z2 || wkVar3.b != this.z1.b;
        boolean z7 = z2 || i != this.B1;
        if (z5) {
            ImageView imageView = this.x1;
            mm9 mm9Var = this.y1;
            TextView textView = this.t1;
            EditTextBoldCursor editTextBoldCursor = this.q1;
            mj5 mj5Var = this.o1;
            boolean z8 = false;
            if (mj5Var != null) {
                mj5Var.a(this.z1.a == xkVar ? 0 : 1, z3);
            }
            String s = pth.s(this.n1);
            xk xkVar3 = this.z1.a;
            if (xkVar3 == xkVar) {
                s98.p(null, null, 2131749577, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((wk) ((xy6[]) mm9Var.b)[this.z1.a.ordinal()].c).a()).length())});
            } else if (xkVar3 == xkVar2) {
                s98.p(null, null, 2131749576, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((wk) ((xy6[]) mm9Var.b)[this.z1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.w1;
            if (z3) {
                imageView2.animate().alpha(this.z1.a == xkVar ? 1.0f : 0.0f).scaleX(this.z1.a == xkVar ? 1.0f : 0.0f).scaleY(this.z1.a == xkVar ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.z1.a == xkVar2 ? 1.0f : 0.0f).scaleX(this.z1.a == xkVar2 ? 1.0f : 0.0f).scaleY(this.z1.a == xkVar2 ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.z1.a == xkVar ? 1.0f : 0.0f);
                imageView.setAlpha(this.z1.a == xkVar2 ? 1.0f : 0.0f);
            }
            ag0 ag0Var = this.k1;
            z4 = z8;
            if (ag0Var != null) {
                xk xkVar4 = this.z1.a;
                z4 = z8;
                if (ag0Var.e != xkVar4) {
                    ag0Var.e = xkVar4;
                    ag0Var.b();
                    z4 = z8;
                }
            }
        } else {
            z4 = 0;
        }
        if (z5 || z7) {
            this.p1.setText(md6.M0(this.z1.a == xkVar ? 2131749547 : 2131749539, null));
            mm9 mm9Var2 = this.y1;
            String str = this.m1;
            TextView textView2 = this.r1;
            xk xkVar5 = this.z1.a;
            int i2 = this.B1;
            if ((i2 & 4) != 0) {
                int i3 = xkVar5 == xkVar ? 2131749545 : 2131749537;
                String d = ((wk) ((xy6[]) mm9Var2.b)[xkVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                s98.p(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = xkVar5 == xkVar ? 2131749544 : 2131749536;
                String d2 = ((wk) ((xy6[]) mm9Var2.b)[xkVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                s98.p(null, null, i4, objArr2, textView2);
            } else {
                int i5 = xkVar5 == xkVar ? 2131749546 : 2131749538;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                s98.p(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.B1 & (-9)) != 0 ? true : z4;
            fwe.X(textView2, z9 ? eve.k7 : eve.s6, this.K0);
            fwe.X(this.q1, z9 ? eve.k7 : eve.A6, this.K0);
        }
        if (z5 || z6 || z7) {
            wk wkVar5 = this.z1;
            boolean z10 = wkVar5.a == xkVar2 ? true : z4;
            e61 e61Var = this.u1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? wkVar5.b() : md6.E(wkVar5.a(), ',');
            e61Var.i(oxa.B1(oxa.h1(z10, md6.a0(null, null, 2131749581, objArr4), z10 ? this.E1 : this.D1), z10), z3, true);
            z0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            xk xkVar6 = this.z1.a;
            int i6 = this.a;
            double d3 = xkVar6 == xkVar2 ? rd7.w1(i6).r4.k.i : rd7.w1(i6).r4.K3.i * 1.0E-5d;
            vj0.h();
            sb.append(vj0.f((long) (this.z1.c() * d3 * 100.0d), "USD", 2, z4));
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
            String G = md6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.s1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.i6, this.K0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        z0(z);
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        pm.i3(new sh4(this, (byte) 23), 50L);
    }

    public final void z0(boolean z) {
        boolean z2 = this.B1 == 0 && this.z1.b > 0;
        e61 e61Var = this.u1;
        if (e61Var.h0 != z2) {
            e61Var.setEnabled(z2);
            e61Var.setClickable(z2);
            if (z) {
                qm8.t(e61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                e61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}

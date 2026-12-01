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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dz4 extends yx0 {
    public static final int[] C1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final zn2[] A1;
    public final zn2[] B1;
    public final se0 h1;
    public final TL_stars.TL_starGiftUnique i1;
    public final String j1;
    public final long k1;
    public final al5 l1;
    public final TextView m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final TextView q1;
    public final o51 r1;
    public final hn s1;
    public final ImageView t1;
    public final ImageView u1;
    public final tr9 v1;
    public nj w1;
    public int x1;
    public int y1;
    public final hwa z1;

    public dz4(final int i, final long j, hwa hwaVar, final ysb ysbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, ysbVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        tr9 tr9Var = new tr9((byte) 4);
        ni2[] ni2VarArr = (ni2[]) tr9Var.b;
        this.v1 = tr9Var;
        this.A1 = new zn2[1];
        this.B1 = new zn2[1];
        this.a = i;
        this.k1 = j;
        this.i1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.j1 = sw6.m(tL_starGiftUnique.num, ',', sb);
        this.z1 = hwaVar;
        this.y = true;
        this.O0 = true;
        int i2 = ctb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        i2b v = i2b.v(i, true);
        if (v.b) {
            a.t();
            if (r11.a()) {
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
        if (j > j2 && fg7.s1(i).Y1(j) == null && (X1 = fg7.s1(i).X1(Long.valueOf(j))) != null) {
            fg7.s1(i).f3(X1, 0, false, null);
        }
        fr frVar = fg7.s1(i).l4;
        long j3 = tL_starGiftUnique.offer_min_stars;
        oj ojVar = oj.a;
        nj h = nj.h(j3, ojVar);
        boolean z2 = z;
        nj h2 = nj.h(Math.max(h.a() << 1, frVar.p.f()), ojVar);
        oj ojVar2 = oj.b;
        nj j4 = nj.j(Math.max(h.e(ojVar2).o(2).b, frVar.q.f()), ojVar2);
        nj j5 = nj.j(Math.max(j4.b << 1, frVar.r.f()), ojVar2);
        oj ojVar3 = h.a;
        if (ojVar3 != h2.a) {
            b = 4;
        } else {
            b = 4;
            ni2VarArr[ojVar3.ordinal()] = new ni2(h, h2, b);
        }
        oj ojVar4 = j4.a;
        if (ojVar4 == j5.a) {
            ni2VarArr[ojVar4.ordinal()] = new ni2(j4, j5, b);
        }
        LinearLayout i3 = mm9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(8388627);
        int i4 = ctb.G6;
        aub.X(textView, i4, ysbVar);
        i3.addView(textView, uxe.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        if (z2) {
            al5 al5Var = new al5(context, ysbVar);
            this.l1 = al5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ve6.M0(2131744022, null));
            arrayList.add(ve6.M0(2131744021, null));
            al5Var.b(arrayList, new nf1(this, (byte) 2));
            i3.addView(al5Var, uxe.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.l1 = null;
        }
        LinearLayout y0 = vx7.y0(context, ysbVar);
        i3.addView(y0, uxe.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        et2.s(textView2, 1, 15.0f);
        aub.X(textView2, ctb.L6, ysbVar);
        y0.addView(textView2, uxe.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, uxe.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.t1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        frameLayout.addView(imageView, uxe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.u1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView2, uxe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(gl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i5 = ctb.o6;
        editTextBoldCursor.setCursorColor(ctb.v0(i5, ysbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(ctb.v0(ctb.H6, ysbVar));
        aub.X(editTextBoldCursor, i4, ysbVar);
        frameLayout.addView(editTextBoldCursor, uxe.d(-1, -1.0f, nr7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        hn hnVar = new hn(context, false, false, false);
        this.s1 = hnVar;
        int i6 = ctb.y6;
        aub.U(hnVar, i6, ysbVar);
        hnVar.setTextSize(gl.M(17.0f));
        hnVar.setGravity(5);
        frameLayout.addView(hnVar, uxe.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 14.0f);
        i3.addView(textView3, uxe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = vx7.y0(context, ysbVar);
        y02.setOrientation(0);
        y02.setGravity(16);
        i3.addView(y02, uxe.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        of4.v(16.0f, 2131749667, 1, textView4, null);
        aub.X(textView4, i4, ysbVar);
        TextView m2 = yo8.m(y02, textView4, uxe.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.p1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(gl.M(4.0f));
        aub.X(m2, i5, ysbVar);
        y02.addView(m2, uxe.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new ri3(this, (byte) 24));
        TextView textView5 = new TextView(context);
        this.q1 = textView5;
        textView5.setTextSize(1, 14.0f);
        aub.X(textView5, i6, ysbVar);
        i3.addView(textView5, uxe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        o51 i7 = nsb.i(24, ysbVar, context, true);
        this.r1 = i7;
        i7.setOnClickListener(new View.OnClickListener() { // from class: zy4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8;
                dz4 dz4Var;
                int i9;
                dz4 dz4Var2 = dz4.this;
                if (dz4Var2.r1.e0) {
                    int i10 = i;
                    if (fg7.s1(i10).x2()) {
                        i5.b(i10);
                        return;
                    }
                    i2b u = i2b.u(i10, dz4Var2.w1.a);
                    nj m3 = u.e ? nj.m(u.m()) : null;
                    oj ojVar5 = oj.a;
                    oj ojVar6 = oj.b;
                    if (m3 != null) {
                        long j6 = m3.b;
                        nj njVar = dz4Var2.w1;
                        if (j6 >= njVar.b) {
                            String str = dz4Var2.j1;
                            long j7 = dz4Var2.k1;
                            String d = njVar.d();
                            final boolean z3 = dz4Var2.w1.a == ojVar6;
                            LinearLayout linearLayout = new LinearLayout(dz4Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(dz4Var2.getContext());
                            textView6.setText(ve6.M0(2131749669, null));
                            int i11 = ctb.j5;
                            of4.x(textView6, i11, dz4Var2.H0, 1, 20.0f);
                            linearLayout.addView(textView6, uxe.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(dz4Var2.getContext());
                            aub.X(textView7, i11, dz4Var2.H0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(gl.T2(dz4Var2.w1.a == ojVar5 ? ve6.a0(null, null, 2131749620, d, bh3.s(j7), str) : ve6.a0(null, null, 2131749619, d, bh3.s(j7), str)));
                            linearLayout.addView(textView7, uxe.t(-1, -2, 48, 24, 4, 24, 4));
                            kob kobVar = new kob(dz4Var2.getContext(), dz4Var2.H0);
                            final long M1 = fg7.s1(dz4Var2.a).M1(j7);
                            final nj h3 = nj.h(M1, ojVar5);
                            kobVar.g(ve6.M0(2131749641, null), l4b.a1(z3, ve6.a0(null, null, 2131749677, d), 0.8f, null), null, null);
                            if (M1 > 0) {
                                i8 = 0;
                                kobVar.g(ve6.M0(2131749642, null), l4b.a1(false, ve6.a0(null, null, 2131749677, h3.d()), 0.8f, null), null, null);
                            } else {
                                i8 = 0;
                            }
                            kobVar.g(ve6.M0(2131749643, null), ve6.G(dz4Var2.x1 / 3600, "GiftOfferHours", new Object[i8]), null, null);
                            linearLayout.addView(kobVar, uxe.t(-1, -2, 48, 23, 16, 23, 4));
                            nca.B(dz4Var2.a);
                            final long D = nca.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (M1 == 0) {
                                spannableStringBuilder.append((CharSequence) l4b.U0(ve6.a0(null, null, 2131749649, d), z3));
                                dz4Var = dz4Var2;
                                i9 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(ve6.V(null, null, 2131749648, l4b.U0(ve6.a0(null, null, 2131749647, d), true), l4b.S0(ve6.a0(null, null, 2131749647, h3.d()))));
                                dz4Var = dz4Var2;
                                i9 = 0;
                            } else {
                                dz4Var = dz4Var2;
                                String d2 = nj.j(dz4Var2.w1.b + h3.b, ojVar5).d();
                                i9 = 0;
                                spannableStringBuilder.append((CharSequence) l4b.S0(ve6.a0(null, null, 2131749649, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i9, dz4Var.H0, dz4Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final dz4 dz4Var3 = dz4Var;
                            alertDialog$Builder.j(spannableStringBuilder, new ed() { // from class: bz4
                                @Override // ed
                                public final void r(hd hdVar, int i12) {
                                    long j8 = M1;
                                    dz4 dz4Var4 = dz4.this;
                                    if (j8 > 0) {
                                        int i13 = dz4Var4.a;
                                        oj ojVar7 = oj.a;
                                        i2b u2 = i2b.u(i13, ojVar7);
                                        nj m4 = u2.e ? nj.m(u2.m()) : null;
                                        nj h4 = z3 ? nj.h(j8, ojVar7) : nj.j(dz4Var4.w1.b + h3.b, ojVar7);
                                        if (m4 == null || m4.b < h4.b) {
                                            new b4b(dz4Var4.getContext(), dz4Var4.H0, h4.a(), 14, null, null, dz4Var4.k1).show();
                                            return;
                                        }
                                    }
                                    x01 g = hdVar.g(-1, true, true);
                                    g.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = dz4Var4.w1.q();
                                    tL_sendStarGiftOffer.peer = fg7.s1(dz4Var4.a).j1(dz4Var4.k1);
                                    tL_sendStarGiftOffer.duration = dz4Var4.x1;
                                    tL_sendStarGiftOffer.slug = dz4Var4.i1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (j8 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(dz4Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p((Object) dz4Var4, (Object) g, (Object) hdVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.Y0 = true;
                            hdVar.show();
                            return;
                        }
                    }
                    nj njVar2 = dz4Var2.w1;
                    oj ojVar7 = njVar2.a;
                    Context context2 = context;
                    ysb ysbVar2 = ysbVar;
                    if (ojVar7 == ojVar5) {
                        new b4b(context2, ysbVar2, njVar2.a(), 14, null, null, j).show();
                    } else if (ojVar7 == ojVar6) {
                        new umb(context2, ysbVar2, njVar2, null).show();
                    }
                }
            }
        });
        i3.addView(i7, uxe.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        se0 se0Var = new se0(i, ysbVar, context);
        this.h1 = se0Var;
        f4f.a(se0Var);
        se0Var.setOnClickListener(new az4(this, context, ysbVar, (byte) 0));
        this.c.addView(se0Var, uxe.d(-2, -2.0f, 49, 0.0f, (gl.m / gl.p) + 8.0f, 0.0f, 0.0f));
        z0(nj.j(0L, ojVar), false, true, false);
        A0(86400, false);
        editTextBoldCursor.addTextChangedListener(new cz4(this));
    }

    public final void A0(int i, boolean z) {
        if (this.x1 != i) {
            this.x1 = i;
            String G = ve6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.p1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(ctb.v0(ctb.o6, this.H0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        super.show();
        gl.e3(new ql4(this, (byte) 16), 50L);
    }

    public final void y0(boolean z) {
        boolean z2 = this.y1 == 0 && this.w1.b > 0;
        o51 o51Var = this.r1;
        if (o51Var.e0 != z2) {
            o51Var.setEnabled(z2);
            o51Var.setClickable(z2);
            if (z) {
                yo8.s(o51Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                o51Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void z0(nj njVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        nj njVar2 = njVar;
        oj ojVar = oj.a;
        oj ojVar2 = oj.b;
        nj njVar3 = this.w1;
        int i = this.y1;
        this.y1 = 0;
        if (njVar2 != null) {
            this.w1 = njVar2;
        } else {
            njVar2 = nj.j(0L, njVar3.a);
            this.w1 = njVar2;
            this.y1 |= 1;
        }
        long j = ((nj) ((ni2[]) this.v1.b)[njVar2.a.ordinal()].c).b;
        nj njVar4 = this.w1;
        if (j < njVar4.b) {
            this.y1 |= 4;
        }
        if (!njVar4.l() && ((nj) ((ni2[]) this.v1.b)[this.w1.a.ordinal()].b).b > this.w1.b) {
            this.y1 |= 2;
        }
        boolean z5 = z2 || njVar3.a != this.w1.a;
        boolean z6 = z2 || njVar3.b != this.w1.b;
        boolean z7 = z2 || i != this.y1;
        if (z5) {
            ImageView imageView = this.u1;
            tr9 tr9Var = this.v1;
            TextView textView = this.q1;
            EditTextBoldCursor editTextBoldCursor = this.n1;
            al5 al5Var = this.l1;
            boolean z8 = false;
            if (al5Var != null) {
                al5Var.a(this.w1.a == ojVar ? 0 : 1, z3);
            }
            String s = bh3.s(this.k1);
            oj ojVar3 = this.w1.a;
            if (ojVar3 == ojVar) {
                mm9.q(null, null, 2131749666, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((nj) ((ni2[]) tr9Var.b)[this.w1.a.ordinal()].c).a()).length())});
            } else if (ojVar3 == ojVar2) {
                mm9.q(null, null, 2131749665, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((nj) ((ni2[]) tr9Var.b)[this.w1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.t1;
            if (z3) {
                imageView2.animate().alpha(this.w1.a == ojVar ? 1.0f : 0.0f).scaleX(this.w1.a == ojVar ? 1.0f : 0.0f).scaleY(this.w1.a == ojVar ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.w1.a == ojVar2 ? 1.0f : 0.0f).scaleX(this.w1.a == ojVar2 ? 1.0f : 0.0f).scaleY(this.w1.a == ojVar2 ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.w1.a == ojVar ? 1.0f : 0.0f);
                imageView.setAlpha(this.w1.a == ojVar2 ? 1.0f : 0.0f);
            }
            se0 se0Var = this.h1;
            z4 = z8;
            if (se0Var != null) {
                oj ojVar4 = this.w1.a;
                z4 = z8;
                if (se0Var.e != ojVar4) {
                    se0Var.e = ojVar4;
                    se0Var.b();
                    z4 = z8;
                }
            }
        } else {
            z4 = 0;
        }
        if (z5 || z7) {
            this.m1.setText(ve6.M0(this.w1.a == ojVar ? 2131749636 : 2131749628, null));
            tr9 tr9Var2 = this.v1;
            String str = this.j1;
            TextView textView2 = this.o1;
            oj ojVar5 = this.w1.a;
            int i2 = this.y1;
            if ((i2 & 4) != 0) {
                int i3 = ojVar5 == ojVar ? 2131749634 : 2131749626;
                String d = ((nj) ((ni2[]) tr9Var2.b)[ojVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                mm9.q(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = ojVar5 == ojVar ? 2131749633 : 2131749625;
                String d2 = ((nj) ((ni2[]) tr9Var2.b)[ojVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                mm9.q(null, null, i4, objArr2, textView2);
            } else {
                int i5 = ojVar5 == ojVar ? 2131749635 : 2131749627;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                mm9.q(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.y1 & (-9)) != 0 ? true : z4;
            aub.X(textView2, z9 ? ctb.q7 : ctb.y6, this.H0);
            aub.X(this.n1, z9 ? ctb.q7 : ctb.G6, this.H0);
        }
        if (z5 || z6 || z7) {
            nj njVar5 = this.w1;
            boolean z10 = njVar5.a == ojVar2 ? true : z4;
            o51 o51Var = this.r1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? njVar5.b() : ve6.E(njVar5.a(), ',');
            o51Var.i(l4b.s1(l4b.Y0(z10, ve6.a0(null, null, 2131749670, objArr4), z10 ? this.B1 : this.A1), z10), z3, true);
            y0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            oj ojVar6 = this.w1.a;
            int i6 = this.a;
            double d3 = ojVar6 == ojVar2 ? fg7.s1(i6).l4.k.i : fg7.s1(i6).l4.B3.i * 1.0E-5d;
            ni0.h();
            sb.append(ni0.f("USD", 2, (long) (this.w1.c() * d3 * 100.0d), z4));
            this.s1.c(sb, z3, true);
        }
        if (z && z6) {
            String b = this.w1.b();
            this.n1.setText(b);
            this.n1.setSelection(b.length());
        }
    }
}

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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lx4 extends nx0 {
    public static final int[] G1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public nj A1;
    public int B1;
    public int C1;
    public final vta D1;
    public final fn2[] E1;
    public final fn2[] F1;
    public final ie0 l1;
    public final TL_stars.TL_starGiftUnique m1;
    public final String n1;
    public final long o1;
    public final yi5 p1;
    public final TextView q1;
    public final EditTextBoldCursor r1;
    public final TextView s1;
    public final TextView t1;
    public final TextView u1;
    public final d51 v1;
    public final hn w1;
    public final ImageView x1;
    public final ImageView y1;
    public final kp9 z1;

    public lx4(final int i, final long j, vta vtaVar, final kqb kqbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, kqbVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        kp9 kp9Var = new kp9((byte) 4);
        th2[] th2VarArr = (th2[]) kp9Var.b;
        this.z1 = kp9Var;
        this.E1 = new fn2[1];
        this.F1 = new fn2[1];
        this.a = i;
        this.o1 = j;
        this.m1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.n1 = uv6.m(tL_starGiftUnique.num, ',', sb);
        this.D1 = vtaVar;
        this.E = true;
        this.Q0 = true;
        int i2 = pqb.a7;
        t0(i2);
        L(i2);
        this.b0 = i2;
        wza v = wza.v(i, true);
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
        if (j > j2 && ce7.s1(i).Y1(j) == null && (X1 = ce7.s1(i).X1(Long.valueOf(j))) != null) {
            ce7.s1(i).f3(X1, 0, false, null);
        }
        gr grVar = ce7.s1(i).l4;
        long j3 = tL_starGiftUnique.offer_min_stars;
        oj ojVar = oj.a;
        nj h = nj.h(j3, ojVar);
        boolean z2 = z;
        nj h2 = nj.h(Math.max(h.a() << 1, grVar.p.f()), ojVar);
        oj ojVar2 = oj.b;
        nj j4 = nj.j(Math.max(h.e(ojVar2).o(2).b, grVar.q.f()), ojVar2);
        nj j5 = nj.j(Math.max(j4.b << 1, grVar.r.f()), ojVar2);
        oj ojVar3 = h.a;
        if (ojVar3 != h2.a) {
            b = 4;
        } else {
            b = 4;
            th2VarArr[ojVar3.ordinal()] = new th2(h, h2, b);
        }
        oj ojVar4 = j4.a;
        if (ojVar4 == j5.a) {
            th2VarArr[ojVar4.ordinal()] = new th2(j4, j5, b);
        }
        LinearLayout j6 = ck9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(8388627);
        int i3 = pqb.G6;
        nrb.X(textView, i3, kqbVar);
        j6.addView(textView, que.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r1 = editTextBoldCursor;
        if (z2) {
            yi5 yi5Var = new yi5(context, kqbVar);
            this.p1 = yi5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(sc6.M0(2131744022, null));
            arrayList.add(sc6.M0(2131744021, null));
            yi5Var.b(arrayList, new bf1(this, (byte) 2));
            j6.addView(yi5Var, que.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.p1 = null;
        }
        LinearLayout E0 = kv7.E0(context, kqbVar);
        j6.addView(E0, que.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.q1 = textView2;
        ks2.t(textView2, 1, 15.0f);
        nrb.X(textView2, pqb.L6, kqbVar);
        E0.addView(textView2, que.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        E0.addView(frameLayout, que.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.x1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        frameLayout.addView(imageView, que.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.y1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView2, que.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(gl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i4 = pqb.o6;
        editTextBoldCursor.setCursorColor(pqb.v0(i4, kqbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(pqb.v0(pqb.H6, kqbVar));
        nrb.X(editTextBoldCursor, i3, kqbVar);
        frameLayout.addView(editTextBoldCursor, que.d(-1, -1.0f, ep7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        hn hnVar = new hn(context, false, false, false);
        this.w1 = hnVar;
        int i5 = pqb.y6;
        nrb.U(hnVar, i5, kqbVar);
        hnVar.setTextSize(gl.M(17.0f));
        hnVar.setGravity(5);
        frameLayout.addView(hnVar, que.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.s1 = textView3;
        textView3.setTextSize(1, 14.0f);
        j6.addView(textView3, que.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout E02 = kv7.E0(context, kqbVar);
        E02.setOrientation(0);
        E02.setGravity(16);
        j6.addView(E02, que.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        me4.u(16.0f, 2131749667, 1, textView4, null);
        nrb.X(textView4, i3, kqbVar);
        TextView m2 = km8.m(E02, textView4, que.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(gl.M(4.0f));
        nrb.X(m2, i4, kqbVar);
        E02.addView(m2, que.t(-2, -1, 16, 0, 0, 14, 0));
        E02.setOnClickListener(new vh3(this, (byte) 24));
        TextView textView5 = new TextView(context);
        this.u1 = textView5;
        textView5.setTextSize(1, 14.0f);
        nrb.X(textView5, i5, kqbVar);
        j6.addView(textView5, que.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        d51 i6 = mqb.i(24, kqbVar, context, true);
        this.v1 = i6;
        i6.setOnClickListener(new View.OnClickListener() { // from class: hx4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7;
                lx4 lx4Var;
                int i8;
                lx4 lx4Var2 = lx4.this;
                if (lx4Var2.v1.e0) {
                    int i9 = i;
                    if (ce7.s1(i9).x2()) {
                        i5.b(i9);
                        return;
                    }
                    wza u = wza.u(i9, lx4Var2.A1.a);
                    nj m3 = u.e ? nj.m(u.m()) : null;
                    oj ojVar5 = oj.a;
                    oj ojVar6 = oj.b;
                    if (m3 != null) {
                        long j7 = m3.b;
                        nj njVar = lx4Var2.A1;
                        if (j7 >= njVar.b) {
                            String str = lx4Var2.n1;
                            long j8 = lx4Var2.o1;
                            String d = njVar.d();
                            final boolean z3 = lx4Var2.A1.a == ojVar6;
                            LinearLayout linearLayout = new LinearLayout(lx4Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(lx4Var2.getContext());
                            textView6.setText(sc6.M0(2131749669, null));
                            int i10 = pqb.j5;
                            me4.w(textView6, i10, lx4Var2.J0, 1, 20.0f);
                            linearLayout.addView(textView6, que.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(lx4Var2.getContext());
                            nrb.X(textView7, i10, lx4Var2.J0);
                            textView7.setTextSize(1, 16.0f);
                            textView7.setText(gl.T2(lx4Var2.A1.a == ojVar5 ? sc6.a0(null, null, 2131749620, d, fg3.s(j8), str) : sc6.a0(null, null, 2131749619, d, fg3.s(j8), str)));
                            linearLayout.addView(textView7, que.t(-1, -2, 48, 24, 4, 24, 4));
                            xlb xlbVar = new xlb(lx4Var2.getContext(), lx4Var2.J0);
                            final long M1 = ce7.s1(lx4Var2.a).M1(j8);
                            final nj h3 = nj.h(M1, ojVar5);
                            xlbVar.g(sc6.M0(2131749641, null), b2b.a1(z3, sc6.a0(null, null, 2131749677, d), 0.8f, null), null, null);
                            if (M1 > 0) {
                                i7 = 0;
                                xlbVar.g(sc6.M0(2131749642, null), b2b.a1(false, sc6.a0(null, null, 2131749677, h3.d()), 0.8f, null), null, null);
                            } else {
                                i7 = 0;
                            }
                            xlbVar.g(sc6.M0(2131749643, null), sc6.G(lx4Var2.B1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                            linearLayout.addView(xlbVar, que.t(-1, -2, 48, 23, 16, 23, 4));
                            eaa.B(lx4Var2.a);
                            final long D = eaa.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (M1 == 0) {
                                spannableStringBuilder.append((CharSequence) b2b.U0(sc6.a0(null, null, 2131749649, d), z3));
                                lx4Var = lx4Var2;
                                i8 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(sc6.V(null, null, 2131749648, b2b.U0(sc6.a0(null, null, 2131749647, d), true), b2b.S0(sc6.a0(null, null, 2131749647, h3.d()))));
                                lx4Var = lx4Var2;
                                i8 = 0;
                            } else {
                                lx4Var = lx4Var2;
                                String d2 = nj.j(lx4Var2.A1.b + h3.b, ojVar5).d();
                                i8 = 0;
                                spannableStringBuilder.append((CharSequence) b2b.S0(sc6.a0(null, null, 2131749649, d2)));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, lx4Var.J0, lx4Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final lx4 lx4Var3 = lx4Var;
                            alertDialog$Builder.j(spannableStringBuilder, new ed() { // from class: jx4
                                @Override // ed
                                public final void w(hd hdVar, int i11) {
                                    long j9 = M1;
                                    lx4 lx4Var4 = lx4.this;
                                    if (j9 > 0) {
                                        int i12 = lx4Var4.a;
                                        oj ojVar7 = oj.a;
                                        wza u2 = wza.u(i12, ojVar7);
                                        nj m4 = u2.e ? nj.m(u2.m()) : null;
                                        nj h4 = z3 ? nj.h(j9, ojVar7) : nj.j(lx4Var4.A1.b + h3.b, ojVar7);
                                        if (m4 == null || m4.b < h4.b) {
                                            new r1b(lx4Var4.getContext(), lx4Var4.J0, h4.a(), 14, null, null, lx4Var4.o1).show();
                                            return;
                                        }
                                    }
                                    m01 g = hdVar.g(-1, true, true);
                                    g.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = lx4Var4.A1.q();
                                    tL_sendStarGiftOffer.peer = ce7.s1(lx4Var4.a).j1(lx4Var4.o1);
                                    tL_sendStarGiftOffer.duration = lx4Var4.B1;
                                    tL_sendStarGiftOffer.slug = lx4Var4.m1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (j9 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j9;
                                    }
                                    ConnectionsManager.getInstance(lx4Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p((Object) lx4Var4, (Object) g, (Object) hdVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.Y0 = true;
                            hdVar.show();
                            return;
                        }
                    }
                    nj njVar2 = lx4Var2.A1;
                    oj ojVar7 = njVar2.a;
                    Context context2 = context;
                    kqb kqbVar2 = kqbVar;
                    if (ojVar7 == ojVar5) {
                        new r1b(context2, kqbVar2, njVar2.a(), 14, null, null, j).show();
                    } else if (ojVar7 == ojVar6) {
                        new hkb(context2, kqbVar2, njVar2, null).show();
                    }
                }
            }
        });
        j6.addView(i6, que.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.O = j6;
        ie0 ie0Var = new ie0(i, kqbVar, context);
        this.l1 = ie0Var;
        g1f.a(ie0Var);
        ie0Var.setOnClickListener(new ix4(this, context, kqbVar, (byte) 0));
        this.c.addView(ie0Var, que.d(-2, -2.0f, 49, 0.0f, (gl.m / gl.p) + 8.0f, 0.0f, 0.0f));
        F0(nj.j(0L, ojVar), false, true, false);
        G0(86400, false);
        editTextBoldCursor.addTextChangedListener(new kx4(this));
    }

    public final void E0(boolean z) {
        boolean z2 = this.C1 == 0 && this.A1.b > 0;
        d51 d51Var = this.v1;
        if (d51Var.e0 != z2) {
            d51Var.setEnabled(z2);
            d51Var.setClickable(z2);
            if (z) {
                km8.s(d51Var.animate(), z2 ? 1.0f : 0.6f, 180L);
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
    public final void F0(nj njVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        nj njVar2 = njVar;
        oj ojVar = oj.a;
        oj ojVar2 = oj.b;
        nj njVar3 = this.A1;
        int i = this.C1;
        this.C1 = 0;
        if (njVar2 != null) {
            this.A1 = njVar2;
        } else {
            njVar2 = nj.j(0L, njVar3.a);
            this.A1 = njVar2;
            this.C1 |= 1;
        }
        long j = ((nj) ((th2[]) this.z1.b)[njVar2.a.ordinal()].c).b;
        nj njVar4 = this.A1;
        if (j < njVar4.b) {
            this.C1 |= 4;
        }
        if (!njVar4.l() && ((nj) ((th2[]) this.z1.b)[this.A1.a.ordinal()].b).b > this.A1.b) {
            this.C1 |= 2;
        }
        boolean z5 = z2 || njVar3.a != this.A1.a;
        boolean z6 = z2 || njVar3.b != this.A1.b;
        boolean z7 = z2 || i != this.C1;
        if (z5) {
            ImageView imageView = this.y1;
            kp9 kp9Var = this.z1;
            TextView textView = this.u1;
            EditTextBoldCursor editTextBoldCursor = this.r1;
            yi5 yi5Var = this.p1;
            boolean z8 = false;
            if (yi5Var != null) {
                yi5Var.a(this.A1.a == ojVar ? 0 : 1, z3);
            }
            String s = fg3.s(this.o1);
            oj ojVar3 = this.A1.a;
            if (ojVar3 == ojVar) {
                ck9.r(null, null, 2131749666, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((nj) ((th2[]) kp9Var.b)[this.A1.a.ordinal()].c).a()).length())});
            } else if (ojVar3 == ojVar2) {
                ck9.r(null, null, 2131749665, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((nj) ((th2[]) kp9Var.b)[this.A1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.x1;
            if (z3) {
                imageView2.animate().alpha(this.A1.a == ojVar ? 1.0f : 0.0f).scaleX(this.A1.a == ojVar ? 1.0f : 0.0f).scaleY(this.A1.a == ojVar ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.A1.a == ojVar2 ? 1.0f : 0.0f).scaleX(this.A1.a == ojVar2 ? 1.0f : 0.0f).scaleY(this.A1.a == ojVar2 ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.A1.a == ojVar ? 1.0f : 0.0f);
                imageView.setAlpha(this.A1.a == ojVar2 ? 1.0f : 0.0f);
            }
            ie0 ie0Var = this.l1;
            z4 = z8;
            if (ie0Var != null) {
                oj ojVar4 = this.A1.a;
                z4 = z8;
                if (ie0Var.e != ojVar4) {
                    ie0Var.e = ojVar4;
                    ie0Var.b();
                    z4 = z8;
                }
            }
        } else {
            z4 = 0;
        }
        if (z5 || z7) {
            this.q1.setText(sc6.M0(this.A1.a == ojVar ? 2131749636 : 2131749628, null));
            kp9 kp9Var2 = this.z1;
            String str = this.n1;
            TextView textView2 = this.s1;
            oj ojVar5 = this.A1.a;
            int i2 = this.C1;
            if ((i2 & 4) != 0) {
                int i3 = ojVar5 == ojVar ? 2131749634 : 2131749626;
                String d = ((nj) ((th2[]) kp9Var2.b)[ojVar5.ordinal()].c).o(2).d();
                Object[] objArr = new Object[2];
                objArr[z4] = d;
                objArr[1] = str;
                ck9.r(null, null, i3, objArr, textView2);
            } else if ((i2 & 2) != 0) {
                int i4 = ojVar5 == ojVar ? 2131749633 : 2131749625;
                String d2 = ((nj) ((th2[]) kp9Var2.b)[ojVar5.ordinal()].b).p().d();
                Object[] objArr2 = new Object[2];
                objArr2[z4] = d2;
                objArr2[1] = str;
                ck9.r(null, null, i4, objArr2, textView2);
            } else {
                int i5 = ojVar5 == ojVar ? 2131749635 : 2131749627;
                Object[] objArr3 = new Object[1];
                objArr3[z4] = str;
                ck9.r(null, null, i5, objArr3, textView2);
            }
            boolean z9 = (this.C1 & (-9)) != 0 ? true : z4;
            nrb.X(textView2, z9 ? pqb.q7 : pqb.y6, this.J0);
            nrb.X(this.r1, z9 ? pqb.q7 : pqb.G6, this.J0);
        }
        if (z5 || z6 || z7) {
            nj njVar5 = this.A1;
            boolean z10 = njVar5.a == ojVar2 ? true : z4;
            d51 d51Var = this.v1;
            Object[] objArr4 = new Object[1];
            objArr4[z4] = z10 ? njVar5.b() : sc6.E(njVar5.a(), ',');
            d51Var.i(b2b.s1(b2b.Y0(z10, sc6.a0(null, null, 2131749670, objArr4), z10 ? this.F1 : this.E1), z10), z3, true);
            E0(z3);
        }
        if (z5 || z6) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            oj ojVar6 = this.A1.a;
            int i6 = this.a;
            double d3 = ojVar6 == ojVar2 ? ce7.s1(i6).l4.k.i : ce7.s1(i6).l4.A3.i * 1.0E-5d;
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
            String G = sc6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.t1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.o6, this.J0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        E0(z);
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        gl.e3(new lm4(this, (byte) 13), 50L);
    }
}

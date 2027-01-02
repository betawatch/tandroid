// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a1 extends nz0 implements fq7 {
    public final e61 A2;
    public final e61 B2;
    public final FrameLayout C2;
    public boolean D2;
    public String E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public long J2;
    public xhf K2;
    public final int[] L2;
    public final int[] M2;
    public String N2;
    public n39 O2;
    public jgf P2;
    public boolean Q2;
    public CharSequence R1;
    public h0 R2;
    public prc S1;
    public tv1 S2;
    public boolean T1;
    public boolean T2;
    public CharSequence U1;
    public i0 U2;
    public prc V1;
    public int V2;
    public boolean W1;
    public boolean W2;
    public CharSequence X1;
    public final y7e[] X2;
    public prc Y1;
    public final z7e[] Y2;
    public boolean Z1;
    public int Z2;
    public CharSequence a2;
    public prc b2;
    public CharSequence c2;
    public xjf d2;
    public xjf e2;
    public long f2;
    public boolean g2;
    public ujf h2;
    public yv1 i2;
    public final boolean[] j2;
    public final boolean[] k2;
    public String l2;
    public String m2;
    public String n2;
    public afb o2;
    public boolean p2;
    public final td q2;
    public final FrameLayout r2;
    public final z0 s2;
    public final z0 t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public final qu3 w2;
    public yh5 x2;
    public final LinearLayout y2;
    public final e61 z2;

    public a1(Context context, ave aveVar) {
        super(context, null, true, true, 2, aveVar);
        this.j2 = new boolean[1];
        this.k2 = new boolean[1];
        this.L2 = new int[2];
        this.M2 = new int[2];
        this.Q2 = true;
        this.V2 = -1;
        byte b = 3;
        this.X2 = new y7e[3];
        this.Y2 = new z7e[3];
        td U1 = rd7.w1(this.a).U1();
        this.q2 = U1;
        U1.b();
        U1.d = true;
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = eve.A6;
        fwe.s(imageView, i, aveVar, PorterDuff.Mode.SRC_ATOP);
        km9 d0 = eve.d0(eve.q1(0.1f, eve.u0(i, this.K0)), 1, -1);
        bwe K = fwe.K(0.1f, i);
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, K, aveVar);
        this.n1.addView(imageView, f2i.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        bai.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r2 = frameLayout;
        z0 z0Var = new z0(this.a, 0, aveVar, context, false);
        this.s2 = z0Var;
        z0Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        int M = pm.M(28.0f);
        int i2 = eve.X5;
        ShapeDrawable Z = eve.Z(M, eve.u0(i2, aveVar));
        bwe M2 = fwe.M(i2);
        z0Var.setBackground(Z);
        fwe.j(z0Var, Z, M2, null, aveVar);
        z0Var.setRoundRadius(28);
        z0Var.a(R.drawable.outline_ai_translate2, md6.M0(2131754959, null), new g(this, b));
        z0Var.a(R.drawable.menu_rewrite, md6.M0(2131754960, null), new g(this, b));
        z0Var.a(R.drawable.menu_proofread, md6.M0(2131754961, null), new g(this, b));
        z0Var.c(1, true);
        frameLayout.addView(z0Var, f2i.d(-1, -1.0f, jq7.D1, 12.0f, 0.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v2 = frameLayout2;
        qu3 qu3Var = new qu3(context, md6.M0(2131754011, null), true, false, rd7.w1(this.a).r4.j0.f(), aveVar);
        this.w2 = qu3Var;
        pu3 pu3Var = qu3Var.d;
        pu3Var.setImeOptions(6);
        pu3Var.setMaxLines(5);
        ShapeDrawable Z2 = eve.Z(pm.M(20.0f), eve.u0(i2, aveVar));
        bwe M3 = fwe.M(i2);
        qu3Var.setBackground(Z2);
        fwe.j(qu3Var, Z2, M3, null, aveVar);
        byte b2 = 0;
        pu3Var.addTextChangedListener(new u(this, b2));
        frameLayout2.addView(qu3Var, f2i.c(-2.0f, -1));
        frameLayout2.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
        pu3Var.setPadding(pm.M(11.0f), pm.M(15.0f), pm.M(53.0f), pm.M(15.0f));
        z0 z0Var2 = new z0(this.a, 0, aveVar, context, true);
        this.t2 = z0Var2;
        z0Var2.setDivider(true);
        z0Var2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        z0Var2.setRoundRadius(12);
        z0Var2.w = new q(this, aveVar, context, b2);
        r1();
        z0Var2.c(-1, true);
        String E0 = qaf.E0();
        this.m2 = E0;
        if (E0 == null) {
            this.m2 = fcf.l();
        }
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        this.t1 = 0.35f;
        int i3 = eve.U6;
        p0(eve.u0(i3, this.K0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(12.0f));
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, eve.u0(i3, this.K0)), eve.u0(i3, this.K0), eve.u0(i3, this.K0)}));
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.setRoundRadius(24);
        this.A2 = e61Var;
        e61Var.setScaleLoading(true);
        linearLayout.addView(e61Var, f2i.p(-1, 48, 1.0f, jq7.D1));
        e61 g = dja.g(24, aveVar, context, true);
        this.B2 = g;
        g.setOnClickListener(new b(this, (byte) 10));
        g.setOnLongClickListener(new r(this, aveVar, context, b2));
        linearLayout.addView(g, f2i.t(48, 48, 5, 10, 0, 0, 0));
        e61 g2 = dja.g(24, aveVar, context, true);
        this.z2 = g2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131754988, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "x50");
        spannableStringBuilder.setSpan(new s0(), length, spannableStringBuilder.length(), 33);
        g2.setText(spannableStringBuilder);
        g2.setOnClickListener(new s(this, aveVar, b2));
        FrameLayout.LayoutParams e = f2i.e(-1, -2, 80);
        int i4 = e.leftMargin;
        int i5 = this.v0;
        e.leftMargin = i4 + i5;
        e.rightMargin += i5;
        this.b.addView(linearLayout, e);
        FrameLayout.LayoutParams d = f2i.d(-1, 48.0f, 80, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(g2, d);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.C2 = frameLayout3;
        FrameLayout.LayoutParams d2 = f2i.d(-1, 200.0f, 80, 0.0f, 0.0f, 0.0f, 60.0f);
        int i8 = d2.leftMargin;
        int i9 = this.v0;
        d2.leftMargin = i8 + i9;
        d2.rightMargin += i9;
        this.b.addView(frameLayout3, d2);
        p1(false);
        a89 a89Var = this.m1;
        int i10 = this.v0;
        a89Var.setPadding(i10, 0, i10, pm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, b2));
        this.H1 = true;
        w wVar = new w(this);
        wVar.m = false;
        wVar.C = false;
        wVar.o(q33.h);
        wVar.n(300L);
        this.m1.setItemAnimator(wVar);
        this.m1.setOnScrollListener(new x(this, b2));
        this.P2.O(false);
        pm.h3(new a(this, b2));
        jq7.f(this.a).b(this, jq7.f4);
    }

    public static void Y0(oic oicVar, StringBuilder sb) {
        if ((oicVar instanceof ojc) || (oicVar instanceof pjc) || (oicVar instanceof qjc) || (oicVar instanceof rjc) || (oicVar instanceof sjc) || (oicVar instanceof tjc) || (oicVar instanceof akc) || (oicVar instanceof dkc) || (oicVar instanceof ljc)) {
            Z0(oicVar.text, sb);
            return;
        }
        if ((oicVar instanceof wjc) || (oicVar instanceof ric) || (oicVar instanceof gjc) || (oicVar instanceof okc) || (oicVar instanceof bkc) || (oicVar instanceof gkc) || (oicVar instanceof bjc)) {
            rkc rkcVar = oicVar.caption;
            if (rkcVar != null) {
                Z0(rkcVar.text, sb);
                return;
            }
            return;
        }
        if (oicVar instanceof kkc) {
            qrc qrcVar = ((kkc) oicVar).title;
            if (qrcVar != null) {
                Z0(qrcVar, sb);
                return;
            }
            return;
        }
        if (oicVar instanceof vjc) {
            vjc vjcVar = (vjc) oicVar;
            for (int i = 0; i < vjcVar.items.size(); i++) {
                if (i > 0) {
                    sb.append("\n");
                }
                skc skcVar = vjcVar.items.get(i);
                if (skcVar instanceof vkc) {
                    Z0(((vkc) skcVar).text, sb);
                } else if (skcVar instanceof tkc) {
                    ArrayList<oic> arrayList = ((tkc) skcVar).blocks;
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (i2 > 0) {
                            sb.append("\n");
                        }
                        Y0(arrayList.get(i2), sb);
                    }
                }
            }
            return;
        }
        if (oicVar instanceof yjc) {
            yjc yjcVar = (yjc) oicVar;
            for (int i3 = 0; i3 < yjcVar.items.size(); i3++) {
                if (i3 > 0) {
                    sb.append("\n");
                }
                xkc xkcVar = yjcVar.items.get(i3);
                if (xkcVar instanceof alc) {
                    Z0(((alc) xkcVar).text, sb);
                } else if (xkcVar instanceof ykc) {
                    ArrayList<oic> arrayList2 = ((ykc) xkcVar).blocks;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        if (i4 > 0) {
                            sb.append("\n");
                        }
                        Y0(arrayList2.get(i4), sb);
                    }
                }
            }
        }
    }

    public static void Z0(qrc qrcVar, StringBuilder sb) {
        if (qrcVar instanceof psc) {
            sb.append(((psc) qrcVar).text_plain);
            return;
        }
        if (!(qrcVar instanceof asc)) {
            if (qrcVar != null) {
                Z0(qrcVar.text, sb);
            }
        } else {
            asc ascVar = (asc) qrcVar;
            for (int i = 0; i < ascVar.texts.size(); i++) {
                Z0(ascVar.texts.get(i), sb);
            }
        }
    }

    public static void a1(oic oicVar, SpannableStringBuilder spannableStringBuilder) {
        if ((oicVar instanceof ojc) || (oicVar instanceof pjc) || (oicVar instanceof qjc) || (oicVar instanceof rjc) || (oicVar instanceof sjc) || (oicVar instanceof tjc) || (oicVar instanceof akc) || (oicVar instanceof dkc) || (oicVar instanceof ljc)) {
            spannableStringBuilder.append((CharSequence) gqg.r(oicVar.text, oicVar, true));
            return;
        }
        if ((oicVar instanceof wjc) || (oicVar instanceof ric) || (oicVar instanceof gjc) || (oicVar instanceof okc) || (oicVar instanceof bkc) || (oicVar instanceof gkc) || (oicVar instanceof bjc)) {
            rkc rkcVar = oicVar.caption;
            if (rkcVar != null) {
                spannableStringBuilder.append((CharSequence) gqg.r(rkcVar.text, null, true));
                return;
            }
            return;
        }
        if (oicVar instanceof kkc) {
            qrc qrcVar = ((kkc) oicVar).title;
            if (qrcVar != null) {
                spannableStringBuilder.append((CharSequence) gqg.r(qrcVar, null, true));
                return;
            }
            return;
        }
        if (oicVar instanceof vjc) {
            vjc vjcVar = (vjc) oicVar;
            for (int i = 0; i < vjcVar.items.size(); i++) {
                if (i > 0) {
                    spannableStringBuilder.append("\n");
                }
                skc skcVar = vjcVar.items.get(i);
                if (skcVar instanceof vkc) {
                    spannableStringBuilder.append((CharSequence) gqg.r(((vkc) skcVar).text, null, true));
                } else if (skcVar instanceof tkc) {
                    ArrayList<oic> arrayList = ((tkc) skcVar).blocks;
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (i2 > 0) {
                            spannableStringBuilder.append("\n");
                        }
                        a1(arrayList.get(i2), spannableStringBuilder);
                    }
                }
            }
            return;
        }
        if (oicVar instanceof yjc) {
            yjc yjcVar = (yjc) oicVar;
            for (int i3 = 0; i3 < yjcVar.items.size(); i3++) {
                if (i3 > 0) {
                    spannableStringBuilder.append("\n");
                }
                xkc xkcVar = yjcVar.items.get(i3);
                if (xkcVar instanceof alc) {
                    spannableStringBuilder.append((CharSequence) gqg.r(((alc) xkcVar).text, null, true));
                } else if (xkcVar instanceof ykc) {
                    ArrayList<oic> arrayList2 = ((ykc) xkcVar).blocks;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        if (i4 > 0) {
                            spannableStringBuilder.append("\n");
                        }
                        a1(arrayList2.get(i4), spannableStringBuilder);
                    }
                }
            }
        }
    }

    public static void n1(d41 d41Var, int i) {
        if (d41Var.X() == null) {
            return;
        }
        us usVar = rd7.w1(i).r4;
        boolean p = yhf.h(i).p();
        d41Var.I(!p ? R.raw.star_premium_2 : R.raw.error, md6.M0(2131754973, null), pm.S2(!p ? md6.a0(null, null, 2131754974, Integer.valueOf(usVar.k0.f()), Integer.valueOf(usVar.l0.f())) : md6.a0(null, null, 2131754975, Integer.valueOf(usVar.l0.f())), -1, 0, new h(d41Var, (byte) 0), null)).j();
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, true, new d(this, (byte) 0), this.K0);
        this.P2 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        if (this.N2 == null) {
            this.N2 = md6.M0(2131755003, null);
            n39 n39Var = new n39(R.raw.emoji_stars, pm.M(24.0f), pm.M(24.0f));
            this.O2 = n39Var;
            n39Var.F(true);
            this.O2.G(1);
        }
        return this.N2;
    }

    @Override // nz0
    public final void H0(float f) {
        float f2 = 1.0f - f;
        ImageView imageView = this.u2;
        imageView.setAlpha(f2);
        imageView.setScaleX(pm.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(pm.V1(0.6f, 1.0f, f2));
    }

    public final void U0(uv5 uv5Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = eve.y8;
        int i2 = eve.z8;
        c8 c8Var = new c8(1, this.K0, getContext(), false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(eve.u0(i, this.K0), eve.u0(i2, this.K0));
        c8Var.setSelectorColor(eve.q1(0.12f, eve.u0(i, this.K0)));
        c8Var.setOnClickListener(new o(uv5Var, z, runnable, (byte) 0));
        linearLayout.addView(c8Var, f2i.o(-1, -2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [qxb] */
    public final y7e V0(int i) {
        rxb rxbVar;
        y7e y7eVar = new y7e();
        if (i == 0) {
            y7eVar.translate_to_lang = fcf.J(this.m2);
            afb afbVar = this.o2;
            if (afbVar != null) {
                rxbVar = hci.b(afbVar);
            } else {
                rxb rxbVar2 = new rxb();
                rxbVar2.tone = null;
                rxbVar = rxbVar2;
            }
            y7eVar.tone = rxbVar;
            y7eVar.emojify = this.p2;
            return y7eVar;
        }
        if (i != 1) {
            if (i == 2) {
                y7eVar.proofread = true;
            }
            return y7eVar;
        }
        afb selectedTone = this.t2.getSelectedTone();
        if (selectedTone instanceof t0) {
            txb txbVar = new txb();
            txbVar.custom_prompt = TextUtils.isEmpty(this.E2) ? "" : this.E2;
            y7eVar.tone = txbVar;
        } else if (selectedTone instanceof cfb) {
            sxb sxbVar = new sxb();
            cfb cfbVar = (cfb) selectedTone;
            sxbVar.id = cfbVar.id;
            sxbVar.access_hash = cfbVar.access_hash;
            y7eVar.tone = sxbVar;
        } else if (selectedTone instanceof dfb) {
            rxb rxbVar3 = new rxb();
            rxbVar3.tone = ((dfb) selectedTone).tone;
            y7eVar.tone = rxbVar3;
        }
        y7eVar.emojify = this.p2;
        return y7eVar;
    }

    public final void W0() {
        if (this.V2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.V2, true);
            this.V2 = -1;
        }
        this.W2 = false;
        nka titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.i(null);
        }
    }

    public final pd X0() {
        z0 z0Var = this.s2;
        if (z0Var == null) {
            return null;
        }
        int selectedTab = z0Var.getSelectedTab();
        y7e V0 = V0(selectedTab);
        boolean z = V0.proofread;
        if (!z && V0.translate_to_lang == null && V0.tone == null) {
            return null;
        }
        qxb qxbVar = V0.tone;
        if (qxbVar instanceof txb) {
            return null;
        }
        pd pdVar = new pd();
        pdVar.f = selectedTab;
        pdVar.a = z;
        pdVar.b = V0.emojify;
        pdVar.c = V0.translate_to_lang;
        pdVar.d = qxbVar;
        if (selectedTab == 0) {
            String B0 = qaf.B0(qaf.H0(this.m2, null, null));
            if (this.n2 != null) {
                B0 = tm6.r(this.n2, " ", B0, new StringBuilder());
            }
            pdVar.e = B0;
        } else if (selectedTab == 1) {
            afb selectedTone = this.t2.getSelectedTone();
            pdVar.e = ((selectedTone instanceof t0) || selectedTone == null || TextUtils.isEmpty(selectedTone.title)) ? md6.M0(2131754960, null) : selectedTone.title;
        } else {
            pdVar.e = md6.M0(2131754961, null);
        }
        if (pdVar.b) {
            pdVar.e = b50.k(new StringBuilder(), pdVar.e, " + Emoji");
        }
        return pdVar;
    }

    @Override // nz0, ny0
    public final void b0() {
        super.b0();
        ValueAnimator valueAnimator = this.Q0;
        LinearLayout linearLayout = this.y2;
        if (valueAnimator != null) {
            linearLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            linearLayout.setTranslationY(0.0f);
        }
    }

    public final prc b1() {
        if (this.W2) {
            return null;
        }
        int selectedTab = this.s2.getSelectedTab();
        if (selectedTab == 0) {
            if (this.T1) {
                return null;
            }
            return this.V1;
        }
        if (selectedTab == 2) {
            if (this.Z1) {
                return null;
            }
            return this.b2;
        }
        if (this.W1) {
            return null;
        }
        prc prcVar = this.Y1;
        return prcVar == null ? this.S1 : prcVar;
    }

    public final CharSequence c1() {
        if (e1()) {
            prc b1 = b1();
            if (b1 == null) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < b1.blocks.size(); i++) {
                if (i > 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                }
                a1(b1.blocks.get(i), spannableStringBuilder);
            }
            return spannableStringBuilder;
        }
        if (this.W2) {
            return null;
        }
        int selectedTab = this.s2.getSelectedTab();
        if (selectedTab == 0) {
            if (this.T1) {
                return null;
            }
            return this.U1;
        }
        if (selectedTab == 2) {
            if (this.Z1) {
                return null;
            }
            return this.c2;
        }
        if (this.W1) {
            return null;
        }
        CharSequence charSequence = this.X1;
        return charSequence == null ? this.R1 : charSequence;
    }

    public final boolean d1() {
        return (this.R2 == null || this.h2 == null || this.g2 || e1() || this.f2 == 0) ? false : true;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.f4) {
            r1();
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        jq7.f(this.a).n(this, jq7.f4);
        td tdVar = this.q2;
        if (tdVar != null) {
            tdVar.d = false;
        }
        super.dismiss();
    }

    public final boolean e1() {
        return this.S1 != null;
    }

    public final void f1(boolean z) {
        View view;
        if (this.x2 != null) {
            int i = 0;
            while (true) {
                a89 a89Var = this.m1;
                if (i >= a89Var.getChildCount()) {
                    view = null;
                    break;
                }
                view = a89Var.getChildAt(i);
                zef G = this.P2.G(RecyclerView.U(view) - 1);
                if (G != null && G.c == this.t2) {
                    break;
                } else {
                    i++;
                }
            }
            yh5 yh5Var = this.x2;
            if (view == null) {
                if (!z) {
                    yh5Var.setVisibility(4);
                    return;
                } else {
                    yh5Var.setVisibility(4);
                    this.x2.f(true);
                    return;
                }
            }
            yh5Var.setVisibility(0);
            view.getLocationInWindow(this.L2);
            ((View) this.x2.getParent()).getLocationInWindow(this.M2);
            float scaleY = (view.getScaleY() * view.getHeight()) + (r7[1] - r1[1]);
            if (Math.abs(this.x2.getTranslationY() - scaleY) > 0.5f) {
                this.x2.setTranslationY(scaleY);
            }
        }
    }

    public final zef g1(int i, prc prcVar, boolean z) {
        if (prcVar == null) {
            prcVar = this.S1;
        }
        int i2 = rj9.b;
        zef M = zef.M(rj9.class);
        M.H = prcVar;
        M.d = i;
        M.e = z;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [qxb] */
    public final void h1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        rxb rxbVar;
        o1();
        boolean e1 = e1();
        kz0 kz0Var = this.n1;
        z0 z0Var = this.s2;
        byte b = 0;
        if (!e1) {
            h1d h1dVar = new h1d();
            CharSequence[] charSequenceArr = {this.R1};
            h1dVar.entities = ut6.e0(this.a).Z(charSequenceArr, true, true);
            CharSequence charSequence4 = charSequenceArr[0];
            h1dVar.text = charSequence4 != null ? charSequence4.toString() : "";
            int selectedTab = z0Var.getSelectedTab();
            y7e V0 = V0(selectedTab);
            V0.text = h1dVar;
            y7e y7eVar = this.X2[selectedTab];
            if (y7eVar != null && y7eVar.proofread == V0.proofread && y7eVar.emojify == V0.emojify && hci.a(y7eVar.tone, V0.tone) && TextUtils.equals(y7eVar.translate_to_lang, V0.translate_to_lang)) {
                return;
            }
            if (V0.emojify || V0.proofread || V0.tone != null || V0.translate_to_lang != null) {
                this.W2 = true;
                this.F2 = false;
                p1(true);
                nka titleTextView = kz0Var.getTitleTextView();
                titleTextView.i(this.O2);
                this.O2.start();
                int selectedTab2 = z0Var.getSelectedTab();
                CharSequence charSequence5 = this.R1;
                if (selectedTab2 == 0 && (charSequence3 = this.U1) != null) {
                    charSequence5 = charSequence3;
                }
                if (selectedTab2 == 1 && (charSequence2 = this.X1) != null) {
                    charSequence5 = charSequence2;
                }
                CharSequence charSequence6 = (selectedTab2 != 2 || (charSequence = this.a2) == null) ? charSequence5 : charSequence;
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(pm.M(16.0f));
                int M = pm.q.x - pm.M(64.0f);
                int i = this.v0;
                int b2 = s3i.b(new StaticLayout(charSequence6, textPaint, (M - i) - i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount(), 1, 10);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < b2; i2++) {
                    if (i2 > 0) {
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                    int M2 = pm.M((int) (Math.random() * 50.0d));
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) md6.M0(2131748415, null));
                    hc6 hc6Var = new hc6(null, M2, 0, null);
                    hc6Var.f = pm.M(6.0f);
                    hc6Var.h = 0.5f;
                    hc6Var.n = true;
                    spannableStringBuilder.setSpan(hc6Var, length, spannableStringBuilder.length(), 33);
                }
                if (selectedTab == 0) {
                    this.T1 = true;
                    this.U1 = spannableStringBuilder;
                } else if (selectedTab == 1) {
                    this.W1 = true;
                    this.X1 = spannableStringBuilder;
                } else if (selectedTab == 2) {
                    this.Z1 = true;
                    this.a2 = spannableStringBuilder;
                }
                this.V2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(V0, new mc(b), new e((Object) this, (Object) titleTextView, selectedTab, (Object) V0, (byte) 0));
                this.P2.O(true);
                return;
            }
            return;
        }
        int selectedTab3 = z0Var.getSelectedTab();
        z7e z7eVar = new z7e();
        prc prcVar = this.S1;
        h4c h4cVar = new h4c();
        if (prcVar != null) {
            h4cVar.rtl = prcVar.rtl;
            h4cVar.blocks = new ArrayList<>(prcVar.blocks.size());
            for (int i3 = 0; i3 < prcVar.blocks.size(); i3++) {
                h4cVar.blocks.add(u6a.x0(prcVar.blocks.get(i3)));
            }
            ArrayList<TLRPC.Photo> arrayList = prcVar.photos;
            if (arrayList != null && !arrayList.isEmpty()) {
                h4cVar.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList2 = prcVar.photos;
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    TLRPC.Photo photo = arrayList2.get(i4);
                    i4++;
                    TLRPC.Photo photo2 = photo;
                    h3c h3cVar = new h3c((byte) 0);
                    h3cVar.id = photo2.id;
                    h3cVar.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    h3cVar.file_reference = bArr;
                    h4cVar.photos.add(h3cVar);
                }
            }
            ArrayList<dsb> arrayList3 = prcVar.documents;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                h4cVar.flags |= 8;
                ArrayList<dsb> arrayList4 = prcVar.documents;
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    dsb dsbVar = arrayList4.get(i5);
                    i5++;
                    dsb dsbVar2 = dsbVar;
                    izb izbVar = new izb((byte) 0);
                    izbVar.id = dsbVar2.id;
                    izbVar.access_hash = dsbVar2.access_hash;
                    byte[] bArr2 = dsbVar2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    izbVar.file_reference = bArr2;
                    h4cVar.documents.add(izbVar);
                }
            }
        }
        z7eVar.text = h4cVar;
        if (selectedTab3 == 0) {
            z7eVar.translate_to_lang = fcf.J(this.m2);
            afb afbVar = this.o2;
            if (afbVar != null) {
                rxbVar = hci.b(afbVar);
            } else {
                rxb rxbVar2 = new rxb();
                rxbVar2.tone = null;
                rxbVar = rxbVar2;
            }
            z7eVar.tone = rxbVar;
            z7eVar.emojify = this.p2;
        } else if (selectedTab3 == 1) {
            afb selectedTone = this.t2.getSelectedTone();
            if (selectedTone instanceof t0) {
                txb txbVar = new txb();
                txbVar.custom_prompt = TextUtils.isEmpty(this.E2) ? "" : this.E2;
                z7eVar.tone = txbVar;
            } else if (selectedTone instanceof cfb) {
                sxb sxbVar = new sxb();
                cfb cfbVar = (cfb) selectedTone;
                sxbVar.id = cfbVar.id;
                sxbVar.access_hash = cfbVar.access_hash;
                z7eVar.tone = sxbVar;
            } else if (selectedTone instanceof dfb) {
                rxb rxbVar3 = new rxb();
                rxbVar3.tone = ((dfb) selectedTone).tone;
                z7eVar.tone = rxbVar3;
            }
            z7eVar.emojify = this.p2;
        } else if (selectedTab3 == 2) {
            z7eVar.proofread = true;
        }
        z7e z7eVar2 = this.Y2[selectedTab3];
        if (z7eVar2 != null && z7eVar2.proofread == z7eVar.proofread && z7eVar2.emojify == z7eVar.emojify && hci.a(z7eVar2.tone, z7eVar.tone) && TextUtils.equals(z7eVar2.translate_to_lang, z7eVar.translate_to_lang)) {
            return;
        }
        if (z7eVar.emojify || z7eVar.proofread || z7eVar.tone != null || z7eVar.translate_to_lang != null) {
            this.W2 = true;
            this.F2 = false;
            p1(true);
            nka titleTextView2 = kz0Var.getTitleTextView();
            titleTextView2.i(this.O2);
            this.O2.start();
            if (selectedTab3 == 0) {
                this.T1 = true;
            } else if (selectedTab3 == 1) {
                this.W1 = true;
            } else if (selectedTab3 == 2) {
                this.Z1 = true;
            }
            this.V2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(z7eVar, new mc(b), new e((Object) this, (Object) titleTextView2, selectedTab3, (Object) z7eVar, (byte) 1));
            this.P2.O(true);
        }
    }

    public final void i1(int i, int i2, boolean z) {
        if (this.i2 != null) {
            prc b1 = b1();
            if (b1 != null) {
                this.i2.a(b1, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
                return;
            }
            return;
        }
        if (this.h2 == null || c1() == null) {
            return;
        }
        this.h2.a(c1(), Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
    }

    public final void j1(long j, boolean z, ujf ujfVar) {
        this.f2 = j;
        this.g2 = z;
        this.h2 = ujfVar;
        if (this.R2 != null) {
            return;
        }
        h0 h0Var = new h0(21, this.K0, getContext(), false);
        this.R2 = h0Var;
        Switch checkBox = h0Var.getCheckBox();
        int i = eve.G6;
        int i2 = eve.xi;
        int i3 = eve.X5;
        checkBox.d(i, i2, i3, i3);
        this.R2.setBackground(eve.d0(eve.u0(eve.d6, this.K0), 2, -1));
        this.R2.setOnClickListener(new b(this, (byte) 8));
    }

    public final void k1(prc prcVar) {
        this.S1 = prcVar;
        Pattern pattern = q06.a;
        StringBuilder sb = new StringBuilder();
        byte b = 0;
        for (int i = 0; i < prcVar.blocks.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            Y0(prcVar.blocks.get(i), sb);
        }
        q06.b(sb.toString(), new c(this, b), new v83((byte) 1), false);
        r1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1(CharSequence charSequence) {
        String str;
        byte b = 1;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.toString());
            Class[] clsArr = {vte.class, uj2.class, goa.class, gff.class, fff.class, cff.class, dff.class, zo4.class, bff.class, aff.class, pn.class};
            int i = 0;
            for (int i2 = 11; i < i2; i2 = 11) {
                for (Object obj : spanned.getSpans(0, spanned.length(), clsArr[i])) {
                    spannableStringBuilder.setSpan(obj, spanned.getSpanStart(obj), spanned.getSpanEnd(obj), 33);
                }
                i++;
            }
            str = spannableStringBuilder;
        } else {
            str = charSequence.toString();
        }
        this.R1 = str;
        Pattern pattern = q06.a;
        q06.b(charSequence.toString(), new c(this, b), new v83((byte) 2), false);
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            int u0 = eve.u0(eve.U6, this.K0);
            if (u0 != this.Z2) {
                this.Z2 = u0;
                p0(u0);
                this.y2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void m1(afb afbVar) {
        this.o2 = afbVar;
        this.n2 = (afbVar == null || TextUtils.isEmpty(afbVar.title)) ? null : afbVar.title;
        W0();
        h1();
        this.P2.O(true);
    }

    public final void o1() {
        SpannableStringBuilder spannableStringBuilder;
        float f;
        if (d1()) {
            pd b = qd.b(this.a, this.f2);
            pd X0 = X0();
            if (b != null && X0 != null && (b.f != X0.f || b.a != X0.a || b.b != X0.b || !TextUtils.equals(b.c, X0.c) || !hci.a(qd.d(b.d), qd.d(X0.d)) || !TextUtils.equals(b.e, X0.e))) {
                qd.e(this.a, this.f2, X0);
                tv1 tv1Var = this.S2;
                if (tv1Var != null) {
                    tv1Var.run();
                }
                b = X0;
            }
            byte b2 = 0;
            boolean z = b != null;
            if (z) {
                X0 = b;
            }
            h0 h0Var = this.R2;
            if (!h0Var.O) {
                h0Var.O = true;
                h0Var.g("Always use in this chat", "", false, false, false);
            }
            if (X0 != null) {
                if (this.U2 == null) {
                    this.U2 = new i0();
                }
                spannableStringBuilder = new SpannableStringBuilder("→");
                spannableStringBuilder.setSpan(this.U2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) X0.e);
            } else {
                spannableStringBuilder = null;
            }
            h0 h0Var2 = this.R2;
            boolean z2 = h0Var2.isLaidOut() && this.R2.isAttachedToWindow();
            if (spannableStringBuilder != null) {
                h0Var2.getValueTextView().setText(spannableStringBuilder);
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (h0Var2.Q != f || (h0Var2.R == null && h0Var2.P != f)) {
                h0Var2.Q = f;
                ValueAnimator valueAnimator = h0Var2.R;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    h0Var2.R.cancel();
                    h0Var2.R = null;
                }
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(h0Var2.P, f);
                    h0Var2.R = ofFloat;
                    ofFloat.addUpdateListener(new f0(h0Var2, b2));
                    h0Var2.R.addListener(new g0(h0Var2, (byte) 0));
                    h0Var2.R.setDuration(240L);
                    h0Var2.R.setInterpolator(q33.h);
                    h0Var2.R.start();
                } else {
                    h0Var2.P = f;
                    h0Var2.requestLayout();
                }
            }
            this.R2.setChecked(z);
        }
    }

    public final void p1(boolean z) {
        boolean z2 = this.F2;
        byte b = 2;
        byte b2 = 1;
        e61 e61Var = this.A2;
        if (z2) {
            e61Var.setText(md6.M0(2131747363, null));
            e61Var.setOnClickListener(new b(this, r4));
        } else {
            z0 z0Var = this.s2;
            if ((z0Var != null ? z0Var.getSelectedTab() : 0) == 1 && (this.t2.getSelectedTone() instanceof t0) && !TextUtils.equals(this.w2.getText().toString(), this.E2)) {
                e61Var.setText(md6.M0(2131754012, null));
                e61Var.setOnClickListener(new b(this, b2));
            } else if (this.e2 == null && this.d2 == null) {
                e61Var.setText(md6.M0(2131747363, null));
                e61Var.setOnClickListener(new b(this, (byte) 3));
            } else {
                e61Var.setText(md6.M0(2131754999, null));
                e61Var.setOnClickListener(new b(this, b));
            }
        }
        boolean z3 = this.W2;
        xhf xhfVar = this.K2;
        if (xhfVar != null) {
            pm.r(xhfVar);
            this.K2 = null;
        }
        if (z3 != this.I2) {
            long max = z3 ? 150L : Math.max(0L, 300 - (SystemClock.uptimeMillis() - this.J2));
            xhf xhfVar2 = new xhf(this, z3, b2);
            this.K2 = xhfVar2;
            if (max <= 0) {
                xhfVar2.run();
            } else {
                pm.i3(xhfVar2, max);
            }
        }
        if (z && this.H2 == this.G2) {
            return;
        }
        boolean z4 = this.G2;
        this.H2 = z4;
        e61 e61Var2 = this.z2;
        LinearLayout linearLayout = this.y2;
        if (!z) {
            e61Var2.setVisibility(z4 ? 0 : 8);
            e61Var2.setAlpha(this.G2 ? 1.0f : 0.0f);
            linearLayout.setVisibility(this.G2 ? (byte) 8 : (byte) 0);
            linearLayout.setAlpha(this.G2 ? 0.0f : 1.0f);
            return;
        }
        e61Var2.setVisibility(0);
        linearLayout.setVisibility(0);
        ViewPropertyAnimator alpha = e61Var2.animate().alpha(this.G2 ? 1.0f : 0.0f);
        q33 q33Var = q33.h;
        alpha.setInterpolator(q33Var).setDuration(320L).withEndAction(new a(this, b2)).start();
        linearLayout.animate().alpha(this.G2 ? 0.0f : 1.0f).setInterpolator(q33Var).setDuration(320L).withEndAction(new a(this, b)).start();
    }

    public final void q1() {
        String str = this.E2;
        qu3 qu3Var = this.w2;
        boolean equals = TextUtils.equals(str, qu3Var.d.getText().toString());
        boolean z = !equals;
        if (this.D2 == z) {
            return;
        }
        ViewPropertyAnimator animate = qu3Var.d.animate();
        this.D2 = z;
        qm8.t(animate, !equals ? 1.0f : 0.5f, 320L);
        this.P2.O(true);
    }

    public final void r1() {
        z0 z0Var = this.t2;
        afb selectedTone = z0Var.getSelectedTone();
        z0Var.c.removeAllViews();
        byte b = 0;
        if (e1()) {
            z0Var.b(new t0(), new g(this, b));
        }
        z0Var.b(null, new g(this, b));
        ArrayList arrayList = this.q2.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z0Var.b((afb) obj, new g(this, b));
        }
        if (selectedTone != z0Var.getSelectedTone()) {
            z0Var.d(null, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        String str;
        z0 z0Var;
        super.show();
        kz0 kz0Var = this.n1;
        if (kz0Var != null) {
            kz0Var.setTitle(F0());
        }
        int i = (this.g2 || (this.i2 == null && this.h2 == null)) ? 8 : 0;
        e61 e61Var = this.B2;
        e61Var.setVisibility(i);
        String str2 = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131745163, null));
        jm2 jm2Var = new jm2(this.g2 ? R.drawable.filled_profile_edit_24 : R.drawable.send_plane_24, 0);
        jm2Var.s = pm.M(1.0f);
        spannableStringBuilder.setSpan(jm2Var, 0, spannableStringBuilder.length(), 33);
        e61Var.setText(spannableStringBuilder);
        if (!this.T2 && d1()) {
            this.T2 = true;
            pd b = qd.b(this.a, this.f2);
            if (b != null) {
                int i2 = b.f;
                z0 z0Var2 = this.s2;
                if (i2 == 1) {
                    afb a = qd.a(this.a, b.d);
                    if (a != null && (z0Var = this.t2) != null) {
                        this.p2 = b.b;
                        z0Var2.c(1, false);
                        z0Var.d(a, false);
                    }
                } else if (i2 == 0 && (str = b.c) != null) {
                    this.p2 = b.b;
                    this.m2 = str;
                    afb a2 = qd.a(this.a, b.d);
                    this.o2 = a2;
                    if (a2 != null && !TextUtils.isEmpty(a2.title)) {
                        str2 = this.o2.title;
                    }
                    this.n2 = str2;
                    z0Var2.c(0, false);
                } else if (i2 == 2) {
                    z0Var2.c(2, false);
                }
            }
        }
        this.P2.O(false);
        h1();
        p1(true);
    }
}

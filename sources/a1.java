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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a1 extends sz0 implements ss7 {
    public final k61 A2;
    public final k61 B2;
    public final FrameLayout C2;
    public boolean D2;
    public String E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public long J2;
    public yhf K2;
    public final int[] L2;
    public final int[] M2;
    public String N2;
    public a79 O2;
    public kgf P2;
    public boolean Q2;
    public CharSequence R1;
    public h0 R2;
    public trc S1;
    public fw1 S2;
    public boolean T1;
    public boolean T2;
    public CharSequence U1;
    public i0 U2;
    public trc V1;
    public int V2;
    public boolean W1;
    public boolean W2;
    public CharSequence X1;
    public final t7e[] X2;
    public trc Y1;
    public final u7e[] Y2;
    public boolean Z1;
    public int Z2;
    public CharSequence a2;
    public trc b2;
    public CharSequence c2;
    public yjf d2;
    public yjf e2;
    public long f2;
    public boolean g2;
    public vjf h2;
    public kw1 i2;
    public final boolean[] j2;
    public final boolean[] k2;
    public String l2;
    public String m2;
    public String n2;
    public ikb o2;
    public boolean p2;
    public final td q2;
    public final FrameLayout r2;
    public final z0 s2;
    public final z0 t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public final zv3 w2;
    public wj5 x2;
    public final LinearLayout y2;
    public final k61 z2;

    public a1(Context context, wue wueVar) {
        super(context, null, true, true, 2, wueVar);
        this.j2 = new boolean[1];
        this.k2 = new boolean[1];
        this.L2 = new int[2];
        this.M2 = new int[2];
        this.Q2 = true;
        this.V2 = -1;
        byte b = 3;
        this.X2 = new t7e[3];
        this.Y2 = new u7e[3];
        td U1 = gg7.w1(this.a).U1();
        this.q2 = U1;
        U1.b();
        U1.d = true;
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = ave.A6;
        bwe.s(imageView, i, wueVar, PorterDuff.Mode.SRC_ATOP);
        rq9 d0 = ave.d0(ave.q1(0.1f, ave.u0(i, this.K0)), 1, -1);
        xve K = bwe.K(0.1f, i);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, K, wueVar);
        this.n1.addView(imageView, g2i.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        u8i.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r2 = frameLayout;
        z0 z0Var = new z0(this.a, 0, wueVar, context, false);
        this.s2 = z0Var;
        z0Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        int M = pm.M(28.0f);
        int i2 = ave.X5;
        ShapeDrawable Z = ave.Z(M, ave.u0(i2, wueVar));
        xve M2 = bwe.M(i2);
        z0Var.setBackground(Z);
        bwe.j(z0Var, Z, M2, null, wueVar);
        z0Var.setRoundRadius(28);
        z0Var.a(R.drawable.outline_ai_translate2, rf6.M0(2131754959, null), new g(this, b));
        z0Var.a(R.drawable.menu_rewrite, rf6.M0(2131754960, null), new g(this, b));
        z0Var.a(R.drawable.menu_proofread, rf6.M0(2131754961, null), new g(this, b));
        z0Var.c(1, true);
        frameLayout.addView(z0Var, g2i.d(-1, -1.0f, ws7.D1, 12.0f, 0.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v2 = frameLayout2;
        zv3 zv3Var = new zv3(context, rf6.M0(2131754011, null), true, false, gg7.w1(this.a).r4.j0.f(), wueVar);
        this.w2 = zv3Var;
        yv3 yv3Var = zv3Var.d;
        yv3Var.setImeOptions(6);
        yv3Var.setMaxLines(5);
        ShapeDrawable Z2 = ave.Z(pm.M(20.0f), ave.u0(i2, wueVar));
        xve M3 = bwe.M(i2);
        zv3Var.setBackground(Z2);
        bwe.j(zv3Var, Z2, M3, null, wueVar);
        byte b2 = 0;
        yv3Var.addTextChangedListener(new u(this, b2));
        frameLayout2.addView(zv3Var, g2i.c(-2.0f, -1));
        frameLayout2.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
        yv3Var.setPadding(pm.M(11.0f), pm.M(15.0f), pm.M(53.0f), pm.M(15.0f));
        z0 z0Var2 = new z0(this.a, 0, wueVar, context, true);
        this.t2 = z0Var2;
        z0Var2.setDivider(true);
        z0Var2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        z0Var2.setRoundRadius(12);
        z0Var2.w = new q(this, wueVar, context, b2);
        r1();
        z0Var2.c(-1, true);
        String D0 = paf.D0();
        this.m2 = D0;
        if (D0 == null) {
            this.m2 = ecf.l();
        }
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        this.t1 = 0.35f;
        int i3 = ave.U6;
        o0(ave.u0(i3, this.K0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(12.0f));
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, ave.u0(i3, this.K0)), ave.u0(i3, this.K0), ave.u0(i3, this.K0)}));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.setRoundRadius(24);
        this.A2 = k61Var;
        k61Var.setScaleLoading(true);
        linearLayout.addView(k61Var, g2i.p(-1, 48, 1.0f, ws7.D1));
        k61 i4 = loa.i(24, wueVar, context, true);
        this.B2 = i4;
        i4.setOnClickListener(new b(this, (byte) 10));
        i4.setOnLongClickListener(new r(this, wueVar, context, b2));
        linearLayout.addView(i4, g2i.t(48, 48, 5, 10, 0, 0, 0));
        k61 i5 = loa.i(24, wueVar, context, true);
        this.z2 = i5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131754988, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "x50");
        spannableStringBuilder.setSpan(new s0(), length, spannableStringBuilder.length(), 33);
        i5.setText(spannableStringBuilder);
        i5.setOnClickListener(new s(this, wueVar, b2));
        FrameLayout.LayoutParams e = g2i.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(linearLayout, e);
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, 80, 12.0f, 6.0f, 12.0f, 12.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(i5, d);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.C2 = frameLayout3;
        FrameLayout.LayoutParams d2 = g2i.d(-1, 200.0f, 80, 0.0f, 0.0f, 0.0f, 60.0f);
        int i10 = d2.leftMargin;
        int i11 = this.v0;
        d2.leftMargin = i10 + i11;
        d2.rightMargin += i11;
        this.b.addView(frameLayout3, d2);
        p1(false);
        rb9 rb9Var = this.m1;
        int i12 = this.v0;
        rb9Var.setPadding(i12, 0, i12, pm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, b2));
        this.H1 = true;
        w wVar = new w(this);
        wVar.m = false;
        wVar.C = false;
        wVar.o(t43.h);
        wVar.n(300L);
        this.m1.setItemAnimator(wVar);
        this.m1.setOnScrollListener(new x(this, b2));
        this.P2.O(false);
        pm.h3(new a(this, b2));
        ws7.f(this.a).b(this, ws7.f4);
    }

    public static void Y0(wjc wjcVar, StringBuilder sb) {
        if ((wjcVar instanceof wkc) || (wjcVar instanceof xkc) || (wjcVar instanceof ykc) || (wjcVar instanceof zkc) || (wjcVar instanceof alc) || (wjcVar instanceof blc) || (wjcVar instanceof ilc) || (wjcVar instanceof llc) || (wjcVar instanceof tkc)) {
            Z0(wjcVar.text, sb);
            return;
        }
        if ((wjcVar instanceof elc) || (wjcVar instanceof zjc) || (wjcVar instanceof okc) || (wjcVar instanceof wlc) || (wjcVar instanceof jlc) || (wjcVar instanceof olc) || (wjcVar instanceof jkc)) {
            ylc ylcVar = wjcVar.caption;
            if (ylcVar != null) {
                Z0(ylcVar.text, sb);
                return;
            }
            return;
        }
        if (wjcVar instanceof slc) {
            urc urcVar = ((slc) wjcVar).title;
            if (urcVar != null) {
                Z0(urcVar, sb);
                return;
            }
            return;
        }
        if (wjcVar instanceof dlc) {
            dlc dlcVar = (dlc) wjcVar;
            for (int i = 0; i < dlcVar.items.size(); i++) {
                if (i > 0) {
                    sb.append("\n");
                }
                zlc zlcVar = dlcVar.items.get(i);
                if (zlcVar instanceof cmc) {
                    Z0(((cmc) zlcVar).text, sb);
                } else if (zlcVar instanceof amc) {
                    ArrayList<wjc> arrayList = ((amc) zlcVar).blocks;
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
        if (wjcVar instanceof glc) {
            glc glcVar = (glc) wjcVar;
            for (int i3 = 0; i3 < glcVar.items.size(); i3++) {
                if (i3 > 0) {
                    sb.append("\n");
                }
                emc emcVar = glcVar.items.get(i3);
                if (emcVar instanceof hmc) {
                    Z0(((hmc) emcVar).text, sb);
                } else if (emcVar instanceof fmc) {
                    ArrayList<wjc> arrayList2 = ((fmc) emcVar).blocks;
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

    public static void Z0(urc urcVar, StringBuilder sb) {
        if (urcVar instanceof ssc) {
            sb.append(((ssc) urcVar).text_plain);
            return;
        }
        if (!(urcVar instanceof dsc)) {
            if (urcVar != null) {
                Z0(urcVar.text, sb);
            }
        } else {
            dsc dscVar = (dsc) urcVar;
            for (int i = 0; i < dscVar.texts.size(); i++) {
                Z0(dscVar.texts.get(i), sb);
            }
        }
    }

    public static void a1(wjc wjcVar, SpannableStringBuilder spannableStringBuilder) {
        if ((wjcVar instanceof wkc) || (wjcVar instanceof xkc) || (wjcVar instanceof ykc) || (wjcVar instanceof zkc) || (wjcVar instanceof alc) || (wjcVar instanceof blc) || (wjcVar instanceof ilc) || (wjcVar instanceof llc) || (wjcVar instanceof tkc)) {
            spannableStringBuilder.append((CharSequence) eq9.r(wjcVar.text, wjcVar, true));
            return;
        }
        if ((wjcVar instanceof elc) || (wjcVar instanceof zjc) || (wjcVar instanceof okc) || (wjcVar instanceof wlc) || (wjcVar instanceof jlc) || (wjcVar instanceof olc) || (wjcVar instanceof jkc)) {
            ylc ylcVar = wjcVar.caption;
            if (ylcVar != null) {
                spannableStringBuilder.append((CharSequence) eq9.r(ylcVar.text, null, true));
                return;
            }
            return;
        }
        if (wjcVar instanceof slc) {
            urc urcVar = ((slc) wjcVar).title;
            if (urcVar != null) {
                spannableStringBuilder.append((CharSequence) eq9.r(urcVar, null, true));
                return;
            }
            return;
        }
        if (wjcVar instanceof dlc) {
            dlc dlcVar = (dlc) wjcVar;
            for (int i = 0; i < dlcVar.items.size(); i++) {
                if (i > 0) {
                    spannableStringBuilder.append("\n");
                }
                zlc zlcVar = dlcVar.items.get(i);
                if (zlcVar instanceof cmc) {
                    spannableStringBuilder.append((CharSequence) eq9.r(((cmc) zlcVar).text, null, true));
                } else if (zlcVar instanceof amc) {
                    ArrayList<wjc> arrayList = ((amc) zlcVar).blocks;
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
        if (wjcVar instanceof glc) {
            glc glcVar = (glc) wjcVar;
            for (int i3 = 0; i3 < glcVar.items.size(); i3++) {
                if (i3 > 0) {
                    spannableStringBuilder.append("\n");
                }
                emc emcVar = glcVar.items.get(i3);
                if (emcVar instanceof hmc) {
                    spannableStringBuilder.append((CharSequence) eq9.r(((hmc) emcVar).text, null, true));
                } else if (emcVar instanceof fmc) {
                    ArrayList<wjc> arrayList2 = ((fmc) emcVar).blocks;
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

    public static void n1(j41 j41Var, int i) {
        if (j41Var.X() == null) {
            return;
        }
        us usVar = gg7.w1(i).r4;
        boolean p = zhf.h(i).p();
        j41Var.I(!p ? R.raw.star_premium_2 : R.raw.error, rf6.M0(2131754973, null), pm.S2(!p ? rf6.a0(null, null, 2131754974, Integer.valueOf(usVar.k0.f()), Integer.valueOf(usVar.l0.f())) : rf6.a0(null, null, 2131754975, Integer.valueOf(usVar.l0.f())), -1, 0, new h(j41Var, (byte) 0), null)).j();
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new d(this, (byte) 0), this.K0);
        this.P2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        if (this.N2 == null) {
            this.N2 = rf6.M0(2131755003, null);
            a79 a79Var = new a79(R.raw.emoji_stars, pm.M(24.0f), pm.M(24.0f));
            this.O2 = a79Var;
            a79Var.F(true);
            this.O2.G(1);
        }
        return this.N2;
    }

    @Override // sz0
    public final void H0(float f) {
        float f2 = 1.0f - f;
        ImageView imageView = this.u2;
        imageView.setAlpha(f2);
        imageView.setScaleX(pm.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(pm.V1(0.6f, 1.0f, f2));
    }

    public final void U0(wx5 wx5Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = ave.y8;
        int i2 = ave.z8;
        c8 c8Var = new c8(1, this.K0, getContext(), false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(ave.u0(i, this.K0), ave.u0(i2, this.K0));
        c8Var.setSelectorColor(ave.q1(0.12f, ave.u0(i, this.K0)));
        c8Var.setOnClickListener(new o(wx5Var, z, runnable, (byte) 0));
        linearLayout.addView(c8Var, g2i.o(-1, -2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [lzb] */
    public final t7e V0(int i) {
        mzb mzbVar;
        t7e t7eVar = new t7e();
        if (i == 0) {
            t7eVar.translate_to_lang = ecf.J(this.m2);
            ikb ikbVar = this.o2;
            if (ikbVar != null) {
                mzbVar = kbi.b(ikbVar);
            } else {
                mzb mzbVar2 = new mzb();
                mzbVar2.tone = null;
                mzbVar = mzbVar2;
            }
            t7eVar.tone = mzbVar;
            t7eVar.emojify = this.p2;
            return t7eVar;
        }
        if (i != 1) {
            if (i == 2) {
                t7eVar.proofread = true;
            }
            return t7eVar;
        }
        ikb selectedTone = this.t2.getSelectedTone();
        if (selectedTone instanceof t0) {
            ozb ozbVar = new ozb();
            ozbVar.custom_prompt = TextUtils.isEmpty(this.E2) ? "" : this.E2;
            t7eVar.tone = ozbVar;
        } else if (selectedTone instanceof kkb) {
            nzb nzbVar = new nzb();
            kkb kkbVar = (kkb) selectedTone;
            nzbVar.id = kkbVar.id;
            nzbVar.access_hash = kkbVar.access_hash;
            t7eVar.tone = nzbVar;
        } else if (selectedTone instanceof lkb) {
            mzb mzbVar3 = new mzb();
            mzbVar3.tone = ((lkb) selectedTone).tone;
            t7eVar.tone = mzbVar3;
        }
        t7eVar.emojify = this.p2;
        return t7eVar;
    }

    public final void W0() {
        if (this.V2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.V2, true);
            this.V2 = -1;
        }
        this.W2 = false;
        kpa titleTextView = this.n1.getTitleTextView();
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
        t7e V0 = V0(selectedTab);
        boolean z = V0.proofread;
        if (!z && V0.translate_to_lang == null && V0.tone == null) {
            return null;
        }
        lzb lzbVar = V0.tone;
        if (lzbVar instanceof ozb) {
            return null;
        }
        pd pdVar = new pd();
        pdVar.f = selectedTab;
        pdVar.a = z;
        pdVar.b = V0.emojify;
        pdVar.c = V0.translate_to_lang;
        pdVar.d = lzbVar;
        if (selectedTab == 0) {
            String A0 = paf.A0(paf.H0(this.m2, null, null));
            if (this.n2 != null) {
                A0 = zo6.q(this.n2, " ", A0, new StringBuilder());
            }
            pdVar.e = A0;
        } else if (selectedTab == 1) {
            ikb selectedTone = this.t2.getSelectedTone();
            pdVar.e = ((selectedTone instanceof t0) || selectedTone == null || TextUtils.isEmpty(selectedTone.title)) ? rf6.M0(2131754960, null) : selectedTone.title;
        } else {
            pdVar.e = rf6.M0(2131754961, null);
        }
        if (pdVar.b) {
            pdVar.e = c50.k(new StringBuilder(), pdVar.e, " + Emoji");
        }
        return pdVar;
    }

    @Override // sz0, sy0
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

    public final trc b1() {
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
        trc trcVar = this.Y1;
        return trcVar == null ? this.S1 : trcVar;
    }

    public final CharSequence c1() {
        if (e1()) {
            trc b1 = b1();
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

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.f4) {
            r1();
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        ws7.f(this.a).n(this, ws7.f4);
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
                rb9 rb9Var = this.m1;
                if (i >= rb9Var.getChildCount()) {
                    view = null;
                    break;
                }
                view = rb9Var.getChildAt(i);
                aff G = this.P2.G(RecyclerView.U(view) - 1);
                if (G != null && G.c == this.t2) {
                    break;
                } else {
                    i++;
                }
            }
            wj5 wj5Var = this.x2;
            if (view == null) {
                if (!z) {
                    wj5Var.setVisibility(4);
                    return;
                } else {
                    wj5Var.setVisibility(4);
                    this.x2.f(true);
                    return;
                }
            }
            wj5Var.setVisibility(0);
            view.getLocationInWindow(this.L2);
            ((View) this.x2.getParent()).getLocationInWindow(this.M2);
            float scaleY = (view.getScaleY() * view.getHeight()) + (r7[1] - r1[1]);
            if (Math.abs(this.x2.getTranslationY() - scaleY) > 0.5f) {
                this.x2.setTranslationY(scaleY);
            }
        }
    }

    public final aff g1(int i, trc trcVar, boolean z) {
        if (trcVar == null) {
            trcVar = this.S1;
        }
        int i2 = wn9.b;
        aff M = aff.M(wn9.class);
        M.H = trcVar;
        M.d = i;
        M.e = z;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [lzb] */
    public final void h1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        mzb mzbVar;
        o1();
        boolean e1 = e1();
        pz0 pz0Var = this.n1;
        z0 z0Var = this.s2;
        byte b = 0;
        if (!e1) {
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            CharSequence[] charSequenceArr = {this.R1};
            tL_textWithEntities.entities = cw6.e0(this.a).Z(charSequenceArr, true, true);
            CharSequence charSequence4 = charSequenceArr[0];
            tL_textWithEntities.text = charSequence4 != null ? charSequence4.toString() : "";
            int selectedTab = z0Var.getSelectedTab();
            t7e V0 = V0(selectedTab);
            V0.text = tL_textWithEntities;
            t7e t7eVar = this.X2[selectedTab];
            if (t7eVar != null && t7eVar.proofread == V0.proofread && t7eVar.emojify == V0.emojify && kbi.a(t7eVar.tone, V0.tone) && TextUtils.equals(t7eVar.translate_to_lang, V0.translate_to_lang)) {
                return;
            }
            if (V0.emojify || V0.proofread || V0.tone != null || V0.translate_to_lang != null) {
                this.W2 = true;
                this.F2 = false;
                p1(true);
                kpa titleTextView = pz0Var.getTitleTextView();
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
                int b2 = o3i.b(new StaticLayout(charSequence6, textPaint, (M - i) - i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount(), 1, 10);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < b2; i2++) {
                    if (i2 > 0) {
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                    int M2 = pm.M((int) (Math.random() * 50.0d));
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) rf6.M0(2131748415, null));
                    je6 je6Var = new je6(null, M2, 0, null);
                    je6Var.f = pm.M(6.0f);
                    je6Var.h = 0.5f;
                    je6Var.n = true;
                    spannableStringBuilder.setSpan(je6Var, length, spannableStringBuilder.length(), 33);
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
        u7e u7eVar = new u7e();
        trc trcVar = this.S1;
        x5c x5cVar = new x5c();
        if (trcVar != null) {
            x5cVar.rtl = trcVar.rtl;
            x5cVar.blocks = new ArrayList<>(trcVar.blocks.size());
            for (int i3 = 0; i3 < trcVar.blocks.size(); i3++) {
                x5cVar.blocks.add(hba.x0(trcVar.blocks.get(i3)));
            }
            ArrayList<TLRPC.Photo> arrayList = trcVar.photos;
            if (arrayList != null && !arrayList.isEmpty()) {
                x5cVar.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList2 = trcVar.photos;
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    TLRPC.Photo photo = arrayList2.get(i4);
                    i4++;
                    TLRPC.Photo photo2 = photo;
                    x4c x4cVar = new x4c((byte) 0);
                    x4cVar.id = photo2.id;
                    x4cVar.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    x4cVar.file_reference = bArr;
                    x5cVar.photos.add(x4cVar);
                }
            }
            ArrayList<TLRPC.Document> arrayList3 = trcVar.documents;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                x5cVar.flags |= 8;
                ArrayList<TLRPC.Document> arrayList4 = trcVar.documents;
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    TLRPC.Document document = arrayList4.get(i5);
                    i5++;
                    TLRPC.Document document2 = document;
                    d1c d1cVar = new d1c((byte) 0);
                    d1cVar.id = document2.id;
                    d1cVar.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    d1cVar.file_reference = bArr2;
                    x5cVar.documents.add(d1cVar);
                }
            }
        }
        u7eVar.text = x5cVar;
        if (selectedTab3 == 0) {
            u7eVar.translate_to_lang = ecf.J(this.m2);
            ikb ikbVar = this.o2;
            if (ikbVar != null) {
                mzbVar = kbi.b(ikbVar);
            } else {
                mzb mzbVar2 = new mzb();
                mzbVar2.tone = null;
                mzbVar = mzbVar2;
            }
            u7eVar.tone = mzbVar;
            u7eVar.emojify = this.p2;
        } else if (selectedTab3 == 1) {
            ikb selectedTone = this.t2.getSelectedTone();
            if (selectedTone instanceof t0) {
                ozb ozbVar = new ozb();
                ozbVar.custom_prompt = TextUtils.isEmpty(this.E2) ? "" : this.E2;
                u7eVar.tone = ozbVar;
            } else if (selectedTone instanceof kkb) {
                nzb nzbVar = new nzb();
                kkb kkbVar = (kkb) selectedTone;
                nzbVar.id = kkbVar.id;
                nzbVar.access_hash = kkbVar.access_hash;
                u7eVar.tone = nzbVar;
            } else if (selectedTone instanceof lkb) {
                mzb mzbVar3 = new mzb();
                mzbVar3.tone = ((lkb) selectedTone).tone;
                u7eVar.tone = mzbVar3;
            }
            u7eVar.emojify = this.p2;
        } else if (selectedTab3 == 2) {
            u7eVar.proofread = true;
        }
        u7e u7eVar2 = this.Y2[selectedTab3];
        if (u7eVar2 != null && u7eVar2.proofread == u7eVar.proofread && u7eVar2.emojify == u7eVar.emojify && kbi.a(u7eVar2.tone, u7eVar.tone) && TextUtils.equals(u7eVar2.translate_to_lang, u7eVar.translate_to_lang)) {
            return;
        }
        if (u7eVar.emojify || u7eVar.proofread || u7eVar.tone != null || u7eVar.translate_to_lang != null) {
            this.W2 = true;
            this.F2 = false;
            p1(true);
            kpa titleTextView2 = pz0Var.getTitleTextView();
            titleTextView2.i(this.O2);
            this.O2.start();
            if (selectedTab3 == 0) {
                this.T1 = true;
            } else if (selectedTab3 == 1) {
                this.W1 = true;
            } else if (selectedTab3 == 2) {
                this.Z1 = true;
            }
            this.V2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(u7eVar, new mc(b), new e((Object) this, (Object) titleTextView2, selectedTab3, (Object) u7eVar, (byte) 1));
            this.P2.O(true);
        }
    }

    public final void i1(int i, int i2, boolean z) {
        if (this.i2 != null) {
            trc b1 = b1();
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

    public final void j1(long j, boolean z, vjf vjfVar) {
        this.f2 = j;
        this.g2 = z;
        this.h2 = vjfVar;
        if (this.R2 != null) {
            return;
        }
        h0 h0Var = new h0(21, this.K0, getContext(), false);
        this.R2 = h0Var;
        Switch checkBox = h0Var.getCheckBox();
        int i = ave.G6;
        int i2 = ave.xi;
        int i3 = ave.X5;
        checkBox.d(i, i2, i3, i3);
        this.R2.setBackground(ave.d0(ave.u0(ave.d6, this.K0), 2, -1));
        this.R2.setOnClickListener(new b(this, (byte) 8));
    }

    public final void k1(trc trcVar) {
        this.S1 = trcVar;
        Pattern pattern = t26.a;
        StringBuilder sb = new StringBuilder();
        byte b = 0;
        for (int i = 0; i < trcVar.blocks.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            Y0(trcVar.blocks.get(i), sb);
        }
        t26.b(sb.toString(), new c(this, b), new aa3((byte) 1), false);
        r1();
    }

    @Override // sy0
    public final void l0() {
        try {
            super.l0();
            int u0 = ave.u0(ave.U6, this.K0);
            if (u0 != this.Z2) {
                this.Z2 = u0;
                o0(u0);
                this.y2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1(CharSequence charSequence) {
        String str;
        byte b = 1;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.toString());
            Class[] clsArr = {rte.class, qk2.class, cta.class, hff.class, gff.class, dff.class, eff.class, tq4.class, cff.class, bff.class, pn.class};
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
        Pattern pattern = t26.a;
        t26.b(charSequence.toString(), new c(this, b), new aa3((byte) 2), false);
    }

    public final void m1(ikb ikbVar) {
        this.o2 = ikbVar;
        this.n2 = (ikbVar == null || TextUtils.isEmpty(ikbVar.title)) ? null : ikbVar.title;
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
            if (b != null && X0 != null && (b.f != X0.f || b.a != X0.a || b.b != X0.b || !TextUtils.equals(b.c, X0.c) || !kbi.a(qd.d(b.d), qd.d(X0.d)) || !TextUtils.equals(b.e, X0.e))) {
                qd.e(this.a, this.f2, X0);
                fw1 fw1Var = this.S2;
                if (fw1Var != null) {
                    fw1Var.run();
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
                    h0Var2.R.setInterpolator(t43.h);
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
        k61 k61Var = this.A2;
        if (z2) {
            k61Var.setText(rf6.M0(2131747363, null));
            k61Var.setOnClickListener(new b(this, r4));
        } else {
            z0 z0Var = this.s2;
            if ((z0Var != null ? z0Var.getSelectedTab() : 0) == 1 && (this.t2.getSelectedTone() instanceof t0) && !TextUtils.equals(this.w2.getText().toString(), this.E2)) {
                k61Var.setText(rf6.M0(2131754012, null));
                k61Var.setOnClickListener(new b(this, b2));
            } else if (this.e2 == null && this.d2 == null) {
                k61Var.setText(rf6.M0(2131747363, null));
                k61Var.setOnClickListener(new b(this, (byte) 3));
            } else {
                k61Var.setText(rf6.M0(2131754999, null));
                k61Var.setOnClickListener(new b(this, b));
            }
        }
        boolean z3 = this.W2;
        yhf yhfVar = this.K2;
        if (yhfVar != null) {
            pm.r(yhfVar);
            this.K2 = null;
        }
        if (z3 != this.I2) {
            long max = z3 ? 150L : Math.max(0L, 300 - (SystemClock.uptimeMillis() - this.J2));
            yhf yhfVar2 = new yhf(this, z3, b2);
            this.K2 = yhfVar2;
            if (max <= 0) {
                yhfVar2.run();
            } else {
                pm.i3(yhfVar2, max);
            }
        }
        if (z && this.H2 == this.G2) {
            return;
        }
        boolean z4 = this.G2;
        this.H2 = z4;
        k61 k61Var2 = this.z2;
        LinearLayout linearLayout = this.y2;
        if (!z) {
            k61Var2.setVisibility(z4 ? 0 : 8);
            k61Var2.setAlpha(this.G2 ? 1.0f : 0.0f);
            linearLayout.setVisibility(this.G2 ? (byte) 8 : (byte) 0);
            linearLayout.setAlpha(this.G2 ? 0.0f : 1.0f);
            return;
        }
        k61Var2.setVisibility(0);
        linearLayout.setVisibility(0);
        ViewPropertyAnimator alpha = k61Var2.animate().alpha(this.G2 ? 1.0f : 0.0f);
        t43 t43Var = t43.h;
        alpha.setInterpolator(t43Var).setDuration(320L).withEndAction(new a(this, b2)).start();
        linearLayout.animate().alpha(this.G2 ? 0.0f : 1.0f).setInterpolator(t43Var).setDuration(320L).withEndAction(new a(this, b)).start();
    }

    public final void q1() {
        String str = this.E2;
        zv3 zv3Var = this.w2;
        boolean equals = TextUtils.equals(str, zv3Var.d.getText().toString());
        boolean z = !equals;
        if (this.D2 == z) {
            return;
        }
        ViewPropertyAnimator animate = zv3Var.d.animate();
        this.D2 = z;
        qp8.t(animate, !equals ? 1.0f : 0.5f, 320L);
        this.P2.O(true);
    }

    public final void r1() {
        z0 z0Var = this.t2;
        ikb selectedTone = z0Var.getSelectedTone();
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
            z0Var.b((ikb) obj, new g(this, b));
        }
        if (selectedTone != z0Var.getSelectedTone()) {
            z0Var.d(null, true);
        }
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        String str;
        z0 z0Var;
        super.show();
        pz0 pz0Var = this.n1;
        if (pz0Var != null) {
            pz0Var.setTitle(E0());
        }
        int i = (this.g2 || (this.i2 == null && this.h2 == null)) ? 8 : 0;
        k61 k61Var = this.B2;
        k61Var.setVisibility(i);
        String str2 = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131745163, null));
        fn2 fn2Var = new fn2(this.g2 ? R.drawable.filled_profile_edit_24 : R.drawable.send_plane_24, 0);
        fn2Var.s = pm.M(1.0f);
        spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
        k61Var.setText(spannableStringBuilder);
        if (!this.T2 && d1()) {
            this.T2 = true;
            pd b = qd.b(this.a, this.f2);
            if (b != null) {
                int i2 = b.f;
                z0 z0Var2 = this.s2;
                if (i2 == 1) {
                    ikb a = qd.a(this.a, b.d);
                    if (a != null && (z0Var = this.t2) != null) {
                        this.p2 = b.b;
                        z0Var2.c(1, false);
                        z0Var.d(a, false);
                    }
                } else if (i2 == 0 && (str = b.c) != null) {
                    this.p2 = b.b;
                    this.m2 = str;
                    ikb a2 = qd.a(this.a, b.d);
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

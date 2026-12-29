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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a1 extends d01 implements ax7 {
    public final w61 A2;
    public final w61 B2;
    public final FrameLayout C2;
    public boolean D2;
    public String E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public long J2;
    public s9f K2;
    public final int[] L2;
    public final int[] M2;
    public String N2;
    public ic9 O2;
    public f8f P2;
    public boolean Q2;
    public CharSequence R1;
    public h0 R2;
    public qoc S1;
    public hx1 S2;
    public boolean T1;
    public boolean T2;
    public CharSequence U1;
    public i0 U2;
    public qoc V1;
    public int V2;
    public boolean W1;
    public boolean W2;
    public CharSequence X1;
    public final syd[] X2;
    public qoc Y1;
    public final tyd[] Y2;
    public boolean Z1;
    public int Z2;
    public CharSequence a2;
    public qoc b2;
    public CharSequence c2;
    public ubf d2;
    public ubf e2;
    public long f2;
    public boolean g2;
    public rbf h2;
    public mx1 i2;
    public final boolean[] j2;
    public final boolean[] k2;
    public String l2;
    public String m2;
    public String n2;
    public srb o2;
    public boolean p2;
    public final rd q2;
    public final FrameLayout r2;
    public final z0 s2;
    public final z0 t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public final qx3 w2;
    public an5 x2;
    public final LinearLayout y2;
    public final w61 z2;

    public a1(Context context, ule uleVar) {
        super(context, null, true, true, 2, uleVar);
        this.j2 = new boolean[1];
        this.k2 = new boolean[1];
        this.L2 = new int[2];
        this.M2 = new int[2];
        this.Q2 = true;
        this.V2 = -1;
        byte b = 3;
        this.X2 = new syd[3];
        this.Y2 = new tyd[3];
        rd U1 = mk7.w1(this.a).U1();
        this.q2 = U1;
        U1.b();
        U1.d = true;
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = yle.A6;
        ane.s(imageView, i, uleVar, PorterDuff.Mode.SRC_ATOP);
        qw9 d0 = yle.d0(yle.q1(0.1f, yle.u0(i, this.K0)), 1, -1);
        wme K = ane.K(0.1f, i);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, K, uleVar);
        this.n1.addView(imageView, euh.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        u0i.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r2 = frameLayout;
        z0 z0Var = new z0(this.a, 0, uleVar, context, false);
        this.s2 = z0Var;
        z0Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        int M = nm.M(28.0f);
        int i2 = yle.X5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i2, uleVar));
        wme M2 = ane.M(i2);
        z0Var.setBackground(Z);
        ane.j(z0Var, Z, M2, null, uleVar);
        z0Var.setRoundRadius(28);
        z0Var.a(R.drawable.outline_ai_translate2, fj6.M0(2131754959, null), new g(this, b));
        z0Var.a(R.drawable.menu_rewrite, fj6.M0(2131754960, null), new g(this, b));
        z0Var.a(R.drawable.menu_proofread, fj6.M0(2131754961, null), new g(this, b));
        z0Var.c(1, true);
        frameLayout.addView(z0Var, euh.d(-1, -1.0f, ex7.D1, 12.0f, 0.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v2 = frameLayout2;
        qx3 qx3Var = new qx3(context, fj6.M0(2131754011, null), true, false, mk7.w1(this.a).r4.j0.f(), uleVar);
        this.w2 = qx3Var;
        px3 px3Var = qx3Var.d;
        px3Var.setImeOptions(6);
        px3Var.setMaxLines(5);
        ShapeDrawable Z2 = yle.Z(nm.M(20.0f), yle.u0(i2, uleVar));
        wme M3 = ane.M(i2);
        qx3Var.setBackground(Z2);
        ane.j(qx3Var, Z2, M3, null, uleVar);
        byte b2 = 0;
        px3Var.addTextChangedListener(new u(this, b2));
        frameLayout2.addView(qx3Var, euh.c(-2.0f, -1));
        frameLayout2.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        px3Var.setPadding(nm.M(11.0f), nm.M(15.0f), nm.M(53.0f), nm.M(15.0f));
        z0 z0Var2 = new z0(this.a, 0, uleVar, context, true);
        this.t2 = z0Var2;
        z0Var2.setDivider(true);
        z0Var2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        z0Var2.setRoundRadius(12);
        z0Var2.w = new q(this, uleVar, context, b2);
        r1();
        z0Var2.c(-1, true);
        String E0 = h2f.E0();
        this.m2 = E0;
        if (E0 == null) {
            this.m2 = x3f.l();
        }
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        this.t1 = 0.35f;
        int i3 = yle.U6;
        p0(yle.u0(i3, this.K0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(12.0f));
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, yle.u0(i3, this.K0)), yle.u0(i3, this.K0), yle.u0(i3, this.K0)}));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.setRoundRadius(24);
        this.A2 = w61Var;
        w61Var.setScaleLoading(true);
        linearLayout.addView(w61Var, euh.p(-1, 48, 1.0f, ex7.D1));
        w61 h = mob.h(24, uleVar, context, true);
        this.B2 = h;
        h.setOnClickListener(new b(this, (byte) 10));
        h.setOnLongClickListener(new r(this, uleVar, context, b2));
        linearLayout.addView(h, euh.t(48, 48, 5, 10, 0, 0, 0));
        w61 h2 = mob.h(24, uleVar, context, true);
        this.z2 = h2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131754988, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "x50");
        spannableStringBuilder.setSpan(new s0(), length, spannableStringBuilder.length(), 33);
        h2.setText(spannableStringBuilder);
        h2.setOnClickListener(new s(this, uleVar, b2));
        FrameLayout.LayoutParams e = euh.e(-1, -2, 80);
        int i4 = e.leftMargin;
        int i5 = this.v0;
        e.leftMargin = i4 + i5;
        e.rightMargin += i5;
        this.b.addView(linearLayout, e);
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, 80, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(h2, d);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.C2 = frameLayout3;
        FrameLayout.LayoutParams d2 = euh.d(-1, 200.0f, 80, 0.0f, 0.0f, 0.0f, 60.0f);
        int i8 = d2.leftMargin;
        int i9 = this.v0;
        d2.leftMargin = i8 + i9;
        d2.rightMargin += i9;
        this.b.addView(frameLayout3, d2);
        p1(false);
        ch9 ch9Var = this.m1;
        int i10 = this.v0;
        ch9Var.setPadding(i10, 0, i10, nm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, b2));
        this.H1 = true;
        w wVar = new w(this);
        wVar.m = false;
        wVar.C = false;
        wVar.o(i63.h);
        wVar.n(300L);
        this.m1.setItemAnimator(wVar);
        this.m1.setOnScrollListener(new x(this, b2));
        this.P2.O(false);
        nm.h3(new a(this, b2));
        ex7.f(this.a).b(this, ex7.f4);
    }

    public static void Y0(TL_iv.PageBlock pageBlock, StringBuilder sb) {
        if ((pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter)) {
            Z0(pageBlock.text, sb);
            return;
        }
        if ((pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockCollage)) {
            yjc yjcVar = pageBlock.caption;
            if (yjcVar != null) {
                Z0(yjcVar.text, sb);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
            if (richText != null) {
                Z0(richText, sb);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockList) {
            TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
            for (int i = 0; i < pageblocklist.items.size(); i++) {
                if (i > 0) {
                    sb.append("\n");
                }
                zjc zjcVar = pageblocklist.items.get(i);
                if (zjcVar instanceof ckc) {
                    Z0(((ckc) zjcVar).text, sb);
                } else if (zjcVar instanceof akc) {
                    ArrayList<TL_iv.PageBlock> arrayList = ((akc) zjcVar).blocks;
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
        if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
            TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
            for (int i3 = 0; i3 < pageblockorderedlist.items.size(); i3++) {
                if (i3 > 0) {
                    sb.append("\n");
                }
                ekc ekcVar = pageblockorderedlist.items.get(i3);
                if (ekcVar instanceof gkc) {
                    Z0(((gkc) ekcVar).text, sb);
                } else if (ekcVar instanceof fkc) {
                    ArrayList<TL_iv.PageBlock> arrayList2 = ((fkc) ekcVar).blocks;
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

    public static void Z0(TL_iv.RichText richText, StringBuilder sb) {
        if (richText instanceof TL_iv.textPlain) {
            sb.append(((TL_iv.textPlain) richText).text);
            return;
        }
        if (!(richText instanceof TL_iv.textConcat)) {
            if (richText != null) {
                Z0(richText.text, sb);
            }
        } else {
            TL_iv.textConcat textconcat = (TL_iv.textConcat) richText;
            for (int i = 0; i < textconcat.texts.size(); i++) {
                Z0(textconcat.texts.get(i), sb);
            }
        }
    }

    public static void a1(TL_iv.PageBlock pageBlock, SpannableStringBuilder spannableStringBuilder) {
        if ((pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter)) {
            spannableStringBuilder.append((CharSequence) dw9.r(pageBlock.text, pageBlock, true));
            return;
        }
        if ((pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockCollage)) {
            yjc yjcVar = pageBlock.caption;
            if (yjcVar != null) {
                spannableStringBuilder.append((CharSequence) dw9.r(yjcVar.text, null, true));
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
            if (richText != null) {
                spannableStringBuilder.append((CharSequence) dw9.r(richText, null, true));
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockList) {
            TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
            for (int i = 0; i < pageblocklist.items.size(); i++) {
                if (i > 0) {
                    spannableStringBuilder.append("\n");
                }
                zjc zjcVar = pageblocklist.items.get(i);
                if (zjcVar instanceof ckc) {
                    spannableStringBuilder.append((CharSequence) dw9.r(((ckc) zjcVar).text, null, true));
                } else if (zjcVar instanceof akc) {
                    ArrayList<TL_iv.PageBlock> arrayList = ((akc) zjcVar).blocks;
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
        if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
            TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
            for (int i3 = 0; i3 < pageblockorderedlist.items.size(); i3++) {
                if (i3 > 0) {
                    spannableStringBuilder.append("\n");
                }
                ekc ekcVar = pageblockorderedlist.items.get(i3);
                if (ekcVar instanceof gkc) {
                    spannableStringBuilder.append((CharSequence) dw9.r(((gkc) ekcVar).text, null, true));
                } else if (ekcVar instanceof fkc) {
                    ArrayList<TL_iv.PageBlock> arrayList2 = ((fkc) ekcVar).blocks;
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

    public static void n1(v41 v41Var, int i) {
        if (v41Var.X() == null) {
            return;
        }
        ss ssVar = mk7.w1(i).r4;
        boolean p = t9f.h(i).p();
        v41Var.I(!p ? R.raw.star_premium_2 : R.raw.error, fj6.M0(2131754973, null), nm.S2(!p ? fj6.a0(null, null, 2131754974, Integer.valueOf(ssVar.k0.f()), Integer.valueOf(ssVar.l0.f())) : fj6.a0(null, null, 2131754975, Integer.valueOf(ssVar.l0.f())), -1, 0, new h(v41Var, (byte) 0), null)).j();
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new d(this, (byte) 0), this.K0);
        this.P2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        if (this.N2 == null) {
            this.N2 = fj6.M0(2131755003, null);
            ic9 ic9Var = new ic9(R.raw.emoji_stars, nm.M(24.0f), nm.M(24.0f));
            this.O2 = ic9Var;
            ic9Var.F(true);
            this.O2.G(1);
        }
        return this.N2;
    }

    @Override // d01
    public final void H0(float f) {
        float f2 = 1.0f - f;
        ImageView imageView = this.u2;
        imageView.setAlpha(f2);
        imageView.setScaleX(nm.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(nm.V1(0.6f, 1.0f, f2));
    }

    public final void U0(h16 h16Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = yle.y8;
        int i2 = yle.z8;
        a8 a8Var = new a8(1, this.K0, getContext(), false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setText(str);
        a8Var.setChecked(z);
        a8Var.d(yle.u0(i, this.K0), yle.u0(i2, this.K0));
        a8Var.setSelectorColor(yle.q1(0.12f, yle.u0(i, this.K0)));
        a8Var.setOnClickListener(new o(h16Var, z, runnable, (byte) 0));
        linearLayout.addView(a8Var, euh.o(-1, -2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [i4c] */
    public final syd V0(int i) {
        j4c j4cVar;
        syd sydVar = new syd();
        if (i == 0) {
            sydVar.translate_to_lang = x3f.J(this.m2);
            srb srbVar = this.o2;
            if (srbVar != null) {
                j4cVar = e3i.b(srbVar);
            } else {
                j4c j4cVar2 = new j4c();
                j4cVar2.tone = null;
                j4cVar = j4cVar2;
            }
            sydVar.tone = j4cVar;
            sydVar.emojify = this.p2;
            return sydVar;
        }
        if (i != 1) {
            if (i == 2) {
                sydVar.proofread = true;
            }
            return sydVar;
        }
        srb selectedTone = this.t2.getSelectedTone();
        if (selectedTone instanceof t0) {
            l4c l4cVar = new l4c();
            l4cVar.custom_prompt = TextUtils.isEmpty(this.E2) ? "" : this.E2;
            sydVar.tone = l4cVar;
        } else if (selectedTone instanceof urb) {
            k4c k4cVar = new k4c();
            urb urbVar = (urb) selectedTone;
            k4cVar.id = urbVar.id;
            k4cVar.access_hash = urbVar.access_hash;
            sydVar.tone = k4cVar;
        } else if (selectedTone instanceof vrb) {
            j4c j4cVar3 = new j4c();
            j4cVar3.tone = ((vrb) selectedTone).tone;
            sydVar.tone = j4cVar3;
        }
        sydVar.emojify = this.p2;
        return sydVar;
    }

    public final void W0() {
        if (this.V2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.V2, true);
            this.V2 = -1;
        }
        this.W2 = false;
        bwa titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.i(null);
        }
    }

    public final nd X0() {
        z0 z0Var = this.s2;
        if (z0Var == null) {
            return null;
        }
        int selectedTab = z0Var.getSelectedTab();
        syd V0 = V0(selectedTab);
        boolean z = V0.proofread;
        if (!z && V0.translate_to_lang == null && V0.tone == null) {
            return null;
        }
        i4c i4cVar = V0.tone;
        if (i4cVar instanceof l4c) {
            return null;
        }
        nd ndVar = new nd();
        ndVar.f = selectedTab;
        ndVar.a = z;
        ndVar.b = V0.emojify;
        ndVar.c = V0.translate_to_lang;
        ndVar.d = i4cVar;
        if (selectedTab == 0) {
            String B0 = h2f.B0(h2f.H0(this.m2, null, null));
            if (this.n2 != null) {
                B0 = zt6.q(this.n2, " ", B0, new StringBuilder());
            }
            ndVar.e = B0;
        } else if (selectedTab == 1) {
            srb selectedTone = this.t2.getSelectedTone();
            ndVar.e = ((selectedTone instanceof t0) || selectedTone == null || TextUtils.isEmpty(selectedTone.title)) ? fj6.M0(2131754960, null) : selectedTone.title;
        } else {
            ndVar.e = fj6.M0(2131754961, null);
        }
        if (ndVar.b) {
            ndVar.e = h50.k(new StringBuilder(), ndVar.e, " + Emoji");
        }
        return ndVar;
    }

    public final qoc b1() {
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
        qoc qocVar = this.Y1;
        return qocVar == null ? this.S1 : qocVar;
    }

    @Override // d01, dz0
    public final void c0() {
        super.c0();
        ValueAnimator valueAnimator = this.Q0;
        LinearLayout linearLayout = this.y2;
        if (valueAnimator != null) {
            linearLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            linearLayout.setTranslationY(0.0f);
        }
    }

    public final CharSequence c1() {
        if (e1()) {
            qoc b1 = b1();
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

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.f4) {
            r1();
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        ex7.f(this.a).n(this, ex7.f4);
        rd rdVar = this.q2;
        if (rdVar != null) {
            rdVar.d = false;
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
                ch9 ch9Var = this.m1;
                if (i >= ch9Var.getChildCount()) {
                    view = null;
                    break;
                }
                view = ch9Var.getChildAt(i);
                v6f G = this.P2.G(RecyclerView.U(view) - 1);
                if (G != null && G.c == this.t2) {
                    break;
                } else {
                    i++;
                }
            }
            an5 an5Var = this.x2;
            if (view == null) {
                if (!z) {
                    an5Var.setVisibility(4);
                    return;
                } else {
                    an5Var.setVisibility(4);
                    this.x2.f(true);
                    return;
                }
            }
            an5Var.setVisibility(0);
            view.getLocationInWindow(this.L2);
            ((View) this.x2.getParent()).getLocationInWindow(this.M2);
            float scaleY = (view.getScaleY() * view.getHeight()) + (r7[1] - r1[1]);
            if (Math.abs(this.x2.getTranslationY() - scaleY) > 0.5f) {
                this.x2.setTranslationY(scaleY);
            }
        }
    }

    public final v6f g1(int i, qoc qocVar, boolean z) {
        if (qocVar == null) {
            qocVar = this.S1;
        }
        int i2 = ot9.b;
        v6f M = v6f.M(ot9.class);
        M.H = qocVar;
        M.d = i;
        M.e = z;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [i4c] */
    public final void h1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        j4c j4cVar;
        o1();
        boolean e1 = e1();
        a01 a01Var = this.n1;
        z0 z0Var = this.s2;
        byte b = 0;
        if (!e1) {
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            CharSequence[] charSequenceArr = {this.R1};
            tL_textWithEntities.entities = zz6.e0(this.a).Z(charSequenceArr, true, true);
            CharSequence charSequence4 = charSequenceArr[0];
            tL_textWithEntities.text = charSequence4 != null ? charSequence4.toString() : "";
            int selectedTab = z0Var.getSelectedTab();
            syd V0 = V0(selectedTab);
            V0.text = tL_textWithEntities;
            syd sydVar = this.X2[selectedTab];
            if (sydVar != null && sydVar.proofread == V0.proofread && sydVar.emojify == V0.emojify && e3i.a(sydVar.tone, V0.tone) && TextUtils.equals(sydVar.translate_to_lang, V0.translate_to_lang)) {
                return;
            }
            if (V0.emojify || V0.proofread || V0.tone != null || V0.translate_to_lang != null) {
                this.W2 = true;
                this.F2 = false;
                p1(true);
                bwa titleTextView = a01Var.getTitleTextView();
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
                textPaint.setTextSize(nm.M(16.0f));
                int M = nm.q.x - nm.M(64.0f);
                int i = this.v0;
                int b2 = mvh.b(new StaticLayout(charSequence6, textPaint, (M - i) - i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount(), 1, 10);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < b2; i2++) {
                    if (i2 > 0) {
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                    int M2 = nm.M((int) (Math.random() * 50.0d));
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) fj6.M0(2131748415, null));
                    xh6 xh6Var = new xh6(null, M2, 0, null);
                    xh6Var.f = nm.M(6.0f);
                    xh6Var.h = 0.5f;
                    xh6Var.n = true;
                    spannableStringBuilder.setSpan(xh6Var, length, spannableStringBuilder.length(), 33);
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
                this.V2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(V0, new lc(b), new e((Object) this, (Object) titleTextView, selectedTab, (Object) V0, (byte) 0));
                this.P2.O(true);
                return;
            }
            return;
        }
        int selectedTab3 = z0Var.getSelectedTab();
        tyd tydVar = new tyd();
        qoc qocVar = this.S1;
        v9c v9cVar = new v9c();
        if (qocVar != null) {
            v9cVar.rtl = qocVar.rtl;
            v9cVar.blocks = new ArrayList<>(qocVar.blocks.size());
            for (int i3 = 0; i3 < qocVar.blocks.size(); i3++) {
                v9cVar.blocks.add(oha.x0(qocVar.blocks.get(i3)));
            }
            ArrayList<TLRPC.Photo> arrayList = qocVar.photos;
            if (arrayList != null && !arrayList.isEmpty()) {
                v9cVar.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList2 = qocVar.photos;
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    TLRPC.Photo photo = arrayList2.get(i4);
                    i4++;
                    TLRPC.Photo photo2 = photo;
                    w8c w8cVar = new w8c((byte) 0);
                    w8cVar.id = photo2.id;
                    w8cVar.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    w8cVar.file_reference = bArr;
                    v9cVar.photos.add(w8cVar);
                }
            }
            ArrayList<TLRPC.Document> arrayList3 = qocVar.documents;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                v9cVar.flags |= 8;
                ArrayList<TLRPC.Document> arrayList4 = qocVar.documents;
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    TLRPC.Document document = arrayList4.get(i5);
                    i5++;
                    TLRPC.Document document2 = document;
                    z5c z5cVar = new z5c((byte) 0);
                    z5cVar.id = document2.id;
                    z5cVar.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    z5cVar.file_reference = bArr2;
                    v9cVar.documents.add(z5cVar);
                }
            }
        }
        tydVar.text = v9cVar;
        if (selectedTab3 == 0) {
            tydVar.translate_to_lang = x3f.J(this.m2);
            srb srbVar = this.o2;
            if (srbVar != null) {
                j4cVar = e3i.b(srbVar);
            } else {
                j4c j4cVar2 = new j4c();
                j4cVar2.tone = null;
                j4cVar = j4cVar2;
            }
            tydVar.tone = j4cVar;
            tydVar.emojify = this.p2;
        } else if (selectedTab3 == 1) {
            srb selectedTone = this.t2.getSelectedTone();
            if (selectedTone instanceof t0) {
                l4c l4cVar = new l4c();
                l4cVar.custom_prompt = TextUtils.isEmpty(this.E2) ? "" : this.E2;
                tydVar.tone = l4cVar;
            } else if (selectedTone instanceof urb) {
                k4c k4cVar = new k4c();
                urb urbVar = (urb) selectedTone;
                k4cVar.id = urbVar.id;
                k4cVar.access_hash = urbVar.access_hash;
                tydVar.tone = k4cVar;
            } else if (selectedTone instanceof vrb) {
                j4c j4cVar3 = new j4c();
                j4cVar3.tone = ((vrb) selectedTone).tone;
                tydVar.tone = j4cVar3;
            }
            tydVar.emojify = this.p2;
        } else if (selectedTab3 == 2) {
            tydVar.proofread = true;
        }
        tyd tydVar2 = this.Y2[selectedTab3];
        if (tydVar2 != null && tydVar2.proofread == tydVar.proofread && tydVar2.emojify == tydVar.emojify && e3i.a(tydVar2.tone, tydVar.tone) && TextUtils.equals(tydVar2.translate_to_lang, tydVar.translate_to_lang)) {
            return;
        }
        if (tydVar.emojify || tydVar.proofread || tydVar.tone != null || tydVar.translate_to_lang != null) {
            this.W2 = true;
            this.F2 = false;
            p1(true);
            bwa titleTextView2 = a01Var.getTitleTextView();
            titleTextView2.i(this.O2);
            this.O2.start();
            if (selectedTab3 == 0) {
                this.T1 = true;
            } else if (selectedTab3 == 1) {
                this.W1 = true;
            } else if (selectedTab3 == 2) {
                this.Z1 = true;
            }
            this.V2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tydVar, new lc(b), new e((Object) this, (Object) titleTextView2, selectedTab3, (Object) tydVar, (byte) 1));
            this.P2.O(true);
        }
    }

    public final void i1(int i, int i2, boolean z) {
        if (this.i2 != null) {
            qoc b1 = b1();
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

    public final void j1(long j, boolean z, rbf rbfVar) {
        this.f2 = j;
        this.g2 = z;
        this.h2 = rbfVar;
        if (this.R2 != null) {
            return;
        }
        h0 h0Var = new h0(21, this.K0, getContext(), false);
        this.R2 = h0Var;
        Switch checkBox = h0Var.getCheckBox();
        int i = yle.G6;
        int i2 = yle.xi;
        int i3 = yle.X5;
        checkBox.d(i, i2, i3, i3);
        this.R2.setBackground(yle.d0(yle.u0(yle.d6, this.K0), 2, -1));
        this.R2.setOnClickListener(new b(this, (byte) 8));
    }

    public final void k1(qoc qocVar) {
        this.S1 = qocVar;
        Pattern pattern = e66.a;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < qocVar.blocks.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            Y0(qocVar.blocks.get(i), sb);
        }
        e66.b(sb.toString(), new c(this, (byte) 0), new pb3((byte) 1), false);
        r1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1(CharSequence charSequence) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.toString());
            Class[] clsArr = {pke.class, dm2.class, uza.class, c7f.class, b7f.class, y6f.class, z6f.class, ht4.class, x6f.class, w6f.class, nn.class};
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
        Pattern pattern = e66.a;
        e66.b(charSequence.toString(), new c(this, (byte) 1), new pb3((byte) 2), false);
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            int u0 = yle.u0(yle.U6, this.K0);
            if (u0 != this.Z2) {
                this.Z2 = u0;
                p0(u0);
                this.y2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void m1(srb srbVar) {
        this.o2 = srbVar;
        this.n2 = (srbVar == null || TextUtils.isEmpty(srbVar.title)) ? null : srbVar.title;
        W0();
        h1();
        this.P2.O(true);
    }

    public final void o1() {
        SpannableStringBuilder spannableStringBuilder;
        float f;
        if (d1()) {
            nd b = od.b(this.a, this.f2);
            nd X0 = X0();
            if (b != null && X0 != null && (b.f != X0.f || b.a != X0.a || b.b != X0.b || !TextUtils.equals(b.c, X0.c) || !e3i.a(od.d(b.d), od.d(X0.d)) || !TextUtils.equals(b.e, X0.e))) {
                od.e(this.a, this.f2, X0);
                hx1 hx1Var = this.S2;
                if (hx1Var != null) {
                    hx1Var.run();
                }
                b = X0;
            }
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
                    ofFloat.addUpdateListener(new f0(h0Var2, (byte) 0));
                    h0Var2.R.addListener(new g0(h0Var2, (byte) 0));
                    h0Var2.R.setDuration(240L);
                    h0Var2.R.setInterpolator(i63.h);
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
        w61 w61Var = this.A2;
        if (z2) {
            w61Var.setText(fj6.M0(2131747363, null));
            w61Var.setOnClickListener(new b(this, r4));
        } else {
            z0 z0Var = this.s2;
            if ((z0Var != null ? z0Var.getSelectedTab() : 0) == 1 && (this.t2.getSelectedTone() instanceof t0) && !TextUtils.equals(this.w2.getText().toString(), this.E2)) {
                w61Var.setText(fj6.M0(2131754012, null));
                w61Var.setOnClickListener(new b(this, b2));
            } else if (this.e2 == null && this.d2 == null) {
                w61Var.setText(fj6.M0(2131747363, null));
                w61Var.setOnClickListener(new b(this, (byte) 3));
            } else {
                w61Var.setText(fj6.M0(2131754999, null));
                w61Var.setOnClickListener(new b(this, b));
            }
        }
        boolean z3 = this.W2;
        s9f s9fVar = this.K2;
        if (s9fVar != null) {
            nm.r(s9fVar);
            this.K2 = null;
        }
        if (z3 != this.I2) {
            long max = z3 ? 150L : Math.max(0L, 300 - (SystemClock.uptimeMillis() - this.J2));
            s9f s9fVar2 = new s9f(this, z3, b2);
            this.K2 = s9fVar2;
            if (max <= 0) {
                s9fVar2.run();
            } else {
                nm.i3(s9fVar2, max);
            }
        }
        if (z && this.H2 == this.G2) {
            return;
        }
        boolean z4 = this.G2;
        this.H2 = z4;
        w61 w61Var2 = this.z2;
        LinearLayout linearLayout = this.y2;
        if (!z) {
            w61Var2.setVisibility(z4 ? 0 : 8);
            w61Var2.setAlpha(this.G2 ? 1.0f : 0.0f);
            linearLayout.setVisibility(this.G2 ? (byte) 8 : (byte) 0);
            linearLayout.setAlpha(this.G2 ? 0.0f : 1.0f);
            return;
        }
        w61Var2.setVisibility(0);
        linearLayout.setVisibility(0);
        ViewPropertyAnimator alpha = w61Var2.animate().alpha(this.G2 ? 1.0f : 0.0f);
        i63 i63Var = i63.h;
        alpha.setInterpolator(i63Var).setDuration(320L).withEndAction(new a(this, b2)).start();
        linearLayout.animate().alpha(this.G2 ? 0.0f : 1.0f).setInterpolator(i63Var).setDuration(320L).withEndAction(new a(this, b)).start();
    }

    public final void q1() {
        String str = this.E2;
        qx3 qx3Var = this.w2;
        boolean equals = TextUtils.equals(str, qx3Var.d.getText().toString());
        boolean z = !equals;
        if (this.D2 == z) {
            return;
        }
        ViewPropertyAnimator animate = qx3Var.d.animate();
        this.D2 = z;
        nu8.t(animate, !equals ? 1.0f : 0.5f, 320L);
        this.P2.O(true);
    }

    public final void r1() {
        z0 z0Var = this.t2;
        srb selectedTone = z0Var.getSelectedTone();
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
            z0Var.b((srb) obj, new g(this, b));
        }
        if (selectedTone != z0Var.getSelectedTone()) {
            z0Var.d(null, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        String str;
        z0 z0Var;
        super.show();
        a01 a01Var = this.n1;
        if (a01Var != null) {
            a01Var.setTitle(F0());
        }
        int i = (this.g2 || (this.i2 == null && this.h2 == null)) ? 8 : 0;
        w61 w61Var = this.B2;
        w61Var.setVisibility(i);
        String str2 = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131745163, null));
        to2 to2Var = new to2(this.g2 ? R.drawable.filled_profile_edit_24 : R.drawable.send_plane_24, 0);
        to2Var.s = nm.M(1.0f);
        spannableStringBuilder.setSpan(to2Var, 0, spannableStringBuilder.length(), 33);
        w61Var.setText(spannableStringBuilder);
        if (!this.T2 && d1()) {
            this.T2 = true;
            nd b = od.b(this.a, this.f2);
            if (b != null) {
                int i2 = b.f;
                z0 z0Var2 = this.s2;
                if (i2 == 1) {
                    srb a = od.a(this.a, b.d);
                    if (a != null && (z0Var = this.t2) != null) {
                        this.p2 = b.b;
                        z0Var2.c(1, false);
                        z0Var.d(a, false);
                    }
                } else if (i2 == 0 && (str = b.c) != null) {
                    this.p2 = b.b;
                    this.m2 = str;
                    srb a2 = od.a(this.a, b.d);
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

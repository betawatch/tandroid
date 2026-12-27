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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a1 extends e11 implements m28 {
    public final y71 A2;
    public final y71 B2;
    public final FrameLayout C2;
    public boolean D2;
    public String E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public long J2;
    public zde K2;
    public final int[] L2;
    public final int[] M2;
    public String N2;
    public qi9 O2;
    public kce P2;
    public boolean Q2;
    public CharSequence R1;
    public h0 R2;
    public j6c S1;
    public az1 S2;
    public boolean T1;
    public boolean T2;
    public CharSequence U1;
    public i0 U2;
    public j6c V1;
    public int V2;
    public boolean W1;
    public boolean W2;
    public CharSequence X1;
    public final n2d[] X2;
    public j6c Y1;
    public final o2d[] Y2;
    public boolean Z1;
    public int Z2;
    public CharSequence a2;
    public j6c b2;
    public CharSequence c2;
    public ege d2;
    public ege e2;
    public long f2;
    public boolean g2;
    public bge h2;
    public fz1 i2;
    public final boolean[] j2;
    public final boolean[] k2;
    public String l2;
    public String m2;
    public String n2;
    public TL_aicompose.AiComposeTone o2;
    public boolean p2;
    public final vd q2;
    public final FrameLayout r2;
    public final z0 s2;
    public final z0 t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public final p04 w2;
    public ls5 x2;
    public final LinearLayout y2;
    public final y71 z2;

    public a1(Context context, bqd bqdVar) {
        super(context, null, true, true, 2, bqdVar);
        this.j2 = new boolean[1];
        this.k2 = new boolean[1];
        this.L2 = new int[2];
        this.M2 = new int[2];
        this.Q2 = true;
        this.V2 = -1;
        byte b = 3;
        this.X2 = new n2d[3];
        this.Y2 = new o2d[3];
        vd U1 = wp7.w1(this.a).U1();
        this.q2 = U1;
        U1.b();
        U1.d = true;
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = fqd.A6;
        hrd.s(imageView, i, bqdVar, PorterDuff.Mode.SRC_ATOP);
        f3a d0 = fqd.d0(fqd.q1(0.1f, fqd.u0(i, this.K0)), 1, -1);
        drd K = hrd.K(0.1f, i);
        imageView.setBackground(d0);
        hrd.j(imageView, d0, null, K, bqdVar);
        this.n1.addView(imageView, hyg.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        y4h.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r2 = frameLayout;
        z0 z0Var = new z0(this.a, 0, bqdVar, context, false);
        this.s2 = z0Var;
        z0Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        int M = an.M(28.0f);
        int i2 = fqd.X5;
        ShapeDrawable Z = fqd.Z(M, fqd.u0(i2, bqdVar));
        drd M2 = hrd.M(i2);
        z0Var.setBackground(Z);
        hrd.j(z0Var, Z, M2, null, bqdVar);
        z0Var.setRoundRadius(28);
        z0Var.a(R.drawable.outline_ai_translate2, oo6.M0(2131754959, null), new g(this, b));
        z0Var.a(R.drawable.menu_rewrite, oo6.M0(2131754960, null), new g(this, b));
        z0Var.a(R.drawable.menu_proofread, oo6.M0(2131754961, null), new g(this, b));
        z0Var.c(1, true);
        frameLayout.addView(z0Var, hyg.d(-1, -1.0f, q28.D1, 12.0f, 0.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v2 = frameLayout2;
        p04 p04Var = new p04(context, oo6.M0(2131754011, null), true, false, wp7.w1(this.a).r4.i0.f(), bqdVar);
        this.w2 = p04Var;
        o04 o04Var = p04Var.d;
        o04Var.setImeOptions(6);
        o04Var.setMaxLines(5);
        ShapeDrawable Z2 = fqd.Z(an.M(20.0f), fqd.u0(i2, bqdVar));
        drd M3 = hrd.M(i2);
        p04Var.setBackground(Z2);
        hrd.j(p04Var, Z2, M3, null, bqdVar);
        o04Var.addTextChangedListener(new u(this));
        frameLayout2.addView(p04Var, hyg.c(-2.0f, -1));
        byte b2 = 0;
        frameLayout2.setPadding(an.M(6.0f), 0, an.M(6.0f), 0);
        o04Var.setPadding(an.M(11.0f), an.M(15.0f), an.M(53.0f), an.M(15.0f));
        z0 z0Var2 = new z0(this.a, 0, bqdVar, context, true);
        this.t2 = z0Var2;
        z0Var2.setDivider(true);
        z0Var2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        z0Var2.setRoundRadius(12);
        z0Var2.w = new q(this, bqdVar, context, b2);
        r1();
        z0Var2.c(-1, true);
        String D0 = o6e.D0();
        this.m2 = D0;
        if (D0 == null) {
            this.m2 = z7e.j();
        }
        this.E1 = false;
        this.D1 = an.M(12.0f);
        this.t1 = 0.35f;
        int i3 = fqd.U6;
        p0(fqd.u0(i3, this.K0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(12.0f));
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.q1(0.0f, fqd.u0(i3, this.K0)), fqd.u0(i3, this.K0), fqd.u0(i3, this.K0)}));
        y71 y71Var = new y71(bqdVar, context, true);
        y71Var.setRoundRadius(24);
        this.A2 = y71Var;
        y71Var.setScaleLoading(true);
        linearLayout.addView(y71Var, hyg.p(-1, 48, 1.0f, q28.D1));
        y71 g = uwb.g(24, bqdVar, context, true);
        this.B2 = g;
        g.setOnClickListener(new b(this, (byte) 10));
        g.setOnLongClickListener(new r(this, bqdVar, context, b2));
        linearLayout.addView(g, hyg.t(48, 48, 5, 10, 0, 0, 0));
        y71 g2 = uwb.g(24, bqdVar, context, true);
        this.z2 = g2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131754988, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "x50");
        spannableStringBuilder.setSpan(new s0(), length, spannableStringBuilder.length(), 33);
        g2.setText(spannableStringBuilder);
        g2.setOnClickListener(new s(this, bqdVar, b2));
        FrameLayout.LayoutParams e = hyg.e(-1, -2, 80);
        int i4 = e.leftMargin;
        int i5 = this.v0;
        e.leftMargin = i4 + i5;
        e.rightMargin += i5;
        this.b.addView(linearLayout, e);
        FrameLayout.LayoutParams d = hyg.d(-1, 48.0f, 80, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(g2, d);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.C2 = frameLayout3;
        FrameLayout.LayoutParams d2 = hyg.d(-1, 200.0f, 80, 0.0f, 0.0f, 0.0f, 60.0f);
        int i8 = d2.leftMargin;
        int i9 = this.v0;
        d2.leftMargin = i8 + i9;
        d2.rightMargin += i9;
        this.b.addView(frameLayout3, d2);
        p1(false);
        pn9 pn9Var = this.m1;
        int i10 = this.v0;
        pn9Var.setPadding(i10, 0, i10, an.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, b2));
        this.H1 = true;
        w wVar = new w(this);
        wVar.m = false;
        wVar.C = false;
        wVar.o(c93.h);
        wVar.n(300L);
        this.m1.setItemAnimator(wVar);
        this.m1.setOnScrollListener(new x(this, b2));
        this.P2.O(false);
        an.h3(new a(this, b2));
        q28.f(this.a).b(this, q28.f4);
    }

    public static void Y0(TL_iv.PageBlock pageBlock, StringBuilder sb) {
        if ((pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter)) {
            Z0(pageBlock.text, sb);
            return;
        }
        if ((pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockCollage)) {
            c5c c5cVar = pageBlock.caption;
            if (c5cVar != null) {
                Z0(c5cVar.text, sb);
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
                TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                    Z0(((TL_iv.TL_pageListItemText) pageListItem).text, sb);
                } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList = ((TL_iv.TL_pageListItemBlocks) pageListItem).blocks;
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
                TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i3);
                if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemText) {
                    Z0(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem).text, sb);
                } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList2 = ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem).blocks;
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
            spannableStringBuilder.append((CharSequence) s2a.r(pageBlock.text, pageBlock, true));
            return;
        }
        if ((pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockCollage)) {
            c5c c5cVar = pageBlock.caption;
            if (c5cVar != null) {
                spannableStringBuilder.append((CharSequence) s2a.r(c5cVar.text, null, true));
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
            if (richText != null) {
                spannableStringBuilder.append((CharSequence) s2a.r(richText, null, true));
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
                TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                    spannableStringBuilder.append((CharSequence) s2a.r(((TL_iv.TL_pageListItemText) pageListItem).text, null, true));
                } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList = ((TL_iv.TL_pageListItemBlocks) pageListItem).blocks;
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
                TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i3);
                if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemText) {
                    spannableStringBuilder.append((CharSequence) s2a.r(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem).text, null, true));
                } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList2 = ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem).blocks;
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

    public static void n1(w51 w51Var, int i) {
        if (w51Var.X() == null) {
            return;
        }
        ft ftVar = wp7.w1(i).r4;
        boolean p = aee.h(i).p();
        w51Var.I(!p ? R.raw.star_premium_2 : R.raw.error, oo6.M0(2131754973, null), an.S2(!p ? oo6.a0(null, null, 2131754974, Integer.valueOf(ftVar.j0.f()), Integer.valueOf(ftVar.k0.f())) : oo6.a0(null, null, 2131754975, Integer.valueOf(ftVar.k0.f())), -1, 0, new h(w51Var, (byte) 0), null)).j();
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, true, new d(this, (byte) 0), this.K0);
        this.P2 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        if (this.N2 == null) {
            this.N2 = oo6.M0(2131755003, null);
            qi9 qi9Var = new qi9(R.raw.emoji_stars, an.M(24.0f), an.M(24.0f));
            this.O2 = qi9Var;
            qi9Var.F(true);
            this.O2.G(1);
        }
        return this.N2;
    }

    @Override // e11
    public final void H0(float f) {
        float f2 = 1.0f - f;
        ImageView imageView = this.u2;
        imageView.setAlpha(f2);
        imageView.setScaleX(an.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(an.V1(0.6f, 1.0f, f2));
    }

    public final void U0(w66 w66Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = fqd.y8;
        int i2 = fqd.z8;
        c8 c8Var = new c8(1, this.K0, getContext(), false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(fqd.u0(i, this.K0), fqd.u0(i2, this.K0));
        c8Var.setSelectorColor(fqd.q1(0.12f, fqd.u0(i, this.K0)));
        c8Var.setOnClickListener(new p(w66Var, z, runnable, (byte) 0));
        linearLayout.addView(c8Var, hyg.o(-1, -2));
    }

    public final n2d V0(int i) {
        n2d n2dVar = new n2d();
        if (i == 0) {
            n2dVar.translate_to_lang = z7e.F(this.m2);
            TL_aicompose.AiComposeTone aiComposeTone = this.o2;
            n2dVar.tone = aiComposeTone != null ? TL_aicompose.InputAiComposeTone.from(aiComposeTone) : TL_aicompose.InputAiComposeTone.fromDefault(null);
            n2dVar.emojify = this.p2;
            return n2dVar;
        }
        if (i != 1) {
            if (i == 2) {
                n2dVar.proofread = true;
            }
            return n2dVar;
        }
        TL_aicompose.AiComposeTone selectedTone = this.t2.getSelectedTone();
        if (selectedTone instanceof t0) {
            TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
            inputaicomposetonesingleuse.custom_prompt = TextUtils.isEmpty(this.E2) ? "" : this.E2;
            n2dVar.tone = inputaicomposetonesingleuse;
        } else if (selectedTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.inputAiComposeToneID inputaicomposetoneid = new TL_aicompose.inputAiComposeToneID();
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) selectedTone;
            inputaicomposetoneid.id = tL_aiComposeTone.id;
            inputaicomposetoneid.access_hash = tL_aiComposeTone.access_hash;
            n2dVar.tone = inputaicomposetoneid;
        } else if (selectedTone instanceof TL_aicompose.TL_aiComposeToneDefault) {
            TL_aicompose.inputAiComposeToneDefault inputaicomposetonedefault = new TL_aicompose.inputAiComposeToneDefault();
            inputaicomposetonedefault.tone = ((TL_aicompose.TL_aiComposeToneDefault) selectedTone).tone;
            n2dVar.tone = inputaicomposetonedefault;
        }
        n2dVar.emojify = this.p2;
        return n2dVar;
    }

    public final void W0() {
        if (this.V2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.V2, true);
            this.V2 = -1;
        }
        this.W2 = false;
        j4b titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.i(null);
        }
    }

    public final rd X0() {
        z0 z0Var = this.s2;
        if (z0Var == null) {
            return null;
        }
        int selectedTab = z0Var.getSelectedTab();
        n2d V0 = V0(selectedTab);
        boolean z = V0.proofread;
        if (!z && V0.translate_to_lang == null && V0.tone == null) {
            return null;
        }
        TL_aicompose.InputAiComposeTone inputAiComposeTone = V0.tone;
        if (inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse) {
            return null;
        }
        rd rdVar = new rd();
        rdVar.f = selectedTab;
        rdVar.a = z;
        rdVar.b = V0.emojify;
        rdVar.c = V0.translate_to_lang;
        rdVar.d = inputAiComposeTone;
        if (selectedTab == 0) {
            String B0 = o6e.B0(o6e.G0(this.m2, null, null));
            if (this.n2 != null) {
                B0 = cz6.p(this.n2, " ", B0, new StringBuilder());
            }
            rdVar.e = B0;
        } else if (selectedTab == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.t2.getSelectedTone();
            rdVar.e = ((selectedTone instanceof t0) || selectedTone == null || TextUtils.isEmpty(selectedTone.title)) ? oo6.M0(2131754960, null) : selectedTone.title;
        } else {
            rdVar.e = oo6.M0(2131754961, null);
        }
        if (rdVar.b) {
            rdVar.e = w50.k(new StringBuilder(), rdVar.e, " + Emoji");
        }
        return rdVar;
    }

    @Override // e11, d01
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

    public final j6c b1() {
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
        j6c j6cVar = this.Y1;
        return j6cVar == null ? this.S1 : j6cVar;
    }

    public final CharSequence c1() {
        if (e1()) {
            j6c b1 = b1();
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.f4) {
            r1();
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        q28.f(this.a).n(this, q28.f4);
        vd vdVar = this.q2;
        if (vdVar != null) {
            vdVar.d = false;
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
                pn9 pn9Var = this.m1;
                if (i >= pn9Var.getChildCount()) {
                    view = null;
                    break;
                }
                view = pn9Var.getChildAt(i);
                zae G = this.P2.G(RecyclerView.U(view) - 1);
                if (G != null && G.c == this.t2) {
                    break;
                } else {
                    i++;
                }
            }
            ls5 ls5Var = this.x2;
            if (view == null) {
                if (!z) {
                    ls5Var.setVisibility(4);
                    return;
                } else {
                    ls5Var.setVisibility(4);
                    this.x2.f(true);
                    return;
                }
            }
            ls5Var.setVisibility(0);
            view.getLocationInWindow(this.L2);
            ((View) this.x2.getParent()).getLocationInWindow(this.M2);
            float scaleY = (view.getScaleY() * view.getHeight()) + (r7[1] - r1[1]);
            if (Math.abs(this.x2.getTranslationY() - scaleY) > 0.5f) {
                this.x2.setTranslationY(scaleY);
            }
        }
    }

    public final zae g1(int i, j6c j6cVar, boolean z) {
        if (j6cVar == null) {
            j6cVar = this.S1;
        }
        int i2 = e0a.b;
        zae M = zae.M(e0a.class);
        M.H = j6cVar;
        M.d = i;
        M.e = z;
        return M;
    }

    public final void h1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        String str;
        o1();
        boolean e1 = e1();
        a11 a11Var = this.n1;
        z0 z0Var = this.s2;
        byte b = 0;
        if (!e1) {
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            CharSequence[] charSequenceArr = {this.R1};
            tL_textWithEntities.entities = c57.e0(this.a).Z(charSequenceArr, true, true);
            CharSequence charSequence4 = charSequenceArr[0];
            tL_textWithEntities.text = charSequence4 != null ? charSequence4.toString() : "";
            int selectedTab = z0Var.getSelectedTab();
            n2d V0 = V0(selectedTab);
            V0.text = tL_textWithEntities;
            n2d n2dVar = this.X2[selectedTab];
            if (n2dVar != null && n2dVar.proofread == V0.proofread && n2dVar.emojify == V0.emojify && TL_aicompose.InputAiComposeTone.equals(n2dVar.tone, V0.tone) && TextUtils.equals(n2dVar.translate_to_lang, V0.translate_to_lang)) {
                return;
            }
            if (V0.emojify || V0.proofread || V0.tone != null || V0.translate_to_lang != null) {
                this.W2 = true;
                this.F2 = false;
                p1(true);
                j4b titleTextView = a11Var.getTitleTextView();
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
                textPaint.setTextSize(an.M(16.0f));
                int M = an.q.x - an.M(64.0f);
                int i = this.v0;
                int b2 = lzg.b(new StaticLayout(charSequence6, textPaint, (M - i) - i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount(), 1, 10);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < b2; i2++) {
                    if (i2 > 0) {
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                    int M2 = an.M((int) (Math.random() * 50.0d));
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) oo6.M0(2131748418, null));
                    xn6 xn6Var = new xn6(null, M2, 0, null);
                    xn6Var.f = an.M(6.0f);
                    xn6Var.h = 0.5f;
                    xn6Var.n = true;
                    spannableStringBuilder.setSpan(xn6Var, length, spannableStringBuilder.length(), 33);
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
                this.V2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(V0, new oc(b), new e((Object) this, (Object) titleTextView, selectedTab, (Object) V0, (byte) 0));
                this.P2.O(true);
                return;
            }
            return;
        }
        int selectedTab3 = z0Var.getSelectedTab();
        o2d o2dVar = new o2d();
        j6c j6cVar = this.S1;
        TL_iv.TL_inputRichMessage tL_inputRichMessage = new TL_iv.TL_inputRichMessage();
        if (j6cVar == null) {
            str = null;
        } else {
            tL_inputRichMessage.rtl = j6cVar.rtl;
            tL_inputRichMessage.blocks = new ArrayList<>(j6cVar.blocks.size());
            for (int i3 = 0; i3 < j6cVar.blocks.size(); i3++) {
                tL_inputRichMessage.blocks.add(xoa.x0(j6cVar.blocks.get(i3)));
            }
            ArrayList<TLRPC.Photo> arrayList = j6cVar.photos;
            if (arrayList != null && !arrayList.isEmpty()) {
                tL_inputRichMessage.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList2 = j6cVar.photos;
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    TLRPC.Photo photo = arrayList2.get(i4);
                    i4++;
                    TLRPC.Photo photo2 = photo;
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_inputPhoto.id = photo2.id;
                    tL_inputPhoto.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    tL_inputPhoto.file_reference = bArr;
                    tL_inputRichMessage.photos.add(tL_inputPhoto);
                }
            }
            str = null;
            ArrayList<TLRPC.Document> arrayList3 = j6cVar.documents;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                tL_inputRichMessage.flags |= 8;
                ArrayList<TLRPC.Document> arrayList4 = j6cVar.documents;
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    TLRPC.Document document = arrayList4.get(i5);
                    i5++;
                    TLRPC.Document document2 = document;
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputDocument.id = document2.id;
                    tL_inputDocument.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    tL_inputDocument.file_reference = bArr2;
                    tL_inputRichMessage.documents.add(tL_inputDocument);
                }
            }
        }
        o2dVar.text = tL_inputRichMessage;
        if (selectedTab3 == 0) {
            o2dVar.translate_to_lang = z7e.F(this.m2);
            TL_aicompose.AiComposeTone aiComposeTone = this.o2;
            o2dVar.tone = aiComposeTone != null ? TL_aicompose.InputAiComposeTone.from(aiComposeTone) : TL_aicompose.InputAiComposeTone.fromDefault(str);
            o2dVar.emojify = this.p2;
        } else if (selectedTab3 == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.t2.getSelectedTone();
            if (selectedTone instanceof t0) {
                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                inputaicomposetonesingleuse.custom_prompt = TextUtils.isEmpty(this.E2) ? "" : this.E2;
                o2dVar.tone = inputaicomposetonesingleuse;
            } else if (selectedTone instanceof TL_aicompose.TL_aiComposeTone) {
                TL_aicompose.inputAiComposeToneID inputaicomposetoneid = new TL_aicompose.inputAiComposeToneID();
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) selectedTone;
                inputaicomposetoneid.id = tL_aiComposeTone.id;
                inputaicomposetoneid.access_hash = tL_aiComposeTone.access_hash;
                o2dVar.tone = inputaicomposetoneid;
            } else if (selectedTone instanceof TL_aicompose.TL_aiComposeToneDefault) {
                TL_aicompose.inputAiComposeToneDefault inputaicomposetonedefault = new TL_aicompose.inputAiComposeToneDefault();
                inputaicomposetonedefault.tone = ((TL_aicompose.TL_aiComposeToneDefault) selectedTone).tone;
                o2dVar.tone = inputaicomposetonedefault;
            }
            o2dVar.emojify = this.p2;
        } else if (selectedTab3 == 2) {
            o2dVar.proofread = true;
        }
        o2d o2dVar2 = this.Y2[selectedTab3];
        if (o2dVar2 != null && o2dVar2.proofread == o2dVar.proofread && o2dVar2.emojify == o2dVar.emojify && TL_aicompose.InputAiComposeTone.equals(o2dVar2.tone, o2dVar.tone) && TextUtils.equals(o2dVar2.translate_to_lang, o2dVar.translate_to_lang)) {
            return;
        }
        if (o2dVar.emojify || o2dVar.proofread || o2dVar.tone != null || o2dVar.translate_to_lang != null) {
            this.W2 = true;
            this.F2 = false;
            p1(true);
            j4b titleTextView2 = a11Var.getTitleTextView();
            titleTextView2.i(this.O2);
            this.O2.start();
            if (selectedTab3 == 0) {
                this.T1 = true;
            } else if (selectedTab3 == 1) {
                this.W1 = true;
            } else if (selectedTab3 == 2) {
                this.Z1 = true;
            }
            this.V2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(o2dVar, new oc(b), new e((Object) this, (Object) titleTextView2, selectedTab3, (Object) o2dVar, (byte) 1));
            this.P2.O(true);
        }
    }

    public final void i1(int i, int i2, boolean z) {
        if (this.i2 != null) {
            j6c b1 = b1();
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

    public final void j1(long j, boolean z, bge bgeVar) {
        this.f2 = j;
        this.g2 = z;
        this.h2 = bgeVar;
        if (this.R2 != null) {
            return;
        }
        h0 h0Var = new h0(21, this.K0, getContext(), false);
        this.R2 = h0Var;
        Switch checkBox = h0Var.getCheckBox();
        int i = fqd.G6;
        int i2 = fqd.xi;
        int i3 = fqd.X5;
        checkBox.d(i, i2, i3, i3);
        this.R2.setBackground(fqd.d0(fqd.u0(fqd.d6, this.K0), 2, -1));
        this.R2.setOnClickListener(new b(this, (byte) 8));
    }

    public final void k1(j6c j6cVar) {
        this.S1 = j6cVar;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < j6cVar.blocks.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            Y0(j6cVar.blocks.get(i), sb);
        }
        cyg.b(sb.toString(), new c(this, (byte) 0), new ke3((byte) 1), false);
        r1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1(CharSequence charSequence) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.toString());
            Class[] clsArr = {yod.class, qo2.class, c8b.class, gbe.class, fbe.class, cbe.class, dbe.class, ex4.class, bbe.class, abe.class, ao.class};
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
        cyg.b(charSequence.toString(), new c(this, (byte) 1), new ke3((byte) 2), false);
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            int u0 = fqd.u0(fqd.U6, this.K0);
            if (u0 != this.Z2) {
                this.Z2 = u0;
                p0(u0);
                this.y2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void m1(TL_aicompose.AiComposeTone aiComposeTone) {
        this.o2 = aiComposeTone;
        this.n2 = (aiComposeTone == null || TextUtils.isEmpty(aiComposeTone.title)) ? null : aiComposeTone.title;
        W0();
        h1();
        this.P2.O(true);
    }

    public final void o1() {
        SpannableStringBuilder spannableStringBuilder;
        float f;
        if (d1()) {
            rd b = sd.b(this.a, this.f2);
            rd X0 = X0();
            if (b != null && X0 != null && (b.f != X0.f || b.a != X0.a || b.b != X0.b || !TextUtils.equals(b.c, X0.c) || !TL_aicompose.InputAiComposeTone.equals(sd.d(b.d), sd.d(X0.d)) || !TextUtils.equals(b.e, X0.e))) {
                sd.e(this.a, this.f2, X0);
                az1 az1Var = this.S2;
                if (az1Var != null) {
                    az1Var.run();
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
                    h0Var2.R.setInterpolator(c93.h);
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
        y71 y71Var = this.A2;
        if (z2) {
            y71Var.setText(oo6.M0(2131747396, null));
            y71Var.setOnClickListener(new b(this, r4));
        } else {
            z0 z0Var = this.s2;
            if ((z0Var != null ? z0Var.getSelectedTab() : 0) == 1 && (this.t2.getSelectedTone() instanceof t0) && !TextUtils.equals(this.w2.getText().toString(), this.E2)) {
                y71Var.setText(oo6.M0(2131754012, null));
                y71Var.setOnClickListener(new b(this, b2));
            } else if (this.e2 == null && this.d2 == null) {
                y71Var.setText(oo6.M0(2131747396, null));
                y71Var.setOnClickListener(new b(this, (byte) 3));
            } else {
                y71Var.setText(oo6.M0(2131754999, null));
                y71Var.setOnClickListener(new b(this, b));
            }
        }
        boolean z3 = this.W2;
        zde zdeVar = this.K2;
        if (zdeVar != null) {
            an.r(zdeVar);
            this.K2 = null;
        }
        if (z3 != this.I2) {
            long max = z3 ? 150L : Math.max(0L, 300 - (SystemClock.uptimeMillis() - this.J2));
            zde zdeVar2 = new zde(b2, this, z3);
            this.K2 = zdeVar2;
            if (max <= 0) {
                zdeVar2.run();
            } else {
                an.i3(zdeVar2, max);
            }
        }
        if (z && this.H2 == this.G2) {
            return;
        }
        boolean z4 = this.G2;
        this.H2 = z4;
        y71 y71Var2 = this.z2;
        LinearLayout linearLayout = this.y2;
        if (!z) {
            y71Var2.setVisibility(z4 ? 0 : 8);
            y71Var2.setAlpha(this.G2 ? 1.0f : 0.0f);
            linearLayout.setVisibility(this.G2 ? (byte) 8 : (byte) 0);
            linearLayout.setAlpha(this.G2 ? 0.0f : 1.0f);
            return;
        }
        y71Var2.setVisibility(0);
        linearLayout.setVisibility(0);
        ViewPropertyAnimator alpha = y71Var2.animate().alpha(this.G2 ? 1.0f : 0.0f);
        c93 c93Var = c93.h;
        alpha.setInterpolator(c93Var).setDuration(320L).withEndAction(new a(this, b2)).start();
        linearLayout.animate().alpha(this.G2 ? 0.0f : 1.0f).setInterpolator(c93Var).setDuration(320L).withEndAction(new a(this, b)).start();
    }

    public final void q1() {
        String str = this.E2;
        p04 p04Var = this.w2;
        boolean equals = TextUtils.equals(str, p04Var.d.getText().toString());
        boolean z = !equals;
        if (this.D2 == z) {
            return;
        }
        ViewPropertyAnimator animate = p04Var.d.animate();
        this.D2 = z;
        g09.t(animate, !equals ? 1.0f : 0.5f, 320L);
        this.P2.O(true);
    }

    public final void r1() {
        z0 z0Var = this.t2;
        TL_aicompose.AiComposeTone selectedTone = z0Var.getSelectedTone();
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
            z0Var.b((TL_aicompose.AiComposeTone) obj, new g(this, b));
        }
        if (selectedTone != z0Var.getSelectedTone()) {
            z0Var.d(null, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        String str;
        z0 z0Var;
        super.show();
        a11 a11Var = this.n1;
        if (a11Var != null) {
            a11Var.setTitle(F0());
        }
        int i = (this.g2 || (this.i2 == null && this.h2 == null)) ? 8 : 0;
        y71 y71Var = this.B2;
        y71Var.setVisibility(i);
        String str2 = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131745196, null));
        gr2 gr2Var = new gr2(this.g2 ? R.drawable.filled_profile_edit_24 : R.drawable.send_plane_24, 0);
        gr2Var.s = an.M(1.0f);
        spannableStringBuilder.setSpan(gr2Var, 0, spannableStringBuilder.length(), 33);
        y71Var.setText(spannableStringBuilder);
        if (!this.T2 && d1()) {
            this.T2 = true;
            rd b = sd.b(this.a, this.f2);
            if (b != null) {
                int i2 = b.f;
                z0 z0Var2 = this.s2;
                if (i2 == 1) {
                    TL_aicompose.AiComposeTone a = sd.a(this.a, b.d);
                    if (a != null && (z0Var = this.t2) != null) {
                        this.p2 = b.b;
                        z0Var2.c(1, false);
                        z0Var.d(a, false);
                    }
                } else if (i2 == 0 && (str = b.c) != null) {
                    this.p2 = b.b;
                    this.m2 = str;
                    TL_aicompose.AiComposeTone a2 = sd.a(this.a, b.d);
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

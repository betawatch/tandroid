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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b1 extends oy0 implements hq7 {
    public final d51 A2;
    public final d51 B2;
    public final d51 C2;
    public final FrameLayout D2;
    public boolean E2;
    public String F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public long K2;
    public vec L2;
    public final int[] M2;
    public final int[] N2;
    public String O2;
    public p59 P2;
    public jdc Q2;
    public boolean R2;
    public CharSequence S1;
    public i0 S2;
    public TL_iv.RichMessage T1;
    public iw1 T2;
    public boolean U1;
    public boolean U2;
    public CharSequence V1;
    public j0 V2;
    public TL_iv.RichMessage W1;
    public int W2;
    public boolean X1;
    public boolean X2;
    public CharSequence Y1;
    public final TLRPC.TL_messages_composeMessageWithAI[] Y2;
    public TL_iv.RichMessage Z1;
    public final TLRPC.TL_messages_composeRichMessageWithAI[] Z2;
    public boolean a2;
    public int a3;
    public CharSequence b2;
    public TL_iv.RichMessage c2;
    public CharSequence d2;
    public ngc e2;
    public ngc f2;
    public long g2;
    public boolean h2;
    public kgc i2;
    public nw1 j2;
    public final boolean[] k2;
    public final boolean[] l2;
    public String m2;
    public String n2;
    public String o2;
    public TL_aicompose.AiComposeTone p2;
    public boolean q2;
    public final jc r2;
    public final FrameLayout s2;
    public final a1 t2;
    public final a1 u2;
    public final ImageView v2;
    public final FrameLayout w2;
    public final nu3 x2;
    public ni5 y2;
    public final LinearLayout z2;

    public b1(Context context, trb trbVar) {
        super(context, null, true, true, 2, trbVar);
        this.k2 = new boolean[1];
        this.l2 = new boolean[1];
        this.M2 = new int[2];
        this.N2 = new int[2];
        this.R2 = true;
        this.W2 = -1;
        byte b = 3;
        this.Y2 = new TLRPC.TL_messages_composeMessageWithAI[3];
        this.Z2 = new TLRPC.TL_messages_composeRichMessageWithAI[3];
        jc Q1 = ef7.s1(this.a).Q1();
        this.r2 = Q1;
        Q1.b();
        Q1.d = true;
        ImageView imageView = new ImageView(context);
        this.v2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = xrb.G6;
        vsb.s(imageView, i, trbVar, PorterDuff.Mode.SRC_ATOP);
        hf0 f0 = xrb.f0(xrb.p1(0.1f, xrb.v0(i, this.J0)), 1, -1);
        rsb K = vsb.K(0.1f, i);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, K, trbVar);
        this.o1.addView(imageView, rwe.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        c3f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s2 = frameLayout;
        a1 a1Var = new a1(context, this.a, 0, false, trbVar);
        this.t2 = a1Var;
        a1Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        int M = hl.M(28.0f);
        int i2 = xrb.d6;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i2, trbVar));
        rsb M2 = vsb.M(i2);
        a1Var.setBackground(b0);
        vsb.j(a1Var, b0, M2, null, trbVar);
        a1Var.setRoundRadius(28);
        a1Var.a(R.drawable.outline_ai_translate2, xd6.M0(2131754959, null), new h(this, b));
        a1Var.a(R.drawable.menu_rewrite, xd6.M0(2131754960, null), new h(this, b));
        a1Var.a(R.drawable.menu_proofread, xd6.M0(2131754961, null), new h(this, b));
        a1Var.c(1, true);
        frameLayout.addView(a1Var, rwe.d(-1, -1.0f, lq7.D1, 12.0f, 0.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w2 = frameLayout2;
        nu3 nu3Var = new nu3(context, xd6.M0(2131754043, null), true, false, ef7.s1(this.a).l4.c0.f(), trbVar);
        this.x2 = nu3Var;
        mu3 mu3Var = nu3Var.d;
        mu3Var.setImeOptions(6);
        mu3Var.setMaxLines(5);
        ShapeDrawable b02 = xrb.b0(hl.M(20.0f), xrb.v0(i2, trbVar));
        rsb M3 = vsb.M(i2);
        nu3Var.setBackground(b02);
        vsb.j(nu3Var, b02, M3, null, trbVar);
        mu3Var.addTextChangedListener(new v(this));
        frameLayout2.addView(nu3Var, rwe.c(-2.0f, -1));
        byte b2 = 0;
        frameLayout2.setPadding(hl.M(6.0f), 0, hl.M(6.0f), 0);
        mu3Var.setPadding(hl.M(11.0f), hl.M(15.0f), hl.M(53.0f), hl.M(15.0f));
        a1 a1Var2 = new a1(context, this.a, 0, true, trbVar);
        this.u2 = a1Var2;
        a1Var2.setDivider(true);
        a1Var2.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        a1Var2.setRoundRadius(12);
        a1Var2.w = new r(this, trbVar, context, b2);
        w1();
        a1Var2.c(-1, true);
        String H0 = p7c.H0();
        this.n2 = H0;
        if (H0 == null) {
            this.n2 = y8c.i();
        }
        this.F1 = false;
        this.E1 = hl.M(12.0f);
        this.u1 = 0.35f;
        int i3 = xrb.a7;
        t0(xrb.v0(i3, this.J0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.z2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(hl.M(12.0f), hl.M(6.0f), hl.M(12.0f), hl.M(12.0f));
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, xrb.v0(i3, this.J0)), xrb.v0(i3, this.J0), xrb.v0(i3, this.J0)}));
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.setRoundRadius(24);
        this.B2 = d51Var;
        d51Var.setScaleLoading(true);
        linearLayout.addView(d51Var, rwe.p(-1, 48, 1.0f, lq7.D1));
        d51 i4 = irb.i(24, trbVar, context, true);
        this.C2 = i4;
        i4.setOnClickListener(new b(this, (byte) 10));
        i4.setOnLongClickListener(new s(this, trbVar, context, b2));
        linearLayout.addView(i4, rwe.t(48, 48, 5, 10, 0, 0, 0));
        d51 i5 = irb.i(24, trbVar, context, true);
        this.A2 = i5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131754988, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "x50");
        spannableStringBuilder.setSpan(new t0(), length, spannableStringBuilder.length(), 33);
        i5.setText(spannableStringBuilder);
        i5.setOnClickListener(new t(this, trbVar, b2));
        FrameLayout.LayoutParams e = rwe.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.u0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(linearLayout, e);
        FrameLayout.LayoutParams d = rwe.d(-1, 48.0f, 80, 12.0f, 6.0f, 12.0f, 12.0f);
        int i8 = d.leftMargin;
        int i9 = this.u0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(i5, d);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.D2 = frameLayout3;
        FrameLayout.LayoutParams d2 = rwe.d(-1, 200.0f, 80, 0.0f, 0.0f, 0.0f, 60.0f);
        int i10 = d2.leftMargin;
        int i11 = this.u0;
        d2.leftMargin = i10 + i11;
        d2.rightMargin += i11;
        this.b.addView(frameLayout3, d2);
        u1(false);
        ra9 ra9Var = this.n1;
        int i12 = this.u0;
        ra9Var.setPadding(i12, 0, i12, hl.M(66.0f));
        this.n1.setClipToPadding(false);
        this.n1.u1();
        this.n1.setOnItemClickListener(new u(this, b2));
        this.I1 = true;
        x xVar = new x(this);
        xVar.m = false;
        xVar.C = false;
        xVar.o(v43.h);
        xVar.n(300L);
        this.n1.setItemAnimator(xVar);
        this.n1.setOnScrollListener(new y(this, b2));
        this.Q2.O(false);
        hl.d3(new a(this, b2));
        lq7.f(this.a).b(this, lq7.a4);
    }

    public static void d1(TL_iv.PageBlock pageBlock, StringBuilder sb) {
        if ((pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter)) {
            e1(pageBlock.text, sb);
            return;
        }
        if ((pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockCollage)) {
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption != null) {
                e1(pageCaption.text, sb);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
            if (richText != null) {
                e1(richText, sb);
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
                    e1(((TL_iv.TL_pageListItemText) pageListItem).text, sb);
                } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList = ((TL_iv.TL_pageListItemBlocks) pageListItem).blocks;
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (i2 > 0) {
                            sb.append("\n");
                        }
                        d1(arrayList.get(i2), sb);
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
                    e1(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem).text, sb);
                } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList2 = ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem).blocks;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        if (i4 > 0) {
                            sb.append("\n");
                        }
                        d1(arrayList2.get(i4), sb);
                    }
                }
            }
        }
    }

    public static void e1(TL_iv.RichText richText, StringBuilder sb) {
        if (richText instanceof TL_iv.textPlain) {
            sb.append(((TL_iv.textPlain) richText).text);
            return;
        }
        if (!(richText instanceof TL_iv.textConcat)) {
            if (richText != null) {
                e1(richText.text, sb);
            }
        } else {
            TL_iv.textConcat textconcat = (TL_iv.textConcat) richText;
            for (int i = 0; i < textconcat.texts.size(); i++) {
                e1(textconcat.texts.get(i), sb);
            }
        }
    }

    public static void f1(TL_iv.PageBlock pageBlock, SpannableStringBuilder spannableStringBuilder) {
        if ((pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter)) {
            spannableStringBuilder.append((CharSequence) cq9.r(pageBlock.text, pageBlock, true));
            return;
        }
        if ((pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockCollage)) {
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption != null) {
                spannableStringBuilder.append((CharSequence) cq9.r(pageCaption.text, null, true));
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
            if (richText != null) {
                spannableStringBuilder.append((CharSequence) cq9.r(richText, null, true));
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
                    spannableStringBuilder.append((CharSequence) cq9.r(((TL_iv.TL_pageListItemText) pageListItem).text, null, true));
                } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList = ((TL_iv.TL_pageListItemBlocks) pageListItem).blocks;
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (i2 > 0) {
                            spannableStringBuilder.append("\n");
                        }
                        f1(arrayList.get(i2), spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) cq9.r(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem).text, null, true));
                } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList2 = ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem).blocks;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        if (i4 > 0) {
                            spannableStringBuilder.append("\n");
                        }
                        f1(arrayList2.get(i4), spannableStringBuilder);
                    }
                }
            }
        }
    }

    public static void s1(e31 e31Var, int i) {
        if (e31Var.X() == null) {
            return;
        }
        gr grVar = ef7.s1(i).l4;
        boolean p = wec.h(i).p();
        e31Var.I(!p ? R.raw.star_premium_2 : R.raw.error, xd6.M0(2131754973, null), hl.O2(!p ? xd6.a0(null, null, 2131754974, Integer.valueOf(grVar.d0.f()), Integer.valueOf(grVar.e0.f())) : xd6.a0(null, null, 2131754975, Integer.valueOf(grVar.e0.f())), -1, 0, new i(e31Var, (byte) 0), null)).j();
    }

    @Override // oy0
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, true, new c(this, (byte) 0), this.J0);
        this.Q2 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        if (this.O2 == null) {
            this.O2 = xd6.M0(2131755003, null);
            p59 p59Var = new p59(R.raw.emoji_stars, hl.M(24.0f), hl.M(24.0f));
            this.P2 = p59Var;
            p59Var.E(true);
            this.P2.F(1);
        }
        return this.O2;
    }

    @Override // oy0
    public final void M0(float f) {
        float f2 = 1.0f - f;
        ImageView imageView = this.v2;
        imageView.setAlpha(f2);
        imageView.setScaleX(hl.S1(0.6f, 1.0f, f2));
        imageView.setScaleY(hl.S1(0.6f, 1.0f, f2));
    }

    public final void Z0(jw5 jw5Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = xrb.E8;
        int i2 = xrb.F8;
        a8 a8Var = new a8(1, this.J0, getContext(), false, false);
        a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        a8Var.setText(str);
        a8Var.setChecked(z);
        a8Var.d(xrb.v0(i, this.J0), xrb.v0(i2, this.J0));
        a8Var.setSelectorColor(xrb.p1(0.12f, xrb.v0(i, this.J0)));
        a8Var.setOnClickListener(new q(jw5Var, z, runnable, (byte) 0));
        linearLayout.addView(a8Var, rwe.o(-1, -2));
    }

    public final TLRPC.TL_messages_composeMessageWithAI a1(int i) {
        TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = new TLRPC.TL_messages_composeMessageWithAI();
        if (i == 0) {
            tL_messages_composeMessageWithAI.translate_to_lang = y8c.D(this.n2);
            TL_aicompose.AiComposeTone aiComposeTone = this.p2;
            tL_messages_composeMessageWithAI.tone = aiComposeTone != null ? TL_aicompose.InputAiComposeTone.from(aiComposeTone) : TL_aicompose.InputAiComposeTone.fromDefault(null);
            tL_messages_composeMessageWithAI.emojify = this.q2;
            return tL_messages_composeMessageWithAI;
        }
        if (i != 1) {
            if (i == 2) {
                tL_messages_composeMessageWithAI.proofread = true;
            }
            return tL_messages_composeMessageWithAI;
        }
        TL_aicompose.AiComposeTone selectedTone = this.u2.getSelectedTone();
        if (selectedTone instanceof u0) {
            TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
            inputaicomposetonesingleuse.custom_prompt = TextUtils.isEmpty(this.F2) ? "" : this.F2;
            tL_messages_composeMessageWithAI.tone = inputaicomposetonesingleuse;
        } else if (selectedTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.inputAiComposeToneID inputaicomposetoneid = new TL_aicompose.inputAiComposeToneID();
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) selectedTone;
            inputaicomposetoneid.id = tL_aiComposeTone.id;
            inputaicomposetoneid.access_hash = tL_aiComposeTone.access_hash;
            tL_messages_composeMessageWithAI.tone = inputaicomposetoneid;
        } else if (selectedTone instanceof TL_aicompose.TL_aiComposeToneDefault) {
            TL_aicompose.inputAiComposeToneDefault inputaicomposetonedefault = new TL_aicompose.inputAiComposeToneDefault();
            inputaicomposetonedefault.tone = ((TL_aicompose.TL_aiComposeToneDefault) selectedTone).tone;
            tL_messages_composeMessageWithAI.tone = inputaicomposetonedefault;
        }
        tL_messages_composeMessageWithAI.emojify = this.q2;
        return tL_messages_composeMessageWithAI;
    }

    public final void b1() {
        if (this.W2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.W2, true);
            this.W2 = -1;
        }
        this.X2 = false;
        xpa titleTextView = this.o1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.i(null);
        }
    }

    public final ec c1() {
        a1 a1Var = this.t2;
        if (a1Var == null) {
            return null;
        }
        int selectedTab = a1Var.getSelectedTab();
        TLRPC.TL_messages_composeMessageWithAI a1 = a1(selectedTab);
        boolean z = a1.proofread;
        if (!z && a1.translate_to_lang == null && a1.tone == null) {
            return null;
        }
        TL_aicompose.InputAiComposeTone inputAiComposeTone = a1.tone;
        if (inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse) {
            return null;
        }
        ec ecVar = new ec();
        ecVar.f = selectedTab;
        ecVar.a = z;
        ecVar.b = a1.emojify;
        ecVar.c = a1.translate_to_lang;
        ecVar.d = inputAiComposeTone;
        if (selectedTab == 0) {
            String F0 = p7c.F0(p7c.K0(this.n2, null, null));
            if (this.o2 != null) {
                F0 = uv6.p(this.o2, " ", F0, new StringBuilder());
            }
            ecVar.e = F0;
        } else if (selectedTab == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.u2.getSelectedTone();
            ecVar.e = ((selectedTone instanceof u0) || selectedTone == null || TextUtils.isEmpty(selectedTone.title)) ? xd6.M0(2131754960, null) : selectedTone.title;
        } else {
            ecVar.e = xd6.M0(2131754961, null);
        }
        if (ecVar.b) {
            ecVar.e = b00.k(new StringBuilder(), ecVar.e, " + Emoji");
        }
        return ecVar;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.a4) {
            w1();
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        lq7.f(this.a).n(this, lq7.a4);
        jc jcVar = this.r2;
        if (jcVar != null) {
            jcVar.d = false;
        }
        super.dismiss();
    }

    @Override // oy0, nx0
    public final void f0() {
        super.f0();
        ValueAnimator valueAnimator = this.P0;
        LinearLayout linearLayout = this.z2;
        if (valueAnimator != null) {
            linearLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            linearLayout.setTranslationY(0.0f);
        }
    }

    public final TL_iv.RichMessage g1() {
        if (this.X2) {
            return null;
        }
        int selectedTab = this.t2.getSelectedTab();
        if (selectedTab == 0) {
            if (this.U1) {
                return null;
            }
            return this.W1;
        }
        if (selectedTab == 2) {
            if (this.a2) {
                return null;
            }
            return this.c2;
        }
        if (this.X1) {
            return null;
        }
        TL_iv.RichMessage richMessage = this.Z1;
        return richMessage == null ? this.T1 : richMessage;
    }

    public final CharSequence h1() {
        if (j1()) {
            TL_iv.RichMessage g1 = g1();
            if (g1 == null) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < g1.blocks.size(); i++) {
                if (i > 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                }
                f1(g1.blocks.get(i), spannableStringBuilder);
            }
            return spannableStringBuilder;
        }
        if (this.X2) {
            return null;
        }
        int selectedTab = this.t2.getSelectedTab();
        if (selectedTab == 0) {
            if (this.U1) {
                return null;
            }
            return this.V1;
        }
        if (selectedTab == 2) {
            if (this.a2) {
                return null;
            }
            return this.d2;
        }
        if (this.X1) {
            return null;
        }
        CharSequence charSequence = this.Y1;
        return charSequence == null ? this.S1 : charSequence;
    }

    public final boolean i1() {
        return (this.S2 == null || this.i2 == null || this.h2 || j1() || this.g2 == 0) ? false : true;
    }

    public final boolean j1() {
        return this.T1 != null;
    }

    public final void k1(boolean z) {
        View view;
        if (this.y2 != null) {
            int i = 0;
            while (true) {
                ra9 ra9Var = this.n1;
                if (i >= ra9Var.getChildCount()) {
                    view = null;
                    break;
                }
                view = ra9Var.getChildAt(i);
                acc G = this.Q2.G(RecyclerView.S(view) - 1);
                if (G != null && G.c == this.u2) {
                    break;
                } else {
                    i++;
                }
            }
            ni5 ni5Var = this.y2;
            if (view == null) {
                if (!z) {
                    ni5Var.setVisibility(4);
                    return;
                } else {
                    ni5Var.setVisibility(4);
                    this.y2.f(true);
                    return;
                }
            }
            ni5Var.setVisibility(0);
            view.getLocationInWindow(this.M2);
            ((View) this.y2.getParent()).getLocationInWindow(this.N2);
            float scaleY = (view.getScaleY() * view.getHeight()) + (r7[1] - r1[1]);
            if (Math.abs(this.y2.getTranslationY() - scaleY) > 0.5f) {
                this.y2.setTranslationY(scaleY);
            }
        }
    }

    public final acc l1(int i, TL_iv.RichMessage richMessage, boolean z) {
        if (richMessage == null) {
            richMessage = this.T1;
        }
        int i2 = nn9.b;
        acc K = acc.K(nn9.class);
        K.H = richMessage;
        K.d = i;
        K.e = z;
        return K;
    }

    public final void m1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        String str;
        t1();
        boolean j1 = j1();
        ky0 ky0Var = this.o1;
        a1 a1Var = this.t2;
        byte b = 0;
        if (!j1) {
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            CharSequence[] charSequenceArr = {this.S1};
            tL_textWithEntities.entities = qu6.d0(this.a).Y(charSequenceArr, true, true);
            CharSequence charSequence4 = charSequenceArr[0];
            tL_textWithEntities.text = charSequence4 != null ? charSequence4.toString() : "";
            int selectedTab = a1Var.getSelectedTab();
            TLRPC.TL_messages_composeMessageWithAI a1 = a1(selectedTab);
            a1.text = tL_textWithEntities;
            TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = this.Y2[selectedTab];
            if (tL_messages_composeMessageWithAI != null && tL_messages_composeMessageWithAI.proofread == a1.proofread && tL_messages_composeMessageWithAI.emojify == a1.emojify && TL_aicompose.InputAiComposeTone.equals(tL_messages_composeMessageWithAI.tone, a1.tone) && TextUtils.equals(tL_messages_composeMessageWithAI.translate_to_lang, a1.translate_to_lang)) {
                return;
            }
            if (a1.emojify || a1.proofread || a1.tone != null || a1.translate_to_lang != null) {
                this.X2 = true;
                this.G2 = false;
                u1(true);
                xpa titleTextView = ky0Var.getTitleTextView();
                titleTextView.i(this.P2);
                this.P2.start();
                int selectedTab2 = a1Var.getSelectedTab();
                CharSequence charSequence5 = this.S1;
                if (selectedTab2 == 0 && (charSequence3 = this.V1) != null) {
                    charSequence5 = charSequence3;
                }
                if (selectedTab2 == 1 && (charSequence2 = this.Y1) != null) {
                    charSequence5 = charSequence2;
                }
                CharSequence charSequence6 = (selectedTab2 != 2 || (charSequence = this.b2) == null) ? charSequence5 : charSequence;
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(hl.M(16.0f));
                int M = hl.q.x - hl.M(64.0f);
                int i = this.u0;
                int b2 = xxe.b(new StaticLayout(charSequence6, textPaint, (M - i) - i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount(), 1, 10);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < b2; i2++) {
                    if (i2 > 0) {
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                    int M2 = hl.M((int) (Math.random() * 50.0d));
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) xd6.M0(2131748525, null));
                    gd6 gd6Var = new gd6(null, M2, 0, null);
                    gd6Var.f = hl.M(6.0f);
                    gd6Var.h = 0.5f;
                    gd6Var.n = true;
                    spannableStringBuilder.setSpan(gd6Var, length, spannableStringBuilder.length(), 33);
                }
                if (selectedTab == 0) {
                    this.U1 = true;
                    this.V1 = spannableStringBuilder;
                } else if (selectedTab == 1) {
                    this.X1 = true;
                    this.Y1 = spannableStringBuilder;
                } else if (selectedTab == 2) {
                    this.a2 = true;
                    this.b2 = spannableStringBuilder;
                }
                this.W2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(a1, new ic(b), new f((Object) this, (Object) titleTextView, selectedTab, (Object) a1, (byte) 0));
                this.Q2.O(true);
                return;
            }
            return;
        }
        int selectedTab3 = a1Var.getSelectedTab();
        TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
        tL_messages_composeRichMessageWithAI.flags |= 16;
        TL_iv.RichMessage richMessage = this.T1;
        TL_iv.TL_inputRichMessage tL_inputRichMessage = new TL_iv.TL_inputRichMessage();
        if (richMessage == null) {
            str = null;
        } else {
            tL_inputRichMessage.rtl = richMessage.rtl;
            tL_inputRichMessage.blocks = new ArrayList<>(richMessage.blocks.size());
            for (int i3 = 0; i3 < richMessage.blocks.size(); i3++) {
                tL_inputRichMessage.blocks.add(kba.x0(richMessage.blocks.get(i3)));
            }
            ArrayList<TLRPC.Photo> arrayList = richMessage.photos;
            if (arrayList != null && !arrayList.isEmpty()) {
                tL_inputRichMessage.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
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
            ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                tL_inputRichMessage.flags |= 8;
                ArrayList<TLRPC.Document> arrayList4 = richMessage.documents;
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
        tL_messages_composeRichMessageWithAI.text = tL_inputRichMessage;
        if (selectedTab3 == 0) {
            tL_messages_composeRichMessageWithAI.translate_to_lang = y8c.D(this.n2);
            TL_aicompose.AiComposeTone aiComposeTone = this.p2;
            tL_messages_composeRichMessageWithAI.tone = aiComposeTone != null ? TL_aicompose.InputAiComposeTone.from(aiComposeTone) : TL_aicompose.InputAiComposeTone.fromDefault(str);
            tL_messages_composeRichMessageWithAI.emojify = this.q2;
        } else if (selectedTab3 == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.u2.getSelectedTone();
            if (selectedTone instanceof u0) {
                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                inputaicomposetonesingleuse.custom_prompt = TextUtils.isEmpty(this.F2) ? "" : this.F2;
                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
            } else if (selectedTone instanceof TL_aicompose.TL_aiComposeTone) {
                TL_aicompose.inputAiComposeToneID inputaicomposetoneid = new TL_aicompose.inputAiComposeToneID();
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) selectedTone;
                inputaicomposetoneid.id = tL_aiComposeTone.id;
                inputaicomposetoneid.access_hash = tL_aiComposeTone.access_hash;
                tL_messages_composeRichMessageWithAI.tone = inputaicomposetoneid;
            } else if (selectedTone instanceof TL_aicompose.TL_aiComposeToneDefault) {
                TL_aicompose.inputAiComposeToneDefault inputaicomposetonedefault = new TL_aicompose.inputAiComposeToneDefault();
                inputaicomposetonedefault.tone = ((TL_aicompose.TL_aiComposeToneDefault) selectedTone).tone;
                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonedefault;
            }
            tL_messages_composeRichMessageWithAI.emojify = this.q2;
        } else if (selectedTab3 == 2) {
            tL_messages_composeRichMessageWithAI.proofread = true;
        }
        TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI2 = this.Z2[selectedTab3];
        if (tL_messages_composeRichMessageWithAI2 != null && tL_messages_composeRichMessageWithAI2.proofread == tL_messages_composeRichMessageWithAI.proofread && tL_messages_composeRichMessageWithAI2.emojify == tL_messages_composeRichMessageWithAI.emojify && TL_aicompose.InputAiComposeTone.equals(tL_messages_composeRichMessageWithAI2.tone, tL_messages_composeRichMessageWithAI.tone) && TextUtils.equals(tL_messages_composeRichMessageWithAI2.translate_to_lang, tL_messages_composeRichMessageWithAI.translate_to_lang)) {
            return;
        }
        if (tL_messages_composeRichMessageWithAI.emojify || tL_messages_composeRichMessageWithAI.proofread || tL_messages_composeRichMessageWithAI.tone != null || tL_messages_composeRichMessageWithAI.translate_to_lang != null) {
            this.X2 = true;
            this.G2 = false;
            u1(true);
            xpa titleTextView2 = ky0Var.getTitleTextView();
            titleTextView2.i(this.P2);
            this.P2.start();
            if (selectedTab3 == 0) {
                this.U1 = true;
            } else if (selectedTab3 == 1) {
                this.X1 = true;
            } else if (selectedTab3 == 2) {
                this.a2 = true;
            }
            this.W2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_composeRichMessageWithAI, new ic(b), new f((Object) this, (Object) titleTextView2, selectedTab3, (Object) tL_messages_composeRichMessageWithAI, (byte) 1));
            this.Q2.O(true);
        }
    }

    public final void n1(int i, int i2, boolean z) {
        if (this.j2 != null) {
            TL_iv.RichMessage g1 = g1();
            if (g1 != null) {
                this.j2.a(g1, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
                return;
            }
            return;
        }
        if (this.i2 == null || h1() == null) {
            return;
        }
        this.i2.a(h1(), Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
    }

    public final void o1(long j, boolean z, kgc kgcVar) {
        this.g2 = j;
        this.h2 = z;
        this.i2 = kgcVar;
        if (this.S2 != null) {
            return;
        }
        i0 i0Var = new i0(21, this.J0, getContext(), false);
        this.S2 = i0Var;
        Switch checkBox = i0Var.getCheckBox();
        int i = xrb.M6;
        int i2 = xrb.Fi;
        int i3 = xrb.d6;
        checkBox.d(i, i2, i3, i3);
        this.S2.setBackground(xrb.f0(xrb.v0(xrb.j6, this.J0), 2, -1));
        this.S2.setOnClickListener(new b(this, (byte) 8));
    }

    public final void p1(TL_iv.RichMessage richMessage) {
        this.T1 = richMessage;
        StringBuilder sb = new StringBuilder();
        byte b = 0;
        for (int i = 0; i < richMessage.blocks.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            d1(richMessage.blocks.get(i), sb);
        }
        uve.b(sb.toString(), new d(this, (byte) 0), new e(b), false);
        w1();
    }

    @Override // nx0
    public final void q0() {
        try {
            super.q0();
            int v0 = xrb.v0(xrb.a7, this.J0);
            if (v0 != this.a3) {
                this.a3 = v0;
                t0(v0);
                this.z2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q1(CharSequence charSequence) {
        String str;
        byte b = 1;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.toString());
            Class[] clsArr = {qqb.class, tk2.class, rta.class, hcc.class, gcc.class, dcc.class, ecc.class, qp4.class, ccc.class, bcc.class, hm.class};
            for (int i = 0; i < 11; i++) {
                for (Object obj : spanned.getSpans(0, spanned.length(), clsArr[i])) {
                    spannableStringBuilder.setSpan(obj, spanned.getSpanStart(obj), spanned.getSpanEnd(obj), 33);
                }
            }
            str = spannableStringBuilder;
        } else {
            str = charSequence.toString();
        }
        this.S1 = str;
        uve.b(charSequence.toString(), new d(this, (byte) 1), new e(b), false);
    }

    public final void r1(TL_aicompose.AiComposeTone aiComposeTone) {
        this.p2 = aiComposeTone;
        this.o2 = (aiComposeTone == null || TextUtils.isEmpty(aiComposeTone.title)) ? null : aiComposeTone.title;
        b1();
        m1();
        this.Q2.O(true);
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        String str;
        a1 a1Var;
        super.show();
        ky0 ky0Var = this.o1;
        if (ky0Var != null) {
            ky0Var.setTitle(K0());
        }
        int i = (this.h2 || (this.j2 == null && this.i2 == null)) ? 8 : 0;
        d51 d51Var = this.C2;
        d51Var.setVisibility(i);
        String str2 = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131745360, null));
        gn2 gn2Var = new gn2(this.h2 ? R.drawable.filled_profile_edit_24 : R.drawable.send_plane_24, 0);
        gn2Var.s = hl.M(1.0f);
        spannableStringBuilder.setSpan(gn2Var, 0, spannableStringBuilder.length(), 33);
        d51Var.setText(spannableStringBuilder);
        if (!this.U2 && i1()) {
            this.U2 = true;
            ec b = fc.b(this.a, this.g2);
            if (b != null) {
                int i2 = b.f;
                a1 a1Var2 = this.t2;
                if (i2 == 1) {
                    TL_aicompose.AiComposeTone a = fc.a(this.a, b.d);
                    if (a != null && (a1Var = this.u2) != null) {
                        this.q2 = b.b;
                        a1Var2.c(1, false);
                        a1Var.d(a, false);
                    }
                } else if (i2 == 0 && (str = b.c) != null) {
                    this.q2 = b.b;
                    this.n2 = str;
                    TL_aicompose.AiComposeTone a2 = fc.a(this.a, b.d);
                    this.p2 = a2;
                    if (a2 != null && !TextUtils.isEmpty(a2.title)) {
                        str2 = this.p2.title;
                    }
                    this.o2 = str2;
                    a1Var2.c(0, false);
                } else if (i2 == 2) {
                    a1Var2.c(2, false);
                }
            }
        }
        this.Q2.O(false);
        m1();
        u1(true);
    }

    public final void t1() {
        SpannableStringBuilder spannableStringBuilder;
        float f;
        if (i1()) {
            ec b = fc.b(this.a, this.g2);
            ec c1 = c1();
            if (b != null && c1 != null && (b.f != c1.f || b.a != c1.a || b.b != c1.b || !TextUtils.equals(b.c, c1.c) || !TL_aicompose.InputAiComposeTone.equals(fc.d(b.d), fc.d(c1.d)) || !TextUtils.equals(b.e, c1.e))) {
                fc.e(this.a, this.g2, c1);
                iw1 iw1Var = this.T2;
                if (iw1Var != null) {
                    iw1Var.run();
                }
                b = c1;
            }
            boolean z = b != null;
            if (z) {
                c1 = b;
            }
            i0 i0Var = this.S2;
            if (!i0Var.L) {
                i0Var.L = true;
                i0Var.g("Always use in this chat", "", false, false, false);
            }
            if (c1 != null) {
                if (this.V2 == null) {
                    this.V2 = new j0();
                }
                spannableStringBuilder = new SpannableStringBuilder("→");
                spannableStringBuilder.setSpan(this.V2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) c1.e);
            } else {
                spannableStringBuilder = null;
            }
            i0 i0Var2 = this.S2;
            boolean z2 = i0Var2.isLaidOut() && this.S2.isAttachedToWindow();
            if (spannableStringBuilder != null) {
                i0Var2.getValueTextView().setText(spannableStringBuilder);
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (i0Var2.N != f || (i0Var2.O == null && i0Var2.M != f)) {
                i0Var2.N = f;
                ValueAnimator valueAnimator = i0Var2.O;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    i0Var2.O.cancel();
                    i0Var2.O = null;
                }
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(i0Var2.M, f);
                    i0Var2.O = ofFloat;
                    ofFloat.addUpdateListener(new g0(i0Var2, (byte) 0));
                    i0Var2.O.addListener(new h0(i0Var2, (byte) 0));
                    i0Var2.O.setDuration(240L);
                    i0Var2.O.setInterpolator(v43.h);
                    i0Var2.O.start();
                } else {
                    i0Var2.M = f;
                    i0Var2.requestLayout();
                }
            }
            this.S2.setChecked(z);
        }
    }

    public final void u1(boolean z) {
        boolean z2 = this.G2;
        byte b = 2;
        byte b2 = 1;
        d51 d51Var = this.B2;
        if (z2) {
            d51Var.setText(xd6.M0(2131747550, null));
            d51Var.setOnClickListener(new b(this, r4));
        } else {
            a1 a1Var = this.t2;
            if ((a1Var != null ? a1Var.getSelectedTab() : 0) == 1 && (this.u2.getSelectedTone() instanceof u0) && !TextUtils.equals(this.x2.getText().toString(), this.F2)) {
                d51Var.setText(xd6.M0(2131754044, null));
                d51Var.setOnClickListener(new b(this, b2));
            } else if (this.f2 == null && this.e2 == null) {
                d51Var.setText(xd6.M0(2131747550, null));
                d51Var.setOnClickListener(new b(this, (byte) 3));
            } else {
                d51Var.setText(xd6.M0(2131754999, null));
                d51Var.setOnClickListener(new b(this, b));
            }
        }
        boolean z3 = this.X2;
        vec vecVar = this.L2;
        if (vecVar != null) {
            hl.r(vecVar);
            this.L2 = null;
        }
        if (z3 != this.J2) {
            long max = z3 ? 150L : Math.max(0L, 300 - (SystemClock.uptimeMillis() - this.K2));
            vec vecVar2 = new vec(b2, this, z3);
            this.L2 = vecVar2;
            if (max <= 0) {
                vecVar2.run();
            } else {
                hl.e3(vecVar2, max);
            }
        }
        if (z && this.I2 == this.H2) {
            return;
        }
        boolean z4 = this.H2;
        this.I2 = z4;
        d51 d51Var2 = this.A2;
        LinearLayout linearLayout = this.z2;
        if (!z) {
            d51Var2.setVisibility(z4 ? 0 : 8);
            d51Var2.setAlpha(this.H2 ? 1.0f : 0.0f);
            linearLayout.setVisibility(this.H2 ? (byte) 8 : (byte) 0);
            linearLayout.setAlpha(this.H2 ? 0.0f : 1.0f);
            return;
        }
        d51Var2.setVisibility(0);
        linearLayout.setVisibility(0);
        ViewPropertyAnimator alpha = d51Var2.animate().alpha(this.H2 ? 1.0f : 0.0f);
        v43 v43Var = v43.h;
        alpha.setInterpolator(v43Var).setDuration(320L).withEndAction(new a(this, b2)).start();
        linearLayout.animate().alpha(this.H2 ? 0.0f : 1.0f).setInterpolator(v43Var).setDuration(320L).withEndAction(new a(this, b)).start();
    }

    public final void v1() {
        String str = this.F2;
        nu3 nu3Var = this.x2;
        boolean equals = TextUtils.equals(str, nu3Var.d.getText().toString());
        boolean z = !equals;
        if (this.E2 == z) {
            return;
        }
        ViewPropertyAnimator animate = nu3Var.d.animate();
        this.E2 = z;
        tn8.s(animate, !equals ? 1.0f : 0.5f, 320L);
        this.Q2.O(true);
    }

    public final void w1() {
        a1 a1Var = this.u2;
        TL_aicompose.AiComposeTone selectedTone = a1Var.getSelectedTone();
        a1Var.c.removeAllViews();
        byte b = 0;
        if (j1()) {
            a1Var.b(new u0(), new h(this, b));
        }
        a1Var.b(null, new h(this, b));
        ArrayList arrayList = this.r2.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a1Var.b((TL_aicompose.AiComposeTone) obj, new h(this, b));
        }
        if (selectedTone != a1Var.getSelectedTone()) {
            a1Var.d(null, true);
        }
    }
}

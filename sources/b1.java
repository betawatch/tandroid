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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class b1 extends lz0 implements as7 {
    public boolean A2;
    public String B2;
    public boolean C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public long G2;
    public xgc H2;
    public final int[] I2;
    public final int[] J2;
    public String K2;
    public l79 L2;
    public lfc M2;
    public boolean N2;
    public CharSequence O1;
    public i0 O2;
    public TL_iv.RichMessage P1;
    public hx1 P2;
    public boolean Q1;
    public boolean Q2;
    public CharSequence R1;
    public j0 R2;
    public TL_iv.RichMessage S1;
    public int S2;
    public boolean T1;
    public boolean T2;
    public CharSequence U1;
    public final TLRPC.TL_messages_composeMessageWithAI[] U2;
    public TL_iv.RichMessage V1;
    public final TLRPC.TL_messages_composeRichMessageWithAI[] V2;
    public boolean W1;
    public int W2;
    public CharSequence X1;
    public TL_iv.RichMessage Y1;
    public CharSequence Z1;
    public qic a2;
    public qic b2;
    public long c2;
    public boolean d2;
    public nic e2;
    public mx1 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public String i2;
    public String j2;
    public String k2;
    public TL_aicompose.AiComposeTone l2;
    public boolean m2;
    public final qc n2;
    public final FrameLayout o2;
    public final a1 p2;
    public final a1 q2;
    public final ImageView r2;
    public final FrameLayout s2;
    public final bw3 t2;
    public fk5 u2;
    public final LinearLayout v2;
    public final a61 w2;
    public final a61 x2;
    public final a61 y2;
    public final FrameLayout z2;

    public b1(Context context, stb stbVar) {
        super(context, null, true, true, 2, stbVar);
        this.g2 = new boolean[1];
        this.h2 = new boolean[1];
        this.I2 = new int[2];
        this.J2 = new int[2];
        this.N2 = true;
        this.S2 = -1;
        byte b = 3;
        this.U2 = new TLRPC.TL_messages_composeMessageWithAI[3];
        this.V2 = new TLRPC.TL_messages_composeRichMessageWithAI[3];
        qc Q1 = zg7.s1(this.a).Q1();
        this.n2 = Q1;
        Q1.b();
        Q1.d = true;
        ImageView imageView = new ImageView(context);
        this.r2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = xtb.G6;
        vub.s(imageView, i, stbVar, PorterDuff.Mode.SRC_ATOP);
        eg0 f0 = xtb.f0(xtb.p1(0.1f, xtb.v0(i, this.H0)), 1, -1);
        rub K = vub.K(0.1f, i);
        imageView.setBackground(f0);
        vub.j(imageView, f0, null, K, stbVar);
        this.k1.addView(imageView, tye.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        e5f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o2 = frameLayout;
        a1 a1Var = new a1(context, this.a, 0, false, stbVar);
        this.p2 = a1Var;
        a1Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        int M = ol.M(28.0f);
        int i2 = xtb.d6;
        ShapeDrawable b0 = xtb.b0(M, xtb.v0(i2, stbVar));
        rub M2 = vub.M(i2);
        a1Var.setBackground(b0);
        vub.j(a1Var, b0, M2, null, stbVar);
        a1Var.setRoundRadius(28);
        a1Var.a(R.drawable.outline_ai_translate2, pf6.M0(2131754959, null), new h(this, b));
        a1Var.a(R.drawable.menu_rewrite, pf6.M0(2131754960, null), new h(this, b));
        a1Var.a(R.drawable.menu_proofread, pf6.M0(2131754961, null), new h(this, b));
        a1Var.c(1, true);
        frameLayout.addView(a1Var, tye.d(-1, -1.0f, es7.D1, 12.0f, 0.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s2 = frameLayout2;
        bw3 bw3Var = new bw3(context, pf6.M0(2131754043, null), true, false, zg7.s1(this.a).l4.c0.f(), stbVar);
        this.t2 = bw3Var;
        aw3 aw3Var = bw3Var.d;
        aw3Var.setImeOptions(6);
        aw3Var.setMaxLines(5);
        ShapeDrawable b02 = xtb.b0(ol.M(20.0f), xtb.v0(i2, stbVar));
        rub M3 = vub.M(i2);
        bw3Var.setBackground(b02);
        vub.j(bw3Var, b02, M3, null, stbVar);
        aw3Var.addTextChangedListener(new v(this));
        frameLayout2.addView(bw3Var, tye.c(-2.0f, -1));
        byte b2 = 0;
        frameLayout2.setPadding(ol.M(6.0f), 0, ol.M(6.0f), 0);
        aw3Var.setPadding(ol.M(11.0f), ol.M(15.0f), ol.M(53.0f), ol.M(15.0f));
        a1 a1Var2 = new a1(context, this.a, 0, true, stbVar);
        this.q2 = a1Var2;
        a1Var2.setDivider(true);
        a1Var2.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        a1Var2.setRoundRadius(12);
        a1Var2.w = new r(this, stbVar, context, b2);
        q1();
        a1Var2.c(-1, true);
        String B0 = p9c.B0();
        this.j2 = B0;
        if (B0 == null) {
            this.j2 = zac.i();
        }
        this.B1 = false;
        this.A1 = ol.M(12.0f);
        this.q1 = 0.35f;
        int i3 = xtb.a7;
        o0(xtb.v0(i3, this.H0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.v2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(ol.M(12.0f), ol.M(6.0f), ol.M(12.0f), ol.M(12.0f));
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xtb.p1(0.0f, xtb.v0(i3, this.H0)), xtb.v0(i3, this.H0), xtb.v0(i3, this.H0)}));
        a61 a61Var = new a61(stbVar, context, true);
        a61Var.setRoundRadius(24);
        this.x2 = a61Var;
        a61Var.setScaleLoading(true);
        linearLayout.addView(a61Var, tye.p(-1, 48, 1.0f, es7.D1));
        a61 i4 = utb.i(24, stbVar, context, true);
        this.y2 = i4;
        i4.setOnClickListener(new b(this, (byte) 10));
        i4.setOnLongClickListener(new s(this, stbVar, context, b2));
        linearLayout.addView(i4, tye.t(48, 48, 5, 10, 0, 0, 0));
        a61 i5 = utb.i(24, stbVar, context, true);
        this.w2 = i5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.M0(2131754988, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "x50");
        spannableStringBuilder.setSpan(new t0(), length, spannableStringBuilder.length(), 33);
        i5.setText(spannableStringBuilder);
        i5.setOnClickListener(new t(this, stbVar, b2));
        FrameLayout.LayoutParams e = tye.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(linearLayout, e);
        FrameLayout.LayoutParams d = tye.d(-1, 48.0f, 80, 12.0f, 6.0f, 12.0f, 12.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(i5, d);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.z2 = frameLayout3;
        FrameLayout.LayoutParams d2 = tye.d(-1, 200.0f, 80, 0.0f, 0.0f, 0.0f, 60.0f);
        int i10 = d2.leftMargin;
        int i11 = this.s0;
        d2.leftMargin = i10 + i11;
        d2.rightMargin += i11;
        this.b.addView(frameLayout3, d2);
        o1(false);
        mc9 mc9Var = this.j1;
        int i12 = this.s0;
        mc9Var.setPadding(i12, 0, i12, ol.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, b2));
        this.E1 = true;
        x xVar = new x(this);
        xVar.m = false;
        xVar.C = false;
        xVar.o(j63.h);
        xVar.n(300L);
        this.j1.setItemAnimator(xVar);
        this.j1.setOnScrollListener(new y(this, b2));
        this.M2.O(false);
        ol.d3(new a(this, b2));
        es7.f(this.a).b(this, es7.a4);
    }

    public static void X0(TL_iv.PageBlock pageBlock, StringBuilder sb) {
        if ((pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter)) {
            Y0(pageBlock.text, sb);
            return;
        }
        if ((pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockCollage)) {
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption != null) {
                Y0(pageCaption.text, sb);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
            if (richText != null) {
                Y0(richText, sb);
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
                    Y0(((TL_iv.TL_pageListItemText) pageListItem).text, sb);
                } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList = ((TL_iv.TL_pageListItemBlocks) pageListItem).blocks;
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (i2 > 0) {
                            sb.append("\n");
                        }
                        X0(arrayList.get(i2), sb);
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
                    Y0(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem).text, sb);
                } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList2 = ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem).blocks;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        if (i4 > 0) {
                            sb.append("\n");
                        }
                        X0(arrayList2.get(i4), sb);
                    }
                }
            }
        }
    }

    public static void Y0(TL_iv.RichText richText, StringBuilder sb) {
        if (richText instanceof TL_iv.textPlain) {
            sb.append(((TL_iv.textPlain) richText).text);
            return;
        }
        if (!(richText instanceof TL_iv.textConcat)) {
            if (richText != null) {
                Y0(richText.text, sb);
            }
        } else {
            TL_iv.textConcat textconcat = (TL_iv.textConcat) richText;
            for (int i = 0; i < textconcat.texts.size(); i++) {
                Y0(textconcat.texts.get(i), sb);
            }
        }
    }

    public static void Z0(TL_iv.PageBlock pageBlock, SpannableStringBuilder spannableStringBuilder) {
        if ((pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter)) {
            spannableStringBuilder.append((CharSequence) wr9.r(pageBlock.text, pageBlock, true));
            return;
        }
        if ((pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockCollage)) {
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption != null) {
                spannableStringBuilder.append((CharSequence) wr9.r(pageCaption.text, null, true));
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
            if (richText != null) {
                spannableStringBuilder.append((CharSequence) wr9.r(richText, null, true));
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
                    spannableStringBuilder.append((CharSequence) wr9.r(((TL_iv.TL_pageListItemText) pageListItem).text, null, true));
                } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList = ((TL_iv.TL_pageListItemBlocks) pageListItem).blocks;
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (i2 > 0) {
                            spannableStringBuilder.append("\n");
                        }
                        Z0(arrayList.get(i2), spannableStringBuilder);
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
                    spannableStringBuilder.append((CharSequence) wr9.r(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem).text, null, true));
                } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    ArrayList<TL_iv.PageBlock> arrayList2 = ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem).blocks;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        if (i4 > 0) {
                            spannableStringBuilder.append("\n");
                        }
                        Z0(arrayList2.get(i4), spannableStringBuilder);
                    }
                }
            }
        }
    }

    public static void m1(b41 b41Var, int i) {
        if (b41Var.X() == null) {
            return;
        }
        sr srVar = zg7.s1(i).l4;
        boolean p = ygc.h(i).p();
        b41Var.I(!p ? R.raw.star_premium_2 : R.raw.error, pf6.M0(2131754973, null), ol.O2(!p ? pf6.a0(null, null, 2131754974, Integer.valueOf(srVar.d0.f()), Integer.valueOf(srVar.e0.f())) : pf6.a0(null, null, 2131754975, Integer.valueOf(srVar.e0.f())), -1, 0, new i(b41Var, (byte) 0), null)).j();
    }

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, true, new c(this, (byte) 0), this.H0);
        this.M2 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override // lz0
    public final CharSequence E0() {
        if (this.K2 == null) {
            this.K2 = pf6.M0(2131755003, null);
            l79 l79Var = new l79(R.raw.emoji_stars, ol.M(24.0f), ol.M(24.0f));
            this.L2 = l79Var;
            l79Var.E(true);
            this.L2.F(1);
        }
        return this.K2;
    }

    @Override // lz0
    public final void G0(float f) {
        float f2 = 1.0f - f;
        ImageView imageView = this.r2;
        imageView.setAlpha(f2);
        imageView.setScaleX(ol.S1(0.6f, 1.0f, f2));
        imageView.setScaleY(ol.S1(0.6f, 1.0f, f2));
    }

    public final void T0(cy5 cy5Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = xtb.E8;
        int i2 = xtb.F8;
        a8 a8Var = new a8(1, this.H0, getContext(), false, false);
        a8Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        a8Var.setText(str);
        a8Var.setChecked(z);
        a8Var.d(xtb.v0(i, this.H0), xtb.v0(i2, this.H0));
        a8Var.setSelectorColor(xtb.p1(0.12f, xtb.v0(i, this.H0)));
        a8Var.setOnClickListener(new q(cy5Var, z, runnable, (byte) 0));
        linearLayout.addView(a8Var, tye.o(-1, -2));
    }

    public final TLRPC.TL_messages_composeMessageWithAI U0(int i) {
        TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = new TLRPC.TL_messages_composeMessageWithAI();
        if (i == 0) {
            tL_messages_composeMessageWithAI.translate_to_lang = zac.D(this.j2);
            TL_aicompose.AiComposeTone aiComposeTone = this.l2;
            tL_messages_composeMessageWithAI.tone = aiComposeTone != null ? TL_aicompose.InputAiComposeTone.from(aiComposeTone) : TL_aicompose.InputAiComposeTone.fromDefault(null);
            tL_messages_composeMessageWithAI.emojify = this.m2;
            return tL_messages_composeMessageWithAI;
        }
        if (i != 1) {
            if (i == 2) {
                tL_messages_composeMessageWithAI.proofread = true;
            }
            return tL_messages_composeMessageWithAI;
        }
        TL_aicompose.AiComposeTone selectedTone = this.q2.getSelectedTone();
        if (selectedTone instanceof u0) {
            TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
            inputaicomposetonesingleuse.custom_prompt = TextUtils.isEmpty(this.B2) ? "" : this.B2;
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
        tL_messages_composeMessageWithAI.emojify = this.m2;
        return tL_messages_composeMessageWithAI;
    }

    public final void V0() {
        if (this.S2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.S2, true);
            this.S2 = -1;
        }
        this.T2 = false;
        ura titleTextView = this.k1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.i(null);
        }
    }

    public final lc W0() {
        a1 a1Var = this.p2;
        if (a1Var == null) {
            return null;
        }
        int selectedTab = a1Var.getSelectedTab();
        TLRPC.TL_messages_composeMessageWithAI U0 = U0(selectedTab);
        boolean z = U0.proofread;
        if (!z && U0.translate_to_lang == null && U0.tone == null) {
            return null;
        }
        TL_aicompose.InputAiComposeTone inputAiComposeTone = U0.tone;
        if (inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse) {
            return null;
        }
        lc lcVar = new lc();
        lcVar.f = selectedTab;
        lcVar.a = z;
        lcVar.b = U0.emojify;
        lcVar.c = U0.translate_to_lang;
        lcVar.d = inputAiComposeTone;
        if (selectedTab == 0) {
            String z0 = p9c.z0(p9c.E0(this.j2, null, null));
            if (this.k2 != null) {
                z0 = ny6.o(this.k2, " ", z0, new StringBuilder());
            }
            lcVar.e = z0;
        } else if (selectedTab == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.q2.getSelectedTone();
            lcVar.e = ((selectedTone instanceof u0) || selectedTone == null || TextUtils.isEmpty(selectedTone.title)) ? pf6.M0(2131754960, null) : selectedTone.title;
        } else {
            lcVar.e = pf6.M0(2131754961, null);
        }
        if (lcVar.b) {
            lcVar.e = z00.k(new StringBuilder(), lcVar.e, " + Emoji");
        }
        return lcVar;
    }

    public final TL_iv.RichMessage a1() {
        if (this.T2) {
            return null;
        }
        int selectedTab = this.p2.getSelectedTab();
        if (selectedTab == 0) {
            if (this.Q1) {
                return null;
            }
            return this.S1;
        }
        if (selectedTab == 2) {
            if (this.W1) {
                return null;
            }
            return this.Y1;
        }
        if (this.T1) {
            return null;
        }
        TL_iv.RichMessage richMessage = this.V1;
        return richMessage == null ? this.P1 : richMessage;
    }

    @Override // lz0, ky0
    public final void b0() {
        super.b0();
        ValueAnimator valueAnimator = this.N0;
        LinearLayout linearLayout = this.v2;
        if (valueAnimator != null) {
            linearLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            linearLayout.setTranslationY(0.0f);
        }
    }

    public final CharSequence b1() {
        if (d1()) {
            TL_iv.RichMessage a1 = a1();
            if (a1 == null) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < a1.blocks.size(); i++) {
                if (i > 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                }
                Z0(a1.blocks.get(i), spannableStringBuilder);
            }
            return spannableStringBuilder;
        }
        if (this.T2) {
            return null;
        }
        int selectedTab = this.p2.getSelectedTab();
        if (selectedTab == 0) {
            if (this.Q1) {
                return null;
            }
            return this.R1;
        }
        if (selectedTab == 2) {
            if (this.W1) {
                return null;
            }
            return this.Z1;
        }
        if (this.T1) {
            return null;
        }
        CharSequence charSequence = this.U1;
        return charSequence == null ? this.O1 : charSequence;
    }

    public final boolean c1() {
        return (this.O2 == null || this.e2 == null || this.d2 || d1() || this.c2 == 0) ? false : true;
    }

    public final boolean d1() {
        return this.P1 != null;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.a4) {
            q1();
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        es7.f(this.a).n(this, es7.a4);
        qc qcVar = this.n2;
        if (qcVar != null) {
            qcVar.d = false;
        }
        super.dismiss();
    }

    public final void e1(boolean z) {
        View view;
        if (this.u2 != null) {
            int i = 0;
            while (true) {
                mc9 mc9Var = this.j1;
                if (i >= mc9Var.getChildCount()) {
                    view = null;
                    break;
                }
                view = mc9Var.getChildAt(i);
                cec G = this.M2.G(RecyclerView.S(view) - 1);
                if (G != null && G.c == this.q2) {
                    break;
                } else {
                    i++;
                }
            }
            fk5 fk5Var = this.u2;
            if (view == null) {
                if (!z) {
                    fk5Var.setVisibility(4);
                    return;
                } else {
                    fk5Var.setVisibility(4);
                    this.u2.f(true);
                    return;
                }
            }
            fk5Var.setVisibility(0);
            view.getLocationInWindow(this.I2);
            ((View) this.u2.getParent()).getLocationInWindow(this.J2);
            float scaleY = (view.getScaleY() * view.getHeight()) + (r7[1] - r1[1]);
            if (Math.abs(this.u2.getTranslationY() - scaleY) > 0.5f) {
                this.u2.setTranslationY(scaleY);
            }
        }
    }

    public final cec f1(int i, TL_iv.RichMessage richMessage, boolean z) {
        if (richMessage == null) {
            richMessage = this.P1;
        }
        int i2 = ip9.b;
        cec L = cec.L(ip9.class);
        L.H = richMessage;
        L.d = i;
        L.e = z;
        return L;
    }

    public final void g1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        String str;
        n1();
        boolean d1 = d1();
        hz0 hz0Var = this.k1;
        a1 a1Var = this.p2;
        byte b = 0;
        if (!d1) {
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            CharSequence[] charSequenceArr = {this.O1};
            tL_textWithEntities.entities = hw6.d0(this.a).Y(charSequenceArr, true, true);
            CharSequence charSequence4 = charSequenceArr[0];
            tL_textWithEntities.text = charSequence4 != null ? charSequence4.toString() : "";
            int selectedTab = a1Var.getSelectedTab();
            TLRPC.TL_messages_composeMessageWithAI U0 = U0(selectedTab);
            U0.text = tL_textWithEntities;
            TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = this.U2[selectedTab];
            if (tL_messages_composeMessageWithAI != null && tL_messages_composeMessageWithAI.proofread == U0.proofread && tL_messages_composeMessageWithAI.emojify == U0.emojify && TL_aicompose.InputAiComposeTone.equals(tL_messages_composeMessageWithAI.tone, U0.tone) && TextUtils.equals(tL_messages_composeMessageWithAI.translate_to_lang, U0.translate_to_lang)) {
                return;
            }
            if (U0.emojify || U0.proofread || U0.tone != null || U0.translate_to_lang != null) {
                this.T2 = true;
                this.C2 = false;
                o1(true);
                ura titleTextView = hz0Var.getTitleTextView();
                titleTextView.i(this.L2);
                this.L2.start();
                int selectedTab2 = a1Var.getSelectedTab();
                CharSequence charSequence5 = this.O1;
                if (selectedTab2 == 0 && (charSequence3 = this.R1) != null) {
                    charSequence5 = charSequence3;
                }
                if (selectedTab2 == 1 && (charSequence2 = this.U1) != null) {
                    charSequence5 = charSequence2;
                }
                CharSequence charSequence6 = (selectedTab2 != 2 || (charSequence = this.X1) == null) ? charSequence5 : charSequence;
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(ol.M(16.0f));
                int M = ol.q.x - ol.M(64.0f);
                int i = this.s0;
                int b2 = zze.b(new StaticLayout(charSequence6, textPaint, (M - i) - i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount(), 1, 10);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < b2; i2++) {
                    if (i2 > 0) {
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                    int M2 = ol.M((int) (Math.random() * 50.0d));
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) pf6.M0(2131748522, null));
                    ye6 ye6Var = new ye6(null, M2, 0, null);
                    ye6Var.f = ol.M(6.0f);
                    ye6Var.h = 0.5f;
                    ye6Var.n = true;
                    spannableStringBuilder.setSpan(ye6Var, length, spannableStringBuilder.length(), 33);
                }
                if (selectedTab == 0) {
                    this.Q1 = true;
                    this.R1 = spannableStringBuilder;
                } else if (selectedTab == 1) {
                    this.T1 = true;
                    this.U1 = spannableStringBuilder;
                } else if (selectedTab == 2) {
                    this.W1 = true;
                    this.X1 = spannableStringBuilder;
                }
                this.S2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(U0, new pc(b), new f((Object) this, (Object) titleTextView, selectedTab, (Object) U0, (byte) 0));
                this.M2.O(true);
                return;
            }
            return;
        }
        int selectedTab3 = a1Var.getSelectedTab();
        TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
        tL_messages_composeRichMessageWithAI.flags |= 16;
        TL_iv.RichMessage richMessage = this.P1;
        TL_iv.TL_inputRichMessage tL_inputRichMessage = new TL_iv.TL_inputRichMessage();
        if (richMessage == null) {
            str = null;
        } else {
            tL_inputRichMessage.rtl = richMessage.rtl;
            tL_inputRichMessage.blocks = new ArrayList<>(richMessage.blocks.size());
            for (int i3 = 0; i3 < richMessage.blocks.size(); i3++) {
                tL_inputRichMessage.blocks.add(dda.x0(richMessage.blocks.get(i3)));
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
            tL_messages_composeRichMessageWithAI.translate_to_lang = zac.D(this.j2);
            TL_aicompose.AiComposeTone aiComposeTone = this.l2;
            tL_messages_composeRichMessageWithAI.tone = aiComposeTone != null ? TL_aicompose.InputAiComposeTone.from(aiComposeTone) : TL_aicompose.InputAiComposeTone.fromDefault(str);
            tL_messages_composeRichMessageWithAI.emojify = this.m2;
        } else if (selectedTab3 == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.q2.getSelectedTone();
            if (selectedTone instanceof u0) {
                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                inputaicomposetonesingleuse.custom_prompt = TextUtils.isEmpty(this.B2) ? "" : this.B2;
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
            tL_messages_composeRichMessageWithAI.emojify = this.m2;
        } else if (selectedTab3 == 2) {
            tL_messages_composeRichMessageWithAI.proofread = true;
        }
        TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI2 = this.V2[selectedTab3];
        if (tL_messages_composeRichMessageWithAI2 != null && tL_messages_composeRichMessageWithAI2.proofread == tL_messages_composeRichMessageWithAI.proofread && tL_messages_composeRichMessageWithAI2.emojify == tL_messages_composeRichMessageWithAI.emojify && TL_aicompose.InputAiComposeTone.equals(tL_messages_composeRichMessageWithAI2.tone, tL_messages_composeRichMessageWithAI.tone) && TextUtils.equals(tL_messages_composeRichMessageWithAI2.translate_to_lang, tL_messages_composeRichMessageWithAI.translate_to_lang)) {
            return;
        }
        if (tL_messages_composeRichMessageWithAI.emojify || tL_messages_composeRichMessageWithAI.proofread || tL_messages_composeRichMessageWithAI.tone != null || tL_messages_composeRichMessageWithAI.translate_to_lang != null) {
            this.T2 = true;
            this.C2 = false;
            o1(true);
            ura titleTextView2 = hz0Var.getTitleTextView();
            titleTextView2.i(this.L2);
            this.L2.start();
            if (selectedTab3 == 0) {
                this.Q1 = true;
            } else if (selectedTab3 == 1) {
                this.T1 = true;
            } else if (selectedTab3 == 2) {
                this.W1 = true;
            }
            this.S2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_composeRichMessageWithAI, new pc(b), new f((Object) this, (Object) titleTextView2, selectedTab3, (Object) tL_messages_composeRichMessageWithAI, (byte) 1));
            this.M2.O(true);
        }
    }

    public final void h1(int i, int i2, boolean z) {
        if (this.f2 != null) {
            TL_iv.RichMessage a1 = a1();
            if (a1 != null) {
                this.f2.a(a1, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
                return;
            }
            return;
        }
        if (this.e2 == null || b1() == null) {
            return;
        }
        this.e2.a(b1(), Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
    }

    public final void i1(long j, boolean z, nic nicVar) {
        this.c2 = j;
        this.d2 = z;
        this.e2 = nicVar;
        if (this.O2 != null) {
            return;
        }
        i0 i0Var = new i0(21, this.H0, getContext(), false);
        this.O2 = i0Var;
        Switch checkBox = i0Var.getCheckBox();
        int i = xtb.M6;
        int i2 = xtb.Fi;
        int i3 = xtb.d6;
        checkBox.d(i, i2, i3, i3);
        this.O2.setBackground(xtb.f0(xtb.v0(xtb.j6, this.H0), 2, -1));
        this.O2.setOnClickListener(new b(this, (byte) 8));
    }

    public final void j1(TL_iv.RichMessage richMessage) {
        this.P1 = richMessage;
        StringBuilder sb = new StringBuilder();
        byte b = 0;
        for (int i = 0; i < richMessage.blocks.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            X0(richMessage.blocks.get(i), sb);
        }
        kye.b(sb.toString(), new d(this, (byte) 0), new e(b), false);
        q1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k1(CharSequence charSequence) {
        String str;
        byte b = 1;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.toString());
            Class[] clsArr = {qsb.class, zl2.class, pva.class, jec.class, iec.class, fec.class, gec.class, gr4.class, eec.class, dec.class, om.class};
            for (int i = 0; i < 11; i++) {
                for (Object obj : spanned.getSpans(0, spanned.length(), clsArr[i])) {
                    spannableStringBuilder.setSpan(obj, spanned.getSpanStart(obj), spanned.getSpanEnd(obj), 33);
                }
            }
            str = spannableStringBuilder;
        } else {
            str = charSequence.toString();
        }
        this.O1 = str;
        kye.b(charSequence.toString(), new d(this, (byte) 1), new e(b), false);
    }

    @Override // ky0
    public final void l0() {
        try {
            super.l0();
            int v0 = xtb.v0(xtb.a7, this.H0);
            if (v0 != this.W2) {
                this.W2 = v0;
                o0(v0);
                this.v2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xtb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void l1(TL_aicompose.AiComposeTone aiComposeTone) {
        this.l2 = aiComposeTone;
        this.k2 = (aiComposeTone == null || TextUtils.isEmpty(aiComposeTone.title)) ? null : aiComposeTone.title;
        V0();
        g1();
        this.M2.O(true);
    }

    public final void n1() {
        SpannableStringBuilder spannableStringBuilder;
        float f;
        if (c1()) {
            lc b = mc.b(this.a, this.c2);
            lc W0 = W0();
            if (b != null && W0 != null && (b.f != W0.f || b.a != W0.a || b.b != W0.b || !TextUtils.equals(b.c, W0.c) || !TL_aicompose.InputAiComposeTone.equals(mc.d(b.d), mc.d(W0.d)) || !TextUtils.equals(b.e, W0.e))) {
                mc.e(this.a, this.c2, W0);
                hx1 hx1Var = this.P2;
                if (hx1Var != null) {
                    hx1Var.run();
                }
                b = W0;
            }
            boolean z = b != null;
            if (z) {
                W0 = b;
            }
            i0 i0Var = this.O2;
            if (!i0Var.L) {
                i0Var.L = true;
                i0Var.g("Always use in this chat", "", false, false, false);
            }
            if (W0 != null) {
                if (this.R2 == null) {
                    this.R2 = new j0();
                }
                spannableStringBuilder = new SpannableStringBuilder("→");
                spannableStringBuilder.setSpan(this.R2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) W0.e);
            } else {
                spannableStringBuilder = null;
            }
            i0 i0Var2 = this.O2;
            boolean z2 = i0Var2.isLaidOut() && this.O2.isAttachedToWindow();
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
                    i0Var2.O.setInterpolator(j63.h);
                    i0Var2.O.start();
                } else {
                    i0Var2.M = f;
                    i0Var2.requestLayout();
                }
            }
            this.O2.setChecked(z);
        }
    }

    public final void o1(boolean z) {
        boolean z2 = this.C2;
        byte b = 2;
        byte b2 = 1;
        a61 a61Var = this.x2;
        if (z2) {
            a61Var.setText(pf6.M0(2131747545, null));
            a61Var.setOnClickListener(new b(this, r4));
        } else {
            a1 a1Var = this.p2;
            if ((a1Var != null ? a1Var.getSelectedTab() : 0) == 1 && (this.q2.getSelectedTone() instanceof u0) && !TextUtils.equals(this.t2.getText().toString(), this.B2)) {
                a61Var.setText(pf6.M0(2131754044, null));
                a61Var.setOnClickListener(new b(this, b2));
            } else if (this.b2 == null && this.a2 == null) {
                a61Var.setText(pf6.M0(2131747545, null));
                a61Var.setOnClickListener(new b(this, (byte) 3));
            } else {
                a61Var.setText(pf6.M0(2131754999, null));
                a61Var.setOnClickListener(new b(this, b));
            }
        }
        boolean z3 = this.T2;
        xgc xgcVar = this.H2;
        if (xgcVar != null) {
            ol.r(xgcVar);
            this.H2 = null;
        }
        if (z3 != this.F2) {
            long max = z3 ? 150L : Math.max(0L, 300 - (SystemClock.uptimeMillis() - this.G2));
            xgc xgcVar2 = new xgc(b2, this, z3);
            this.H2 = xgcVar2;
            if (max <= 0) {
                xgcVar2.run();
            } else {
                ol.e3(xgcVar2, max);
            }
        }
        if (z && this.E2 == this.D2) {
            return;
        }
        boolean z4 = this.D2;
        this.E2 = z4;
        a61 a61Var2 = this.w2;
        LinearLayout linearLayout = this.v2;
        if (!z) {
            a61Var2.setVisibility(z4 ? 0 : 8);
            a61Var2.setAlpha(this.D2 ? 1.0f : 0.0f);
            linearLayout.setVisibility(this.D2 ? (byte) 8 : (byte) 0);
            linearLayout.setAlpha(this.D2 ? 0.0f : 1.0f);
            return;
        }
        a61Var2.setVisibility(0);
        linearLayout.setVisibility(0);
        ViewPropertyAnimator alpha = a61Var2.animate().alpha(this.D2 ? 1.0f : 0.0f);
        j63 j63Var = j63.h;
        alpha.setInterpolator(j63Var).setDuration(320L).withEndAction(new a(this, b2)).start();
        linearLayout.animate().alpha(this.D2 ? 0.0f : 1.0f).setInterpolator(j63Var).setDuration(320L).withEndAction(new a(this, b)).start();
    }

    public final void p1() {
        String str = this.B2;
        bw3 bw3Var = this.t2;
        boolean equals = TextUtils.equals(str, bw3Var.d.getText().toString());
        boolean z = !equals;
        if (this.A2 == z) {
            return;
        }
        ViewPropertyAnimator animate = bw3Var.d.animate();
        this.A2 = z;
        op8.s(animate, !equals ? 1.0f : 0.5f, 320L);
        this.M2.O(true);
    }

    public final void q1() {
        a1 a1Var = this.q2;
        TL_aicompose.AiComposeTone selectedTone = a1Var.getSelectedTone();
        a1Var.c.removeAllViews();
        byte b = 0;
        if (d1()) {
            a1Var.b(new u0(), new h(this, b));
        }
        a1Var.b(null, new h(this, b));
        ArrayList arrayList = this.n2.b;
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

    @Override // ky0, android.app.Dialog
    public final void show() {
        String str;
        a1 a1Var;
        super.show();
        hz0 hz0Var = this.k1;
        if (hz0Var != null) {
            hz0Var.setTitle(E0());
        }
        int i = (this.d2 || (this.f2 == null && this.e2 == null)) ? 8 : 0;
        a61 a61Var = this.y2;
        a61Var.setVisibility(i);
        String str2 = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.M0(2131745355, null));
        mo2 mo2Var = new mo2(this.d2 ? R.drawable.filled_profile_edit_24 : R.drawable.send_plane_24, 0);
        mo2Var.s = ol.M(1.0f);
        spannableStringBuilder.setSpan(mo2Var, 0, spannableStringBuilder.length(), 33);
        a61Var.setText(spannableStringBuilder);
        if (!this.Q2 && c1()) {
            this.Q2 = true;
            lc b = mc.b(this.a, this.c2);
            if (b != null) {
                int i2 = b.f;
                a1 a1Var2 = this.p2;
                if (i2 == 1) {
                    TL_aicompose.AiComposeTone a = mc.a(this.a, b.d);
                    if (a != null && (a1Var = this.q2) != null) {
                        this.m2 = b.b;
                        a1Var2.c(1, false);
                        a1Var.d(a, false);
                    }
                } else if (i2 == 0 && (str = b.c) != null) {
                    this.m2 = b.b;
                    this.j2 = str;
                    TL_aicompose.AiComposeTone a2 = mc.a(this.a, b.d);
                    this.l2 = a2;
                    if (a2 != null && !TextUtils.isEmpty(a2.title)) {
                        str2 = this.l2.title;
                    }
                    this.k2 = str2;
                    a1Var2.c(0, false);
                } else if (i2 == 2) {
                    a1Var2.c(2, false);
                }
            }
        }
        this.M2.O(false);
        g1();
        o1(true);
    }
}

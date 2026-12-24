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
import org.telegram.tlgen.TLMethod_messages_composeMessageWithAI;
import org.telegram.tlgen.TLMethod_messages_composeRichMessageWithAI;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class b1 extends sz0 implements tw7 {
    public boolean A2;
    public String B2;
    public boolean C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public long G2;
    public ync H2;
    public final int[] I2;
    public final int[] J2;
    public String K2;
    public cd9 L2;
    public jmc M2;
    public boolean N2;
    public CharSequence O1;
    public i0 O2;
    public TL_iv.RichMessage P1;
    public gx1 P2;
    public boolean Q1;
    public boolean Q2;
    public CharSequence R1;
    public j0 R2;
    public TL_iv.RichMessage S1;
    public int S2;
    public boolean T1;
    public boolean T2;
    public CharSequence U1;
    public final TLMethod_messages_composeMessageWithAI[] U2;
    public TL_iv.RichMessage V1;
    public final TLMethod_messages_composeRichMessageWithAI[] V2;
    public boolean W1;
    public int W2;
    public CharSequence X1;
    public TL_iv.RichMessage Y1;
    public CharSequence Z1;
    public cqc a2;
    public cqc b2;
    public long c2;
    public boolean d2;
    public zpc e2;
    public lx1 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public String i2;
    public String j2;
    public String k2;
    public TL_aicompose.AiComposeTone l2;
    public boolean m2;
    public final uc n2;
    public final FrameLayout o2;
    public final a1 p2;
    public final a1 q2;
    public final ImageView r2;
    public final FrameLayout s2;
    public final bx3 t2;
    public in5 u2;
    public final LinearLayout v2;
    public final l61 w2;
    public final l61 x2;
    public final l61 y2;
    public final FrameLayout z2;

    public b1(Context context, k0c k0cVar) {
        super(context, null, true, true, 2, k0cVar);
        this.g2 = new boolean[1];
        this.h2 = new boolean[1];
        this.I2 = new int[2];
        this.J2 = new int[2];
        this.N2 = true;
        this.S2 = -1;
        byte b = 3;
        this.U2 = new TLMethod_messages_composeMessageWithAI[3];
        this.V2 = new TLMethod_messages_composeRichMessageWithAI[3];
        uc S1 = pk7.u1(this.a).S1();
        this.n2 = S1;
        S1.b();
        S1.d = true;
        ImageView imageView = new ImageView(context);
        this.r2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = p0c.A6;
        r1c.s(imageView, i, k0cVar, PorterDuff.Mode.SRC_ATOP);
        tx9 d0 = p0c.d0(p0c.p1(0.1f, p0c.u0(i, this.H0)), 1, -1);
        n1c K = r1c.K(0.1f, i);
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, K, k0cVar);
        this.k1.addView(imageView, o6f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        cdf.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o2 = frameLayout;
        a1 a1Var = new a1(this.a, 0, k0cVar, context, false);
        this.p2 = a1Var;
        a1Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        int M = bm.M(28.0f);
        int i2 = p0c.X5;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i2, k0cVar));
        n1c M2 = r1c.M(i2);
        a1Var.setBackground(Z);
        r1c.j(a1Var, Z, M2, null, k0cVar);
        a1Var.setRoundRadius(28);
        a1Var.a(R.drawable.outline_ai_translate2, wi6.M0(2131754959, null), new h(this, b));
        a1Var.a(R.drawable.menu_rewrite, wi6.M0(2131754960, null), new h(this, b));
        a1Var.a(R.drawable.menu_proofread, wi6.M0(2131754961, null), new h(this, b));
        a1Var.c(1, true);
        frameLayout.addView(a1Var, o6f.d(-1, -1.0f, xw7.D1, 12.0f, 0.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s2 = frameLayout2;
        bx3 bx3Var = new bx3(context, wi6.M0(2131754043, null), true, false, pk7.u1(this.a).n4.j0.f(), k0cVar);
        this.t2 = bx3Var;
        ax3 ax3Var = bx3Var.d;
        ax3Var.setImeOptions(6);
        ax3Var.setMaxLines(5);
        ShapeDrawable Z2 = p0c.Z(bm.M(20.0f), p0c.u0(i2, k0cVar));
        n1c M3 = r1c.M(i2);
        bx3Var.setBackground(Z2);
        r1c.j(bx3Var, Z2, M3, null, k0cVar);
        ax3Var.addTextChangedListener(new v(this));
        frameLayout2.addView(bx3Var, o6f.c(-2.0f, -1));
        byte b2 = 0;
        frameLayout2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        ax3Var.setPadding(bm.M(11.0f), bm.M(15.0f), bm.M(53.0f), bm.M(15.0f));
        a1 a1Var2 = new a1(this.a, 0, k0cVar, context, true);
        this.q2 = a1Var2;
        a1Var2.setDivider(true);
        a1Var2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        a1Var2.setRoundRadius(12);
        a1Var2.w = new r(this, k0cVar, context, b2);
        r1();
        a1Var2.c(-1, true);
        String D0 = qgc.D0();
        this.j2 = D0;
        if (D0 == null) {
            this.j2 = bic.j();
        }
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.q1 = 0.35f;
        int i3 = p0c.U6;
        p0(p0c.u0(i3, this.H0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.v2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(12.0f));
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, p0c.u0(i3, this.H0)), p0c.u0(i3, this.H0), p0c.u0(i3, this.H0)}));
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.setRoundRadius(24);
        this.x2 = l61Var;
        l61Var.setScaleLoading(true);
        linearLayout.addView(l61Var, o6f.p(-1, 48, 1.0f, xw7.D1));
        l61 i4 = m0c.i(24, k0cVar, context, true);
        this.y2 = i4;
        i4.setOnClickListener(new b(this, (byte) 10));
        i4.setOnLongClickListener(new s(this, k0cVar, context, b2));
        linearLayout.addView(i4, o6f.t(48, 48, 5, 10, 0, 0, 0));
        l61 i5 = m0c.i(24, k0cVar, context, true);
        this.w2 = i5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131754988, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "x50");
        spannableStringBuilder.setSpan(new t0(), length, spannableStringBuilder.length(), 33);
        i5.setText(spannableStringBuilder);
        i5.setOnClickListener(new t(this, k0cVar, b2));
        FrameLayout.LayoutParams e = o6f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(linearLayout, e);
        FrameLayout.LayoutParams d = o6f.d(-1, 48.0f, 80, 12.0f, 6.0f, 12.0f, 12.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(i5, d);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.z2 = frameLayout3;
        FrameLayout.LayoutParams d2 = o6f.d(-1, 200.0f, 80, 0.0f, 0.0f, 0.0f, 60.0f);
        int i10 = d2.leftMargin;
        int i11 = this.s0;
        d2.leftMargin = i10 + i11;
        d2.rightMargin += i11;
        this.b.addView(frameLayout3, d2);
        p1(false);
        bi9 bi9Var = this.j1;
        int i12 = this.s0;
        bi9Var.setPadding(i12, 0, i12, bm.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.z1();
        this.j1.setOnItemClickListener(new u(this, b2));
        this.E1 = true;
        x xVar = new x(this);
        xVar.m = false;
        xVar.C = false;
        xVar.o(a73.h);
        xVar.n(300L);
        this.j1.setItemAnimator(xVar);
        this.j1.setOnScrollListener(new y(this, b2));
        this.M2.O(false);
        bm.g3(new a(this, b2));
        xw7.f(this.a).b(this, xw7.f4);
    }

    public static void Y0(TL_iv.PageBlock pageBlock, StringBuilder sb) {
        if ((pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter)) {
            Z0(pageBlock.text, sb);
            return;
        }
        if ((pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockCollage)) {
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption != null) {
                Z0(pageCaption.text, sb);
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
            spannableStringBuilder.append((CharSequence) fx9.r(pageBlock.text, pageBlock, true));
            return;
        }
        if ((pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockCollage)) {
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption != null) {
                spannableStringBuilder.append((CharSequence) fx9.r(pageCaption.text, null, true));
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
            if (richText != null) {
                spannableStringBuilder.append((CharSequence) fx9.r(richText, null, true));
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
                    spannableStringBuilder.append((CharSequence) fx9.r(((TL_iv.TL_pageListItemText) pageListItem).text, null, true));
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
                    spannableStringBuilder.append((CharSequence) fx9.r(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem).text, null, true));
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

    public static void n1(j41 j41Var, int i) {
        if (j41Var.X() == null) {
            return;
        }
        gs gsVar = pk7.u1(i).n4;
        boolean p = znc.h(i).p();
        j41Var.I(!p ? R.raw.star_premium_2 : R.raw.error, wi6.M0(2131754973, null), bm.R2(!p ? wi6.a0(null, null, 2131754974, Integer.valueOf(gsVar.k0.f()), Integer.valueOf(gsVar.l0.f())) : wi6.a0(null, null, 2131754975, Integer.valueOf(gsVar.l0.f())), -1, 0, new i(j41Var, (byte) 0), null)).j();
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, true, new c(this, (byte) 0), this.H0);
        this.M2 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override // sz0
    public final CharSequence F0() {
        if (this.K2 == null) {
            this.K2 = wi6.M0(2131755003, null);
            cd9 cd9Var = new cd9(R.raw.emoji_stars, bm.M(24.0f), bm.M(24.0f));
            this.L2 = cd9Var;
            cd9Var.F(true);
            this.L2.G(1);
        }
        return this.K2;
    }

    @Override // sz0
    public final void H0(float f) {
        float f2 = 1.0f - f;
        ImageView imageView = this.r2;
        imageView.setAlpha(f2);
        imageView.setScaleX(bm.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(bm.V1(0.6f, 1.0f, f2));
    }

    public final void U0(g16 g16Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = p0c.y8;
        int i2 = p0c.z8;
        c8 c8Var = new c8(1, this.H0, getContext(), false, false);
        c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(p0c.u0(i, this.H0), p0c.u0(i2, this.H0));
        c8Var.setSelectorColor(p0c.p1(0.12f, p0c.u0(i, this.H0)));
        c8Var.setOnClickListener(new q(g16Var, z, runnable, (byte) 0));
        linearLayout.addView(c8Var, o6f.o(-1, -2));
    }

    public final TLMethod_messages_composeMessageWithAI V0(int i) {
        TLMethod_messages_composeMessageWithAI tLMethod_messages_composeMessageWithAI = new TLMethod_messages_composeMessageWithAI();
        if (i == 0) {
            tLMethod_messages_composeMessageWithAI.translate_to_lang = bic.E(this.j2);
            TL_aicompose.AiComposeTone aiComposeTone = this.l2;
            tLMethod_messages_composeMessageWithAI.tone = aiComposeTone != null ? TL_aicompose.InputAiComposeTone.from(aiComposeTone) : TL_aicompose.InputAiComposeTone.fromDefault(null);
            tLMethod_messages_composeMessageWithAI.emojify = this.m2;
            return tLMethod_messages_composeMessageWithAI;
        }
        if (i != 1) {
            if (i == 2) {
                tLMethod_messages_composeMessageWithAI.proofread = true;
            }
            return tLMethod_messages_composeMessageWithAI;
        }
        TL_aicompose.AiComposeTone selectedTone = this.q2.getSelectedTone();
        if (selectedTone instanceof u0) {
            TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
            inputaicomposetonesingleuse.custom_prompt = TextUtils.isEmpty(this.B2) ? "" : this.B2;
            tLMethod_messages_composeMessageWithAI.tone = inputaicomposetonesingleuse;
        } else if (selectedTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.inputAiComposeToneID inputaicomposetoneid = new TL_aicompose.inputAiComposeToneID();
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) selectedTone;
            inputaicomposetoneid.id = tL_aiComposeTone.id;
            inputaicomposetoneid.access_hash = tL_aiComposeTone.access_hash;
            tLMethod_messages_composeMessageWithAI.tone = inputaicomposetoneid;
        } else if (selectedTone instanceof TL_aicompose.TL_aiComposeToneDefault) {
            TL_aicompose.inputAiComposeToneDefault inputaicomposetonedefault = new TL_aicompose.inputAiComposeToneDefault();
            inputaicomposetonedefault.tone = ((TL_aicompose.TL_aiComposeToneDefault) selectedTone).tone;
            tLMethod_messages_composeMessageWithAI.tone = inputaicomposetonedefault;
        }
        tLMethod_messages_composeMessageWithAI.emojify = this.m2;
        return tLMethod_messages_composeMessageWithAI;
    }

    public final void W0() {
        if (this.S2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.S2, true);
            this.S2 = -1;
        }
        this.T2 = false;
        xxa titleTextView = this.k1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.i(null);
        }
    }

    public final pc X0() {
        a1 a1Var = this.p2;
        if (a1Var == null) {
            return null;
        }
        int selectedTab = a1Var.getSelectedTab();
        TLMethod_messages_composeMessageWithAI V0 = V0(selectedTab);
        boolean z = V0.proofread;
        if (!z && V0.translate_to_lang == null && V0.tone == null) {
            return null;
        }
        TL_aicompose.InputAiComposeTone inputAiComposeTone = V0.tone;
        if (inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse) {
            return null;
        }
        pc pcVar = new pc();
        pcVar.f = selectedTab;
        pcVar.a = z;
        pcVar.b = V0.emojify;
        pcVar.c = V0.translate_to_lang;
        pcVar.d = inputAiComposeTone;
        if (selectedTab == 0) {
            String B0 = qgc.B0(qgc.G0(this.j2, null, null));
            if (this.k2 != null) {
                B0 = j47.o(this.k2, " ", B0, new StringBuilder());
            }
            pcVar.e = B0;
        } else if (selectedTab == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.q2.getSelectedTone();
            pcVar.e = ((selectedTone instanceof u0) || selectedTone == null || TextUtils.isEmpty(selectedTone.title)) ? wi6.M0(2131754960, null) : selectedTone.title;
        } else {
            pcVar.e = wi6.M0(2131754961, null);
        }
        if (pcVar.b) {
            pcVar.e = o40.l(new StringBuilder(), pcVar.e, " + Emoji");
        }
        return pcVar;
    }

    @Override // sz0, ry0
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

    public final TL_iv.RichMessage b1() {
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

    public final CharSequence c1() {
        if (e1()) {
            TL_iv.RichMessage b1 = b1();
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

    public final boolean d1() {
        return (this.O2 == null || this.e2 == null || this.d2 || e1() || this.c2 == 0) ? false : true;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.f4) {
            r1();
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        xw7.f(this.a).n(this, xw7.f4);
        uc ucVar = this.n2;
        if (ucVar != null) {
            ucVar.d = false;
        }
        super.dismiss();
    }

    public final boolean e1() {
        return this.P1 != null;
    }

    public final void f1(boolean z) {
        View view;
        if (this.u2 != null) {
            int i = 0;
            while (true) {
                bi9 bi9Var = this.j1;
                if (i >= bi9Var.getChildCount()) {
                    view = null;
                    break;
                }
                view = bi9Var.getChildAt(i);
                ykc G = this.M2.G(RecyclerView.U(view) - 1);
                if (G != null && G.c == this.q2) {
                    break;
                } else {
                    i++;
                }
            }
            in5 in5Var = this.u2;
            if (view == null) {
                if (!z) {
                    in5Var.setVisibility(4);
                    return;
                } else {
                    in5Var.setVisibility(4);
                    this.u2.f(true);
                    return;
                }
            }
            in5Var.setVisibility(0);
            view.getLocationInWindow(this.I2);
            ((View) this.u2.getParent()).getLocationInWindow(this.J2);
            float scaleY = (view.getScaleY() * view.getHeight()) + (r7[1] - r1[1]);
            if (Math.abs(this.u2.getTranslationY() - scaleY) > 0.5f) {
                this.u2.setTranslationY(scaleY);
            }
        }
    }

    public final ykc g1(int i, TL_iv.RichMessage richMessage, boolean z) {
        if (richMessage == null) {
            richMessage = this.P1;
        }
        int i2 = ru9.b;
        ykc M = ykc.M(ru9.class);
        M.H = richMessage;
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
        oz0 oz0Var = this.k1;
        a1 a1Var = this.p2;
        if (!e1) {
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            CharSequence[] charSequenceArr = {this.O1};
            tL_textWithEntities.entities = uz6.e0(this.a).Z(charSequenceArr, true, true);
            CharSequence charSequence4 = charSequenceArr[0];
            tL_textWithEntities.text = charSequence4 != null ? charSequence4.toString() : "";
            int selectedTab = a1Var.getSelectedTab();
            TLMethod_messages_composeMessageWithAI V0 = V0(selectedTab);
            V0.text = tL_textWithEntities;
            TLMethod_messages_composeMessageWithAI tLMethod_messages_composeMessageWithAI = this.U2[selectedTab];
            if (tLMethod_messages_composeMessageWithAI != null && tLMethod_messages_composeMessageWithAI.proofread == V0.proofread && tLMethod_messages_composeMessageWithAI.emojify == V0.emojify && TL_aicompose.InputAiComposeTone.equals(tLMethod_messages_composeMessageWithAI.tone, V0.tone) && TextUtils.equals(tLMethod_messages_composeMessageWithAI.translate_to_lang, V0.translate_to_lang)) {
                return;
            }
            if (V0.emojify || V0.proofread || V0.tone != null || V0.translate_to_lang != null) {
                this.T2 = true;
                this.C2 = false;
                p1(true);
                xxa titleTextView = oz0Var.getTitleTextView();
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
                textPaint.setTextSize(bm.M(16.0f));
                int M = bm.q.x - bm.M(64.0f);
                int i = this.s0;
                int b = u7f.b(new StaticLayout(charSequence6, textPaint, (M - i) - i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount(), 1, 10);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < b; i2++) {
                    if (i2 > 0) {
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                    int M2 = bm.M((int) (Math.random() * 50.0d));
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) wi6.M0(2131748448, null));
                    fi6 fi6Var = new fi6(null, M2, 0, null);
                    fi6Var.f = bm.M(6.0f);
                    fi6Var.h = 0.5f;
                    fi6Var.n = true;
                    spannableStringBuilder.setSpan(fi6Var, length, spannableStringBuilder.length(), 33);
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
                this.S2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(V0, new tc((byte) 0), new f((Object) this, (Object) titleTextView, selectedTab, (Object) V0, (byte) 0));
                this.M2.O(true);
                return;
            }
            return;
        }
        int selectedTab3 = a1Var.getSelectedTab();
        TLMethod_messages_composeRichMessageWithAI tLMethod_messages_composeRichMessageWithAI = new TLMethod_messages_composeRichMessageWithAI();
        TL_iv.RichMessage richMessage = this.P1;
        TL_iv.TL_inputRichMessage tL_inputRichMessage = new TL_iv.TL_inputRichMessage();
        if (richMessage == null) {
            str = null;
        } else {
            tL_inputRichMessage.rtl = richMessage.rtl;
            tL_inputRichMessage.blocks = new ArrayList<>(richMessage.blocks.size());
            for (int i3 = 0; i3 < richMessage.blocks.size(); i3++) {
                tL_inputRichMessage.blocks.add(pia.x0(richMessage.blocks.get(i3)));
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
        tLMethod_messages_composeRichMessageWithAI.text = tL_inputRichMessage;
        if (selectedTab3 == 0) {
            tLMethod_messages_composeRichMessageWithAI.translate_to_lang = bic.E(this.j2);
            TL_aicompose.AiComposeTone aiComposeTone = this.l2;
            tLMethod_messages_composeRichMessageWithAI.tone = aiComposeTone != null ? TL_aicompose.InputAiComposeTone.from(aiComposeTone) : TL_aicompose.InputAiComposeTone.fromDefault(str);
            tLMethod_messages_composeRichMessageWithAI.emojify = this.m2;
        } else if (selectedTab3 == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.q2.getSelectedTone();
            if (selectedTone instanceof u0) {
                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                inputaicomposetonesingleuse.custom_prompt = TextUtils.isEmpty(this.B2) ? "" : this.B2;
                tLMethod_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
            } else if (selectedTone instanceof TL_aicompose.TL_aiComposeTone) {
                TL_aicompose.inputAiComposeToneID inputaicomposetoneid = new TL_aicompose.inputAiComposeToneID();
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) selectedTone;
                inputaicomposetoneid.id = tL_aiComposeTone.id;
                inputaicomposetoneid.access_hash = tL_aiComposeTone.access_hash;
                tLMethod_messages_composeRichMessageWithAI.tone = inputaicomposetoneid;
            } else if (selectedTone instanceof TL_aicompose.TL_aiComposeToneDefault) {
                TL_aicompose.inputAiComposeToneDefault inputaicomposetonedefault = new TL_aicompose.inputAiComposeToneDefault();
                inputaicomposetonedefault.tone = ((TL_aicompose.TL_aiComposeToneDefault) selectedTone).tone;
                tLMethod_messages_composeRichMessageWithAI.tone = inputaicomposetonedefault;
            }
            tLMethod_messages_composeRichMessageWithAI.emojify = this.m2;
        } else if (selectedTab3 == 2) {
            tLMethod_messages_composeRichMessageWithAI.proofread = true;
        }
        TLMethod_messages_composeRichMessageWithAI tLMethod_messages_composeRichMessageWithAI2 = this.V2[selectedTab3];
        if (tLMethod_messages_composeRichMessageWithAI2 != null && tLMethod_messages_composeRichMessageWithAI2.proofread == tLMethod_messages_composeRichMessageWithAI.proofread && tLMethod_messages_composeRichMessageWithAI2.emojify == tLMethod_messages_composeRichMessageWithAI.emojify && TL_aicompose.InputAiComposeTone.equals(tLMethod_messages_composeRichMessageWithAI2.tone, tLMethod_messages_composeRichMessageWithAI.tone) && TextUtils.equals(tLMethod_messages_composeRichMessageWithAI2.translate_to_lang, tLMethod_messages_composeRichMessageWithAI.translate_to_lang)) {
            return;
        }
        if (tLMethod_messages_composeRichMessageWithAI.emojify || tLMethod_messages_composeRichMessageWithAI.proofread || tLMethod_messages_composeRichMessageWithAI.tone != null || tLMethod_messages_composeRichMessageWithAI.translate_to_lang != null) {
            this.T2 = true;
            this.C2 = false;
            p1(true);
            xxa titleTextView2 = oz0Var.getTitleTextView();
            titleTextView2.i(this.L2);
            this.L2.start();
            if (selectedTab3 == 0) {
                this.Q1 = true;
            } else if (selectedTab3 == 1) {
                this.T1 = true;
            } else if (selectedTab3 == 2) {
                this.W1 = true;
            }
            this.S2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_composeRichMessageWithAI, new tc((byte) 0), new f((Object) this, (Object) titleTextView2, selectedTab3, (Object) tLMethod_messages_composeRichMessageWithAI, (byte) 1));
            this.M2.O(true);
        }
    }

    public final void i1(int i, int i2, boolean z) {
        if (this.f2 != null) {
            TL_iv.RichMessage b1 = b1();
            if (b1 != null) {
                this.f2.a(b1, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
                return;
            }
            return;
        }
        if (this.e2 == null || c1() == null) {
            return;
        }
        this.e2.a(c1(), Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
    }

    public final void j1(long j, boolean z, zpc zpcVar) {
        this.c2 = j;
        this.d2 = z;
        this.e2 = zpcVar;
        if (this.O2 != null) {
            return;
        }
        i0 i0Var = new i0(21, this.H0, getContext(), false);
        this.O2 = i0Var;
        Switch checkBox = i0Var.getCheckBox();
        int i = p0c.G6;
        int i2 = p0c.xi;
        int i3 = p0c.X5;
        checkBox.d(i, i2, i3, i3);
        this.O2.setBackground(p0c.d0(p0c.u0(p0c.d6, this.H0), 2, -1));
        this.O2.setOnClickListener(new b(this, (byte) 8));
    }

    public final void k1(TL_iv.RichMessage richMessage) {
        this.P1 = richMessage;
        StringBuilder sb = new StringBuilder();
        byte b = 0;
        for (int i = 0; i < richMessage.blocks.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            Y0(richMessage.blocks.get(i), sb);
        }
        f6f.b(sb.toString(), new d(this, (byte) 0), new e(b), false);
        r1();
    }

    @Override // ry0
    public final void l0() {
        try {
            super.l0();
            int u0 = p0c.u0(p0c.U6, this.H0);
            if (u0 != this.W2) {
                this.W2 = u0;
                p0(u0);
                this.v2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1(CharSequence charSequence) {
        String str;
        byte b = 1;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.toString());
            Class[] clsArr = {hzb.class, tm2.class, n1b.class, flc.class, elc.class, blc.class, clc.class, ls4.class, alc.class, zkc.class, bn.class};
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
        f6f.b(charSequence.toString(), new d(this, (byte) 1), new e(b), false);
    }

    public final void m1(TL_aicompose.AiComposeTone aiComposeTone) {
        this.l2 = aiComposeTone;
        this.k2 = (aiComposeTone == null || TextUtils.isEmpty(aiComposeTone.title)) ? null : aiComposeTone.title;
        W0();
        h1();
        this.M2.O(true);
    }

    public final void o1() {
        SpannableStringBuilder spannableStringBuilder;
        float f;
        if (d1()) {
            pc b = qc.b(this.a, this.c2);
            pc X0 = X0();
            if (b != null && X0 != null && (b.f != X0.f || b.a != X0.a || b.b != X0.b || !TextUtils.equals(b.c, X0.c) || !TL_aicompose.InputAiComposeTone.equals(qc.d(b.d), qc.d(X0.d)) || !TextUtils.equals(b.e, X0.e))) {
                qc.e(this.a, this.c2, X0);
                gx1 gx1Var = this.P2;
                if (gx1Var != null) {
                    gx1Var.run();
                }
                b = X0;
            }
            boolean z = b != null;
            if (z) {
                X0 = b;
            }
            i0 i0Var = this.O2;
            if (!i0Var.L) {
                i0Var.L = true;
                i0Var.g("Always use in this chat", "", false, false, false);
            }
            if (X0 != null) {
                if (this.R2 == null) {
                    this.R2 = new j0();
                }
                spannableStringBuilder = new SpannableStringBuilder("→");
                spannableStringBuilder.setSpan(this.R2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) X0.e);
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
                    i0Var2.O.setInterpolator(a73.h);
                    i0Var2.O.start();
                } else {
                    i0Var2.M = f;
                    i0Var2.requestLayout();
                }
            }
            this.O2.setChecked(z);
        }
    }

    public final void p1(boolean z) {
        boolean z2 = this.C2;
        byte b = 2;
        byte b2 = 1;
        l61 l61Var = this.x2;
        if (z2) {
            l61Var.setText(wi6.M0(2131747424, null));
            l61Var.setOnClickListener(new b(this, r4));
        } else {
            a1 a1Var = this.p2;
            if ((a1Var != null ? a1Var.getSelectedTab() : 0) == 1 && (this.q2.getSelectedTone() instanceof u0) && !TextUtils.equals(this.t2.getText().toString(), this.B2)) {
                l61Var.setText(wi6.M0(2131754044, null));
                l61Var.setOnClickListener(new b(this, b2));
            } else if (this.b2 == null && this.a2 == null) {
                l61Var.setText(wi6.M0(2131747424, null));
                l61Var.setOnClickListener(new b(this, (byte) 3));
            } else {
                l61Var.setText(wi6.M0(2131754999, null));
                l61Var.setOnClickListener(new b(this, b));
            }
        }
        boolean z3 = this.T2;
        ync yncVar = this.H2;
        if (yncVar != null) {
            bm.r(yncVar);
            this.H2 = null;
        }
        if (z3 != this.F2) {
            long max = z3 ? 150L : Math.max(0L, 300 - (SystemClock.uptimeMillis() - this.G2));
            ync yncVar2 = new ync(b2, this, z3);
            this.H2 = yncVar2;
            if (max <= 0) {
                yncVar2.run();
            } else {
                bm.h3(yncVar2, max);
            }
        }
        if (z && this.E2 == this.D2) {
            return;
        }
        boolean z4 = this.D2;
        this.E2 = z4;
        l61 l61Var2 = this.w2;
        LinearLayout linearLayout = this.v2;
        if (!z) {
            l61Var2.setVisibility(z4 ? 0 : 8);
            l61Var2.setAlpha(this.D2 ? 1.0f : 0.0f);
            linearLayout.setVisibility(this.D2 ? (byte) 8 : (byte) 0);
            linearLayout.setAlpha(this.D2 ? 0.0f : 1.0f);
            return;
        }
        l61Var2.setVisibility(0);
        linearLayout.setVisibility(0);
        ViewPropertyAnimator alpha = l61Var2.animate().alpha(this.D2 ? 1.0f : 0.0f);
        a73 a73Var = a73.h;
        alpha.setInterpolator(a73Var).setDuration(320L).withEndAction(new a(this, b2)).start();
        linearLayout.animate().alpha(this.D2 ? 0.0f : 1.0f).setInterpolator(a73Var).setDuration(320L).withEndAction(new a(this, b)).start();
    }

    public final void q1() {
        String str = this.B2;
        bx3 bx3Var = this.t2;
        boolean equals = TextUtils.equals(str, bx3Var.d.getText().toString());
        boolean z = !equals;
        if (this.A2 == z) {
            return;
        }
        ViewPropertyAnimator animate = bx3Var.d.animate();
        this.A2 = z;
        vu8.t(animate, !equals ? 1.0f : 0.5f, 320L);
        this.M2.O(true);
    }

    public final void r1() {
        a1 a1Var = this.q2;
        TL_aicompose.AiComposeTone selectedTone = a1Var.getSelectedTone();
        a1Var.c.removeAllViews();
        byte b = 0;
        if (e1()) {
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

    @Override // ry0, android.app.Dialog
    public final void show() {
        String str;
        a1 a1Var;
        super.show();
        oz0 oz0Var = this.k1;
        if (oz0Var != null) {
            oz0Var.setTitle(F0());
        }
        int i = (this.d2 || (this.f2 == null && this.e2 == null)) ? 8 : 0;
        l61 l61Var = this.y2;
        l61Var.setVisibility(i);
        String str2 = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131745224, null));
        gp2 gp2Var = new gp2(this.d2 ? R.drawable.filled_profile_edit_24 : R.drawable.send_plane_24, 0);
        gp2Var.s = bm.M(1.0f);
        spannableStringBuilder.setSpan(gp2Var, 0, spannableStringBuilder.length(), 33);
        l61Var.setText(spannableStringBuilder);
        if (!this.Q2 && d1()) {
            this.Q2 = true;
            pc b = qc.b(this.a, this.c2);
            if (b != null) {
                int i2 = b.f;
                a1 a1Var2 = this.p2;
                if (i2 == 1) {
                    TL_aicompose.AiComposeTone a = qc.a(this.a, b.d);
                    if (a != null && (a1Var = this.q2) != null) {
                        this.m2 = b.b;
                        a1Var2.c(1, false);
                        a1Var.d(a, false);
                    }
                } else if (i2 == 0 && (str = b.c) != null) {
                    this.m2 = b.b;
                    this.j2 = str;
                    TL_aicompose.AiComposeTone a2 = qc.a(this.a, b.d);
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
        h1();
        p1(true);
    }
}

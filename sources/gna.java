// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.net.Uri;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gna extends FrameLayout implements fwb {
    public boolean E;
    public final ArrayList F;
    public int G;
    public final ArrayList H;
    public final SparseArray I;
    public final ArrayList J;
    public final ArrayList K;
    public final Stack L;
    private Path M;
    public wxa N;
    public int O;
    public final int P;
    public StaticLayout Q;
    public int R;
    public StaticLayout S;
    public final AtomicReference T;
    public int U;
    public StaticLayout V;
    public final AtomicReference W;
    public boolean a;
    public int a0;
    public og0 b;
    public StaticLayout b0;
    public int c;
    public pa7 c0;
    public va7 d;
    public final TextPaint d0;
    public final fc6 e;
    public final TextPaint e0;
    public boolean f;
    public final TextPaint f0;
    public final TextPaint g0;
    public int h;
    public int h0;
    public StaticLayout i0;
    public int j0;
    public StaticLayout k0;
    public xm l0;
    public final iwb m0;
    public jc6 n;
    public final boolean n0;
    public final ImageReceiver r;
    public boolean s;
    public final l86 w;
    public final mi2 x;
    public fna y;

    /* JADX WARN: Multi-variable type inference failed */
    public gna(int i, iwb iwbVar, Context context) {
        super(context);
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        this.e = new fc6(this);
        this.F = new ArrayList();
        this.H = new ArrayList();
        this.I = new SparseArray();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new Stack();
        this.M = new Path();
        this.O = -1;
        this.P = bm.M(10.0f);
        this.R = bm.M(30.0f);
        this.T = new AtomicReference();
        this.U = bm.M(30.0f);
        this.W = new AtomicReference();
        this.a0 = bm.M(30.0f);
        this.j0 = bm.M(30.0f);
        this.m0 = iwbVar;
        this.n0 = i;
        setFocusable(true);
        TextPaint textPaint = new TextPaint(1);
        this.d0 = textPaint;
        textPaint.setTypeface(bm.o());
        textPaint.setColor(nwb.w0(nwb.G6, iwbVar));
        TextPaint textPaint2 = new TextPaint(1);
        this.e0 = textPaint2;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint2.setTextSize(bm.M(14.0f));
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.q0(bm.M(8.0f));
        this.w = new l86(0, iwbVar);
        mi2 mi2Var = new mi2(21, iwbVar, context);
        this.x = mi2Var;
        mi2Var.setVisibility(4);
        mi2Var.b(-1, nwb.d6, nwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(2);
        boolean z = kh6.a0;
        addView(mi2Var, k1f.d(24, 24.0f, (z ? 5 : 3) | 48, z ? 0.0f : 44.0f, 44.0f, z ? 44.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint3 = new TextPaint(1);
            this.f0 = textPaint3;
            textPaint3.setTextSize(bm.M(13.0f));
        }
        TextPaint textPaint4 = new TextPaint(1);
        this.g0 = textPaint4;
        textPaint4.setTextSize(bm.M(13.0f));
    }

    public final void a(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        String trim = str.trim();
        if (trim.startsWith("#")) {
            return;
        }
        if (bm.t(trim, "://") == -1 && trim.toString().toLowerCase().indexOf("http") != 0 && trim.toString().toLowerCase().indexOf("mailto") != 0) {
            trim = "http://".concat(trim);
        }
        this.F.add(SpannableString.valueOf(trim));
    }

    public final void b(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c((TL_iv.PageBlock) obj);
        }
    }

    public final void c(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote)) {
            d(pageBlock.text);
        } else if (pageBlock instanceof TL_iv.pageBlockCover) {
            c(((TL_iv.pageBlockCover) pageBlock).cover);
        } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
            b(((TL_iv.pageBlockBlockquoteBlocks) pageBlock).blocks);
        }
    }

    public final void d(TL_iv.RichText richText) {
        if (richText instanceof TL_iv.textUrl) {
            a(richText.url);
            return;
        }
        if (richText instanceof TL_iv.textAutoUrl) {
            a(bt9.w(richText));
            return;
        }
        if (richText instanceof TL_iv.textEmail) {
            a("mailto:" + ((TL_iv.textEmail) richText).email);
            return;
        }
        if (richText instanceof TL_iv.textAutoEmail) {
            a("mailto:".concat(bt9.w(richText)));
            return;
        }
        if (richText instanceof TL_iv.textConcat) {
            for (int i = 0; i < richText.texts.size(); i++) {
                d(richText.texts.get(i));
            }
            return;
        }
        if ((richText instanceof TL_iv.textBold) || (richText instanceof TL_iv.textItalic) || (richText instanceof TL_iv.textUnderline) || (richText instanceof TL_iv.textStrike) || (richText instanceof TL_iv.textFixed) || (richText instanceof TL_iv.textSubscript) || (richText instanceof TL_iv.textSuperscript) || (richText instanceof TL_iv.textMarked) || (richText instanceof TL_iv.textAnchor)) {
            d(richText.text);
        }
    }

    public final void e() {
        this.e.e(true);
        this.h = -1;
        this.n = null;
        this.f = false;
        this.a = false;
        og0 og0Var = this.b;
        if (og0Var != null) {
            removeCallbacks(og0Var);
        }
        va7 va7Var = this.d;
        if (va7Var != null) {
            removeCallbacks(va7Var);
        }
        invalidate();
    }

    public final void f(boolean z, boolean z2) {
        mi2 mi2Var = this.x;
        if (mi2Var.getVisibility() != 0) {
            mi2Var.setVisibility(0);
        }
        mi2Var.a(z, z2);
    }

    public final void g(int i, int i2, int i3) {
        int M = bm.M(kh6.a0 ? 8.0f : bm.C);
        e();
        this.N.q = new ena(this, (byte) 0);
        int i4 = i - M;
        float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        int i5 = this.O;
        SparseArray sparseArray = this.I;
        ArrayList arrayList = this.J;
        ArrayList arrayList2 = this.K;
        ArrayList arrayList3 = this.H;
        if (i5 == 0) {
            float f = 0.0f;
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                Layout layout = (Layout) arrayList3.get(i6);
                f += layout.getLineBottom(layout.getLineCount() - 1);
                Iterator it = ((List) sparseArray.get(i6)).iterator();
                while (it.hasNext()) {
                    ((wxa) it.next()).j(i4, ((i2 - this.G) - i3) + f, sqrt, false);
                }
            }
        } else if (i5 == 1) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((wxa) obj).j(i4, i2 - this.R, sqrt, false);
            }
        } else if (i5 == 2) {
            int size2 = arrayList2.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj2 = arrayList2.get(i8);
                i8++;
                ((wxa) obj2).j(i4, i2 - this.U, sqrt, false);
            }
        }
        for (int i9 = 0; i9 <= 2; i9++) {
            if (i9 != this.O) {
                if (i9 == 0) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        Layout layout2 = (Layout) arrayList3.get(i10);
                        layout2.getLineBottom(layout2.getLineCount() - 1);
                        Iterator it2 = ((List) sparseArray.get(i10)).iterator();
                        while (it2.hasNext()) {
                            ((wxa) it2.next()).j(r12.getBounds().centerX(), r12.getBounds().centerY(), sqrt, false);
                        }
                    }
                } else if (i9 == 1) {
                    int size3 = arrayList.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj3 = arrayList.get(i11);
                        i11++;
                        ((wxa) obj3).j(r12.getBounds().centerX(), r12.getBounds().centerY(), sqrt, false);
                    }
                } else if (i9 == 2) {
                    int size4 = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size4) {
                        Object obj4 = arrayList2.get(i12);
                        i12++;
                        ((wxa) obj4).j(r12.getBounds().centerX(), r12.getBounds().centerY(), sqrt, false);
                    }
                }
            }
        }
        this.O = -1;
        this.N = null;
    }

    public ImageReceiver getLinkImageView() {
        return this.r;
    }

    public pa7 getMessage() {
        return this.c0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s) {
            this.r.I();
        }
        this.l0 = bn.update(0, this, this.l0, this.k0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.s) {
            this.r.K();
        }
        bn.release(this, this.l0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        gna gnaVar;
        Canvas canvas2 = canvas;
        iwb iwbVar = this.m0;
        if (this.n0) {
            this.f0.setColor(nwb.w0(nwb.A6, iwbVar));
        }
        StaticLayout staticLayout = this.i0;
        int i = this.P;
        if (staticLayout != null) {
            canvas2.save();
            canvas2.translate(bm.M(kh6.a0 ? 8.0f : bm.C) + (kh6.a0 ? 0 : this.h0), i);
            this.i0.draw(canvas2);
            canvas2.restore();
        }
        if (this.Q != null) {
            canvas2.save();
            float M = bm.M(kh6.a0 ? 8.0f : bm.C);
            if (kh6.a0) {
                M += this.i0 == null ? 0.0f : bm.M(4.0f) + r3.getWidth();
            }
            canvas2.translate(M, i);
            this.Q.draw(canvas2);
            canvas2.restore();
        }
        if (this.b0 != null) {
            this.g0.setColor(nwb.w0(nwb.G6, iwbVar));
            canvas2.save();
            canvas2.translate(bm.M(kh6.a0 ? 8.0f : bm.C), this.a0);
            this.b0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.S;
        TextPaint textPaint = this.e0;
        if (staticLayout2 != null) {
            textPaint.setColor(nwb.w0(nwb.G6, iwbVar));
            canvas2.save();
            canvas2.translate(bm.M(kh6.a0 ? 8.0f : bm.C), this.R);
            wxa.g(this, false, textPaint.getColor(), -bm.M(2.0f), this.T, 0, this.S, this.J, canvas2, false);
            canvas2.restore();
        }
        if (this.V != null) {
            textPaint.setColor(nwb.w0(nwb.G6, iwbVar));
            canvas2.save();
            canvas2.translate(bm.M(kh6.a0 ? 8.0f : bm.C), this.U);
            wxa.g(this, false, textPaint.getColor(), -bm.M(2.0f), this.W, 0, this.V, this.K, canvas2, false);
            gnaVar = this;
            canvas2.restore();
        } else {
            gnaVar = this;
        }
        ArrayList arrayList = gnaVar.H;
        if (!arrayList.isEmpty()) {
            textPaint.setColor(nwb.w0(nwb.J6, iwbVar));
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                StaticLayout staticLayout3 = (StaticLayout) arrayList.get(i3);
                List list = (List) gnaVar.I.get(i3);
                if (staticLayout3.getLineCount() > 0) {
                    canvas2.save();
                    canvas2.translate(bm.M(kh6.a0 ? 8.0f : bm.C), gnaVar.G + i2);
                    gnaVar.M.rewind();
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Rect bounds = ((wxa) it.next()).getBounds();
                            gnaVar.M.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                        }
                    }
                    canvas2.save();
                    canvas2.clipPath(gnaVar.M, Region.Op.DIFFERENCE);
                    staticLayout3.draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipPath(gnaVar.M);
                    gnaVar.M.rewind();
                    if (list != null && !list.isEmpty()) {
                        ((wxa) list.get(0)).e(gnaVar.M);
                    }
                    canvas2.clipPath(gnaVar.M);
                    staticLayout3.draw(canvas2);
                    canvas2.restore();
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((wxa) it2.next()).draw(canvas2);
                        }
                    }
                    canvas2.restore();
                    i2 += staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
                }
            }
            if (gnaVar.e.g(canvas2)) {
                gnaVar.invalidate();
            }
        }
        if (gnaVar.k0 != null) {
            canvas2.save();
            canvas2.translate(bm.M(kh6.a0 ? 8.0f : bm.C), gnaVar.j0);
            gnaVar.k0.draw(canvas2);
            bn.drawAnimatedEmojis(canvas, gnaVar.k0, gnaVar.l0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2 = canvas;
            canvas2.restore();
        }
        gnaVar.w.draw(canvas2);
        if (gnaVar.s) {
            gnaVar.r.h(canvas2, null);
        }
        if (gnaVar.E) {
            if (kh6.a0) {
                canvas2.drawLine(0.0f, gnaVar.getMeasuredHeight() - 1, gnaVar.getMeasuredWidth() - bm.M(bm.C), gnaVar.getMeasuredHeight() - 1, nwb.j0);
            } else {
                canvas.drawLine(bm.M(bm.C), gnaVar.getMeasuredHeight() - 1, gnaVar.getMeasuredWidth(), gnaVar.getMeasuredHeight() - 1, nwb.j0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.Q;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.S != null) {
            sb.append(", ");
            sb.append(this.S.getText());
        }
        if (this.V != null) {
            sb.append(", ");
            sb.append(this.V.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        if (this.x.a.q) {
            accessibilityNodeInfo.setChecked(true);
            accessibilityNodeInfo.setCheckable(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0120, code lost:
    
        if (r6.length() == 0) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x03cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:387:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x020c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v29, types: [android.text.Spannable, android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r7v65, types: [android.text.Spannable, android.text.SpannableStringBuilder] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        String str;
        String str2;
        String str3;
        pa7 pa7Var;
        float f;
        SpannableStringBuilder spannableStringBuilder;
        pa7 pa7Var2;
        boolean z2;
        SpannableStringBuilder spannableStringBuilder2;
        TextPaint textPaint;
        int i3;
        String str4;
        int i4;
        pa7 pa7Var3;
        StaticLayout staticLayout;
        float f2;
        int M;
        float f3;
        int i5;
        int i6;
        StaticLayout staticLayout2;
        int i7;
        StaticLayout staticLayout3;
        float f4;
        StaticLayout staticLayout4;
        StaticLayout staticLayout5;
        int i8;
        SparseArray sparseArray;
        l86 l86Var;
        ArrayList arrayList;
        TextPaint textPaint2;
        int i9;
        boolean z3;
        SparseArray sparseArray2;
        int i10;
        l86 l86Var2;
        CharSequence ellipsize;
        StaticLayout staticLayout6;
        int i11;
        StaticLayout staticLayout7;
        boolean z4;
        StaticLayout staticLayout8;
        CharSequence y1;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        int lastIndexOf;
        int i12;
        int i13;
        SpannableStringBuilder spannableStringBuilder3;
        boolean z5;
        String str5;
        int lastIndexOf2;
        String str6;
        String str7;
        String str8;
        int i14;
        SpannableString valueOf;
        int i15;
        int i16;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        String str9;
        ArrayList arrayList3 = this.K;
        ArrayList arrayList4 = this.J;
        this.s = false;
        this.S = null;
        this.Q = null;
        this.V = null;
        this.b0 = null;
        ArrayList arrayList5 = this.H;
        arrayList5.clear();
        ArrayList arrayList6 = this.F;
        arrayList6.clear();
        int size = (View.MeasureSpec.getSize(i) - bm.M(bm.C)) - bm.M(8.0f);
        pa7 pa7Var4 = this.c0;
        TLRPC.MessageMedia messageMedia = pa7Var4.k.media;
        boolean z6 = true;
        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage instanceof TLRPC.TL_webPage) {
                if (pa7Var4.p0 == null && webPage.photo != null) {
                    pa7Var4.r0(true);
                }
                boolean z7 = (webPage.photo == null || this.c0.p0 == null) ? false : true;
                str2 = webPage.title;
                if (str2 == null) {
                    str2 = webPage.site_name;
                }
                str3 = webPage.description;
                str = webPage.url;
                z = z7;
                pa7Var = this.c0;
                if (pa7Var != null || pa7Var.k.entities.isEmpty()) {
                    f = 8.0f;
                    spannableStringBuilder = null;
                } else {
                    f = 8.0f;
                    int i17 = 0;
                    SpannableStringBuilder spannableStringBuilder4 = null;
                    while (i17 < this.c0.k.entities.size()) {
                        TLRPC.MessageEntity messageEntity = this.c0.k.entities.get(i17);
                        if (messageEntity.length <= 0 || (i13 = messageEntity.offset) < 0 || i13 >= this.c0.k.message.length()) {
                            i12 = i17;
                        } else {
                            if (messageEntity.offset + messageEntity.length > this.c0.k.message.length()) {
                                messageEntity.length = this.c0.k.message.length() - messageEntity.offset;
                            }
                            if (i17 == 0 && str != null && (messageEntity.offset != 0 || messageEntity.length != this.c0.k.message.length())) {
                                if (this.c0.k.entities.size() != z6) {
                                    spannableStringBuilder4 = SpannableStringBuilder.valueOf(this.c0.k.message);
                                    dy6.g(this.c0, spannableStringBuilder4);
                                } else if (str3 == null) {
                                    spannableStringBuilder4 = SpannableStringBuilder.valueOf(this.c0.k.message);
                                    dy6.g(this.c0, spannableStringBuilder4);
                                }
                            }
                            SpannableStringBuilder spannableStringBuilder5 = spannableStringBuilder4;
                            try {
                            } catch (Exception e) {
                                e = e;
                                i12 = i17;
                            }
                            if ((messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntityUrl)) {
                                if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                                    String str10 = this.c0.k.message;
                                    int i18 = messageEntity.offset;
                                    str5 = str10.substring(i18, messageEntity.length + i18);
                                } else {
                                    str5 = messageEntity.url;
                                }
                                if (str2 == null || str2.length() == 0) {
                                    str2 = Uri.parse(str5.toString()).getHost();
                                    if (str2 == null) {
                                        str2 = str5.toString();
                                    }
                                    if (str2 != null && (lastIndexOf2 = str2.lastIndexOf(46)) >= 0) {
                                        String substring = str2.substring(0, lastIndexOf2);
                                        int lastIndexOf3 = substring.lastIndexOf(46);
                                        if (lastIndexOf3 >= 0) {
                                            substring = substring.substring(lastIndexOf3 + 1);
                                        }
                                        str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1);
                                    }
                                    if (messageEntity.offset != 0 || messageEntity.length != this.c0.k.message.length()) {
                                        ?? valueOf2 = SpannableStringBuilder.valueOf(this.c0.k.message);
                                        dy6.g(this.c0, valueOf2);
                                        str6 = valueOf2;
                                        str3 = str6;
                                    }
                                }
                                if (str5 != null) {
                                    try {
                                        if ((bm.t(str5, "://") != -1) || str5.toString().toLowerCase().indexOf("http") == 0 || str5.toString().toLowerCase().indexOf("mailto") == 0) {
                                            i14 = 0;
                                        } else {
                                            str5 = "http://" + ((Object) str5);
                                            i14 = 7;
                                        }
                                        valueOf = SpannableString.valueOf(str5);
                                        i15 = messageEntity.offset;
                                        i16 = messageEntity.length + i15;
                                        arrayList2 = this.c0.k.entities;
                                        i12 = i17;
                                    } catch (Exception e2) {
                                        e = e2;
                                        i12 = i17;
                                        str7 = str2;
                                        str8 = str3;
                                    }
                                    try {
                                        int size2 = arrayList2.size();
                                        str7 = str2;
                                        int i19 = 0;
                                        while (i19 < size2) {
                                            try {
                                                TLRPC.MessageEntity messageEntity2 = arrayList2.get(i19);
                                                int i20 = i19 + 1;
                                                int i21 = size2;
                                                TLRPC.MessageEntity messageEntity3 = messageEntity2;
                                                int i22 = messageEntity3.offset;
                                                int i23 = i14;
                                                int i24 = messageEntity3.length + i22;
                                                if (!(messageEntity3 instanceof TLRPC.TL_messageEntitySpoiler) || i15 > i24 || i16 < i22) {
                                                    str8 = str3;
                                                    spannableStringBuilder3 = spannableStringBuilder5;
                                                } else {
                                                    fvb fvbVar = new fvb();
                                                    str8 = str3;
                                                    try {
                                                        fvbVar.a |= 256;
                                                        spannableStringBuilder3 = spannableStringBuilder5;
                                                        try {
                                                            valueOf.setSpan(new gvb(fvbVar, 0), Math.max(i15, i22), Math.min(i16, i24) + i23, 33);
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            str2 = str7;
                                                            str3 = str8;
                                                            z5 = true;
                                                            mf4.g(e, z5);
                                                            spannableStringBuilder4 = spannableStringBuilder3;
                                                            i17 = i12 + 1;
                                                            z6 = true;
                                                        }
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        spannableStringBuilder3 = spannableStringBuilder5;
                                                        str2 = str7;
                                                        str3 = str8;
                                                        z5 = true;
                                                        mf4.g(e, z5);
                                                        spannableStringBuilder4 = spannableStringBuilder3;
                                                        i17 = i12 + 1;
                                                        z6 = true;
                                                    }
                                                }
                                                i19 = i20;
                                                size2 = i21;
                                                i14 = i23;
                                                str3 = str8;
                                                spannableStringBuilder5 = spannableStringBuilder3;
                                            } catch (Exception e5) {
                                                e = e5;
                                                spannableStringBuilder3 = spannableStringBuilder5;
                                                str2 = str7;
                                                z5 = true;
                                                mf4.g(e, z5);
                                                spannableStringBuilder4 = spannableStringBuilder3;
                                                i17 = i12 + 1;
                                                z6 = true;
                                            }
                                        }
                                        str9 = str3;
                                        spannableStringBuilder3 = spannableStringBuilder5;
                                        arrayList6.add(valueOf);
                                    } catch (Exception e6) {
                                        e = e6;
                                        spannableStringBuilder3 = spannableStringBuilder5;
                                        z5 = true;
                                        mf4.g(e, z5);
                                        spannableStringBuilder4 = spannableStringBuilder3;
                                        i17 = i12 + 1;
                                        z6 = true;
                                    }
                                } else {
                                    i12 = i17;
                                    str7 = str2;
                                    str9 = str3;
                                    spannableStringBuilder3 = spannableStringBuilder5;
                                }
                                str2 = str7;
                                str3 = str9;
                                spannableStringBuilder4 = spannableStringBuilder3;
                            } else {
                                if (messageEntity instanceof TLRPC.TL_messageEntityEmail) {
                                    if (str2 != null) {
                                        try {
                                        } catch (Exception e7) {
                                            e = e7;
                                            i12 = i17;
                                            z5 = z6;
                                            spannableStringBuilder3 = spannableStringBuilder5;
                                            mf4.g(e, z5);
                                            spannableStringBuilder4 = spannableStringBuilder3;
                                            i17 = i12 + 1;
                                            z6 = true;
                                        }
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("mailto:");
                                    String str11 = this.c0.k.message;
                                    int i25 = messageEntity.offset;
                                    sb.append(str11.substring(i25, messageEntity.length + i25));
                                    str5 = sb.toString();
                                    String str12 = this.c0.k.message;
                                    int i26 = messageEntity.offset;
                                    str2 = str12.substring(i26, messageEntity.length + i26);
                                    if (messageEntity.offset != 0 || messageEntity.length != this.c0.k.message.length()) {
                                        ?? valueOf3 = SpannableStringBuilder.valueOf(this.c0.k.message);
                                        dy6.g(this.c0, valueOf3);
                                        str6 = valueOf3;
                                        str3 = str6;
                                    }
                                    if (str5 != null) {
                                    }
                                    str2 = str7;
                                    str3 = str9;
                                    spannableStringBuilder4 = spannableStringBuilder3;
                                }
                                str5 = null;
                                if (str5 != null) {
                                }
                                str2 = str7;
                                str3 = str9;
                                spannableStringBuilder4 = spannableStringBuilder3;
                            }
                        }
                        i17 = i12 + 1;
                        z6 = true;
                    }
                    spannableStringBuilder = spannableStringBuilder4;
                }
                if (str != null && arrayList6.isEmpty()) {
                    arrayList6.add(str);
                }
                pa7Var2 = this.c0;
                if (pa7Var2 != null && (message = pa7Var2.k) != null && (richMessage = message.rich_message) != null) {
                    b(richMessage.blocks);
                    if (!arrayList6.isEmpty()) {
                        String charSequence = ((CharSequence) arrayList6.get(0)).toString();
                        if (str2 == null || str2.length() == 0) {
                            String host = Uri.parse(charSequence.toString()).getHost();
                            str2 = host == null ? charSequence.toString() : host;
                            if (str2 != null && (lastIndexOf = str2.lastIndexOf(46)) >= 0) {
                                String substring2 = str2.substring(0, lastIndexOf);
                                int lastIndexOf4 = substring2.lastIndexOf(46);
                                if (lastIndexOf4 >= 0) {
                                    substring2 = substring2.substring(lastIndexOf4 + 1);
                                }
                                str2 = substring2.substring(0, 1).toUpperCase() + substring2.substring(1);
                            }
                        }
                    }
                }
                z2 = this.n0;
                TextPaint textPaint3 = this.f0;
                if (!z2) {
                    spannableStringBuilder2 = spannableStringBuilder;
                    String e1 = kh6.e1(this.c0.k.date);
                    int ceil = (int) Math.ceil(textPaint3.measureText(e1));
                    textPaint = textPaint3;
                    this.i0 = vd2.J1(e1, textPaint3, ceil, ceil, 0, 1);
                    this.h0 = (size - ceil) - bm.M(f);
                    i3 = bm.M(12.0f) + ceil;
                } else {
                    spannableStringBuilder2 = spannableStringBuilder;
                    textPaint = textPaint3;
                    i3 = 0;
                }
                l86 l86Var3 = this.w;
                if (str2 != null) {
                    try {
                        ?? y12 = bm.y1(str2, this.c0.a2, null);
                        int i27 = size - i3;
                        StaticLayout J1 = vd2.J1(y12 != 0 ? y12 : str2, this.d0, i27 - bm.M(4.0f), i27 - bm.M(4.0f), 0, 3);
                        this.Q = J1;
                        if (J1.getLineCount() > 0) {
                            this.R = this.P + this.Q.getLineBottom(r5.getLineCount() - 1) + bm.M(4.0f);
                        }
                    } catch (Exception e8) {
                        mf4.g(e8, true);
                    }
                    l86Var3.a(str2);
                }
                this.U = this.R;
                StaticLayout staticLayout9 = this.Q;
                int max = Math.max(1, 4 - (staticLayout9 == null ? staticLayout9.getLineCount() : 0));
                if (!z2) {
                    spannableStringBuilder2 = null;
                    str4 = null;
                } else {
                    str4 = str3;
                }
                TextPaint textPaint4 = this.e0;
                Stack stack = this.L;
                float f5 = 5.0f;
                if (str4 != null) {
                    try {
                        StaticLayout J12 = vd2.J1(str4, textPaint4, size, size, 0, max);
                        this.S = J12;
                        if (J12.getLineCount() > 0) {
                            this.U = this.R + this.S.getLineBottom(r13.getLineCount() - 1) + bm.M(5.0f);
                        }
                        stack.addAll(arrayList4);
                        arrayList4.clear();
                        if (!this.c0.N0) {
                            wxa.c(this, this.S, stack, arrayList4);
                        }
                    } catch (Exception e9) {
                        mf4.g(e9, true);
                    }
                }
                if (spannableStringBuilder2 == null) {
                    try {
                        i4 = max;
                    } catch (Exception e10) {
                        e = e10;
                        i4 = max;
                    }
                    try {
                        this.V = vd2.J1(spannableStringBuilder2, textPaint4, size, size, 0, max);
                        if (this.S != null) {
                            this.U += bm.M(10.0f);
                        }
                        stack.addAll(arrayList3);
                        arrayList3.clear();
                        if (!this.c0.N0) {
                            wxa.c(this, this.V, stack, arrayList3);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        mf4.g(e, true);
                        pa7Var3 = this.c0;
                        if (pa7Var3 != null) {
                        }
                        staticLayout = this.b0;
                        if (staticLayout != null) {
                        }
                        if (!arrayList6.isEmpty()) {
                        }
                        l86 l86Var4 = l86Var3;
                        int i28 = size;
                        int M2 = bm.M(52.0f);
                        if (kh6.a0) {
                        }
                        l86Var4.setBounds(M, bm.M(11.0f), M + M2, bm.M(63.0f));
                        if (z) {
                        }
                        if (z2) {
                        }
                        staticLayout2 = this.Q;
                        if (staticLayout2 != null) {
                        }
                        i7 = i6;
                        staticLayout3 = this.b0;
                        if (staticLayout3 != null) {
                        }
                        f4 = 5.0f;
                        staticLayout4 = this.S;
                        if (staticLayout4 != null) {
                        }
                        staticLayout5 = this.V;
                        if (staticLayout5 != null) {
                        }
                        while (i8 < arrayList5.size()) {
                        }
                        int i29 = i7 + i6;
                        if (this.k0 != null) {
                        }
                        this.x.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
                        setMeasuredDimension(View.MeasureSpec.getSize(i), j07.e(17.0f, i29, bm.M(76.0f)) + (this.E ? 1 : 0));
                    }
                } else {
                    i4 = max;
                }
                pa7Var3 = this.c0;
                if (pa7Var3 != null && !TextUtils.isEmpty(pa7Var3.k.message) && (y1 = bm.y1(dy3.m(this.c0.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), nwb.o2.getFontMetricsInt(), false, null, 0), this.c0.a2, null)) != null) {
                    String str13 = (String) this.c0.a2.get(0);
                    TextPaint textPaint5 = this.g0;
                    this.b0 = new StaticLayout(TextUtils.ellipsize(bm.R(y1, str13, size, textPaint5), textPaint5, size, TextUtils.TruncateAt.END), textPaint5, bm.M(4.0f) + size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                staticLayout = this.b0;
                if (staticLayout != null) {
                    int i30 = this.R;
                    this.a0 = i30;
                    int w = op9.w(5.0f, staticLayout.getLineBottom(staticLayout.getLineCount() - 1), i30);
                    this.R = w;
                    this.U = w;
                }
                if (!arrayList6.isEmpty()) {
                    int i31 = 0;
                    while (true) {
                        sparseArray = this.I;
                        if (i31 >= sparseArray.size()) {
                            break;
                        }
                        stack.addAll((Collection) sparseArray.get(i31));
                        i31++;
                    }
                    sparseArray.clear();
                    int i32 = 0;
                    while (i32 < arrayList6.size()) {
                        try {
                            l86Var2 = l86Var3;
                        } catch (Exception e12) {
                            e = e12;
                            l86Var = l86Var3;
                            arrayList = arrayList6;
                            textPaint2 = textPaint4;
                            i9 = size;
                        }
                        try {
                            ellipsize = TextUtils.ellipsize(bm.M2(SpannableStringBuilder.valueOf((CharSequence) arrayList6.get(i32))), textPaint4, Math.min((int) Math.ceil(textPaint4.measureText(r0, 0, r0.length())), size), TextUtils.TruncateAt.MIDDLE);
                            i11 = size;
                            TextPaint textPaint6 = textPaint4;
                            try {
                                staticLayout6 = new StaticLayout(ellipsize, textPaint6, i11, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                textPaint2 = textPaint6;
                                try {
                                    this.G = this.U;
                                    staticLayout7 = this.V;
                                } catch (Exception e13) {
                                    e = e13;
                                    i10 = i32;
                                    arrayList = arrayList6;
                                    i9 = i11;
                                    l86Var = l86Var2;
                                    z3 = true;
                                }
                            } catch (Exception e14) {
                                e = e14;
                                i10 = i32;
                                arrayList = arrayList6;
                                i9 = i11;
                                l86Var = l86Var2;
                                sparseArray2 = sparseArray;
                                textPaint2 = textPaint6;
                                z3 = true;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            arrayList = arrayList6;
                            textPaint2 = textPaint4;
                            i9 = size;
                            l86Var = l86Var2;
                            z3 = true;
                            sparseArray2 = sparseArray;
                            i10 = i32;
                            mf4.g(e, z3);
                            i32 = i10 + 1;
                            sparseArray = sparseArray2;
                            l86Var3 = l86Var;
                            textPaint4 = textPaint2;
                            arrayList6 = arrayList;
                            size = i9;
                            f5 = 5.0f;
                        }
                        if (staticLayout7 != null) {
                            try {
                            } catch (Exception e16) {
                                e = e16;
                                z4 = true;
                                i10 = i32;
                                arrayList = arrayList6;
                                i9 = i11;
                                z3 = z4;
                                l86Var = l86Var2;
                                sparseArray2 = sparseArray;
                                mf4.g(e, z3);
                                i32 = i10 + 1;
                                sparseArray = sparseArray2;
                                l86Var3 = l86Var;
                                textPaint4 = textPaint2;
                                arrayList6 = arrayList;
                                size = i9;
                                f5 = 5.0f;
                            }
                            if (staticLayout7.getLineCount() != 0) {
                                z4 = true;
                                try {
                                    this.G = this.V.getLineBottom(r3.getLineCount() - 1) + bm.M(f5) + this.G;
                                    if (this.c0.N0) {
                                        int i33 = i32;
                                        try {
                                            ArrayList arrayList7 = new ArrayList();
                                            if (ellipsize instanceof Spannable) {
                                                i10 = i33;
                                                arrayList = arrayList6;
                                                i9 = i11;
                                                z3 = z4;
                                                sparseArray2 = sparseArray;
                                                staticLayout8 = staticLayout6;
                                                l86Var = l86Var2;
                                                try {
                                                    wxa.a(this, staticLayout8, -1, -1, (Spannable) ellipsize, stack, arrayList7, null);
                                                } catch (Exception e17) {
                                                    e = e17;
                                                    mf4.g(e, z3);
                                                    i32 = i10 + 1;
                                                    sparseArray = sparseArray2;
                                                    l86Var3 = l86Var;
                                                    textPaint4 = textPaint2;
                                                    arrayList6 = arrayList;
                                                    size = i9;
                                                    f5 = 5.0f;
                                                }
                                            } else {
                                                i10 = i33;
                                                arrayList = arrayList6;
                                                i9 = i11;
                                                z3 = z4;
                                                sparseArray2 = sparseArray;
                                                staticLayout8 = staticLayout6;
                                                l86Var = l86Var2;
                                            }
                                            sparseArray2.put(i10, arrayList7);
                                        } catch (Exception e18) {
                                            e = e18;
                                            i10 = i33;
                                            arrayList = arrayList6;
                                            i9 = i11;
                                            z3 = z4;
                                            l86Var = l86Var2;
                                            sparseArray2 = sparseArray;
                                            mf4.g(e, z3);
                                            i32 = i10 + 1;
                                            sparseArray = sparseArray2;
                                            l86Var3 = l86Var;
                                            textPaint4 = textPaint2;
                                            arrayList6 = arrayList;
                                            size = i9;
                                            f5 = 5.0f;
                                        }
                                    } else {
                                        i10 = i32;
                                        arrayList = arrayList6;
                                        i9 = i11;
                                        z3 = z4;
                                        sparseArray2 = sparseArray;
                                        staticLayout8 = staticLayout6;
                                        l86Var = l86Var2;
                                    }
                                    arrayList5.add(staticLayout8);
                                } catch (Exception e19) {
                                    e = e19;
                                    i10 = i32;
                                    arrayList = arrayList6;
                                    i9 = i11;
                                    z3 = z4;
                                    l86Var = l86Var2;
                                    sparseArray2 = sparseArray;
                                    mf4.g(e, z3);
                                    i32 = i10 + 1;
                                    sparseArray = sparseArray2;
                                    l86Var3 = l86Var;
                                    textPaint4 = textPaint2;
                                    arrayList6 = arrayList;
                                    size = i9;
                                    f5 = 5.0f;
                                }
                                i32 = i10 + 1;
                                sparseArray = sparseArray2;
                                l86Var3 = l86Var;
                                textPaint4 = textPaint2;
                                arrayList6 = arrayList;
                                size = i9;
                                f5 = 5.0f;
                            }
                        }
                        z4 = true;
                        if (this.c0.N0) {
                        }
                        arrayList5.add(staticLayout8);
                        i32 = i10 + 1;
                        sparseArray = sparseArray2;
                        l86Var3 = l86Var;
                        textPaint4 = textPaint2;
                        arrayList6 = arrayList;
                        size = i9;
                        f5 = 5.0f;
                    }
                }
                l86 l86Var42 = l86Var3;
                int i282 = size;
                int M22 = bm.M(52.0f);
                if (kh6.a0) {
                    f2 = 10.0f;
                    M = j07.x(10.0f, View.MeasureSpec.getSize(i), M22);
                } else {
                    f2 = 10.0f;
                    M = bm.M(10.0f);
                }
                l86Var42.setBounds(M, bm.M(11.0f), M + M22, bm.M(63.0f));
                if (z) {
                    TLRPC.PhotoSize x = hf4.x(this.c0.p0, M22, true, null, false);
                    TLRPC.PhotoSize x2 = hf4.x(this.c0.p0, 80, false, null, false);
                    TLRPC.PhotoSize photoSize = x2 == x ? null : x2;
                    if (x != null) {
                        x.size = -1;
                    }
                    if (photoSize != null) {
                        photoSize.size = -1;
                    }
                    float M3 = bm.M(11.0f);
                    float f6 = M22;
                    ImageReceiver imageReceiver = this.r;
                    imageReceiver.i0(M, M3, f6, f6);
                    hf4.s(null, x);
                    Locale locale = Locale.US;
                    imageReceiver.Z(ws5.f(x, this.c0.n0), bh4.m(M22, M22, "_"), ws5.f(photoSize, this.c0.n0), M22 + "_" + M22 + "_b", null, 0L, null, this.c0, 0);
                    this.s = true;
                }
                if (z2) {
                    f3 = f2;
                    i5 = 1;
                    StaticLayout J13 = vd2.J1(kk4.c(this.c0, true, 2, textPaint), textPaint, i282, i282, 0, i4);
                    this.k0 = J13;
                    i6 = 0;
                    this.l0 = bn.update(0, this, this.l0, J13);
                } else {
                    f3 = f2;
                    i5 = 1;
                    i6 = 0;
                }
                staticLayout2 = this.Q;
                if (staticLayout2 != null || staticLayout2.getLineCount() == 0) {
                    i7 = i6;
                } else {
                    StaticLayout staticLayout10 = this.Q;
                    i7 = staticLayout10.getLineBottom(staticLayout10.getLineCount() - i5) + bm.M(4.0f);
                }
                staticLayout3 = this.b0;
                if (staticLayout3 != null || staticLayout3.getLineCount() == 0) {
                    f4 = 5.0f;
                } else {
                    StaticLayout staticLayout11 = this.b0;
                    f4 = 5.0f;
                    i7 = op9.w(5.0f, staticLayout11.getLineBottom(staticLayout11.getLineCount() - i5), i7);
                }
                staticLayout4 = this.S;
                if (staticLayout4 != null && staticLayout4.getLineCount() != 0) {
                    StaticLayout staticLayout12 = this.S;
                    i7 = op9.w(f4, staticLayout12.getLineBottom(staticLayout12.getLineCount() - i5), i7);
                }
                staticLayout5 = this.V;
                if (staticLayout5 != null && staticLayout5.getLineCount() != 0) {
                    StaticLayout staticLayout13 = this.V;
                    i7 = op9.w(f4, staticLayout13.getLineBottom(staticLayout13.getLineCount() - i5), i7);
                    if (this.S != null) {
                        i7 += bm.M(f3);
                    }
                }
                for (i8 = i6; i8 < arrayList5.size(); i8++) {
                    StaticLayout staticLayout14 = (StaticLayout) arrayList5.get(i8);
                    if (staticLayout14.getLineCount() > 0) {
                        i6 = staticLayout14.getLineBottom(staticLayout14.getLineCount() - i5) + i6;
                    }
                }
                int i292 = i7 + i6;
                if (this.k0 != null) {
                    this.j0 = bm.M(f4) + this.G + i6;
                    StaticLayout staticLayout15 = this.k0;
                    i292 = op9.w(f4, staticLayout15.getLineBottom(staticLayout15.getLineCount() - i5), i292);
                }
                this.x.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
                setMeasuredDimension(View.MeasureSpec.getSize(i), j07.e(17.0f, i292, bm.M(76.0f)) + (this.E ? 1 : 0));
            }
        }
        z = false;
        str = null;
        str2 = null;
        str3 = null;
        pa7Var = this.c0;
        if (pa7Var != null) {
        }
        f = 8.0f;
        spannableStringBuilder = null;
        if (str != null) {
            arrayList6.add(str);
        }
        pa7Var2 = this.c0;
        if (pa7Var2 != null) {
            b(richMessage.blocks);
            if (!arrayList6.isEmpty()) {
            }
        }
        z2 = this.n0;
        TextPaint textPaint32 = this.f0;
        if (!z2) {
        }
        l86 l86Var32 = this.w;
        if (str2 != null) {
        }
        this.U = this.R;
        StaticLayout staticLayout92 = this.Q;
        int max2 = Math.max(1, 4 - (staticLayout92 == null ? staticLayout92.getLineCount() : 0));
        if (!z2) {
        }
        TextPaint textPaint42 = this.e0;
        Stack stack2 = this.L;
        float f52 = 5.0f;
        if (str4 != null) {
        }
        if (spannableStringBuilder2 == null) {
        }
        pa7Var3 = this.c0;
        if (pa7Var3 != null) {
            String str132 = (String) this.c0.a2.get(0);
            TextPaint textPaint52 = this.g0;
            this.b0 = new StaticLayout(TextUtils.ellipsize(bm.R(y1, str132, size, textPaint52), textPaint52, size, TextUtils.TruncateAt.END), textPaint52, bm.M(4.0f) + size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        staticLayout = this.b0;
        if (staticLayout != null) {
        }
        if (!arrayList6.isEmpty()) {
        }
        l86 l86Var422 = l86Var32;
        int i2822 = size;
        int M222 = bm.M(52.0f);
        if (kh6.a0) {
        }
        l86Var422.setBounds(M, bm.M(11.0f), M + M222, bm.M(63.0f));
        if (z) {
        }
        if (z2) {
        }
        staticLayout2 = this.Q;
        if (staticLayout2 != null) {
        }
        i7 = i6;
        staticLayout3 = this.b0;
        if (staticLayout3 != null) {
        }
        f4 = 5.0f;
        staticLayout4 = this.S;
        if (staticLayout4 != null) {
            StaticLayout staticLayout122 = this.S;
            i7 = op9.w(f4, staticLayout122.getLineBottom(staticLayout122.getLineCount() - i5), i7);
        }
        staticLayout5 = this.V;
        if (staticLayout5 != null) {
            StaticLayout staticLayout132 = this.V;
            i7 = op9.w(f4, staticLayout132.getLineBottom(staticLayout132.getLineCount() - i5), i7);
            if (this.S != null) {
            }
        }
        while (i8 < arrayList5.size()) {
        }
        int i2922 = i7 + i6;
        if (this.k0 != null) {
        }
        this.x.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
        setMeasuredDimension(View.MeasureSpec.getSize(i), j07.e(17.0f, i2922, bm.M(76.0f)) + (this.E ? 1 : 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        fna fnaVar;
        boolean z2;
        int i;
        int i2;
        int i3;
        String str;
        TLRPC.MessageMedia messageMedia;
        if (this.c0 != null) {
            ArrayList arrayList = this.H;
            if (!arrayList.isEmpty() && (fnaVar = this.y) != null && fnaVar.b()) {
                if (motionEvent.getAction() != 0 && ((!this.f && this.N == null) || motionEvent.getAction() != 1)) {
                    if (motionEvent.getAction() == 3) {
                        e();
                    }
                    z = false;
                    if (z) {
                        return true;
                    }
                }
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z = false;
                        break;
                    }
                    StaticLayout staticLayout = (StaticLayout) arrayList.get(i4);
                    if (staticLayout.getLineCount() > 0) {
                        int lineBottom = staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
                        int M = bm.M(kh6.a0 ? 8.0f : bm.C);
                        float f = x;
                        float f2 = M;
                        if (f < staticLayout.getLineLeft(0) + f2 || f > staticLayout.getLineWidth(0) + f2 || y < (i3 = this.G + i5) || y > i3 + lineBottom) {
                            i5 += lineBottom;
                        } else {
                            TLRPC.WebPage webPage = null;
                            if (motionEvent.getAction() == 0) {
                                this.N = null;
                                SparseArray sparseArray = this.I;
                                if (sparseArray.get(i4, null) != null) {
                                    Iterator it = ((List) sparseArray.get(i4)).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        wxa wxaVar = (wxa) it.next();
                                        if (wxaVar.getBounds().contains(x - M, (y - this.G) - i5)) {
                                            e();
                                            this.N = wxaVar;
                                            this.O = 0;
                                            break;
                                        }
                                    }
                                }
                                if (this.N == null && (this.h != i4 || this.n == null || !this.f)) {
                                    e();
                                    this.h = i4;
                                    jc6 jc6Var = new jc6(null, this.m0, x - M, (y - this.G) - i5, 0);
                                    this.n = jc6Var;
                                    yb6 b = jc6Var.b();
                                    this.f = true;
                                    this.e.a(this.n, null);
                                    if (!this.a) {
                                        this.a = true;
                                        va7 va7Var = this.d;
                                        if (va7Var == null) {
                                            va7Var = new va7(this, (byte) 29);
                                            this.d = va7Var;
                                        }
                                        postDelayed(va7Var, ViewConfiguration.getTapTimeout());
                                    }
                                    try {
                                        b.e(staticLayout, 0, f2, this.G + i5);
                                        staticLayout.getSelectionPath(0, staticLayout.getText().length(), b);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                }
                            } else if (this.f) {
                                try {
                                    if (this.h == 0 && (messageMedia = this.c0.k.media) != null) {
                                        webPage = messageMedia.webpage;
                                    }
                                    if (webPage == null || (str = webPage.embed_url) == null || str.length() == 0) {
                                        this.y.c(((CharSequence) this.F.get(this.h)).toString(), false);
                                    } else {
                                        this.y.a(webPage, this.c0);
                                    }
                                } catch (Exception e2) {
                                    mf4.g(e2, true);
                                }
                                e();
                            } else if (this.N != null) {
                                g(x, y, i5);
                            } else {
                                z2 = true;
                                z = false;
                            }
                            z = true;
                        }
                    }
                    i4++;
                }
                z2 = z;
                if (motionEvent.getAction() == 0) {
                    int M2 = bm.M(kh6.a0 ? 8.0f : bm.C);
                    StaticLayout staticLayout2 = this.S;
                    if (staticLayout2 != null && x >= M2 && x <= staticLayout2.getWidth() + M2 && y >= (i2 = this.R) && y <= this.S.getHeight() + i2) {
                        ArrayList arrayList2 = this.J;
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size) {
                                break;
                            }
                            Object obj = arrayList2.get(i6);
                            i6++;
                            wxa wxaVar2 = (wxa) obj;
                            if (wxaVar2.getBounds().contains(x - M2, y - this.R)) {
                                this.N = wxaVar2;
                                this.O = 1;
                                z = true;
                                z2 = true;
                                break;
                            }
                        }
                    }
                    StaticLayout staticLayout3 = this.V;
                    if (staticLayout3 != null && x >= M2 && x <= staticLayout3.getWidth() + M2 && y >= (i = this.U) && y <= this.V.getHeight() + i) {
                        ArrayList arrayList3 = this.K;
                        int size2 = arrayList3.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj2 = arrayList3.get(i7);
                            i7++;
                            wxa wxaVar3 = (wxa) obj2;
                            if (wxaVar3.getBounds().contains(x - M2, y - this.U)) {
                                this.N = wxaVar3;
                                this.O = 2;
                                z = true;
                                z2 = true;
                                break;
                            }
                        }
                    }
                    if (!z2) {
                        e();
                    }
                } else {
                    if (motionEvent.getAction() == 1 && this.N != null) {
                        g(x, y, 0);
                        z = true;
                        z2 = true;
                        break;
                    }
                    if (!z2) {
                    }
                }
                return !z || super.onTouchEvent(motionEvent);
            }
        }
        e();
        z = false;
        if (z) {
        }
    }

    public void setDelegate(fna fnaVar) {
        this.y = fnaVar;
    }

    @Override // fwb
    public final void updateColors() {
        try {
            TextPaint textPaint = this.d0;
            if (textPaint != null) {
                textPaint.setColor(nwb.w0(nwb.G6, this.m0));
                invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mwa extends FrameLayout implements c6c {
    public boolean H;
    public final ArrayList I;
    public int J;
    public final ArrayList K;
    public final SparseArray L;
    public final ArrayList M;
    public final ArrayList N;
    public final Stack O;
    private Path P;
    public b7b Q;
    public int R;
    public final int S;
    public StaticLayout T;
    public int U;
    public StaticLayout V;
    public final AtomicReference W;
    public boolean a;
    public int a0;
    public ah0 b;
    public StaticLayout b0;
    public int c;
    public final AtomicReference c0;
    public zi7 d;
    public int d0;
    public final ji6 e;
    public StaticLayout e0;
    public boolean f;
    public ug7 f0;
    public final TextPaint g0;
    public int h;
    public final TextPaint h0;
    public final TextPaint i0;
    public final TextPaint j0;
    public int k0;
    public StaticLayout l0;
    public int m0;
    public ni6 n;
    public StaticLayout n0;
    public ym o0;
    public final f6c p0;
    public final boolean q0;
    public final ImageReceiver r;
    public boolean s;
    public final oe6 w;
    public final ck2 x;
    public lwa y;

    /* JADX WARN: Multi-variable type inference failed */
    public mwa(int i, f6c f6cVar, Context context) {
        super(context);
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        this.e = new ji6(this);
        this.I = new ArrayList();
        this.K = new ArrayList();
        this.L = new SparseArray();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new Stack();
        this.P = new Path();
        this.R = -1;
        this.S = cm.M(10.0f);
        this.U = cm.M(30.0f);
        this.W = new AtomicReference();
        this.a0 = cm.M(30.0f);
        this.c0 = new AtomicReference();
        this.d0 = cm.M(30.0f);
        this.m0 = cm.M(30.0f);
        this.p0 = f6cVar;
        this.q0 = i;
        setFocusable(true);
        TextPaint textPaint = new TextPaint(1);
        this.g0 = textPaint;
        textPaint.setTypeface(cm.o());
        textPaint.setColor(j6c.u0(j6c.A6, f6cVar));
        TextPaint textPaint2 = new TextPaint(1);
        this.h0 = textPaint2;
        textPaint.setTextSize(cm.M(14.0f));
        textPaint2.setTextSize(cm.M(14.0f));
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.p0(cm.M(8.0f));
        this.w = new oe6(0, f6cVar);
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.x = ck2Var;
        ck2Var.setVisibility(4);
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(2);
        boolean z = on6.a0;
        addView(ck2Var, zdf.d(24, 24.0f, (z ? 5 : 3) | 48, z ? 0.0f : 44.0f, 44.0f, z ? 44.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTextSize(cm.M(13.0f));
        }
        TextPaint textPaint4 = new TextPaint(1);
        this.j0 = textPaint4;
        textPaint4.setTextSize(cm.M(13.0f));
    }

    public final void a(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        String trim = str.trim();
        if (trim.startsWith("#")) {
            return;
        }
        if (cm.t(trim, "://") == -1 && trim.toString().toLowerCase().indexOf("http") != 0 && trim.toString().toLowerCase().indexOf("mailto") != 0) {
            trim = "http://".concat(trim);
        }
        this.I.add(SpannableString.valueOf(trim));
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
            a(d1a.w(richText));
            return;
        }
        if (richText instanceof TL_iv.textEmail) {
            a("mailto:" + ((TL_iv.textEmail) richText).email);
            return;
        }
        if (richText instanceof TL_iv.textAutoEmail) {
            a("mailto:".concat(d1a.w(richText)));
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
        ah0 ah0Var = this.b;
        if (ah0Var != null) {
            removeCallbacks(ah0Var);
        }
        zi7 zi7Var = this.d;
        if (zi7Var != null) {
            removeCallbacks(zi7Var);
        }
        invalidate();
    }

    public final void f(boolean z, boolean z2) {
        ck2 ck2Var = this.x;
        if (ck2Var.getVisibility() != 0) {
            ck2Var.setVisibility(0);
        }
        ck2Var.a(z, z2);
    }

    public final void g(int i, int i2, int i3) {
        int M = cm.M(on6.a0 ? 8.0f : cm.C);
        e();
        this.Q.q = new kwa(this, (byte) 0);
        int i4 = i - M;
        float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        int i5 = this.R;
        SparseArray sparseArray = this.L;
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        ArrayList arrayList3 = this.K;
        if (i5 == 0) {
            float f = 0.0f;
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                Layout layout = (Layout) arrayList3.get(i6);
                f += layout.getLineBottom(layout.getLineCount() - 1);
                Iterator it = ((List) sparseArray.get(i6)).iterator();
                while (it.hasNext()) {
                    ((b7b) it.next()).j(i4, ((i2 - this.J) - i3) + f, sqrt, false);
                }
            }
        } else if (i5 == 1) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((b7b) obj).j(i4, i2 - this.U, sqrt, false);
            }
        } else if (i5 == 2) {
            int size2 = arrayList2.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj2 = arrayList2.get(i8);
                i8++;
                ((b7b) obj2).j(i4, i2 - this.a0, sqrt, false);
            }
        }
        for (int i9 = 0; i9 <= 2; i9++) {
            if (i9 != this.R) {
                if (i9 == 0) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        Layout layout2 = (Layout) arrayList3.get(i10);
                        layout2.getLineBottom(layout2.getLineCount() - 1);
                        Iterator it2 = ((List) sparseArray.get(i10)).iterator();
                        while (it2.hasNext()) {
                            ((b7b) it2.next()).j(r12.getBounds().centerX(), r12.getBounds().centerY(), sqrt, false);
                        }
                    }
                } else if (i9 == 1) {
                    int size3 = arrayList.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj3 = arrayList.get(i11);
                        i11++;
                        ((b7b) obj3).j(r12.getBounds().centerX(), r12.getBounds().centerY(), sqrt, false);
                    }
                } else if (i9 == 2) {
                    int size4 = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size4) {
                        Object obj4 = arrayList2.get(i12);
                        i12++;
                        ((b7b) obj4).j(r12.getBounds().centerX(), r12.getBounds().centerY(), sqrt, false);
                    }
                }
            }
        }
        this.R = -1;
        this.Q = null;
    }

    public ImageReceiver getLinkImageView() {
        return this.r;
    }

    public ug7 getMessage() {
        return this.f0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s) {
            this.r.H();
        }
        this.o0 = cn.update(0, this, this.o0, this.n0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.s) {
            this.r.J();
        }
        cn.release(this, this.o0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mwa mwaVar;
        Canvas canvas2 = canvas;
        f6c f6cVar = this.p0;
        if (this.q0) {
            this.i0.setColor(j6c.u0(j6c.u6, f6cVar));
        }
        StaticLayout staticLayout = this.l0;
        int i = this.S;
        if (staticLayout != null) {
            canvas2.save();
            canvas2.translate(cm.M(on6.a0 ? 8.0f : cm.C) + (on6.a0 ? 0 : this.k0), i);
            this.l0.draw(canvas2);
            canvas2.restore();
        }
        if (this.T != null) {
            canvas2.save();
            float M = cm.M(on6.a0 ? 8.0f : cm.C);
            if (on6.a0) {
                M += this.l0 == null ? 0.0f : cm.M(4.0f) + r3.getWidth();
            }
            canvas2.translate(M, i);
            this.T.draw(canvas2);
            canvas2.restore();
        }
        if (this.e0 != null) {
            this.j0.setColor(j6c.u0(j6c.A6, f6cVar));
            canvas2.save();
            canvas2.translate(cm.M(on6.a0 ? 8.0f : cm.C), this.d0);
            this.e0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.V;
        TextPaint textPaint = this.h0;
        if (staticLayout2 != null) {
            textPaint.setColor(j6c.u0(j6c.A6, f6cVar));
            canvas2.save();
            canvas2.translate(cm.M(on6.a0 ? 8.0f : cm.C), this.U);
            b7b.g(this, false, textPaint.getColor(), -cm.M(2.0f), this.W, 0, this.V, this.M, canvas2, false);
            canvas2.restore();
        }
        if (this.b0 != null) {
            textPaint.setColor(j6c.u0(j6c.A6, f6cVar));
            canvas2.save();
            canvas2.translate(cm.M(on6.a0 ? 8.0f : cm.C), this.a0);
            b7b.g(this, false, textPaint.getColor(), -cm.M(2.0f), this.c0, 0, this.b0, this.N, canvas2, false);
            mwaVar = this;
            canvas2.restore();
        } else {
            mwaVar = this;
        }
        ArrayList arrayList = mwaVar.K;
        if (!arrayList.isEmpty()) {
            textPaint.setColor(j6c.u0(j6c.D6, f6cVar));
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                StaticLayout staticLayout3 = (StaticLayout) arrayList.get(i3);
                List list = (List) mwaVar.L.get(i3);
                if (staticLayout3.getLineCount() > 0) {
                    canvas2.save();
                    canvas2.translate(cm.M(on6.a0 ? 8.0f : cm.C), mwaVar.J + i2);
                    mwaVar.P.rewind();
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Rect bounds = ((b7b) it.next()).getBounds();
                            mwaVar.P.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                        }
                    }
                    canvas2.save();
                    canvas2.clipPath(mwaVar.P, Region.Op.DIFFERENCE);
                    staticLayout3.draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipPath(mwaVar.P);
                    mwaVar.P.rewind();
                    if (list != null && !list.isEmpty()) {
                        ((b7b) list.get(0)).e(mwaVar.P);
                    }
                    canvas2.clipPath(mwaVar.P);
                    staticLayout3.draw(canvas2);
                    canvas2.restore();
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((b7b) it2.next()).draw(canvas2);
                        }
                    }
                    canvas2.restore();
                    i2 += staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
                }
            }
            if (mwaVar.e.g(canvas2)) {
                mwaVar.invalidate();
            }
        }
        if (mwaVar.n0 != null) {
            canvas2.save();
            canvas2.translate(cm.M(on6.a0 ? 8.0f : cm.C), mwaVar.m0);
            mwaVar.n0.draw(canvas2);
            cn.drawAnimatedEmojis(canvas, mwaVar.n0, mwaVar.o0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2 = canvas;
            canvas2.restore();
        }
        mwaVar.w.draw(canvas2);
        if (mwaVar.s) {
            mwaVar.r.g(canvas2);
        }
        if (mwaVar.H) {
            if (on6.a0) {
                canvas2.drawLine(0.0f, mwaVar.getMeasuredHeight() - 1, mwaVar.getMeasuredWidth() - cm.M(cm.C), mwaVar.getMeasuredHeight() - 1, j6c.h0);
            } else {
                canvas.drawLine(cm.M(cm.C), mwaVar.getMeasuredHeight() - 1, mwaVar.getMeasuredWidth(), mwaVar.getMeasuredHeight() - 1, j6c.h0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.V != null) {
            sb.append(", ");
            sb.append(this.V.getText());
        }
        if (this.b0 != null) {
            sb.append(", ");
            sb.append(this.b0.getText());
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
        ug7 ug7Var;
        float f;
        SpannableStringBuilder spannableStringBuilder;
        ug7 ug7Var2;
        boolean z2;
        SpannableStringBuilder spannableStringBuilder2;
        TextPaint textPaint;
        int i3;
        String str4;
        int i4;
        ug7 ug7Var3;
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
        oe6 oe6Var;
        ArrayList arrayList;
        TextPaint textPaint2;
        int i9;
        boolean z3;
        SparseArray sparseArray2;
        int i10;
        oe6 oe6Var2;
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
        ArrayList arrayList3 = this.N;
        ArrayList arrayList4 = this.M;
        this.s = false;
        this.V = null;
        this.T = null;
        this.b0 = null;
        this.e0 = null;
        ArrayList arrayList5 = this.K;
        arrayList5.clear();
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        int size = (View.MeasureSpec.getSize(i) - cm.M(cm.C)) - cm.M(8.0f);
        ug7 ug7Var4 = this.f0;
        TLRPC.MessageMedia messageMedia = ug7Var4.k.media;
        boolean z6 = true;
        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage instanceof TLRPC.TL_webPage) {
                if (ug7Var4.p0 == null && webPage.photo != null) {
                    ug7Var4.r0(true);
                }
                boolean z7 = (webPage.photo == null || this.f0.p0 == null) ? false : true;
                str2 = webPage.title;
                if (str2 == null) {
                    str2 = webPage.site_name;
                }
                str3 = webPage.description;
                str = webPage.url;
                z = z7;
                ug7Var = this.f0;
                if (ug7Var != null || ug7Var.k.entities.isEmpty()) {
                    f = 8.0f;
                    spannableStringBuilder = null;
                } else {
                    f = 8.0f;
                    int i17 = 0;
                    SpannableStringBuilder spannableStringBuilder4 = null;
                    while (i17 < this.f0.k.entities.size()) {
                        TLRPC.MessageEntity messageEntity = this.f0.k.entities.get(i17);
                        if (messageEntity.length <= 0 || (i13 = messageEntity.offset) < 0 || i13 >= this.f0.k.message.length()) {
                            i12 = i17;
                        } else {
                            if (messageEntity.offset + messageEntity.length > this.f0.k.message.length()) {
                                messageEntity.length = this.f0.k.message.length() - messageEntity.offset;
                            }
                            if (i17 == 0 && str != null && (messageEntity.offset != 0 || messageEntity.length != this.f0.k.message.length())) {
                                if (this.f0.k.entities.size() != z6) {
                                    spannableStringBuilder4 = SpannableStringBuilder.valueOf(this.f0.k.message);
                                    l47.g(this.f0, spannableStringBuilder4);
                                } else if (str3 == null) {
                                    spannableStringBuilder4 = SpannableStringBuilder.valueOf(this.f0.k.message);
                                    l47.g(this.f0, spannableStringBuilder4);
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
                                    String str10 = this.f0.k.message;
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
                                    if (messageEntity.offset != 0 || messageEntity.length != this.f0.k.message.length()) {
                                        ?? valueOf2 = SpannableStringBuilder.valueOf(this.f0.k.message);
                                        l47.g(this.f0, valueOf2);
                                        str6 = valueOf2;
                                        str3 = str6;
                                    }
                                }
                                if (str5 != null) {
                                    try {
                                        if ((cm.t(str5, "://") != -1) || str5.toString().toLowerCase().indexOf("http") == 0 || str5.toString().toLowerCase().indexOf("mailto") == 0) {
                                            i14 = 0;
                                        } else {
                                            str5 = "http://" + ((Object) str5);
                                            i14 = 7;
                                        }
                                        valueOf = SpannableString.valueOf(str5);
                                        i15 = messageEntity.offset;
                                        i16 = messageEntity.length + i15;
                                        arrayList2 = this.f0.k.entities;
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
                                                    a5c a5cVar = new a5c();
                                                    str8 = str3;
                                                    try {
                                                        a5cVar.a |= 256;
                                                        spannableStringBuilder3 = spannableStringBuilder5;
                                                        try {
                                                            valueOf.setSpan(new b5c(a5cVar, 0), Math.max(i15, i22), Math.min(i16, i24) + i23, 33);
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            str2 = str7;
                                                            str3 = str8;
                                                            z5 = true;
                                                            pj4.g(e, z5);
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
                                                        pj4.g(e, z5);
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
                                                pj4.g(e, z5);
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
                                        pj4.g(e, z5);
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
                                            pj4.g(e, z5);
                                            spannableStringBuilder4 = spannableStringBuilder3;
                                            i17 = i12 + 1;
                                            z6 = true;
                                        }
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("mailto:");
                                    String str11 = this.f0.k.message;
                                    int i25 = messageEntity.offset;
                                    sb.append(str11.substring(i25, messageEntity.length + i25));
                                    str5 = sb.toString();
                                    String str12 = this.f0.k.message;
                                    int i26 = messageEntity.offset;
                                    str2 = str12.substring(i26, messageEntity.length + i26);
                                    if (messageEntity.offset != 0 || messageEntity.length != this.f0.k.message.length()) {
                                        ?? valueOf3 = SpannableStringBuilder.valueOf(this.f0.k.message);
                                        l47.g(this.f0, valueOf3);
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
                ug7Var2 = this.f0;
                if (ug7Var2 != null && (message = ug7Var2.k) != null && (richMessage = message.rich_message) != null) {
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
                z2 = this.q0;
                TextPaint textPaint3 = this.i0;
                if (!z2) {
                    spannableStringBuilder2 = spannableStringBuilder;
                    String e1 = on6.e1(this.f0.k.date);
                    int ceil = (int) Math.ceil(textPaint3.measureText(e1));
                    textPaint = textPaint3;
                    this.l0 = bf2.K1(e1, textPaint3, ceil, ceil, 0, 1);
                    this.k0 = (size - ceil) - cm.M(f);
                    i3 = cm.M(12.0f) + ceil;
                } else {
                    spannableStringBuilder2 = spannableStringBuilder;
                    textPaint = textPaint3;
                    i3 = 0;
                }
                oe6 oe6Var3 = this.w;
                if (str2 != null) {
                    try {
                        ?? y12 = cm.y1(str2, this.f0.a2, null);
                        int i27 = size - i3;
                        StaticLayout K1 = bf2.K1(y12 != 0 ? y12 : str2, this.g0, i27 - cm.M(4.0f), i27 - cm.M(4.0f), 0, 3);
                        this.T = K1;
                        if (K1.getLineCount() > 0) {
                            this.U = this.S + this.T.getLineBottom(r5.getLineCount() - 1) + cm.M(4.0f);
                        }
                    } catch (Exception e8) {
                        pj4.g(e8, true);
                    }
                    oe6Var3.a(str2);
                }
                this.a0 = this.U;
                StaticLayout staticLayout9 = this.T;
                int max = Math.max(1, 4 - (staticLayout9 == null ? staticLayout9.getLineCount() : 0));
                if (!z2) {
                    spannableStringBuilder2 = null;
                    str4 = null;
                } else {
                    str4 = str3;
                }
                TextPaint textPaint4 = this.h0;
                Stack stack = this.O;
                float f5 = 5.0f;
                if (str4 != null) {
                    try {
                        StaticLayout K12 = bf2.K1(str4, textPaint4, size, size, 0, max);
                        this.V = K12;
                        if (K12.getLineCount() > 0) {
                            this.a0 = this.U + this.V.getLineBottom(r13.getLineCount() - 1) + cm.M(5.0f);
                        }
                        stack.addAll(arrayList4);
                        arrayList4.clear();
                        if (!this.f0.N0) {
                            b7b.c(this, this.V, stack, arrayList4);
                        }
                    } catch (Exception e9) {
                        pj4.g(e9, true);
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
                        this.b0 = bf2.K1(spannableStringBuilder2, textPaint4, size, size, 0, max);
                        if (this.V != null) {
                            this.a0 += cm.M(10.0f);
                        }
                        stack.addAll(arrayList3);
                        arrayList3.clear();
                        if (!this.f0.N0) {
                            b7b.c(this, this.b0, stack, arrayList3);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        pj4.g(e, true);
                        ug7Var3 = this.f0;
                        if (ug7Var3 != null) {
                        }
                        staticLayout = this.e0;
                        if (staticLayout != null) {
                        }
                        if (!arrayList6.isEmpty()) {
                        }
                        oe6 oe6Var4 = oe6Var3;
                        int i28 = size;
                        int M2 = cm.M(52.0f);
                        if (on6.a0) {
                        }
                        oe6Var4.setBounds(M, cm.M(11.0f), M + M2, cm.M(63.0f));
                        if (z) {
                        }
                        if (z2) {
                        }
                        staticLayout2 = this.T;
                        if (staticLayout2 != null) {
                        }
                        i7 = i6;
                        staticLayout3 = this.e0;
                        if (staticLayout3 != null) {
                        }
                        f4 = 5.0f;
                        staticLayout4 = this.V;
                        if (staticLayout4 != null) {
                        }
                        staticLayout5 = this.b0;
                        if (staticLayout5 != null) {
                        }
                        while (i8 < arrayList5.size()) {
                        }
                        int i29 = i7 + i6;
                        if (this.n0 != null) {
                        }
                        this.x.measure(View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30));
                        setMeasuredDimension(View.MeasureSpec.getSize(i), ny6.c(17.0f, i29, cm.M(76.0f)) + (this.H ? 1 : 0));
                    }
                } else {
                    i4 = max;
                }
                ug7Var3 = this.f0;
                if (ug7Var3 != null && !TextUtils.isEmpty(ug7Var3.k.message) && (y1 = cm.y1(m14.m(this.f0.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), j6c.i2.getFontMetricsInt(), false, null, 0), this.f0.a2, null)) != null) {
                    String str13 = (String) this.f0.a2.get(0);
                    TextPaint textPaint5 = this.j0;
                    this.e0 = new StaticLayout(TextUtils.ellipsize(cm.R(y1, str13, size, textPaint5), textPaint5, size, TextUtils.TruncateAt.END), textPaint5, cm.M(4.0f) + size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                staticLayout = this.e0;
                if (staticLayout != null) {
                    int i30 = this.U;
                    this.d0 = i30;
                    int w = le9.w(5.0f, staticLayout.getLineBottom(staticLayout.getLineCount() - 1), i30);
                    this.U = w;
                    this.a0 = w;
                }
                if (!arrayList6.isEmpty()) {
                    int i31 = 0;
                    while (true) {
                        sparseArray = this.L;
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
                            oe6Var2 = oe6Var3;
                        } catch (Exception e12) {
                            e = e12;
                            oe6Var = oe6Var3;
                            arrayList = arrayList6;
                            textPaint2 = textPaint4;
                            i9 = size;
                        }
                        try {
                            ellipsize = TextUtils.ellipsize(cm.M2(SpannableStringBuilder.valueOf((CharSequence) arrayList6.get(i32))), textPaint4, Math.min((int) Math.ceil(textPaint4.measureText(r0, 0, r0.length())), size), TextUtils.TruncateAt.MIDDLE);
                            i11 = size;
                            TextPaint textPaint6 = textPaint4;
                            try {
                                staticLayout6 = new StaticLayout(ellipsize, textPaint6, i11, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                textPaint2 = textPaint6;
                                try {
                                    this.J = this.a0;
                                    staticLayout7 = this.b0;
                                } catch (Exception e13) {
                                    e = e13;
                                    i10 = i32;
                                    arrayList = arrayList6;
                                    i9 = i11;
                                    oe6Var = oe6Var2;
                                    z3 = true;
                                }
                            } catch (Exception e14) {
                                e = e14;
                                i10 = i32;
                                arrayList = arrayList6;
                                i9 = i11;
                                oe6Var = oe6Var2;
                                sparseArray2 = sparseArray;
                                textPaint2 = textPaint6;
                                z3 = true;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            arrayList = arrayList6;
                            textPaint2 = textPaint4;
                            i9 = size;
                            oe6Var = oe6Var2;
                            z3 = true;
                            sparseArray2 = sparseArray;
                            i10 = i32;
                            pj4.g(e, z3);
                            i32 = i10 + 1;
                            sparseArray = sparseArray2;
                            oe6Var3 = oe6Var;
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
                                oe6Var = oe6Var2;
                                sparseArray2 = sparseArray;
                                pj4.g(e, z3);
                                i32 = i10 + 1;
                                sparseArray = sparseArray2;
                                oe6Var3 = oe6Var;
                                textPaint4 = textPaint2;
                                arrayList6 = arrayList;
                                size = i9;
                                f5 = 5.0f;
                            }
                            if (staticLayout7.getLineCount() != 0) {
                                z4 = true;
                                try {
                                    this.J = this.b0.getLineBottom(r3.getLineCount() - 1) + cm.M(f5) + this.J;
                                    if (this.f0.N0) {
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
                                                oe6Var = oe6Var2;
                                                try {
                                                    b7b.a(this, staticLayout8, -1, -1, (Spannable) ellipsize, stack, arrayList7, null);
                                                } catch (Exception e17) {
                                                    e = e17;
                                                    pj4.g(e, z3);
                                                    i32 = i10 + 1;
                                                    sparseArray = sparseArray2;
                                                    oe6Var3 = oe6Var;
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
                                                oe6Var = oe6Var2;
                                            }
                                            sparseArray2.put(i10, arrayList7);
                                        } catch (Exception e18) {
                                            e = e18;
                                            i10 = i33;
                                            arrayList = arrayList6;
                                            i9 = i11;
                                            z3 = z4;
                                            oe6Var = oe6Var2;
                                            sparseArray2 = sparseArray;
                                            pj4.g(e, z3);
                                            i32 = i10 + 1;
                                            sparseArray = sparseArray2;
                                            oe6Var3 = oe6Var;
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
                                        oe6Var = oe6Var2;
                                    }
                                    arrayList5.add(staticLayout8);
                                } catch (Exception e19) {
                                    e = e19;
                                    i10 = i32;
                                    arrayList = arrayList6;
                                    i9 = i11;
                                    z3 = z4;
                                    oe6Var = oe6Var2;
                                    sparseArray2 = sparseArray;
                                    pj4.g(e, z3);
                                    i32 = i10 + 1;
                                    sparseArray = sparseArray2;
                                    oe6Var3 = oe6Var;
                                    textPaint4 = textPaint2;
                                    arrayList6 = arrayList;
                                    size = i9;
                                    f5 = 5.0f;
                                }
                                i32 = i10 + 1;
                                sparseArray = sparseArray2;
                                oe6Var3 = oe6Var;
                                textPaint4 = textPaint2;
                                arrayList6 = arrayList;
                                size = i9;
                                f5 = 5.0f;
                            }
                        }
                        z4 = true;
                        if (this.f0.N0) {
                        }
                        arrayList5.add(staticLayout8);
                        i32 = i10 + 1;
                        sparseArray = sparseArray2;
                        oe6Var3 = oe6Var;
                        textPaint4 = textPaint2;
                        arrayList6 = arrayList;
                        size = i9;
                        f5 = 5.0f;
                    }
                }
                oe6 oe6Var42 = oe6Var3;
                int i282 = size;
                int M22 = cm.M(52.0f);
                if (on6.a0) {
                    f2 = 10.0f;
                    M = ny6.y(10.0f, View.MeasureSpec.getSize(i), M22);
                } else {
                    f2 = 10.0f;
                    M = cm.M(10.0f);
                }
                oe6Var42.setBounds(M, cm.M(11.0f), M + M22, cm.M(63.0f));
                if (z) {
                    TLRPC.PhotoSize x = kj4.x(this.f0.p0, M22, true, null, false);
                    TLRPC.PhotoSize x2 = kj4.x(this.f0.p0, 80, false, null, false);
                    TLRPC.PhotoSize photoSize = x2 == x ? null : x2;
                    if (x != null) {
                        x.size = -1;
                    }
                    if (photoSize != null) {
                        photoSize.size = -1;
                    }
                    float M3 = cm.M(11.0f);
                    float f6 = M22;
                    ImageReceiver imageReceiver = this.r;
                    imageReceiver.h0(M, M3, f6, f6);
                    kj4.s(null, x);
                    Locale locale = Locale.US;
                    imageReceiver.Y(qy5.f(x, this.f0.n0), nk4.o(M22, M22, "_"), qy5.f(photoSize, this.f0.n0), M22 + "_" + M22 + "_b", null, 0L, null, this.f0, 0);
                    this.s = true;
                }
                if (z2) {
                    f3 = f2;
                    i5 = 1;
                    StaticLayout K13 = bf2.K1(po4.c(this.f0, true, 2, textPaint), textPaint, i282, i282, 0, i4);
                    this.n0 = K13;
                    i6 = 0;
                    this.o0 = cn.update(0, this, this.o0, K13);
                } else {
                    f3 = f2;
                    i5 = 1;
                    i6 = 0;
                }
                staticLayout2 = this.T;
                if (staticLayout2 != null || staticLayout2.getLineCount() == 0) {
                    i7 = i6;
                } else {
                    StaticLayout staticLayout10 = this.T;
                    i7 = staticLayout10.getLineBottom(staticLayout10.getLineCount() - i5) + cm.M(4.0f);
                }
                staticLayout3 = this.e0;
                if (staticLayout3 != null || staticLayout3.getLineCount() == 0) {
                    f4 = 5.0f;
                } else {
                    StaticLayout staticLayout11 = this.e0;
                    f4 = 5.0f;
                    i7 = le9.w(5.0f, staticLayout11.getLineBottom(staticLayout11.getLineCount() - i5), i7);
                }
                staticLayout4 = this.V;
                if (staticLayout4 != null && staticLayout4.getLineCount() != 0) {
                    StaticLayout staticLayout12 = this.V;
                    i7 = le9.w(f4, staticLayout12.getLineBottom(staticLayout12.getLineCount() - i5), i7);
                }
                staticLayout5 = this.b0;
                if (staticLayout5 != null && staticLayout5.getLineCount() != 0) {
                    StaticLayout staticLayout13 = this.b0;
                    i7 = le9.w(f4, staticLayout13.getLineBottom(staticLayout13.getLineCount() - i5), i7);
                    if (this.V != null) {
                        i7 += cm.M(f3);
                    }
                }
                for (i8 = i6; i8 < arrayList5.size(); i8++) {
                    StaticLayout staticLayout14 = (StaticLayout) arrayList5.get(i8);
                    if (staticLayout14.getLineCount() > 0) {
                        i6 = staticLayout14.getLineBottom(staticLayout14.getLineCount() - i5) + i6;
                    }
                }
                int i292 = i7 + i6;
                if (this.n0 != null) {
                    this.m0 = cm.M(f4) + this.J + i6;
                    StaticLayout staticLayout15 = this.n0;
                    i292 = le9.w(f4, staticLayout15.getLineBottom(staticLayout15.getLineCount() - i5), i292);
                }
                this.x.measure(View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30));
                setMeasuredDimension(View.MeasureSpec.getSize(i), ny6.c(17.0f, i292, cm.M(76.0f)) + (this.H ? 1 : 0));
            }
        }
        z = false;
        str = null;
        str2 = null;
        str3 = null;
        ug7Var = this.f0;
        if (ug7Var != null) {
        }
        f = 8.0f;
        spannableStringBuilder = null;
        if (str != null) {
            arrayList6.add(str);
        }
        ug7Var2 = this.f0;
        if (ug7Var2 != null) {
            b(richMessage.blocks);
            if (!arrayList6.isEmpty()) {
            }
        }
        z2 = this.q0;
        TextPaint textPaint32 = this.i0;
        if (!z2) {
        }
        oe6 oe6Var32 = this.w;
        if (str2 != null) {
        }
        this.a0 = this.U;
        StaticLayout staticLayout92 = this.T;
        int max2 = Math.max(1, 4 - (staticLayout92 == null ? staticLayout92.getLineCount() : 0));
        if (!z2) {
        }
        TextPaint textPaint42 = this.h0;
        Stack stack2 = this.O;
        float f52 = 5.0f;
        if (str4 != null) {
        }
        if (spannableStringBuilder2 == null) {
        }
        ug7Var3 = this.f0;
        if (ug7Var3 != null) {
            String str132 = (String) this.f0.a2.get(0);
            TextPaint textPaint52 = this.j0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(cm.R(y1, str132, size, textPaint52), textPaint52, size, TextUtils.TruncateAt.END), textPaint52, cm.M(4.0f) + size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        staticLayout = this.e0;
        if (staticLayout != null) {
        }
        if (!arrayList6.isEmpty()) {
        }
        oe6 oe6Var422 = oe6Var32;
        int i2822 = size;
        int M222 = cm.M(52.0f);
        if (on6.a0) {
        }
        oe6Var422.setBounds(M, cm.M(11.0f), M + M222, cm.M(63.0f));
        if (z) {
        }
        if (z2) {
        }
        staticLayout2 = this.T;
        if (staticLayout2 != null) {
        }
        i7 = i6;
        staticLayout3 = this.e0;
        if (staticLayout3 != null) {
        }
        f4 = 5.0f;
        staticLayout4 = this.V;
        if (staticLayout4 != null) {
            StaticLayout staticLayout122 = this.V;
            i7 = le9.w(f4, staticLayout122.getLineBottom(staticLayout122.getLineCount() - i5), i7);
        }
        staticLayout5 = this.b0;
        if (staticLayout5 != null) {
            StaticLayout staticLayout132 = this.b0;
            i7 = le9.w(f4, staticLayout132.getLineBottom(staticLayout132.getLineCount() - i5), i7);
            if (this.V != null) {
            }
        }
        while (i8 < arrayList5.size()) {
        }
        int i2922 = i7 + i6;
        if (this.n0 != null) {
        }
        this.x.measure(View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30));
        setMeasuredDimension(View.MeasureSpec.getSize(i), ny6.c(17.0f, i2922, cm.M(76.0f)) + (this.H ? 1 : 0));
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
        lwa lwaVar;
        boolean z2;
        int i;
        int i2;
        int i3;
        String str;
        TLRPC.MessageMedia messageMedia;
        if (this.f0 != null) {
            ArrayList arrayList = this.K;
            if (!arrayList.isEmpty() && (lwaVar = this.y) != null && lwaVar.b()) {
                if (motionEvent.getAction() != 0 && ((!this.f && this.Q == null) || motionEvent.getAction() != 1)) {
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
                        int M = cm.M(on6.a0 ? 8.0f : cm.C);
                        float f = x;
                        float f2 = M;
                        if (f < staticLayout.getLineLeft(0) + f2 || f > staticLayout.getLineWidth(0) + f2 || y < (i3 = this.J + i5) || y > i3 + lineBottom) {
                            i5 += lineBottom;
                        } else {
                            TLRPC.WebPage webPage = null;
                            if (motionEvent.getAction() == 0) {
                                this.Q = null;
                                SparseArray sparseArray = this.L;
                                if (sparseArray.get(i4, null) != null) {
                                    Iterator it = ((List) sparseArray.get(i4)).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        b7b b7bVar = (b7b) it.next();
                                        if (b7bVar.getBounds().contains(x - M, (y - this.J) - i5)) {
                                            e();
                                            this.Q = b7bVar;
                                            this.R = 0;
                                            break;
                                        }
                                    }
                                }
                                if (this.Q == null && (this.h != i4 || this.n == null || !this.f)) {
                                    e();
                                    this.h = i4;
                                    ni6 ni6Var = new ni6(null, this.p0, x - M, (y - this.J) - i5, 0);
                                    this.n = ni6Var;
                                    ci6 b = ni6Var.b();
                                    this.f = true;
                                    this.e.a(this.n, null);
                                    if (!this.a) {
                                        this.a = true;
                                        zi7 zi7Var = this.d;
                                        if (zi7Var == null) {
                                            zi7Var = new zi7(this, (byte) 28);
                                            this.d = zi7Var;
                                        }
                                        postDelayed(zi7Var, ViewConfiguration.getTapTimeout());
                                    }
                                    try {
                                        b.e(staticLayout, 0, f2, this.J + i5);
                                        staticLayout.getSelectionPath(0, staticLayout.getText().length(), b);
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                }
                            } else if (this.f) {
                                try {
                                    if (this.h == 0 && (messageMedia = this.f0.k.media) != null) {
                                        webPage = messageMedia.webpage;
                                    }
                                    if (webPage == null || (str = webPage.embed_url) == null || str.length() == 0) {
                                        this.y.c(((CharSequence) this.I.get(this.h)).toString(), false);
                                    } else {
                                        this.y.a(webPage, this.f0);
                                    }
                                } catch (Exception e2) {
                                    pj4.g(e2, true);
                                }
                                e();
                            } else if (this.Q != null) {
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
                    int M2 = cm.M(on6.a0 ? 8.0f : cm.C);
                    StaticLayout staticLayout2 = this.V;
                    if (staticLayout2 != null && x >= M2 && x <= staticLayout2.getWidth() + M2 && y >= (i2 = this.U) && y <= this.V.getHeight() + i2) {
                        ArrayList arrayList2 = this.M;
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size) {
                                break;
                            }
                            Object obj = arrayList2.get(i6);
                            i6++;
                            b7b b7bVar2 = (b7b) obj;
                            if (b7bVar2.getBounds().contains(x - M2, y - this.U)) {
                                this.Q = b7bVar2;
                                this.R = 1;
                                z = true;
                                z2 = true;
                                break;
                            }
                        }
                    }
                    StaticLayout staticLayout3 = this.b0;
                    if (staticLayout3 != null && x >= M2 && x <= staticLayout3.getWidth() + M2 && y >= (i = this.a0) && y <= this.b0.getHeight() + i) {
                        ArrayList arrayList3 = this.N;
                        int size2 = arrayList3.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj2 = arrayList3.get(i7);
                            i7++;
                            b7b b7bVar3 = (b7b) obj2;
                            if (b7bVar3.getBounds().contains(x - M2, y - this.a0)) {
                                this.Q = b7bVar3;
                                this.R = 2;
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
                    if (motionEvent.getAction() == 1 && this.Q != null) {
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

    public void setDelegate(lwa lwaVar) {
        this.y = lwaVar;
    }

    @Override // c6c
    public final void updateColors() {
        try {
            TextPaint textPaint = this.g0;
            if (textPaint != null) {
                textPaint.setColor(j6c.u0(j6c.A6, this.p0));
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

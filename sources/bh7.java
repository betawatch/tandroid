// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bh7 extends FrameLayout implements f38, e8c {
    public int H;
    public int I;
    public int J;
    public CharSequence K;
    public int L;
    public SpannableStringBuilder M;
    public int N;
    public boolean O;
    public ValueAnimator P;
    public float Q;
    public Rect R;
    public Rect S;
    public final int a;
    public TLRPC.InputStickerSet b;
    public final Rect c;
    public rn d;
    public boolean e;
    public final do6 f;
    public final TextPaint h;
    public final CharSequence n;
    public StaticLayout r;
    public final String s;
    public SpannableStringBuilder w;
    public StaticLayout x;
    public int y;

    public bh7(int i, int i2, h8c h8cVar, Context context, ArrayList arrayList) {
        super(context);
        String str;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet o0;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList2;
        this.c = new Rect();
        this.e = false;
        this.N = -1;
        this.O = true;
        this.Q = 0.0f;
        this.a = i;
        int i3 = l8c.c6;
        l4a W = l8c.W(l8c.u0(i3, h8cVar), 0, 16);
        j9c M = n9c.M(i3);
        setBackground(W);
        n9c.j(this, W, null, M, h8cVar);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setTextSize(cn.M(13.0f));
        textPaint.setColor(l8c.u0(l8c.y8, h8cVar));
        if (arrayList.size() > 1) {
            SpannableStringBuilder W2 = cn.W2(i2 == 0 ? xo6.G(arrayList.size(), "MessageContainsEmojiPacks", new Object[0]) : xo6.G(arrayList.size(), "MessageContainsReactionsPacks", new Object[0]));
            this.n = W2;
            etc[] etcVarArr = (etc[]) W2.getSpans(0, W2.length(), etc.class);
            for (int i4 = 0; etcVarArr != null && i4 < etcVarArr.length; i4++) {
                int spanStart = W2.getSpanStart(etcVarArr[i4]);
                int spanEnd = W2.getSpanEnd(etcVarArr[i4]);
                W2.removeSpan(etcVarArr[i4]);
                W2.setSpan(new ah7(this), spanStart, spanEnd, 33);
            }
            return;
        }
        if (arrayList.size() != 1) {
            if (i2 == 4) {
                this.n = cn.R2(xo6.M0(2131744315, null), l8c.Rc, 2, null, h8cVar);
                return;
            }
            return;
        }
        String M0 = i2 == 0 ? xo6.M0(2131748233, null) : i2 == 3 ? xo6.M0(2131748229, null) : xo6.M0(2131748228, null);
        String[] split = M0.split("%s");
        if (split.length <= 1) {
            this.n = M0;
            return;
        }
        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) arrayList.get(0);
        this.b = inputStickerSet;
        if (inputStickerSet == null || (o0 = x57.e0(i).o0(this.b, false)) == null || (stickerSet = o0.set) == null) {
            str = null;
            document = null;
        } else {
            str = stickerSet.title;
            int i5 = 0;
            while (true) {
                ArrayList<TLRPC.Document> arrayList3 = o0.documents;
                if (arrayList3 == null || i5 >= arrayList3.size()) {
                    break;
                }
                if (o0.documents.get(i5).id == o0.set.thumb_document_id) {
                    document = o0.documents.get(i5);
                    break;
                }
                i5++;
            }
            document = null;
            if (document == null && (arrayList2 = o0.documents) != null && arrayList2.size() > 0) {
                document = o0.documents.get(0);
            }
        }
        if (str == null || document == null) {
            this.n = split[0];
            this.s = split[1];
            do6 do6Var = new do6(h8cVar);
            this.f = do6Var;
            do6Var.l = l8c.A8;
            do6Var.m = l8c.c6;
            do6Var.k(4.0f);
            return;
        }
        SpannableString spannableString = new SpannableString(fi7.V(document));
        spannableString.setSpan(new yg7(this, document, this.h.getFontMetricsInt()), 0, spannableString.length(), 33);
        rn l = rn.l(i, 0, document);
        this.d = l;
        n9c.x(this, l, l8c.h6, h8cVar, PorterDuff.Mode.SRC_IN);
        this.d.b(this);
        SpannableString spannableString2 = new SpannableString(str);
        spannableString2.setSpan(new ah7(this), 0, spannableString2.length(), 33);
        this.n = new SpannableStringBuilder().append((CharSequence) split[0]).append((CharSequence) spannableString).append(' ').append((CharSequence) spannableString2).append((CharSequence) split[1]);
        this.Q = 1.0f;
        this.b = null;
    }

    public final int a(int i, boolean z) {
        int i2;
        float f;
        if (i <= 0) {
            return 0;
        }
        CharSequence charSequence = this.K;
        TextPaint textPaint = this.h;
        CharSequence charSequence2 = this.n;
        if (charSequence2 != charSequence || this.J != i) {
            if (charSequence2 != null) {
                StaticLayout staticLayout = new StaticLayout(charSequence2, 0, charSequence2.length(), textPaint, Math.max(i, 0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.r = staticLayout;
                do6 do6Var = this.f;
                if (do6Var != null && this.S == null) {
                    int lineCount = staticLayout.getLineCount() - 1;
                    this.y = cn.M(2.0f) + ((int) this.r.getPrimaryHorizontal(charSequence2.length()));
                    this.H = this.r.getLineTop(lineCount);
                    this.I = r3 - this.H;
                    float min = Math.min(cn.M(100.0f), this.r.getWidth() - this.y);
                    Rect rect = this.R;
                    if (rect == null) {
                        rect = new Rect();
                        this.R = rect;
                    }
                    int i3 = this.y;
                    rect.set(i3, this.H, (int) (i3 + min), r3);
                    do6Var.setBounds(this.R);
                    this.e = true;
                }
            } else {
                this.r = null;
                this.e = false;
            }
            this.K = charSequence2;
            this.J = i;
        }
        SpannableStringBuilder spannableStringBuilder = this.w;
        if (spannableStringBuilder != this.M || this.L != i) {
            if (spannableStringBuilder != null) {
                SpannableStringBuilder spannableStringBuilder2 = this.w;
                i2 = i;
                this.x = new StaticLayout(spannableStringBuilder2, 0, spannableStringBuilder2.length(), textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            } else {
                i2 = i;
                this.x = null;
            }
            this.M = this.w;
            this.L = i2;
        }
        StaticLayout staticLayout2 = this.r;
        int height = staticLayout2 != null ? staticLayout2.getHeight() : 0;
        if (this.x != null) {
            f = (r14.getHeight() - this.I) * (z ? 1.0f : this.Q);
        } else {
            f = 0.0f;
        }
        return height + ((int) f);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.y8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0047, code lost:
    
        r2 = null;
     */
    @Override // f38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList;
        if (i != j38.D0 || this.b == null) {
            return;
        }
        int i3 = this.a;
        TLRPC.TL_messages_stickerSet o0 = x57.e0(i3).o0(this.b, false);
        if (o0 != null) {
            TLRPC.StickerSet stickerSet = o0.set;
            if (stickerSet != null) {
                str = stickerSet.title;
                int i4 = 0;
                while (true) {
                    ArrayList<TLRPC.Document> arrayList2 = o0.documents;
                    if (arrayList2 == null || i4 >= arrayList2.size()) {
                        break;
                    }
                    if (o0.documents.get(i4).id == o0.set.thumb_document_id) {
                        document = o0.documents.get(i4);
                        break;
                    }
                    i4++;
                }
                if (document == null && (arrayList = o0.documents) != null && arrayList.size() > 0) {
                    document = o0.documents.get(0);
                }
            } else {
                str = null;
                document = null;
            }
            if (str == null || document == null) {
                return;
            }
            rn l = rn.l(i3, 0, document);
            this.d = l;
            l.b(this);
            invalidate();
            SpannableString spannableString = new SpannableString(" ");
            spannableString.setSpan(new kl2(this, (byte) 1), 0, 1, 33);
            SpannableString spannableString2 = new SpannableString(fi7.V(document));
            spannableString2.setSpan(new zg7(this, document, this.h.getFontMetricsInt()), 0, spannableString2.length(), 33);
            SpannableString spannableString3 = new SpannableString(str);
            spannableString3.setSpan(new ah7(this), 0, spannableString3.length(), 33);
            this.w = new SpannableStringBuilder().append((CharSequence) spannableString).append((CharSequence) spannableString2).append(' ').append((CharSequence) spannableString3).append((CharSequence) this.s);
            int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            int a = a((this.N - getPaddingLeft()) - getPaddingRight(), true);
            if (this.R != null && this.x != null) {
                if (this.S == null) {
                    this.S = new Rect();
                }
                StaticLayout staticLayout = this.x;
                float primaryHorizontal = staticLayout.getPrimaryHorizontal(staticLayout.getLineEnd(0));
                Rect rect = this.S;
                Rect rect2 = this.R;
                rect.set(rect2.left, rect2.top, (int) primaryHorizontal, rect2.bottom);
            }
            this.b = null;
            ValueAnimator valueAnimator = this.P;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            boolean z = Math.abs(measuredHeight - a) > cn.M(3.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q, 1.0f);
            this.P = ofFloat;
            ofFloat.addUpdateListener(new v40((byte) 5, this, z));
            this.P.setInterpolator(m93.h);
            this.P.setStartDelay(150L);
            this.P.setDuration(400L);
            this.P.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rn rnVar = this.d;
        if (rnVar != null) {
            rnVar.b(this);
        }
        j38.f(this.a).b(this, j38.D0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rn rnVar = this.d;
        if (rnVar != null) {
            rnVar.o(this);
        }
        j38.f(this.a).n(this, j38.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (this.r != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            TextPaint textPaint = this.h;
            textPaint.setAlpha(j38.d4);
            this.r.draw(canvas);
            do6 do6Var = this.f;
            if (do6Var != null && this.e) {
                do6Var.setAlpha((int) ((1.0f - this.Q) * 255.0f));
                Rect rect2 = this.R;
                if (rect2 != null && (rect = this.S) != null) {
                    float f = this.Q;
                    Rect rect3 = cn.Q;
                    cn.a2(rect2, rect, f, rect3);
                    do6Var.setBounds(rect3);
                }
                do6Var.draw(canvas);
                invalidate();
            }
            if (this.x != null) {
                canvas.save();
                canvas.translate(0.0f, this.H);
                textPaint.setAlpha((int) (this.Q * 255.0f));
                this.x.draw(canvas);
                canvas.restore();
            }
            rn rnVar = this.d;
            if (rnVar != null) {
                rnVar.setAlpha((int) (this.Q * 255.0f));
                this.d.setBounds(this.c);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        setPadding(cn.M(13.0f), cn.M(8.0f), cn.M(13.0f), cn.M(8.0f));
        int size = View.MeasureSpec.getSize(i);
        if (this.O && (i3 = this.N) > 0) {
            size = Math.min(size, i3);
        }
        this.N = size;
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        if (paddingLeft < 0) {
            paddingLeft = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + a(paddingLeft, false), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        TextPaint textPaint = this.h;
        if (textPaint != null) {
            try {
                int alpha = textPaint.getAlpha();
                textPaint.setColor(l8c.v0(null, l8c.y8, false));
                textPaint.setAlpha(alpha);
                invalidate();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}

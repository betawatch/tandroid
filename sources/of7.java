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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class of7 extends FrameLayout implements r18, c6c {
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
    public rm d;
    public boolean e;
    public final um6 f;
    public final TextPaint h;
    public final CharSequence n;
    public StaticLayout r;
    public final String s;
    public SpannableStringBuilder w;
    public StaticLayout x;
    public int y;

    public of7(int i, int i2, f6c f6cVar, Context context, ArrayList arrayList) {
        super(context);
        String str;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet n0;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList2;
        this.c = new Rect();
        this.e = false;
        this.N = -1;
        this.O = true;
        this.Q = 0.0f;
        this.a = i;
        int i3 = j6c.c6;
        w2a V = j6c.V(j6c.u0(i3, f6cVar), 0, 16);
        i7c M = m7c.M(i3);
        setBackground(V);
        m7c.j(this, V, null, M, f6cVar);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setTextSize(cm.M(13.0f));
        textPaint.setColor(j6c.u0(j6c.y8, f6cVar));
        if (arrayList.size() > 1) {
            SpannableStringBuilder V2 = cm.V2(i2 == 0 ? on6.G(arrayList.size(), "MessageContainsEmojiPacks", new Object[0]) : on6.G(arrayList.size(), "MessageContainsReactionsPacks", new Object[0]));
            this.n = V2;
            wqc[] wqcVarArr = (wqc[]) V2.getSpans(0, V2.length(), wqc.class);
            for (int i4 = 0; wqcVarArr != null && i4 < wqcVarArr.length; i4++) {
                int spanStart = V2.getSpanStart(wqcVarArr[i4]);
                int spanEnd = V2.getSpanEnd(wqcVarArr[i4]);
                V2.removeSpan(wqcVarArr[i4]);
                V2.setSpan(new nf7(this), spanStart, spanEnd, 33);
            }
            return;
        }
        if (arrayList.size() != 1) {
            if (i2 == 4) {
                this.n = cm.Q2(on6.M0(2131744389, null), j6c.Rc, 2, null, f6cVar);
                return;
            }
            return;
        }
        String M0 = i2 == 0 ? on6.M0(2131748279, null) : i2 == 3 ? on6.M0(2131748275, null) : on6.M0(2131748274, null);
        String[] split = M0.split("%s");
        if (split.length <= 1) {
            this.n = M0;
            return;
        }
        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) arrayList.get(0);
        this.b = inputStickerSet;
        if (inputStickerSet == null || (n0 = l47.d0(i).n0(this.b, false)) == null || (stickerSet = n0.set) == null) {
            str = null;
            document = null;
        } else {
            str = stickerSet.title;
            int i5 = 0;
            while (true) {
                ArrayList<TLRPC.Document> arrayList3 = n0.documents;
                if (arrayList3 == null || i5 >= arrayList3.size()) {
                    break;
                }
                if (n0.documents.get(i5).id == n0.set.thumb_document_id) {
                    document = n0.documents.get(i5);
                    break;
                }
                i5++;
            }
            document = null;
            if (document == null && (arrayList2 = n0.documents) != null && arrayList2.size() > 0) {
                document = n0.documents.get(0);
            }
        }
        if (str == null || document == null) {
            this.n = split[0];
            this.s = split[1];
            um6 um6Var = new um6(f6cVar);
            this.f = um6Var;
            um6Var.l = j6c.A8;
            um6Var.m = j6c.c6;
            um6Var.k(4.0f);
            return;
        }
        SpannableString spannableString = new SpannableString(ug7.U(document));
        spannableString.setSpan(new lf7(this, document, this.h.getFontMetricsInt()), 0, spannableString.length(), 33);
        rm l = rm.l(i, 0, document);
        this.d = l;
        m7c.x(this, l, j6c.h6, f6cVar, PorterDuff.Mode.SRC_IN);
        this.d.b(this);
        SpannableString spannableString2 = new SpannableString(str);
        spannableString2.setSpan(new nf7(this), 0, spannableString2.length(), 33);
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
                um6 um6Var = this.f;
                if (um6Var != null && this.S == null) {
                    int lineCount = staticLayout.getLineCount() - 1;
                    this.y = cm.M(2.0f) + ((int) this.r.getPrimaryHorizontal(charSequence2.length()));
                    this.H = this.r.getLineTop(lineCount);
                    this.I = r3 - this.H;
                    float min = Math.min(cm.M(100.0f), this.r.getWidth() - this.y);
                    Rect rect = this.R;
                    if (rect == null) {
                        rect = new Rect();
                        this.R = rect;
                    }
                    int i3 = this.y;
                    rect.set(i3, this.H, (int) (i3 + min), r3);
                    um6Var.setBounds(this.R);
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

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.y8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0047, code lost:
    
        r2 = null;
     */
    @Override // r18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList;
        if (i != v18.D0 || this.b == null) {
            return;
        }
        int i3 = this.a;
        TLRPC.TL_messages_stickerSet n0 = l47.d0(i3).n0(this.b, false);
        if (n0 != null) {
            TLRPC.StickerSet stickerSet = n0.set;
            if (stickerSet != null) {
                str = stickerSet.title;
                int i4 = 0;
                while (true) {
                    ArrayList<TLRPC.Document> arrayList2 = n0.documents;
                    if (arrayList2 == null || i4 >= arrayList2.size()) {
                        break;
                    }
                    if (n0.documents.get(i4).id == n0.set.thumb_document_id) {
                        document = n0.documents.get(i4);
                        break;
                    }
                    i4++;
                }
                if (document == null && (arrayList = n0.documents) != null && arrayList.size() > 0) {
                    document = n0.documents.get(0);
                }
            } else {
                str = null;
                document = null;
            }
            if (str == null || document == null) {
                return;
            }
            rm l = rm.l(i3, 0, document);
            this.d = l;
            l.b(this);
            invalidate();
            SpannableString spannableString = new SpannableString(" ");
            spannableString.setSpan(new hk2(this, (byte) 1), 0, 1, 33);
            SpannableString spannableString2 = new SpannableString(ug7.U(document));
            spannableString2.setSpan(new mf7(this, document, this.h.getFontMetricsInt()), 0, spannableString2.length(), 33);
            SpannableString spannableString3 = new SpannableString(str);
            spannableString3.setSpan(new nf7(this), 0, spannableString3.length(), 33);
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
            boolean z = Math.abs(measuredHeight - a) > cm.M(3.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q, 1.0f);
            this.P = ofFloat;
            ofFloat.addUpdateListener(new u30((byte) 5, this, z));
            this.P.setInterpolator(i83.h);
            this.P.setStartDelay(150L);
            this.P.setDuration(400L);
            this.P.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rm rmVar = this.d;
        if (rmVar != null) {
            rmVar.b(this);
        }
        v18.f(this.a).b(this, v18.D0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rm rmVar = this.d;
        if (rmVar != null) {
            rmVar.o(this);
        }
        v18.f(this.a).n(this, v18.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (this.r != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            TextPaint textPaint = this.h;
            textPaint.setAlpha(v18.d4);
            this.r.draw(canvas);
            um6 um6Var = this.f;
            if (um6Var != null && this.e) {
                um6Var.setAlpha((int) ((1.0f - this.Q) * 255.0f));
                Rect rect2 = this.R;
                if (rect2 != null && (rect = this.S) != null) {
                    float f = this.Q;
                    Rect rect3 = cm.Q;
                    cm.Z1(rect2, rect, f, rect3);
                    um6Var.setBounds(rect3);
                }
                um6Var.draw(canvas);
                invalidate();
            }
            if (this.x != null) {
                canvas.save();
                canvas.translate(0.0f, this.H);
                textPaint.setAlpha((int) (this.Q * 255.0f));
                this.x.draw(canvas);
                canvas.restore();
            }
            rm rmVar = this.d;
            if (rmVar != null) {
                rmVar.setAlpha((int) (this.Q * 255.0f));
                this.d.setBounds(this.c);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        setPadding(cm.M(13.0f), cm.M(8.0f), cm.M(13.0f), cm.M(8.0f));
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

    @Override // c6c
    public final void updateColors() {
        TextPaint textPaint = this.h;
        if (textPaint != null) {
            try {
                int alpha = textPaint.getAlpha();
                textPaint.setColor(j6c.v0(null, j6c.y8, false));
                textPaint.setAlpha(alpha);
                invalidate();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}

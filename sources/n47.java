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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n47 extends FrameLayout implements fq7, xue {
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
    public a5c b;
    public final Rect c;
    public en d;
    public boolean e;
    public final ec6 f;
    public final TextPaint h;
    public final CharSequence n;
    public StaticLayout r;
    public final String s;
    public SpannableStringBuilder w;
    public StaticLayout x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public n47(int i, int i2, ave aveVar, Context context, ArrayList arrayList) {
        super(context);
        String str;
        dsb dsbVar;
        jpd o0;
        uzc uzcVar;
        ArrayList<dsb> arrayList2;
        this.c = new Rect();
        Object[] objArr = 0;
        this.e = false;
        this.N = -1;
        this.O = true;
        this.Q = 0.0f;
        this.a = i;
        int i3 = eve.c6;
        km9 W = eve.W(eve.u0(i3, aveVar), 0, 16);
        bwe M = fwe.M(i3);
        setBackground(W);
        fwe.j(this, W, null, M, aveVar);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setTextSize(pm.M(13.0f));
        textPaint.setColor(eve.u0(eve.y8, aveVar));
        if (arrayList.size() > 1) {
            SpannableStringBuilder X2 = pm.X2(i2 == 0 ? md6.G(arrayList.size(), "MessageContainsEmojiPacks", new Object[0]) : md6.G(arrayList.size(), "MessageContainsReactionsPacks", new Object[0]));
            this.n = X2;
            wef[] wefVarArr = (wef[]) X2.getSpans(0, X2.length(), wef.class);
            for (int i4 = 0; wefVarArr != null && i4 < wefVarArr.length; i4++) {
                int spanStart = X2.getSpanStart(wefVarArr[i4]);
                int spanEnd = X2.getSpanEnd(wefVarArr[i4]);
                X2.removeSpan(wefVarArr[i4]);
                X2.setSpan(new yk2(this), spanStart, spanEnd, 33);
            }
            return;
        }
        if (arrayList.size() != 1) {
            if (i2 == 4) {
                this.n = pm.S2(md6.M0(2131744248, null), eve.Rc, 2, null, aveVar);
                return;
            }
            return;
        }
        String M0 = i2 == 0 ? md6.M0(2131748203, null) : i2 == 3 ? md6.M0(2131748199, null) : md6.M0(2131748198, null);
        String[] split = M0.split("%s");
        if (split.length <= 1) {
            this.n = M0;
            return;
        }
        a5c a5cVar = (a5c) arrayList.get(0);
        this.b = a5cVar;
        if (a5cVar == null || (o0 = ut6.e0(i).o0(this.b, false)) == null || (uzcVar = o0.set) == null) {
            str = null;
            dsbVar = null;
        } else {
            str = uzcVar.title;
            int i5 = 0;
            while (true) {
                ArrayList<dsb> arrayList3 = o0.documents;
                if (arrayList3 == null || i5 >= arrayList3.size()) {
                    break;
                }
                if (o0.documents.get(i5).id == o0.set.thumb_document_id) {
                    dsbVar = o0.documents.get(i5);
                    break;
                }
                i5++;
            }
            dsbVar = null;
            if (dsbVar == null && (arrayList2 = o0.documents) != null && arrayList2.size() > 0) {
                dsbVar = o0.documents.get(0);
            }
        }
        if (str == null || dsbVar == null) {
            this.n = split[0];
            this.s = split[1];
            ec6 ec6Var = new ec6(aveVar);
            this.f = ec6Var;
            ec6Var.l = eve.A8;
            ec6Var.m = eve.c6;
            ec6Var.j(4.0f);
            return;
        }
        SpannableString spannableString = new SpannableString(n57.V(dsbVar));
        spannableString.setSpan(new m47(this, dsbVar, this.h.getFontMetricsInt(), objArr == true ? 1 : 0), 0, spannableString.length(), 33);
        en l = en.l(i, 0, dsbVar);
        this.d = l;
        fwe.x(this, l, eve.h6, aveVar, PorterDuff.Mode.SRC_IN);
        this.d.b(this);
        SpannableString spannableString2 = new SpannableString(str);
        spannableString2.setSpan(new yk2(this), 0, spannableString2.length(), 33);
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
                ec6 ec6Var = this.f;
                if (ec6Var != null && this.S == null) {
                    int lineCount = staticLayout.getLineCount() - 1;
                    this.y = pm.M(2.0f) + ((int) this.r.getPrimaryHorizontal(charSequence2.length()));
                    this.H = this.r.getLineTop(lineCount);
                    this.I = r3 - this.H;
                    float min = Math.min(pm.M(100.0f), this.r.getWidth() - this.y);
                    Rect rect = this.R;
                    if (rect == null) {
                        rect = new Rect();
                        this.R = rect;
                    }
                    int i3 = this.y;
                    rect.set(i3, this.H, (int) (i3 + min), r3);
                    ec6Var.setBounds(this.R);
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

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.y8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0047, code lost:
    
        r2 = null;
     */
    @Override // fq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        dsb dsbVar;
        ArrayList<dsb> arrayList;
        if (i != jq7.D0 || this.b == null) {
            return;
        }
        int i3 = this.a;
        jpd o0 = ut6.e0(i3).o0(this.b, false);
        if (o0 != null) {
            uzc uzcVar = o0.set;
            if (uzcVar != null) {
                str = uzcVar.title;
                int i4 = 0;
                while (true) {
                    ArrayList<dsb> arrayList2 = o0.documents;
                    if (arrayList2 == null || i4 >= arrayList2.size()) {
                        break;
                    }
                    if (o0.documents.get(i4).id == o0.set.thumb_document_id) {
                        dsbVar = o0.documents.get(i4);
                        break;
                    }
                    i4++;
                }
                if (dsbVar == null && (arrayList = o0.documents) != null && arrayList.size() > 0) {
                    dsbVar = o0.documents.get(0);
                }
            } else {
                str = null;
                dsbVar = null;
            }
            if (str == null || dsbVar == null) {
                return;
            }
            en l = en.l(i3, 0, dsbVar);
            this.d = l;
            l.b(this);
            invalidate();
            SpannableString spannableString = new SpannableString(" ");
            byte b = 1;
            spannableString.setSpan(new hg2(this, b), 0, 1, 33);
            SpannableString spannableString2 = new SpannableString(n57.V(dsbVar));
            spannableString2.setSpan(new m47(this, dsbVar, this.h.getFontMetricsInt(), b), 0, spannableString2.length(), 33);
            SpannableString spannableString3 = new SpannableString(str);
            spannableString3.setSpan(new yk2(this), 0, spannableString3.length(), 33);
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
            boolean z = Math.abs(measuredHeight - a) > pm.M(3.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q, 1.0f);
            this.P = ofFloat;
            ofFloat.addUpdateListener(new y30(this, z, (byte) 5));
            this.P.setInterpolator(q33.h);
            this.P.setStartDelay(150L);
            this.P.setDuration(400L);
            this.P.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        en enVar = this.d;
        if (enVar != null) {
            enVar.b(this);
        }
        jq7.f(this.a).b(this, jq7.D0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        en enVar = this.d;
        if (enVar != null) {
            enVar.o(this);
        }
        jq7.f(this.a).n(this, jq7.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (this.r != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            TextPaint textPaint = this.h;
            textPaint.setAlpha(jq7.d4);
            this.r.draw(canvas);
            ec6 ec6Var = this.f;
            if (ec6Var != null && this.e) {
                ec6Var.setAlpha((int) ((1.0f - this.Q) * 255.0f));
                Rect rect2 = this.R;
                if (rect2 != null && (rect = this.S) != null) {
                    float f = this.Q;
                    Rect rect3 = pm.Q;
                    pm.a2(rect2, rect, f, rect3);
                    ec6Var.setBounds(rect3);
                }
                ec6Var.draw(canvas);
                invalidate();
            }
            if (this.x != null) {
                canvas.save();
                canvas.translate(0.0f, this.H);
                textPaint.setAlpha((int) (this.Q * 255.0f));
                this.x.draw(canvas);
                canvas.restore();
            }
            en enVar = this.d;
            if (enVar != null) {
                enVar.setAlpha((int) (this.Q * 255.0f));
                this.d.setBounds(this.c);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        setPadding(pm.M(13.0f), pm.M(8.0f), pm.M(13.0f), pm.M(8.0f));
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

    @Override // xue
    public final void updateColors() {
        TextPaint textPaint = this.h;
        if (textPaint != null) {
            try {
                int alpha = textPaint.getAlpha();
                textPaint.setColor(eve.v0(null, eve.y8, false));
                textPaint.setAlpha(alpha);
                invalidate();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }
}

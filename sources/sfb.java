// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class sfb {
    public jc6 a;
    public bn b;
    public final fc6 c;
    public xm d;
    public StaticLayout e;
    public xm f;
    public StaticLayout g;
    public qfb[] h;
    public final ArrayList i;
    public final Stack j;
    public final wl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public pfb o;
    public pfb p;
    public boolean q;
    public final gn r;
    public final qg6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ tfb v;

    public sfb(tfb tfbVar) {
        this.v = tfbVar;
        this.c = new fc6(tfbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new gn(tfbVar.L, 0L, 400L, t63.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new wl0(tfbVar, arrayList, new hoa(this, (byte) 20));
        qg6 qg6Var = new qg6();
        this.s = qg6Var;
        qg6Var.l(this.t);
        qg6Var.j(4.0f);
        qg6Var.g(nwb.r1(0.3f, -1), nwb.r1(0.1f, -1), nwb.r1(0.2f, -1), nwb.r1(0.7f, -1));
        qg6Var.setCallback(tfbVar);
    }

    public final int a(int i) {
        int i2;
        pfb pfbVar = this.o;
        int i3 = 0;
        if (pfbVar != null) {
            i2 = bm.M(8.0f) + pfbVar.b();
        } else {
            i2 = 0;
        }
        pfb pfbVar2 = this.p;
        if (pfbVar2 != null) {
            i3 = bm.M(8.0f) + pfbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        tfb tfbVar = this.v;
        if (staticLayout == null) {
            return i - ((tfbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!tfbVar.b) {
            return i - ((tfbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * tfbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        tfb tfbVar = this.v;
        ufb ufbVar = tfbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float U1 = bm.U1(f, 0.7f * f, d);
            if (U1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ufbVar.getWidth(), ufbVar.getHeight(), (int) (U1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d > 0.0f || this.q) {
                qg6 qg6Var = this.s;
                qg6Var.setAlpha((int) (d * 255.0f * U1));
                qg6Var.draw(canvas2);
                tfbVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        tfb tfbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = tfbVar.a;
        ufb ufbVar = tfbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(tfbVar.G, tfbVar.H);
            pfb pfbVar = this.o;
            int width = tfbVar.getWidth();
            int i3 = tfbVar.G;
            pfbVar.a(canvas, (width - i3) - i3);
            int M = bm.M(8.0f) + this.o.b();
            canvas.restore();
            i = M;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(tfbVar.G, tfbVar.H + i);
        if (this.c.g(canvas)) {
            tfbVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (ufbVar.W.w()) {
                canvas.save();
                canvas.translate(tfbVar.G, tfbVar.H + i);
                ufbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(tfbVar.G, tfbVar.H + i);
                d(this.g, canvas, arrayList3);
                xm update = bn.update(0, tfbVar, this.f, this.g);
                this.f = update;
                bn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, tfbVar.G, tfbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    qfb[] qfbVarArr = this.h;
                    if (i4 >= qfbVarArr.length) {
                        break;
                    }
                    qfb qfbVar = qfbVarArr[i4];
                    if (qfbVar != null) {
                        canvas.save();
                        float f3 = qfbVar.c;
                        float f4 = qfbVar.e;
                        float f5 = tfbVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float U1 = bm.U1(f3, f4, f5);
                            float U12 = bm.U1(qfbVar.d, qfbVar.f, t63.g.getInterpolation(tfbVar.x));
                            canvas.translate(tfbVar.G + U1, tfbVar.H + i + U12);
                            if (z) {
                                f(qfbVar.b, tfbVar.G + U1, tfbVar.H + i + U12);
                            }
                            qfbVar.b.draw(canvas);
                            xm update2 = bn.update(0, tfbVar, qfbVar.a, qfbVar.b);
                            qfbVar.a = update2;
                            bn.drawAnimatedEmojis(canvas, qfbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(tfbVar.G + f4, tfbVar.H + i + qfbVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, qfbVar.b.getWidth(), qfbVar.b.getHeight(), (int) (tfbVar.x * 255.0f), 31);
                            d(qfbVar.b, canvas, arrayList);
                            if (z) {
                                f(qfbVar.b, tfbVar.G + qfbVar.e, tfbVar.H + i + qfbVar.f);
                            }
                            qfbVar.b.draw(canvas);
                            xm update3 = bn.update(0, tfbVar, qfbVar.a, qfbVar.b);
                            qfbVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            bn.drawAnimatedEmojis(canvas, qfbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, tfbVar.x, porterDuffColorFilter);
                            canvas.restore();
                        }
                        canvas.restore();
                        i4 = i2 + 1;
                        arrayList = arrayList2;
                        f2 = 0.0f;
                    }
                    arrayList2 = arrayList;
                    i2 = i4;
                    i4 = i2 + 1;
                    arrayList = arrayList2;
                    f2 = 0.0f;
                }
            }
        } else if (this.e != null) {
            canvas.save();
            canvas.translate(tfbVar.G, tfbVar.H + i);
            if (ufbVar.W.w()) {
                ufbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            xm update4 = bn.update(0, tfbVar, this.d, this.e);
            this.d = update4;
            bn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, tfbVar.G, tfbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(tfbVar.G, (bm.X1(tfbVar.x, this.m, this.l) + tfbVar.H) - this.p.b());
            pfb pfbVar2 = this.p;
            int width2 = tfbVar.getWidth();
            int i5 = tfbVar.G;
            pfbVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            wxa.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        tfb tfbVar = this.v;
        ufb ufbVar = tfbVar.L;
        TextPaint textPaint = tfbVar.d;
        sfb[] sfbVarArr = tfbVar.r;
        TextPaint textPaint2 = tfbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            pfb pfbVar = this.o;
            if (pfbVar != null) {
                i3 = bm.M(4.0f) + pfbVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            pfb pfbVar2 = this.p;
            if (pfbVar2 != null) {
                i3 = op9.w(4.0f, pfbVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == sfbVarArr[0]) {
                tfbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = tfb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        pfb pfbVar3 = this.o;
        int M = pfbVar3 != null ? bm.M(8.0f) + pfbVar3.b() : 0;
        pfb pfbVar4 = this.p;
        if (pfbVar4 != null) {
            this.l = op9.w(8.0f, pfbVar4.b(), this.l);
        }
        this.l += M;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        tfbVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    tfbVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (tfbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == sfbVarArr[0]) {
                String M0 = kh6.M0(2131745003, null);
                tfbVar.w = tfb.a(i, textPaint, M0);
                tfbVar.h = ((tfbVar.H + M) + topPadding) - bm.O(0.3f);
                tfbVar.n = (tfbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            pfb pfbVar5 = this.o;
            int M2 = topPadding2 + (pfbVar5 != null ? bm.M(8.0f) + pfbVar5.b() : 0);
            pfb pfbVar6 = this.p;
            this.m = M2 + (pfbVar6 != null ? bm.M(8.0f) + pfbVar6.b() : 0);
            this.g = tfb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            wxa.c(ufbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    qfb[] qfbVarArr = this.h;
                    if (i4 >= qfbVarArr.length) {
                        break;
                    }
                    qfb qfbVar = qfbVarArr[i4];
                    if (qfbVar != null) {
                        bn.release(ufbVar, qfbVar.a);
                    }
                    i4++;
                }
            }
            this.h = new qfb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = tfb.a(i, textPaint2, subSequence);
                        qfb qfbVar2 = new qfb();
                        this.h[i5 - 3] = qfbVar2;
                        qfbVar2.b = a2;
                        qfbVar2.e = this.e.getLineLeft(i5);
                        qfbVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < tfbVar.n - bm.M(16.0f)) {
                            qfbVar2.d = topPadding;
                            qfbVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            qfbVar2.d = qfbVar2.f;
                            qfbVar2.c = qfbVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == sfbVarArr[0]) {
                tfbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            wxa.c(tfbVar, this.e, stack, arrayList);
        }
        int i6 = tfbVar.G;
        int i7 = tfbVar.H;
        wl0 wl0Var = this.k;
        wl0Var.b = i6;
        wl0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            tfb tfbVar = this.v;
            float f4 = lineLeft - (tfbVar.G / 3.0f);
            float lineRight = (tfbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (tfbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (tfbVar.H / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, pfb pfbVar, pfb pfbVar2) {
        this.n = charSequence;
        this.o = pfbVar;
        this.p = pfbVar2;
        byte b = 0;
        tfb tfbVar = this.v;
        if (pfbVar != null) {
            rfb rfbVar = new rfb(this, b);
            pfbVar.r = tfbVar;
            pfbVar.s = rfbVar;
            new dj9(tfbVar);
            pfbVar.j.setCallback(tfbVar);
            pfbVar.h.a = tfbVar;
            pfbVar.i.a = tfbVar;
            pfbVar.c();
        }
        pfb pfbVar3 = this.p;
        if (pfbVar3 != null) {
            rfb rfbVar2 = new rfb(this, (byte) 1);
            pfbVar3.r = tfbVar;
            pfbVar3.s = rfbVar2;
            new dj9(tfbVar);
            pfbVar3.j.setCallback(tfbVar);
            pfbVar3.h.a = tfbVar;
            pfbVar3.i.a = tfbVar;
            pfbVar3.c();
        }
        tfbVar.s = 0;
        tfbVar.requestLayout();
    }
}

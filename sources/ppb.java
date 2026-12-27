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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ppb {
    public oj6 a;
    public ao b;
    public final kj6 c;
    public wn d;
    public StaticLayout e;
    public wn f;
    public StaticLayout g;
    public npb[] h;
    public final ArrayList i;
    public final Stack j;
    public final kn0 k;
    public int l;
    public int m;
    public CharSequence n;
    public mpb o;
    public mpb p;
    public boolean q;
    public final go r;
    public final un6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ qpb v;

    public ppb(qpb qpbVar) {
        this.v = qpbVar;
        this.c = new kj6(qpbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new go(qpbVar.O, 0L, 400L, c93.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new kn0(qpbVar, arrayList, new vja(this, (byte) 25));
        un6 un6Var = new un6();
        this.s = un6Var;
        un6Var.m(this.t);
        un6Var.k(4.0f);
        un6Var.h(fqd.q1(0.3f, -1), fqd.q1(0.1f, -1), fqd.q1(0.2f, -1), fqd.q1(0.7f, -1));
        un6Var.setCallback(qpbVar);
    }

    public final int a(int i) {
        int i2;
        mpb mpbVar = this.o;
        int i3 = 0;
        if (mpbVar != null) {
            i2 = an.M(8.0f) + mpbVar.b();
        } else {
            i2 = 0;
        }
        mpb mpbVar2 = this.p;
        if (mpbVar2 != null) {
            i3 = an.M(8.0f) + mpbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        qpb qpbVar = this.v;
        if (staticLayout == null) {
            return i - ((qpbVar.K << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!qpbVar.b) {
            return i - ((qpbVar.K << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * qpbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        qpb qpbVar = this.v;
        rpb rpbVar = qpbVar.O;
        float e = this.r.e(this.q);
        if (f > 0.0f) {
            float V1 = an.V1(f, 0.7f * f, e);
            if (V1 >= 1.0f) {
                c(canvas, e);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, rpbVar.getWidth(), rpbVar.getHeight(), (int) (V1 * 255.0f), 31);
                c(canvas2, e);
                canvas2.restore();
            }
            if (e > 0.0f || this.q) {
                un6 un6Var = this.s;
                un6Var.setAlpha((int) (e * 255.0f * V1));
                un6Var.draw(canvas2);
                qpbVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        qpb qpbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = qpbVar.a;
        rpb rpbVar = qpbVar.O;
        if (this.o != null) {
            canvas.save();
            canvas.translate(qpbVar.J, qpbVar.K);
            mpb mpbVar = this.o;
            int width = qpbVar.getWidth();
            int i3 = qpbVar.J;
            mpbVar.a(canvas, (width - i3) - i3);
            int M = an.M(8.0f) + this.o.b();
            canvas.restore();
            i = M;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(qpbVar.J, qpbVar.K + i);
        if (this.c.g(canvas)) {
            qpbVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (rpbVar.c0.w()) {
                canvas.save();
                canvas.translate(qpbVar.J, qpbVar.K + i);
                rpbVar.c0.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(qpbVar.J, qpbVar.K + i);
                d(this.g, canvas, arrayList3);
                wn update = ao.update(0, qpbVar, this.f, this.g);
                this.f = update;
                ao.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, qpbVar.J, qpbVar.K + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    npb[] npbVarArr = this.h;
                    if (i4 >= npbVarArr.length) {
                        break;
                    }
                    npb npbVar = npbVarArr[i4];
                    if (npbVar != null) {
                        canvas.save();
                        float f3 = npbVar.c;
                        float f4 = npbVar.e;
                        float f5 = qpbVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float V1 = an.V1(f3, f4, f5);
                            float V12 = an.V1(npbVar.d, npbVar.f, c93.g.getInterpolation(qpbVar.x));
                            canvas.translate(qpbVar.J + V1, qpbVar.K + i + V12);
                            if (z) {
                                f(npbVar.b, qpbVar.J + V1, qpbVar.K + i + V12);
                            }
                            npbVar.b.draw(canvas);
                            wn update2 = ao.update(0, qpbVar, npbVar.a, npbVar.b);
                            npbVar.a = update2;
                            ao.drawAnimatedEmojis(canvas, npbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(qpbVar.J + f4, qpbVar.K + i + npbVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, npbVar.b.getWidth(), npbVar.b.getHeight(), (int) (qpbVar.x * 255.0f), 31);
                            d(npbVar.b, canvas, arrayList);
                            if (z) {
                                f(npbVar.b, qpbVar.J + npbVar.e, qpbVar.K + i + npbVar.f);
                            }
                            npbVar.b.draw(canvas);
                            wn update3 = ao.update(0, qpbVar, npbVar.a, npbVar.b);
                            npbVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            ao.drawAnimatedEmojis(canvas, npbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, qpbVar.x, porterDuffColorFilter);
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
            canvas.translate(qpbVar.J, qpbVar.K + i);
            if (rpbVar.c0.w()) {
                rpbVar.c0.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            wn update4 = ao.update(0, qpbVar, this.d, this.e);
            this.d = update4;
            ao.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, qpbVar.J, qpbVar.K + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(qpbVar.J, (an.Y1(qpbVar.x, this.m, this.l) + qpbVar.K) - this.p.b());
            mpb mpbVar2 = this.p;
            int width2 = qpbVar.getWidth();
            int i5 = qpbVar.J;
            mpbVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            s7b.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        qpb qpbVar = this.v;
        rpb rpbVar = qpbVar.O;
        TextPaint textPaint = qpbVar.d;
        ppb[] ppbVarArr = qpbVar.r;
        TextPaint textPaint2 = qpbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            mpb mpbVar = this.o;
            if (mpbVar != null) {
                i3 = an.M(4.0f) + mpbVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            mpb mpbVar2 = this.p;
            if (mpbVar2 != null) {
                i3 = dd9.v(4.0f, mpbVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == ppbVarArr[0]) {
                qpbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = qpb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        mpb mpbVar3 = this.o;
        int M = mpbVar3 != null ? an.M(8.0f) + mpbVar3.b() : 0;
        mpb mpbVar4 = this.p;
        if (mpbVar4 != null) {
            this.l = dd9.v(8.0f, mpbVar4.b(), this.l);
        }
        this.l += M;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        qpbVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    qpbVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (qpbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == ppbVarArr[0]) {
                String M0 = oo6.M0(2131744895, null);
                qpbVar.w = qpb.a(i, textPaint, M0);
                qpbVar.h = ((qpbVar.K + M) + topPadding) - an.O(0.3f);
                qpbVar.n = (qpbVar.J + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            mpb mpbVar5 = this.o;
            int M2 = topPadding2 + (mpbVar5 != null ? an.M(8.0f) + mpbVar5.b() : 0);
            mpb mpbVar6 = this.p;
            this.m = M2 + (mpbVar6 != null ? an.M(8.0f) + mpbVar6.b() : 0);
            this.g = qpb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            s7b.c(rpbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    npb[] npbVarArr = this.h;
                    if (i4 >= npbVarArr.length) {
                        break;
                    }
                    npb npbVar = npbVarArr[i4];
                    if (npbVar != null) {
                        ao.release(rpbVar, npbVar.a);
                    }
                    i4++;
                }
            }
            this.h = new npb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = qpb.a(i, textPaint2, subSequence);
                        npb npbVar2 = new npb();
                        this.h[i5 - 3] = npbVar2;
                        npbVar2.b = a2;
                        npbVar2.e = this.e.getLineLeft(i5);
                        npbVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < qpbVar.n - an.M(16.0f)) {
                            npbVar2.d = topPadding;
                            npbVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            npbVar2.d = npbVar2.f;
                            npbVar2.c = npbVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == ppbVarArr[0]) {
                qpbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            s7b.c(qpbVar, this.e, stack, arrayList);
        }
        int i6 = qpbVar.J;
        int i7 = qpbVar.K;
        kn0 kn0Var = this.k;
        kn0Var.b = i6;
        kn0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            qpb qpbVar = this.v;
            float f4 = lineLeft - (qpbVar.J / 3.0f);
            float lineRight = (qpbVar.J / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (qpbVar.K / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (qpbVar.K / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, mpb mpbVar, mpb mpbVar2) {
        this.n = charSequence;
        this.o = mpbVar;
        this.p = mpbVar2;
        byte b = 0;
        qpb qpbVar = this.v;
        if (mpbVar != null) {
            opb opbVar = new opb(this, b);
            mpbVar.r = qpbVar;
            mpbVar.s = opbVar;
            new nr9(qpbVar);
            mpbVar.j.setCallback(qpbVar);
            mpbVar.h.a = qpbVar;
            mpbVar.i.a = qpbVar;
            mpbVar.c();
        }
        mpb mpbVar3 = this.p;
        if (mpbVar3 != null) {
            opb opbVar2 = new opb(this, (byte) 1);
            mpbVar3.r = qpbVar;
            mpbVar3.s = opbVar2;
            new nr9(qpbVar);
            mpbVar3.j.setCallback(qpbVar);
            mpbVar3.h.a = qpbVar;
            mpbVar3.i.a = qpbVar;
            mpbVar3.c();
        }
        qpbVar.s = 0;
        qpbVar.requestLayout();
    }
}

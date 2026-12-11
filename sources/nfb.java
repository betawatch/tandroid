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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class nfb {
    public ic6 a;
    public an b;
    public final ec6 c;
    public wm d;
    public StaticLayout e;
    public wm f;
    public StaticLayout g;
    public lfb[] h;
    public final ArrayList i;
    public final Stack j;
    public final xl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public kfb o;
    public kfb p;
    public boolean q;
    public final fn r;
    public final pg6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ ofb v;

    public nfb(ofb ofbVar) {
        this.v = ofbVar;
        this.c = new ec6(ofbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new fn(ofbVar.L, 0L, 400L, r63.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new xl0(ofbVar, arrayList, new una(this, (byte) 21));
        pg6 pg6Var = new pg6();
        this.s = pg6Var;
        pg6Var.l(this.t);
        pg6Var.j(4.0f);
        pg6Var.g(jwb.r1(0.3f, -1), jwb.r1(0.1f, -1), jwb.r1(0.2f, -1), jwb.r1(0.7f, -1));
        pg6Var.setCallback(ofbVar);
    }

    public final int a(int i) {
        int i2;
        kfb kfbVar = this.o;
        int i3 = 0;
        if (kfbVar != null) {
            i2 = am.M(8.0f) + kfbVar.b();
        } else {
            i2 = 0;
        }
        kfb kfbVar2 = this.p;
        if (kfbVar2 != null) {
            i3 = am.M(8.0f) + kfbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        ofb ofbVar = this.v;
        if (staticLayout == null) {
            return i - ((ofbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!ofbVar.b) {
            return i - ((ofbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * ofbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        ofb ofbVar = this.v;
        pfb pfbVar = ofbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float U1 = am.U1(f, 0.7f * f, d);
            if (U1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, pfbVar.getWidth(), pfbVar.getHeight(), (int) (U1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d > 0.0f || this.q) {
                pg6 pg6Var = this.s;
                pg6Var.setAlpha((int) (d * 255.0f * U1));
                pg6Var.draw(canvas2);
                ofbVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ofb ofbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = ofbVar.a;
        pfb pfbVar = ofbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(ofbVar.G, ofbVar.H);
            kfb kfbVar = this.o;
            int width = ofbVar.getWidth();
            int i3 = ofbVar.G;
            kfbVar.a(canvas, (width - i3) - i3);
            int M = am.M(8.0f) + this.o.b();
            canvas.restore();
            i = M;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(ofbVar.G, ofbVar.H + i);
        if (this.c.g(canvas)) {
            ofbVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (pfbVar.W.w()) {
                canvas.save();
                canvas.translate(ofbVar.G, ofbVar.H + i);
                pfbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(ofbVar.G, ofbVar.H + i);
                d(this.g, canvas, arrayList3);
                wm update = an.update(0, ofbVar, this.f, this.g);
                this.f = update;
                an.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, ofbVar.G, ofbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    lfb[] lfbVarArr = this.h;
                    if (i4 >= lfbVarArr.length) {
                        break;
                    }
                    lfb lfbVar = lfbVarArr[i4];
                    if (lfbVar != null) {
                        canvas.save();
                        float f3 = lfbVar.c;
                        float f4 = lfbVar.e;
                        float f5 = ofbVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float U1 = am.U1(f3, f4, f5);
                            float U12 = am.U1(lfbVar.d, lfbVar.f, r63.g.getInterpolation(ofbVar.x));
                            canvas.translate(ofbVar.G + U1, ofbVar.H + i + U12);
                            if (z) {
                                f(lfbVar.b, ofbVar.G + U1, ofbVar.H + i + U12);
                            }
                            lfbVar.b.draw(canvas);
                            wm update2 = an.update(0, ofbVar, lfbVar.a, lfbVar.b);
                            lfbVar.a = update2;
                            an.drawAnimatedEmojis(canvas, lfbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(ofbVar.G + f4, ofbVar.H + i + lfbVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, lfbVar.b.getWidth(), lfbVar.b.getHeight(), (int) (ofbVar.x * 255.0f), 31);
                            d(lfbVar.b, canvas, arrayList);
                            if (z) {
                                f(lfbVar.b, ofbVar.G + lfbVar.e, ofbVar.H + i + lfbVar.f);
                            }
                            lfbVar.b.draw(canvas);
                            wm update3 = an.update(0, ofbVar, lfbVar.a, lfbVar.b);
                            lfbVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            an.drawAnimatedEmojis(canvas, lfbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, ofbVar.x, porterDuffColorFilter);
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
            canvas.translate(ofbVar.G, ofbVar.H + i);
            if (pfbVar.W.w()) {
                pfbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            wm update4 = an.update(0, ofbVar, this.d, this.e);
            this.d = update4;
            an.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, ofbVar.G, ofbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(ofbVar.G, (am.X1(ofbVar.x, this.m, this.l) + ofbVar.H) - this.p.b());
            kfb kfbVar2 = this.p;
            int width2 = ofbVar.getWidth();
            int i5 = ofbVar.G;
            kfbVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            qxa.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        ofb ofbVar = this.v;
        pfb pfbVar = ofbVar.L;
        TextPaint textPaint = ofbVar.d;
        nfb[] nfbVarArr = ofbVar.r;
        TextPaint textPaint2 = ofbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            kfb kfbVar = this.o;
            if (kfbVar != null) {
                i3 = am.M(4.0f) + kfbVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            kfb kfbVar2 = this.p;
            if (kfbVar2 != null) {
                i3 = gp9.w(4.0f, kfbVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == nfbVarArr[0]) {
                ofbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = ofb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        kfb kfbVar3 = this.o;
        int M = kfbVar3 != null ? am.M(8.0f) + kfbVar3.b() : 0;
        kfb kfbVar4 = this.p;
        if (kfbVar4 != null) {
            this.l = gp9.w(8.0f, kfbVar4.b(), this.l);
        }
        this.l += M;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        ofbVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    ofbVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (ofbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == nfbVarArr[0]) {
                String M0 = jh6.M0(2131744989, null);
                ofbVar.w = ofb.a(i, textPaint, M0);
                ofbVar.h = ((ofbVar.H + M) + topPadding) - am.O(0.3f);
                ofbVar.n = (ofbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            kfb kfbVar5 = this.o;
            int M2 = topPadding2 + (kfbVar5 != null ? am.M(8.0f) + kfbVar5.b() : 0);
            kfb kfbVar6 = this.p;
            this.m = M2 + (kfbVar6 != null ? am.M(8.0f) + kfbVar6.b() : 0);
            this.g = ofb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            qxa.c(pfbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    lfb[] lfbVarArr = this.h;
                    if (i4 >= lfbVarArr.length) {
                        break;
                    }
                    lfb lfbVar = lfbVarArr[i4];
                    if (lfbVar != null) {
                        an.release(pfbVar, lfbVar.a);
                    }
                    i4++;
                }
            }
            this.h = new lfb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = ofb.a(i, textPaint2, subSequence);
                        lfb lfbVar2 = new lfb();
                        this.h[i5 - 3] = lfbVar2;
                        lfbVar2.b = a2;
                        lfbVar2.e = this.e.getLineLeft(i5);
                        lfbVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < ofbVar.n - am.M(16.0f)) {
                            lfbVar2.d = topPadding;
                            lfbVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            lfbVar2.d = lfbVar2.f;
                            lfbVar2.c = lfbVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == nfbVarArr[0]) {
                ofbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            qxa.c(ofbVar, this.e, stack, arrayList);
        }
        int i6 = ofbVar.G;
        int i7 = ofbVar.H;
        xl0 xl0Var = this.k;
        xl0Var.b = i6;
        xl0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            ofb ofbVar = this.v;
            float f4 = lineLeft - (ofbVar.G / 3.0f);
            float lineRight = (ofbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (ofbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (ofbVar.H / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, kfb kfbVar, kfb kfbVar2) {
        this.n = charSequence;
        this.o = kfbVar;
        this.p = kfbVar2;
        byte b = 0;
        ofb ofbVar = this.v;
        if (kfbVar != null) {
            mfb mfbVar = new mfb(this, b);
            kfbVar.r = ofbVar;
            kfbVar.s = mfbVar;
            new ui9(ofbVar);
            kfbVar.j.setCallback(ofbVar);
            kfbVar.h.a = ofbVar;
            kfbVar.i.a = ofbVar;
            kfbVar.c();
        }
        kfb kfbVar3 = this.p;
        if (kfbVar3 != null) {
            mfb mfbVar2 = new mfb(this, (byte) 1);
            kfbVar3.r = ofbVar;
            kfbVar3.s = mfbVar2;
            new ui9(ofbVar);
            kfbVar3.j.setCallback(ofbVar);
            kfbVar3.h.a = ofbVar;
            kfbVar3.i.a = ofbVar;
            kfbVar3.c();
        }
        ofbVar.s = 0;
        ofbVar.requestLayout();
    }
}

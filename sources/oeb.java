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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class oeb {
    public za6 a;
    public pm b;
    public final va6 c;
    public lm d;
    public StaticLayout e;
    public lm f;
    public StaticLayout g;
    public meb[] h;
    public final ArrayList i;
    public final Stack j;
    public final ll0 k;
    public int l;
    public int m;
    public CharSequence n;
    public leb o;
    public leb p;
    public boolean q;
    public final um r;
    public final gf6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ peb v;

    public oeb(peb pebVar) {
        this.v = pebVar;
        this.c = new va6(pebVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new um(pebVar.L, 0L, 400L, j63.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new ll0(pebVar, arrayList, new eqa(this, (byte) 19));
        gf6 gf6Var = new gf6();
        this.s = gf6Var;
        gf6Var.l(this.t);
        gf6Var.j(4.0f);
        gf6Var.g(lvb.p1(0.3f, -1), lvb.p1(0.1f, -1), lvb.p1(0.2f, -1), lvb.p1(0.7f, -1));
        gf6Var.setCallback(pebVar);
    }

    public final int a(int i) {
        int i2;
        leb lebVar = this.o;
        int i3 = 0;
        if (lebVar != null) {
            i2 = pl.M(8.0f) + lebVar.b();
        } else {
            i2 = 0;
        }
        leb lebVar2 = this.p;
        if (lebVar2 != null) {
            i3 = pl.M(8.0f) + lebVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        peb pebVar = this.v;
        if (staticLayout == null) {
            return i - ((pebVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!pebVar.b) {
            return i - ((pebVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * pebVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        peb pebVar = this.v;
        qeb qebVar = pebVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float T1 = pl.T1(f, 0.7f * f, d);
            if (T1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, qebVar.getWidth(), qebVar.getHeight(), (int) (T1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d > 0.0f || this.q) {
                gf6 gf6Var = this.s;
                gf6Var.setAlpha((int) (d * 255.0f * T1));
                gf6Var.draw(canvas2);
                pebVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        peb pebVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = pebVar.a;
        qeb qebVar = pebVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(pebVar.G, pebVar.H);
            leb lebVar = this.o;
            int width = pebVar.getWidth();
            int i3 = pebVar.G;
            lebVar.a(canvas, (width - i3) - i3);
            int M = pl.M(8.0f) + this.o.b();
            canvas.restore();
            i = M;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(pebVar.G, pebVar.H + i);
        if (this.c.g(canvas)) {
            pebVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (qebVar.W.w()) {
                canvas.save();
                canvas.translate(pebVar.G, pebVar.H + i);
                qebVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(pebVar.G, pebVar.H + i);
                d(this.g, canvas, arrayList3);
                lm update = pm.update(0, pebVar, this.f, this.g);
                this.f = update;
                pm.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, pebVar.G, pebVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    meb[] mebVarArr = this.h;
                    if (i4 >= mebVarArr.length) {
                        break;
                    }
                    meb mebVar = mebVarArr[i4];
                    if (mebVar != null) {
                        canvas.save();
                        float f3 = mebVar.c;
                        float f4 = mebVar.e;
                        float f5 = pebVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float T1 = pl.T1(f3, f4, f5);
                            float T12 = pl.T1(mebVar.d, mebVar.f, j63.g.getInterpolation(pebVar.x));
                            canvas.translate(pebVar.G + T1, pebVar.H + i + T12);
                            if (z) {
                                f(mebVar.b, pebVar.G + T1, pebVar.H + i + T12);
                            }
                            mebVar.b.draw(canvas);
                            lm update2 = pm.update(0, pebVar, mebVar.a, mebVar.b);
                            mebVar.a = update2;
                            pm.drawAnimatedEmojis(canvas, mebVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(pebVar.G + f4, pebVar.H + i + mebVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, mebVar.b.getWidth(), mebVar.b.getHeight(), (int) (pebVar.x * 255.0f), 31);
                            d(mebVar.b, canvas, arrayList);
                            if (z) {
                                f(mebVar.b, pebVar.G + mebVar.e, pebVar.H + i + mebVar.f);
                            }
                            mebVar.b.draw(canvas);
                            lm update3 = pm.update(0, pebVar, mebVar.a, mebVar.b);
                            mebVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            pm.drawAnimatedEmojis(canvas, mebVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, pebVar.x, porterDuffColorFilter);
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
            canvas.translate(pebVar.G, pebVar.H + i);
            if (qebVar.W.w()) {
                qebVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            lm update4 = pm.update(0, pebVar, this.d, this.e);
            this.d = update4;
            pm.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, pebVar.G, pebVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(pebVar.G, (pl.W1(pebVar.x, this.m, this.l) + pebVar.H) - this.p.b());
            leb lebVar2 = this.p;
            int width2 = pebVar.getWidth();
            int i5 = pebVar.G;
            lebVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            swa.h(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        peb pebVar = this.v;
        qeb qebVar = pebVar.L;
        TextPaint textPaint = pebVar.d;
        oeb[] oebVarArr = pebVar.r;
        TextPaint textPaint2 = pebVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            leb lebVar = this.o;
            if (lebVar != null) {
                i3 = pl.M(4.0f) + lebVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            leb lebVar2 = this.p;
            if (lebVar2 != null) {
                i3 = io9.v(4.0f, lebVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == oebVarArr[0]) {
                pebVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = peb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        leb lebVar3 = this.o;
        int M = lebVar3 != null ? pl.M(8.0f) + lebVar3.b() : 0;
        leb lebVar4 = this.p;
        if (lebVar4 != null) {
            this.l = io9.v(8.0f, lebVar4.b(), this.l);
        }
        this.l += M;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        pebVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    pebVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (pebVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == oebVarArr[0]) {
                String M0 = ag6.M0(2131745011, null);
                pebVar.w = peb.a(i, textPaint, M0);
                pebVar.h = ((pebVar.H + M) + topPadding) - pl.O(0.3f);
                pebVar.n = (pebVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            leb lebVar5 = this.o;
            int M2 = topPadding2 + (lebVar5 != null ? pl.M(8.0f) + lebVar5.b() : 0);
            leb lebVar6 = this.p;
            this.m = M2 + (lebVar6 != null ? pl.M(8.0f) + lebVar6.b() : 0);
            this.g = peb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            swa.c(qebVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    meb[] mebVarArr = this.h;
                    if (i4 >= mebVarArr.length) {
                        break;
                    }
                    meb mebVar = mebVarArr[i4];
                    if (mebVar != null) {
                        pm.release(qebVar, mebVar.a);
                    }
                    i4++;
                }
            }
            this.h = new meb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = peb.a(i, textPaint2, subSequence);
                        meb mebVar2 = new meb();
                        this.h[i5 - 3] = mebVar2;
                        mebVar2.b = a2;
                        mebVar2.e = this.e.getLineLeft(i5);
                        mebVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < pebVar.n - pl.M(16.0f)) {
                            mebVar2.d = topPadding;
                            mebVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            mebVar2.d = mebVar2.f;
                            mebVar2.c = mebVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == oebVarArr[0]) {
                pebVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            swa.c(pebVar, this.e, stack, arrayList);
        }
        int i6 = pebVar.G;
        int i7 = pebVar.H;
        ll0 ll0Var = this.k;
        ll0Var.b = i6;
        ll0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            peb pebVar = this.v;
            float f4 = lineLeft - (pebVar.G / 3.0f);
            float lineRight = (pebVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (pebVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (pebVar.H / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, leb lebVar, leb lebVar2) {
        this.n = charSequence;
        this.o = lebVar;
        this.p = lebVar2;
        byte b = 0;
        peb pebVar = this.v;
        if (lebVar != null) {
            neb nebVar = new neb(this, b);
            lebVar.r = pebVar;
            lebVar.s = nebVar;
            new ph9(pebVar);
            lebVar.j.setCallback(pebVar);
            lebVar.h.a = pebVar;
            lebVar.i.a = pebVar;
            lebVar.c();
        }
        leb lebVar3 = this.p;
        if (lebVar3 != null) {
            neb nebVar2 = new neb(this, (byte) 1);
            lebVar3.r = pebVar;
            lebVar3.s = nebVar2;
            new ph9(pebVar);
            lebVar3.j.setCallback(pebVar);
            lebVar3.h.a = pebVar;
            lebVar3.i.a = pebVar;
            lebVar3.c();
        }
        pebVar.s = 0;
        pebVar.requestLayout();
    }
}

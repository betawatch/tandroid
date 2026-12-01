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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class gcb {
    public u96 a;
    public gm b;
    public final q96 c;
    public cm d;
    public StaticLayout e;
    public cm f;
    public StaticLayout g;
    public ecb[] h;
    public final ArrayList i;
    public final Stack j;
    public final yk0 k;
    public int l;
    public int m;
    public CharSequence n;
    public dcb o;
    public dcb p;
    public boolean q;
    public final lm r;
    public final ae6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ hcb v;

    public gcb(hcb hcbVar) {
        this.v = hcbVar;
        this.c = new q96(hcbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new lm(hcbVar.L, 0L, 400L, q53.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new yk0(hcbVar, arrayList, new ioa(this, (byte) 19));
        ae6 ae6Var = new ae6();
        this.s = ae6Var;
        ae6Var.l(this.t);
        ae6Var.j(4.0f);
        ae6Var.g(etb.p1(0.3f, -1), etb.p1(0.1f, -1), etb.p1(0.2f, -1), etb.p1(0.7f, -1));
        ae6Var.setCallback(hcbVar);
    }

    public final int a(int i) {
        int i2;
        dcb dcbVar = this.o;
        int i3 = 0;
        if (dcbVar != null) {
            i2 = gl.M(8.0f) + dcbVar.b();
        } else {
            i2 = 0;
        }
        dcb dcbVar2 = this.p;
        if (dcbVar2 != null) {
            i3 = gl.M(8.0f) + dcbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        hcb hcbVar = this.v;
        if (staticLayout == null) {
            return i - ((hcbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!hcbVar.b) {
            return i - ((hcbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * hcbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        hcb hcbVar = this.v;
        icb icbVar = hcbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float S1 = gl.S1(f, 0.7f * f, d);
            if (S1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, icbVar.getWidth(), icbVar.getHeight(), (int) (S1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d > 0.0f || this.q) {
                ae6 ae6Var = this.s;
                ae6Var.setAlpha((int) (d * 255.0f * S1));
                ae6Var.draw(canvas2);
                hcbVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        hcb hcbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = hcbVar.a;
        icb icbVar = hcbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(hcbVar.G, hcbVar.H);
            dcb dcbVar = this.o;
            int width = hcbVar.getWidth();
            int i3 = hcbVar.G;
            dcbVar.a(canvas, (width - i3) - i3);
            int M = gl.M(8.0f) + this.o.b();
            canvas.restore();
            i = M;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(hcbVar.G, hcbVar.H + i);
        if (this.c.g(canvas)) {
            hcbVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (icbVar.W.w()) {
                canvas.save();
                canvas.translate(hcbVar.G, hcbVar.H + i);
                icbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(hcbVar.G, hcbVar.H + i);
                d(this.g, canvas, arrayList3);
                cm update = gm.update(0, hcbVar, this.f, this.g);
                this.f = update;
                gm.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, hcbVar.G, hcbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    ecb[] ecbVarArr = this.h;
                    if (i4 >= ecbVarArr.length) {
                        break;
                    }
                    ecb ecbVar = ecbVarArr[i4];
                    if (ecbVar != null) {
                        canvas.save();
                        float f3 = ecbVar.c;
                        float f4 = ecbVar.e;
                        float f5 = hcbVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float S1 = gl.S1(f3, f4, f5);
                            float S12 = gl.S1(ecbVar.d, ecbVar.f, q53.g.getInterpolation(hcbVar.x));
                            canvas.translate(hcbVar.G + S1, hcbVar.H + i + S12);
                            if (z) {
                                f(ecbVar.b, hcbVar.G + S1, hcbVar.H + i + S12);
                            }
                            ecbVar.b.draw(canvas);
                            cm update2 = gm.update(0, hcbVar, ecbVar.a, ecbVar.b);
                            ecbVar.a = update2;
                            gm.drawAnimatedEmojis(canvas, ecbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(hcbVar.G + f4, hcbVar.H + i + ecbVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, ecbVar.b.getWidth(), ecbVar.b.getHeight(), (int) (hcbVar.x * 255.0f), 31);
                            d(ecbVar.b, canvas, arrayList);
                            if (z) {
                                f(ecbVar.b, hcbVar.G + ecbVar.e, hcbVar.H + i + ecbVar.f);
                            }
                            ecbVar.b.draw(canvas);
                            cm update3 = gm.update(0, hcbVar, ecbVar.a, ecbVar.b);
                            ecbVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            gm.drawAnimatedEmojis(canvas, ecbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, hcbVar.x, porterDuffColorFilter);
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
            canvas.translate(hcbVar.G, hcbVar.H + i);
            if (icbVar.W.w()) {
                icbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            cm update4 = gm.update(0, hcbVar, this.d, this.e);
            this.d = update4;
            gm.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, hcbVar.G, hcbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(hcbVar.G, (gl.V1(hcbVar.x, this.m, this.l) + hcbVar.H) - this.p.b());
            dcb dcbVar2 = this.p;
            int width2 = hcbVar.getWidth();
            int i5 = hcbVar.G;
            dcbVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            mua.h(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        hcb hcbVar = this.v;
        icb icbVar = hcbVar.L;
        TextPaint textPaint = hcbVar.d;
        gcb[] gcbVarArr = hcbVar.r;
        TextPaint textPaint2 = hcbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            dcb dcbVar = this.o;
            if (dcbVar != null) {
                i3 = gl.M(4.0f) + dcbVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            dcb dcbVar2 = this.p;
            if (dcbVar2 != null) {
                i3 = nm9.v(4.0f, dcbVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == gcbVarArr[0]) {
                hcbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = hcb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        dcb dcbVar3 = this.o;
        int M = dcbVar3 != null ? gl.M(8.0f) + dcbVar3.b() : 0;
        dcb dcbVar4 = this.p;
        if (dcbVar4 != null) {
            this.l = nm9.v(8.0f, dcbVar4.b(), this.l);
        }
        this.l += M;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        hcbVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    hcbVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (hcbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == gcbVarArr[0]) {
                String M0 = ue6.M0(2131745057, null);
                hcbVar.w = hcb.a(i, textPaint, M0);
                hcbVar.h = ((hcbVar.H + M) + topPadding) - gl.O(0.3f);
                hcbVar.n = (hcbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            dcb dcbVar5 = this.o;
            int M2 = topPadding2 + (dcbVar5 != null ? gl.M(8.0f) + dcbVar5.b() : 0);
            dcb dcbVar6 = this.p;
            this.m = M2 + (dcbVar6 != null ? gl.M(8.0f) + dcbVar6.b() : 0);
            this.g = hcb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            mua.c(icbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    ecb[] ecbVarArr = this.h;
                    if (i4 >= ecbVarArr.length) {
                        break;
                    }
                    ecb ecbVar = ecbVarArr[i4];
                    if (ecbVar != null) {
                        gm.release(icbVar, ecbVar.a);
                    }
                    i4++;
                }
            }
            this.h = new ecb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = hcb.a(i, textPaint2, subSequence);
                        ecb ecbVar2 = new ecb();
                        this.h[i5 - 3] = ecbVar2;
                        ecbVar2.b = a2;
                        ecbVar2.e = this.e.getLineLeft(i5);
                        ecbVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < hcbVar.n - gl.M(16.0f)) {
                            ecbVar2.d = topPadding;
                            ecbVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            ecbVar2.d = ecbVar2.f;
                            ecbVar2.c = ecbVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == gcbVarArr[0]) {
                hcbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            mua.c(hcbVar, this.e, stack, arrayList);
        }
        int i6 = hcbVar.G;
        int i7 = hcbVar.H;
        yk0 yk0Var = this.k;
        yk0Var.b = i6;
        yk0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            hcb hcbVar = this.v;
            float f4 = lineLeft - (hcbVar.G / 3.0f);
            float lineRight = (hcbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (hcbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (hcbVar.H / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, dcb dcbVar, dcb dcbVar2) {
        this.n = charSequence;
        this.o = dcbVar;
        this.p = dcbVar2;
        byte b = 0;
        hcb hcbVar = this.v;
        if (dcbVar != null) {
            fcb fcbVar = new fcb(this, b);
            dcbVar.r = hcbVar;
            dcbVar.s = fcbVar;
            new uf9(hcbVar);
            dcbVar.j.setCallback(hcbVar);
            dcbVar.h.a = hcbVar;
            dcbVar.i.a = hcbVar;
            dcbVar.c();
        }
        dcb dcbVar3 = this.p;
        if (dcbVar3 != null) {
            fcb fcbVar2 = new fcb(this, (byte) 1);
            dcbVar3.r = hcbVar;
            dcbVar3.s = fcbVar2;
            new uf9(hcbVar);
            dcbVar3.j.setCallback(hcbVar);
            dcbVar3.h.a = hcbVar;
            dcbVar3.i.a = hcbVar;
            dcbVar3.c();
        }
        hcbVar.s = 0;
        hcbVar.requestLayout();
    }
}

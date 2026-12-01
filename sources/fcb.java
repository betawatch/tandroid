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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class fcb {
    public u96 a;
    public gm b;
    public final q96 c;
    public cm d;
    public StaticLayout e;
    public cm f;
    public StaticLayout g;
    public dcb[] h;
    public final ArrayList i;
    public final Stack j;
    public final yk0 k;
    public int l;
    public int m;
    public CharSequence n;
    public ccb o;
    public ccb p;
    public boolean q;
    public final lm r;
    public final be6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ gcb v;

    public fcb(gcb gcbVar) {
        this.v = gcbVar;
        this.c = new q96(gcbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new lm(gcbVar.L, 0L, 400L, q53.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new yk0(gcbVar, arrayList, new cla(this, (byte) 20));
        be6 be6Var = new be6();
        this.s = be6Var;
        be6Var.l(this.t);
        be6Var.j(4.0f);
        be6Var.g(ctb.p1(0.3f, -1), ctb.p1(0.1f, -1), ctb.p1(0.2f, -1), ctb.p1(0.7f, -1));
        be6Var.setCallback(gcbVar);
    }

    public final int a(int i) {
        int i2;
        ccb ccbVar = this.o;
        int i3 = 0;
        if (ccbVar != null) {
            i2 = gl.M(8.0f) + ccbVar.b();
        } else {
            i2 = 0;
        }
        ccb ccbVar2 = this.p;
        if (ccbVar2 != null) {
            i3 = gl.M(8.0f) + ccbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        gcb gcbVar = this.v;
        if (staticLayout == null) {
            return i - ((gcbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!gcbVar.b) {
            return i - ((gcbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * gcbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        gcb gcbVar = this.v;
        hcb hcbVar = gcbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float S1 = gl.S1(f, 0.7f * f, d);
            if (S1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, hcbVar.getWidth(), hcbVar.getHeight(), (int) (S1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d > 0.0f || this.q) {
                be6 be6Var = this.s;
                be6Var.setAlpha((int) (d * 255.0f * S1));
                be6Var.draw(canvas2);
                gcbVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        gcb gcbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = gcbVar.a;
        hcb hcbVar = gcbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(gcbVar.G, gcbVar.H);
            ccb ccbVar = this.o;
            int width = gcbVar.getWidth();
            int i3 = gcbVar.G;
            ccbVar.a(canvas, (width - i3) - i3);
            int M = gl.M(8.0f) + this.o.b();
            canvas.restore();
            i = M;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(gcbVar.G, gcbVar.H + i);
        if (this.c.g(canvas)) {
            gcbVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (hcbVar.W.w()) {
                canvas.save();
                canvas.translate(gcbVar.G, gcbVar.H + i);
                hcbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(gcbVar.G, gcbVar.H + i);
                d(this.g, canvas, arrayList3);
                cm update = gm.update(0, gcbVar, this.f, this.g);
                this.f = update;
                gm.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, gcbVar.G, gcbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    dcb[] dcbVarArr = this.h;
                    if (i4 >= dcbVarArr.length) {
                        break;
                    }
                    dcb dcbVar = dcbVarArr[i4];
                    if (dcbVar != null) {
                        canvas.save();
                        float f3 = dcbVar.c;
                        float f4 = dcbVar.e;
                        float f5 = gcbVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float S1 = gl.S1(f3, f4, f5);
                            float S12 = gl.S1(dcbVar.d, dcbVar.f, q53.g.getInterpolation(gcbVar.x));
                            canvas.translate(gcbVar.G + S1, gcbVar.H + i + S12);
                            if (z) {
                                f(dcbVar.b, gcbVar.G + S1, gcbVar.H + i + S12);
                            }
                            dcbVar.b.draw(canvas);
                            cm update2 = gm.update(0, gcbVar, dcbVar.a, dcbVar.b);
                            dcbVar.a = update2;
                            gm.drawAnimatedEmojis(canvas, dcbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(gcbVar.G + f4, gcbVar.H + i + dcbVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, dcbVar.b.getWidth(), dcbVar.b.getHeight(), (int) (gcbVar.x * 255.0f), 31);
                            d(dcbVar.b, canvas, arrayList);
                            if (z) {
                                f(dcbVar.b, gcbVar.G + dcbVar.e, gcbVar.H + i + dcbVar.f);
                            }
                            dcbVar.b.draw(canvas);
                            cm update3 = gm.update(0, gcbVar, dcbVar.a, dcbVar.b);
                            dcbVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            gm.drawAnimatedEmojis(canvas, dcbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, gcbVar.x, porterDuffColorFilter);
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
            canvas.translate(gcbVar.G, gcbVar.H + i);
            if (hcbVar.W.w()) {
                hcbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            cm update4 = gm.update(0, gcbVar, this.d, this.e);
            this.d = update4;
            gm.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, gcbVar.G, gcbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(gcbVar.G, (gl.V1(gcbVar.x, this.m, this.l) + gcbVar.H) - this.p.b());
            ccb ccbVar2 = this.p;
            int width2 = gcbVar.getWidth();
            int i5 = gcbVar.G;
            ccbVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            lua.h(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        gcb gcbVar = this.v;
        hcb hcbVar = gcbVar.L;
        TextPaint textPaint = gcbVar.d;
        fcb[] fcbVarArr = gcbVar.r;
        TextPaint textPaint2 = gcbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            ccb ccbVar = this.o;
            if (ccbVar != null) {
                i3 = gl.M(4.0f) + ccbVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            ccb ccbVar2 = this.p;
            if (ccbVar2 != null) {
                i3 = mm9.v(4.0f, ccbVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == fcbVarArr[0]) {
                gcbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = gcb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        ccb ccbVar3 = this.o;
        int M = ccbVar3 != null ? gl.M(8.0f) + ccbVar3.b() : 0;
        ccb ccbVar4 = this.p;
        if (ccbVar4 != null) {
            this.l = mm9.v(8.0f, ccbVar4.b(), this.l);
        }
        this.l += M;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        gcbVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    gcbVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (gcbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == fcbVarArr[0]) {
                String M0 = ve6.M0(2131745059, null);
                gcbVar.w = gcb.a(i, textPaint, M0);
                gcbVar.h = ((gcbVar.H + M) + topPadding) - gl.O(0.3f);
                gcbVar.n = (gcbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            ccb ccbVar5 = this.o;
            int M2 = topPadding2 + (ccbVar5 != null ? gl.M(8.0f) + ccbVar5.b() : 0);
            ccb ccbVar6 = this.p;
            this.m = M2 + (ccbVar6 != null ? gl.M(8.0f) + ccbVar6.b() : 0);
            this.g = gcb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            lua.c(hcbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    dcb[] dcbVarArr = this.h;
                    if (i4 >= dcbVarArr.length) {
                        break;
                    }
                    dcb dcbVar = dcbVarArr[i4];
                    if (dcbVar != null) {
                        gm.release(hcbVar, dcbVar.a);
                    }
                    i4++;
                }
            }
            this.h = new dcb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = gcb.a(i, textPaint2, subSequence);
                        dcb dcbVar2 = new dcb();
                        this.h[i5 - 3] = dcbVar2;
                        dcbVar2.b = a2;
                        dcbVar2.e = this.e.getLineLeft(i5);
                        dcbVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < gcbVar.n - gl.M(16.0f)) {
                            dcbVar2.d = topPadding;
                            dcbVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            dcbVar2.d = dcbVar2.f;
                            dcbVar2.c = dcbVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == fcbVarArr[0]) {
                gcbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            lua.c(gcbVar, this.e, stack, arrayList);
        }
        int i6 = gcbVar.G;
        int i7 = gcbVar.H;
        yk0 yk0Var = this.k;
        yk0Var.b = i6;
        yk0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            gcb gcbVar = this.v;
            float f4 = lineLeft - (gcbVar.G / 3.0f);
            float lineRight = (gcbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (gcbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (gcbVar.H / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, ccb ccbVar, ccb ccbVar2) {
        this.n = charSequence;
        this.o = ccbVar;
        this.p = ccbVar2;
        byte b = 0;
        gcb gcbVar = this.v;
        if (ccbVar != null) {
            ecb ecbVar = new ecb(this, b);
            ccbVar.r = gcbVar;
            ccbVar.s = ecbVar;
            new tf9(gcbVar);
            ccbVar.j.setCallback(gcbVar);
            ccbVar.h.a = gcbVar;
            ccbVar.i.a = gcbVar;
            ccbVar.c();
        }
        ccb ccbVar3 = this.p;
        if (ccbVar3 != null) {
            ecb ecbVar2 = new ecb(this, (byte) 1);
            ccbVar3.r = gcbVar;
            ccbVar3.s = ecbVar2;
            new tf9(gcbVar);
            ccbVar3.j.setCallback(gcbVar);
            ccbVar3.h.a = gcbVar;
            ccbVar3.i.a = gcbVar;
            ccbVar3.c();
        }
        gcbVar.s = 0;
        gcbVar.requestLayout();
    }
}

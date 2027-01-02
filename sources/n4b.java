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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class n4b {
    public y76 a;
    public pn b;
    public final u76 c;
    public ln d;
    public StaticLayout e;
    public ln f;
    public StaticLayout g;
    public l4b[] h;
    public final ArrayList i;
    public final Stack j;
    public final fm0 k;
    public int l;
    public int m;
    public CharSequence n;
    public k4b o;
    public k4b p;
    public boolean q;
    public final un r;
    public final ec6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ o4b v;

    public n4b(o4b o4bVar) {
        this.v = o4bVar;
        this.c = new u76(o4bVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new un(o4bVar.O, 0L, 400L, q33.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new fm0(o4bVar, arrayList, new d4b((Object) this, (byte) 1));
        ec6 ec6Var = new ec6();
        this.s = ec6Var;
        ec6Var.l(this.t);
        ec6Var.j(4.0f);
        ec6Var.g(eve.q1(0.3f, -1), eve.q1(0.1f, -1), eve.q1(0.2f, -1), eve.q1(0.7f, -1));
        ec6Var.setCallback(o4bVar);
    }

    public final int a(int i) {
        int i2;
        k4b k4bVar = this.o;
        int i3 = 0;
        if (k4bVar != null) {
            i2 = pm.M(8.0f) + k4bVar.b();
        } else {
            i2 = 0;
        }
        k4b k4bVar2 = this.p;
        if (k4bVar2 != null) {
            i3 = pm.M(8.0f) + k4bVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        o4b o4bVar = this.v;
        if (staticLayout == null) {
            return i - ((o4bVar.K << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!o4bVar.b) {
            return i - ((o4bVar.K << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * o4bVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        o4b o4bVar = this.v;
        p4b p4bVar = o4bVar.O;
        float e = this.r.e(this.q);
        if (f > 0.0f) {
            float V1 = pm.V1(f, 0.7f * f, e);
            if (V1 >= 1.0f) {
                c(canvas, e);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, p4bVar.getWidth(), p4bVar.getHeight(), (int) (V1 * 255.0f), 31);
                c(canvas2, e);
                canvas2.restore();
            }
            if (e > 0.0f || this.q) {
                ec6 ec6Var = this.s;
                ec6Var.setAlpha((int) (e * 255.0f * V1));
                ec6Var.draw(canvas2);
                o4bVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        o4b o4bVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = o4bVar.a;
        p4b p4bVar = o4bVar.O;
        if (this.o != null) {
            canvas.save();
            canvas.translate(o4bVar.J, o4bVar.K);
            k4b k4bVar = this.o;
            int width = o4bVar.getWidth();
            int i3 = o4bVar.J;
            k4bVar.a(canvas, (width - i3) - i3);
            int M = pm.M(8.0f) + this.o.b();
            canvas.restore();
            i = M;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(o4bVar.J, o4bVar.K + i);
        if (this.c.h(canvas)) {
            o4bVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (p4bVar.c0.w()) {
                canvas.save();
                canvas.translate(o4bVar.J, o4bVar.K + i);
                p4bVar.c0.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(o4bVar.J, o4bVar.K + i);
                d(this.g, canvas, arrayList3);
                ln update = pn.update(0, o4bVar, this.f, this.g);
                this.f = update;
                pn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, o4bVar.J, o4bVar.K + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    l4b[] l4bVarArr = this.h;
                    if (i4 >= l4bVarArr.length) {
                        break;
                    }
                    l4b l4bVar = l4bVarArr[i4];
                    if (l4bVar != null) {
                        canvas.save();
                        float f3 = l4bVar.c;
                        float f4 = l4bVar.e;
                        float f5 = o4bVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float V1 = pm.V1(f3, f4, f5);
                            float V12 = pm.V1(l4bVar.d, l4bVar.f, q33.g.getInterpolation(o4bVar.x));
                            canvas.translate(o4bVar.J + V1, o4bVar.K + i + V12);
                            if (z) {
                                f(l4bVar.b, o4bVar.J + V1, o4bVar.K + i + V12);
                            }
                            l4bVar.b.draw(canvas);
                            ln update2 = pn.update(0, o4bVar, l4bVar.a, l4bVar.b);
                            l4bVar.a = update2;
                            pn.drawAnimatedEmojis(canvas, l4bVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(o4bVar.J + f4, o4bVar.K + i + l4bVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, l4bVar.b.getWidth(), l4bVar.b.getHeight(), (int) (o4bVar.x * 255.0f), 31);
                            d(l4bVar.b, canvas, arrayList);
                            if (z) {
                                f(l4bVar.b, o4bVar.J + l4bVar.e, o4bVar.K + i + l4bVar.f);
                            }
                            l4bVar.b.draw(canvas);
                            ln update3 = pn.update(0, o4bVar, l4bVar.a, l4bVar.b);
                            l4bVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            pn.drawAnimatedEmojis(canvas, l4bVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, o4bVar.x, porterDuffColorFilter);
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
            canvas.translate(o4bVar.J, o4bVar.K + i);
            if (p4bVar.c0.w()) {
                p4bVar.c0.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            ln update4 = pn.update(0, o4bVar, this.d, this.e);
            this.d = update4;
            pn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, o4bVar.J, o4bVar.K + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(o4bVar.J, (pm.Y1(o4bVar.x, this.m, this.l) + o4bVar.K) - this.p.b());
            k4b k4bVar2 = this.p;
            int width2 = o4bVar.getWidth();
            int i5 = o4bVar.J;
            k4bVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            wna.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        o4b o4bVar = this.v;
        p4b p4bVar = o4bVar.O;
        TextPaint textPaint = o4bVar.d;
        n4b[] n4bVarArr = o4bVar.r;
        TextPaint textPaint2 = o4bVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            k4b k4bVar = this.o;
            if (k4bVar != null) {
                i3 = pm.M(4.0f) + k4bVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            k4b k4bVar2 = this.p;
            if (k4bVar2 != null) {
                i3 = s98.u(4.0f, k4bVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == n4bVarArr[0]) {
                o4bVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = o4b.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        k4b k4bVar3 = this.o;
        int M = k4bVar3 != null ? pm.M(8.0f) + k4bVar3.b() : 0;
        k4b k4bVar4 = this.p;
        if (k4bVar4 != null) {
            this.l = s98.u(8.0f, k4bVar4.b(), this.l);
        }
        this.l += M;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        o4bVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    o4bVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (o4bVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == n4bVarArr[0]) {
                String M0 = md6.M0(2131744862, null);
                o4bVar.w = o4b.a(i, textPaint, M0);
                o4bVar.h = ((o4bVar.K + M) + topPadding) - pm.O(0.3f);
                o4bVar.n = (o4bVar.J + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            k4b k4bVar5 = this.o;
            int M2 = topPadding2 + (k4bVar5 != null ? pm.M(8.0f) + k4bVar5.b() : 0);
            k4b k4bVar6 = this.p;
            this.m = M2 + (k4bVar6 != null ? pm.M(8.0f) + k4bVar6.b() : 0);
            this.g = o4b.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            wna.c(p4bVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    l4b[] l4bVarArr = this.h;
                    if (i4 >= l4bVarArr.length) {
                        break;
                    }
                    l4b l4bVar = l4bVarArr[i4];
                    if (l4bVar != null) {
                        pn.release(p4bVar, l4bVar.a);
                    }
                    i4++;
                }
            }
            this.h = new l4b[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = o4b.a(i, textPaint2, subSequence);
                        l4b l4bVar2 = new l4b();
                        this.h[i5 - 3] = l4bVar2;
                        l4bVar2.b = a2;
                        l4bVar2.e = this.e.getLineLeft(i5);
                        l4bVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < o4bVar.n - pm.M(16.0f)) {
                            l4bVar2.d = topPadding;
                            l4bVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            l4bVar2.d = l4bVar2.f;
                            l4bVar2.c = l4bVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == n4bVarArr[0]) {
                o4bVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            wna.c(o4bVar, this.e, stack, arrayList);
        }
        int i6 = o4bVar.J;
        int i7 = o4bVar.K;
        fm0 fm0Var = this.k;
        fm0Var.b = i6;
        fm0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            o4b o4bVar = this.v;
            float f4 = lineLeft - (o4bVar.J / 3.0f);
            float lineRight = (o4bVar.J / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (o4bVar.K / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (o4bVar.K / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, k4b k4bVar, k4b k4bVar2) {
        this.n = charSequence;
        this.o = k4bVar;
        this.p = k4bVar2;
        byte b = 0;
        o4b o4bVar = this.v;
        if (k4bVar != null) {
            m4b m4bVar = new m4b(this, b);
            k4bVar.r = o4bVar;
            k4bVar.s = m4bVar;
            new wb9(o4bVar);
            k4bVar.j.setCallback(o4bVar);
            k4bVar.h.a = o4bVar;
            k4bVar.i.a = o4bVar;
            k4bVar.c();
        }
        k4b k4bVar3 = this.p;
        if (k4bVar3 != null) {
            m4b m4bVar2 = new m4b(this, (byte) 1);
            k4bVar3.r = o4bVar;
            k4bVar3.s = m4bVar2;
            new wb9(o4bVar);
            k4bVar3.j.setCallback(o4bVar);
            k4bVar3.h.a = o4bVar;
            k4bVar3.i.a = o4bVar;
            k4bVar3.c();
        }
        o4bVar.s = 0;
        o4bVar.requestLayout();
    }
}

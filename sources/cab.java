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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class cab {
    public o86 a;
    public hn b;
    public final k86 c;
    public dn d;
    public StaticLayout e;
    public dn f;
    public StaticLayout g;
    public z9b[] h;
    public final ArrayList i;
    public final Stack j;
    public final nl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public y9b o;
    public y9b p;
    public boolean q;
    public final mn r;
    public final uc6 s;
    private Path t;
    public final AtomicReference u;
    public final /* synthetic */ dab v;

    public cab(dab dabVar) {
        this.v = dabVar;
        this.c = new k86(dabVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new mn(dabVar.L, 0L, 400L, r53.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new nl0(dabVar, arrayList, new eha(this, (byte) 22));
        uc6 uc6Var = new uc6();
        this.s = uc6Var;
        uc6Var.l(this.t);
        uc6Var.j(4.0f);
        uc6Var.g(brb.p1(0.3f, -1), brb.p1(0.1f, -1), brb.p1(0.2f, -1), brb.p1(0.7f, -1));
        uc6Var.setCallback(dabVar);
    }

    public final int a(int i) {
        int i2;
        y9b y9bVar = this.o;
        int i3 = 0;
        if (y9bVar != null) {
            i2 = hm.L(8.0f) + y9bVar.b();
        } else {
            i2 = 0;
        }
        y9b y9bVar2 = this.p;
        if (y9bVar2 != null) {
            i3 = hm.L(8.0f) + y9bVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        dab dabVar = this.v;
        if (staticLayout == null) {
            return i - ((dabVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!dabVar.b) {
            return i - ((dabVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * dabVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        dab dabVar = this.v;
        eab eabVar = dabVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float R1 = hm.R1(f, 0.7f * f, d);
            if (R1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, eabVar.getWidth(), eabVar.getHeight(), (int) (R1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d > 0.0f || this.q) {
                uc6 uc6Var = this.s;
                uc6Var.setAlpha((int) (d * 255.0f * R1));
                uc6Var.draw(canvas2);
                dabVar.invalidate();
            }
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        dab dabVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = dabVar.a;
        eab eabVar = dabVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(dabVar.G, dabVar.H);
            y9b y9bVar = this.o;
            int width = dabVar.getWidth();
            int i3 = dabVar.G;
            y9bVar.a(canvas, (width - i3) - i3);
            int L = hm.L(8.0f) + this.o.b();
            canvas.restore();
            i = L;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(dabVar.G, dabVar.H + i);
        if (this.c.g(canvas)) {
            dabVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        boolean z = f > 0.0f;
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (eabVar.W.w()) {
                canvas.save();
                canvas.translate(dabVar.G, dabVar.H + i);
                eabVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(dabVar.G, dabVar.H + i);
                d(this.g, canvas, arrayList3);
                dn update = hn.update(0, dabVar, this.f, this.g);
                this.f = update;
                hn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, dabVar.G, dabVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    z9b[] z9bVarArr = this.h;
                    if (i4 >= z9bVarArr.length) {
                        break;
                    }
                    z9b z9bVar = z9bVarArr[i4];
                    if (z9bVar != null) {
                        canvas.save();
                        float f3 = z9bVar.c;
                        float f4 = z9bVar.e;
                        float f5 = dabVar.x;
                        if (f3 != f4) {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float R1 = hm.R1(f3, f4, f5);
                            float R12 = hm.R1(z9bVar.d, z9bVar.f, r53.g.getInterpolation(dabVar.x));
                            canvas.translate(dabVar.G + R1, dabVar.H + i + R12);
                            if (z) {
                                f(z9bVar.b, dabVar.G + R1, dabVar.H + i + R12);
                            }
                            z9bVar.b.draw(canvas);
                            dn update2 = hn.update(0, dabVar, z9bVar.a, z9bVar.b);
                            z9bVar.a = update2;
                            hn.drawAnimatedEmojis(canvas, z9bVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        } else if (f5 != f2) {
                            canvas.translate(dabVar.G + f4, dabVar.H + i + z9bVar.f);
                            canvas.saveLayerAlpha(0.0f, 0.0f, z9bVar.b.getWidth(), z9bVar.b.getHeight(), (int) (dabVar.x * 255.0f), 31);
                            d(z9bVar.b, canvas, arrayList);
                            if (z) {
                                f(z9bVar.b, dabVar.G + z9bVar.e, dabVar.H + i + z9bVar.f);
                            }
                            z9bVar.b.draw(canvas);
                            dn update3 = hn.update(0, dabVar, z9bVar.a, z9bVar.b);
                            z9bVar.a = update3;
                            arrayList2 = arrayList;
                            i2 = i4;
                            hn.drawAnimatedEmojis(canvas, z9bVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, dabVar.x, porterDuffColorFilter);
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
            canvas.translate(dabVar.G, dabVar.H + i);
            if (eabVar.W.w()) {
                eabVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            dn update4 = hn.update(0, dabVar, this.d, this.e);
            this.d = update4;
            hn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, dabVar.G, dabVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(dabVar.G, (hm.U1(dabVar.x, this.m, this.l) + dabVar.H) - this.p.b());
            y9b y9bVar2 = this.p;
            int width2 = dabVar.getWidth();
            int i5 = dabVar.G;
            y9bVar2.a(canvas, (width2 - i5) - i5);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            staticLayout.draw(canvas);
        } else {
            isa.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        }
    }

    public final void e(int i) {
        int i2;
        int i3;
        dab dabVar = this.v;
        eab eabVar = dabVar.L;
        TextPaint textPaint = dabVar.d;
        cab[] cabVarArr = dabVar.r;
        TextPaint textPaint2 = dabVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            y9b y9bVar = this.o;
            if (y9bVar != null) {
                i3 = hm.L(4.0f) + y9bVar.b();
                this.l = i3;
            } else {
                i3 = 0;
            }
            y9b y9bVar2 = this.p;
            if (y9bVar2 != null) {
                i3 = mk9.w(4.0f, y9bVar2.b(), i3);
                this.l = i3;
            }
            this.m = i3;
            if (this == cabVarArr[0]) {
                dabVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = dab.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        y9b y9bVar3 = this.o;
        int L = y9bVar3 != null ? hm.L(8.0f) + y9bVar3.b() : 0;
        y9b y9bVar4 = this.p;
        if (y9bVar4 != null) {
            this.l = mk9.w(8.0f, y9bVar4.b(), this.l);
        }
        this.l += L;
        float measureText = textPaint2.measureText(" ");
        boolean z = this.e.getLineCount() > 3;
        dabVar.b = z;
        if (z) {
            i2 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    dabVar.b = false;
                }
            }
        } else {
            i2 = 3;
        }
        if (dabVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == cabVarArr[0]) {
                String M0 = nd6.M0(2131745035, null);
                dabVar.w = dab.a(i, textPaint, M0);
                dabVar.h = ((dabVar.H + L) + topPadding) - hm.N(0.3f);
                dabVar.n = (dabVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            y9b y9bVar5 = this.o;
            int L2 = topPadding2 + (y9bVar5 != null ? hm.L(8.0f) + y9bVar5.b() : 0);
            y9b y9bVar6 = this.p;
            this.m = L2 + (y9bVar6 != null ? hm.L(8.0f) + y9bVar6.b() : 0);
            this.g = dab.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            isa.c(eabVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    z9b[] z9bVarArr = this.h;
                    if (i4 >= z9bVarArr.length) {
                        break;
                    }
                    z9b z9bVar = z9bVarArr[i4];
                    if (z9bVar != null) {
                        hn.release(eabVar, z9bVar.a);
                    }
                    i4++;
                }
            }
            this.h = new z9b[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i5 = i2; i5 < this.e.getLineCount(); i5++) {
                    int lineStart = this.e.getLineStart(i5);
                    int lineEnd = this.e.getLineEnd(i5);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i5 - 3] = null;
                    } else {
                        StaticLayout a2 = dab.a(i, textPaint2, subSequence);
                        z9b z9bVar2 = new z9b();
                        this.h[i5 - 3] = z9bVar2;
                        z9bVar2.b = a2;
                        z9bVar2.e = this.e.getLineLeft(i5);
                        z9bVar2.f = this.e.getTopPadding() + this.e.getLineTop(i5);
                        if (lineRight < dabVar.n - hm.L(16.0f)) {
                            z9bVar2.d = topPadding;
                            z9bVar2.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            z9bVar2.d = z9bVar2.f;
                            z9bVar2.c = z9bVar2.e;
                        }
                    }
                }
            }
        } else {
            if (this == cabVarArr[0]) {
                dabVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            isa.c(dabVar, this.e, stack, arrayList);
        }
        int i6 = dabVar.G;
        int i7 = dabVar.H;
        nl0 nl0Var = this.k;
        nl0Var.b = i6;
        nl0Var.c = i7;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            dab dabVar = this.v;
            float f4 = lineLeft - (dabVar.G / 3.0f);
            float lineRight = (dabVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f3 = layout.getLineTop(i) - (dabVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            float f5 = i >= layout.getLineCount() + (-1) ? (dabVar.H / 3.0f) + lineBottom : lineBottom;
            this.t.addRect(f + f4, f2 + f3, f + lineRight, f2 + f5, Path.Direction.CW);
            i++;
            f3 = f5;
        }
    }

    public final void g(CharSequence charSequence, y9b y9bVar, y9b y9bVar2) {
        this.n = charSequence;
        this.o = y9bVar;
        this.p = y9bVar2;
        byte b = 0;
        dab dabVar = this.v;
        if (y9bVar != null) {
            aab aabVar = new aab(this, b);
            y9bVar.r = dabVar;
            y9bVar.s = aabVar;
            new td9(dabVar);
            y9bVar.j.setCallback(dabVar);
            y9bVar.h.a = dabVar;
            y9bVar.i.a = dabVar;
            y9bVar.c();
        }
        y9b y9bVar3 = this.p;
        if (y9bVar3 != null) {
            aab aabVar2 = new aab(this, (byte) 1);
            y9bVar3.r = dabVar;
            y9bVar3.s = aabVar2;
            new td9(dabVar);
            y9bVar3.j.setCallback(dabVar);
            y9bVar3.h.a = dabVar;
            y9bVar3.i.a = dabVar;
            y9bVar3.c();
        }
        dabVar.s = 0;
        dabVar.requestLayout();
    }
}

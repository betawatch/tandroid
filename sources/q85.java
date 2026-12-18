// default package

import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class q85 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public cu5 c;
    public FrameLayout d;
    public boolean j;
    public ColorMatrixColorFilter k;
    public boolean l;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public final ArrayList a = new ArrayList();
    public final RenderNode e = bx1.m();
    public final p85 f = new p85(this, 1);
    public final p85 g = new p85(this, 2);
    public final p85 h = new p85(this, 3);
    public final p85 i = new p85(this, 4);
    public byte m = 1;
    public byte n = 1;
    public int o = 1;

    public static int a(int i, int i2) {
        int i3 = i % i2;
        return i3 > i2 / 2 ? i3 - i2 : i3 < (-i2) / 2 ? i3 + i2 : i3;
    }

    public final void b(int i, Canvas canvas, RectF rectF, int i2, float f, float f2) {
        for (int i3 = 0; i3 < this.b; i3++) {
            o85 o85Var = (o85) this.a.get(i3);
            if (RectF.intersects(o85Var.a, rectF)) {
                RectF rectF2 = nk4.e(i) ? o85Var.d : o85Var.c;
                byte b = nk4.e(i) ? o85Var.p : o85Var.o;
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = o85Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(o85Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, int i, Canvas canvas) {
        for (int i2 = 0; i2 < this.b; i2++) {
            o85 o85Var = (o85) this.a.get(i2);
            if (o85Var.a.intersects(f, f2, f3, f4)) {
                RectF rectF = nk4.e(i) ? o85Var.d : o85Var.c;
                byte b = nk4.e(i) ? o85Var.p : o85Var.o;
                RenderNode a = o85Var.a(i);
                canvas.save();
                canvas.clipRect(o85Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final p85 d(int i) {
        int F = wz8.F(i);
        if (F == 0) {
            return this.f;
        }
        if (F == 1) {
            return this.g;
        }
        if (F == 2) {
            return this.h;
        }
        if (F == 3) {
            this.j = true;
            return this.i;
        }
        nn6.k("Unknown source index: ".concat(nk4.A(i)));
        return null;
    }

    public final void e() {
        int i;
        int ceil;
        o85 o85Var;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            ArrayList arrayList = this.a;
            if (i2 >= i3) {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording = this.e.beginRecording();
                for (int i4 = 0; i4 < this.b; i4++) {
                    o85 o85Var2 = (o85) arrayList.get(i4);
                    beginRecording.save();
                    RectF rectF = o85Var2.a;
                    RectF rectF2 = o85Var2.c;
                    beginRecording.clipRect(rectF);
                    beginRecording.translate(rectF2.left, rectF2.top);
                    float f = o85Var2.o;
                    beginRecording.scale(f, f);
                    beginRecording.drawRenderNode(o85Var2.e);
                    beginRecording.restore();
                    beginRecording.drawRect(o85Var2.a, j6c.Bm);
                    beginRecording.drawRect(rectF2, j6c.Am);
                }
                this.e.endRecording();
                return;
            }
            o85 o85Var3 = (o85) arrayList.get(i2);
            cu5 cu5Var = this.c;
            boolean z = this.j;
            int width = this.d.getWidth();
            int height = this.d.getHeight();
            RectF rectF3 = o85Var3.c;
            RectF rectF4 = o85Var3.d;
            float f2 = o85Var3.s;
            byte b = o85Var3.o;
            if (f2 <= 0.0f) {
                i = i2;
                ceil = 0;
            } else {
                i = i2;
                ceil = ((int) Math.ceil(cyb.A(f2, 0.57735f, 0.5f, 3.0f))) * b;
            }
            int ceil2 = (o85Var3.q / 2) + (o85Var3.t <= 0.0f ? 0 : ((int) Math.ceil(cyb.A(r2, 0.57735f, 0.5f, 3.0f))) * o85Var3.p) + ceil + 1;
            RectF rectF5 = o85Var3.r;
            rectF5.set(o85Var3.a);
            float f3 = -ceil2;
            rectF5.inset(f3, f3);
            Rect rect = o85Var3.b;
            int i5 = o85Var3.q;
            if (i5 <= 0) {
                nn6.k("n must be positive");
                return;
            }
            float f4 = i5;
            rect.left = ((int) Math.floor(rectF5.left / f4)) * i5;
            rect.top = ((int) Math.floor(rectF5.top / f4)) * i5;
            rect.right = ((int) Math.ceil(rectF5.right / f4)) * i5;
            rect.bottom = ((int) Math.ceil(rectF5.bottom / f4)) * i5;
            rectF3.set(rect);
            rectF3.offset(o85Var3.u, o85Var3.v);
            rectF4.set(rect);
            rectF4.offset(o85Var3.w, o85Var3.x);
            byte b2 = o85Var3.p;
            float f5 = rectF4.left;
            if (f5 < 0.0f) {
                o85Var = o85Var3;
                rectF4.left = (((float) Math.ceil((-f5) / r13)) * b2) + f5;
            } else {
                o85Var = o85Var3;
            }
            float f6 = rectF4.top;
            if (f6 < 0.0f) {
                rectF4.top = (((float) Math.ceil((-f6) / r11)) * b2) + f6;
            }
            if (width > 0) {
                float f7 = rectF4.right;
                if (f7 > width) {
                    rectF4.right = f7 - (((float) Math.ceil((f7 - r3) / r6)) * b2);
                }
            }
            if (height > 0) {
                float f8 = rectF4.bottom;
                if (f8 > height) {
                    rectF4.bottom = f8 - (((float) Math.ceil((f8 - r3) / r6)) * b2);
                }
            }
            o85Var.k = rect.width() / o85Var.o;
            o85Var.l = rect.height() / o85Var.o;
            o85Var.m = le9.f(rectF4.width(), o85Var.p, 1);
            o85Var.n = le9.f(rectF4.height(), o85Var.p, 1);
            o85Var.e.setPosition(0, 0, o85Var.k, o85Var.l);
            RecordingCanvas beginRecording2 = o85Var.e.beginRecording();
            beginRecording2.save();
            float f9 = 1.0f / o85Var.o;
            beginRecording2.scale(f9, f9, 0.0f, 0.0f);
            beginRecording2.translate(-rectF3.left, -rectF3.top);
            cu5Var.e(beginRecording2, rectF3);
            beginRecording2.restore();
            o85Var.e.endRecording();
            o85Var.f.setPosition(0, 0, o85Var.k, o85Var.l);
            o85Var.f.beginRecording().drawRenderNode(o85Var.e);
            o85Var.f.endRecording();
            o85Var.g.setPosition(0, 0, o85Var.m, o85Var.n);
            RecordingCanvas beginRecording3 = o85Var.g.beginRecording();
            float f10 = rectF3.left - rectF4.left;
            float f11 = o85Var.p;
            beginRecording3.translate(f10 / f11, (rectF3.top - rectF4.top) / f11);
            byte b3 = o85Var.o;
            byte b4 = o85Var.p;
            if (b3 != b4) {
                float f12 = b3 / b4;
                beginRecording3.scale(f12, f12);
            }
            beginRecording3.drawRenderNode(o85Var.f);
            o85Var.g.endRecording();
            if (z) {
                o85Var.h.setPosition(0, 0, o85Var.k, o85Var.l);
                o85Var.h.beginRecording().drawRenderNode(o85Var.e);
                o85Var.h.endRecording();
                o85Var.i.setPosition(0, 0, o85Var.m, o85Var.n);
                RecordingCanvas beginRecording4 = o85Var.i.beginRecording();
                float f13 = rectF3.left - rectF4.left;
                float f14 = o85Var.p;
                beginRecording4.translate(f13 / f14, (rectF3.top - rectF4.top) / f14);
                byte b5 = o85Var.o;
                byte b6 = o85Var.p;
                if (b5 != b6) {
                    float f15 = b5 / b6;
                    beginRecording4.scale(f15, f15);
                }
                beginRecording4.drawRenderNode(o85Var.h);
                o85Var.i.endRecording();
            }
            i2 = i + 1;
        }
    }

    public final void f(boolean z) {
        if (this.l == z) {
            return;
        }
        this.l = z;
        byte b = z ? (byte) 5 : (byte) 1;
        this.m = b;
        byte b2 = z ? (byte) 10 : (byte) 1;
        this.n = b2;
        this.o = Math.max((int) b, (int) b2);
        for (int i = 0; i < this.b; i++) {
            ((o85) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(l95 l95Var) {
        ArrayList arrayList;
        this.b = l95Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            } else {
                arrayList.add(new o85(arrayList.size()));
            }
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            o85 o85Var = (o85) arrayList.get(i2);
            o85Var.a.set(l95Var.c(i2));
            o85Var.b(this.m, this.n, this.o);
            o85Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            o85Var.u = i3;
            o85Var.v = i4;
            o85Var.w = i5;
            o85Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            o85 o85Var = (o85) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            o85Var.u = i2;
            o85Var.v = i3;
            o85Var.w = i4;
            o85Var.x = i5;
        }
    }
}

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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class r55 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public lp5 c;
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
    public final RenderNode e = aw1.q();
    public final q55 f = new q55(this, 1);
    public final q55 g = new q55(this, 2);
    public final q55 h = new q55(this, 3);
    public final q55 i = new q55(this, 4);
    public byte m = 1;
    public byte n = 1;
    public int o = 1;

    public static int a(int i, int i2) {
        int i3 = i % i2;
        return i3 > i2 / 2 ? i3 - i2 : i3 < (-i2) / 2 ? i3 + i2 : i3;
    }

    public final void b(int i, Canvas canvas, RectF rectF, int i2, float f, float f2) {
        for (int i3 = 0; i3 < this.b; i3++) {
            p55 p55Var = (p55) this.a.get(i3);
            if (RectF.intersects(p55Var.a, rectF)) {
                RectF rectF2 = rh4.e(i) ? p55Var.d : p55Var.c;
                byte b = rh4.e(i) ? p55Var.p : p55Var.o;
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = p55Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(p55Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, int i, Canvas canvas) {
        for (int i2 = 0; i2 < this.b; i2++) {
            p55 p55Var = (p55) this.a.get(i2);
            if (p55Var.a.intersects(f, f2, f3, f4)) {
                RectF rectF = rh4.e(i) ? p55Var.d : p55Var.c;
                byte b = rh4.e(i) ? p55Var.p : p55Var.o;
                RenderNode a = p55Var.a(i);
                canvas.save();
                canvas.clipRect(p55Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final q55 d(int i) {
        int F = vs8.F(i);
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
        ji6.l("Unknown source index: ".concat(rh4.A(i)));
        return null;
    }

    public final void e() {
        int i;
        int ceil;
        p55 p55Var;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            ArrayList arrayList = this.a;
            if (i2 >= i3) {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording = this.e.beginRecording();
                for (int i4 = 0; i4 < this.b; i4++) {
                    p55 p55Var2 = (p55) arrayList.get(i4);
                    beginRecording.save();
                    RectF rectF = p55Var2.a;
                    RectF rectF2 = p55Var2.c;
                    beginRecording.clipRect(rectF);
                    beginRecording.translate(rectF2.left, rectF2.top);
                    float f = p55Var2.o;
                    beginRecording.scale(f, f);
                    beginRecording.drawRenderNode(p55Var2.e);
                    beginRecording.restore();
                    beginRecording.drawRect(p55Var2.a, aje.Bm);
                    beginRecording.drawRect(rectF2, aje.Am);
                }
                this.e.endRecording();
                return;
            }
            p55 p55Var3 = (p55) arrayList.get(i2);
            lp5 lp5Var = this.c;
            boolean z = this.j;
            int width = this.d.getWidth();
            int height = this.d.getHeight();
            RectF rectF3 = p55Var3.c;
            RectF rectF4 = p55Var3.d;
            float f2 = p55Var3.s;
            byte b = p55Var3.o;
            if (f2 <= 0.0f) {
                i = i2;
                ceil = 0;
            } else {
                i = i2;
                ceil = ((int) Math.ceil(emb.A(f2, 0.57735f, 0.5f, 3.0f))) * b;
            }
            int ceil2 = (p55Var3.q / 2) + (p55Var3.t <= 0.0f ? 0 : ((int) Math.ceil(emb.A(r2, 0.57735f, 0.5f, 3.0f))) * p55Var3.p) + ceil + 1;
            RectF rectF5 = p55Var3.r;
            rectF5.set(p55Var3.a);
            float f3 = -ceil2;
            rectF5.inset(f3, f3);
            Rect rect = p55Var3.b;
            int i5 = p55Var3.q;
            if (i5 <= 0) {
                ji6.l("n must be positive");
                return;
            }
            float f4 = i5;
            rect.left = ((int) Math.floor(rectF5.left / f4)) * i5;
            rect.top = ((int) Math.floor(rectF5.top / f4)) * i5;
            rect.right = ((int) Math.ceil(rectF5.right / f4)) * i5;
            rect.bottom = ((int) Math.ceil(rectF5.bottom / f4)) * i5;
            rectF3.set(rect);
            rectF3.offset(p55Var3.u, p55Var3.v);
            rectF4.set(rect);
            rectF4.offset(p55Var3.w, p55Var3.x);
            byte b2 = p55Var3.p;
            float f5 = rectF4.left;
            if (f5 < 0.0f) {
                p55Var = p55Var3;
                rectF4.left = (((float) Math.ceil((-f5) / r13)) * b2) + f5;
            } else {
                p55Var = p55Var3;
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
            p55Var.k = rect.width() / p55Var.o;
            p55Var.l = rect.height() / p55Var.o;
            p55Var.m = g59.e(rectF4.width(), p55Var.p, 1);
            p55Var.n = g59.e(rectF4.height(), p55Var.p, 1);
            p55Var.e.setPosition(0, 0, p55Var.k, p55Var.l);
            RecordingCanvas beginRecording2 = p55Var.e.beginRecording();
            beginRecording2.save();
            float f9 = 1.0f / p55Var.o;
            beginRecording2.scale(f9, f9, 0.0f, 0.0f);
            beginRecording2.translate(-rectF3.left, -rectF3.top);
            lp5Var.e(beginRecording2, rectF3);
            beginRecording2.restore();
            p55Var.e.endRecording();
            p55Var.f.setPosition(0, 0, p55Var.k, p55Var.l);
            p55Var.f.beginRecording().drawRenderNode(p55Var.e);
            p55Var.f.endRecording();
            p55Var.g.setPosition(0, 0, p55Var.m, p55Var.n);
            RecordingCanvas beginRecording3 = p55Var.g.beginRecording();
            float f10 = rectF3.left - rectF4.left;
            float f11 = p55Var.p;
            beginRecording3.translate(f10 / f11, (rectF3.top - rectF4.top) / f11);
            byte b3 = p55Var.o;
            byte b4 = p55Var.p;
            if (b3 != b4) {
                float f12 = b3 / b4;
                beginRecording3.scale(f12, f12);
            }
            beginRecording3.drawRenderNode(p55Var.f);
            p55Var.g.endRecording();
            if (z) {
                p55Var.h.setPosition(0, 0, p55Var.k, p55Var.l);
                p55Var.h.beginRecording().drawRenderNode(p55Var.e);
                p55Var.h.endRecording();
                p55Var.i.setPosition(0, 0, p55Var.m, p55Var.n);
                RecordingCanvas beginRecording4 = p55Var.i.beginRecording();
                float f13 = rectF3.left - rectF4.left;
                float f14 = p55Var.p;
                beginRecording4.translate(f13 / f14, (rectF3.top - rectF4.top) / f14);
                byte b5 = p55Var.o;
                byte b6 = p55Var.p;
                if (b5 != b6) {
                    float f15 = b5 / b6;
                    beginRecording4.scale(f15, f15);
                }
                beginRecording4.drawRenderNode(p55Var.h);
                p55Var.i.endRecording();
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
            ((p55) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(m65 m65Var) {
        ArrayList arrayList;
        this.b = m65Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            } else {
                arrayList.add(new p55(arrayList.size()));
            }
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            p55 p55Var = (p55) arrayList.get(i2);
            p55Var.a.set(m65Var.c(i2));
            p55Var.b(this.m, this.n, this.o);
            p55Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            p55Var.u = i3;
            p55Var.v = i4;
            p55Var.w = i5;
            p55Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            p55 p55Var = (p55) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            p55Var.u = i2;
            p55Var.v = i3;
            p55Var.w = i4;
            p55Var.x = i5;
        }
    }
}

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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class gz4 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public xj5 c;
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
    public final RenderNode e = xk1.m();
    public final fz4 f = new fz4(this, 1);
    public final fz4 g = new fz4(this, 2);
    public final fz4 h = new fz4(this, 3);
    public final fz4 i = new fz4(this, 4);
    public byte m = 1;
    public byte n = 1;
    public int o = 1;

    public static int a(int i, int i2) {
        int i3 = i % i2;
        return i3 > i2 / 2 ? i3 - i2 : i3 < (-i2) / 2 ? i3 + i2 : i3;
    }

    public final void b(int i, Canvas canvas, RectF rectF, int i2, float f, float f2) {
        for (int i3 = 0; i3 < this.b; i3++) {
            ez4 ez4Var = (ez4) this.a.get(i3);
            if (RectF.intersects(ez4Var.a, rectF)) {
                RectF rectF2 = me4.c(i) ? ez4Var.d : ez4Var.c;
                byte b = me4.c(i) ? ez4Var.p : ez4Var.o;
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = ez4Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(ez4Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        for (int i2 = 0; i2 < this.b; i2++) {
            ez4 ez4Var = (ez4) this.a.get(i2);
            if (ez4Var.a.intersects(f, f2, f3, f4)) {
                RectF rectF = me4.c(i) ? ez4Var.d : ez4Var.c;
                byte b = me4.c(i) ? ez4Var.p : ez4Var.o;
                RenderNode a = ez4Var.a(i);
                canvas.save();
                canvas.clipRect(ez4Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final fz4 d(int i) {
        int F = km8.F(i);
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
        kr5.i("Unknown source index: ".concat(me4.B(i)));
        return null;
    }

    public final void e() {
        int i;
        int ceil;
        ez4 ez4Var;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            ArrayList arrayList = this.a;
            if (i2 >= i3) {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording = this.e.beginRecording();
                for (int i4 = 0; i4 < this.b; i4++) {
                    ez4 ez4Var2 = (ez4) arrayList.get(i4);
                    beginRecording.save();
                    RectF rectF = ez4Var2.a;
                    RectF rectF2 = ez4Var2.c;
                    beginRecording.clipRect(rectF);
                    beginRecording.translate(rectF2.left, rectF2.top);
                    float f = ez4Var2.o;
                    beginRecording.scale(f, f);
                    beginRecording.drawRenderNode(ez4Var2.e);
                    beginRecording.restore();
                    beginRecording.drawRect(ez4Var2.a, pqb.Jm);
                    beginRecording.drawRect(rectF2, pqb.Im);
                }
                this.e.endRecording();
                return;
            }
            ez4 ez4Var3 = (ez4) arrayList.get(i2);
            xj5 xj5Var = this.c;
            boolean z = this.j;
            int width = this.d.getWidth();
            int height = this.d.getHeight();
            RectF rectF3 = ez4Var3.c;
            RectF rectF4 = ez4Var3.d;
            float f2 = ez4Var3.s;
            byte b = ez4Var3.o;
            if (f2 <= 0.0f) {
                i = i2;
                ceil = 0;
            } else {
                i = i2;
                ceil = ((int) Math.ceil(mqb.z(f2, 0.57735f, 0.5f, 3.0f))) * b;
            }
            int ceil2 = (ez4Var3.q / 2) + (ez4Var3.t <= 0.0f ? 0 : ((int) Math.ceil(mqb.z(r2, 0.57735f, 0.5f, 3.0f))) * ez4Var3.p) + ceil + 1;
            RectF rectF5 = ez4Var3.r;
            rectF5.set(ez4Var3.a);
            float f3 = -ceil2;
            rectF5.inset(f3, f3);
            Rect rect = ez4Var3.b;
            int i5 = ez4Var3.q;
            if (i5 <= 0) {
                kr5.i("n must be positive");
                return;
            }
            float f4 = i5;
            rect.left = ((int) Math.floor(rectF5.left / f4)) * i5;
            rect.top = ((int) Math.floor(rectF5.top / f4)) * i5;
            rect.right = ((int) Math.ceil(rectF5.right / f4)) * i5;
            rect.bottom = ((int) Math.ceil(rectF5.bottom / f4)) * i5;
            rectF3.set(rect);
            rectF3.offset(ez4Var3.u, ez4Var3.v);
            rectF4.set(rect);
            rectF4.offset(ez4Var3.w, ez4Var3.x);
            byte b2 = ez4Var3.p;
            float f5 = rectF4.left;
            if (f5 < 0.0f) {
                ez4Var = ez4Var3;
                rectF4.left = (((float) Math.ceil((-f5) / r13)) * b2) + f5;
            } else {
                ez4Var = ez4Var3;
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
            ez4Var.k = rect.width() / ez4Var.o;
            ez4Var.l = rect.height() / ez4Var.o;
            ez4Var.m = Math.max(1, Math.round(rectF4.width() / ez4Var.p));
            ez4Var.n = Math.max(1, Math.round(rectF4.height() / ez4Var.p));
            ez4Var.e.setPosition(0, 0, ez4Var.k, ez4Var.l);
            RecordingCanvas beginRecording2 = ez4Var.e.beginRecording();
            beginRecording2.save();
            float f9 = 1.0f / ez4Var.o;
            beginRecording2.scale(f9, f9, 0.0f, 0.0f);
            beginRecording2.translate(-rectF3.left, -rectF3.top);
            xj5Var.g(beginRecording2, rectF3);
            beginRecording2.restore();
            ez4Var.e.endRecording();
            ez4Var.f.setPosition(0, 0, ez4Var.k, ez4Var.l);
            ez4Var.f.beginRecording().drawRenderNode(ez4Var.e);
            ez4Var.f.endRecording();
            ez4Var.g.setPosition(0, 0, ez4Var.m, ez4Var.n);
            RecordingCanvas beginRecording3 = ez4Var.g.beginRecording();
            float f10 = rectF3.left - rectF4.left;
            float f11 = ez4Var.p;
            beginRecording3.translate(f10 / f11, (rectF3.top - rectF4.top) / f11);
            byte b3 = ez4Var.o;
            byte b4 = ez4Var.p;
            if (b3 != b4) {
                float f12 = b3 / b4;
                beginRecording3.scale(f12, f12);
            }
            beginRecording3.drawRenderNode(ez4Var.f);
            ez4Var.g.endRecording();
            if (z) {
                ez4Var.h.setPosition(0, 0, ez4Var.k, ez4Var.l);
                ez4Var.h.beginRecording().drawRenderNode(ez4Var.e);
                ez4Var.h.endRecording();
                ez4Var.i.setPosition(0, 0, ez4Var.m, ez4Var.n);
                RecordingCanvas beginRecording4 = ez4Var.i.beginRecording();
                float f13 = rectF3.left - rectF4.left;
                float f14 = ez4Var.p;
                beginRecording4.translate(f13 / f14, (rectF3.top - rectF4.top) / f14);
                byte b5 = ez4Var.o;
                byte b6 = ez4Var.p;
                if (b5 != b6) {
                    float f15 = b5 / b6;
                    beginRecording4.scale(f15, f15);
                }
                beginRecording4.drawRenderNode(ez4Var.h);
                ez4Var.i.endRecording();
            }
            i2 = i + 1;
        }
    }

    public final void f() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            ez4 ez4Var = (ez4) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            ez4Var.u = i2;
            ez4Var.v = i3;
            ez4Var.w = i4;
            ez4Var.x = i5;
        }
    }
}

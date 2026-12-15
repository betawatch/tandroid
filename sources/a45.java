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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class a45 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public hp5 c;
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
    public final RenderNode e = iw1.m();
    public final z35 f = new z35(this, 1);
    public final z35 g = new z35(this, 2);
    public final z35 h = new z35(this, 3);
    public final z35 i = new z35(this, 4);
    public byte m = 1;
    public byte n = 1;
    public int o = 1;

    public static int a(int i, int i2) {
        int i3 = i % i2;
        return i3 > i2 / 2 ? i3 - i2 : i3 < (-i2) / 2 ? i3 + i2 : i3;
    }

    public final void b(int i, Canvas canvas, RectF rectF, int i2, float f, float f2) {
        for (int i3 = 0; i3 < this.b; i3++) {
            y35 y35Var = (y35) this.a.get(i3);
            if (RectF.intersects(y35Var.a, rectF)) {
                RectF rectF2 = io4.c(i) ? y35Var.d : y35Var.c;
                byte b = io4.c(i) ? y35Var.p : y35Var.o;
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = y35Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(y35Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        for (int i2 = 0; i2 < this.b; i2++) {
            y35 y35Var = (y35) this.a.get(i2);
            if (y35Var.a.intersects(f, f2, f3, f4)) {
                RectF rectF = io4.c(i) ? y35Var.d : y35Var.c;
                byte b = io4.c(i) ? y35Var.p : y35Var.o;
                RenderNode a = y35Var.a(i);
                canvas.save();
                canvas.clipRect(y35Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final z35 d(int i) {
        int F = ct8.F(i);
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
        gi6.j("Unknown source index: ".concat(io4.B(i)));
        return null;
    }

    public final void e() {
        int i;
        int ceil;
        y35 y35Var;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            ArrayList arrayList = this.a;
            if (i2 >= i3) {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording = this.e.beginRecording();
                for (int i4 = 0; i4 < this.b; i4++) {
                    y35 y35Var2 = (y35) arrayList.get(i4);
                    beginRecording.save();
                    RectF rectF = y35Var2.a;
                    RectF rectF2 = y35Var2.c;
                    beginRecording.clipRect(rectF);
                    beginRecording.translate(rectF2.left, rectF2.top);
                    float f = y35Var2.o;
                    beginRecording.scale(f, f);
                    beginRecording.drawRenderNode(y35Var2.e);
                    beginRecording.restore();
                    beginRecording.drawRect(y35Var2.a, cyb.Bm);
                    beginRecording.drawRect(rectF2, cyb.Am);
                }
                this.e.endRecording();
                return;
            }
            y35 y35Var3 = (y35) arrayList.get(i2);
            hp5 hp5Var = this.c;
            boolean z = this.j;
            int width = this.d.getWidth();
            int height = this.d.getHeight();
            RectF rectF3 = y35Var3.c;
            RectF rectF4 = y35Var3.d;
            float f2 = y35Var3.s;
            byte b = y35Var3.o;
            if (f2 <= 0.0f) {
                i = i2;
                ceil = 0;
            } else {
                i = i2;
                ceil = ((int) Math.ceil(j4c.f(f2, 0.57735f, 0.5f, 3.0f))) * b;
            }
            int ceil2 = (y35Var3.q / 2) + (y35Var3.t <= 0.0f ? 0 : ((int) Math.ceil(j4c.f(r2, 0.57735f, 0.5f, 3.0f))) * y35Var3.p) + ceil + 1;
            RectF rectF5 = y35Var3.r;
            rectF5.set(y35Var3.a);
            float f3 = -ceil2;
            rectF5.inset(f3, f3);
            Rect rect = y35Var3.b;
            int i5 = y35Var3.q;
            if (i5 <= 0) {
                gi6.j("n must be positive");
                return;
            }
            float f4 = i5;
            rect.left = ((int) Math.floor(rectF5.left / f4)) * i5;
            rect.top = ((int) Math.floor(rectF5.top / f4)) * i5;
            rect.right = ((int) Math.ceil(rectF5.right / f4)) * i5;
            rect.bottom = ((int) Math.ceil(rectF5.bottom / f4)) * i5;
            rectF3.set(rect);
            rectF3.offset(y35Var3.u, y35Var3.v);
            rectF4.set(rect);
            rectF4.offset(y35Var3.w, y35Var3.x);
            byte b2 = y35Var3.p;
            float f5 = rectF4.left;
            if (f5 < 0.0f) {
                y35Var = y35Var3;
                rectF4.left = (((float) Math.ceil((-f5) / r13)) * b2) + f5;
            } else {
                y35Var = y35Var3;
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
            y35Var.k = rect.width() / y35Var.o;
            y35Var.l = rect.height() / y35Var.o;
            y35Var.m = Math.max(1, Math.round(rectF4.width() / y35Var.p));
            y35Var.n = Math.max(1, Math.round(rectF4.height() / y35Var.p));
            y35Var.e.setPosition(0, 0, y35Var.k, y35Var.l);
            RecordingCanvas beginRecording2 = y35Var.e.beginRecording();
            beginRecording2.save();
            float f9 = 1.0f / y35Var.o;
            beginRecording2.scale(f9, f9, 0.0f, 0.0f);
            beginRecording2.translate(-rectF3.left, -rectF3.top);
            hp5Var.e(beginRecording2, rectF3);
            beginRecording2.restore();
            y35Var.e.endRecording();
            y35Var.f.setPosition(0, 0, y35Var.k, y35Var.l);
            y35Var.f.beginRecording().drawRenderNode(y35Var.e);
            y35Var.f.endRecording();
            y35Var.g.setPosition(0, 0, y35Var.m, y35Var.n);
            RecordingCanvas beginRecording3 = y35Var.g.beginRecording();
            float f10 = rectF3.left - rectF4.left;
            float f11 = y35Var.p;
            beginRecording3.translate(f10 / f11, (rectF3.top - rectF4.top) / f11);
            byte b3 = y35Var.o;
            byte b4 = y35Var.p;
            if (b3 != b4) {
                float f12 = b3 / b4;
                beginRecording3.scale(f12, f12);
            }
            beginRecording3.drawRenderNode(y35Var.f);
            y35Var.g.endRecording();
            if (z) {
                y35Var.h.setPosition(0, 0, y35Var.k, y35Var.l);
                y35Var.h.beginRecording().drawRenderNode(y35Var.e);
                y35Var.h.endRecording();
                y35Var.i.setPosition(0, 0, y35Var.m, y35Var.n);
                RecordingCanvas beginRecording4 = y35Var.i.beginRecording();
                float f13 = rectF3.left - rectF4.left;
                float f14 = y35Var.p;
                beginRecording4.translate(f13 / f14, (rectF3.top - rectF4.top) / f14);
                byte b5 = y35Var.o;
                byte b6 = y35Var.p;
                if (b5 != b6) {
                    float f15 = b5 / b6;
                    beginRecording4.scale(f15, f15);
                }
                beginRecording4.drawRenderNode(y35Var.h);
                y35Var.i.endRecording();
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
            ((y35) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(v45 v45Var) {
        ArrayList arrayList;
        this.b = v45Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            } else {
                arrayList.add(new y35(arrayList.size()));
            }
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            y35 y35Var = (y35) arrayList.get(i2);
            y35Var.a.set(v45Var.c(i2));
            y35Var.b(this.m, this.n, this.o);
            y35Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            y35Var.u = i3;
            y35Var.v = i4;
            y35Var.w = i5;
            y35Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            y35 y35Var = (y35) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            y35Var.u = i2;
            y35Var.v = i3;
            y35Var.w = i4;
            y35Var.x = i5;
        }
    }
}

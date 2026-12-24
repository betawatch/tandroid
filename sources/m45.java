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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class m45 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public vp5 c;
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
    public final RenderNode e = bw1.q();
    public final l45 f = new l45(this, 1);
    public final l45 g = new l45(this, 2);
    public final l45 h = new l45(this, 3);
    public final l45 i = new l45(this, 4);
    public byte m = 1;
    public byte n = 1;
    public int o = 1;

    public static int a(int i, int i2) {
        int i3 = i % i2;
        return i3 > i2 / 2 ? i3 - i2 : i3 < (-i2) / 2 ? i3 + i2 : i3;
    }

    public final void b(int i, Canvas canvas, RectF rectF, int i2, float f, float f2) {
        for (int i3 = 0; i3 < this.b; i3++) {
            k45 k45Var = (k45) this.a.get(i3);
            if (RectF.intersects(k45Var.a, rectF)) {
                RectF rectF2 = ho4.c(i) ? k45Var.d : k45Var.c;
                byte b = ho4.c(i) ? k45Var.p : k45Var.o;
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = k45Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(k45Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        for (int i2 = 0; i2 < this.b; i2++) {
            k45 k45Var = (k45) this.a.get(i2);
            if (k45Var.a.intersects(f, f2, f3, f4)) {
                RectF rectF = ho4.c(i) ? k45Var.d : k45Var.c;
                byte b = ho4.c(i) ? k45Var.p : k45Var.o;
                RenderNode a = k45Var.a(i);
                canvas.save();
                canvas.clipRect(k45Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final l45 d(int i) {
        int F = vu8.F(i);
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
        vi6.i("Unknown source index: ".concat(ho4.B(i)));
        return null;
    }

    public final void e() {
        int i;
        int ceil;
        k45 k45Var;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            ArrayList arrayList = this.a;
            if (i2 >= i3) {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording = this.e.beginRecording();
                for (int i4 = 0; i4 < this.b; i4++) {
                    k45 k45Var2 = (k45) arrayList.get(i4);
                    beginRecording.save();
                    RectF rectF = k45Var2.a;
                    RectF rectF2 = k45Var2.c;
                    beginRecording.clipRect(rectF);
                    beginRecording.translate(rectF2.left, rectF2.top);
                    float f = k45Var2.o;
                    beginRecording.scale(f, f);
                    beginRecording.drawRenderNode(k45Var2.e);
                    beginRecording.restore();
                    beginRecording.drawRect(k45Var2.a, p0c.Bm);
                    beginRecording.drawRect(rectF2, p0c.Am);
                }
                this.e.endRecording();
                return;
            }
            k45 k45Var3 = (k45) arrayList.get(i2);
            vp5 vp5Var = this.c;
            boolean z = this.j;
            int width = this.d.getWidth();
            int height = this.d.getHeight();
            RectF rectF3 = k45Var3.c;
            RectF rectF4 = k45Var3.d;
            float f2 = k45Var3.s;
            byte b = k45Var3.o;
            if (f2 <= 0.0f) {
                i = i2;
                ceil = 0;
            } else {
                i = i2;
                ceil = ((int) Math.ceil(m0c.z(f2, 0.57735f, 0.5f, 3.0f))) * b;
            }
            int ceil2 = (k45Var3.q / 2) + (k45Var3.t <= 0.0f ? 0 : ((int) Math.ceil(m0c.z(r2, 0.57735f, 0.5f, 3.0f))) * k45Var3.p) + ceil + 1;
            RectF rectF5 = k45Var3.r;
            rectF5.set(k45Var3.a);
            float f3 = -ceil2;
            rectF5.inset(f3, f3);
            Rect rect = k45Var3.b;
            int i5 = k45Var3.q;
            if (i5 <= 0) {
                vi6.i("n must be positive");
                return;
            }
            float f4 = i5;
            rect.left = ((int) Math.floor(rectF5.left / f4)) * i5;
            rect.top = ((int) Math.floor(rectF5.top / f4)) * i5;
            rect.right = ((int) Math.ceil(rectF5.right / f4)) * i5;
            rect.bottom = ((int) Math.ceil(rectF5.bottom / f4)) * i5;
            rectF3.set(rect);
            rectF3.offset(k45Var3.u, k45Var3.v);
            rectF4.set(rect);
            rectF4.offset(k45Var3.w, k45Var3.x);
            byte b2 = k45Var3.p;
            float f5 = rectF4.left;
            if (f5 < 0.0f) {
                k45Var = k45Var3;
                rectF4.left = (((float) Math.ceil((-f5) / r13)) * b2) + f5;
            } else {
                k45Var = k45Var3;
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
            k45Var.k = rect.width() / k45Var.o;
            k45Var.l = rect.height() / k45Var.o;
            k45Var.m = Math.max(1, Math.round(rectF4.width() / k45Var.p));
            k45Var.n = Math.max(1, Math.round(rectF4.height() / k45Var.p));
            k45Var.e.setPosition(0, 0, k45Var.k, k45Var.l);
            RecordingCanvas beginRecording2 = k45Var.e.beginRecording();
            beginRecording2.save();
            float f9 = 1.0f / k45Var.o;
            beginRecording2.scale(f9, f9, 0.0f, 0.0f);
            beginRecording2.translate(-rectF3.left, -rectF3.top);
            vp5Var.e(beginRecording2, rectF3);
            beginRecording2.restore();
            k45Var.e.endRecording();
            k45Var.f.setPosition(0, 0, k45Var.k, k45Var.l);
            k45Var.f.beginRecording().drawRenderNode(k45Var.e);
            k45Var.f.endRecording();
            k45Var.g.setPosition(0, 0, k45Var.m, k45Var.n);
            RecordingCanvas beginRecording3 = k45Var.g.beginRecording();
            float f10 = rectF3.left - rectF4.left;
            float f11 = k45Var.p;
            beginRecording3.translate(f10 / f11, (rectF3.top - rectF4.top) / f11);
            byte b3 = k45Var.o;
            byte b4 = k45Var.p;
            if (b3 != b4) {
                float f12 = b3 / b4;
                beginRecording3.scale(f12, f12);
            }
            beginRecording3.drawRenderNode(k45Var.f);
            k45Var.g.endRecording();
            if (z) {
                k45Var.h.setPosition(0, 0, k45Var.k, k45Var.l);
                k45Var.h.beginRecording().drawRenderNode(k45Var.e);
                k45Var.h.endRecording();
                k45Var.i.setPosition(0, 0, k45Var.m, k45Var.n);
                RecordingCanvas beginRecording4 = k45Var.i.beginRecording();
                float f13 = rectF3.left - rectF4.left;
                float f14 = k45Var.p;
                beginRecording4.translate(f13 / f14, (rectF3.top - rectF4.top) / f14);
                byte b5 = k45Var.o;
                byte b6 = k45Var.p;
                if (b5 != b6) {
                    float f15 = b5 / b6;
                    beginRecording4.scale(f15, f15);
                }
                beginRecording4.drawRenderNode(k45Var.h);
                k45Var.i.endRecording();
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
            ((k45) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(h55 h55Var) {
        ArrayList arrayList;
        this.b = h55Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            } else {
                arrayList.add(new k45(arrayList.size()));
            }
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            k45 k45Var = (k45) arrayList.get(i2);
            k45Var.a.set(h55Var.c(i2));
            k45Var.b(this.m, this.n, this.o);
            k45Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            k45Var.u = i3;
            k45Var.v = i4;
            k45Var.w = i5;
            k45Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            k45 k45Var = (k45) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            k45Var.u = i2;
            k45Var.v = i3;
            k45Var.w = i4;
            k45Var.x = i5;
        }
    }
}

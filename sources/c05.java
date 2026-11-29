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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class c05 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public sk5 c;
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
    public final RenderNode e = vl1.m();
    public final b05 f = new b05(this, 1);
    public final b05 g = new b05(this, 2);
    public final b05 h = new b05(this, 3);
    public final b05 i = new b05(this, 4);
    public byte m = 1;
    public byte n = 1;
    public int o = 1;

    public static int a(int i, int i2) {
        int i3 = i % i2;
        return i3 > i2 / 2 ? i3 - i2 : i3 < (-i2) / 2 ? i3 + i2 : i3;
    }

    public final void b(int i, Canvas canvas, RectF rectF, int i2, float f, float f2) {
        for (int i3 = 0; i3 < this.b; i3++) {
            a05 a05Var = (a05) this.a.get(i3);
            if (RectF.intersects(a05Var.a, rectF)) {
                RectF rectF2 = te4.c(i) ? a05Var.d : a05Var.c;
                byte b = te4.c(i) ? a05Var.p : a05Var.o;
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = a05Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(a05Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        for (int i2 = 0; i2 < this.b; i2++) {
            a05 a05Var = (a05) this.a.get(i2);
            if (a05Var.a.intersects(f, f2, f3, f4)) {
                RectF rectF = te4.c(i) ? a05Var.d : a05Var.c;
                byte b = te4.c(i) ? a05Var.p : a05Var.o;
                RenderNode a = a05Var.a(i);
                canvas.save();
                canvas.clipRect(a05Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final b05 d(int i) {
        int F = um8.F(i);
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
        no5.i("Unknown source index: ".concat(te4.B(i)));
        return null;
    }

    public final void e() {
        int i;
        int ceil;
        a05 a05Var;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            ArrayList arrayList = this.a;
            if (i2 >= i3) {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording = this.e.beginRecording();
                for (int i4 = 0; i4 < this.b; i4++) {
                    a05 a05Var2 = (a05) arrayList.get(i4);
                    beginRecording.save();
                    RectF rectF = a05Var2.a;
                    RectF rectF2 = a05Var2.c;
                    beginRecording.clipRect(rectF);
                    beginRecording.translate(rectF2.left, rectF2.top);
                    float f = a05Var2.o;
                    beginRecording.scale(f, f);
                    beginRecording.drawRenderNode(a05Var2.e);
                    beginRecording.restore();
                    beginRecording.drawRect(a05Var2.a, brb.Jm);
                    beginRecording.drawRect(rectF2, brb.Im);
                }
                this.e.endRecording();
                return;
            }
            a05 a05Var3 = (a05) arrayList.get(i2);
            sk5 sk5Var = this.c;
            boolean z = this.j;
            int width = this.d.getWidth();
            int height = this.d.getHeight();
            RectF rectF3 = a05Var3.c;
            RectF rectF4 = a05Var3.d;
            float f2 = a05Var3.s;
            byte b = a05Var3.o;
            if (f2 <= 0.0f) {
                i = i2;
                ceil = 0;
            } else {
                i = i2;
                ceil = ((int) Math.ceil(yqb.z(f2, 0.57735f, 0.5f, 3.0f))) * b;
            }
            int ceil2 = (a05Var3.q / 2) + (a05Var3.t <= 0.0f ? 0 : ((int) Math.ceil(yqb.z(r2, 0.57735f, 0.5f, 3.0f))) * a05Var3.p) + ceil + 1;
            RectF rectF5 = a05Var3.r;
            rectF5.set(a05Var3.a);
            float f3 = -ceil2;
            rectF5.inset(f3, f3);
            Rect rect = a05Var3.b;
            int i5 = a05Var3.q;
            if (i5 <= 0) {
                no5.i("n must be positive");
                return;
            }
            float f4 = i5;
            rect.left = ((int) Math.floor(rectF5.left / f4)) * i5;
            rect.top = ((int) Math.floor(rectF5.top / f4)) * i5;
            rect.right = ((int) Math.ceil(rectF5.right / f4)) * i5;
            rect.bottom = ((int) Math.ceil(rectF5.bottom / f4)) * i5;
            rectF3.set(rect);
            rectF3.offset(a05Var3.u, a05Var3.v);
            rectF4.set(rect);
            rectF4.offset(a05Var3.w, a05Var3.x);
            byte b2 = a05Var3.p;
            float f5 = rectF4.left;
            if (f5 < 0.0f) {
                a05Var = a05Var3;
                rectF4.left = (((float) Math.ceil((-f5) / r13)) * b2) + f5;
            } else {
                a05Var = a05Var3;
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
            a05Var.k = rect.width() / a05Var.o;
            a05Var.l = rect.height() / a05Var.o;
            a05Var.m = Math.max(1, Math.round(rectF4.width() / a05Var.p));
            a05Var.n = Math.max(1, Math.round(rectF4.height() / a05Var.p));
            a05Var.e.setPosition(0, 0, a05Var.k, a05Var.l);
            RecordingCanvas beginRecording2 = a05Var.e.beginRecording();
            beginRecording2.save();
            float f9 = 1.0f / a05Var.o;
            beginRecording2.scale(f9, f9, 0.0f, 0.0f);
            beginRecording2.translate(-rectF3.left, -rectF3.top);
            sk5Var.g(beginRecording2, rectF3);
            beginRecording2.restore();
            a05Var.e.endRecording();
            a05Var.f.setPosition(0, 0, a05Var.k, a05Var.l);
            a05Var.f.beginRecording().drawRenderNode(a05Var.e);
            a05Var.f.endRecording();
            a05Var.g.setPosition(0, 0, a05Var.m, a05Var.n);
            RecordingCanvas beginRecording3 = a05Var.g.beginRecording();
            float f10 = rectF3.left - rectF4.left;
            float f11 = a05Var.p;
            beginRecording3.translate(f10 / f11, (rectF3.top - rectF4.top) / f11);
            byte b3 = a05Var.o;
            byte b4 = a05Var.p;
            if (b3 != b4) {
                float f12 = b3 / b4;
                beginRecording3.scale(f12, f12);
            }
            beginRecording3.drawRenderNode(a05Var.f);
            a05Var.g.endRecording();
            if (z) {
                a05Var.h.setPosition(0, 0, a05Var.k, a05Var.l);
                a05Var.h.beginRecording().drawRenderNode(a05Var.e);
                a05Var.h.endRecording();
                a05Var.i.setPosition(0, 0, a05Var.m, a05Var.n);
                RecordingCanvas beginRecording4 = a05Var.i.beginRecording();
                float f13 = rectF3.left - rectF4.left;
                float f14 = a05Var.p;
                beginRecording4.translate(f13 / f14, (rectF3.top - rectF4.top) / f14);
                byte b5 = a05Var.o;
                byte b6 = a05Var.p;
                if (b5 != b6) {
                    float f15 = b5 / b6;
                    beginRecording4.scale(f15, f15);
                }
                beginRecording4.drawRenderNode(a05Var.h);
                a05Var.i.endRecording();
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
            a05 a05Var = (a05) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            a05Var.u = i2;
            a05Var.v = i3;
            a05Var.w = i4;
            a05Var.x = i5;
        }
    }
}

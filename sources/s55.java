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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class s55 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public np5 c;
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
    public final r55 f = new r55(this, 1);
    public final r55 g = new r55(this, 2);
    public final r55 h = new r55(this, 3);
    public final r55 i = new r55(this, 4);
    public byte m = 1;
    public byte n = 1;
    public int o = 1;

    public static int a(int i, int i2) {
        int i3 = i % i2;
        return i3 > i2 / 2 ? i3 - i2 : i3 < (-i2) / 2 ? i3 + i2 : i3;
    }

    public final void b(int i, Canvas canvas, RectF rectF, int i2, float f, float f2) {
        for (int i3 = 0; i3 < this.b; i3++) {
            q55 q55Var = (q55) this.a.get(i3);
            if (RectF.intersects(q55Var.a, rectF)) {
                RectF rectF2 = sh4.e(i) ? q55Var.d : q55Var.c;
                byte b = sh4.e(i) ? q55Var.p : q55Var.o;
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = q55Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(q55Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, int i, Canvas canvas) {
        for (int i2 = 0; i2 < this.b; i2++) {
            q55 q55Var = (q55) this.a.get(i2);
            if (q55Var.a.intersects(f, f2, f3, f4)) {
                RectF rectF = sh4.e(i) ? q55Var.d : q55Var.c;
                byte b = sh4.e(i) ? q55Var.p : q55Var.o;
                RenderNode a = q55Var.a(i);
                canvas.save();
                canvas.clipRect(q55Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final r55 d(int i) {
        int F = nu8.F(i);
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
        ej6.j("Unknown source index: ".concat(sh4.A(i)));
        return null;
    }

    public final void e() {
        int i;
        int ceil;
        q55 q55Var;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            ArrayList arrayList = this.a;
            if (i2 >= i3) {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording = this.e.beginRecording();
                for (int i4 = 0; i4 < this.b; i4++) {
                    q55 q55Var2 = (q55) arrayList.get(i4);
                    beginRecording.save();
                    RectF rectF = q55Var2.a;
                    RectF rectF2 = q55Var2.c;
                    beginRecording.clipRect(rectF);
                    beginRecording.translate(rectF2.left, rectF2.top);
                    float f = q55Var2.o;
                    beginRecording.scale(f, f);
                    beginRecording.drawRenderNode(q55Var2.e);
                    beginRecording.restore();
                    beginRecording.drawRect(q55Var2.a, yle.Bm);
                    beginRecording.drawRect(rectF2, yle.Am);
                }
                this.e.endRecording();
                return;
            }
            q55 q55Var3 = (q55) arrayList.get(i2);
            np5 np5Var = this.c;
            boolean z = this.j;
            int width = this.d.getWidth();
            int height = this.d.getHeight();
            RectF rectF3 = q55Var3.c;
            RectF rectF4 = q55Var3.d;
            float f2 = q55Var3.s;
            byte b = q55Var3.o;
            if (f2 <= 0.0f) {
                i = i2;
                ceil = 0;
            } else {
                i = i2;
                ceil = ((int) Math.ceil(mob.A(f2, 0.57735f, 0.5f, 3.0f))) * b;
            }
            int ceil2 = (q55Var3.q / 2) + (q55Var3.t <= 0.0f ? 0 : ((int) Math.ceil(mob.A(r2, 0.57735f, 0.5f, 3.0f))) * q55Var3.p) + ceil + 1;
            RectF rectF5 = q55Var3.r;
            rectF5.set(q55Var3.a);
            float f3 = -ceil2;
            rectF5.inset(f3, f3);
            Rect rect = q55Var3.b;
            int i5 = q55Var3.q;
            if (i5 <= 0) {
                ej6.j("n must be positive");
                return;
            }
            float f4 = i5;
            rect.left = ((int) Math.floor(rectF5.left / f4)) * i5;
            rect.top = ((int) Math.floor(rectF5.top / f4)) * i5;
            rect.right = ((int) Math.ceil(rectF5.right / f4)) * i5;
            rect.bottom = ((int) Math.ceil(rectF5.bottom / f4)) * i5;
            rectF3.set(rect);
            rectF3.offset(q55Var3.u, q55Var3.v);
            rectF4.set(rect);
            rectF4.offset(q55Var3.w, q55Var3.x);
            byte b2 = q55Var3.p;
            float f5 = rectF4.left;
            if (f5 < 0.0f) {
                q55Var = q55Var3;
                rectF4.left = (((float) Math.ceil((-f5) / r13)) * b2) + f5;
            } else {
                q55Var = q55Var3;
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
            q55Var.k = rect.width() / q55Var.o;
            q55Var.l = rect.height() / q55Var.o;
            q55Var.m = y69.e(rectF4.width(), q55Var.p, 1);
            q55Var.n = y69.e(rectF4.height(), q55Var.p, 1);
            q55Var.e.setPosition(0, 0, q55Var.k, q55Var.l);
            RecordingCanvas beginRecording2 = q55Var.e.beginRecording();
            beginRecording2.save();
            float f9 = 1.0f / q55Var.o;
            beginRecording2.scale(f9, f9, 0.0f, 0.0f);
            beginRecording2.translate(-rectF3.left, -rectF3.top);
            np5Var.e(beginRecording2, rectF3);
            beginRecording2.restore();
            q55Var.e.endRecording();
            q55Var.f.setPosition(0, 0, q55Var.k, q55Var.l);
            q55Var.f.beginRecording().drawRenderNode(q55Var.e);
            q55Var.f.endRecording();
            q55Var.g.setPosition(0, 0, q55Var.m, q55Var.n);
            RecordingCanvas beginRecording3 = q55Var.g.beginRecording();
            float f10 = rectF3.left - rectF4.left;
            float f11 = q55Var.p;
            beginRecording3.translate(f10 / f11, (rectF3.top - rectF4.top) / f11);
            byte b3 = q55Var.o;
            byte b4 = q55Var.p;
            if (b3 != b4) {
                float f12 = b3 / b4;
                beginRecording3.scale(f12, f12);
            }
            beginRecording3.drawRenderNode(q55Var.f);
            q55Var.g.endRecording();
            if (z) {
                q55Var.h.setPosition(0, 0, q55Var.k, q55Var.l);
                q55Var.h.beginRecording().drawRenderNode(q55Var.e);
                q55Var.h.endRecording();
                q55Var.i.setPosition(0, 0, q55Var.m, q55Var.n);
                RecordingCanvas beginRecording4 = q55Var.i.beginRecording();
                float f13 = rectF3.left - rectF4.left;
                float f14 = q55Var.p;
                beginRecording4.translate(f13 / f14, (rectF3.top - rectF4.top) / f14);
                byte b5 = q55Var.o;
                byte b6 = q55Var.p;
                if (b5 != b6) {
                    float f15 = b5 / b6;
                    beginRecording4.scale(f15, f15);
                }
                beginRecording4.drawRenderNode(q55Var.h);
                q55Var.i.endRecording();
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
            ((q55) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(n65 n65Var) {
        ArrayList arrayList;
        this.b = n65Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            } else {
                arrayList.add(new q55(arrayList.size()));
            }
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            q55 q55Var = (q55) arrayList.get(i2);
            q55Var.a.set(n65Var.c(i2));
            q55Var.b(this.m, this.n, this.o);
            q55Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            q55Var.u = i3;
            q55Var.v = i4;
            q55Var.w = i5;
            q55Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            q55 q55Var = (q55) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            q55Var.u = i2;
            q55Var.v = i3;
            q55Var.w = i4;
            q55Var.x = i5;
        }
    }
}

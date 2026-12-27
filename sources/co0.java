// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class co0 extends l1g {
    public final float a = an.O(0.55f);
    public final Outline b = new Outline();
    public final Rect c = new Rect();
    public final RenderNode d;
    public final RenderNode e;
    public final Paint f;
    public wj6 g;
    public boolean h;
    public boolean i;
    public final RectF j;
    public final /* synthetic */ eo0 k;

    public co0(eo0 eo0Var) {
        this.k = eo0Var;
        RenderNode renderNode = new RenderNode("BlurredNode");
        this.d = renderNode;
        this.e = new RenderNode("BlurredFill");
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = true;
        this.i = true;
        this.j = new RectF();
        renderNode.setClipToOutline(true);
        renderNode.setClipToBounds(true);
        paint.setColor(0);
    }

    @Override // l1g
    public final void a() {
        this.d.discardDisplayList();
        this.e.discardDisplayList();
        this.h = true;
    }

    @Override // l1g
    public final void b(Canvas canvas, wa5 wa5Var) {
        eo0 eo0Var = this.k;
        do0 do0Var = eo0Var.V;
        if (!this.d.hasDisplayList() || this.h) {
            e();
        }
        int q1 = ord.q1(this.d.getAlpha() * eo0Var.a0, eo0Var.x);
        int alpha = Color.alpha(q1);
        Paint paint = this.f;
        if (alpha != 0) {
            paint.setShadowLayer(eo0Var.Y, 0.0f, eo0Var.Z, q1);
            do0Var.d(canvas, paint, eo0Var.X);
        }
        int q12 = ord.q1(this.d.getAlpha() * eo0Var.a0, eo0Var.J);
        if (Color.alpha(q12) != 0) {
            paint.setShadowLayer(this.a, 0.0f, 0.0f, q12);
            do0Var.d(canvas, paint, eo0Var.X);
        }
        Rect rect = do0Var.m;
        canvas.save();
        if (do0Var.e()) {
            canvas.clipPath(do0Var.k);
        }
        canvas.translate(rect.left, rect.top);
        canvas.drawRenderNode(this.d);
        canvas.restore();
    }

    public final boolean c() {
        return this.d.hasDisplayList();
    }

    public final void d() {
        do0 do0Var = this.k.V;
        Rect rect = do0Var.m;
        int width = rect.width();
        int height = rect.height();
        Rect rect2 = this.c;
        boolean z = false;
        rect2.set(0, 0, width, height);
        float[] fArr = do0Var.b;
        Outline outline = this.b;
        eo0.l(outline, rect2, fArr);
        outline.setAlpha(1.0f);
        if (rect.isEmpty()) {
            return;
        }
        this.e.setPosition(0, 0, rect.width(), rect.height());
        this.d.setPosition(0, 0, rect.width(), rect.height());
        this.d.setOutline(outline);
        RenderNode renderNode = this.d;
        if (this.i && !do0Var.e()) {
            z = true;
        }
        renderNode.setClipToOutline(z);
        this.h = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        int i;
        eo0 eo0Var;
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        eo0 eo0Var2;
        float f5;
        float f6;
        int i3;
        float f7;
        this.h = false;
        eo0 eo0Var3 = this.k;
        do0 do0Var = eo0Var3.V;
        Rect rect = do0Var.m;
        float f8 = rect.left;
        float f9 = eo0Var3.d;
        float f10 = f8 + f9;
        float f11 = rect.top;
        float f12 = eo0Var3.e;
        float f13 = f11 + f12;
        float f14 = rect.right + f9;
        float f15 = rect.bottom + f12;
        if (this.g != null && Build.VERSION.SDK_INT >= 33) {
            wa5 wa5Var = eo0Var3.r;
            if (wa5Var instanceof fa5) {
                fa5 fa5Var = (fa5) wa5Var;
                if (fa5Var.i()) {
                    i = Math.max(fa5Var.f(), 1);
                    if (i <= 1) {
                        fa5 fa5Var2 = (fa5) eo0Var3.r;
                        float f16 = i;
                        float k = ka5.k(f10, fa5Var2.g(), i) - f16;
                        f2 = ka5.k(f13, fa5Var2.a(), i) - f16;
                        i2 = 1;
                        eo0Var = eo0Var3;
                        this.e.setPosition(0, 0, ((int) Math.ceil((f14 - k) / f16)) + 1, ((int) Math.ceil((f15 - f2) / f16)) + 1);
                        f = k;
                    } else {
                        eo0Var = eo0Var3;
                        i2 = 1;
                        this.e.setPosition(0, 0, rect.width(), rect.height());
                        f = f10;
                        f2 = f13;
                    }
                    this.e.setPivotX(0.0f);
                    this.e.setPivotY(0.0f);
                    float f17 = i;
                    this.e.setScaleX(f17);
                    this.e.setScaleY(f17);
                    float f18 = f - f10;
                    this.e.setTranslationX(f18);
                    float f19 = f2 - f13;
                    this.e.setTranslationY(f19);
                    if (this.g != null || Build.VERSION.SDK_INT < 33) {
                        f3 = f;
                        f4 = f2;
                        eo0Var2 = eo0Var;
                    } else {
                        RectF rectF = do0Var.s;
                        int i4 = do0Var.f;
                        if (i4 <= 0) {
                            i4 = an.M(11.0f);
                        }
                        int max = Math.max(Math.min(i4, (int) (Math.min(rectF.width(), rectF.height()) / 5.0f)), i2);
                        if (do0Var.e()) {
                            float f20 = do0Var.u;
                            f3 = f;
                            f4 = f2;
                            float max2 = Math.max(f20, Math.min(max + f20 + 1.0f, Math.min(do0Var.v, do0Var.w)));
                            wj6 wj6Var = this.g;
                            RectF rectF2 = do0Var.s;
                            int i5 = do0Var.n;
                            if (i5 == 0) {
                                f5 = rectF2.left;
                            } else if (i5 != 1) {
                                f5 = rectF2.right;
                                if (i5 != 2) {
                                    f5 -= do0Var.t;
                                }
                            } else {
                                f5 = rectF2.left + do0Var.t;
                            }
                            float centerX = f5 - rectF.centerX();
                            RectF rectF3 = do0Var.s;
                            int i6 = do0Var.n;
                            if (i6 == 1) {
                                f6 = rectF3.top;
                            } else if (i6 != 2) {
                                f6 = rectF3.bottom;
                                if (i6 != 3) {
                                    f6 -= do0Var.t;
                                }
                            } else {
                                f6 = rectF3.top + do0Var.t;
                            }
                            float centerY = f6 - rectF.centerY();
                            int i7 = do0Var.n;
                            if (i7 == 0) {
                                f7 = -1.0f;
                            } else if (i7 == 2) {
                                f7 = 1.0f;
                            } else {
                                i3 = 1;
                                f7 = 0.0f;
                                float f21 = i7 != i3 ? -1.0f : i7 == 3 ? 1.0f : 0.0f;
                                float f22 = do0Var.p;
                                wj6Var.a(centerX, centerY, f7, f21, f22, Math.min(do0Var.q, f22), do0Var.r, max2);
                            }
                            i3 = 1;
                            if (i7 != i3) {
                            }
                            float f222 = do0Var.p;
                            wj6Var.a(centerX, centerY, f7, f21, f222, Math.min(do0Var.q, f222), do0Var.r, max2);
                        } else {
                            f3 = f;
                            f4 = f2;
                            this.g.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        wj6 wj6Var2 = this.g;
                        float width = rectF.width();
                        float height = rectF.height();
                        float f23 = rectF.left - rect.left;
                        float f24 = rectF.top - rect.top;
                        float[] fArr = do0Var.c;
                        eo0Var2 = eo0Var;
                        int i8 = i;
                        wj6Var2.b(width, height, f23, f24, fArr[0], fArr[2], fArr[4], fArr[6], max, do0Var.g, do0Var.h, eo0Var2.y, f18, f19, i8);
                        i = i8;
                    }
                    RecordingCanvas beginRecording = this.e.beginRecording();
                    if (i <= 1) {
                        RectF rectF4 = this.j;
                        rectF4.set(f10, f13, f14, f15);
                        ((fa5) eo0Var2.r).d(f3, f4, i, beginRecording, rectF4);
                    } else {
                        beginRecording.save();
                        beginRecording.translate(-f10, -f13);
                        eo0Var2.r.h(f10, f13, f14, f15, beginRecording);
                        beginRecording.restore();
                    }
                    this.e.endRecording();
                    RecordingCanvas beginRecording2 = this.d.beginRecording();
                    if (Color.alpha(eo0Var2.y) != 255) {
                        beginRecording2.drawColor(eo0Var2.y);
                    } else {
                        beginRecording2.drawRenderNode(this.e);
                        if (this.g == null && Color.alpha(eo0Var2.y) != 0) {
                            beginRecording2.drawColor(eo0Var2.y);
                        }
                    }
                    this.d.endRecording();
                }
            }
        }
        i = 1;
        if (i <= 1) {
        }
        this.e.setPivotX(0.0f);
        this.e.setPivotY(0.0f);
        float f172 = i;
        this.e.setScaleX(f172);
        this.e.setScaleY(f172);
        float f182 = f - f10;
        this.e.setTranslationX(f182);
        float f192 = f2 - f13;
        this.e.setTranslationY(f192);
        if (this.g != null) {
        }
        f3 = f;
        f4 = f2;
        eo0Var2 = eo0Var;
        RecordingCanvas beginRecording3 = this.e.beginRecording();
        if (i <= 1) {
        }
        this.e.endRecording();
        RecordingCanvas beginRecording22 = this.d.beginRecording();
        if (Color.alpha(eo0Var2.y) != 255) {
        }
        this.d.endRecording();
    }

    public final void f(float f) {
        this.d.setAlpha(f);
    }

    public final void g(boolean z) {
        this.i = z;
        this.d.setClipToOutline(z && !this.k.V.e());
    }

    public final void h(boolean z) {
        if (z == (this.g != null) || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (z) {
            this.g = new wj6(this.e);
        } else {
            this.g = null;
            this.e.setRenderEffect(null);
        }
        this.h = true;
    }
}

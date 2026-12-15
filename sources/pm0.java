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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pm0 extends r4e {
    public final float a = bm.O(0.55f);
    public final Outline b = new Outline();
    public final Rect c = new Rect();
    public final RenderNode d;
    public final RenderNode e;
    public final Paint f;
    public pd6 g;
    public boolean h;
    public boolean i;
    public final RectF j;
    public final /* synthetic */ rm0 k;

    public pm0(rm0 rm0Var) {
        this.k = rm0Var;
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

    @Override // r4e
    public final void a() {
        this.d.discardDisplayList();
        this.e.discardDisplayList();
        this.h = true;
    }

    @Override // r4e
    public final void b(Canvas canvas, g55 g55Var) {
        rm0 rm0Var = this.k;
        qm0 qm0Var = rm0Var.T;
        if (!this.d.hasDisplayList() || this.h) {
            e();
        }
        int p1 = gyb.p1(this.d.getAlpha() * rm0Var.Z, rm0Var.x);
        int alpha = Color.alpha(p1);
        Paint paint = this.f;
        if (alpha != 0) {
            paint.setShadowLayer(rm0Var.W, rm0Var.X, rm0Var.Y, p1);
            qm0Var.d(canvas, paint, rm0Var.V);
        }
        int p12 = gyb.p1(this.d.getAlpha() * rm0Var.Z, rm0Var.G);
        if (Color.alpha(p12) != 0) {
            paint.setShadowLayer(this.a, 0.0f, 0.0f, p12);
            qm0Var.d(canvas, paint, rm0Var.V);
        }
        Rect rect = qm0Var.m;
        canvas.save();
        if (qm0Var.e()) {
            canvas.clipPath(qm0Var.k);
        }
        canvas.translate(rect.left, rect.top);
        canvas.drawRenderNode(this.d);
        canvas.restore();
    }

    public final boolean c() {
        return this.d.hasDisplayList();
    }

    public final void d() {
        qm0 qm0Var = this.k.T;
        Rect rect = qm0Var.m;
        int width = rect.width();
        int height = rect.height();
        Rect rect2 = this.c;
        boolean z = false;
        rect2.set(0, 0, width, height);
        float[] fArr = qm0Var.b;
        Outline outline = this.b;
        rm0.l(outline, rect2, fArr);
        outline.setAlpha(1.0f);
        if (rect.isEmpty()) {
            return;
        }
        this.e.setPosition(0, 0, rect.width(), rect.height());
        this.d.setPosition(0, 0, rect.width(), rect.height());
        this.d.setOutline(outline);
        RenderNode renderNode = this.d;
        if (this.i && !qm0Var.e()) {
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
        rm0 rm0Var;
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        rm0 rm0Var2;
        float f5;
        float f6;
        int i3;
        float f7;
        this.h = false;
        rm0 rm0Var3 = this.k;
        qm0 qm0Var = rm0Var3.T;
        Rect rect = qm0Var.m;
        float f8 = rect.left;
        float f9 = rm0Var3.d;
        float f10 = f8 + f9;
        float f11 = rect.top;
        float f12 = rm0Var3.e;
        float f13 = f11 + f12;
        float f14 = rect.right + f9;
        float f15 = rect.bottom + f12;
        if (this.g != null && Build.VERSION.SDK_INT >= 33) {
            g55 g55Var = rm0Var3.r;
            if (g55Var instanceof p45) {
                p45 p45Var = (p45) g55Var;
                if (p45Var.g()) {
                    i = Math.max(p45Var.e(), 1);
                    if (i <= 1) {
                        p45 p45Var2 = (p45) rm0Var3.r;
                        float f16 = i;
                        float k = u45.k(f10, p45Var2.f(), i) - f16;
                        f2 = u45.k(f13, p45Var2.a(), i) - f16;
                        i2 = 1;
                        rm0Var = rm0Var3;
                        this.e.setPosition(0, 0, ((int) Math.ceil((f14 - k) / f16)) + 1, ((int) Math.ceil((f15 - f2) / f16)) + 1);
                        f = k;
                    } else {
                        rm0Var = rm0Var3;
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
                        rm0Var2 = rm0Var;
                    } else {
                        RectF rectF = qm0Var.s;
                        int i4 = qm0Var.f;
                        if (i4 <= 0) {
                            i4 = bm.M(11.0f);
                        }
                        int max = Math.max(Math.min(i4, (int) (Math.min(rectF.width(), rectF.height()) / 5.0f)), i2);
                        if (qm0Var.e()) {
                            float f20 = qm0Var.u;
                            f3 = f;
                            f4 = f2;
                            float max2 = Math.max(f20, Math.min(max + f20 + 1.0f, Math.min(qm0Var.v, qm0Var.w)));
                            pd6 pd6Var = this.g;
                            RectF rectF2 = qm0Var.s;
                            int i5 = qm0Var.n;
                            if (i5 == 0) {
                                f5 = rectF2.left;
                            } else if (i5 != 1) {
                                f5 = rectF2.right;
                                if (i5 != 2) {
                                    f5 -= qm0Var.t;
                                }
                            } else {
                                f5 = rectF2.left + qm0Var.t;
                            }
                            float centerX = f5 - rectF.centerX();
                            RectF rectF3 = qm0Var.s;
                            int i6 = qm0Var.n;
                            if (i6 == 1) {
                                f6 = rectF3.top;
                            } else if (i6 != 2) {
                                f6 = rectF3.bottom;
                                if (i6 != 3) {
                                    f6 -= qm0Var.t;
                                }
                            } else {
                                f6 = rectF3.top + qm0Var.t;
                            }
                            float centerY = f6 - rectF.centerY();
                            int i7 = qm0Var.n;
                            if (i7 == 0) {
                                f7 = -1.0f;
                            } else if (i7 == 2) {
                                f7 = 1.0f;
                            } else {
                                i3 = 1;
                                f7 = 0.0f;
                                float f21 = i7 != i3 ? -1.0f : i7 == 3 ? 1.0f : 0.0f;
                                float f22 = qm0Var.p;
                                pd6Var.a(centerX, centerY, f7, f21, f22, Math.min(qm0Var.q, f22), qm0Var.r, max2);
                            }
                            i3 = 1;
                            if (i7 != i3) {
                            }
                            float f222 = qm0Var.p;
                            pd6Var.a(centerX, centerY, f7, f21, f222, Math.min(qm0Var.q, f222), qm0Var.r, max2);
                        } else {
                            f3 = f;
                            f4 = f2;
                            this.g.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        pd6 pd6Var2 = this.g;
                        float width = rectF.width();
                        float height = rectF.height();
                        float f23 = rectF.left - rect.left;
                        float f24 = rectF.top - rect.top;
                        float[] fArr = qm0Var.c;
                        rm0Var2 = rm0Var;
                        int i8 = i;
                        pd6Var2.b(width, height, f23, f24, fArr[0], fArr[2], fArr[4], fArr[6], max, qm0Var.g, qm0Var.h, rm0Var2.y, f18, f19, i8);
                        i = i8;
                    }
                    RecordingCanvas beginRecording = this.e.beginRecording();
                    if (i <= 1) {
                        RectF rectF4 = this.j;
                        rectF4.set(f10, f13, f14, f15);
                        ((p45) rm0Var2.r).d(f3, f4, i, beginRecording, rectF4);
                    } else {
                        beginRecording.save();
                        beginRecording.translate(-f10, -f13);
                        rm0Var2.r.J(f10, f13, f14, f15, beginRecording);
                        beginRecording.restore();
                    }
                    this.e.endRecording();
                    RecordingCanvas beginRecording2 = this.d.beginRecording();
                    if (Color.alpha(rm0Var2.y) != 255) {
                        beginRecording2.drawColor(rm0Var2.y);
                    } else {
                        beginRecording2.drawRenderNode(this.e);
                        if (this.g == null && Color.alpha(rm0Var2.y) != 0) {
                            beginRecording2.drawColor(rm0Var2.y);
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
        rm0Var2 = rm0Var;
        RecordingCanvas beginRecording3 = this.e.beginRecording();
        if (i <= 1) {
        }
        this.e.endRecording();
        RecordingCanvas beginRecording22 = this.d.beginRecording();
        if (Color.alpha(rm0Var2.y) != 255) {
        }
        this.d.endRecording();
    }

    public final void f(float f) {
        this.d.setAlpha(f);
    }

    public final void g(boolean z) {
        this.i = z;
        this.d.setClipToOutline(z && !this.k.T.e());
    }

    public final void h(boolean z) {
        if (z == (this.g != null) || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (z) {
            this.g = new pd6(this.e);
        } else {
            this.g = null;
            this.e.setRenderEffect(null);
        }
        this.h = true;
    }
}

// default package

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class s45 extends kze {
    public final RenderNode a = new RenderNode("glass-fade-content");
    public final RenderNode b = new RenderNode("glass-fade-overlay");
    public final Paint c;
    public final Paint d;
    public final Matrix e;
    public LinearGradient f;
    public int g;
    public int h;
    public int i;
    public final /* synthetic */ u45 j;

    public s45(u45 u45Var) {
        BlendMode blendMode;
        this.j = u45Var;
        Paint paint = new Paint();
        this.c = paint;
        this.d = new Paint(1);
        this.e = new Matrix();
        this.g = -1;
        this.h = -1;
        blendMode = BlendMode.DST_IN;
        paint.setBlendMode(blendMode);
    }

    @Override // kze
    public final void a(Rect rect, RectF rectF) {
        float f;
        float f2;
        int i;
        int i2;
        float f3;
        int i3;
        int i4;
        float f4;
        float f5;
        u45 u45Var = this.j;
        p45 p45Var = u45Var.h;
        int i5 = (p45Var == null || !p45Var.g() || p45Var.e() <= 0) ? 0 : 1;
        if (i5 != 0) {
            int e = p45Var.e();
            float f6 = i5 * e;
            f = u45.k(rectF.left, p45Var.f(), e) - f6;
            f2 = u45.k(rectF.top, p45Var.a(), e) - f6;
            i = e;
        } else {
            f = rectF.left;
            f2 = rectF.top;
            i = 1;
        }
        float f7 = f - rectF.left;
        float f8 = f2 - rectF.top;
        float f9 = i;
        int ceil = ((int) Math.ceil((rectF.right - f) / f9)) + i5;
        int ceil2 = ((int) Math.ceil((rectF.bottom - f2) / f9)) + i5;
        int ceil3 = (int) Math.ceil(rect.width() / f9);
        int ceil4 = (int) Math.ceil(rect.height() / f9);
        boolean z = u45Var.w;
        Paint paint = this.c;
        if (!z && this.g == rect.width() && this.h == rect.height() && this.i == i) {
            f3 = f2;
            i2 = i5;
            f4 = f;
            i4 = ceil;
            i3 = ceil2;
            f5 = 0.0f;
        } else {
            int i6 = u45Var.y;
            float height = (i6 == 1 || i6 == 4) ? rect.height() : rect.width();
            v45 v45Var = u45Var.E;
            v45Var.getClass();
            i2 = i5;
            f3 = f2;
            i3 = ceil2;
            i4 = ceil;
            f4 = f;
            f5 = 0.0f;
            LinearGradient l = u45Var.l(v45Var, height, 0.0f, -1, i);
            this.f = l;
            paint.setShader(l);
            v45 v45Var2 = u45Var.F;
            v45Var2.getClass();
            LinearGradient l2 = u45Var.l(v45Var2, height, 0.0f, u45Var.I, i);
            this.b.setPosition(0, 0, ceil3, ceil4);
            this.b.setPivotX(0.0f);
            this.b.setPivotY(0.0f);
            this.b.setScaleX(f9);
            this.b.setScaleY(f9);
            Paint paint2 = this.d;
            paint2.setShader(l2);
            this.b.beginRecording().drawRect(0.0f, 0.0f, ceil3, ceil4, paint2);
            this.b.endRecording();
            paint2.setShader(null);
            this.g = rect.width();
            this.h = rect.height();
            this.i = i;
        }
        Matrix matrix = this.e;
        matrix.setTranslate((-f7) / f9, (-f8) / f9);
        this.f.setLocalMatrix(matrix);
        this.a.setPosition(0, 0, i4, i3);
        this.a.setPivotX(f5);
        this.a.setPivotY(f5);
        this.a.setScaleX(f9);
        this.a.setScaleY(f9);
        this.a.setTranslationX(f7);
        this.a.setTranslationY(f8);
        RecordingCanvas beginRecording = this.a.beginRecording();
        float f10 = i4;
        float f11 = i3;
        beginRecording.saveLayer(0.0f, 0.0f, f10, f11, null);
        beginRecording.drawColor((u45Var.I & 16777215) | (-16777216));
        if (i2 != 0) {
            u45Var.h.d(f4, f3, i, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            u45Var.f.J(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        beginRecording.drawRect(0.0f, 0.0f, f10, f11, paint);
        beginRecording.restore();
        this.a.endRecording();
        u45Var.w = false;
    }

    @Override // kze
    public final void b() {
        this.a.discardDisplayList();
        this.b.discardDisplayList();
        this.g = -1;
    }

    @Override // kze
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
        canvas.drawRenderNode(this.b);
    }

    @Override // kze
    public final boolean d() {
        return this.a.hasDisplayList() && this.b.hasDisplayList();
    }

    @Override // kze
    public final void e(float f) {
        this.a.setAlpha(f);
        this.b.setAlpha(f);
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ob1 extends ViewGroup {
    Path a;
    public final /* synthetic */ rb1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob1(rb1 rb1Var, Context context) {
        super(context);
        this.b = rb1Var;
        this.a = new Path();
    }

    public static RectF a(int i, int i2, int i3) {
        RectF rectF = ul.P;
        rectF.set(i - i3, i2 - i3, i + i3, i2 + i3);
        return rectF;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        rb1 rb1Var = this.b;
        Paint paint = rb1Var.r;
        Paint paint2 = rb1Var.n;
        if (!rb1Var.f0() || view != rb1Var.d) {
            return drawChild;
        }
        float min = Math.min(1.0f, Math.max(0.0f, (SystemClock.elapsedRealtime() - rb1Var.N) / 75.0f));
        if (min < 1.0f) {
            rb1Var.fragmentView.invalidate();
        }
        RectF rectF = rb1Var.L;
        RectF rectF2 = rb1Var.M;
        RectF rectF3 = ul.P;
        ul.X1(min, rectF, rectF2, rectF3);
        if (rb1Var.d0 < 1.0f) {
            if (rb1Var.e0 == null) {
                rb1Var.m0();
            }
            ul.X1(rb1Var.d0, rb1Var.e0, rectF3, rectF3);
        }
        int width = (int) (rectF3.width() * view.getWidth());
        int height = (int) (rectF3.height() * view.getHeight());
        int centerX = (int) (rectF3.centerX() * view.getWidth());
        int centerY = (int) (rectF3.centerY() * view.getHeight());
        float f = rb1Var.G;
        float f2 = (f * 0.5f) + 0.5f;
        int i = (int) (width * f2);
        int i2 = (int) (f2 * height);
        int i3 = centerX - (i / 2);
        int i4 = centerY - (i2 / 2);
        paint2.setAlpha((int) ((1.0f - (Math.min(1.0f, f) * (1.0f - rb1Var.y))) * 255.0f));
        float f3 = i4;
        canvas.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), f3, paint2);
        int i5 = i4 + i2;
        float f4 = i5;
        canvas.drawRect(0.0f, f4, view.getMeasuredWidth(), view.getMeasuredHeight(), paint2);
        float f5 = i3;
        canvas.drawRect(0.0f, f3, f5, f4, paint2);
        int i6 = i3 + i;
        float f6 = i6;
        canvas.drawRect(f6, f3, view.getMeasuredWidth(), f4, paint2);
        paint2.setAlpha((int) (Math.max(0.0f, 1.0f - rb1Var.G) * 255.0f));
        canvas.drawRect(f5, f3, f6, f4, paint2);
        int W1 = ul.W1(Math.min(1.0f, rb1Var.G * 20.0f), 0, ul.M(4.0f));
        int i7 = W1 / 2;
        int W12 = ul.W1(Math.min(1.2f, (float) Math.pow(rb1Var.G, 1.7999999523162842d)), Math.min(i, i2), ul.M(20.0f));
        paint.setAlpha((int) (Math.min(1.0f, rb1Var.G) * 255.0f));
        this.a.reset();
        int i8 = i4 + W12;
        this.a.arcTo(a(i3, i8, i7), 0.0f, 180.0f);
        float f7 = W1 * 1.5f;
        int i9 = (int) (f5 + f7);
        int i10 = (int) (f3 + f7);
        int i11 = W1 << 1;
        this.a.arcTo(a(i9, i10, i11), 180.0f, 90.0f);
        int i12 = i3 + W12;
        this.a.arcTo(a(i12, i4, i7), 270.0f, 180.0f);
        this.a.lineTo(i3 + i7, i4 + i7);
        this.a.arcTo(a(i9, i10, W1), 270.0f, -90.0f);
        this.a.close();
        canvas.drawPath(this.a, paint);
        this.a.reset();
        this.a.arcTo(a(i6, i8, i7), 180.0f, -180.0f);
        int i13 = (int) (f6 - f7);
        this.a.arcTo(a(i13, i10, i11), 0.0f, -90.0f);
        int i14 = i6 - W12;
        this.a.arcTo(a(i14, i4, i7), 270.0f, -180.0f);
        this.a.arcTo(a(i13, i10, W1), 270.0f, 90.0f);
        this.a.close();
        canvas.drawPath(this.a, paint);
        this.a.reset();
        int i15 = i5 - W12;
        this.a.arcTo(a(i3, i15, i7), 0.0f, -180.0f);
        int i16 = (int) (f4 - f7);
        this.a.arcTo(a(i9, i16, i11), 180.0f, -90.0f);
        this.a.arcTo(a(i12, i5, i7), 90.0f, -180.0f);
        this.a.arcTo(a(i9, i16, W1), 90.0f, 90.0f);
        this.a.close();
        canvas.drawPath(this.a, paint);
        this.a.reset();
        this.a.arcTo(a(i6, i15, i7), 180.0f, 180.0f);
        this.a.arcTo(a(i13, i16, i11), 0.0f, 90.0f);
        this.a.arcTo(a(i14, i5, i7), 90.0f, 180.0f);
        this.a.arcTo(a(i13, i16, W1), 90.0f, -90.0f);
        this.a.close();
        canvas.drawPath(this.a, paint);
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        int measuredHeight;
        int M;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        rb1 rb1Var = this.b;
        byte b = rb1Var.Y;
        if (b == 0) {
            CameraView cameraView = rb1Var.d;
            if (cameraView != null) {
                cameraView.layout(0, 0, cameraView.getMeasuredWidth(), rb1Var.d.getMeasuredHeight());
            }
            rb1Var.h.setTextSize(0, i6 / 22);
            rb1Var.h.setPadding(0, 0, 0, i6 / 15);
            int i7 = (int) (i6 * 0.65f);
            rb1Var.b.layout(ul.M(36.0f), i7, rb1Var.b.getMeasuredWidth() + ul.M(36.0f), rb1Var.b.getMeasuredHeight() + i7);
        } else {
            aVar = ((e) rb1Var).actionBar;
            aVar2 = ((e) rb1Var).actionBar;
            int measuredWidth = aVar2.getMeasuredWidth();
            aVar3 = ((e) rb1Var).actionBar;
            aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
            CameraView cameraView2 = rb1Var.d;
            if (cameraView2 != null) {
                cameraView2.layout(0, 0, cameraView2.getMeasuredWidth(), rb1Var.d.getMeasuredHeight());
            }
            int min = (int) (Math.min(i5, i6) / 1.5f);
            pb1 pb1Var = rb1Var.b;
            if (b == 1) {
                measuredHeight = ((i6 - min) / 2) - pb1Var.getMeasuredHeight();
                M = ul.M(30.0f);
            } else {
                measuredHeight = ((i6 - min) / 2) - pb1Var.getMeasuredHeight();
                M = ul.M(64.0f);
            }
            int i8 = measuredHeight - M;
            rb1Var.b.layout(ul.M(36.0f), i8, rb1Var.b.getMeasuredWidth() + ul.M(36.0f), rb1Var.b.getMeasuredHeight() + i8);
            if (b == 3) {
                int w = to9.w(8.0f, rb1Var.b.getMeasuredHeight(), i8);
                rb1Var.c.layout(ul.M(36.0f), w, rb1Var.c.getMeasuredWidth() + ul.M(36.0f), rb1Var.c.getMeasuredHeight() + w);
            }
            rb1Var.h.layout(0, getMeasuredHeight() - rb1Var.h.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            int measuredWidth2 = (i5 / 2) - (rb1Var.w.getMeasuredWidth() / 2);
            int M2 = ul.M(80.0f) + er8.g(i6, min, 2, min);
            ImageView imageView = rb1Var.w;
            imageView.layout(measuredWidth2, M2, imageView.getMeasuredWidth() + measuredWidth2, rb1Var.w.getMeasuredHeight() + M2);
        }
        if (b != 3) {
            int i9 = (int) (i6 * 0.74f);
            int i10 = (int) (i5 * 0.05f);
            TextView textView = rb1Var.c;
            textView.layout(i10, i9, textView.getMeasuredWidth() + i10, rb1Var.c.getMeasuredHeight() + i9);
        }
        rb1Var.m0();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        rb1 rb1Var = this.b;
        aVar = ((e) rb1Var).actionBar;
        aVar.measure(i, i2);
        byte b = rb1Var.Y;
        CameraView cameraView = rb1Var.d;
        if (b != 0) {
            if (cameraView != null) {
                cameraView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            }
            rb1Var.h.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
            rb1Var.w.measure(View.MeasureSpec.makeMeasureSpec(ul.M(60.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(60.0f), TLObject.FLAG_30));
        } else if (cameraView != null) {
            cameraView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * 0.704f), TLObject.FLAG_30));
        }
        rb1Var.b.measure(er8.f(72.0f, size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
        TextView textView = rb1Var.c;
        if (b == 3) {
            textView.measure(er8.f(72.0f, size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
        } else {
            textView.measure(View.MeasureSpec.makeMeasureSpec((int) (size * 0.9f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
        }
        setMeasuredDimension(size, size2);
    }
}

// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class iy3 extends FrameLayout {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object h;
    public final Object n;
    public final Object r;
    public Object s;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy3(zla zlaVar, Activity activity, nvb nvbVar) {
        super(activity);
        this.w = zlaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(svb.a0(svb.w0(svb.i6, nvbVar), 20, 20, 6, 6));
        b7f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, n0f.d(-1, -1.0f, yt7.D1, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView, svb.lf, nvbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, n0f.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, n0f.t(-2, -1, yt7.z1, 6, 0, 0, 0));
        this.n = new gf0[3];
        for (int i = 2; i >= 0; i--) {
            ((gf0[]) this.n)[i] = new gf0(activity);
            ((gf0[]) this.n)[i].setRoundRadius(ul.M(6.0f));
            ((gf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((gf0[]) this.n)[i], n0f.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        gf0 gf0Var = new gf0(activity);
        this.r = gf0Var;
        gf0Var.setRoundRadius(ul.M(4.0f));
        gf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(gf0Var, n0f.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, n0f.p(0, -1, 1.0f, yt7.D1));
        tta ttaVar = new tta(activity);
        this.d = ttaVar;
        ttaVar.setTextSize(14);
        ttaVar.setTypeface(ul.o());
        qwb.W(ttaVar, svb.nf, nvbVar);
        frameLayout2.addView(ttaVar, n0f.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        tta ttaVar2 = new tta(activity);
        this.e = ttaVar2;
        ttaVar2.setTextSize(14);
        int i3 = svb.Ml;
        qwb.W(ttaVar2, i3, nvbVar);
        frameLayout2.addView(ttaVar2, n0f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        tta ttaVar3 = new tta(activity);
        this.f = ttaVar3;
        ttaVar3.setTextSize(14);
        qwb.W(ttaVar3, i3, nvbVar);
        ttaVar3.setAlpha(0.0f);
        frameLayout2.addView(ttaVar3, n0f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.input_clear);
        qwb.s(imageView2, svb.Ll, nvbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(svb.f0(svb.w0(svb.i6, nvbVar), 1, ul.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new gu8(this, (byte) 25));
        ((LinearLayout) this.b).addView(imageView2, n0f.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = svb.h5;
                iz3 iz3Var = (iz3) this.w;
                os1 os1Var = iz3Var.l1;
                paint2.setColor(svb.w0(i, iz3Var.H0));
                paint2.setAlpha((int) ((((Bitmap) this.e) == null ? 1.0f : 0.85f) * 255.0f));
                View[] viewPages = os1Var.getViewPages();
                iz3Var.t1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof sy3) {
                        sy3 sy3Var = (sy3) view;
                        iz3Var.t1 = (Utilities.i(1.0f - Math.abs(sy3Var.getTranslationX() / sy3Var.getMeasuredWidth()), 1.0f, 0.0f) * sy3Var.b()) + iz3Var.t1;
                        if (sy3Var.getVisibility() == 0) {
                            sy3Var.c();
                        }
                    }
                }
                boolean z = false;
                float e = ((zm) this.n).e(false, iz3Var.t1 <= 0.0f ? 1.0f : 0.0f);
                float paddingTop = (iz3Var.t1 + os1Var.getPaddingTop()) - ul.W1(e, ul.M(8.0f), os1Var.getPaddingTop());
                RectF rectF2 = ul.P;
                rectF2.set(iz3Var.s0, paddingTop, getWidth() - iz3Var.s0, ul.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, ul.M(14.0f), ul.M(14.0f), (Paint) this.c);
                }
                boolean z2 = rectF2.top < ((float) ul.m);
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z2) {
                    this.s = Boolean.valueOf(z2);
                    Window window = iz3Var.getWindow();
                    if (z2 && ul.B(paint2.getColor()) >= 0.721f) {
                        z = true;
                    }
                    ul.p3(window, z);
                }
                float f = 1.0f - e;
                canvas.drawRoundRect(rectF2, ul.M(14.0f) * f, ul.M(14.0f) * f, paint2);
                rectF.set((getWidth() - ul.M(36.0f)) / 2.0f, ul.M(9.66f) + paddingTop, (ul.M(36.0f) + getWidth()) / 2.0f, paddingTop + ul.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f * 81.0f));
                canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
                canvas.save();
                canvas.clipRect(rectF2);
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    float y = motionEvent.getY();
                    iz3 iz3Var = (iz3) this.w;
                    if (y < iz3Var.t1) {
                        iz3Var.dismiss();
                        return true;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                Bitmap bitmap = (Bitmap) this.e;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                ((Paint) this.c).setShader(null);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                iz3 iz3Var = (iz3) this.w;
                if (((Bitmap) this.e) == null) {
                    nvb nvbVar = iz3Var.H0;
                    if (nvbVar == null) {
                        if (!svb.I.o()) {
                        }
                    } else if (!nvbVar.b()) {
                    }
                    if (iz3Var.s1 != null && fma.o() > 0 && !wc6.f()) {
                        Point point = ul.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((jjb) iz3Var.s1.b).R(16.0f, createBitmap);
                        Utilities.stackBlurBitmap(createBitmap, 8);
                        this.e = createBitmap;
                        Paint paint = (Paint) this.c;
                        Bitmap bitmap = (Bitmap) this.e;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                        this.f = bitmapShader;
                        paint.setShader(bitmapShader);
                        Matrix matrix = (Matrix) this.h;
                        if (matrix == null) {
                            matrix = new Matrix();
                            this.h = matrix;
                        }
                        matrix.postScale(16.0f, 16.0f);
                        ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                        invalidate();
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                float min = Math.min(size2 * 0.45f, (ul.M(350.0f) / 0.55f) * 0.45f);
                iz3 iz3Var = (iz3) this.w;
                iz3Var.n1 = min;
                os1 os1Var = iz3Var.l1;
                os1Var.setPadding(0, ul.m, 0, 0);
                os1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                hz3 hz3Var = iz3Var.m1;
                if (hz3Var != null) {
                    hz3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
                }
                setMeasuredDimension(size, size2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationY(f);
                invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy3(iz3 iz3Var, Context context) {
        super(context);
        this.w = iz3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new zm(this, 0L, 250L, n63.h);
        this.r = new RectF();
    }
}

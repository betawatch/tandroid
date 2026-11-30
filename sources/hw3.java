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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hw3 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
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
    public hw3(fha fhaVar, Activity activity, kqb kqbVar) {
        super(activity);
        this.w = fhaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(pqb.a0(pqb.v0(pqb.i6, kqbVar), 20, 20, 6, 6));
        g1f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, que.d(-1, -1.0f, ep7.D1, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(imageView, pqb.lf, kqbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, que.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, que.t(-2, -1, ep7.z1, 6, 0, 0, 0));
        this.n = new de0[3];
        for (int i = 2; i >= 0; i--) {
            ((de0[]) this.n)[i] = new de0(activity);
            ((de0[]) this.n)[i].setRoundRadius(gl.M(6.0f));
            ((de0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((de0[]) this.n)[i], que.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        de0 de0Var = new de0(activity);
        this.r = de0Var;
        de0Var.setRoundRadius(gl.M(4.0f));
        de0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(de0Var, que.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, que.p(0, -1, 1.0f, ep7.D1));
        qoa qoaVar = new qoa(activity);
        this.d = qoaVar;
        qoaVar.setTextSize(14);
        qoaVar.setTypeface(gl.o());
        nrb.W(qoaVar, pqb.nf, kqbVar);
        frameLayout2.addView(qoaVar, que.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        qoa qoaVar2 = new qoa(activity);
        this.e = qoaVar2;
        qoaVar2.setTextSize(14);
        int i3 = pqb.Ol;
        nrb.W(qoaVar2, i3, kqbVar);
        frameLayout2.addView(qoaVar2, que.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        qoa qoaVar3 = new qoa(activity);
        this.f = qoaVar3;
        qoaVar3.setTextSize(14);
        nrb.W(qoaVar3, i3, kqbVar);
        qoaVar3.setAlpha(0.0f);
        frameLayout2.addView(qoaVar3, que.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.input_clear);
        nrb.s(imageView2, pqb.Nl, kqbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(pqb.f0(pqb.v0(pqb.i6, kqbVar), 1, gl.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new up8(this, (byte) 24));
        ((LinearLayout) this.b).addView(imageView2, que.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = pqb.h5;
                ix3 ix3Var = (ix3) this.w;
                kr1 kr1Var = ix3Var.p1;
                paint2.setColor(pqb.v0(i, ix3Var.J0));
                paint2.setAlpha((int) ((((Bitmap) this.e) == null ? 1.0f : 0.85f) * 255.0f));
                View[] viewPages = kr1Var.getViewPages();
                ix3Var.x1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof rw3) {
                        rw3 rw3Var = (rw3) view;
                        ix3Var.x1 = (Utilities.i(1.0f - Math.abs(rw3Var.getTranslationX() / rw3Var.getMeasuredWidth()), 1.0f, 0.0f) * rw3Var.b()) + ix3Var.x1;
                        if (rw3Var.getVisibility() == 0) {
                            rw3Var.c();
                        }
                    }
                }
                boolean z = false;
                float e = ((lm) this.n).e(false, ix3Var.x1 <= 0.0f ? 1.0f : 0.0f);
                float paddingTop = (ix3Var.x1 + kr1Var.getPaddingTop()) - gl.V1(e, gl.M(8.0f), kr1Var.getPaddingTop());
                RectF rectF2 = gl.P;
                rectF2.set(ix3Var.u0, paddingTop, getWidth() - ix3Var.u0, gl.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, gl.M(14.0f), gl.M(14.0f), (Paint) this.c);
                }
                boolean z2 = rectF2.top < ((float) gl.m);
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z2) {
                    this.s = Boolean.valueOf(z2);
                    Window window = ix3Var.getWindow();
                    if (z2 && gl.B(paint2.getColor()) >= 0.721f) {
                        z = true;
                    }
                    gl.o3(window, z);
                }
                float f = 1.0f - e;
                canvas.drawRoundRect(rectF2, gl.M(14.0f) * f, gl.M(14.0f) * f, paint2);
                rectF.set((getWidth() - gl.M(36.0f)) / 2.0f, gl.M(9.66f) + paddingTop, (gl.M(36.0f) + getWidth()) / 2.0f, paddingTop + gl.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f * 81.0f));
                canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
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
                    ix3 ix3Var = (ix3) this.w;
                    if (y < ix3Var.x1) {
                        ix3Var.dismiss();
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
                ix3 ix3Var = (ix3) this.w;
                if (((Bitmap) this.e) == null) {
                    kqb kqbVar = ix3Var.J0;
                    if (kqbVar == null) {
                        if (!pqb.I.o()) {
                        }
                    } else if (!kqbVar.a()) {
                    }
                    if (ix3Var.w1 != null && kha.o() > 0 && !l96.f()) {
                        Point point = gl.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((ieb) ix3Var.w1.b).X(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (gl.M(350.0f) / 0.55f) * 0.45f);
                ix3 ix3Var = (ix3) this.w;
                ix3Var.r1 = min;
                kr1 kr1Var = ix3Var.p1;
                kr1Var.setPadding(0, gl.m, 0, 0);
                kr1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                hx3 hx3Var = ix3Var.q1;
                if (hx3Var != null) {
                    hx3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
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
    public hw3(ix3 ix3Var, Context context) {
        super(context);
        this.w = ix3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new lm(this, 0L, 250L, t43.h);
        this.r = new RectF();
    }
}

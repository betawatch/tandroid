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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b34 extends FrameLayout {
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
    public b34(swa swaVar, Activity activity, z6c z6cVar) {
        super(activity);
        byte b = 1;
        this.w = swaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(d7c.Y(d7c.u0(d7c.c6, z6cVar), 20, 20, 6, 6));
        slf.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, eff.d(-1, -1.0f, v28.D1, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(imageView, d7c.ef, z6cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, eff.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, eff.t(-2, -1, v28.z1, 6, 0, 0, 0));
        this.n = new yg0[3];
        for (int i = 2; i >= 0; i--) {
            ((yg0[]) this.n)[i] = new yg0(activity);
            ((yg0[]) this.n)[i].setRoundRadius(cn.M(6.0f));
            ((yg0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((yg0[]) this.n)[i], eff.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        yg0 yg0Var = new yg0(activity);
        this.r = yg0Var;
        yg0Var.setRoundRadius(cn.M(4.0f));
        yg0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(yg0Var, eff.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, eff.p(0, -1, 1.0f, v28.D1));
        q4b q4bVar = new q4b(activity);
        this.d = q4bVar;
        q4bVar.setTextSize(14);
        q4bVar.setTypeface(cn.o());
        f8c.W(q4bVar, d7c.gf, z6cVar);
        frameLayout2.addView(q4bVar, eff.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        q4b q4bVar2 = new q4b(activity);
        this.e = q4bVar2;
        q4bVar2.setTextSize(14);
        int i3 = d7c.Gl;
        f8c.W(q4bVar2, i3, z6cVar);
        frameLayout2.addView(q4bVar2, eff.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        q4b q4bVar3 = new q4b(activity);
        this.f = q4bVar3;
        q4bVar3.setTextSize(14);
        f8c.W(q4bVar3, i3, z6cVar);
        q4bVar3.setAlpha(0.0f);
        frameLayout2.addView(q4bVar3, eff.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.input_clear);
        f8c.s(imageView2, d7c.Fl, z6cVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(d7c.d0(d7c.u0(d7c.c6, z6cVar), 1, cn.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new usa(this, b));
        ((LinearLayout) this.b).addView(imageView2, eff.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = d7c.b5;
                b44 b44Var = (b44) this.w;
                eu1 eu1Var = b44Var.o1;
                paint2.setColor(d7c.u0(i, b44Var.K0));
                paint2.setAlpha((int) ((((Bitmap) this.e) == null ? 1.0f : 0.85f) * 255.0f));
                View[] viewPages = eu1Var.getViewPages();
                b44Var.w1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof l34) {
                        l34 l34Var = (l34) view;
                        b44Var.w1 = (Utilities.i(1.0f - Math.abs(l34Var.getTranslationX() / l34Var.getMeasuredWidth()), 1.0f, 0.0f) * l34Var.b()) + b44Var.w1;
                        if (l34Var.getVisibility() == 0) {
                            l34Var.c();
                        }
                    }
                }
                boolean z = false;
                float f = ((io) this.n).f(false, b44Var.w1 <= 0.0f ? 1.0f : 0.0f);
                float paddingTop = (b44Var.w1 + eu1Var.getPaddingTop()) - cn.Y1(f, cn.M(8.0f), eu1Var.getPaddingTop());
                RectF rectF2 = cn.P;
                rectF2.set(b44Var.v0, paddingTop, getWidth() - b44Var.v0, cn.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, cn.M(14.0f), cn.M(14.0f), (Paint) this.c);
                }
                boolean z2 = rectF2.top < ((float) cn.m);
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z2) {
                    this.s = Boolean.valueOf(z2);
                    Window window = b44Var.getWindow();
                    if (z2 && cn.B(paint2.getColor()) >= 0.721f) {
                        z = true;
                    }
                    cn.r3(window, z);
                }
                float f2 = 1.0f - f;
                canvas.drawRoundRect(rectF2, cn.M(14.0f) * f2, cn.M(14.0f) * f2, paint2);
                rectF.set((getWidth() - cn.M(36.0f)) / 2.0f, cn.M(9.66f) + paddingTop, (cn.M(36.0f) + getWidth()) / 2.0f, paddingTop + cn.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f2 * 81.0f));
                canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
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
                    b44 b44Var = (b44) this.w;
                    if (y < b44Var.w1) {
                        b44Var.dismiss();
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
                b44 b44Var = (b44) this.w;
                if (((Bitmap) this.e) == null) {
                    z6c z6cVar = b44Var.K0;
                    if (z6cVar == null) {
                        if (!d7c.I.o()) {
                        }
                    } else if (!z6cVar.a()) {
                    }
                    if (b44Var.v1 != null && xwa.o() > 0 && !ml6.f()) {
                        Point point = cn.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((tub) b44Var.v1.b).R(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (cn.M(350.0f) / 0.55f) * 0.45f);
                b44 b44Var = (b44) this.w;
                b44Var.q1 = min;
                eu1 eu1Var = b44Var.o1;
                eu1Var.setPadding(0, cn.m, 0, 0);
                eu1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                a44 a44Var = b44Var.p1;
                if (a44Var != null) {
                    a44Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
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
    public b34(b44 b44Var, Context context) {
        super(context);
        this.w = b44Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new io(this, 0L, 250L, k93.h);
        this.r = new RectF();
    }
}

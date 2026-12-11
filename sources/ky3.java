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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ky3 extends FrameLayout {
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
    public ky3(oma omaVar, Activity activity, ewb ewbVar) {
        super(activity);
        this.w = omaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(jwb.a0(jwb.w0(jwb.i6, ewbVar), 20, 20, 6, 6));
        n7f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, b1f.d(-1, -1.0f, ru7.D1, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(imageView, jwb.lf, ewbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, b1f.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, b1f.t(-2, -1, ru7.z1, 6, 0, 0, 0));
        this.n = new lf0[3];
        for (int i = 2; i >= 0; i--) {
            ((lf0[]) this.n)[i] = new lf0(activity);
            ((lf0[]) this.n)[i].setRoundRadius(am.M(6.0f));
            ((lf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((lf0[]) this.n)[i], b1f.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        lf0 lf0Var = new lf0(activity);
        this.r = lf0Var;
        lf0Var.setRoundRadius(am.M(4.0f));
        lf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(lf0Var, b1f.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, b1f.p(0, -1, 1.0f, ru7.D1));
        kua kuaVar = new kua(activity);
        this.d = kuaVar;
        kuaVar.setTextSize(14);
        kuaVar.setTypeface(am.o());
        hxb.W(kuaVar, jwb.nf, ewbVar);
        frameLayout2.addView(kuaVar, b1f.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        kua kuaVar2 = new kua(activity);
        this.e = kuaVar2;
        kuaVar2.setTextSize(14);
        int i3 = jwb.Ml;
        hxb.W(kuaVar2, i3, ewbVar);
        frameLayout2.addView(kuaVar2, b1f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        kua kuaVar3 = new kua(activity);
        this.f = kuaVar3;
        kuaVar3.setTextSize(14);
        hxb.W(kuaVar3, i3, ewbVar);
        kuaVar3.setAlpha(0.0f);
        frameLayout2.addView(kuaVar3, b1f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.input_clear);
        hxb.s(imageView2, jwb.Ll, ewbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(jwb.f0(jwb.w0(jwb.i6, ewbVar), 1, am.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new mt8(this, (byte) 29));
        ((LinearLayout) this.b).addView(imageView2, b1f.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = jwb.h5;
                kz3 kz3Var = (kz3) this.w;
                rs1 rs1Var = kz3Var.l1;
                paint2.setColor(jwb.w0(i, kz3Var.H0));
                paint2.setAlpha((int) ((((Bitmap) this.e) == null ? 1.0f : 0.85f) * 255.0f));
                View[] viewPages = rs1Var.getViewPages();
                kz3Var.t1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof uy3) {
                        uy3 uy3Var = (uy3) view;
                        kz3Var.t1 = (Utilities.i(1.0f - Math.abs(uy3Var.getTranslationX() / uy3Var.getMeasuredWidth()), 1.0f, 0.0f) * uy3Var.b()) + kz3Var.t1;
                        if (uy3Var.getVisibility() == 0) {
                            uy3Var.c();
                        }
                    }
                }
                boolean z = false;
                float e = ((fn) this.n).e(false, kz3Var.t1 <= 0.0f ? 1.0f : 0.0f);
                float paddingTop = (kz3Var.t1 + rs1Var.getPaddingTop()) - am.X1(e, am.M(8.0f), rs1Var.getPaddingTop());
                RectF rectF2 = am.P;
                rectF2.set(kz3Var.s0, paddingTop, getWidth() - kz3Var.s0, am.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, am.M(14.0f), am.M(14.0f), (Paint) this.c);
                }
                boolean z2 = rectF2.top < ((float) am.m);
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z2) {
                    this.s = Boolean.valueOf(z2);
                    Window window = kz3Var.getWindow();
                    if (z2 && am.B(paint2.getColor()) >= 0.721f) {
                        z = true;
                    }
                    am.q3(window, z);
                }
                float f = 1.0f - e;
                canvas.drawRoundRect(rectF2, am.M(14.0f) * f, am.M(14.0f) * f, paint2);
                rectF.set((getWidth() - am.M(36.0f)) / 2.0f, am.M(9.66f) + paddingTop, (am.M(36.0f) + getWidth()) / 2.0f, paddingTop + am.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f * 81.0f));
                canvas.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), paint);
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
                    kz3 kz3Var = (kz3) this.w;
                    if (y < kz3Var.t1) {
                        kz3Var.dismiss();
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
                kz3 kz3Var = (kz3) this.w;
                if (((Bitmap) this.e) == null) {
                    ewb ewbVar = kz3Var.H0;
                    if (ewbVar == null) {
                        if (!jwb.I.o()) {
                        }
                    } else if (!ewbVar.b()) {
                    }
                    if (kz3Var.s1 != null && uma.o() > 0 && !ae6.f()) {
                        Point point = am.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((akb) kz3Var.s1.b).R(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (am.M(350.0f) / 0.55f) * 0.45f);
                kz3 kz3Var = (kz3) this.w;
                kz3Var.n1 = min;
                rs1 rs1Var = kz3Var.l1;
                rs1Var.setPadding(0, am.m, 0, 0);
                rs1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                jz3 jz3Var = kz3Var.m1;
                if (jz3Var != null) {
                    jz3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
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
    public ky3(kz3 kz3Var, Context context) {
        super(context);
        this.w = kz3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new fn(this, 0L, 250L, r63.h);
        this.r = new RectF();
    }
}

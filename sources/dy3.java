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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dy3 extends FrameLayout {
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
    public dy3(hka hkaVar, Activity activity, stb stbVar) {
        super(activity);
        this.w = hkaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(wtb.a0(wtb.v0(wtb.i6, stbVar), 20, 20, 6, 6));
        d5f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, sye.d(-1, -1.0f, es7.D1, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.lf, stbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, sye.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, sye.t(-2, -1, es7.z1, 6, 0, 0, 0));
        this.n = new bf0[3];
        for (int i = 2; i >= 0; i--) {
            ((bf0[]) this.n)[i] = new bf0(activity);
            ((bf0[]) this.n)[i].setRoundRadius(pl.M(6.0f));
            ((bf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((bf0[]) this.n)[i], sye.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        bf0 bf0Var = new bf0(activity);
        this.r = bf0Var;
        bf0Var.setRoundRadius(pl.M(4.0f));
        bf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(bf0Var, sye.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, sye.p(0, -1, 1.0f, es7.D1));
        ura uraVar = new ura(activity);
        this.d = uraVar;
        uraVar.setTextSize(14);
        uraVar.setTypeface(pl.o());
        uub.W(uraVar, wtb.nf, stbVar);
        frameLayout2.addView(uraVar, sye.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        ura uraVar2 = new ura(activity);
        this.e = uraVar2;
        uraVar2.setTextSize(14);
        int i3 = wtb.Ol;
        uub.W(uraVar2, i3, stbVar);
        frameLayout2.addView(uraVar2, sye.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ura uraVar3 = new ura(activity);
        this.f = uraVar3;
        uraVar3.setTextSize(14);
        uub.W(uraVar3, i3, stbVar);
        uraVar3.setAlpha(0.0f);
        frameLayout2.addView(uraVar3, sye.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.input_clear);
        uub.s(imageView2, wtb.Nl, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(wtb.f0(wtb.v0(wtb.i6, stbVar), 1, pl.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new xs8(this, (byte) 24));
        ((LinearLayout) this.b).addView(imageView2, sye.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = wtb.h5;
                dz3 dz3Var = (dz3) this.w;
                js1 js1Var = dz3Var.l1;
                paint2.setColor(wtb.v0(i, dz3Var.H0));
                paint2.setAlpha((int) ((((Bitmap) this.e) == null ? 1.0f : 0.85f) * 255.0f));
                View[] viewPages = js1Var.getViewPages();
                dz3Var.t1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof ny3) {
                        ny3 ny3Var = (ny3) view;
                        dz3Var.t1 = (Utilities.i(1.0f - Math.abs(ny3Var.getTranslationX() / ny3Var.getMeasuredWidth()), 1.0f, 0.0f) * ny3Var.b()) + dz3Var.t1;
                        if (ny3Var.getVisibility() == 0) {
                            ny3Var.c();
                        }
                    }
                }
                boolean z = false;
                float e = ((um) this.n).e(false, dz3Var.t1 <= 0.0f ? 1.0f : 0.0f);
                float paddingTop = (dz3Var.t1 + js1Var.getPaddingTop()) - pl.W1(e, pl.M(8.0f), js1Var.getPaddingTop());
                RectF rectF2 = pl.P;
                rectF2.set(dz3Var.s0, paddingTop, getWidth() - dz3Var.s0, pl.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, pl.M(14.0f), pl.M(14.0f), (Paint) this.c);
                }
                boolean z2 = rectF2.top < ((float) pl.m);
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z2) {
                    this.s = Boolean.valueOf(z2);
                    Window window = dz3Var.getWindow();
                    if (z2 && pl.B(paint2.getColor()) >= 0.721f) {
                        z = true;
                    }
                    pl.p3(window, z);
                }
                float f = 1.0f - e;
                canvas.drawRoundRect(rectF2, pl.M(14.0f) * f, pl.M(14.0f) * f, paint2);
                rectF.set((getWidth() - pl.M(36.0f)) / 2.0f, pl.M(9.66f) + paddingTop, (pl.M(36.0f) + getWidth()) / 2.0f, paddingTop + pl.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f * 81.0f));
                canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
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
                    dz3 dz3Var = (dz3) this.w;
                    if (y < dz3Var.t1) {
                        dz3Var.dismiss();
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
                dz3 dz3Var = (dz3) this.w;
                if (((Bitmap) this.e) == null) {
                    stb stbVar = dz3Var.H0;
                    if (stbVar == null) {
                        if (!wtb.I.o()) {
                        }
                    } else if (!stbVar.b()) {
                    }
                    if (dz3Var.s1 != null && mka.o() > 0 && !hc6.f()) {
                        Point point = pl.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((nhb) dz3Var.s1.b).Z(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (pl.M(350.0f) / 0.55f) * 0.45f);
                dz3 dz3Var = (dz3) this.w;
                dz3Var.n1 = min;
                js1 js1Var = dz3Var.l1;
                js1Var.setPadding(0, pl.m, 0, 0);
                js1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                cz3 cz3Var = dz3Var.m1;
                if (cz3Var != null) {
                    cz3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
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
    public dy3(dz3 dz3Var, Context context) {
        super(context);
        this.w = dz3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new um(this, 0L, 250L, k63.h);
        this.r = new RectF();
    }
}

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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bz3 extends FrameLayout {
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
    public bz3(eoa eoaVar, Activity activity, cyb cybVar) {
        super(activity);
        this.w = eoaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(gyb.X(gyb.u0(gyb.c6, cybVar), 20, 20, 6, 6));
        v9f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, l3f.d(-1, -1.0f, uv7.D1, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        izb.s(imageView, gyb.ef, cybVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, l3f.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, l3f.t(-2, -1, uv7.z1, 6, 0, 0, 0));
        this.n = new mf0[3];
        for (int i = 2; i >= 0; i--) {
            ((mf0[]) this.n)[i] = new mf0(activity);
            ((mf0[]) this.n)[i].setRoundRadius(bm.M(6.0f));
            ((mf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((mf0[]) this.n)[i], l3f.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        mf0 mf0Var = new mf0(activity);
        this.r = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(mf0Var, l3f.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, l3f.p(0, -1, 1.0f, uv7.D1));
        yva yvaVar = new yva(activity);
        this.d = yvaVar;
        yvaVar.setTextSize(14);
        yvaVar.setTypeface(bm.o());
        izb.W(yvaVar, gyb.gf, cybVar);
        frameLayout2.addView(yvaVar, l3f.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        yva yvaVar2 = new yva(activity);
        this.e = yvaVar2;
        yvaVar2.setTextSize(14);
        int i3 = gyb.Gl;
        izb.W(yvaVar2, i3, cybVar);
        frameLayout2.addView(yvaVar2, l3f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        yva yvaVar3 = new yva(activity);
        this.f = yvaVar3;
        yvaVar3.setTextSize(14);
        izb.W(yvaVar3, i3, cybVar);
        yvaVar3.setAlpha(0.0f);
        frameLayout2.addView(yvaVar3, l3f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.input_clear);
        izb.s(imageView2, gyb.Fl, cybVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(gyb.c0(gyb.u0(gyb.c6, cybVar), 1, bm.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new su8(this, (byte) 28));
        ((LinearLayout) this.b).addView(imageView2, l3f.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = gyb.b5;
                b04 b04Var = (b04) this.w;
                rs1 rs1Var = b04Var.l1;
                paint2.setColor(gyb.u0(i, b04Var.H0));
                paint2.setAlpha((int) ((((Bitmap) this.e) == null ? 1.0f : 0.85f) * 255.0f));
                View[] viewPages = rs1Var.getViewPages();
                b04Var.t1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof lz3) {
                        lz3 lz3Var = (lz3) view;
                        b04Var.t1 = (Utilities.i(1.0f - Math.abs(lz3Var.getTranslationX() / lz3Var.getMeasuredWidth()), 1.0f, 0.0f) * lz3Var.b()) + b04Var.t1;
                        if (lz3Var.getVisibility() == 0) {
                            lz3Var.c();
                        }
                    }
                }
                boolean z = false;
                float e = ((gn) this.n).e(false, b04Var.t1 <= 0.0f ? 1.0f : 0.0f);
                float paddingTop = (b04Var.t1 + rs1Var.getPaddingTop()) - bm.X1(e, bm.M(8.0f), rs1Var.getPaddingTop());
                RectF rectF2 = bm.P;
                rectF2.set(b04Var.s0, paddingTop, getWidth() - b04Var.s0, bm.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, bm.M(14.0f), bm.M(14.0f), (Paint) this.c);
                }
                boolean z2 = rectF2.top < ((float) bm.m);
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z2) {
                    this.s = Boolean.valueOf(z2);
                    Window window = b04Var.getWindow();
                    if (z2 && bm.B(paint2.getColor()) >= 0.721f) {
                        z = true;
                    }
                    bm.q3(window, z);
                }
                float f = 1.0f - e;
                canvas.drawRoundRect(rectF2, bm.M(14.0f) * f, bm.M(14.0f) * f, paint2);
                rectF.set((getWidth() - bm.M(36.0f)) / 2.0f, bm.M(9.66f) + paddingTop, (bm.M(36.0f) + getWidth()) / 2.0f, paddingTop + bm.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f * 81.0f));
                canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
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
                    b04 b04Var = (b04) this.w;
                    if (y < b04Var.t1) {
                        b04Var.dismiss();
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
                b04 b04Var = (b04) this.w;
                if (((Bitmap) this.e) == null) {
                    cyb cybVar = b04Var.H0;
                    if (cybVar == null) {
                        if (!gyb.I.o()) {
                        }
                    } else if (!cybVar.a()) {
                    }
                    if (b04Var.s1 != null && joa.o() > 0 && !bf6.f()) {
                        Point point = bm.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((ylb) b04Var.s1.b).R(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (bm.M(350.0f) / 0.55f) * 0.45f);
                b04 b04Var = (b04) this.w;
                b04Var.n1 = min;
                rs1 rs1Var = b04Var.l1;
                rs1Var.setPadding(0, bm.m, 0, 0);
                rs1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                a04 a04Var = b04Var.m1;
                if (a04Var != null) {
                    a04Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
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
    public bz3(b04 b04Var, Context context) {
        super(context);
        this.w = b04Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new gn(this, 0L, 250L, f73.h);
        this.r = new RectF();
    }
}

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tw3 extends FrameLayout {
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
    public tw3(tda tdaVar, Activity activity, ave aveVar) {
        super(activity);
        byte b = 1;
        this.w = tdaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(eve.Y(eve.u0(eve.c6, aveVar), 20, 20, 6, 6));
        bai.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, f2i.d(-1, -1.0f, jq7.D1, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        fwe.s(imageView, eve.ef, aveVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, f2i.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, f2i.t(-2, -1, jq7.z1, 6, 0, 0, 0));
        this.n = new vf0[3];
        for (int i = 2; i >= 0; i--) {
            ((vf0[]) this.n)[i] = new vf0(activity);
            ((vf0[]) this.n)[i].setRoundRadius(pm.M(6.0f));
            ((vf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((vf0[]) this.n)[i], f2i.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        vf0 vf0Var = new vf0(activity);
        this.r = vf0Var;
        vf0Var.setRoundRadius(pm.M(4.0f));
        vf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(vf0Var, f2i.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, f2i.p(0, -1, 1.0f, jq7.D1));
        nka nkaVar = new nka(activity);
        this.d = nkaVar;
        nkaVar.setTextSize(14);
        nkaVar.setTypeface(pm.o());
        fwe.W(nkaVar, eve.gf, aveVar);
        frameLayout2.addView(nkaVar, f2i.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        nka nkaVar2 = new nka(activity);
        this.e = nkaVar2;
        nkaVar2.setTextSize(14);
        int i3 = eve.Gl;
        fwe.W(nkaVar2, i3, aveVar);
        frameLayout2.addView(nkaVar2, f2i.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        nka nkaVar3 = new nka(activity);
        this.f = nkaVar3;
        nkaVar3.setTextSize(14);
        fwe.W(nkaVar3, i3, aveVar);
        nkaVar3.setAlpha(0.0f);
        frameLayout2.addView(nkaVar3, f2i.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.input_clear);
        fwe.s(imageView2, eve.Fl, aveVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(eve.d0(eve.u0(eve.c6, aveVar), 1, pm.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new baa(this, b));
        ((LinearLayout) this.b).addView(imageView2, f2i.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = eve.b5;
                sx3 sx3Var = (sx3) this.w;
                lr1 lr1Var = sx3Var.o1;
                paint2.setColor(eve.u0(i, sx3Var.K0));
                paint2.setAlpha((int) ((((Bitmap) this.e) == null ? 1.0f : 0.85f) * 255.0f));
                View[] viewPages = lr1Var.getViewPages();
                sx3Var.w1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof cx3) {
                        cx3 cx3Var = (cx3) view;
                        sx3Var.w1 = (Utilities.i(1.0f - Math.abs(cx3Var.getTranslationX() / cx3Var.getMeasuredWidth()), 1.0f, 0.0f) * cx3Var.b()) + sx3Var.w1;
                        if (cx3Var.getVisibility() == 0) {
                            cx3Var.c();
                        }
                    }
                }
                boolean z = false;
                float f = ((un) this.n).f(false, sx3Var.w1 <= 0.0f ? 1.0f : 0.0f);
                float paddingTop = (sx3Var.w1 + lr1Var.getPaddingTop()) - pm.Y1(f, pm.M(8.0f), lr1Var.getPaddingTop());
                RectF rectF2 = pm.P;
                rectF2.set(sx3Var.v0, paddingTop, getWidth() - sx3Var.v0, pm.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, pm.M(14.0f), pm.M(14.0f), (Paint) this.c);
                }
                boolean z2 = rectF2.top < ((float) pm.m);
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z2) {
                    this.s = Boolean.valueOf(z2);
                    Window window = sx3Var.getWindow();
                    if (z2 && pm.B(paint2.getColor()) >= 0.721f) {
                        z = true;
                    }
                    pm.s3(window, z);
                }
                float f2 = 1.0f - f;
                canvas.drawRoundRect(rectF2, pm.M(14.0f) * f2, pm.M(14.0f) * f2, paint2);
                rectF.set((getWidth() - pm.M(36.0f)) / 2.0f, pm.M(9.66f) + paddingTop, (pm.M(36.0f) + getWidth()) / 2.0f, paddingTop + pm.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f2 * 81.0f));
                canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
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
                    sx3 sx3Var = (sx3) this.w;
                    if (y < sx3Var.w1) {
                        sx3Var.dismiss();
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
                sx3 sx3Var = (sx3) this.w;
                if (((Bitmap) this.e) == null) {
                    ave aveVar = sx3Var.K0;
                    if (aveVar == null) {
                        if (!eve.I.o()) {
                        }
                    } else if (!aveVar.a()) {
                    }
                    if (sx3Var.v1 != null && yda.o() > 0 && !a3i.f()) {
                        Point point = pm.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((d9b) sx3Var.v1.b).Q(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (pm.M(350.0f) / 0.55f) * 0.45f);
                sx3 sx3Var = (sx3) this.w;
                sx3Var.q1 = min;
                lr1 lr1Var = sx3Var.o1;
                lr1Var.setPadding(0, pm.m, 0, 0);
                lr1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                rx3 rx3Var = sx3Var.p1;
                if (rx3Var != null) {
                    rx3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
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
    public tw3(sx3 sx3Var, Context context) {
        super(context);
        this.w = sx3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new un(this, 0L, 250L, q33.h);
        this.r = new RectF();
    }
}

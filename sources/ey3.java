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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ey3 extends FrameLayout {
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
    public ey3(nla nlaVar, Activity activity, hvb hvbVar) {
        super(activity);
        this.w = nlaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(lvb.a0(lvb.v0(lvb.i6, hvbVar), 20, 20, 6, 6));
        x6f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, j0f.d(-1, -1.0f, rt7.D1, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(imageView, lvb.lf, hvbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, j0f.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, j0f.t(-2, -1, rt7.z1, 6, 0, 0, 0));
        this.n = new bf0[3];
        for (int i = 2; i >= 0; i--) {
            ((bf0[]) this.n)[i] = new bf0(activity);
            ((bf0[]) this.n)[i].setRoundRadius(pl.M(6.0f));
            ((bf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((bf0[]) this.n)[i], j0f.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        bf0 bf0Var = new bf0(activity);
        this.r = bf0Var;
        bf0Var.setRoundRadius(pl.M(4.0f));
        bf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(bf0Var, j0f.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, j0f.p(0, -1, 1.0f, rt7.D1));
        gta gtaVar = new gta(activity);
        this.d = gtaVar;
        gtaVar.setTextSize(14);
        gtaVar.setTypeface(pl.o());
        jwb.W(gtaVar, lvb.nf, hvbVar);
        frameLayout2.addView(gtaVar, j0f.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        gta gtaVar2 = new gta(activity);
        this.e = gtaVar2;
        gtaVar2.setTextSize(14);
        int i3 = lvb.Ol;
        jwb.W(gtaVar2, i3, hvbVar);
        frameLayout2.addView(gtaVar2, j0f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        gta gtaVar3 = new gta(activity);
        this.f = gtaVar3;
        gtaVar3.setTextSize(14);
        jwb.W(gtaVar3, i3, hvbVar);
        gtaVar3.setAlpha(0.0f);
        frameLayout2.addView(gtaVar3, j0f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.input_clear);
        jwb.s(imageView2, lvb.Nl, hvbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(lvb.f0(lvb.v0(lvb.i6, hvbVar), 1, pl.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new au8(this, (byte) 25));
        ((LinearLayout) this.b).addView(imageView2, j0f.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = lvb.h5;
                ez3 ez3Var = (ez3) this.w;
                is1 is1Var = ez3Var.l1;
                paint2.setColor(lvb.v0(i, ez3Var.H0));
                paint2.setAlpha((int) ((((Bitmap) this.e) == null ? 1.0f : 0.85f) * 255.0f));
                View[] viewPages = is1Var.getViewPages();
                ez3Var.t1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof oy3) {
                        oy3 oy3Var = (oy3) view;
                        ez3Var.t1 = (Utilities.i(1.0f - Math.abs(oy3Var.getTranslationX() / oy3Var.getMeasuredWidth()), 1.0f, 0.0f) * oy3Var.b()) + ez3Var.t1;
                        if (oy3Var.getVisibility() == 0) {
                            oy3Var.c();
                        }
                    }
                }
                boolean z = false;
                float e = ((um) this.n).e(false, ez3Var.t1 <= 0.0f ? 1.0f : 0.0f);
                float paddingTop = (ez3Var.t1 + is1Var.getPaddingTop()) - pl.W1(e, pl.M(8.0f), is1Var.getPaddingTop());
                RectF rectF2 = pl.P;
                rectF2.set(ez3Var.s0, paddingTop, getWidth() - ez3Var.s0, pl.M(8.0f) + getHeight());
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
                    Window window = ez3Var.getWindow();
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
                    ez3 ez3Var = (ez3) this.w;
                    if (y < ez3Var.t1) {
                        ez3Var.dismiss();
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
                ez3 ez3Var = (ez3) this.w;
                if (((Bitmap) this.e) == null) {
                    hvb hvbVar = ez3Var.H0;
                    if (hvbVar == null) {
                        if (!lvb.I.o()) {
                        }
                    } else if (!hvbVar.b()) {
                    }
                    if (ez3Var.s1 != null && tla.o() > 0 && !rc6.f()) {
                        Point point = pl.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((ajb) ez3Var.s1.b).Z(16.0f, createBitmap);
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
                ez3 ez3Var = (ez3) this.w;
                ez3Var.n1 = min;
                is1 is1Var = ez3Var.l1;
                is1Var.setPadding(0, pl.m, 0, 0);
                is1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                dz3 dz3Var = ez3Var.m1;
                if (dz3Var != null) {
                    dz3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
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
    public ey3(ez3 ez3Var, Context context) {
        super(context);
        this.w = ez3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new um(this, 0L, 250L, j63.h);
        this.r = new RectF();
    }
}

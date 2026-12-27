// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ire extends FrameLayout {
    public float H;
    public boolean I;
    public long J;
    public final ArrayList K;
    public int L;
    public int M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public final boolean a;
    public float a0;
    public float b;
    public float b0;
    public boolean c;
    public float c0;
    public final hre d;
    public float d0;
    public final TextureView e;
    public byte e0;
    public final ImageView f;
    public ValueAnimator f0;
    public boolean g0;
    public final View h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public View n;
    public final FrameLayout r;
    public final ImageView s;
    public final TextView w;
    public Bitmap x;
    public final Bitmap y;

    public ire(Context context, boolean z, boolean z2, boolean z3, boolean z4) {
        super(context);
        this.H = 1.0f;
        this.K = new ArrayList();
        this.T = 1.0f;
        this.U = 1.0f;
        this.V = 1.0f;
        this.a = z2;
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        hre hreVar = new hre(this, context);
        this.d = hreVar;
        hreVar.setFpsReduction(30.0f);
        hreVar.setOpaque(false);
        hreVar.setEnableHardwareScaler(true);
        hreVar.setIsCamera(!z2);
        if (z) {
            if (z4) {
                TextureView textureView = new TextureView(context);
                this.e = textureView;
                addView(textureView, hyg.e(-1, -2, 17));
            }
            addView(hreVar);
        } else if (z2) {
            View view = new View(context);
            this.h = view;
            view.setBackgroundColor(-14999773);
            addView(view, hyg.c(-1.0f, -1));
            if (z4) {
                TextureView textureView2 = new TextureView(context);
                this.e = textureView2;
                addView(textureView2, hyg.e(-1, -2, 17));
            }
            hreVar.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(hreVar, hyg.e(-1, -2, 17));
        } else {
            if (z4) {
                TextureView textureView3 = new TextureView(context);
                this.e = textureView3;
                addView(textureView3, hyg.e(-1, -2, 17));
            }
            addView(hreVar, hyg.e(-1, -2, 17));
        }
        addView(imageView);
        TextureView textureView4 = this.e;
        if (textureView4 != null) {
            textureView4.setOpaque(false);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.r = frameLayout;
        frameLayout.setBackground(new lu7(false, -14602694, -13935795, -14395293, -14203560));
        addView(frameLayout, hyg.c(-1.0f, -1));
        frameLayout.setVisibility(8);
        ImageView imageView2 = new ImageView(getContext());
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.screencast_big);
        frameLayout.addView(imageView2, hyg.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        this.w = textView;
        textView.setText(oo6.M0(2131742667, null));
        textView.setGravity(17);
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.o());
        frameLayout.addView(textView, hyg.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        if (z3) {
            setOutlineProvider(new yn0(this, (byte) 10));
            setClipToOutline(true);
        }
        if (z && this.y == null) {
            try {
                Bitmap decodeFile = BitmapFactory.decodeFile(new File(a.h(), "voip_icthumb.jpg").getAbsolutePath());
                this.y = decodeFile;
                if (decodeFile == null) {
                    decodeFile = BitmapFactory.decodeFile(new File(a.h(), "icthumb.jpg").getAbsolutePath());
                    this.y = decodeFile;
                }
                imageView.setImageBitmap(decodeFile);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            } catch (Throwable unused) {
            }
        }
        if (z2) {
            return;
        }
        this.d.setScreenRotation(((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation());
    }

    public void a() {
        if (this.I || getMeasuredHeight() == 0 || getMeasuredWidth() == 0) {
            return;
        }
        this.L = getMeasuredHeight();
        this.M = getMeasuredWidth();
        if (!this.j0 || getParent() == null) {
            this.N = getY();
            this.O = getX();
        } else {
            View view = (View) getParent();
            this.N = view.getY();
            this.O = view.getX();
        }
        this.T = this.a0;
        this.U = this.b0;
        this.V = this.c0;
        hre hreVar = this.d;
        this.W = hreVar.getMeasuredWidth();
        hreVar.getMeasuredHeight();
        this.I = true;
        requestLayout();
    }

    public void b() {
        invalidate();
        hre hreVar = this.d;
        if (hreVar.getAlpha() != 1.0f) {
            hreVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView == null || textureView.getAlpha() == 1.0f) {
            return;
        }
        textureView.animate().setDuration(300L).alpha(1.0f);
    }

    public final void c() {
        Bitmap bitmap = this.d.getBitmap(q28.f2, q28.f2);
        if (bitmap == null || bitmap.getPixel(0, 0) == 0) {
            return;
        }
        Utilities.blurBitmap(bitmap, 3);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(a.h(), "voip_icthumb.jpg"));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
        } catch (Throwable unused) {
        }
    }

    public final void d(boolean z, float f) {
        if (this.c) {
            float scaleX = ((View) getParent()).getScaleX();
            this.w.setAlpha(1.0f - f);
            float x = !z ? uwb.x(0.4f, scaleX, f, 1.0f / scaleX) : 1.0f - (0.4f * f);
            ImageView imageView = this.s;
            imageView.setScaleX(x);
            imageView.setScaleY(x);
            imageView.setTranslationY(an.M(60.0f) * f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        boolean z = an.n0;
        hre hreVar = this.d;
        if (z) {
            TextureView textureView = this.e;
            if (textureView != null) {
                canvas.save();
                canvas.translate(textureView.getX(), textureView.getY());
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.scale(textureView.getWidth() / bitmap.getWidth(), textureView.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
                canvas.restore();
            }
            if (hreVar != null) {
                canvas.save();
                canvas.translate(hreVar.getX(), hreVar.getY());
                Bitmap bitmap2 = hreVar.getBitmap();
                if (bitmap2 != null) {
                    canvas.scale(hreVar.getWidth() / bitmap2.getWidth(), hreVar.getHeight() / bitmap2.getHeight());
                    canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                }
                canvas.restore();
            }
        }
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0 && hreVar.c.S) {
            float f = this.H - 0.10666667f;
            this.H = f;
            if (f <= 0.0f) {
                this.H = 0.0f;
                imageView.setVisibility(8);
            } else {
                invalidate();
                imageView.setAlpha(this.H);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (an.n0 && (view == this.d || view == this.e)) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public void e() {
        TextureView textureView = this.e;
        if (textureView != null) {
            ViewGroup.LayoutParams layoutParams = textureView.getLayoutParams();
            hre hreVar = this.d;
            layoutParams.width = hreVar.getMeasuredWidth();
            textureView.getLayoutParams().height = hreVar.getMeasuredHeight();
        }
    }

    public View getPlaceholderView() {
        if (this.n == null) {
            View view = new View(getContext());
            this.n = view;
            addView(view, hyg.g());
        }
        return this.n;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float top;
        final float left;
        super.onLayout(z, i, i2, i3, i4);
        TextureView textureView = this.e;
        if (textureView != null) {
            this.b0 = Math.max(getMeasuredHeight() / textureView.getMeasuredHeight(), getMeasuredWidth() / textureView.getMeasuredWidth());
        }
        boolean z2 = this.a;
        hre hreVar = this.d;
        if (!z2) {
            hreVar.f();
        }
        if (this.e0 == 3) {
            if (textureView != null) {
                textureView.setScaleX(this.b0);
                textureView.setScaleY(this.b0);
                return;
            }
            return;
        }
        byte b = 1;
        if (hreVar.getMeasuredHeight() == 0 || hreVar.getMeasuredWidth() == 0 || getMeasuredHeight() == 0 || getMeasuredWidth() == 0) {
            this.a0 = 1.0f;
            if (this.f0 == null && !this.I) {
                this.S = 0.0f;
                this.R = 0.0f;
            }
        } else {
            byte b2 = this.e0;
            if (b2 == 0) {
                this.a0 = Math.max(getMeasuredHeight() / hreVar.getMeasuredHeight(), getMeasuredWidth() / hreVar.getMeasuredWidth());
            } else if (b2 == 2) {
                if (Math.abs((getMeasuredHeight() / getMeasuredWidth()) - 1.0f) < 0.02f) {
                    this.a0 = Math.max(getMeasuredHeight() / hreVar.getMeasuredHeight(), getMeasuredWidth() / hreVar.getMeasuredWidth());
                } else if (getMeasuredWidth() <= getMeasuredHeight() || hreVar.getMeasuredHeight() <= hreVar.getMeasuredWidth()) {
                    this.a0 = Math.min(getMeasuredHeight() / hreVar.getMeasuredHeight(), getMeasuredWidth() / hreVar.getMeasuredWidth());
                } else {
                    this.a0 = Math.max(getMeasuredHeight() / hreVar.getMeasuredHeight(), (getMeasuredWidth() / 2.0f) / hreVar.getMeasuredWidth());
                }
            } else if (b2 == 1) {
                this.a0 = Math.min(getMeasuredHeight() / hreVar.getMeasuredHeight(), getMeasuredWidth() / hreVar.getMeasuredWidth());
                if (this.g0 && !this.j0 && this.f0 == null && !this.I) {
                    this.S = (getMeasuredWidth() - hreVar.getMeasuredWidth()) / 2.0f;
                    this.R = (getMeasuredHeight() - hreVar.getMeasuredHeight()) / 2.0f;
                    invalidateOutline();
                }
            }
        }
        if (this.x != null) {
            this.c0 = Math.max(getMeasuredWidth() / this.x.getWidth(), getMeasuredHeight() / this.x.getHeight());
        }
        if (!this.I) {
            if (this.f0 == null) {
                hreVar.setScaleX(this.a0);
                hreVar.setScaleY(this.a0);
                if (textureView != null) {
                    textureView.setScaleX(this.b0);
                    textureView.setScaleY(this.b0);
                }
                this.d0 = this.c0;
                return;
            }
            return;
        }
        this.T /= hreVar.getMeasuredWidth() / this.W;
        this.U /= hreVar.getMeasuredWidth() / this.W;
        this.I = false;
        if (!this.j0 || getParent() == null) {
            top = this.N - getTop();
            left = this.O - getLeft();
        } else {
            View view = (View) getParent();
            top = this.N - view.getTop();
            left = this.O - view.getLeft();
        }
        this.P = 0.0f;
        this.Q = 0.0f;
        if (this.L != getMeasuredHeight()) {
            float measuredHeight = (getMeasuredHeight() - this.L) / 2.0f;
            this.P = measuredHeight;
            top -= measuredHeight;
        }
        final float f = top;
        if (this.M != getMeasuredWidth()) {
            float measuredWidth = (getMeasuredWidth() - this.M) / 2.0f;
            this.Q = measuredWidth;
            left -= measuredWidth;
        }
        setTranslationY(f);
        setTranslationX(left);
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
        }
        hreVar.setScaleX(this.T);
        hreVar.setScaleY(this.T);
        if (textureView != null) {
            textureView.setScaleX(this.U);
            textureView.setScaleY(this.U);
        }
        this.R = this.P;
        this.S = this.Q;
        invalidateOutline();
        invalidate();
        final float f2 = this.T;
        final float f3 = this.U;
        final float f4 = this.V;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gre
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = 1.0f - floatValue;
                ire ireVar = ire.this;
                ireVar.h0 = f5;
                ireVar.R = ireVar.P * floatValue;
                ireVar.S = ireVar.Q * floatValue;
                ireVar.invalidateOutline();
                ireVar.invalidate();
                float f6 = (ireVar.a0 * f5) + (f2 * floatValue);
                hre hreVar2 = ireVar.d;
                hreVar2.setScaleX(f6);
                hreVar2.setScaleY(f6);
                float f7 = (ireVar.b0 * f5) + (f3 * floatValue);
                TextureView textureView2 = ireVar.e;
                if (textureView2 != null) {
                    textureView2.setScaleX(f7);
                    textureView2.setScaleY(f7);
                }
                ireVar.setTranslationX(left * floatValue);
                ireVar.setTranslationY(f * floatValue);
                ireVar.d0 = (ireVar.c0 * f5) + (f4 * floatValue);
            }
        });
        long j = this.J;
        ValueAnimator valueAnimator2 = this.f0;
        if (j != 0) {
            valueAnimator2.setDuration(j);
        } else {
            valueAnimator2.setDuration(350L);
        }
        this.f0.setInterpolator(c93.f);
        this.f0.addListener(new ooe(this, b));
        this.f0.start();
        ArrayList arrayList = this.K;
        if (!arrayList.isEmpty()) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                ((Animator) arrayList.get(i5)).start();
            }
        }
        arrayList.clear();
        this.J = 0L;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.a;
        hre hreVar = this.d;
        if (!z) {
            this.i0 = true;
            hreVar.setScreenRotation(((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation());
            this.i0 = false;
        }
        super.onMeasure(i, i2);
        e();
        super.onMeasure(i, i2);
        hreVar.f();
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.i0) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimateNextDuration(long j) {
        this.J = j;
    }

    public void setAnimateWithParent(boolean z) {
        this.j0 = z;
    }

    public void setIsScreencast(boolean z) {
        this.c = z;
        this.r.setVisibility(z ? 0 : 8);
        boolean z2 = this.c;
        TextureView textureView = this.e;
        hre hreVar = this.d;
        if (z2) {
            hreVar.setVisibility(8);
            if (textureView != null) {
                textureView.setVisibility(8);
            }
            this.f.setVisibility(8);
            return;
        }
        hreVar.setVisibility(0);
        if (textureView != null) {
            textureView.setVisibility(0);
        }
    }

    public void setRoundCorners(float f) {
        if (this.b != f) {
            this.b = f;
            invalidateOutline();
        }
    }

    public void setStub(ire ireVar) {
        if (this.c) {
            return;
        }
        Bitmap bitmap = ireVar.d.getBitmap();
        ImageView imageView = this.f;
        if (bitmap == null || bitmap.getPixel(0, 0) == 0) {
            imageView.setImageDrawable(ireVar.f.getDrawable());
        } else {
            imageView.setImageBitmap(bitmap);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        this.H = 1.0f;
        imageView.setVisibility(0);
        imageView.setAlpha(1.0f);
    }

    public void setThumb(Bitmap bitmap) {
        this.x = bitmap;
    }

    public ire(Context context, boolean z, boolean z2) {
        this(context, z, z2, true, false);
    }
}

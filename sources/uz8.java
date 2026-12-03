// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class uz8 extends FrameLayout {
    public final Paint a;
    private final Path b;
    public final tz8 c;
    public float d;
    public float e;
    public float f;
    public boolean h;
    public pr7 n;

    public uz8(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        paint.setColor(-16777216);
        if (Build.VERSION.SDK_INT < 31 || mka.o() < 1) {
            this.c = new rz8(this);
        } else {
            this.c = new sz8(this, mka.o() == 2 ? 1.0f : 1.5f);
        }
        setIntensity(15.0f);
        setBlurIntensity(0.0f);
        setWillNotDraw(false);
    }

    public final /* synthetic */ void b(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, ol.M(32.0f));
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (!this.h) {
            super.draw(canvas);
        } else {
            this.c.b(new i48((Object) this, (byte) 19), canvas);
        }
    }

    public float getAvatarEndScale() {
        float min;
        int M;
        pr7 pr7Var = this.n;
        if (pr7Var == null) {
            return 0.8f;
        }
        boolean z = pr7Var.c;
        RectF rectF = pr7Var.e;
        if (z) {
            min = rectF.width() - ol.M(2.0f);
            M = ol.M(100.0f);
        } else {
            min = Math.min(rectF.width(), this.n.e.height());
            M = ol.M(100.0f);
        }
        return Math.min(0.8f, min / M);
    }

    public float getHiddenAvatarSizeDp() {
        pr7 pr7Var = this.n;
        if (pr7Var == null || !pr7Var.c) {
            return 24.0f;
        }
        return (pr7Var.e.width() * 0.5f) / ol.p;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        pr7 pr7Var;
        float f;
        byte b;
        super.onSizeChanged(i, i2, i3, i4);
        Context context = getContext();
        if (Build.VERSION.SDK_INT >= 28) {
            pr7Var = new pr7();
            int identifier = context.getResources().getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");
            if (identifier != 0) {
                String string = context.getString(identifier);
                if (!string.isEmpty()) {
                    String trim = string.trim();
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    int i5 = displayMetrics.widthPixels;
                    float f2 = displayMetrics.density;
                    if (trim.endsWith("@right")) {
                        f = i5;
                        trim = trim.substring(0, trim.length() - 6).trim();
                        b = 5;
                    } else if (trim.endsWith("@left")) {
                        trim = trim.substring(0, trim.length() - 5).trim();
                        f = 0.0f;
                        b = 3;
                    } else {
                        f = i5 / 2.0f;
                        b = 17;
                    }
                    boolean endsWith = trim.endsWith("@dp");
                    if (endsWith) {
                        trim = wt2.n(3, 0, trim);
                    }
                    if (trim.contains("@bottom")) {
                        trim = trim.split("@bottom", 2)[0].trim();
                    }
                    try {
                        q68[] c = e2f.c(trim);
                        Path path = new Path();
                        e2f.f(c, path);
                        Matrix matrix = new Matrix();
                        if (endsWith) {
                            matrix.postScale(f2, f2);
                        }
                        matrix.postTranslate(f, 0.0f);
                        path.transform(matrix);
                        pr7Var.d = path;
                        RectF rectF = new RectF();
                        path.computeBounds(rectF, true);
                        pr7Var.e = rectF;
                        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                        if (b != 17 && Math.abs(rectF.centerX() - (displayMetrics2.widthPixels / 2.0f)) <= ol.M(2.0f)) {
                            b = 17;
                        }
                        byte b2 = (b != 17 || rectF.left >= ((float) displayMetrics2.widthPixels) / 4.0f) ? b : (byte) 3;
                        pr7Var.a = (b2 != 17 || rectF.right <= (((float) displayMetrics2.widthPixels) / 4.0f) * 3.0f) ? b2 : (byte) 5;
                        pr7Var.b = trim.contains("C") || trim.contains("S") || trim.contains("Q");
                        pr7Var.c = rectF.width() <= ((float) ol.M(32.0f)) || rectF.width() <= rectF.height();
                    } catch (Throwable th) {
                        ve4.e("Failed to parse notch info", th);
                    }
                    this.n = pr7Var;
                    if ((pr7Var != null && pr7Var.a != 17) || getWidth() > getHeight()) {
                        this.n = null;
                    }
                    this.c.d(i, i2);
                }
            }
        }
        pr7Var = null;
        this.n = pr7Var;
        if (pr7Var != null) {
            this.n = null;
            this.c.d(i, i2);
        }
        this.n = null;
        this.c.d(i, i2);
    }

    public void setBlurIntensity(float f) {
        this.f = f;
        this.c.c(f);
        invalidate();
    }

    public void setGooeyEnabled(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setHideProgress(float f) {
        setPullProgress(f);
        setBlurIntensity(Math.min((zze.a(f, 0.2f, 0.7f) - 0.2f) / 0.5f, 0.75f));
        setGooeyEnabled(f > 0.0f && f < 1.0f);
        setVisibility(f >= 1.0f ? 8 : 0);
    }

    public void setIntensity(float f) {
        this.d = f;
        this.c.a(f);
        invalidate();
    }

    public void setPullProgress(float f) {
        this.e = f;
        invalidate();
    }
}

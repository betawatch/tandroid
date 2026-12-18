// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r73 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public String f;
    public final TextPaint h;
    public float n;
    public final RectF r;
    public float s;
    public q73 w;

    public r73(Context context) {
        super(context);
        this.r = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setAlpha(v18.d4);
        final byte b = 1;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(style);
        paint2.setColor(-11420173);
        paint2.setAlpha(v18.d4);
        paint2.setAntiAlias(true);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.msg_photo_flip);
        imageView.setBackgroundDrawable(j6c.c0(1090519039, 1, -1));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: p73
            public final /* synthetic */ r73 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                r73 r73Var = this.b;
                switch (b3) {
                    case 0:
                        q73 q73Var = r73Var.w;
                        if (q73Var != null) {
                            r73Var.setMirrored(q73Var.a());
                            break;
                        }
                        break;
                    case 1:
                        q73 q73Var2 = r73Var.w;
                        if (q73Var2 != null) {
                            q73Var2.b();
                            break;
                        }
                        break;
                    default:
                        q73 q73Var3 = r73Var.w;
                        if (q73Var3 != null) {
                            r73Var.setRotated(q73Var3.d());
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setOnLongClickListener(new au(this, (byte) 3));
        imageView.setContentDescription(on6.M0(2131754835, null));
        addView(imageView, zdf.e(70, 64, 19));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(R.drawable.msg_photo_cropfix);
        imageView2.setBackgroundDrawable(j6c.c0(1090519039, 1, -1));
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: p73
            public final /* synthetic */ r73 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                r73 r73Var = this.b;
                switch (b3) {
                    case 0:
                        q73 q73Var = r73Var.w;
                        if (q73Var != null) {
                            r73Var.setMirrored(q73Var.a());
                            break;
                        }
                        break;
                    case 1:
                        q73 q73Var2 = r73Var.w;
                        if (q73Var2 != null) {
                            q73Var2.b();
                            break;
                        }
                        break;
                    default:
                        q73 q73Var3 = r73Var.w;
                        if (q73Var3 != null) {
                            r73Var.setRotated(q73Var3.d());
                            break;
                        }
                        break;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setContentDescription(on6.M0(2131754918, null));
        addView(imageView2, zdf.e(70, 64, 19));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(R.drawable.msg_photo_rotate);
        imageView3.setBackgroundDrawable(j6c.c0(1090519039, 1, -1));
        imageView3.setScaleType(scaleType);
        final byte b3 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: p73
            public final /* synthetic */ r73 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                r73 r73Var = this.b;
                switch (b32) {
                    case 0:
                        q73 q73Var = r73Var.w;
                        if (q73Var != null) {
                            r73Var.setMirrored(q73Var.a());
                            break;
                        }
                        break;
                    case 1:
                        q73 q73Var2 = r73Var.w;
                        if (q73Var2 != null) {
                            q73Var2.b();
                            break;
                        }
                        break;
                    default:
                        q73 q73Var3 = r73Var.w;
                        if (q73Var3 != null) {
                            r73Var.setRotated(q73Var3.d());
                            break;
                        }
                        break;
                }
            }
        });
        imageView3.setContentDescription(on6.M0(2131754778, null));
        addView(imageView3, zdf.e(70, 64, 21));
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(cm.M(14.0f));
        setWillNotDraw(false);
        b(0.0f);
    }

    public final void a(Canvas canvas, int i, float f, int i2, int i3, boolean z, Paint paint) {
        int M;
        int i4;
        int M2 = (int) ((i2 / 2.0f) - cm.M(70.0f));
        int cos = (i2 / 2) + ((int) (Math.cos(Math.toRadians(90.0f - ((i * 5) + f))) * M2));
        float abs = Math.abs(r8) / M2;
        int min = Math.min(v18.d4, Math.max(0, (int) ((1.0f - (abs * abs)) * 255.0f)));
        if (z) {
            paint = this.b;
        }
        Paint paint2 = paint;
        paint2.setAlpha(min);
        if (z) {
            M = cm.M(16.0f);
            i4 = 4;
        } else {
            M = cm.M(12.0f);
            i4 = 2;
        }
        int i5 = i4 / 2;
        canvas.drawRect(cos - i5, (i3 - M) / 2, cos + i5, (i3 + M) / 2, paint2);
    }

    public final void b(float f) {
        this.n = f;
        if (Math.abs(f) < 0.099d) {
            f = Math.abs(f);
        }
        this.f = String.format("%.1fº", Float.valueOf(f));
        invalidate();
    }

    @Override // android.view.View
    public float getRotation() {
        return this.n;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        float f = ((-this.n) * 2.0f) % 5.0f;
        int floor = (int) Math.floor(r0 / 5.0f);
        int i = 0;
        while (true) {
            Paint paint = this.b;
            if (i >= 16) {
                r73 r73Var = this;
                Canvas canvas2 = canvas;
                paint.setAlpha(v18.d4);
                float M = (width - cm.M(2.5f)) / 2;
                RectF rectF = r73Var.r;
                rectF.left = M;
                rectF.top = wz8.E(22.0f, height, 2);
                rectF.right = (cm.M(2.5f) + width) / 2;
                rectF.bottom = (cm.M(22.0f) + height) / 2;
                canvas2.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), paint);
                String str = r73Var.f;
                TextPaint textPaint = r73Var.h;
                canvas2.drawText(r73Var.f, (width - textPaint.measureText(str)) / 2.0f, cm.M(14.0f), textPaint);
                return;
            }
            Paint paint2 = this.a;
            r73 r73Var2 = this;
            Canvas canvas3 = canvas;
            r73Var2.a(canvas3, i, f, width, height, i == floor || (i == 0 && floor == -1), (i < floor || (i == 0 && f < 0.0f)) ? paint : paint2);
            int i2 = i;
            if (i2 != 0) {
                int i3 = -i2;
                r73Var2.a(canvas3, i3, f, width, height, i3 == floor + 1, i3 > floor ? paint : paint2);
            }
            i = i2 + 1;
            this = r73Var2;
            canvas = canvas3;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), cm.M(400.0f)), TLObject.FLAG_30), i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        if (actionMasked == 0) {
            this.s = x;
            q73 q73Var = this.w;
            if (q73Var != null) {
                q73Var.e();
                return true;
            }
        } else {
            if (actionMasked == 1 || actionMasked == 3) {
                q73 q73Var2 = this.w;
                if (q73Var2 != null) {
                    q73Var2.c();
                }
                cm.j2(String.format("%.1f°", Float.valueOf(this.n)));
                return true;
            }
            if (actionMasked == 2) {
                float y = cyb.y(this.n, (float) ((((this.s - x) / cm.p) / 3.141592653589793d) / 1.649999976158142d), 45.0f, -45.0f);
                if (Build.VERSION.SDK_INT >= 27) {
                    try {
                        if ((Math.abs(y - 45.0f) < 0.001f && Math.abs(this.n - 45.0f) >= 0.001f) || (Math.abs(y - (-45.0f)) < 0.001f && Math.abs(this.n - (-45.0f)) >= 0.001f)) {
                            performHapticFeedback(3, 1);
                        } else if (Math.floor(this.n / 2.5f) != Math.floor(y / 2.5f)) {
                            cm.Z3(this);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (Math.abs(y - this.n) > 0.001d) {
                    if (Math.abs(y) < 0.05d) {
                        y = 0.0f;
                    }
                    b(y);
                    q73 q73Var3 = this.w;
                    if (q73Var3 != null) {
                        q73Var3.f(this.n);
                    }
                    this.s = x;
                }
            }
        }
        return true;
    }

    public void setAspectLock(boolean z) {
        this.c.setColorFilter(z ? new PorterDuffColorFilter(-11420173, PorterDuff.Mode.MULTIPLY) : null);
    }

    public void setListener(q73 q73Var) {
        this.w = q73Var;
    }

    public void setMirrored(boolean z) {
        this.e.setColorFilter(z ? new PorterDuffColorFilter(j6c.v0(null, j6c.ig, false), PorterDuff.Mode.MULTIPLY) : null);
    }

    public void setRotated(boolean z) {
        this.d.setColorFilter(z ? new PorterDuffColorFilter(j6c.v0(null, j6c.ig, false), PorterDuff.Mode.MULTIPLY) : null);
    }

    public void setFreeform(boolean z) {
    }
}

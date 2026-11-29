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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a53 extends FrameLayout {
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
    public z43 w;

    public a53(Context context) {
        super(context);
        this.r = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setAlpha(op7.d4);
        final byte b = 1;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(style);
        paint2.setColor(-11420173);
        paint2.setAlpha(op7.d4);
        paint2.setAntiAlias(true);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.msg_photo_flip);
        imageView.setBackgroundDrawable(brb.f0(1090519039, 1, -1));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: y43
            public final /* synthetic */ a53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                a53 a53Var = this.b;
                switch (b3) {
                    case 0:
                        z43 z43Var = a53Var.w;
                        if (z43Var != null) {
                            a53Var.setMirrored(z43Var.a());
                            break;
                        }
                        break;
                    case 1:
                        z43 z43Var2 = a53Var.w;
                        if (z43Var2 != null) {
                            z43Var2.b();
                            break;
                        }
                        break;
                    default:
                        z43 z43Var3 = a53Var.w;
                        if (z43Var3 != null) {
                            a53Var.setRotated(z43Var3.d());
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setOnLongClickListener(new zt(this, (byte) 3));
        imageView.setContentDescription(nd6.M0(2131754835, null));
        addView(imageView, dve.e(70, 64, 19));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(R.drawable.msg_photo_cropfix);
        imageView2.setBackgroundDrawable(brb.f0(1090519039, 1, -1));
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: y43
            public final /* synthetic */ a53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                a53 a53Var = this.b;
                switch (b3) {
                    case 0:
                        z43 z43Var = a53Var.w;
                        if (z43Var != null) {
                            a53Var.setMirrored(z43Var.a());
                            break;
                        }
                        break;
                    case 1:
                        z43 z43Var2 = a53Var.w;
                        if (z43Var2 != null) {
                            z43Var2.b();
                            break;
                        }
                        break;
                    default:
                        z43 z43Var3 = a53Var.w;
                        if (z43Var3 != null) {
                            a53Var.setRotated(z43Var3.d());
                            break;
                        }
                        break;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setContentDescription(nd6.M0(2131754918, null));
        addView(imageView2, dve.e(70, 64, 19));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(R.drawable.msg_photo_rotate);
        imageView3.setBackgroundDrawable(brb.f0(1090519039, 1, -1));
        imageView3.setScaleType(scaleType);
        final byte b3 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: y43
            public final /* synthetic */ a53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                a53 a53Var = this.b;
                switch (b32) {
                    case 0:
                        z43 z43Var = a53Var.w;
                        if (z43Var != null) {
                            a53Var.setMirrored(z43Var.a());
                            break;
                        }
                        break;
                    case 1:
                        z43 z43Var2 = a53Var.w;
                        if (z43Var2 != null) {
                            z43Var2.b();
                            break;
                        }
                        break;
                    default:
                        z43 z43Var3 = a53Var.w;
                        if (z43Var3 != null) {
                            a53Var.setRotated(z43Var3.d());
                            break;
                        }
                        break;
                }
            }
        });
        imageView3.setContentDescription(nd6.M0(2131754778, null));
        addView(imageView3, dve.e(70, 64, 21));
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(hm.L(14.0f));
        setWillNotDraw(false);
        b(0.0f);
    }

    public final void a(Canvas canvas, int i, float f, int i2, int i3, boolean z, Paint paint) {
        int L;
        int i4;
        int L2 = (int) ((i2 / 2.0f) - hm.L(70.0f));
        int cos = (i2 / 2) + ((int) (Math.cos(Math.toRadians(90.0f - ((i * 5) + f))) * L2));
        float abs = Math.abs(r8) / L2;
        int min = Math.min(op7.d4, Math.max(0, (int) ((1.0f - (abs * abs)) * 255.0f)));
        if (z) {
            paint = this.b;
        }
        Paint paint2 = paint;
        paint2.setAlpha(min);
        if (z) {
            L = hm.L(16.0f);
            i4 = 4;
        } else {
            L = hm.L(12.0f);
            i4 = 2;
        }
        int i5 = i4 / 2;
        canvas.drawRect(cos - i5, (i3 - L) / 2, cos + i5, (i3 + L) / 2, paint2);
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
                a53 a53Var = this;
                Canvas canvas2 = canvas;
                paint.setAlpha(op7.d4);
                float L = (width - hm.L(2.5f)) / 2;
                RectF rectF = a53Var.r;
                rectF.left = L;
                rectF.top = um8.D(22.0f, height, 2);
                rectF.right = (hm.L(2.5f) + width) / 2;
                rectF.bottom = (hm.L(22.0f) + height) / 2;
                canvas2.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), paint);
                String str = a53Var.f;
                TextPaint textPaint = a53Var.h;
                canvas2.drawText(a53Var.f, (width - textPaint.measureText(str)) / 2.0f, hm.L(14.0f), textPaint);
                return;
            }
            Paint paint2 = this.a;
            a53 a53Var2 = this;
            Canvas canvas3 = canvas;
            a53Var2.a(canvas3, i, f, width, height, i == floor || (i == 0 && floor == -1), (i < floor || (i == 0 && f < 0.0f)) ? paint : paint2);
            int i2 = i;
            if (i2 != 0) {
                int i3 = -i2;
                a53Var2.a(canvas3, i3, f, width, height, i3 == floor + 1, i3 > floor ? paint : paint2);
            }
            i = i2 + 1;
            this = a53Var2;
            canvas = canvas3;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), hm.L(400.0f)), TLObject.FLAG_30), i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        if (actionMasked == 0) {
            this.s = x;
            z43 z43Var = this.w;
            if (z43Var != null) {
                z43Var.e();
                return true;
            }
        } else {
            if (actionMasked == 1 || actionMasked == 3) {
                z43 z43Var2 = this.w;
                if (z43Var2 != null) {
                    z43Var2.c();
                }
                hm.g2(String.format("%.1f°", Float.valueOf(this.n)));
                return true;
            }
            if (actionMasked == 2) {
                float f = yqb.f(this.n, (float) ((((this.s - x) / hm.p) / 3.141592653589793d) / 1.649999976158142d), 45.0f, -45.0f);
                if (Build.VERSION.SDK_INT >= 27) {
                    try {
                        if ((Math.abs(f - 45.0f) < 0.001f && Math.abs(this.n - 45.0f) >= 0.001f) || (Math.abs(f - (-45.0f)) < 0.001f && Math.abs(this.n - (-45.0f)) >= 0.001f)) {
                            performHapticFeedback(3, 1);
                        } else if (Math.floor(this.n / 2.5f) != Math.floor(f / 2.5f)) {
                            hm.W3(this);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (Math.abs(f - this.n) > 0.001d) {
                    if (Math.abs(f) < 0.05d) {
                        f = 0.0f;
                    }
                    b(f);
                    z43 z43Var3 = this.w;
                    if (z43Var3 != null) {
                        z43Var3.f(this.n);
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

    public void setListener(z43 z43Var) {
        this.w = z43Var;
    }

    public void setMirrored(boolean z) {
        this.e.setColorFilter(z ? new PorterDuffColorFilter(brb.w0(null, brb.qg, false), PorterDuff.Mode.MULTIPLY) : null);
    }

    public void setRotated(boolean z) {
        this.d.setColorFilter(z ? new PorterDuffColorFilter(brb.w0(null, brb.qg, false), PorterDuff.Mode.MULTIPLY) : null);
    }

    public void setFreeform(boolean z) {
    }
}

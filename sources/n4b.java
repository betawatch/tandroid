// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n4b extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4b(Context context) {
        super(context);
        this.a = (byte) 0;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, h3f.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, h3f.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    public final void a(int i, CharSequence charSequence, boolean z) {
        ImageView imageView = (ImageView) this.b;
        if (z) {
            bm.O3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.c).setText(charSequence);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 4:
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 4:
                i1d i1dVar = (i1d) this.c;
                if (view != i1dVar.A0 || !i1dVar.G) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(i1dVar.J);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restoreToCount(save);
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 2:
                super.invalidate();
                m7 m7Var = ((w0c) this.c).v0;
                if (m7Var != null) {
                    m7Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 4:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener((nd) this.b);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 4:
                getViewTreeObserver().removeOnPreDrawListener((nd) this.b);
                super.onDetachedFromWindow();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 1:
                int intrinsicHeight = cyb.c3.getIntrinsicHeight();
                cyb.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                cyb.c3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((w0c) obj2).getThemedColor(cyb.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 2:
                int[] iArr = (int[]) obj;
                w0c w0cVar = (w0c) obj2;
                if (!bm.D) {
                    getLocationInWindow(iArr);
                    if (w0cVar.u0.getTranslationY() != iArr[1]) {
                        w0cVar.u0.setTranslationY(-r0);
                        w0cVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < w0cVar.R) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 3:
                canvas.save();
                mvc mvcVar = ((nvc) obj2).b;
                canvas.scale(mvcVar.getScaleX(), mvcVar.getScaleY(), mvcVar.getPivotX() + mvcVar.getLeft(), mvcVar.getPivotY() + mvcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(mvcVar.getLeft() - bm.M(2.0f), mvcVar.getTop() - bm.M(2.0f), bm.M(2.0f) + mvcVar.getRight(), bm.M(2.0f) + mvcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        float f;
        StaticLayout staticLayout;
        float f2;
        switch (this.a) {
            case 0:
                int size = View.MeasureSpec.getSize(i) - bm.M(8.0f);
                TextView textView = (TextView) this.c;
                CharSequence text = textView.getText();
                if (size > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint = new TextPaint(textView.getPaint());
                    textPaint.setTextSize(bm.M(12.0f));
                    float measureText = textPaint.measureText(text, 0, text.length());
                    float f3 = size;
                    if (measureText > f3) {
                        textPaint.setTextSize(bm.M(11.0f));
                        String[] split = text.toString().split("\\s+");
                        int length = split.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                f2 = 12.0f;
                                z = true;
                                i3 = 2;
                                staticLayout = new StaticLayout(text, textPaint, size, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                            } else if (textPaint.measureText(split[i5]) > f3) {
                                staticLayout = null;
                                z = true;
                                f2 = 12.0f;
                                i3 = 2;
                            } else {
                                i5++;
                            }
                        }
                        if (staticLayout == null || staticLayout.getLineCount() > i3) {
                            f = Math.max(8.0f, (f3 * f2) / measureText);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i3;
                            f = 11.0f;
                        }
                    } else {
                        z = true;
                        i3 = 2;
                        i4 = 1;
                        f = 12.0f;
                    }
                    textView.setTextSize(z ? 1 : 0, f);
                    textView.setMaxLines(i4);
                    textView.setSingleLine(i4 == z ? z ? 1 : 0 : false);
                    textView.setLineSpacing(0.0f, i4 == i3 ? 0.85f : 1.0f);
                    if (i4 == i3) {
                        z = false;
                    }
                    textView.setIncludeFontPadding(z);
                    layoutParams.topMargin = bm.M(i4 == i3 ? 29.0f : 35.0f);
                    ((FrameLayout.LayoutParams) ((ImageView) this.b).getLayoutParams()).topMargin = bm.M(i4 == i3 ? 4.0f : 8.0f);
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4b(i1d i1dVar, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = i1dVar;
        this.b = new nd(this, (byte) 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4b(w0c w0cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 2:
                this.c = w0cVar;
                super(context);
                this.b = new int[2];
                break;
            default:
                this.c = w0cVar;
                this.b = new Paint();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4b(nvc nvcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 3;
        this.c = nvcVar;
        this.b = drawable;
    }
}

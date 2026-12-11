// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class avb extends FrameLayout {
    public byte E;
    public boolean F;
    public int G;
    public Paint H;
    public boolean I;
    public final ewb a;
    public final TextView b;
    public final io c;
    public final ca9 d;
    public lf0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public avb(int i, ewb ewbVar, Context context) {
        super(context);
        boolean z = o21.a;
        this.I = false;
        this.a = ewbVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        zr8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((jh6.a0 ? 5 : 3) | 16);
        hxb.X(textView, jwb.G6, ewbVar);
        addView(textView, b1f.d(-1, -1.0f, (jh6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        io ioVar = new io(context, true, true, !jh6.a0);
        this.c = ioVar;
        ioVar.b(0.55f, 320L, r63.h);
        ioVar.setTextSize(am.M(16.0f));
        ioVar.setGravity((jh6.a0 ? 3 : 5) | 16);
        hxb.U(ioVar, jwb.I6, ewbVar);
        addView(ioVar, b1f.d(-2, -1.0f, (jh6.a0 ? 3 : 5) | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        ca9 ca9Var = new ca9(context);
        this.d = ca9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ca9Var.setScaleType(scaleType);
        int i2 = jwb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(ca9Var, i2, ewbVar, mode);
        ca9Var.setVisibility(8);
        addView(ca9Var, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(scaleType);
        imageView.setVisibility(4);
        hxb.s(imageView, i2, ewbVar, mode);
        addView(imageView, b1f.d(-2, -2.0f, (jh6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        setEnabled(z);
        ImageView imageView = this.f;
        io ioVar = this.c;
        TextView textView = this.b;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", z ? 1.0f : 0.5f));
            if (ioVar.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(ioVar, "alpha", z ? 1.0f : 0.5f));
            }
            if (imageView.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(imageView, "alpha", z ? 1.0f : 0.5f));
                return;
            }
            return;
        }
        textView.setAlpha(z ? 1.0f : 0.5f);
        if (ioVar.getVisibility() == 0) {
            ioVar.setAlpha(z ? 1.0f : 0.5f);
        }
        if (imageView.getVisibility() == 0) {
            imageView.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.setText(charSequence);
        this.c.setVisibility(4);
        this.f.setVisibility(4);
        this.h = z;
        setWillNotDraw(!z);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.b.setText(charSequence);
        this.f.setVisibility(4);
        io ioVar = this.c;
        if (charSequence2 != null) {
            ioVar.c(charSequence2, z, true);
            ioVar.setVisibility(0);
        } else {
            ioVar.setVisibility(4);
        }
        this.h = z2;
        setWillNotDraw(!z2);
        requestLayout();
    }

    public final void d() {
        int i = jh6.a0 ? 5 : 3;
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        int i2 = (jh6.a0 ? 5 : 3) | 48;
        float f = this.s;
        addView(textView, b1f.d(-1, -1.0f, i2, f, 0.0f, f, 0.0f));
        int i3 = jh6.a0 ? 3 : 5;
        io ioVar = this.c;
        ioVar.setGravity(i3 | 16);
        removeView(ioVar);
        addView(ioVar, b1f.d(-2, -1.0f, (jh6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        addView(view, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        addView(view2, b1f.d(-2, -2.0f, (jh6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.r || this.y != 0.0f) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setColor(jwb.w0(jwb.O5, this.a));
            }
            boolean z = this.w;
            float f2 = this.x;
            if (z) {
                f = f2 + 0.016f;
                this.x = f;
                if (f > 1.0f) {
                    this.x = 1.0f;
                    this.w = false;
                    f = 1.0f;
                }
            } else {
                f = f2 - 0.016f;
                this.x = f;
                if (f < 0.0f) {
                    this.x = 0.0f;
                    this.w = true;
                    f = 0.0f;
                }
            }
            int i = this.G;
            if (i > 0) {
                this.G = i - 15;
            } else {
                boolean z2 = this.r;
                float f3 = this.y;
                if (z2) {
                    if (f3 != 1.0f) {
                        float f4 = f3 + 0.10666667f;
                        this.y = f4;
                        if (f4 > 1.0f) {
                            this.y = 1.0f;
                        }
                    }
                } else if (f3 != 0.0f) {
                    float f5 = f3 - 0.10666667f;
                    this.y = f5;
                    if (f5 < 0.0f) {
                        this.y = 0.0f;
                    }
                }
            }
            this.H.setAlpha((int) (((f * 0.4f) + 0.6f) * this.y * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = am.P;
            int measuredWidth = getMeasuredWidth();
            float f6 = this.s;
            rectF.set((measuredWidth - am.M(f6)) - am.M(this.E), measuredHeight - am.M(3.0f), getMeasuredWidth() - am.M(f6), am.M(3.0f) + measuredHeight);
            if (jh6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, am.M(3.0f), am.M(3.0f), this.H);
            invalidate();
        }
        this.c.setAlpha(1.0f - this.y);
        super.dispatchDraw(canvas);
        if (this.h) {
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(this.d.getVisibility() == 0 ? 58.0f : 20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? r0 : 0), getMeasuredHeight() - 1, jwb.j0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public lf0 getValueBackupImageView() {
        if (this.e == null) {
            lf0 lf0Var = new lf0(getContext());
            this.e = lf0Var;
            float f = this.s - 4;
            addView(lf0Var, b1f.d(24, 24.0f, (jh6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public io getValueTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lf0 lf0Var = this.e;
        if (lf0Var == null || lf0Var.getImageReceiver() == null || !(this.e.getImageReceiver().t() instanceof pm)) {
            return;
        }
        ((pm) this.e.getImageReceiver().t()).o(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        io ioVar = this.c;
        if (ioVar == null || ioVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) ioVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.F || getParent() == null) {
            return;
        }
        this.G = (int) ((getTop() / ((View) getParent()).getMeasuredHeight()) * 150.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - am.M(34.0f);
        int i3 = this.I ? measuredWidth : measuredWidth / 2;
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
        ca9 ca9Var = this.d;
        if (ca9Var.getVisibility() == 0) {
            ca9Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            if (this.I) {
                i3 = zr8.D(8.0f, ca9Var.getMeasuredWidth(), i3);
            }
        }
        lf0 lf0Var = this.e;
        if (lf0Var != null) {
            lf0Var.measure(View.MeasureSpec.makeMeasureSpec(lf0Var.getLayoutParams().height, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, TLObject.FLAG_30));
            if (this.I) {
                i3 = zr8.D(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        io ioVar = this.c;
        if (ioVar.getVisibility() == 0) {
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = this.I ? zr8.D(8.0f, ioVar.getMeasuredWidth(), i3) : (measuredWidth - ioVar.getMeasuredWidth()) - am.M(8.0f);
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = jh6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = ioVar.getMeasuredWidth() + am.M(i4);
                } else {
                    marginLayoutParams.rightMargin = ioVar.getMeasuredWidth() + am.M(i4);
                }
            }
        }
        this.b.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
    }

    public void setBetterLayout(boolean z) {
        this.I = z;
    }

    public void setCanDisable(boolean z) {
        this.n = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        float f = 1.0f;
        this.b.setAlpha((z || !this.n) ? 1.0f : 0.5f);
        io ioVar = this.c;
        if (ioVar.getVisibility() == 0) {
            ioVar.setAlpha((z || !this.n) ? 1.0f : 0.5f);
        }
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            if (!z && this.n) {
                f = 0.5f;
            }
            imageView.setAlpha(f);
        }
    }

    public void setIcon(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        ca9 ca9Var = this.d;
        if (i == 0) {
            ca9Var.setVisibility(8);
            boolean z = jh6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = am.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = am.M(f);
                return;
            }
        }
        ca9Var.setImageResource(i);
        hxb.s(ca9Var, jwb.m6, this.a, PorterDuff.Mode.MULTIPLY);
        ca9Var.setBackground(null);
        ca9Var.setVisibility(0);
        if (jh6.a0) {
            marginLayoutParams.rightMargin = am.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = am.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        hxb.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        io ioVar = this.c;
        hxb.q(ioVar);
        ioVar.setTextColor(i);
    }

    public avb(Context context) {
        this(0, null, context);
    }

    public avb(Context context, ewb ewbVar) {
        this(0, ewbVar, context);
    }
}

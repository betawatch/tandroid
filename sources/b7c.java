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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b7c extends FrameLayout {
    public byte H;
    public boolean I;
    public int J;
    public Paint K;
    public boolean L;
    public final h8c a;
    public final TextView b;
    public final kp c;
    public final yj9 d;
    public yg0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public b7c(int i, h8c h8cVar, Context context) {
        super(context);
        boolean z = g41.a;
        this.L = false;
        this.a = h8cVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        j19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((xo6.a0 ? 5 : 3) | 16);
        n9c.X(textView, l8c.A6, h8cVar);
        addView(textView, mgf.d(-1, -1.0f, (xo6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        kp kpVar = new kp(context, true, true, !xo6.a0);
        this.c = kpVar;
        kpVar.b(0.55f, 320L, m93.h);
        kpVar.setTextSize(cn.M(16.0f));
        kpVar.setGravity((xo6.a0 ? 3 : 5) | 16);
        n9c.U(kpVar, l8c.C6, h8cVar);
        addView(kpVar, mgf.d(-2, -1.0f, (xo6.a0 ? 3 : 5) | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        yj9 yj9Var = new yj9(context);
        this.d = yj9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        yj9Var.setScaleType(scaleType);
        int i2 = l8c.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(yj9Var, i2, h8cVar, mode);
        yj9Var.setVisibility(8);
        addView(yj9Var, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(scaleType);
        imageView.setVisibility(4);
        n9c.s(imageView, i2, h8cVar, mode);
        addView(imageView, mgf.d(-2, -2.0f, (xo6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        setEnabled(z);
        ImageView imageView = this.f;
        kp kpVar = this.c;
        TextView textView = this.b;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", z ? 1.0f : 0.5f));
            if (kpVar.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(kpVar, "alpha", z ? 1.0f : 0.5f));
            }
            if (imageView.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(imageView, "alpha", z ? 1.0f : 0.5f));
                return;
            }
            return;
        }
        textView.setAlpha(z ? 1.0f : 0.5f);
        if (kpVar.getVisibility() == 0) {
            kpVar.setAlpha(z ? 1.0f : 0.5f);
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
        kp kpVar = this.c;
        if (charSequence2 != null) {
            kpVar.c(charSequence2, z, true);
            kpVar.setVisibility(0);
        } else {
            kpVar.setVisibility(4);
        }
        this.h = z2;
        setWillNotDraw(!z2);
        requestLayout();
    }

    public final void d() {
        int i = xo6.a0 ? 5 : 3;
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        int i2 = (xo6.a0 ? 5 : 3) | 48;
        float f = this.s;
        addView(textView, mgf.d(-1, -1.0f, i2, f, 0.0f, f, 0.0f));
        int i3 = xo6.a0 ? 3 : 5;
        kp kpVar = this.c;
        kpVar.setGravity(i3 | 16);
        removeView(kpVar);
        addView(kpVar, mgf.d(-2, -1.0f, (xo6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        addView(view, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        addView(view2, mgf.d(-2, -2.0f, (xo6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.r || this.y != 0.0f) {
            if (this.K == null) {
                Paint paint = new Paint(1);
                this.K = paint;
                paint.setColor(l8c.u0(l8c.I5, this.a));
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
            int i = this.J;
            if (i > 0) {
                this.J = i - 15;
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
            this.K.setAlpha((int) (((f * 0.4f) + 0.6f) * this.y * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = cn.P;
            int measuredWidth = getMeasuredWidth();
            float f6 = this.s;
            rectF.set((measuredWidth - cn.M(f6)) - cn.M(this.H), measuredHeight - cn.M(3.0f), getMeasuredWidth() - cn.M(f6), cn.M(3.0f) + measuredHeight);
            if (xo6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), this.K);
            invalidate();
        }
        this.c.setAlpha(1.0f - this.y);
        super.dispatchDraw(canvas);
        if (this.h) {
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(this.d.getVisibility() == 0 ? 58.0f : 20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? r0 : 0), getMeasuredHeight() - 1, l8c.h0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public yg0 getValueBackupImageView() {
        if (this.e == null) {
            yg0 yg0Var = new yg0(getContext());
            this.e = yg0Var;
            float f = this.s - 4;
            addView(yg0Var, mgf.d(24, 24.0f, (xo6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public kp getValueTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yg0 yg0Var = this.e;
        if (yg0Var == null || yg0Var.getImageReceiver() == null || !(this.e.getImageReceiver().s() instanceof rn)) {
            return;
        }
        ((rn) this.e.getImageReceiver().s()).o(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        kp kpVar = this.c;
        if (kpVar == null || kpVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) kpVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.I || getParent() == null) {
            return;
        }
        this.J = (int) ((getTop() / ((View) getParent()).getMeasuredHeight()) * 150.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cn.M(34.0f);
        int i3 = this.L ? measuredWidth : measuredWidth / 2;
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
        yj9 yj9Var = this.d;
        if (yj9Var.getVisibility() == 0) {
            yj9Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            if (this.L) {
                i3 = j19.C(8.0f, yj9Var.getMeasuredWidth(), i3);
            }
        }
        yg0 yg0Var = this.e;
        if (yg0Var != null) {
            yg0Var.measure(View.MeasureSpec.makeMeasureSpec(yg0Var.getLayoutParams().height, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, TLObject.FLAG_30));
            if (this.L) {
                i3 = j19.C(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        kp kpVar = this.c;
        if (kpVar.getVisibility() == 0) {
            kpVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = this.L ? j19.C(8.0f, kpVar.getMeasuredWidth(), i3) : (measuredWidth - kpVar.getMeasuredWidth()) - cn.M(8.0f);
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = xo6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = kpVar.getMeasuredWidth() + cn.M(i4);
                } else {
                    marginLayoutParams.rightMargin = kpVar.getMeasuredWidth() + cn.M(i4);
                }
            }
        }
        this.b.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
    }

    public void setBetterLayout(boolean z) {
        this.L = z;
    }

    public void setCanDisable(boolean z) {
        this.n = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        float f = 1.0f;
        this.b.setAlpha((z || !this.n) ? 1.0f : 0.5f);
        kp kpVar = this.c;
        if (kpVar.getVisibility() == 0) {
            kpVar.setAlpha((z || !this.n) ? 1.0f : 0.5f);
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
        yj9 yj9Var = this.d;
        if (i == 0) {
            yj9Var.setVisibility(8);
            boolean z = xo6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = cn.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = cn.M(f);
                return;
            }
        }
        yj9Var.setImageResource(i);
        n9c.s(yj9Var, l8c.g6, this.a, PorterDuff.Mode.MULTIPLY);
        yj9Var.setBackground(null);
        yj9Var.setVisibility(0);
        if (xo6.a0) {
            marginLayoutParams.rightMargin = cn.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = cn.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        n9c.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        kp kpVar = this.c;
        n9c.q(kpVar);
        kpVar.setTextColor(i);
    }

    public b7c(Context context) {
        this(0, null, context);
    }

    public b7c(Context context, h8c h8cVar) {
        this(0, h8cVar, context);
    }
}

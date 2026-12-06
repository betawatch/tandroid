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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class iub extends FrameLayout {
    public byte E;
    public boolean F;
    public int G;
    public Paint H;
    public boolean I;
    public final nvb a;
    public final TextView b;
    public final ao c;
    public final g99 d;
    public gf0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public iub(int i, nvb nvbVar, Context context) {
        super(context);
        boolean z = j21.a;
        this.I = false;
        this.a = nvbVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        er8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((fg6.a0 ? 5 : 3) | 16);
        qwb.X(textView, svb.G6, nvbVar);
        addView(textView, n0f.d(-1, -1.0f, (fg6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        ao aoVar = new ao(context, true, true, !fg6.a0);
        this.c = aoVar;
        aoVar.b(0.55f, 320L, n63.h);
        aoVar.setTextSize(ul.M(16.0f));
        aoVar.setGravity((fg6.a0 ? 3 : 5) | 16);
        qwb.U(aoVar, svb.I6, nvbVar);
        addView(aoVar, n0f.d(-2, -1.0f, (fg6.a0 ? 3 : 5) | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        g99 g99Var = new g99(context);
        this.d = g99Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        g99Var.setScaleType(scaleType);
        int i2 = svb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(g99Var, i2, nvbVar, mode);
        g99Var.setVisibility(8);
        addView(g99Var, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(scaleType);
        imageView.setVisibility(4);
        qwb.s(imageView, i2, nvbVar, mode);
        addView(imageView, n0f.d(-2, -2.0f, (fg6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        setEnabled(z);
        ImageView imageView = this.f;
        ao aoVar = this.c;
        TextView textView = this.b;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", z ? 1.0f : 0.5f));
            if (aoVar.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(aoVar, "alpha", z ? 1.0f : 0.5f));
            }
            if (imageView.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(imageView, "alpha", z ? 1.0f : 0.5f));
                return;
            }
            return;
        }
        textView.setAlpha(z ? 1.0f : 0.5f);
        if (aoVar.getVisibility() == 0) {
            aoVar.setAlpha(z ? 1.0f : 0.5f);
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
        ao aoVar = this.c;
        if (charSequence2 != null) {
            aoVar.c(charSequence2, z, true);
            aoVar.setVisibility(0);
        } else {
            aoVar.setVisibility(4);
        }
        this.h = z2;
        setWillNotDraw(!z2);
        requestLayout();
    }

    public final void d() {
        int i = fg6.a0 ? 5 : 3;
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        int i2 = (fg6.a0 ? 5 : 3) | 48;
        float f = this.s;
        addView(textView, n0f.d(-1, -1.0f, i2, f, 0.0f, f, 0.0f));
        int i3 = fg6.a0 ? 3 : 5;
        ao aoVar = this.c;
        aoVar.setGravity(i3 | 16);
        removeView(aoVar);
        addView(aoVar, n0f.d(-2, -1.0f, (fg6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        addView(view, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        addView(view2, n0f.d(-2, -2.0f, (fg6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.r || this.y != 0.0f) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setColor(svb.w0(svb.O5, this.a));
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
            RectF rectF = ul.P;
            int measuredWidth = getMeasuredWidth();
            float f6 = this.s;
            rectF.set((measuredWidth - ul.M(f6)) - ul.M(this.E), measuredHeight - ul.M(3.0f), getMeasuredWidth() - ul.M(f6), ul.M(3.0f) + measuredHeight);
            if (fg6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, ul.M(3.0f), ul.M(3.0f), this.H);
            invalidate();
        }
        this.c.setAlpha(1.0f - this.y);
        super.dispatchDraw(canvas);
        if (this.h) {
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(this.d.getVisibility() == 0 ? 58.0f : 20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? r0 : 0), getMeasuredHeight() - 1, svb.j0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public gf0 getValueBackupImageView() {
        if (this.e == null) {
            gf0 gf0Var = new gf0(getContext());
            this.e = gf0Var;
            float f = this.s - 4;
            addView(gf0Var, n0f.d(24, 24.0f, (fg6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public ao getValueTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gf0 gf0Var = this.e;
        if (gf0Var == null || gf0Var.getImageReceiver() == null || !(this.e.getImageReceiver().t() instanceof jm)) {
            return;
        }
        ((jm) this.e.getImageReceiver().t()).o(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        ao aoVar = this.c;
        if (aoVar == null || aoVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) aoVar.getText());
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - ul.M(34.0f);
        int i3 = this.I ? measuredWidth : measuredWidth / 2;
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
        g99 g99Var = this.d;
        if (g99Var.getVisibility() == 0) {
            g99Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            if (this.I) {
                i3 = er8.D(8.0f, g99Var.getMeasuredWidth(), i3);
            }
        }
        gf0 gf0Var = this.e;
        if (gf0Var != null) {
            gf0Var.measure(View.MeasureSpec.makeMeasureSpec(gf0Var.getLayoutParams().height, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, TLObject.FLAG_30));
            if (this.I) {
                i3 = er8.D(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        ao aoVar = this.c;
        if (aoVar.getVisibility() == 0) {
            aoVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = this.I ? er8.D(8.0f, aoVar.getMeasuredWidth(), i3) : (measuredWidth - aoVar.getMeasuredWidth()) - ul.M(8.0f);
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = fg6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = aoVar.getMeasuredWidth() + ul.M(i4);
                } else {
                    marginLayoutParams.rightMargin = aoVar.getMeasuredWidth() + ul.M(i4);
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
        ao aoVar = this.c;
        if (aoVar.getVisibility() == 0) {
            aoVar.setAlpha((z || !this.n) ? 1.0f : 0.5f);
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
        g99 g99Var = this.d;
        if (i == 0) {
            g99Var.setVisibility(8);
            boolean z = fg6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = ul.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = ul.M(f);
                return;
            }
        }
        g99Var.setImageResource(i);
        qwb.s(g99Var, svb.m6, this.a, PorterDuff.Mode.MULTIPLY);
        g99Var.setBackground(null);
        g99Var.setVisibility(0);
        if (fg6.a0) {
            marginLayoutParams.rightMargin = ul.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = ul.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        qwb.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        ao aoVar = this.c;
        qwb.q(aoVar);
        aoVar.setTextColor(i);
    }

    public iub(Context context) {
        this(0, null, context);
    }

    public iub(Context context, nvb nvbVar) {
        this(0, nvbVar, context);
    }
}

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tte extends FrameLayout {
    public byte H;
    public boolean I;
    public int J;
    public Paint K;
    public boolean L;
    public final ave a;
    public final TextView b;
    public final xo c;
    public final p39 d;
    public vf0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public tte(int i, ave aveVar, Context context) {
        super(context);
        boolean z = i21.a;
        this.L = false;
        this.a = aveVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        qm8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((md6.a0 ? 5 : 3) | 16);
        fwe.X(textView, eve.A6, aveVar);
        addView(textView, f2i.d(-1, -1.0f, (md6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        xo xoVar = new xo(context, true, true, !md6.a0);
        this.c = xoVar;
        xoVar.b(0.55f, 320L, q33.h);
        xoVar.setTextSize(pm.M(16.0f));
        xoVar.setGravity((md6.a0 ? 3 : 5) | 16);
        fwe.U(xoVar, eve.C6, aveVar);
        addView(xoVar, f2i.d(-2, -1.0f, (md6.a0 ? 3 : 5) | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        p39 p39Var = new p39(context);
        this.d = p39Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        p39Var.setScaleType(scaleType);
        int i2 = eve.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.s(p39Var, i2, aveVar, mode);
        p39Var.setVisibility(8);
        addView(p39Var, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(scaleType);
        imageView.setVisibility(4);
        fwe.s(imageView, i2, aveVar, mode);
        addView(imageView, f2i.d(-2, -2.0f, (md6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        setEnabled(z);
        ImageView imageView = this.f;
        xo xoVar = this.c;
        TextView textView = this.b;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", z ? 1.0f : 0.5f));
            if (xoVar.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(xoVar, "alpha", z ? 1.0f : 0.5f));
            }
            if (imageView.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(imageView, "alpha", z ? 1.0f : 0.5f));
                return;
            }
            return;
        }
        textView.setAlpha(z ? 1.0f : 0.5f);
        if (xoVar.getVisibility() == 0) {
            xoVar.setAlpha(z ? 1.0f : 0.5f);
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
        xo xoVar = this.c;
        if (charSequence2 != null) {
            xoVar.c(charSequence2, z, true);
            xoVar.setVisibility(0);
        } else {
            xoVar.setVisibility(4);
        }
        this.h = z2;
        setWillNotDraw(!z2);
        requestLayout();
    }

    public final void d() {
        int i = md6.a0 ? 5 : 3;
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        int i2 = (md6.a0 ? 5 : 3) | 48;
        float f = this.s;
        addView(textView, f2i.d(-1, -1.0f, i2, f, 0.0f, f, 0.0f));
        int i3 = md6.a0 ? 3 : 5;
        xo xoVar = this.c;
        xoVar.setGravity(i3 | 16);
        removeView(xoVar);
        addView(xoVar, f2i.d(-2, -1.0f, (md6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        addView(view, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        addView(view2, f2i.d(-2, -2.0f, (md6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.r || this.y != 0.0f) {
            if (this.K == null) {
                Paint paint = new Paint(1);
                this.K = paint;
                paint.setColor(eve.u0(eve.I5, this.a));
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
            RectF rectF = pm.P;
            int measuredWidth = getMeasuredWidth();
            float f6 = this.s;
            rectF.set((measuredWidth - pm.M(f6)) - pm.M(this.H), measuredHeight - pm.M(3.0f), getMeasuredWidth() - pm.M(f6), pm.M(3.0f) + measuredHeight);
            if (md6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), this.K);
            invalidate();
        }
        this.c.setAlpha(1.0f - this.y);
        super.dispatchDraw(canvas);
        if (this.h) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(this.d.getVisibility() == 0 ? 58.0f : 20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? r0 : 0), getMeasuredHeight() - 1, eve.h0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public vf0 getValueBackupImageView() {
        if (this.e == null) {
            vf0 vf0Var = new vf0(getContext());
            this.e = vf0Var;
            float f = this.s - 4;
            addView(vf0Var, f2i.d(24, 24.0f, (md6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public xo getValueTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vf0 vf0Var = this.e;
        if (vf0Var == null || vf0Var.getImageReceiver() == null || !(this.e.getImageReceiver().s() instanceof en)) {
            return;
        }
        ((en) this.e.getImageReceiver().s()).o(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        xo xoVar = this.c;
        if (xoVar == null || xoVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) xoVar.getText());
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - pm.M(34.0f);
        int i3 = this.L ? measuredWidth : measuredWidth / 2;
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
        p39 p39Var = this.d;
        if (p39Var.getVisibility() == 0) {
            p39Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            if (this.L) {
                i3 = qm8.C(8.0f, p39Var.getMeasuredWidth(), i3);
            }
        }
        vf0 vf0Var = this.e;
        if (vf0Var != null) {
            vf0Var.measure(View.MeasureSpec.makeMeasureSpec(vf0Var.getLayoutParams().height, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, TLObject.FLAG_30));
            if (this.L) {
                i3 = qm8.C(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        xo xoVar = this.c;
        if (xoVar.getVisibility() == 0) {
            xoVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = this.L ? qm8.C(8.0f, xoVar.getMeasuredWidth(), i3) : (measuredWidth - xoVar.getMeasuredWidth()) - pm.M(8.0f);
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = md6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = xoVar.getMeasuredWidth() + pm.M(i4);
                } else {
                    marginLayoutParams.rightMargin = xoVar.getMeasuredWidth() + pm.M(i4);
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
        xo xoVar = this.c;
        if (xoVar.getVisibility() == 0) {
            xoVar.setAlpha((z || !this.n) ? 1.0f : 0.5f);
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
        p39 p39Var = this.d;
        if (i == 0) {
            p39Var.setVisibility(8);
            boolean z = md6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = pm.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = pm.M(f);
                return;
            }
        }
        p39Var.setImageResource(i);
        fwe.s(p39Var, eve.g6, this.a, PorterDuff.Mode.MULTIPLY);
        p39Var.setBackground(null);
        p39Var.setVisibility(0);
        if (md6.a0) {
            marginLayoutParams.rightMargin = pm.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = pm.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        fwe.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        xo xoVar = this.c;
        fwe.q(xoVar);
        xoVar.setTextColor(i);
    }

    public tte(Context context) {
        this(0, null, context);
    }

    public tte(Context context, ave aveVar) {
        this(0, aveVar, context);
    }
}

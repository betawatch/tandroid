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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rpb extends FrameLayout {
    public byte E;
    public boolean F;
    public int G;
    public Paint H;
    public boolean I;
    public final wqb a;
    public final TextView b;
    public final jo c;
    public final t49 d;
    public df0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public rpb(int i, wqb wqbVar, Context context) {
        super(context);
        boolean z = f21.a;
        this.I = false;
        this.a = wqbVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        um8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((nd6.a0 ? 5 : 3) | 16);
        asb.X(textView, brb.G6, wqbVar);
        addView(textView, dve.d(-1, -1.0f, (nd6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        jo joVar = new jo(context, true, true, !nd6.a0);
        this.c = joVar;
        joVar.b(0.55f, 320L, r53.h);
        joVar.setTextSize(hm.L(16.0f));
        joVar.setGravity((nd6.a0 ? 3 : 5) | 16);
        asb.U(joVar, brb.I6, wqbVar);
        addView(joVar, dve.d(-2, -1.0f, (nd6.a0 ? 3 : 5) | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        t49 t49Var = new t49(context);
        this.d = t49Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        t49Var.setScaleType(scaleType);
        int i2 = brb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(t49Var, i2, wqbVar, mode);
        t49Var.setVisibility(8);
        addView(t49Var, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(scaleType);
        imageView.setVisibility(4);
        asb.s(imageView, i2, wqbVar, mode);
        addView(imageView, dve.d(-2, -2.0f, (nd6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        setEnabled(z);
        ImageView imageView = this.f;
        jo joVar = this.c;
        TextView textView = this.b;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", z ? 1.0f : 0.5f));
            if (joVar.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(joVar, "alpha", z ? 1.0f : 0.5f));
            }
            if (imageView.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(imageView, "alpha", z ? 1.0f : 0.5f));
                return;
            }
            return;
        }
        textView.setAlpha(z ? 1.0f : 0.5f);
        if (joVar.getVisibility() == 0) {
            joVar.setAlpha(z ? 1.0f : 0.5f);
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
        jo joVar = this.c;
        if (charSequence2 != null) {
            joVar.c(charSequence2, z, true);
            joVar.setVisibility(0);
        } else {
            joVar.setVisibility(4);
        }
        this.h = z2;
        setWillNotDraw(!z2);
        requestLayout();
    }

    public final void d() {
        int i = nd6.a0 ? 5 : 3;
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        int i2 = (nd6.a0 ? 5 : 3) | 48;
        float f = this.s;
        addView(textView, dve.d(-1, -1.0f, i2, f, 0.0f, f, 0.0f));
        int i3 = nd6.a0 ? 3 : 5;
        jo joVar = this.c;
        joVar.setGravity(i3 | 16);
        removeView(joVar);
        addView(joVar, dve.d(-2, -1.0f, (nd6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        addView(view, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        addView(view2, dve.d(-2, -2.0f, (nd6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.r || this.y != 0.0f) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setColor(brb.v0(brb.O5, this.a));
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
            RectF rectF = hm.P;
            int measuredWidth = getMeasuredWidth();
            float f6 = this.s;
            rectF.set((measuredWidth - hm.L(f6)) - hm.L(this.E), measuredHeight - hm.L(3.0f), getMeasuredWidth() - hm.L(f6), hm.L(3.0f) + measuredHeight);
            if (nd6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), this.H);
            invalidate();
        }
        this.c.setAlpha(1.0f - this.y);
        super.dispatchDraw(canvas);
        if (this.h) {
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(this.d.getVisibility() == 0 ? 58.0f : 20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? r0 : 0), getMeasuredHeight() - 1, brb.j0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public df0 getValueBackupImageView() {
        if (this.e == null) {
            df0 df0Var = new df0(getContext());
            this.e = df0Var;
            float f = this.s - 4;
            addView(df0Var, dve.d(24, 24.0f, (nd6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public jo getValueTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        df0 df0Var = this.e;
        if (df0Var == null || df0Var.getImageReceiver() == null || !(this.e.getImageReceiver().t() instanceof wm)) {
            return;
        }
        ((wm) this.e.getImageReceiver().t()).o(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        jo joVar = this.c;
        if (joVar == null || joVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) joVar.getText());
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - hm.L(34.0f);
        int i3 = this.I ? measuredWidth : measuredWidth / 2;
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
        t49 t49Var = this.d;
        if (t49Var.getVisibility() == 0) {
            t49Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            if (this.I) {
                i3 = um8.B(8.0f, t49Var.getMeasuredWidth(), i3);
            }
        }
        df0 df0Var = this.e;
        if (df0Var != null) {
            df0Var.measure(View.MeasureSpec.makeMeasureSpec(df0Var.getLayoutParams().height, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, TLObject.FLAG_30));
            if (this.I) {
                i3 = um8.B(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        jo joVar = this.c;
        if (joVar.getVisibility() == 0) {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = this.I ? um8.B(8.0f, joVar.getMeasuredWidth(), i3) : (measuredWidth - joVar.getMeasuredWidth()) - hm.L(8.0f);
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = nd6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = joVar.getMeasuredWidth() + hm.L(i4);
                } else {
                    marginLayoutParams.rightMargin = joVar.getMeasuredWidth() + hm.L(i4);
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
        jo joVar = this.c;
        if (joVar.getVisibility() == 0) {
            joVar.setAlpha((z || !this.n) ? 1.0f : 0.5f);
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
        t49 t49Var = this.d;
        if (i == 0) {
            t49Var.setVisibility(8);
            boolean z = nd6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = hm.L(f);
                return;
            } else {
                marginLayoutParams.leftMargin = hm.L(f);
                return;
            }
        }
        t49Var.setImageResource(i);
        asb.s(t49Var, brb.m6, this.a, PorterDuff.Mode.MULTIPLY);
        t49Var.setBackground(null);
        t49Var.setVisibility(0);
        if (nd6.a0) {
            marginLayoutParams.rightMargin = hm.L(58.0f);
        } else {
            marginLayoutParams.leftMargin = hm.L(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        asb.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        jo joVar = this.c;
        asb.q(joVar);
        joVar.setTextColor(i);
    }

    public rpb(Context context) {
        this(0, null, context);
    }

    public rpb(Context context, wqb wqbVar) {
        this(0, wqbVar, context);
    }
}

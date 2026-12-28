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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rhe extends FrameLayout {
    public byte H;
    public boolean I;
    public int J;
    public Paint K;
    public boolean L;
    public final wie a;
    public final TextView b;
    public final vo c;
    public final sa9 d;
    public cg0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public rhe(int i, wie wieVar, Context context) {
        super(context);
        boolean z = y21.a;
        this.L = false;
        this.a = wieVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        vs8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        cke.X(textView, aje.A6, wieVar);
        addView(textView, nqh.d(-1, -1.0f, (ki6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        vo voVar = new vo(context, true, true, !ki6.a0);
        this.c = voVar;
        voVar.b(0.55f, 320L, h63.h);
        voVar.setTextSize(nm.M(16.0f));
        voVar.setGravity((ki6.a0 ? 3 : 5) | 16);
        cke.U(voVar, aje.C6, wieVar);
        addView(voVar, nqh.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        sa9 sa9Var = new sa9(context);
        this.d = sa9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        sa9Var.setScaleType(scaleType);
        int i2 = aje.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(sa9Var, i2, wieVar, mode);
        sa9Var.setVisibility(8);
        addView(sa9Var, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(scaleType);
        imageView.setVisibility(4);
        cke.s(imageView, i2, wieVar, mode);
        addView(imageView, nqh.d(-2, -2.0f, (ki6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        setEnabled(z);
        ImageView imageView = this.f;
        vo voVar = this.c;
        TextView textView = this.b;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", z ? 1.0f : 0.5f));
            if (voVar.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(voVar, "alpha", z ? 1.0f : 0.5f));
            }
            if (imageView.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(imageView, "alpha", z ? 1.0f : 0.5f));
                return;
            }
            return;
        }
        textView.setAlpha(z ? 1.0f : 0.5f);
        if (voVar.getVisibility() == 0) {
            voVar.setAlpha(z ? 1.0f : 0.5f);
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
        vo voVar = this.c;
        if (charSequence2 != null) {
            voVar.c(charSequence2, z, true);
            voVar.setVisibility(0);
        } else {
            voVar.setVisibility(4);
        }
        this.h = z2;
        setWillNotDraw(!z2);
        requestLayout();
    }

    public final void d() {
        int i = ki6.a0 ? 5 : 3;
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        int i2 = (ki6.a0 ? 5 : 3) | 48;
        float f = this.s;
        addView(textView, nqh.d(-1, -1.0f, i2, f, 0.0f, f, 0.0f));
        int i3 = ki6.a0 ? 3 : 5;
        vo voVar = this.c;
        voVar.setGravity(i3 | 16);
        removeView(voVar);
        addView(voVar, nqh.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        addView(view, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        addView(view2, nqh.d(-2, -2.0f, (ki6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.r || this.y != 0.0f) {
            if (this.K == null) {
                Paint paint = new Paint(1);
                this.K = paint;
                paint.setColor(aje.u0(aje.I5, this.a));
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
            RectF rectF = nm.P;
            int measuredWidth = getMeasuredWidth();
            float f6 = this.s;
            rectF.set((measuredWidth - nm.M(f6)) - nm.M(this.H), measuredHeight - nm.M(3.0f), getMeasuredWidth() - nm.M(f6), nm.M(3.0f) + measuredHeight);
            if (ki6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, nm.M(3.0f), nm.M(3.0f), this.K);
            invalidate();
        }
        this.c.setAlpha(1.0f - this.y);
        super.dispatchDraw(canvas);
        if (this.h) {
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(this.d.getVisibility() == 0 ? 58.0f : 20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? r0 : 0), getMeasuredHeight() - 1, aje.h0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public cg0 getValueBackupImageView() {
        if (this.e == null) {
            cg0 cg0Var = new cg0(getContext());
            this.e = cg0Var;
            float f = this.s - 4;
            addView(cg0Var, nqh.d(24, 24.0f, (ki6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public vo getValueTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cg0 cg0Var = this.e;
        if (cg0Var == null || cg0Var.getImageReceiver() == null || !(this.e.getImageReceiver().s() instanceof cn)) {
            return;
        }
        ((cn) this.e.getImageReceiver().s()).o(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        vo voVar = this.c;
        if (voVar == null || voVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) voVar.getText());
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - nm.M(34.0f);
        int i3 = this.L ? measuredWidth : measuredWidth / 2;
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
        sa9 sa9Var = this.d;
        if (sa9Var.getVisibility() == 0) {
            sa9Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            if (this.L) {
                i3 = vs8.C(8.0f, sa9Var.getMeasuredWidth(), i3);
            }
        }
        cg0 cg0Var = this.e;
        if (cg0Var != null) {
            cg0Var.measure(View.MeasureSpec.makeMeasureSpec(cg0Var.getLayoutParams().height, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, TLObject.FLAG_30));
            if (this.L) {
                i3 = vs8.C(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        vo voVar = this.c;
        if (voVar.getVisibility() == 0) {
            voVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = this.L ? vs8.C(8.0f, voVar.getMeasuredWidth(), i3) : (measuredWidth - voVar.getMeasuredWidth()) - nm.M(8.0f);
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = ki6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = voVar.getMeasuredWidth() + nm.M(i4);
                } else {
                    marginLayoutParams.rightMargin = voVar.getMeasuredWidth() + nm.M(i4);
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
        vo voVar = this.c;
        if (voVar.getVisibility() == 0) {
            voVar.setAlpha((z || !this.n) ? 1.0f : 0.5f);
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
        sa9 sa9Var = this.d;
        if (i == 0) {
            sa9Var.setVisibility(8);
            boolean z = ki6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = nm.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = nm.M(f);
                return;
            }
        }
        sa9Var.setImageResource(i);
        cke.s(sa9Var, aje.g6, this.a, PorterDuff.Mode.MULTIPLY);
        sa9Var.setBackground(null);
        sa9Var.setVisibility(0);
        if (ki6.a0) {
            marginLayoutParams.rightMargin = nm.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = nm.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        cke.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        vo voVar = this.c;
        cke.q(voVar);
        voVar.setTextColor(i);
    }

    public rhe(Context context) {
        this(0, null, context);
    }

    public rhe(Context context, wie wieVar) {
        this(0, wieVar, context);
    }
}

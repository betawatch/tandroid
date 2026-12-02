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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class osb extends FrameLayout {
    public byte E;
    public boolean F;
    public int G;
    public Paint H;
    public boolean I;
    public final stb a;
    public final TextView b;
    public final un c;
    public final o79 d;
    public af0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public osb(int i, stb stbVar, Context context) {
        super(context);
        boolean z = d21.a;
        this.I = false;
        this.a = stbVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        op8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((pf6.a0 ? 5 : 3) | 16);
        vub.X(textView, xtb.G6, stbVar);
        addView(textView, tye.d(-1, -1.0f, (pf6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        un unVar = new un(context, true, true, !pf6.a0);
        this.c = unVar;
        unVar.b(0.55f, 320L, j63.h);
        unVar.setTextSize(ol.M(16.0f));
        unVar.setGravity((pf6.a0 ? 3 : 5) | 16);
        vub.U(unVar, xtb.I6, stbVar);
        addView(unVar, tye.d(-2, -1.0f, (pf6.a0 ? 3 : 5) | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        o79 o79Var = new o79(context);
        this.d = o79Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        o79Var.setScaleType(scaleType);
        int i2 = xtb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.s(o79Var, i2, stbVar, mode);
        o79Var.setVisibility(8);
        addView(o79Var, tye.d(-2, -2.0f, (pf6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(scaleType);
        imageView.setVisibility(4);
        vub.s(imageView, i2, stbVar, mode);
        addView(imageView, tye.d(-2, -2.0f, (pf6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        setEnabled(z);
        ImageView imageView = this.f;
        un unVar = this.c;
        TextView textView = this.b;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", z ? 1.0f : 0.5f));
            if (unVar.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(unVar, "alpha", z ? 1.0f : 0.5f));
            }
            if (imageView.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(imageView, "alpha", z ? 1.0f : 0.5f));
                return;
            }
            return;
        }
        textView.setAlpha(z ? 1.0f : 0.5f);
        if (unVar.getVisibility() == 0) {
            unVar.setAlpha(z ? 1.0f : 0.5f);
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
        un unVar = this.c;
        if (charSequence2 != null) {
            unVar.c(charSequence2, z, true);
            unVar.setVisibility(0);
        } else {
            unVar.setVisibility(4);
        }
        this.h = z2;
        setWillNotDraw(!z2);
        requestLayout();
    }

    public final void d() {
        int i = pf6.a0 ? 5 : 3;
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        int i2 = (pf6.a0 ? 5 : 3) | 48;
        float f = this.s;
        addView(textView, tye.d(-1, -1.0f, i2, f, 0.0f, f, 0.0f));
        int i3 = pf6.a0 ? 3 : 5;
        un unVar = this.c;
        unVar.setGravity(i3 | 16);
        removeView(unVar);
        addView(unVar, tye.d(-2, -1.0f, (pf6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        addView(view, tye.d(-2, -2.0f, (pf6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        addView(view2, tye.d(-2, -2.0f, (pf6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.r || this.y != 0.0f) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setColor(xtb.v0(xtb.O5, this.a));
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
            RectF rectF = ol.P;
            int measuredWidth = getMeasuredWidth();
            float f6 = this.s;
            rectF.set((measuredWidth - ol.M(f6)) - ol.M(this.E), measuredHeight - ol.M(3.0f), getMeasuredWidth() - ol.M(f6), ol.M(3.0f) + measuredHeight);
            if (pf6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, ol.M(3.0f), ol.M(3.0f), this.H);
            invalidate();
        }
        this.c.setAlpha(1.0f - this.y);
        super.dispatchDraw(canvas);
        if (this.h) {
            canvas.drawLine(pf6.a0 ? 0.0f : ol.M(this.d.getVisibility() == 0 ? 58.0f : 20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? r0 : 0), getMeasuredHeight() - 1, xtb.j0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public af0 getValueBackupImageView() {
        if (this.e == null) {
            af0 af0Var = new af0(getContext());
            this.e = af0Var;
            float f = this.s - 4;
            addView(af0Var, tye.d(24, 24.0f, (pf6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public un getValueTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        af0 af0Var = this.e;
        if (af0Var == null || af0Var.getImageReceiver() == null || !(this.e.getImageReceiver().t() instanceof dm)) {
            return;
        }
        ((dm) this.e.getImageReceiver().t()).o(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        un unVar = this.c;
        if (unVar == null || unVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) unVar.getText());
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - ol.M(34.0f);
        int i3 = this.I ? measuredWidth : measuredWidth / 2;
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
        o79 o79Var = this.d;
        if (o79Var.getVisibility() == 0) {
            o79Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            if (this.I) {
                i3 = op8.B(8.0f, o79Var.getMeasuredWidth(), i3);
            }
        }
        af0 af0Var = this.e;
        if (af0Var != null) {
            af0Var.measure(View.MeasureSpec.makeMeasureSpec(af0Var.getLayoutParams().height, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, TLObject.FLAG_30));
            if (this.I) {
                i3 = op8.B(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        un unVar = this.c;
        if (unVar.getVisibility() == 0) {
            unVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = this.I ? op8.B(8.0f, unVar.getMeasuredWidth(), i3) : (measuredWidth - unVar.getMeasuredWidth()) - ol.M(8.0f);
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = pf6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = unVar.getMeasuredWidth() + ol.M(i4);
                } else {
                    marginLayoutParams.rightMargin = unVar.getMeasuredWidth() + ol.M(i4);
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
        un unVar = this.c;
        if (unVar.getVisibility() == 0) {
            unVar.setAlpha((z || !this.n) ? 1.0f : 0.5f);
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
        o79 o79Var = this.d;
        if (i == 0) {
            o79Var.setVisibility(8);
            boolean z = pf6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = ol.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = ol.M(f);
                return;
            }
        }
        o79Var.setImageResource(i);
        vub.s(o79Var, xtb.m6, this.a, PorterDuff.Mode.MULTIPLY);
        o79Var.setBackground(null);
        o79Var.setVisibility(0);
        if (pf6.a0) {
            marginLayoutParams.rightMargin = ol.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = ol.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        vub.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        un unVar = this.c;
        vub.q(unVar);
        unVar.setTextColor(i);
    }

    public osb(Context context) {
        this(0, null, context);
    }

    public osb(Context context, stb stbVar) {
        this(0, stbVar, context);
    }
}

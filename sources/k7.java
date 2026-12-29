// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(Context context, CharSequence charSequence, String str, int i, boolean z) {
        super(context);
        this.a = (byte) 2;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = z;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        if (str != null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(16);
            linearLayout.addView(textView, euh.o(-2, -2));
            TextView textView2 = new TextView(context);
            SpannableStringBuilder append = new SpannableStringBuilder(str).append((CharSequence) " >");
            append.setSpan(new lq3(), append.length() - 1, append.length(), 33);
            textView2.setText(append);
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(yle.q1(0.55f, i));
            textView2.setSingleLine(true);
            linearLayout.addView(textView2, euh.k(0.0f, 1.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, euh.d(-2, -1.0f, 3, 18.0f, 0.0f, 44.0f, 0.0f));
        } else {
            addView(textView, euh.d(-2, -1.0f, 3, 18.0f, 0.0f, 44.0f, 0.0f));
        }
        oq1.r(paint, Paint.Style.STROKE, 1.75f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                Paint paint = (Paint) this.c;
                super.dispatchDraw(canvas);
                float height = getHeight() / 2.0f;
                if (this.b) {
                    float width = getWidth() - nm.M(26.0f);
                    canvas.drawLine(width - nm.M(5.0f), height, width - nm.M(1.5f), height + nm.M(3.5f), paint);
                    canvas.drawLine(width - nm.M(1.5f), nm.M(3.5f) + height, width + nm.M(5.5f), height - nm.M(4.0f), paint);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lr5 lr5Var;
        lr5 lr5Var2;
        int i;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 3:
                u54 u54Var = (u54) obj;
                p34 p34Var = u54Var.F0;
                k34 k34Var = u54Var.H0;
                i34 i34Var = u54Var.K0;
                if (this.b || !(view == k34Var || view == i34Var)) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                float y = p34Var.getY() + p34Var.getMeasuredHeight() + 1.0f;
                if (view == k34Var) {
                    y = Math.max(y, i34Var.getY() + i34Var.getMeasuredHeight() + 1.0f);
                }
                canvas.clipRect(0.0f, y - (nm.M(16.0f) * u54Var.a.e), getMeasuredWidth(), getMeasuredHeight());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 4:
                boolean drawChild2 = super.drawChild(canvas, view, j);
                ooe ooeVar = (ooe) obj;
                if (view == ooeVar.x0) {
                    lr5Var = ((e) ooeVar).parentLayout;
                    if (lr5Var != null) {
                        lr5Var2 = ((e) ooeVar).parentLayout;
                        if (ooeVar.x0.getVisibility() == 0) {
                            i = (int) (ooeVar.x0.getTranslationY() + ooeVar.x0.getMeasuredHeight());
                        } else {
                            i = 0;
                        }
                        ((ActionBarLayout) lr5Var2).o(canvas, ex7.d4, i);
                    }
                }
                return drawChild2;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 3:
                super.onAttachedToWindow();
                u54 u54Var = (u54) this.c;
                u54Var.O0 = true;
                u54Var.Z();
                t34 t34Var = u54Var.X0;
                if (t34Var != null) {
                    t34Var.a();
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 3:
                super.onDetachedFromWindow();
                u54 u54Var = (u54) this.c;
                u54Var.O0 = false;
                u54Var.Z();
                t34 t34Var = u54Var.X0;
                if (t34Var != null) {
                    t34Var.a();
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(this.b);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                r7 r7Var = (r7) this.c;
                super.onLayout(z, i, i2, i3, i4);
                int i5 = 0;
                if (!fj6.a0 && r7Var.h.getVisibility() == 0) {
                    i5 = nm.M(4.0f) + r7Var.h.getMeasuredWidth();
                }
                if (r7Var.f.getVisibility() == 0) {
                    i5 += r7Var.f.getMeasuredWidth();
                }
                l7 l7Var = r7Var.e;
                l7Var.layout(i5, l7Var.getTop(), r7Var.e.getMeasuredWidth() + i5, r7Var.e.getBottom());
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        k7 k7Var;
        int i4;
        int i5;
        TextView textView;
        long j;
        float f;
        int i6;
        switch (this.a) {
            case 0:
                r7 r7Var = (r7) this.c;
                measureChildWithMargins(r7Var.s, i, 0, i2, 0);
                View view = r7Var.x;
                if (view != null) {
                    measureChildWithMargins(view, i, 0, i2, 0);
                }
                boolean z = fj6.a0;
                TextView textView2 = r7Var.h;
                if (!z) {
                    if (textView2.getVisibility() == 0) {
                        k7Var = this;
                        k7Var.measureChildWithMargins(r7Var.h, i, View.MeasureSpec.getSize(i) / 2, i2, 0);
                        i4 = nm.M(4.0f) + r7Var.h.getMeasuredWidth();
                    } else {
                        k7Var = this;
                        i4 = 0;
                    }
                    int size = View.MeasureSpec.getSize(i);
                    k7Var.b = true;
                    k7Var.measureChildWithMargins(r7Var.f, i, i4, i2, 0);
                    int measuredWidth = r7Var.f.getVisibility() == 0 ? r7Var.f.getMeasuredWidth() : 0;
                    l7 l7Var = r7Var.e;
                    int i7 = i4 + measuredWidth;
                    View view2 = r7Var.x;
                    measureChildWithMargins(l7Var, i, i7 + (view2 != null ? view2.getMeasuredWidth() : 0), i2, 0);
                    this.b = false;
                    setMeasuredDimension(Math.max(r7Var.e.getMeasuredWidth() + measuredWidth, size), View.MeasureSpec.getSize(i2));
                    break;
                } else {
                    if (textView2.getVisibility() == 0) {
                        measureChildWithMargins(r7Var.h, i, View.MeasureSpec.getSize(i) / 2, i2, 0);
                        i3 = nm.M(4.0f) + r7Var.h.getMeasuredWidth();
                    } else {
                        i3 = 0;
                    }
                    int size2 = View.MeasureSpec.getSize(i);
                    this.b = true;
                    measureChildWithMargins(r7Var.f, i, i3, i2, 0);
                    int measuredWidth2 = r7Var.f.getVisibility() == 0 ? r7Var.f.getMeasuredWidth() : 0;
                    measureChildWithMargins(r7Var.e, nu8.g(12.0f, size2, 0), i3 + measuredWidth2, i2, 0);
                    this.b = false;
                    setMeasuredDimension(Math.max(r7Var.e.getMeasuredWidth() + measuredWidth2, size2), View.MeasureSpec.getSize(i2));
                    break;
                }
            case 1:
                int size3 = View.MeasureSpec.getSize(i);
                yv1 yv1Var = (yv1) this.c;
                if (yv1Var.p8()) {
                    size3 -= nm.M(71.0f);
                    i5 = nm.M(32.0f);
                } else {
                    i5 = 0;
                }
                TextView textView3 = yv1Var.e2;
                if (textView3 != null && textView3.getVisibility() == 0 && (textView = yv1Var.g2) != null && textView.getVisibility() == 0) {
                    size3 = nu8.E(31.0f, size3, 2);
                }
                this.b = true;
                TextView textView4 = yv1Var.g2;
                if (textView4 != null && textView4.getVisibility() == 0) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yv1Var.g2.getLayoutParams();
                    layoutParams.width = size3;
                    TextView textView5 = yv1Var.e2;
                    if (textView5 == null || textView5.getVisibility() != 0) {
                        yv1Var.g2.setPadding(nm.M(48.0f), 0, nm.M(48.0f), 0);
                        layoutParams.leftMargin = i5;
                    } else {
                        yv1Var.g2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        layoutParams.leftMargin = i5 + size3;
                        layoutParams.width -= nm.M(15.0f);
                    }
                }
                TextView textView6 = yv1Var.e2;
                if (textView6 != null && textView6.getVisibility() == 0) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) yv1Var.e2.getLayoutParams();
                    layoutParams2.width = size3;
                    TextView textView7 = yv1Var.g2;
                    if (textView7 == null || textView7.getVisibility() != 0) {
                        yv1Var.e2.setPadding(nm.M(48.0f), 0, nm.M(48.0f), 0);
                    } else {
                        yv1Var.e2.setPadding(nm.M(11.0f), 0, nm.M(4.0f), 0);
                    }
                    layoutParams2.leftMargin = i5;
                }
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                int size4 = View.MeasureSpec.getSize(i);
                int size5 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size4, size5);
                if (((ooe) this.c).e != null) {
                    this.b = true;
                    if (!nm.S1()) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ((ooe) this.c).e.getLayoutParams();
                        layoutParams3.topMargin = nm.m;
                        ((ooe) this.c).e.setLayoutParams(layoutParams3);
                    }
                    if (nm.S1() || a.b.getResources().getConfiguration().orientation != 2) {
                        ((ooe) this.c).h.setTextSize(1, 20.0f);
                    } else {
                        ((ooe) this.c).h.setTextSize(1, 18.0f);
                    }
                    this.b = false;
                }
                measureChildWithMargins(((ooe) this.c).x0, i, 0, i2, 0);
                int measuredHeight = ((ooe) this.c).x0.getMeasuredHeight();
                if (((ooe) this.c).x0.getVisibility() == 0) {
                    size5 -= measuredHeight;
                }
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((ooe) this.c).z0.getLayoutParams();
                layoutParams4.topMargin = measuredHeight;
                ooe ooeVar = (ooe) this.c;
                if (ooeVar.b == 2) {
                    pne pneVar = ooeVar.z0;
                    int M = nm.M(4.0f);
                    ooe ooeVar2 = (ooe) this.c;
                    if (ooeVar2.P1) {
                        j = 0;
                    } else {
                        j = 0;
                        if (ooeVar2.O1 > 0) {
                            i6 = 58;
                            pneVar.setPadding(0, M, 0, (nm.M(i6 + 72) - 12) + (!((ooe) this.c).e1() ? nm.n : 0));
                        }
                    }
                    i6 = 0;
                    pneVar.setPadding(0, M, 0, (nm.M(i6 + 72) - 12) + (!((ooe) this.c).e1() ? nm.n : 0));
                } else {
                    j = 0;
                }
                ((ooe) this.c).z0.measure(View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size5 - layoutParams4.bottomMargin, TLObject.FLAG_30));
                ((FrameLayout.LayoutParams) ((ooe) this.c).C0.getLayoutParams()).topMargin = measuredHeight;
                ((ooe) this.c).C0.measure(View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30));
                lj8 lj8Var = ((ooe) this.c).V1;
                if (lj8Var != null) {
                    ((FrameLayout.LayoutParams) lj8Var.getLayoutParams()).topMargin = measuredHeight;
                    ((ooe) this.c).V1.measure(View.MeasureSpec.makeMeasureSpec(nm.M(222.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(76.0f), TLObject.FLAG_30));
                }
                rne rneVar = ((ooe) this.c).H0;
                if (rneVar != null) {
                    rneVar.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f) + (((ooe) this.c).e1() ? nm.n : 0));
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) ((ooe) this.c).H0.getLayoutParams();
                    ooe ooeVar3 = (ooe) this.c;
                    layoutParams5.height = nm.M(72 + ((ooeVar3.P1 || ooeVar3.O1 <= j) ? 0 : 58)) + (((ooe) this.c).e1() ? nm.n : 0);
                    measureChildWithMargins(((ooe) this.c).H0, i, 0, i2, 0);
                }
                Drawable drawable = ((ooe) this.c).r;
                if (drawable != null) {
                    drawable.getPadding(nm.Q);
                }
                int i8 = 0;
                while (true) {
                    FrameLayout[] frameLayoutArr = ((ooe) this.c).Q0;
                    if (i8 >= frameLayoutArr.length) {
                        break;
                    } else {
                        FrameLayout frameLayout = frameLayoutArr[i8];
                        if (frameLayout != null) {
                            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                            if (i8 == 0) {
                                f = ((ooe) this.c).b == 2 ? ex7.r5 : ex7.v4;
                            } else {
                                f = 316.0f;
                            }
                            layoutParams6.height = nm.M(f);
                            if (((ooe) this.c).e1()) {
                                layoutParams6.height += nm.n;
                            }
                            if (i8 == 0) {
                                layoutParams6.height = nm.M(12.0f) + nm.Q.top + layoutParams6.height;
                            }
                            ((ooe) this.c).Q0[i8].setPadding(0, i8 == 0 ? nm.M(12.0f) + nm.Q.top : 0, 0, ((ooe) this.c).e1() ? nm.n : 0);
                            measureChildWithMargins(((ooe) this.c).Q0[i8], i, 0, i2, 0);
                        }
                        i8++;
                    }
                }
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 1:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 2:
            case 3:
            default:
                super.requestLayout();
                break;
            case 4:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                r7 r7Var = (r7) this.c;
                c7 c7Var = r7Var.s;
                if (c7Var != null && c7Var.getTag() != null) {
                    r7Var.s.setAlpha(f);
                    r7Var.s.setScaleX(f);
                    r7Var.s.setScaleY(f);
                    break;
                }
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                r7 r7Var = (r7) this.c;
                c7 c7Var = r7Var.s;
                if (c7Var != null) {
                    c7Var.setVisibility(i);
                }
                View view = r7Var.x;
                if (view != null) {
                    view.setVisibility(i);
                }
                FrameLayout frameLayout = r7Var.a;
                if (frameLayout != null) {
                    frameLayout.setVisibility(i);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k7(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(u54 u54Var, Context context, boolean z) {
        super(context);
        this.a = (byte) 3;
        this.c = u54Var;
        this.b = z;
    }
}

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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class m7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(Context context, CharSequence charSequence, String str, int i, boolean z) {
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
            linearLayout.addView(textView, x2f.o(-2, -2));
            TextView textView2 = new TextView(context);
            SpannableStringBuilder append = new SpannableStringBuilder(str).append((CharSequence) " >");
            append.setSpan(new vp3(), append.length() - 1, append.length(), 33);
            textView2.setText(append);
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(vxb.p1(0.55f, i));
            textView2.setSingleLine(true);
            linearLayout.addView(textView2, x2f.k(0.0f, 1.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, x2f.d(-2, -1.0f, 3, 18.0f, 0.0f, 44.0f, 0.0f));
        } else {
            addView(textView, x2f.d(-2, -1.0f, 3, 18.0f, 0.0f, 44.0f, 0.0f));
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(1.75f));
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
                    float width = getWidth() - bm.M(26.0f);
                    canvas.drawLine(width - bm.M(5.0f), height, width - bm.M(1.5f), height + bm.M(3.5f), paint);
                    canvas.drawLine(width - bm.M(1.5f), bm.M(3.5f) + height, width + bm.M(5.5f), height - bm.M(4.0f), paint);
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
        dr5 dr5Var;
        dr5 dr5Var2;
        int i;
        switch (this.a) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                p0c p0cVar = (p0c) this.c;
                if (view == p0cVar.u0) {
                    dr5Var = ((e) p0cVar).parentLayout;
                    if (dr5Var != null) {
                        dr5Var2 = ((e) p0cVar).parentLayout;
                        if (p0cVar.u0.getVisibility() == 0) {
                            i = (int) (p0cVar.u0.getTranslationY() + p0cVar.u0.getMeasuredHeight());
                        } else {
                            i = 0;
                        }
                        ((ActionBarLayout) dr5Var2).n(canvas, ov7.d4, i);
                    }
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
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
                t7 t7Var = (t7) this.c;
                super.onLayout(z, i, i2, i3, i4);
                int i5 = 0;
                if (!fi6.a0 && t7Var.h.getVisibility() == 0) {
                    i5 = bm.M(4.0f) + t7Var.h.getMeasuredWidth();
                }
                if (t7Var.f.getVisibility() == 0) {
                    i5 += t7Var.f.getMeasuredWidth();
                }
                n7 n7Var = t7Var.e;
                n7Var.layout(i5, n7Var.getTop(), t7Var.e.getMeasuredWidth() + i5, t7Var.e.getBottom());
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
        m7 m7Var;
        int i4;
        int i5;
        TextView textView;
        long j;
        float f;
        int i6;
        switch (this.a) {
            case 0:
                t7 t7Var = (t7) this.c;
                measureChildWithMargins(t7Var.s, i, 0, i2, 0);
                View view = t7Var.x;
                if (view != null) {
                    measureChildWithMargins(view, i, 0, i2, 0);
                }
                boolean z = fi6.a0;
                TextView textView2 = t7Var.h;
                if (!z) {
                    if (textView2.getVisibility() == 0) {
                        m7Var = this;
                        m7Var.measureChildWithMargins(t7Var.h, i, View.MeasureSpec.getSize(i) / 2, i2, 0);
                        i4 = bm.M(4.0f) + t7Var.h.getMeasuredWidth();
                    } else {
                        m7Var = this;
                        i4 = 0;
                    }
                    int size = View.MeasureSpec.getSize(i);
                    m7Var.b = true;
                    m7Var.measureChildWithMargins(t7Var.f, i, i4, i2, 0);
                    int measuredWidth = t7Var.f.getVisibility() == 0 ? t7Var.f.getMeasuredWidth() : 0;
                    n7 n7Var = t7Var.e;
                    int i7 = i4 + measuredWidth;
                    View view2 = t7Var.x;
                    measureChildWithMargins(n7Var, i, i7 + (view2 != null ? view2.getMeasuredWidth() : 0), i2, 0);
                    this.b = false;
                    setMeasuredDimension(Math.max(t7Var.e.getMeasuredWidth() + measuredWidth, size), View.MeasureSpec.getSize(i2));
                    break;
                } else {
                    if (textView2.getVisibility() == 0) {
                        measureChildWithMargins(t7Var.h, i, View.MeasureSpec.getSize(i) / 2, i2, 0);
                        i3 = bm.M(4.0f) + t7Var.h.getMeasuredWidth();
                    } else {
                        i3 = 0;
                    }
                    int size2 = View.MeasureSpec.getSize(i);
                    this.b = true;
                    measureChildWithMargins(t7Var.f, i, i3, i2, 0);
                    int measuredWidth2 = t7Var.f.getVisibility() == 0 ? t7Var.f.getMeasuredWidth() : 0;
                    measureChildWithMargins(t7Var.e, zs8.f(12.0f, size2, 0), i3 + measuredWidth2, i2, 0);
                    this.b = false;
                    setMeasuredDimension(Math.max(t7Var.e.getMeasuredWidth() + measuredWidth2, size2), View.MeasureSpec.getSize(i2));
                    break;
                }
            case 1:
                int size3 = View.MeasureSpec.getSize(i);
                gw1 gw1Var = (gw1) this.c;
                if (gw1Var.b8()) {
                    size3 -= bm.M(71.0f);
                    i5 = bm.M(32.0f);
                } else {
                    i5 = 0;
                }
                TextView textView3 = gw1Var.a2;
                if (textView3 != null && textView3.getVisibility() == 0 && (textView = gw1Var.c2) != null && textView.getVisibility() == 0) {
                    size3 = zs8.E(31.0f, size3, 2);
                }
                this.b = true;
                TextView textView4 = gw1Var.c2;
                if (textView4 != null && textView4.getVisibility() == 0) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gw1Var.c2.getLayoutParams();
                    layoutParams.width = size3;
                    TextView textView5 = gw1Var.a2;
                    if (textView5 == null || textView5.getVisibility() != 0) {
                        gw1Var.c2.setPadding(bm.M(48.0f), 0, bm.M(48.0f), 0);
                        layoutParams.leftMargin = i5;
                    } else {
                        gw1Var.c2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        layoutParams.leftMargin = i5 + size3;
                        layoutParams.width -= bm.M(15.0f);
                    }
                }
                TextView textView6 = gw1Var.a2;
                if (textView6 != null && textView6.getVisibility() == 0) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) gw1Var.a2.getLayoutParams();
                    layoutParams2.width = size3;
                    TextView textView7 = gw1Var.c2;
                    if (textView7 == null || textView7.getVisibility() != 0) {
                        gw1Var.a2.setPadding(bm.M(48.0f), 0, bm.M(48.0f), 0);
                    } else {
                        gw1Var.a2.setPadding(bm.M(11.0f), 0, bm.M(4.0f), 0);
                    }
                    layoutParams2.leftMargin = i5;
                }
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
            default:
                super.onMeasure(i, i2);
                break;
            case 3:
                int size4 = View.MeasureSpec.getSize(i);
                int size5 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size4, size5);
                if (((p0c) this.c).e != null) {
                    this.b = true;
                    if (!bm.R1()) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ((p0c) this.c).e.getLayoutParams();
                        layoutParams3.topMargin = bm.m;
                        ((p0c) this.c).e.setLayoutParams(layoutParams3);
                    }
                    if (bm.R1() || a.b.getResources().getConfiguration().orientation != 2) {
                        ((p0c) this.c).h.setTextSize(1, 20.0f);
                    } else {
                        ((p0c) this.c).h.setTextSize(1, 18.0f);
                    }
                    this.b = false;
                }
                measureChildWithMargins(((p0c) this.c).u0, i, 0, i2, 0);
                int measuredHeight = ((p0c) this.c).u0.getMeasuredHeight();
                if (((p0c) this.c).u0.getVisibility() == 0) {
                    size5 -= measuredHeight;
                }
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((p0c) this.c).w0.getLayoutParams();
                layoutParams4.topMargin = measuredHeight;
                p0c p0cVar = (p0c) this.c;
                if (p0cVar.b == 2) {
                    lzb lzbVar = p0cVar.w0;
                    int M = bm.M(4.0f);
                    p0c p0cVar2 = (p0c) this.c;
                    if (p0cVar2.M1) {
                        j = 0;
                    } else {
                        j = 0;
                        if (p0cVar2.L1 > 0) {
                            i6 = 58;
                            lzbVar.setPadding(0, M, 0, (bm.M(i6 + 72) - 12) + (!((p0c) this.c).X0() ? bm.n : 0));
                        }
                    }
                    i6 = 0;
                    lzbVar.setPadding(0, M, 0, (bm.M(i6 + 72) - 12) + (!((p0c) this.c).X0() ? bm.n : 0));
                } else {
                    j = 0;
                }
                ((p0c) this.c).w0.measure(View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size5 - layoutParams4.bottomMargin, TLObject.FLAG_30));
                ((FrameLayout.LayoutParams) ((p0c) this.c).z0.getLayoutParams()).topMargin = measuredHeight;
                ((p0c) this.c).z0.measure(View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30));
                xh8 xh8Var = ((p0c) this.c).S1;
                if (xh8Var != null) {
                    ((FrameLayout.LayoutParams) xh8Var.getLayoutParams()).topMargin = measuredHeight;
                    ((p0c) this.c).S1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(222.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(76.0f), TLObject.FLAG_30));
                }
                nzb nzbVar = ((p0c) this.c).E0;
                if (nzbVar != null) {
                    nzbVar.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f) + (((p0c) this.c).X0() ? bm.n : 0));
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) ((p0c) this.c).E0.getLayoutParams();
                    p0c p0cVar3 = (p0c) this.c;
                    layoutParams5.height = bm.M(72 + ((p0cVar3.M1 || p0cVar3.L1 <= j) ? 0 : 58)) + (((p0c) this.c).X0() ? bm.n : 0);
                    measureChildWithMargins(((p0c) this.c).E0, i, 0, i2, 0);
                }
                Drawable drawable = ((p0c) this.c).r;
                if (drawable != null) {
                    drawable.getPadding(bm.Q);
                }
                int i8 = 0;
                while (true) {
                    FrameLayout[] frameLayoutArr = ((p0c) this.c).N0;
                    if (i8 >= frameLayoutArr.length) {
                        break;
                    } else {
                        FrameLayout frameLayout = frameLayoutArr[i8];
                        if (frameLayout != null) {
                            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                            if (i8 == 0) {
                                f = ((p0c) this.c).b == 2 ? ov7.r5 : ov7.v4;
                            } else {
                                f = 316.0f;
                            }
                            layoutParams6.height = bm.M(f);
                            if (((p0c) this.c).X0()) {
                                layoutParams6.height += bm.n;
                            }
                            if (i8 == 0) {
                                layoutParams6.height = bm.M(12.0f) + bm.Q.top + layoutParams6.height;
                            }
                            ((p0c) this.c).N0[i8].setPadding(0, i8 == 0 ? bm.M(12.0f) + bm.Q.top : 0, 0, ((p0c) this.c).X0() ? bm.n : 0);
                            measureChildWithMargins(((p0c) this.c).N0[i8], i, 0, i2, 0);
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
            default:
                super.requestLayout();
                break;
            case 3:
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
                t7 t7Var = (t7) this.c;
                e7 e7Var = t7Var.s;
                if (e7Var != null && e7Var.getTag() != null) {
                    t7Var.s.setAlpha(f);
                    t7Var.s.setScaleX(f);
                    t7Var.s.setScaleY(f);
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
                t7 t7Var = (t7) this.c;
                e7 e7Var = t7Var.s;
                if (e7Var != null) {
                    e7Var.setVisibility(i);
                }
                View view = t7Var.x;
                if (view != null) {
                    view.setVisibility(i);
                }
                FrameLayout frameLayout = t7Var.a;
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
    public /* synthetic */ m7(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }
}

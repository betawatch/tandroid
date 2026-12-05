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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(Context context, CharSequence charSequence, String str, int i, boolean z) {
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
            linearLayout.addView(textView, j0f.o(-2, -2));
            TextView textView2 = new TextView(context);
            SpannableStringBuilder append = new SpannableStringBuilder(str).append((CharSequence) " >");
            append.setSpan(new bp3(), append.length() - 1, append.length(), 33);
            textView2.setText(append);
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(lvb.p1(0.55f, i));
            textView2.setSingleLine(true);
            linearLayout.addView(textView2, j0f.k(0.0f, 1.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, j0f.d(-2, -1.0f, 3, 18.0f, 0.0f, 44.0f, 0.0f));
        } else {
            addView(textView, j0f.d(-2, -1.0f, 3, 18.0f, 0.0f, 44.0f, 0.0f));
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.O(1.75f));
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
                    float width = getWidth() - pl.M(26.0f);
                    canvas.drawLine(width - pl.M(5.0f), height, width - pl.M(1.5f), height + pl.M(3.5f), paint);
                    canvas.drawLine(width - pl.M(1.5f), pl.M(3.5f) + height, width + pl.M(5.5f), height - pl.M(4.0f), paint);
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
        zo5 zo5Var;
        zo5 zo5Var2;
        int i;
        switch (this.a) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                cyb cybVar = (cyb) this.c;
                if (view == cybVar.u0) {
                    zo5Var = ((e) cybVar).parentLayout;
                    if (zo5Var != null) {
                        zo5Var2 = ((e) cybVar).parentLayout;
                        if (cybVar.u0.getVisibility() == 0) {
                            i = (int) (cybVar.u0.getTranslationY() + cybVar.u0.getMeasuredHeight());
                        } else {
                            i = 0;
                        }
                        ((ActionBarLayout) zo5Var2).o(canvas, i);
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
                s7 s7Var = (s7) this.c;
                super.onLayout(z, i, i2, i3, i4);
                int i5 = 0;
                if (!ag6.a0 && s7Var.h.getVisibility() == 0) {
                    i5 = pl.M(4.0f) + s7Var.h.getMeasuredWidth();
                }
                if (s7Var.f.getVisibility() == 0) {
                    i5 += s7Var.f.getMeasuredWidth();
                }
                m7 m7Var = s7Var.e;
                m7Var.layout(i5, m7Var.getTop(), s7Var.e.getMeasuredWidth() + i5, s7Var.e.getBottom());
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
        l7 l7Var;
        int i4;
        int i5;
        TextView textView;
        long j;
        float f;
        int i6;
        switch (this.a) {
            case 0:
                s7 s7Var = (s7) this.c;
                measureChildWithMargins(s7Var.s, i, 0, i2, 0);
                View view = s7Var.x;
                if (view != null) {
                    measureChildWithMargins(view, i, 0, i2, 0);
                }
                boolean z = ag6.a0;
                TextView textView2 = s7Var.h;
                if (!z) {
                    if (textView2.getVisibility() == 0) {
                        l7Var = this;
                        l7Var.measureChildWithMargins(s7Var.h, i, View.MeasureSpec.getSize(i) / 2, i2, 0);
                        i4 = pl.M(4.0f) + s7Var.h.getMeasuredWidth();
                    } else {
                        l7Var = this;
                        i4 = 0;
                    }
                    int size = View.MeasureSpec.getSize(i);
                    l7Var.b = true;
                    l7Var.measureChildWithMargins(s7Var.f, i, i4, i2, 0);
                    int measuredWidth = s7Var.f.getVisibility() == 0 ? s7Var.f.getMeasuredWidth() : 0;
                    m7 m7Var = s7Var.e;
                    int i7 = i4 + measuredWidth;
                    View view2 = s7Var.x;
                    measureChildWithMargins(m7Var, i, i7 + (view2 != null ? view2.getMeasuredWidth() : 0), i2, 0);
                    this.b = false;
                    setMeasuredDimension(Math.max(s7Var.e.getMeasuredWidth() + measuredWidth, size), View.MeasureSpec.getSize(i2));
                    break;
                } else {
                    if (textView2.getVisibility() == 0) {
                        measureChildWithMargins(s7Var.h, i, View.MeasureSpec.getSize(i) / 2, i2, 0);
                        i3 = pl.M(4.0f) + s7Var.h.getMeasuredWidth();
                    } else {
                        i3 = 0;
                    }
                    int size2 = View.MeasureSpec.getSize(i);
                    this.b = true;
                    measureChildWithMargins(s7Var.f, i, i3, i2, 0);
                    int measuredWidth2 = s7Var.f.getVisibility() == 0 ? s7Var.f.getMeasuredWidth() : 0;
                    measureChildWithMargins(s7Var.e, xq8.f(12.0f, size2, 0), i3 + measuredWidth2, i2, 0);
                    this.b = false;
                    setMeasuredDimension(Math.max(s7Var.e.getMeasuredWidth() + measuredWidth2, size2), View.MeasureSpec.getSize(i2));
                    break;
                }
            case 1:
                int size3 = View.MeasureSpec.getSize(i);
                bw1 bw1Var = (bw1) this.c;
                if (bw1Var.e8()) {
                    size3 -= pl.M(71.0f);
                    i5 = pl.M(32.0f);
                } else {
                    i5 = 0;
                }
                TextView textView3 = bw1Var.a2;
                if (textView3 != null && textView3.getVisibility() == 0 && (textView = bw1Var.c2) != null && textView.getVisibility() == 0) {
                    size3 = xq8.D(31.0f, size3, 2);
                }
                this.b = true;
                TextView textView4 = bw1Var.c2;
                if (textView4 != null && textView4.getVisibility() == 0) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bw1Var.c2.getLayoutParams();
                    layoutParams.width = size3;
                    TextView textView5 = bw1Var.a2;
                    if (textView5 == null || textView5.getVisibility() != 0) {
                        bw1Var.c2.setPadding(pl.M(48.0f), 0, pl.M(48.0f), 0);
                        layoutParams.leftMargin = i5;
                    } else {
                        bw1Var.c2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                        layoutParams.leftMargin = i5 + size3;
                        layoutParams.width -= pl.M(15.0f);
                    }
                }
                TextView textView6 = bw1Var.a2;
                if (textView6 != null && textView6.getVisibility() == 0) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) bw1Var.a2.getLayoutParams();
                    layoutParams2.width = size3;
                    TextView textView7 = bw1Var.c2;
                    if (textView7 == null || textView7.getVisibility() != 0) {
                        bw1Var.a2.setPadding(pl.M(48.0f), 0, pl.M(48.0f), 0);
                    } else {
                        bw1Var.a2.setPadding(pl.M(11.0f), 0, pl.M(4.0f), 0);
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
                if (((cyb) this.c).e != null) {
                    this.b = true;
                    if (!pl.Q1()) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ((cyb) this.c).e.getLayoutParams();
                        layoutParams3.topMargin = pl.m;
                        ((cyb) this.c).e.setLayoutParams(layoutParams3);
                    }
                    if (pl.Q1() || a.b.getResources().getConfiguration().orientation != 2) {
                        ((cyb) this.c).h.setTextSize(1, 20.0f);
                    } else {
                        ((cyb) this.c).h.setTextSize(1, 18.0f);
                    }
                    this.b = false;
                }
                measureChildWithMargins(((cyb) this.c).u0, i, 0, i2, 0);
                int measuredHeight = ((cyb) this.c).u0.getMeasuredHeight();
                if (((cyb) this.c).u0.getVisibility() == 0) {
                    size5 -= measuredHeight;
                }
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((cyb) this.c).w0.getLayoutParams();
                layoutParams4.topMargin = measuredHeight;
                cyb cybVar = (cyb) this.c;
                if (cybVar.b == 2) {
                    ywb ywbVar = cybVar.w0;
                    int M = pl.M(4.0f);
                    cyb cybVar2 = (cyb) this.c;
                    if (cybVar2.M1) {
                        j = 0;
                    } else {
                        j = 0;
                        if (cybVar2.L1 > 0) {
                            i6 = 58;
                            ywbVar.setPadding(0, M, 0, (pl.M(i6 + 72) - 12) + (!((cyb) this.c).W0() ? pl.n : 0));
                        }
                    }
                    i6 = 0;
                    ywbVar.setPadding(0, M, 0, (pl.M(i6 + 72) - 12) + (!((cyb) this.c).W0() ? pl.n : 0));
                } else {
                    j = 0;
                }
                ((cyb) this.c).w0.measure(View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size5 - layoutParams4.bottomMargin, TLObject.FLAG_30));
                ((FrameLayout.LayoutParams) ((cyb) this.c).z0.getLayoutParams()).topMargin = measuredHeight;
                ((cyb) this.c).z0.measure(View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30));
                hp0 hp0Var = ((cyb) this.c).S1;
                if (hp0Var != null) {
                    ((FrameLayout.LayoutParams) hp0Var.getLayoutParams()).topMargin = measuredHeight;
                    ((cyb) this.c).S1.measure(View.MeasureSpec.makeMeasureSpec(pl.M(222.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(76.0f), TLObject.FLAG_30));
                }
                tc0 tc0Var = ((cyb) this.c).E0;
                if (tc0Var != null) {
                    tc0Var.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f) + (((cyb) this.c).W0() ? pl.n : 0));
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) ((cyb) this.c).E0.getLayoutParams();
                    cyb cybVar3 = (cyb) this.c;
                    layoutParams5.height = pl.M(72 + ((cybVar3.M1 || cybVar3.L1 <= j) ? 0 : 58)) + (((cyb) this.c).W0() ? pl.n : 0);
                    measureChildWithMargins(((cyb) this.c).E0, i, 0, i2, 0);
                }
                Drawable drawable = ((cyb) this.c).r;
                if (drawable != null) {
                    drawable.getPadding(pl.Q);
                }
                int i8 = 0;
                while (true) {
                    FrameLayout[] frameLayoutArr = ((cyb) this.c).N0;
                    if (i8 >= frameLayoutArr.length) {
                        break;
                    } else {
                        FrameLayout frameLayout = frameLayoutArr[i8];
                        if (frameLayout != null) {
                            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                            if (i8 == 0) {
                                f = ((cyb) this.c).b == 2 ? rt7.r5 : rt7.v4;
                            } else {
                                f = 316.0f;
                            }
                            layoutParams6.height = pl.M(f);
                            if (((cyb) this.c).W0()) {
                                layoutParams6.height += pl.n;
                            }
                            if (i8 == 0) {
                                layoutParams6.height = pl.M(12.0f) + pl.Q.top + layoutParams6.height;
                            }
                            ((cyb) this.c).N0[i8].setPadding(0, i8 == 0 ? pl.M(12.0f) + pl.Q.top : 0, 0, ((cyb) this.c).W0() ? pl.n : 0);
                            measureChildWithMargins(((cyb) this.c).N0[i8], i, 0, i2, 0);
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
                s7 s7Var = (s7) this.c;
                d7 d7Var = s7Var.s;
                if (d7Var != null && d7Var.getTag() != null) {
                    s7Var.s.setAlpha(f);
                    s7Var.s.setScaleX(f);
                    s7Var.s.setScaleY(f);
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
                s7 s7Var = (s7) this.c;
                d7 d7Var = s7Var.s;
                if (d7Var != null) {
                    d7Var.setVisibility(i);
                }
                View view = s7Var.x;
                if (view != null) {
                    view.setVisibility(i);
                }
                FrameLayout frameLayout = s7Var.a;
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
    public /* synthetic */ l7(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }
}

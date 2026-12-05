// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class if2 extends LinearLayout {
    public za9 a;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout b;
    public FrameLayout c;
    public int d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;

    public final void a() {
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.setTranslationY(this.h + this.n + this.r);
        }
    }

    public final void b() {
        float f = (1.0f - this.f) * this.e;
        this.b.setTranslationX(f);
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.setTranslationX(f);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0379  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        za9 za9Var;
        float f;
        float f2;
        int i3 = i;
        int i4 = this.d;
        int makeMeasureSpec = i4 != 0 ? View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_31) : i2;
        if (this.b != null && View.MeasureSpec.getMode(i3) == Integer.MIN_VALUE) {
            this.b.measure(0, makeMeasureSpec);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.getLayoutParams();
            if (this.b.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin > View.MeasureSpec.getSize(i3)) {
                z = true;
                za9Var = this.a;
                if (za9Var != null || this.b == null) {
                    super.onMeasure(i3, makeMeasureSpec);
                } else {
                    za9Var.getLayoutParams().width = -2;
                    ((LinearLayout.LayoutParams) this.a.getLayoutParams()).rightMargin = 0;
                    this.e = 0.0f;
                    super.onMeasure(i3, makeMeasureSpec);
                    int measuredWidth = this.a.getMeasuredWidth();
                    if (this.b.getSwipeBack() != null && this.b.getSwipeBack().getMeasuredWidth() > measuredWidth) {
                        measuredWidth = this.b.getSwipeBack().getMeasuredWidth();
                    }
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.b.getLayoutParams();
                    int measuredWidth2 = this.b.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin;
                    if (measuredWidth2 > measuredWidth) {
                        measuredWidth = measuredWidth2;
                    }
                    if (this.a.n()) {
                        i3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30);
                    }
                    za9 za9Var2 = this.a;
                    float f3 = 16.0f;
                    if (za9Var2.g1 || !za9Var2.R0 || za9Var2.getMeasuredWidth() <= 0) {
                        f = 16.0f;
                        f2 = 24.0f;
                    } else {
                        int y = a10.y(16.0f, za9Var2.getMeasuredWidth(), pl.M(320.0f));
                        StaticLayout staticLayout = new StaticLayout(za9Var2.S0.getText(), za9Var2.S0.getPaint(), y, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        za9Var2.U0 = staticLayout.getHeight();
                        za9Var2.T0 = 0;
                        int i5 = 0;
                        while (i5 < staticLayout.getLineCount()) {
                            za9Var2.T0 = Math.max(za9Var2.T0, (int) Math.ceil(staticLayout.getLineWidth(i5)));
                            i5++;
                            f3 = f3;
                        }
                        f = f3;
                        f2 = 24.0f;
                        if (staticLayout.getLineCount() <= 1 || za9Var2.S0.getText().toString().contains("\n")) {
                            za9Var2.S0.setWidth(pl.M(f) + y);
                        } else {
                            int a = ok5.a(za9Var2.S0.getText(), za9Var2.S0.getPaint());
                            StaticLayout staticLayout2 = new StaticLayout(za9Var2.S0.getText(), za9Var2.S0.getPaint(), a, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            za9Var2.U0 = staticLayout2.getHeight();
                            za9Var2.T0 = 0;
                            for (int i6 = 0; i6 < staticLayout2.getLineCount(); i6++) {
                                za9Var2.T0 = Math.max(za9Var2.T0, (int) Math.ceil(staticLayout2.getLineWidth(i6)));
                            }
                            za9Var2.S0.setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
                            za9Var2.S0.setWidth(pl.M(48.0f) + a);
                        }
                        int max = Math.max(pl.M(20.0f), pl.M(7.0f) + za9Var2.U0);
                        byte b = za9Var2.N0;
                        if (b == 1 || b == 2) {
                            max = pl.M(20.0f);
                        } else {
                            za9Var2.getLayoutParams().height = pl.M(22.0f) + pl.M(52.0f) + max;
                        }
                        ((FrameLayout.LayoutParams) za9Var2.A0.getLayoutParams()).topMargin = max;
                        ((FrameLayout.LayoutParams) za9Var2.b.getLayoutParams()).topMargin = max;
                        za9Var2.g1 = true;
                    }
                    int totalWidth = this.a.getTotalWidth();
                    up8 swipeBack = this.b.getSwipeBack();
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b;
                    View childAt = swipeBack != null ? actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().getChildAt(0) : actionBarPopupWindow$ActionBarPopupWindowLayout.getChildAt(0);
                    int M = pl.M(36.0f) + pl.M(f) + pl.M(f) + childAt.getMeasuredWidth();
                    int hintTextWidth = this.a.getHintTextWidth();
                    if (hintTextWidth > M) {
                        M = hintTextWidth;
                    } else if (M > measuredWidth) {
                        M = measuredWidth;
                    }
                    this.a.H = pl.M(36.0f);
                    if (this.a.n()) {
                        this.a.getLayoutParams().width = totalWidth;
                        this.a.H = Math.max((totalWidth - childAt.getMeasuredWidth()) - pl.M(36.0f), pl.M(36.0f));
                    } else if (totalWidth > M) {
                        int M2 = ((M - pl.M(f)) / pl.M(36.0f)) + 1;
                        int M3 = pl.M(8.0f) + (pl.M(36.0f) * M2);
                        if (pl.M(f2) + hintTextWidth > M3) {
                            M3 = pl.M(f2) + hintTextWidth;
                        }
                        if (M3 <= totalWidth && M2 != this.a.getItemsCount()) {
                            totalWidth = M3;
                        }
                        this.a.getLayoutParams().width = totalWidth;
                    } else {
                        this.a.getLayoutParams().width = -2;
                    }
                    if (this.a.getMeasuredWidth() == measuredWidth && this.a.n()) {
                        float measuredWidth3 = (measuredWidth - childAt.getMeasuredWidth()) * 0.25f;
                        this.e = measuredWidth3;
                        int i7 = (int) (r7.H - measuredWidth3);
                        this.a.H = i7;
                        if (i7 < pl.M(36.0f)) {
                            this.e = 0.0f;
                            this.a.H = pl.M(36.0f);
                        }
                        b();
                    } else {
                        int measuredWidth4 = this.b.getSwipeBack() != null ? this.b.getSwipeBack().getMeasuredWidth() - this.b.getSwipeBack().getChildAt(0).getMeasuredWidth() : 0;
                        if (this.a.getLayoutParams().width != -2 && this.a.getLayoutParams().width + measuredWidth4 > measuredWidth) {
                            measuredWidth4 = pl.M(8.0f) + (measuredWidth - this.a.getLayoutParams().width);
                        }
                        r6 = measuredWidth4 >= 0 ? measuredWidth4 : 0;
                        ((LinearLayout.LayoutParams) this.a.getLayoutParams()).rightMargin = r6;
                        this.e = 0.0f;
                        b();
                    }
                    if (this.c != null) {
                        boolean n = this.a.n();
                        FrameLayout frameLayout = this.c;
                        if (n) {
                            frameLayout.getLayoutParams().width = pl.M(f) + childAt.getMeasuredWidth();
                            b();
                        } else {
                            frameLayout.getLayoutParams().width = -1;
                        }
                        up8 swipeBack2 = this.b.getSwipeBack();
                        FrameLayout frameLayout2 = this.c;
                        if (swipeBack2 != null) {
                            ((LinearLayout.LayoutParams) frameLayout2.getLayoutParams()).rightMargin = pl.M(36.0f) + r6;
                        } else {
                            ((LinearLayout.LayoutParams) frameLayout2.getLayoutParams()).rightMargin = pl.M(36.0f);
                        }
                    }
                    super.onMeasure(i3, makeMeasureSpec);
                }
                if (z) {
                    setMeasuredDimension(getMeasuredWidthAndState() | 16777216, getMeasuredHeightAndState());
                }
                this.d = getMeasuredHeight();
            }
        }
        z = false;
        za9Var = this.a;
        if (za9Var != null) {
        }
        super.onMeasure(i3, makeMeasureSpec);
        if (z) {
        }
        this.d = getMeasuredHeight();
    }

    public void setExpandSize(float f) {
        this.b.setTranslationY(f);
        this.n = f;
        a();
    }

    public void setMaxHeight(int i) {
        this.d = i;
    }

    public void setPopupAlpha(float f) {
        this.b.setAlpha(f);
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.setAlpha(f);
        }
    }

    public void setPopupWindowLayout(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setOnSizeChangedListener(new e92((Object) this, (Object) actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 6));
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            up8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            swipeBack.y.add(new hf2(this, (byte) 0));
        }
    }

    public void setReactionsLayout(za9 za9Var) {
        this.a = za9Var;
        if (za9Var != null) {
            za9Var.setChatScrimView(this);
        }
    }

    public void setReactionsTransitionProgress(float f) {
        this.b.setReactionsTransitionProgress(f);
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.setAlpha(f);
            float f2 = (f * 0.5f) + 0.5f;
            this.c.setPivotX(r0.getMeasuredWidth());
            this.c.setPivotY(0.0f);
            this.r = (1.0f - f) * (-this.b.getMeasuredHeight());
            a();
            this.c.setScaleX(f2);
            this.c.setScaleY(f2);
        }
    }
}

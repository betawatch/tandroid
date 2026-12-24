// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ac1 extends i6b {
    public final /* synthetic */ byte a0;
    public Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ac1(byte b, Context context, Object obj) {
        super(context, null);
        this.a0 = b;
        this.b0 = obj;
    }

    @Override // i6b
    public final boolean H() {
        switch (this.a0) {
            case 3:
            case 9:
                return false;
            default:
                return super.H();
        }
    }

    @Override // i6b
    public final boolean I() {
        switch (this.a0) {
            case 9:
                return false;
            default:
                return super.I();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        switch (this.a0) {
            case 2:
                if (view instanceof p94) {
                    ViewGroup.LayoutParams layoutParams = ((p94) view).getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    }
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) layoutParams).gravity = 87;
                    }
                    view.setLayoutParams(layoutParams);
                }
                super.addView(view);
                break;
            default:
                super.addView(view);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ka5 ka5Var;
        switch (this.a0) {
            case 4:
                super.dispatchDraw(canvas);
                break;
            case 8:
                rua ruaVar = (rua) this.b0;
                ruaVar.x0();
                super.dispatchDraw(canvas);
                ka5Var = ((e) ruaVar).glassEngine;
                ka5Var.g();
                if (!ruaVar.R) {
                    cn.P(canvas, this, ruaVar.getThemedColor(l8c.X5), ruaVar.h0, 1.0f);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a0) {
            case 6:
                if (motionEvent.getY() < ((aj7) this.b0).a0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // i6b
    public final Drawable getNewDrawable() {
        switch (this.a0) {
            case 3:
                if (!yxa.B0) {
                    break;
                } else {
                    int v0 = l8c.v0(null, l8c.oa, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.b0;
                    if (colorDrawable == null || colorDrawable.getColor() != v0) {
                        this.b0 = new ColorDrawable(v0);
                    }
                    break;
                }
            case 6:
                Drawable m = ((wx1) ((aj7) this.b0).g0.J).m();
                if (m == null) {
                    break;
                }
                break;
        }
        return super.getNewDrawable();
    }

    @Override // i6b
    public final boolean getNewDrawableMotion() {
        switch (this.a0) {
            case 3:
                return !yxa.B0 && super.getNewDrawableMotion();
            default:
                return super.getNewDrawableMotion();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0235  */
    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        bo4 bo4Var;
        int i13;
        int i14;
        int i15;
        int i16;
        b36 b36Var;
        int i17 = 80;
        int i18 = 5;
        int i19 = -1;
        int i20 = 8;
        int i21 = 1;
        int i22 = 0;
        switch (this.a0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((mc1) this.b0).i0();
                break;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ContactsActivity contactsActivity = (ContactsActivity) this.b0;
                contactsActivity.j0();
                c5b c5bVar = contactsActivity.n;
                if (c5bVar != null) {
                    hz2 hz2Var = contactsActivity.b;
                    c5bVar.Y((hz2Var == null || hz2Var.M) ? false : true, true);
                }
                contactsActivity.k0();
                break;
            case 2:
                int childCount = getChildCount();
                int J = J();
                int paddingLeft = getPaddingLeft();
                int paddingRight = (i3 - i) - getPaddingRight();
                int paddingTop = getPaddingTop();
                int i23 = i4 - i2;
                int paddingBottom = i23 - getPaddingBottom();
                int i24 = 0;
                while (i24 < childCount) {
                    View childAt = getChildAt(i24);
                    if (childAt.getVisibility() != i20) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i25 = layoutParams.gravity;
                        if (i25 == -1) {
                            i25 = 51;
                        }
                        int absoluteGravity = Gravity.getAbsoluteGravity(i25, getLayoutDirection());
                        int i26 = i25 & j38.w1;
                        int i27 = absoluteGravity & 7;
                        if (i27 == i21) {
                            i6 = (((paddingRight - paddingLeft) - measuredWidth) / 2) + paddingLeft + layoutParams.leftMargin;
                            i7 = layoutParams.rightMargin;
                        } else if (i27 != 5) {
                            i8 = layoutParams.leftMargin + paddingLeft;
                            if (i26 == 16) {
                                if (i26 == 48) {
                                    i13 = layoutParams.topMargin;
                                } else if (i26 != i17) {
                                    i13 = layoutParams.topMargin;
                                } else {
                                    i9 = paddingBottom - measuredHeight;
                                    i10 = layoutParams.bottomMargin;
                                }
                                i11 = i13 + paddingTop;
                                if (childAt instanceof p94) {
                                    WeakHashMap weakHashMap = m4d.a;
                                    rqd a = f4d.a(this);
                                    if (a != null) {
                                        i5 = 8;
                                        i12 = a.a.f(8).d;
                                    } else {
                                        i5 = 8;
                                        i12 = 0;
                                    }
                                    i11 = (i12 <= 0 || (bo4Var = ((go4) this.b0).O) == null || !bo4Var.b.y) ? cn.S1() ? i23 - measuredHeight : (i23 + J) - measuredHeight : (i23 - i12) - cn.M(200.0f);
                                } else {
                                    i5 = 8;
                                }
                                childAt.layout(i8, i11, i8 + measuredWidth, i11 + measuredHeight);
                            } else {
                                i9 = (((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                                i10 = layoutParams.bottomMargin;
                            }
                            i11 = i9 - i10;
                            if (childAt instanceof p94) {
                            }
                            childAt.layout(i8, i11, i8 + measuredWidth, i11 + measuredHeight);
                        } else {
                            i6 = paddingRight - measuredWidth;
                            i7 = layoutParams.rightMargin;
                        }
                        i8 = i6 - i7;
                        if (i26 == 16) {
                        }
                        i11 = i9 - i10;
                        if (childAt instanceof p94) {
                        }
                        childAt.layout(i8, i11, i8 + measuredWidth, i11 + measuredHeight);
                    } else {
                        i5 = i20;
                    }
                    i24++;
                    i20 = i5;
                    i17 = 80;
                    i21 = 1;
                }
                K();
                break;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                cj6 cj6Var = (cj6) this.b0;
                int scrollY = cj6Var.N.getScrollY();
                super.onLayout(z, i, i2, i3, i4);
                if (scrollY != cj6Var.N.getScrollY()) {
                    cj6Var.N.setTranslationY(r0.getScrollY() - scrollY);
                    cj6Var.N.animate().cancel();
                    cj6Var.N.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
                    break;
                }
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b0;
                int childCount2 = getChildCount();
                int emojiPadding = J() <= cn.M(20.0f) ? popupNotificationActivity.b.getEmojiPadding() : 0;
                while (i22 < childCount2) {
                    View childAt2 = getChildAt(i22);
                    if (childAt2.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt2.getLayoutParams();
                        int measuredWidth2 = childAt2.getMeasuredWidth();
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        int i28 = layoutParams2.gravity;
                        if (i28 == i19) {
                            i28 = 51;
                        }
                        int i29 = i28 & j38.w1;
                        int i30 = i28 & 7;
                        int i31 = i30 != 1 ? i30 != i18 ? layoutParams2.leftMargin : (i3 - measuredWidth2) - layoutParams2.rightMargin : ((((i3 - i) - measuredWidth2) / 2) + layoutParams2.leftMargin) - layoutParams2.rightMargin;
                        if (i29 == 16) {
                            i14 = ((((i4 - emojiPadding) - i2) - measuredHeight2) / 2) + layoutParams2.topMargin;
                            i15 = layoutParams2.bottomMargin;
                        } else if (i29 != 80) {
                            i16 = layoutParams2.topMargin;
                            if (!popupNotificationActivity.b.a1(childAt2)) {
                                i16 = getMeasuredHeight();
                                if (emojiPadding != 0) {
                                    i16 -= emojiPadding;
                                }
                            } else if (childAt2 == popupNotificationActivity.b.F2) {
                                i16 = ((popupNotificationActivity.I.getMeasuredHeight() + popupNotificationActivity.I.getTop()) - childAt2.getMeasuredHeight()) - layoutParams2.bottomMargin;
                                i31 = ((popupNotificationActivity.I.getMeasuredWidth() + popupNotificationActivity.I.getLeft()) - childAt2.getMeasuredWidth()) - layoutParams2.rightMargin;
                            }
                            childAt2.layout(i31, i16, measuredWidth2 + i31, measuredHeight2 + i16);
                        } else {
                            i14 = ((i4 - emojiPadding) - i2) - measuredHeight2;
                            i15 = layoutParams2.bottomMargin;
                        }
                        i16 = i14 - i15;
                        if (!popupNotificationActivity.b.a1(childAt2)) {
                        }
                        childAt2.layout(i31, i16, measuredWidth2 + i31, measuredHeight2 + i16);
                    }
                    i22++;
                    i18 = 5;
                    i19 = -1;
                }
                K();
                break;
            case 10:
                int measuredHeight3 = getMeasuredHeight();
                usc uscVar = (usc) this.b0;
                if (uscVar.e0.getVisibility() == 8 || J() >= cn.M(20.0f)) {
                    uscVar.w.layout(0, 0, getMeasuredWidth(), measuredHeight3);
                    uscVar.e0.layout(0, measuredHeight3, getMeasuredWidth(), uscVar.e0.getMeasuredHeight() + measuredHeight3);
                } else {
                    b36Var = ((e) uscVar).mSystemInsets;
                    int M = (measuredHeight3 - b36Var.d) - cn.M(230.0f);
                    uscVar.w.layout(0, 0, getMeasuredWidth(), M);
                    uscVar.e0.layout(0, M, getMeasuredWidth(), uscVar.e0.getMeasuredHeight() + M);
                }
                for (int i32 = 0; i32 < getChildCount(); i32++) {
                    View childAt3 = getChildAt(i32);
                    if (childAt3 != uscVar.w && childAt3 != uscVar.e0 && childAt3.getVisibility() != 8) {
                        childAt3.layout(0, 0, childAt3.getMeasuredWidth(), childAt3.getMeasuredHeight());
                    }
                }
                K();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        v4b v4bVar;
        int i3;
        b36 b36Var;
        switch (this.a0) {
            case 0:
                ((mc1) this.b0).j0();
                super.onMeasure(i, i2);
                break;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.b0;
                v4bVar = ((e) contactsActivity).simpleActionBar;
                measureChildWithMargins(v4bVar, i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) contactsActivity.c.getLayoutParams()).topMargin = contactsActivity.d.getPaddingTop() + ((ViewGroup.MarginLayoutParams) contactsActivity.d.getLayoutParams()).topMargin;
                super.onMeasure(i, i2);
                break;
            case 2:
            case 3:
            case 6:
            case 8:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                cj6 cj6Var = (cj6) this.b0;
                super.onMeasure(i, i2);
                J();
                int i4 = this.f;
                if (i4 != 0 && i4 < cn.M(20.0f)) {
                    cj6Var.J.clearFocus();
                    cj6Var.O.clearFocus();
                }
                cj6Var.L.setVisibility(this.f > cn.M(20.0f) ? 8 : 0);
                break;
            case 5:
                ev6 ev6Var = (ev6) this.b0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ev6Var.R.getLayoutParams();
                int M = ev6Var.H1() ? cn.M(226.0f) : 0;
                if (ev6Var.H1() && J() > cn.M(20.0f)) {
                    M -= J();
                }
                w51 w51Var = w51.x;
                if (w51Var == null || !w51Var.m) {
                    marginLayoutParams.bottomMargin = cn.M(14.0f) + M;
                } else {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = ds1.h(10.0f, w51.x.e.getMeasuredHeight() + cn.M(14.0f), M);
                }
                r2 = cn.S1() ? 0 : cn.m;
                ((ViewGroup.MarginLayoutParams) ev6Var.Y.getLayoutParams()).topMargin = cn.M(16.0f) + r2;
                ((ViewGroup.MarginLayoutParams) ev6Var.a0.getLayoutParams()).topMargin = cn.M(16.0f) + r2;
                ((ViewGroup.MarginLayoutParams) ev6Var.Z.getLayoutParams()).topMargin = cn.M(16.0f) + r2;
                TextView textView = ev6Var.l0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = cn.M(16.0f) + r2;
                }
                if (ev6Var.s0.getMinimumHeight() != r2) {
                    ev6Var.s0.setMinimumHeight(r2);
                }
                if (J() > cn.M(20.0f) && ev6Var.c.getVisibility() != 8 && !cn.E1() && !ev6Var.e0) {
                    ValueAnimator valueAnimator = ev6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ev6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b0;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (J() <= cn.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i5 = size2;
                int childCount = getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.a1(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (childAt == popupNotificationActivity.b.F2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(10.0f), cn.M(2.0f) + i5), TLObject.FLAG_30));
                        }
                    }
                }
                break;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((b4c) this.b0).c.getMeasuredHeight() + cn.M(24.0f));
                break;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                usc uscVar = (usc) this.b0;
                if (uscVar.e0.getVisibility() == 8 || J() >= cn.M(20.0f)) {
                    i3 = size4;
                } else {
                    int M2 = cn.M(230.0f);
                    b36Var = ((e) uscVar).mSystemInsets;
                    i3 = size4 - (M2 + b36Var.d);
                }
                uscVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                uscVar.e0.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(230.0f), TLObject.FLAG_30));
                while (r2 < getChildCount()) {
                    View childAt2 = getChildAt(r2);
                    if (childAt2 != uscVar.w && childAt2 != uscVar.e0 && childAt2.getVisibility() != 8) {
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30));
                    }
                    r2++;
                }
                break;
        }
    }

    @Override // i6b, e8c
    public final void updateColors() {
        switch (this.a0) {
            case 8:
                try {
                    ((rua) this.b0).y0();
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ac1(Context context, hx5 hx5Var) {
        super(context, hx5Var);
        this.a0 = (byte) 3;
    }
}

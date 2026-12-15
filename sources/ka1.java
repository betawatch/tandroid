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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ka1 extends nwa {
    public final /* synthetic */ byte U;
    public Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ka1(byte b, Context context, Object obj) {
        super(context, null);
        this.U = b;
        this.V = obj;
    }

    @Override // nwa
    public final boolean H() {
        switch (this.U) {
            case 3:
            case 9:
                return false;
            default:
                return super.H();
        }
    }

    @Override // nwa
    public final boolean I() {
        switch (this.U) {
            case 9:
                return false;
            default:
                return super.I();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        switch (this.U) {
            case 2:
                if (view instanceof p54) {
                    ViewGroup.LayoutParams layoutParams = ((p54) view).getLayoutParams();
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
        m45 m45Var;
        switch (this.U) {
            case 4:
                super.dispatchDraw(canvas);
                break;
            case 8:
                ala alaVar = (ala) this.V;
                alaVar.q0();
                super.dispatchDraw(canvas);
                m45Var = ((e) alaVar).glassEngine;
                m45Var.g();
                if (!alaVar.O) {
                    bm.P(canvas, this, alaVar.getThemedColor(eyb.X5), alaVar.e0, 1.0f);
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
        switch (this.U) {
            case 6:
                if (motionEvent.getY() < ((xb7) this.V).U) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // nwa
    public final Drawable getNewDrawable() {
        switch (this.U) {
            case 3:
                if (!hoa.C0) {
                    break;
                } else {
                    int v0 = eyb.v0(null, eyb.oa, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.V;
                    if (colorDrawable == null || colorDrawable.getColor() != v0) {
                        this.V = new ColorDrawable(v0);
                    }
                    break;
                }
            case 6:
                Drawable m = ((ew1) ((xb7) this.V).d0.G).m();
                if (m == null) {
                    break;
                }
                break;
        }
        return super.getNewDrawable();
    }

    @Override // nwa
    public final boolean getNewDrawableMotion() {
        switch (this.U) {
            case 3:
                return !hoa.C0 && super.getNewDrawableMotion();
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
    @Override // nwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        ij4 ij4Var;
        int i13;
        int i14;
        int i15;
        int i16;
        vw5 vw5Var;
        int i17 = 80;
        int i18 = 5;
        int i19 = -1;
        int i20 = 8;
        int i21 = 1;
        int i22 = 0;
        switch (this.U) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((wa1) this.V).c0();
                break;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ContactsActivity contactsActivity = (ContactsActivity) this.V;
                contactsActivity.d0();
                jva jvaVar = contactsActivity.n;
                if (jvaVar != null) {
                    ax2 ax2Var = contactsActivity.b;
                    jvaVar.Y((ax2Var == null || ax2Var.J) ? false : true, true);
                }
                contactsActivity.e0();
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
                        int i26 = i25 & sv7.w1;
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
                                if (childAt instanceof p54) {
                                    WeakHashMap weakHashMap = trc.a;
                                    pdd a = mrc.a(this);
                                    if (a != null) {
                                        i5 = 8;
                                        i12 = a.a.f(8).d;
                                    } else {
                                        i5 = 8;
                                        i12 = 0;
                                    }
                                    i11 = (i12 <= 0 || (ij4Var = ((nj4) this.V).L) == null || !ij4Var.b.y) ? bm.R1() ? i23 - measuredHeight : (i23 + J) - measuredHeight : (i23 - i12) - bm.M(200.0f);
                                } else {
                                    i5 = 8;
                                }
                                childAt.layout(i8, i11, i8 + measuredWidth, i11 + measuredHeight);
                            } else {
                                i9 = (((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                                i10 = layoutParams.bottomMargin;
                            }
                            i11 = i9 - i10;
                            if (childAt instanceof p54) {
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
                        if (childAt instanceof p54) {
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
                nc6 nc6Var = (nc6) this.V;
                int scrollY = nc6Var.K.getScrollY();
                super.onLayout(z, i, i2, i3, i4);
                if (scrollY != nc6Var.K.getScrollY()) {
                    nc6Var.K.setTranslationY(r0.getScrollY() - scrollY);
                    nc6Var.K.animate().cancel();
                    nc6Var.K.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
                    break;
                }
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.V;
                int childCount2 = getChildCount();
                int emojiPadding = J() <= bm.M(20.0f) ? popupNotificationActivity.b.getEmojiPadding() : 0;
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
                        int i29 = i28 & sv7.w1;
                        int i30 = i28 & 7;
                        int i31 = i30 != 1 ? i30 != i18 ? layoutParams2.leftMargin : (i3 - measuredWidth2) - layoutParams2.rightMargin : ((((i3 - i) - measuredWidth2) / 2) + layoutParams2.leftMargin) - layoutParams2.rightMargin;
                        if (i29 == 16) {
                            i14 = ((((i4 - emojiPadding) - i2) - measuredHeight2) / 2) + layoutParams2.topMargin;
                            i15 = layoutParams2.bottomMargin;
                        } else if (i29 != 80) {
                            i16 = layoutParams2.topMargin;
                            if (!popupNotificationActivity.b.U0(childAt2)) {
                                i16 = getMeasuredHeight();
                                if (emojiPadding != 0) {
                                    i16 -= emojiPadding;
                                }
                            } else if (childAt2 == popupNotificationActivity.b.C2) {
                                i16 = ((popupNotificationActivity.F.getMeasuredHeight() + popupNotificationActivity.F.getTop()) - childAt2.getMeasuredHeight()) - layoutParams2.bottomMargin;
                                i31 = ((popupNotificationActivity.F.getMeasuredWidth() + popupNotificationActivity.F.getLeft()) - childAt2.getMeasuredWidth()) - layoutParams2.rightMargin;
                            }
                            childAt2.layout(i31, i16, measuredWidth2 + i31, measuredHeight2 + i16);
                        } else {
                            i14 = ((i4 - emojiPadding) - i2) - measuredHeight2;
                            i15 = layoutParams2.bottomMargin;
                        }
                        i16 = i14 - i15;
                        if (!popupNotificationActivity.b.U0(childAt2)) {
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
                vhc vhcVar = (vhc) this.V;
                if (vhcVar.b0.getVisibility() == 8 || J() >= bm.M(20.0f)) {
                    vhcVar.w.layout(0, 0, getMeasuredWidth(), measuredHeight3);
                    vhcVar.b0.layout(0, measuredHeight3, getMeasuredWidth(), vhcVar.b0.getMeasuredHeight() + measuredHeight3);
                } else {
                    vw5Var = ((e) vhcVar).mSystemInsets;
                    int M = (measuredHeight3 - vw5Var.d) - bm.M(230.0f);
                    vhcVar.w.layout(0, 0, getMeasuredWidth(), M);
                    vhcVar.b0.layout(0, M, getMeasuredWidth(), vhcVar.b0.getMeasuredHeight() + M);
                }
                for (int i32 = 0; i32 < getChildCount(); i32++) {
                    View childAt3 = getChildAt(i32);
                    if (childAt3 != vhcVar.w && childAt3 != vhcVar.b0 && childAt3.getVisibility() != 8) {
                        childAt3.layout(0, 0, childAt3.getMeasuredWidth(), childAt3.getMeasuredHeight());
                    }
                }
                K();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        cva cvaVar;
        int i3;
        vw5 vw5Var;
        switch (this.U) {
            case 0:
                ((wa1) this.V).d0();
                super.onMeasure(i, i2);
                break;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.V;
                cvaVar = ((e) contactsActivity).simpleActionBar;
                measureChildWithMargins(cvaVar, i, 0, i2, 0);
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
                nc6 nc6Var = (nc6) this.V;
                super.onMeasure(i, i2);
                J();
                int i4 = this.f;
                if (i4 != 0 && i4 < bm.M(20.0f)) {
                    nc6Var.G.clearFocus();
                    nc6Var.L.clearFocus();
                }
                nc6Var.I.setVisibility(this.f > bm.M(20.0f) ? 8 : 0);
                break;
            case 5:
                lo6 lo6Var = (lo6) this.V;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lo6Var.O.getLayoutParams();
                int M = lo6Var.t1() ? bm.M(226.0f) : 0;
                if (lo6Var.t1() && J() > bm.M(20.0f)) {
                    M -= J();
                }
                e41 e41Var = e41.x;
                if (e41Var == null || !e41Var.m) {
                    marginLayoutParams.bottomMargin = bm.M(14.0f) + M;
                } else {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = ds1.k(10.0f, e41.x.e.getMeasuredHeight() + bm.M(14.0f), M);
                }
                r2 = bm.R1() ? 0 : bm.m;
                ((ViewGroup.MarginLayoutParams) lo6Var.V.getLayoutParams()).topMargin = bm.M(16.0f) + r2;
                ((ViewGroup.MarginLayoutParams) lo6Var.X.getLayoutParams()).topMargin = bm.M(16.0f) + r2;
                ((ViewGroup.MarginLayoutParams) lo6Var.W.getLayoutParams()).topMargin = bm.M(16.0f) + r2;
                TextView textView = lo6Var.i0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = bm.M(16.0f) + r2;
                }
                if (lo6Var.p0.getMinimumHeight() != r2) {
                    lo6Var.p0.setMinimumHeight(r2);
                }
                if (J() > bm.M(20.0f) && lo6Var.c.getVisibility() != 8 && !bm.D1() && !lo6Var.b0) {
                    ValueAnimator valueAnimator = lo6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    lo6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.V;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (J() <= bm.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i5 = size2;
                int childCount = getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.U0(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (childAt == popupNotificationActivity.b.C2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), bm.M(2.0f) + i5), TLObject.FLAG_30));
                        }
                    }
                }
                break;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((wtb) this.V).c.getMeasuredHeight() + bm.M(24.0f));
                break;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                vhc vhcVar = (vhc) this.V;
                if (vhcVar.b0.getVisibility() == 8 || J() >= bm.M(20.0f)) {
                    i3 = size4;
                } else {
                    int M2 = bm.M(230.0f);
                    vw5Var = ((e) vhcVar).mSystemInsets;
                    i3 = size4 - (M2 + vw5Var.d);
                }
                vhcVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                vhcVar.b0.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(230.0f), TLObject.FLAG_30));
                while (r2 < getChildCount()) {
                    View childAt2 = getChildAt(r2);
                    if (childAt2 != vhcVar.w && childAt2 != vhcVar.b0 && childAt2.getVisibility() != 8) {
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30));
                    }
                    r2++;
                }
                break;
        }
    }

    @Override // nwa, xxb
    public final void updateColors() {
        switch (this.U) {
            case 8:
                try {
                    ((ala) this.V).r0();
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ka1(Context context, gr5 gr5Var) {
        super(context, gr5Var);
        this.U = (byte) 3;
    }
}

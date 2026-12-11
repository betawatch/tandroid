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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ha1 extends bva {
    public final /* synthetic */ byte T;
    public Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha1(byte b, Context context, Object obj) {
        super(context, null);
        this.T = b;
        this.U = obj;
    }

    @Override // bva
    public final boolean H() {
        switch (this.T) {
            case 3:
            case 9:
                return false;
            default:
                return super.H();
        }
    }

    @Override // bva
    public final boolean I() {
        switch (this.T) {
            case 9:
                return false;
            default:
                return super.I();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        switch (this.T) {
            case 2:
                if (view instanceof y44) {
                    ViewGroup.LayoutParams layoutParams = ((y44) view).getLayoutParams();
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
        y35 y35Var;
        switch (this.T) {
            case 4:
                super.dispatchDraw(canvas);
                break;
            case 8:
                mja mjaVar = (mja) this.U;
                mjaVar.q0();
                super.dispatchDraw(canvas);
                y35Var = ((e) mjaVar).glassEngine;
                y35Var.g();
                if (!mjaVar.O) {
                    am.P(canvas, this, mjaVar.getThemedColor(jwb.d6), mjaVar.e0, 1.0f);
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
        switch (this.T) {
            case 6:
                if (motionEvent.getY() < ((ya7) this.U).U) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // bva
    public final Drawable getNewDrawable() {
        switch (this.T) {
            case 3:
                if (!uma.C0) {
                    break;
                } else {
                    int x0 = jwb.x0(null, jwb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.U;
                    if (colorDrawable == null || colorDrawable.getColor() != x0) {
                        this.U = new ColorDrawable(x0);
                    }
                    break;
                }
            case 6:
                Drawable m = ((fw1) ((ya7) this.U).d0.G).m();
                if (m == null) {
                    break;
                }
                break;
        }
        return super.getNewDrawable();
    }

    @Override // bva
    public final boolean getNewDrawableMotion() {
        switch (this.T) {
            case 3:
                return !uma.C0 && super.getNewDrawableMotion();
            default:
                return super.getNewDrawableMotion();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x023d  */
    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        ti4 ti4Var;
        int i9;
        int i10;
        int i11;
        int i12;
        xv5 xv5Var;
        int i13 = 16;
        int i14 = 5;
        int i15 = -1;
        int i16 = 8;
        int i17 = 1;
        int i18 = 0;
        switch (this.T) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((ta1) this.U).c0();
                break;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ContactsActivity contactsActivity = (ContactsActivity) this.U;
                contactsActivity.d0();
                xta xtaVar = contactsActivity.n;
                if (xtaVar != null) {
                    nw2 nw2Var = contactsActivity.b;
                    xtaVar.Y((nw2Var == null || nw2Var.J) ? false : true, true);
                }
                contactsActivity.e0();
                break;
            case 2:
                int childCount = getChildCount();
                int J = J();
                int paddingLeft = getPaddingLeft();
                int paddingRight = (i3 - i) - getPaddingRight();
                int paddingTop = getPaddingTop();
                int i19 = i4 - i2;
                int paddingBottom = i19 - getPaddingBottom();
                int i20 = 0;
                while (i20 < childCount) {
                    View childAt = getChildAt(i20);
                    if (childAt.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i21 = layoutParams.gravity;
                        if (i21 == -1) {
                            i21 = 51;
                        }
                        int absoluteGravity = Gravity.getAbsoluteGravity(i21, getLayoutDirection());
                        int i22 = i21 & ru7.w1;
                        int i23 = absoluteGravity & 7;
                        if (i23 == i17) {
                            i5 = (((paddingRight - paddingLeft) - measuredWidth) / 2) + paddingLeft + layoutParams.leftMargin;
                            i6 = layoutParams.rightMargin;
                        } else if (i23 != 5) {
                            i7 = layoutParams.leftMargin + paddingLeft;
                            if (i22 == i13) {
                                if (i22 == 48) {
                                    i9 = layoutParams.topMargin;
                                } else if (i22 != 80) {
                                    i9 = layoutParams.topMargin;
                                } else {
                                    i8 = (paddingBottom - measuredHeight) - layoutParams.bottomMargin;
                                }
                                i8 = i9 + paddingTop;
                            } else {
                                i8 = (((((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                            }
                            if (childAt instanceof y44) {
                                WeakHashMap weakHashMap = qpc.a;
                                kbd a = jpc.a(this);
                                int i24 = a != null ? a.a.f(8).d : 0;
                                i8 = (i24 <= 0 || (ti4Var = ((yi4) this.U).L) == null || !ti4Var.b.y) ? am.R1() ? i19 - measuredHeight : (i19 + J) - measuredHeight : (i19 - i24) - am.M(200.0f);
                            }
                            childAt.layout(i7, i8, measuredWidth + i7, i8 + measuredHeight);
                        } else {
                            i5 = paddingRight - measuredWidth;
                            i6 = layoutParams.rightMargin;
                        }
                        i7 = i5 - i6;
                        if (i22 == i13) {
                        }
                        if (childAt instanceof y44) {
                        }
                        childAt.layout(i7, i8, measuredWidth + i7, i8 + measuredHeight);
                    }
                    i20++;
                    i13 = 16;
                    i17 = 1;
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
                ob6 ob6Var = (ob6) this.U;
                int scrollY = ob6Var.K.getScrollY();
                super.onLayout(z, i, i2, i3, i4);
                if (scrollY != ob6Var.K.getScrollY()) {
                    ob6Var.K.setTranslationY(r0.getScrollY() - scrollY);
                    ob6Var.K.animate().cancel();
                    ob6Var.K.animate().translationY(0.0f).setDuration(250L).setInterpolator(jb.w).start();
                    break;
                }
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.U;
                int childCount2 = getChildCount();
                int emojiPadding = J() <= am.M(20.0f) ? popupNotificationActivity.b.getEmojiPadding() : 0;
                while (i18 < childCount2) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != i16) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt2.getLayoutParams();
                        int measuredWidth2 = childAt2.getMeasuredWidth();
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        int i25 = layoutParams2.gravity;
                        if (i25 == i15) {
                            i25 = 51;
                        }
                        int i26 = i25 & ru7.w1;
                        int i27 = i25 & 7;
                        int i28 = i27 != 1 ? i27 != i14 ? layoutParams2.leftMargin : (i3 - measuredWidth2) - layoutParams2.rightMargin : ((((i3 - i) - measuredWidth2) / 2) + layoutParams2.leftMargin) - layoutParams2.rightMargin;
                        if (i26 == 16) {
                            i10 = ((((i4 - emojiPadding) - i2) - measuredHeight2) / 2) + layoutParams2.topMargin;
                            i11 = layoutParams2.bottomMargin;
                        } else if (i26 != 80) {
                            i12 = layoutParams2.topMargin;
                            if (!popupNotificationActivity.b.U0(childAt2)) {
                                i12 = getMeasuredHeight();
                                if (emojiPadding != 0) {
                                    i12 -= emojiPadding;
                                }
                            } else if (childAt2 == popupNotificationActivity.b.C2) {
                                i12 = ((popupNotificationActivity.F.getMeasuredHeight() + popupNotificationActivity.F.getTop()) - childAt2.getMeasuredHeight()) - layoutParams2.bottomMargin;
                                i28 = ((popupNotificationActivity.F.getMeasuredWidth() + popupNotificationActivity.F.getLeft()) - childAt2.getMeasuredWidth()) - layoutParams2.rightMargin;
                            }
                            childAt2.layout(i28, i12, i28 + measuredWidth2, measuredHeight2 + i12);
                        } else {
                            i10 = ah4.f(i4, emojiPadding, i2, measuredHeight2);
                            i11 = layoutParams2.bottomMargin;
                        }
                        i12 = i10 - i11;
                        if (!popupNotificationActivity.b.U0(childAt2)) {
                        }
                        childAt2.layout(i28, i12, i28 + measuredWidth2, measuredHeight2 + i12);
                    }
                    i18++;
                    i14 = 5;
                    i15 = -1;
                    i16 = 8;
                }
                K();
                break;
            case 10:
                int measuredHeight3 = getMeasuredHeight();
                tfc tfcVar = (tfc) this.U;
                if (tfcVar.b0.getVisibility() == 8 || J() >= am.M(20.0f)) {
                    tfcVar.w.layout(0, 0, getMeasuredWidth(), measuredHeight3);
                    tfcVar.b0.layout(0, measuredHeight3, getMeasuredWidth(), tfcVar.b0.getMeasuredHeight() + measuredHeight3);
                } else {
                    xv5Var = ((e) tfcVar).mSystemInsets;
                    int M = (measuredHeight3 - xv5Var.d) - am.M(230.0f);
                    tfcVar.w.layout(0, 0, getMeasuredWidth(), M);
                    tfcVar.b0.layout(0, M, getMeasuredWidth(), tfcVar.b0.getMeasuredHeight() + M);
                }
                for (int i29 = 0; i29 < getChildCount(); i29++) {
                    View childAt3 = getChildAt(i29);
                    if (childAt3 != tfcVar.w && childAt3 != tfcVar.b0 && childAt3.getVisibility() != 8) {
                        childAt3.layout(0, 0, childAt3.getMeasuredWidth(), childAt3.getMeasuredHeight());
                    }
                }
                K();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qta qtaVar;
        int i3;
        xv5 xv5Var;
        switch (this.T) {
            case 0:
                ((ta1) this.U).d0();
                super.onMeasure(i, i2);
                break;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.U;
                qtaVar = ((e) contactsActivity).simpleActionBar;
                measureChildWithMargins(qtaVar, i, 0, i2, 0);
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
                ob6 ob6Var = (ob6) this.U;
                super.onMeasure(i, i2);
                J();
                int i4 = this.f;
                if (i4 != 0 && i4 < am.M(20.0f)) {
                    ob6Var.G.clearFocus();
                    ob6Var.L.clearFocus();
                }
                ob6Var.I.setVisibility(this.f > am.M(20.0f) ? 8 : 0);
                break;
            case 5:
                nn6 nn6Var = (nn6) this.U;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nn6Var.O.getLayoutParams();
                int M = nn6Var.t1() ? am.M(226.0f) : 0;
                if (nn6Var.t1() && J() > am.M(20.0f)) {
                    M -= J();
                }
                e41 e41Var = e41.x;
                if (e41Var == null || !e41Var.m) {
                    marginLayoutParams.bottomMargin = am.M(14.0f) + M;
                } else {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = j10.A(10.0f, e41.x.e.getMeasuredHeight() + am.M(14.0f), M);
                }
                r2 = am.R1() ? 0 : am.m;
                ((ViewGroup.MarginLayoutParams) nn6Var.V.getLayoutParams()).topMargin = am.M(16.0f) + r2;
                ((ViewGroup.MarginLayoutParams) nn6Var.X.getLayoutParams()).topMargin = am.M(16.0f) + r2;
                ((ViewGroup.MarginLayoutParams) nn6Var.W.getLayoutParams()).topMargin = am.M(16.0f) + r2;
                TextView textView = nn6Var.i0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = am.M(16.0f) + r2;
                }
                if (nn6Var.p0.getMinimumHeight() != r2) {
                    nn6Var.p0.setMinimumHeight(r2);
                }
                if (J() > am.M(20.0f) && nn6Var.c.getVisibility() != 8 && !am.D1() && !nn6Var.b0) {
                    ValueAnimator valueAnimator = nn6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    nn6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.U;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (J() <= am.M(20.0f)) {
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
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(am.M(10.0f), am.M(2.0f) + i5), TLObject.FLAG_30));
                        }
                    }
                }
                break;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((asb) this.U).c.getMeasuredHeight() + am.M(24.0f));
                break;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                tfc tfcVar = (tfc) this.U;
                if (tfcVar.b0.getVisibility() == 8 || J() >= am.M(20.0f)) {
                    i3 = size4;
                } else {
                    int M2 = am.M(230.0f);
                    xv5Var = ((e) tfcVar).mSystemInsets;
                    i3 = size4 - (M2 + xv5Var.d);
                }
                tfcVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                tfcVar.b0.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(230.0f), TLObject.FLAG_30));
                while (r2 < getChildCount()) {
                    View childAt2 = getChildAt(r2);
                    if (childAt2 != tfcVar.w && childAt2 != tfcVar.b0 && childAt2.getVisibility() != 8) {
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30));
                    }
                    r2++;
                }
                break;
        }
    }

    @Override // bva, bwb
    public final void updateColors() {
        switch (this.T) {
            case 8:
                try {
                    ((mja) this.U).r0();
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha1(Context context, iq5 iq5Var) {
        super(context, iq5Var);
        this.T = (byte) 3;
    }
}

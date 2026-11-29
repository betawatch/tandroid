// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kf8 extends spa {
    public final Paint q0;
    public boolean r0;
    public boolean s0;
    public ArrayList t0;
    public final /* synthetic */ PhotoViewer u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf8(PhotoViewer photoViewer, Activity activity, Activity activity2) {
        super(activity, activity2);
        this.u0 = photoViewer;
        Paint paint = new Paint();
        this.q0 = paint;
        setWillNotDraw(false);
        paint.setColor(855638016);
        setLayerType(2, null);
    }

    @Override // spa, rpa
    public final void R() {
        super.R();
        PhotoViewer photoViewer = this.u0;
        if (photoViewer.s1) {
            photoViewer.X0[0].e(2, getKeyboardHeight() <= hm.L(20.0f) ? 1.0f : 0.0f, true);
        }
    }

    public final void X() {
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.t0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.t0 = arrayList;
            }
            arrayList.clear();
            PhotoViewer photoViewer = this.u0;
            if (photoViewer.t4 == 1 || photoViewer.n6 == 1) {
                int measuredHeight = getMeasuredHeight();
                int measuredWidth = getMeasuredWidth();
                this.t0.add(new Rect(0, um8.D(200.0f, measuredHeight, 2), hm.L(100.0f), (hm.L(200.0f) + measuredHeight) / 2));
                this.t0.add(new Rect(measuredWidth - hm.L(100.0f), um8.D(200.0f, measuredHeight, 2), measuredWidth, (hm.L(200.0f) + measuredHeight) / 2));
            }
            setSystemGestureExclusionRects(this.t0);
            invalidate();
        }
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        PhotoViewer photoViewer = this.u0;
        photoViewer.R.m(photoViewer.h0.getContext()).draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        PhotoViewer photoViewer = this.u0;
        npb m = photoViewer.R.m(getContext());
        opb opbVar = m.r;
        if (motionEvent.getAction() == 0) {
            m.h = motionEvent.getX();
            m.n = motionEvent.getY();
            opbVar.e = opbVar.w();
        } else if (opbVar.e && Math.abs(motionEvent.getX() - m.h) < hm.e && Math.abs(motionEvent.getY() - m.n) < hm.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1)) {
            motionEvent.getX();
            motionEvent.getY();
            if (!opbVar.i && opbVar.e) {
                opbVar.e(false);
            }
        }
        if (!photoViewer.R.w()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        photoViewer.R.m(getContext()).onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        PhotoViewer photoViewer = this.u0;
        xe8 xe8Var = photoViewer.g0;
        if (xe8Var == null || !xe8Var.y) {
            return;
        }
        int measuredHeight = ((int) ((photoViewer.Z5 - 1.0f) * xe8Var.getWebView().getMeasuredHeight())) / 2;
        thc thcVar = photoViewer.A1;
        if (thcVar != null && thcVar.j) {
            thcVar.setBounds(photoViewer.g0.getLeft(), (photoViewer.g0.getWebView().getTop() - measuredHeight) + ((int) (photoViewer.X5 / photoViewer.Z5)), photoViewer.g0.getRight(), photoViewer.g0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.X5 / photoViewer.Z5)));
            photoViewer.A1.draw(canvas);
        }
        v1a v1aVar = photoViewer.B1;
        if (v1aVar == null || !v1aVar.a()) {
            return;
        }
        photoViewer.B1.setBounds(photoViewer.g0.getLeft(), (int) ((photoViewer.G.getAlpha() * hm.L(90.0f)) + hm.m), photoViewer.g0.getRight(), photoViewer.g0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.X5 / photoViewer.Z5)));
        photoViewer.B1.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        PhotoViewer photoViewer = this.u0;
        if (view == photoViewer.R.m(photoViewer.h0.getContext()) || view == photoViewer.r5 || view == photoViewer.y4 || view == photoViewer.z4 || view == photoViewer.Y0) {
            return false;
        }
        FrameLayout frameLayout = photoViewer.X7;
        if (view == frameLayout && frameLayout.getTranslationY() > 0.0f && photoViewer.Q0.getTranslationY() == 0.0f) {
            canvas.save();
            canvas.clipRect(photoViewer.X7.getX(), photoViewer.X7.getY(), photoViewer.X7.getX() + photoViewer.X7.getMeasuredWidth(), photoViewer.X7.getBottom());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        try {
            if (view == photoViewer.z2 || view == photoViewer.x4) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        } catch (Throwable unused) {
            return true;
        }
    }

    @Override // rpa
    public final int getBottomPadding() {
        return this.u0.Q0.getHeight();
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new s20(this, (byte) 15));
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        x20 x20Var;
        Canvas canvas2;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.u0;
        photoViewer.Z0(canvas);
        if (hm.m == 0 || (x20Var = photoViewer.G) == null) {
            return;
        }
        int alpha = (int) (x20Var.getAlpha() * 255.0f * 0.498f);
        Paint paint = this.q0;
        paint.setAlpha(alpha);
        if (getPaddingRight() > 0) {
            canvas2 = canvas;
            canvas2.drawRect(getMeasuredWidth() - getPaddingRight(), 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        if (getPaddingLeft() > 0) {
            canvas2.drawRect(0.0f, 0.0f, getPaddingLeft(), getMeasuredHeight(), paint);
        }
        if (getPaddingBottom() > 0) {
            float alpha2 = (1.0f - photoViewer.G.getAlpha()) * hm.N(24.0f);
            canvas2.drawRect(0.0f, (getMeasuredHeight() - getPaddingBottom()) + alpha2, getMeasuredWidth(), getMeasuredHeight() + alpha2, paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    @Override // spa, rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int paddingRight;
        int paddingBottom;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        yd8 yd8Var;
        int top;
        int L;
        int measuredHeight;
        int L2;
        PhotoViewer photoViewer = this.u0;
        if (photoViewer.t5 != null && photoViewer.w5 != null) {
            int L3 = (i3 - i) - hm.L(20.0f);
            photoViewer.w5.setTranslationY(((-L3) / 2.0f) - hm.L(47.0f));
            float f = L3 / 2.0f;
            photoViewer.t5.setTranslationY(hm.L(47.0f) + f);
            photoViewer.s5.setTranslationY(hm.L(47.0f) + f);
            photoViewer.x5.setTranslationY(f + hm.L(95.0f));
        }
        int childCount = getChildCount();
        Q();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                if (childAt == photoViewer.z2) {
                    paddingLeft = i;
                    paddingRight = i3;
                    paddingBottom = i4;
                } else {
                    paddingLeft = getPaddingLeft() + i;
                    paddingRight = i3 - getPaddingRight();
                    paddingBottom = i4 - getPaddingBottom();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i12 = layoutParams.gravity;
                if (i12 == -1) {
                    i12 = 51;
                }
                int i13 = i12 & 7;
                int i14 = i12 & op7.w1;
                if (i13 == 1) {
                    i5 = (((paddingRight - paddingLeft) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i13 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 != 16) {
                        i8 = (((paddingBottom - i2) - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    } else if (i14 != 80) {
                        i10 = layoutParams.topMargin;
                        yd8Var = photoViewer.V1;
                        if (childAt != yd8Var.N) {
                            if (childAt == photoViewer.W1.N) {
                                i10 += photoViewer.G.getMeasuredHeight();
                            } else if (yd8Var.f.l(childAt) || photoViewer.W1.f.l(childAt)) {
                                i10 = ((i4 - i2) - measuredHeight2) + ((photoViewer.s || hm.E) ? 0 : hm.n);
                            } else if (childAt == photoViewer.p1) {
                                i10 = hm.L(5.0f) + photoViewer.G.getMeasuredHeight();
                            } else {
                                float f2 = 40.0f;
                                if (childAt == photoViewer.f1 || childAt == photoViewer.g1 || childAt == photoViewer.h1) {
                                    FrameLayout frameLayout = photoViewer.X7;
                                    if (frameLayout == null || frameLayout.getVisibility() != 0) {
                                        top = photoViewer.Q0.getTop();
                                        if (childAt == photoViewer.g1) {
                                            top -= hm.L(50.0f);
                                        }
                                    } else {
                                        top = photoViewer.X7.getTop();
                                    }
                                    int i15 = photoViewer.d2;
                                    if (i15 != 4 && i15 != 5) {
                                        f2 = 15.0f;
                                    }
                                    L = hm.L(12.0f) + (top - hm.L(f2));
                                    measuredHeight = childAt.getMeasuredHeight();
                                } else {
                                    ArrayList arrayList = photoViewer.j1;
                                    if (arrayList == null || !arrayList.contains(childAt)) {
                                        ArrayList arrayList2 = photoViewer.i1;
                                        if (arrayList2 != null && arrayList2.contains(childAt)) {
                                            FrameLayout frameLayout2 = photoViewer.X7;
                                            int top2 = (frameLayout2 == null || frameLayout2.getVisibility() != 0) ? photoViewer.Q0.getTop() : photoViewer.X7.getTop();
                                            int i16 = photoViewer.d2;
                                            if (i16 != 4 && i16 != 5) {
                                                f2 = 15.0f;
                                            }
                                            L = (hm.L(12.0f) + (top2 - hm.L(f2))) - hm.L(36.0f);
                                            measuredHeight = childAt.getMeasuredHeight();
                                        } else if (childAt == photoViewer.X7) {
                                            i10 -= photoViewer.Q0.getHeight();
                                            if (photoViewer.d2 == 1) {
                                                L2 = hm.L(52.0f);
                                            } else if (photoViewer.V1.getVisibility() == 0) {
                                                L2 = hm.L(56.0f);
                                            }
                                            i10 -= L2;
                                        } else if (childAt == photoViewer.Y1) {
                                            L = ((paddingBottom - i2) - measuredHeight2) - layoutParams.bottomMargin;
                                            measuredHeight = photoViewer.Q0.getHeight();
                                        } else if (childAt == photoViewer.Z1 || childAt == photoViewer.R0) {
                                            i10 = photoViewer.G.getMeasuredHeight();
                                        } else if (childAt == photoViewer.S0) {
                                            L = ((paddingBottom - i2) - measuredHeight2) - layoutParams.bottomMargin;
                                            measuredHeight = photoViewer.Q0.getHeight();
                                        } else if (childAt == photoViewer.Z7) {
                                            i10 = um8.B(31.0f, photoViewer.Q0.getHeight(), i10);
                                        }
                                    } else {
                                        FrameLayout frameLayout3 = photoViewer.X7;
                                        int top3 = (frameLayout3 == null || frameLayout3.getVisibility() != 0) ? photoViewer.Q0.getTop() - hm.L(50.0f) : photoViewer.X7.getTop();
                                        int i17 = photoViewer.d2;
                                        if (i17 != 4 && i17 != 5) {
                                            f2 = 15.0f;
                                        }
                                        L = (hm.L(12.0f) + (top3 - hm.L(f2))) - hm.L(36.0f);
                                        measuredHeight = childAt.getMeasuredHeight();
                                    }
                                }
                                i10 = L - measuredHeight;
                            }
                        }
                        childAt.layout(i7 + paddingLeft, i10, i7 + measuredWidth + paddingLeft, measuredHeight2 + i10);
                    } else {
                        i8 = (paddingBottom - i2) - measuredHeight2;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    yd8Var = photoViewer.V1;
                    if (childAt != yd8Var.N) {
                    }
                    childAt.layout(i7 + paddingLeft, i10, i7 + measuredWidth + paddingLeft, measuredHeight2 + i10);
                } else {
                    i5 = (paddingRight - paddingLeft) - measuredWidth;
                    i6 = layoutParams.rightMargin;
                }
                i7 = i5 - i6;
                if (i14 != 16) {
                }
                i10 = i8 - i9;
                yd8Var = photoViewer.V1;
                if (childAt != yd8Var.N) {
                }
                childAt.layout(i7 + paddingLeft, i10, i7 + measuredWidth + paddingLeft, measuredHeight2 + i10);
            }
        }
        R();
        X();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int q;
        int o;
        kf8 kf8Var = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (kf8Var.getLayoutParams().height > 0) {
            size2 = kf8Var.getLayoutParams().height;
        }
        int i6 = size2;
        kf8Var.setMeasuredDimension(size, i6);
        PhotoViewer photoViewer = kf8Var.u0;
        boolean z = true;
        if (!photoViewer.s1) {
            kf8Var.r0 = true;
            if (photoViewer.j2) {
                Point point = hm.q;
                int i7 = point.x > point.y ? 5 : 10;
                photoViewer.R1.getCurrentView().setMaxLines(i7);
                photoViewer.R1.getNextView().setMaxLines(i7);
            } else {
                photoViewer.R1.getCurrentView().setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                photoViewer.R1.getNextView().setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
            }
            kf8Var.r0 = false;
        }
        int L = photoViewer.j0.getVisibility() != 8 ? hm.L(48.0f) : 0;
        pf5 pf5Var = photoViewer.m1;
        if (pf5Var == null || pf5Var.getVisibility() == 8) {
            i3 = i;
            i4 = 0;
        } else {
            ((ViewGroup.MarginLayoutParams) photoViewer.m1.getLayoutParams()).bottomMargin = L;
            i3 = i;
            kf8Var.measureChildWithMargins(photoViewer.m1, i3, 0, i2, 0);
            int measuredHeight = photoViewer.m1.getMeasuredHeight();
            kf8Var.r0 = true;
            if (hm.O1() || i6 >= size) {
                if (photoViewer.m1.getVisibility() != 0) {
                    photoViewer.m1.setVisibility(0);
                }
            } else if (photoViewer.m1.getVisibility() != 4) {
                photoViewer.m1.setVisibility(4);
            }
            kf8Var.r0 = false;
            i4 = measuredHeight;
        }
        uf8 uf8Var = photoViewer.i3;
        if (uf8Var != null) {
            uf8Var.e = size;
            uf8Var.f = i6;
        }
        int paddingLeft = size - (kf8Var.getPaddingLeft() + kf8Var.getPaddingRight());
        int paddingBottom = i6 - kf8Var.getPaddingBottom();
        int childCount = kf8Var.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = kf8Var.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != photoViewer.m1) {
                ne8 ne8Var = photoViewer.z2;
                if (childAt == ne8Var) {
                    childAt.measure(i3, View.MeasureSpec.makeMeasureSpec(kf8Var.getMeasuredHeight(), TLObject.FLAG_30));
                } else if (childAt == photoViewer.x4) {
                    if (ne8Var == null || ne8Var.getVisibility() != 0) {
                        q = photoViewer.B4.q();
                        o = photoViewer.B4.o();
                    } else {
                        View view = photoViewer.E2 ? photoViewer.D2 : photoViewer.C2;
                        q = view.getMeasuredWidth();
                        o = view.getMeasuredHeight();
                    }
                    if (q == 0 || o == 0) {
                        q = paddingLeft;
                        o = paddingBottom;
                    }
                    photoViewer.x4.measure(View.MeasureSpec.makeMeasureSpec(q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(o, TLObject.FLAG_30));
                } else if (photoViewer.V1.f.l(childAt) || photoViewer.W1.f.l(childAt)) {
                    if (photoViewer.s) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
                    } else if (!hm.E) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height + hm.n, TLObject.FLAG_30));
                    } else if (hm.O1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(320.0f), paddingBottom - hm.m), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom - hm.m, TLObject.FLAG_30));
                    }
                } else if (childAt == photoViewer.U1) {
                    if (photoViewer.n2) {
                        if (kf8Var.s0) {
                            i5 = L + i4;
                            int currentActionBarHeight = (paddingBottom - (a.getCurrentActionBarHeight() + hm.m)) - i5;
                            ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i5;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight, TLObject.FLAG_30));
                        }
                        i5 = L;
                        int currentActionBarHeight2 = (paddingBottom - (a.getCurrentActionBarHeight() + hm.m)) - i5;
                        ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i5;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight2, TLObject.FLAG_30));
                    } else if (!photoViewer.m1.c() || (!hm.O1() && paddingBottom <= paddingLeft)) {
                        kf8Var.s0 = false;
                        i5 = L;
                        int currentActionBarHeight22 = (paddingBottom - (a.getCurrentActionBarHeight() + hm.m)) - i5;
                        ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i5;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight22, TLObject.FLAG_30));
                    } else {
                        i5 = L + i4;
                        kf8Var.s0 = z;
                        int currentActionBarHeight222 = (paddingBottom - (a.getCurrentActionBarHeight() + hm.m)) - i5;
                        ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i5;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight222, TLObject.FLAG_30));
                    }
                } else if (childAt == photoViewer.Z1 || childAt == photoViewer.R0) {
                    childAt.measure(i3, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + hm.m), TLObject.FLAG_30));
                } else if (childAt == photoViewer.W1.N) {
                    childAt.measure(i3, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + hm.m), TLObject.FLAG_30));
                } else {
                    kf8Var.measureChildWithMargins(childAt, i3, 0, i2, 0);
                }
            }
            i8++;
            z = true;
            kf8Var = this;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.r0) {
            return;
        }
        super.requestLayout();
    }
}

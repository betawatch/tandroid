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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gi8 extends dqa {
    public final Paint e0;
    public boolean f0;
    public boolean g0;
    public ArrayList h0;
    public final /* synthetic */ PhotoViewer i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi8(PhotoViewer photoViewer, Activity activity, Activity activity2) {
        super(activity, activity2);
        this.i0 = photoViewer;
        Paint paint = new Paint();
        this.e0 = paint;
        setWillNotDraw(false);
        paint.setColor(855638016);
        setLayerType(2, null);
    }

    @Override // dqa, cqa
    public final void K() {
        super.K();
        PhotoViewer photoViewer = this.i0;
        if (photoViewer.v1) {
            photoViewer.a1[0].e(2, getKeyboardHeight() <= pm.M(20.0f) ? 1.0f : 0.0f, true);
        }
    }

    public final void R() {
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.h0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.h0 = arrayList;
            }
            arrayList.clear();
            PhotoViewer photoViewer = this.i0;
            if (photoViewer.w4 == 1 || photoViewer.q6 == 1) {
                int measuredHeight = getMeasuredHeight();
                int measuredWidth = getMeasuredWidth();
                this.h0.add(new Rect(0, qp8.E(200.0f, measuredHeight, 2), pm.M(100.0f), (pm.M(200.0f) + measuredHeight) / 2));
                this.h0.add(new Rect(measuredWidth - pm.M(100.0f), qp8.E(200.0f, measuredHeight, 2), measuredWidth, (pm.M(200.0f) + measuredHeight) / 2));
            }
            setSystemGestureExclusionRects(this.h0);
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        PhotoViewer photoViewer = this.i0;
        photoViewer.U.m(photoViewer.k0.getContext()).draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        PhotoViewer photoViewer = this.i0;
        lte m = photoViewer.U.m(getContext());
        mte mteVar = m.r;
        if (motionEvent.getAction() == 0) {
            m.h = motionEvent.getX();
            m.n = motionEvent.getY();
            mteVar.e = mteVar.w();
        } else if (mteVar.e && Math.abs(motionEvent.getX() - m.h) < pm.e && Math.abs(motionEvent.getY() - m.n) < pm.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1)) {
            motionEvent.getX();
            motionEvent.getY();
            if (!mteVar.i && mteVar.e) {
                mteVar.e(false);
            }
        }
        if (!photoViewer.U.w()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        photoViewer.U.m(getContext()).onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        PhotoViewer photoViewer = this.i0;
        uh8 uh8Var = photoViewer.j0;
        if (uh8Var == null || !uh8Var.y) {
            return;
        }
        int measuredHeight = ((int) ((photoViewer.c6 - 1.0f) * uh8Var.getWebView().getMeasuredHeight())) / 2;
        imf imfVar = photoViewer.D1;
        if (imfVar != null && imfVar.j) {
            imfVar.setBounds(photoViewer.j0.getLeft(), (photoViewer.j0.getWebView().getTop() - measuredHeight) + ((int) (photoViewer.a6 / photoViewer.c6)), photoViewer.j0.getRight(), photoViewer.j0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.a6 / photoViewer.c6)));
            photoViewer.D1.draw(canvas);
        }
        d3a d3aVar = photoViewer.E1;
        if (d3aVar == null || !d3aVar.a()) {
            return;
        }
        photoViewer.E1.setBounds(photoViewer.j0.getLeft(), (int) ((photoViewer.J.getAlpha() * pm.M(90.0f)) + pm.m), photoViewer.j0.getRight(), photoViewer.j0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.a6 / photoViewer.c6)));
        photoViewer.E1.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        PhotoViewer photoViewer = this.i0;
        if (view == photoViewer.U.m(photoViewer.k0.getContext()) || view == photoViewer.u5 || view == photoViewer.B4 || view == photoViewer.C4 || view == photoViewer.b1) {
            return false;
        }
        FrameLayout frameLayout = photoViewer.f8;
        if (view == frameLayout && frameLayout.getTranslationY() > 0.0f && photoViewer.T0.getTranslationY() == 0.0f) {
            canvas.save();
            canvas.clipRect(photoViewer.f8.getX(), photoViewer.f8.getY(), photoViewer.f8.getX() + photoViewer.f8.getMeasuredWidth(), photoViewer.f8.getBottom());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        try {
            if (view == photoViewer.C2 || view == photoViewer.A4) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        } catch (Throwable unused) {
            return true;
        }
    }

    @Override // cqa
    public final int getBottomPadding() {
        return this.i0.T0.getHeight();
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new pz(this, (byte) 17));
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        t30 t30Var;
        Canvas canvas2;
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.i0;
        photoViewer.a1(canvas);
        if (pm.m == 0 || (t30Var = photoViewer.J) == null) {
            return;
        }
        int alpha = (int) (t30Var.getAlpha() * 255.0f * 0.498f);
        Paint paint = this.e0;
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
            float alpha2 = (1.0f - photoViewer.J.getAlpha()) * pm.O(24.0f);
            canvas2.drawRect(0.0f, (getMeasuredHeight() - getPaddingBottom()) + alpha2, getMeasuredWidth(), getMeasuredHeight() + alpha2, paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    @Override // dqa, cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        vg8 vg8Var;
        int top;
        int M;
        int measuredHeight;
        int M2;
        PhotoViewer photoViewer = this.i0;
        if (photoViewer.w5 != null && photoViewer.z5 != null) {
            int M3 = (i3 - i) - pm.M(20.0f);
            photoViewer.z5.setTranslationY(((-M3) / 2.0f) - pm.M(47.0f));
            float f = M3 / 2.0f;
            photoViewer.w5.setTranslationY(pm.M(47.0f) + f);
            photoViewer.v5.setTranslationY(pm.M(47.0f) + f);
            photoViewer.A5.setTranslationY(f + pm.M(95.0f));
        }
        int childCount = getChildCount();
        J();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                if (childAt == photoViewer.C2) {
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
                int i14 = i12 & ws7.w1;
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
                        vg8Var = photoViewer.Y1;
                        if (childAt != vg8Var.Q) {
                            if (childAt == photoViewer.Z1.Q) {
                                i10 += photoViewer.J.getMeasuredHeight();
                            } else if (vg8Var.f.n(childAt) || photoViewer.Z1.f.n(childAt)) {
                                i10 = ((i4 - i2) - measuredHeight2) + ((photoViewer.s || pm.E) ? 0 : pm.n);
                            } else if (childAt == photoViewer.s1) {
                                i10 = pm.M(5.0f) + photoViewer.J.getMeasuredHeight();
                            } else {
                                float f2 = 40.0f;
                                if (childAt == photoViewer.i1 || childAt == photoViewer.j1 || childAt == photoViewer.k1) {
                                    FrameLayout frameLayout = photoViewer.f8;
                                    if (frameLayout == null || frameLayout.getVisibility() != 0) {
                                        top = photoViewer.T0.getTop();
                                        if (childAt == photoViewer.j1) {
                                            top -= pm.M(50.0f);
                                        }
                                    } else {
                                        top = photoViewer.f8.getTop();
                                    }
                                    int i15 = photoViewer.g2;
                                    if (i15 != 4 && i15 != 5) {
                                        f2 = 15.0f;
                                    }
                                    M = pm.M(12.0f) + (top - pm.M(f2));
                                    measuredHeight = childAt.getMeasuredHeight();
                                } else {
                                    ArrayList arrayList = photoViewer.m1;
                                    if (arrayList == null || !arrayList.contains(childAt)) {
                                        ArrayList arrayList2 = photoViewer.l1;
                                        if (arrayList2 != null && arrayList2.contains(childAt)) {
                                            FrameLayout frameLayout2 = photoViewer.f8;
                                            int top2 = (frameLayout2 == null || frameLayout2.getVisibility() != 0) ? photoViewer.T0.getTop() : photoViewer.f8.getTop();
                                            int i16 = photoViewer.g2;
                                            if (i16 != 4 && i16 != 5) {
                                                f2 = 15.0f;
                                            }
                                            M = (pm.M(12.0f) + (top2 - pm.M(f2))) - pm.M(36.0f);
                                            measuredHeight = childAt.getMeasuredHeight();
                                        } else if (childAt == photoViewer.f8) {
                                            i10 -= photoViewer.T0.getHeight();
                                            if (photoViewer.g2 == 1) {
                                                M2 = pm.M(52.0f);
                                            } else if (photoViewer.Y1.getVisibility() == 0) {
                                                M2 = pm.M(56.0f);
                                            }
                                            i10 -= M2;
                                        } else if (childAt == photoViewer.b2) {
                                            M = ((paddingBottom - i2) - measuredHeight2) - layoutParams.bottomMargin;
                                            measuredHeight = photoViewer.T0.getHeight();
                                        } else if (childAt == photoViewer.c2 || childAt == photoViewer.U0) {
                                            i10 = photoViewer.J.getMeasuredHeight();
                                        } else if (childAt == photoViewer.V0) {
                                            M = ((paddingBottom - i2) - measuredHeight2) - layoutParams.bottomMargin;
                                            measuredHeight = photoViewer.T0.getHeight();
                                        } else if (childAt == photoViewer.h8) {
                                            i10 = qp8.C(31.0f, photoViewer.T0.getHeight(), i10);
                                        }
                                    } else {
                                        FrameLayout frameLayout3 = photoViewer.f8;
                                        int top3 = (frameLayout3 == null || frameLayout3.getVisibility() != 0) ? photoViewer.T0.getTop() - pm.M(50.0f) : photoViewer.f8.getTop();
                                        int i17 = photoViewer.g2;
                                        if (i17 != 4 && i17 != 5) {
                                            f2 = 15.0f;
                                        }
                                        M = (pm.M(12.0f) + (top3 - pm.M(f2))) - pm.M(36.0f);
                                        measuredHeight = childAt.getMeasuredHeight();
                                    }
                                }
                                i10 = M - measuredHeight;
                            }
                        }
                        childAt.layout(i7 + paddingLeft, i10, i7 + measuredWidth + paddingLeft, measuredHeight2 + i10);
                    } else {
                        i8 = (paddingBottom - i2) - measuredHeight2;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    vg8Var = photoViewer.Y1;
                    if (childAt != vg8Var.Q) {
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
                vg8Var = photoViewer.Y1;
                if (childAt != vg8Var.Q) {
                }
                childAt.layout(i7 + paddingLeft, i10, i7 + measuredWidth + paddingLeft, measuredHeight2 + i10);
            }
        }
        K();
        R();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int p;
        int n;
        gi8 gi8Var = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (gi8Var.getLayoutParams().height > 0) {
            size2 = gi8Var.getLayoutParams().height;
        }
        int i6 = size2;
        gi8Var.setMeasuredDimension(size, i6);
        PhotoViewer photoViewer = gi8Var.i0;
        boolean z = true;
        if (!photoViewer.v1) {
            gi8Var.f0 = true;
            if (photoViewer.m2) {
                Point point = pm.q;
                int i7 = point.x > point.y ? 5 : 10;
                photoViewer.U1.getCurrentView().setMaxLines(i7);
                photoViewer.U1.getNextView().setMaxLines(i7);
            } else {
                photoViewer.U1.getCurrentView().setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                photoViewer.U1.getNextView().setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
            }
            gi8Var.f0 = false;
        }
        int M = photoViewer.m0.getVisibility() != 8 ? pm.M(48.0f) : 0;
        kh5 kh5Var = photoViewer.p1;
        if (kh5Var == null || kh5Var.getVisibility() == 8) {
            i3 = i;
            i4 = 0;
        } else {
            ((ViewGroup.MarginLayoutParams) photoViewer.p1.getLayoutParams()).bottomMargin = M;
            i3 = i;
            gi8Var.measureChildWithMargins(photoViewer.p1, i3, 0, i2, 0);
            int measuredHeight = photoViewer.p1.getMeasuredHeight();
            gi8Var.f0 = true;
            if (pm.S1() || i6 >= size) {
                if (photoViewer.p1.getVisibility() != 0) {
                    photoViewer.p1.setVisibility(0);
                }
            } else if (photoViewer.p1.getVisibility() != 4) {
                photoViewer.p1.setVisibility(4);
            }
            gi8Var.f0 = false;
            i4 = measuredHeight;
        }
        qi8 qi8Var = photoViewer.l3;
        if (qi8Var != null) {
            qi8Var.e = size;
            qi8Var.f = i6;
        }
        int paddingLeft = size - (gi8Var.getPaddingLeft() + gi8Var.getPaddingRight());
        int paddingBottom = i6 - gi8Var.getPaddingBottom();
        int childCount = gi8Var.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = gi8Var.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != photoViewer.p1) {
                kh8 kh8Var = photoViewer.C2;
                if (childAt == kh8Var) {
                    childAt.measure(i3, View.MeasureSpec.makeMeasureSpec(gi8Var.getMeasuredHeight(), TLObject.FLAG_30));
                } else if (childAt == photoViewer.A4) {
                    if (kh8Var == null || kh8Var.getVisibility() != 0) {
                        p = photoViewer.E4.p();
                        n = photoViewer.E4.n();
                    } else {
                        View view = photoViewer.H2 ? photoViewer.G2 : photoViewer.F2;
                        p = view.getMeasuredWidth();
                        n = view.getMeasuredHeight();
                    }
                    if (p == 0 || n == 0) {
                        p = paddingLeft;
                        n = paddingBottom;
                    }
                    photoViewer.A4.measure(View.MeasureSpec.makeMeasureSpec(p, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(n, TLObject.FLAG_30));
                } else if (photoViewer.Y1.f.n(childAt) || photoViewer.Z1.f.n(childAt)) {
                    if (photoViewer.s) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
                    } else if (!pm.E) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height + pm.n, TLObject.FLAG_30));
                    } else if (pm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(320.0f), paddingBottom - pm.m), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom - pm.m, TLObject.FLAG_30));
                    }
                } else if (childAt == photoViewer.X1) {
                    if (photoViewer.q2) {
                        if (gi8Var.g0) {
                            i5 = M + i4;
                            int currentActionBarHeight = (paddingBottom - (a.getCurrentActionBarHeight() + pm.m)) - i5;
                            ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i5;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight, TLObject.FLAG_30));
                        }
                        i5 = M;
                        int currentActionBarHeight2 = (paddingBottom - (a.getCurrentActionBarHeight() + pm.m)) - i5;
                        ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i5;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight2, TLObject.FLAG_30));
                    } else if (!photoViewer.p1.c() || (!pm.S1() && paddingBottom <= paddingLeft)) {
                        gi8Var.g0 = false;
                        i5 = M;
                        int currentActionBarHeight22 = (paddingBottom - (a.getCurrentActionBarHeight() + pm.m)) - i5;
                        ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i5;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight22, TLObject.FLAG_30));
                    } else {
                        i5 = M + i4;
                        gi8Var.g0 = z;
                        int currentActionBarHeight222 = (paddingBottom - (a.getCurrentActionBarHeight() + pm.m)) - i5;
                        ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i5;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight222, TLObject.FLAG_30));
                    }
                } else if (childAt == photoViewer.c2 || childAt == photoViewer.U0) {
                    childAt.measure(i3, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + pm.m), TLObject.FLAG_30));
                } else if (childAt == photoViewer.Z1.Q) {
                    childAt.measure(i3, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + pm.m), TLObject.FLAG_30));
                } else {
                    gi8Var.measureChildWithMargins(childAt, i3, 0, i2, 0);
                }
            }
            i8++;
            z = true;
            gi8Var = this;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f0) {
            return;
        }
        super.requestLayout();
    }
}

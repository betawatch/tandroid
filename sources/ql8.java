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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ql8 extends kwa {
    public final Paint b0;
    public boolean c0;
    public boolean d0;
    public ArrayList e0;
    public final /* synthetic */ PhotoViewer f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql8(PhotoViewer photoViewer, Activity activity, Activity activity2) {
        super(activity, activity2);
        this.f0 = photoViewer;
        Paint paint = new Paint();
        this.b0 = paint;
        setWillNotDraw(false);
        paint.setColor(855638016);
        setLayerType(2, null);
    }

    @Override // kwa, jwa
    public final void K() {
        super.K();
        PhotoViewer photoViewer = this.f0;
        if (photoViewer.s1) {
            photoViewer.X0[0].e(2, getKeyboardHeight() <= bm.M(20.0f) ? 1.0f : 0.0f, true);
        }
    }

    public final void R() {
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.e0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.e0 = arrayList;
            }
            arrayList.clear();
            PhotoViewer photoViewer = this.f0;
            if (photoViewer.t4 == 1 || photoViewer.n6 == 1) {
                int measuredHeight = getMeasuredHeight();
                int measuredWidth = getMeasuredWidth();
                this.e0.add(new Rect(0, zs8.E(200.0f, measuredHeight, 2), bm.M(100.0f), (bm.M(200.0f) + measuredHeight) / 2));
                this.e0.add(new Rect(measuredWidth - bm.M(100.0f), zs8.E(200.0f, measuredHeight, 2), measuredWidth, (bm.M(200.0f) + measuredHeight) / 2));
            }
            setSystemGestureExclusionRects(this.e0);
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        PhotoViewer photoViewer = this.f0;
        photoViewer.R.m(photoViewer.h0.getContext()).draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        PhotoViewer photoViewer = this.f0;
        jwb m = photoViewer.R.m(getContext());
        kwb kwbVar = m.r;
        if (motionEvent.getAction() == 0) {
            m.h = motionEvent.getX();
            m.n = motionEvent.getY();
            kwbVar.e = kwbVar.w();
        } else if (kwbVar.e && Math.abs(motionEvent.getX() - m.h) < bm.e && Math.abs(motionEvent.getY() - m.n) < bm.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1)) {
            motionEvent.getX();
            motionEvent.getY();
            if (!kwbVar.i && kwbVar.e) {
                kwbVar.e(false);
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
        PhotoViewer photoViewer = this.f0;
        cl8 cl8Var = photoViewer.g0;
        if (cl8Var == null || !cl8Var.y) {
            return;
        }
        int measuredHeight = ((int) ((photoViewer.Z5 - 1.0f) * cl8Var.getWebView().getMeasuredHeight())) / 2;
        toc tocVar = photoViewer.A1;
        if (tocVar != null && tocVar.j) {
            tocVar.setBounds(photoViewer.g0.getLeft(), (photoViewer.g0.getWebView().getTop() - measuredHeight) + ((int) (photoViewer.X5 / photoViewer.Z5)), photoViewer.g0.getRight(), photoViewer.g0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.X5 / photoViewer.Z5)));
            photoViewer.A1.draw(canvas);
        }
        x7a x7aVar = photoViewer.B1;
        if (x7aVar == null || !x7aVar.a()) {
            return;
        }
        photoViewer.B1.setBounds(photoViewer.g0.getLeft(), (int) ((photoViewer.G.getAlpha() * bm.M(90.0f)) + bm.m), photoViewer.g0.getRight(), photoViewer.g0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.X5 / photoViewer.Z5)));
        photoViewer.B1.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        PhotoViewer photoViewer = this.f0;
        if (view == photoViewer.R.m(photoViewer.h0.getContext()) || view == photoViewer.r5 || view == photoViewer.y4 || view == photoViewer.z4 || view == photoViewer.Y0) {
            return false;
        }
        FrameLayout frameLayout = photoViewer.Y7;
        if (view == frameLayout && frameLayout.getTranslationY() > 0.0f && photoViewer.Q0.getTranslationY() == 0.0f) {
            canvas.save();
            canvas.clipRect(photoViewer.Y7.getX(), photoViewer.Y7.getY(), photoViewer.Y7.getX() + photoViewer.Y7.getMeasuredWidth(), photoViewer.Y7.getBottom());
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

    @Override // jwa
    public final int getBottomPadding() {
        return this.f0.Q0.getHeight();
    }

    @Override // jwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new dz(this, (byte) 16));
    }

    @Override // jwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        e30 e30Var;
        Canvas canvas2;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.f0;
        photoViewer.Z0(canvas);
        if (bm.m == 0 || (e30Var = photoViewer.G) == null) {
            return;
        }
        int alpha = (int) (e30Var.getAlpha() * 255.0f * 0.498f);
        Paint paint = this.b0;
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
            float alpha2 = (1.0f - photoViewer.G.getAlpha()) * bm.O(24.0f);
            canvas2.drawRect(0.0f, (getMeasuredHeight() - getPaddingBottom()) + alpha2, getMeasuredWidth(), getMeasuredHeight() + alpha2, paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    @Override // kwa, jwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        ck8 ck8Var;
        int top;
        int M;
        int measuredHeight;
        int M2;
        PhotoViewer photoViewer = this.f0;
        if (photoViewer.t5 != null && photoViewer.w5 != null) {
            int M3 = (i3 - i) - bm.M(20.0f);
            photoViewer.w5.setTranslationY(((-M3) / 2.0f) - bm.M(47.0f));
            float f = M3 / 2.0f;
            photoViewer.t5.setTranslationY(bm.M(47.0f) + f);
            photoViewer.s5.setTranslationY(bm.M(47.0f) + f);
            photoViewer.x5.setTranslationY(f + bm.M(95.0f));
        }
        int childCount = getChildCount();
        J();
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
                int i14 = i12 & ov7.w1;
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
                        ck8Var = photoViewer.V1;
                        if (childAt != ck8Var.N) {
                            if (childAt == photoViewer.W1.N) {
                                i10 += photoViewer.G.getMeasuredHeight();
                            } else if (ck8Var.f.n(childAt) || photoViewer.W1.f.n(childAt)) {
                                i10 = ((i4 - i2) - measuredHeight2) + ((photoViewer.s || bm.E) ? 0 : bm.n);
                            } else if (childAt == photoViewer.p1) {
                                i10 = bm.M(5.0f) + photoViewer.G.getMeasuredHeight();
                            } else {
                                float f2 = 40.0f;
                                if (childAt == photoViewer.f1 || childAt == photoViewer.g1 || childAt == photoViewer.h1) {
                                    FrameLayout frameLayout = photoViewer.Y7;
                                    if (frameLayout == null || frameLayout.getVisibility() != 0) {
                                        top = photoViewer.Q0.getTop();
                                        if (childAt == photoViewer.g1) {
                                            top -= bm.M(50.0f);
                                        }
                                    } else {
                                        top = photoViewer.Y7.getTop();
                                    }
                                    int i15 = photoViewer.d2;
                                    if (i15 != 4 && i15 != 5) {
                                        f2 = 15.0f;
                                    }
                                    M = bm.M(12.0f) + (top - bm.M(f2));
                                    measuredHeight = childAt.getMeasuredHeight();
                                } else {
                                    ArrayList arrayList = photoViewer.j1;
                                    if (arrayList == null || !arrayList.contains(childAt)) {
                                        ArrayList arrayList2 = photoViewer.i1;
                                        if (arrayList2 != null && arrayList2.contains(childAt)) {
                                            FrameLayout frameLayout2 = photoViewer.Y7;
                                            int top2 = (frameLayout2 == null || frameLayout2.getVisibility() != 0) ? photoViewer.Q0.getTop() : photoViewer.Y7.getTop();
                                            int i16 = photoViewer.d2;
                                            if (i16 != 4 && i16 != 5) {
                                                f2 = 15.0f;
                                            }
                                            M = (bm.M(12.0f) + (top2 - bm.M(f2))) - bm.M(36.0f);
                                            measuredHeight = childAt.getMeasuredHeight();
                                        } else if (childAt == photoViewer.Y7) {
                                            i10 -= photoViewer.Q0.getHeight();
                                            if (photoViewer.d2 == 1) {
                                                M2 = bm.M(52.0f);
                                            } else if (photoViewer.V1.getVisibility() == 0) {
                                                M2 = bm.M(56.0f);
                                            }
                                            i10 -= M2;
                                        } else if (childAt == photoViewer.Y1) {
                                            M = ((paddingBottom - i2) - measuredHeight2) - layoutParams.bottomMargin;
                                            measuredHeight = photoViewer.Q0.getHeight();
                                        } else if (childAt == photoViewer.Z1 || childAt == photoViewer.R0) {
                                            i10 = photoViewer.G.getMeasuredHeight();
                                        } else if (childAt == photoViewer.S0) {
                                            M = ((paddingBottom - i2) - measuredHeight2) - layoutParams.bottomMargin;
                                            measuredHeight = photoViewer.Q0.getHeight();
                                        } else if (childAt == photoViewer.a8) {
                                            i10 = zs8.C(31.0f, photoViewer.Q0.getHeight(), i10);
                                        }
                                    } else {
                                        FrameLayout frameLayout3 = photoViewer.Y7;
                                        int top3 = (frameLayout3 == null || frameLayout3.getVisibility() != 0) ? photoViewer.Q0.getTop() - bm.M(50.0f) : photoViewer.Y7.getTop();
                                        int i17 = photoViewer.d2;
                                        if (i17 != 4 && i17 != 5) {
                                            f2 = 15.0f;
                                        }
                                        M = (bm.M(12.0f) + (top3 - bm.M(f2))) - bm.M(36.0f);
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
                    ck8Var = photoViewer.V1;
                    if (childAt != ck8Var.N) {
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
                ck8Var = photoViewer.V1;
                if (childAt != ck8Var.N) {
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
        int q;
        int o;
        ql8 ql8Var = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (ql8Var.getLayoutParams().height > 0) {
            size2 = ql8Var.getLayoutParams().height;
        }
        int i6 = size2;
        ql8Var.setMeasuredDimension(size, i6);
        PhotoViewer photoViewer = ql8Var.f0;
        boolean z = true;
        if (!photoViewer.s1) {
            ql8Var.c0 = true;
            if (photoViewer.j2) {
                Point point = bm.q;
                int i7 = point.x > point.y ? 5 : 10;
                photoViewer.R1.getCurrentView().setMaxLines(i7);
                photoViewer.R1.getNextView().setMaxLines(i7);
            } else {
                photoViewer.R1.getCurrentView().setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                photoViewer.R1.getNextView().setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
            }
            ql8Var.c0 = false;
        }
        int M = photoViewer.j0.getVisibility() != 8 ? bm.M(48.0f) : 0;
        dk5 dk5Var = photoViewer.m1;
        if (dk5Var == null || dk5Var.getVisibility() == 8) {
            i3 = i;
            i4 = 0;
        } else {
            ((ViewGroup.MarginLayoutParams) photoViewer.m1.getLayoutParams()).bottomMargin = M;
            i3 = i;
            ql8Var.measureChildWithMargins(photoViewer.m1, i3, 0, i2, 0);
            int measuredHeight = photoViewer.m1.getMeasuredHeight();
            ql8Var.c0 = true;
            if (bm.R1() || i6 >= size) {
                if (photoViewer.m1.getVisibility() != 0) {
                    photoViewer.m1.setVisibility(0);
                }
            } else if (photoViewer.m1.getVisibility() != 4) {
                photoViewer.m1.setVisibility(4);
            }
            ql8Var.c0 = false;
            i4 = measuredHeight;
        }
        am8 am8Var = photoViewer.i3;
        if (am8Var != null) {
            am8Var.e = size;
            am8Var.f = i6;
        }
        int paddingLeft = size - (ql8Var.getPaddingLeft() + ql8Var.getPaddingRight());
        int paddingBottom = i6 - ql8Var.getPaddingBottom();
        int childCount = ql8Var.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = ql8Var.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != photoViewer.m1) {
                rk8 rk8Var = photoViewer.z2;
                if (childAt == rk8Var) {
                    childAt.measure(i3, View.MeasureSpec.makeMeasureSpec(ql8Var.getMeasuredHeight(), TLObject.FLAG_30));
                } else if (childAt == photoViewer.x4) {
                    if (rk8Var == null || rk8Var.getVisibility() != 0) {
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
                } else if (photoViewer.V1.f.n(childAt) || photoViewer.W1.f.n(childAt)) {
                    if (photoViewer.s) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
                    } else if (!bm.E) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height + bm.n, TLObject.FLAG_30));
                    } else if (bm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(320.0f), paddingBottom - bm.m), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom - bm.m, TLObject.FLAG_30));
                    }
                } else if (childAt == photoViewer.U1) {
                    if (photoViewer.n2) {
                        if (ql8Var.d0) {
                            i5 = M + i4;
                            int currentActionBarHeight = (paddingBottom - (a.getCurrentActionBarHeight() + bm.m)) - i5;
                            ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i5;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight, TLObject.FLAG_30));
                        }
                        i5 = M;
                        int currentActionBarHeight2 = (paddingBottom - (a.getCurrentActionBarHeight() + bm.m)) - i5;
                        ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i5;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight2, TLObject.FLAG_30));
                    } else if (!photoViewer.m1.c() || (!bm.R1() && paddingBottom <= paddingLeft)) {
                        ql8Var.d0 = false;
                        i5 = M;
                        int currentActionBarHeight22 = (paddingBottom - (a.getCurrentActionBarHeight() + bm.m)) - i5;
                        ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i5;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight22, TLObject.FLAG_30));
                    } else {
                        i5 = M + i4;
                        ql8Var.d0 = z;
                        int currentActionBarHeight222 = (paddingBottom - (a.getCurrentActionBarHeight() + bm.m)) - i5;
                        ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i5;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight222, TLObject.FLAG_30));
                    }
                } else if (childAt == photoViewer.Z1 || childAt == photoViewer.R0) {
                    childAt.measure(i3, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + bm.m), TLObject.FLAG_30));
                } else if (childAt == photoViewer.W1.N) {
                    childAt.measure(i3, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + bm.m), TLObject.FLAG_30));
                } else {
                    ql8Var.measureChildWithMargins(childAt, i3, 0, i2, 0);
                }
            }
            i8++;
            z = true;
            ql8Var = this;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }
}

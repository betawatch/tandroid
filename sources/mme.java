// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.Components.s;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mme extends LinearLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mme(ContextThemeWrapper contextThemeWrapper, final gk8 gk8Var) {
        super(contextThemeWrapper);
        this.a = (byte) 18;
        this.b = new a8[]{r13, r13, r13, r13, r13};
        final byte b = 1;
        setOrientation(1);
        final byte b2 = 0;
        a8 c = r7.c(false, false, this, R.drawable.msg_speed_0_2, fj6.M0(2131744683, null), false, null);
        c.d(-328966, -328966);
        c.setOnClickListener(new View.OnClickListener() { // from class: uya
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                gk8 gk8Var2 = gk8Var;
                switch (b3) {
                    case 0:
                        PhotoViewer photoViewer = gk8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.m9;
                        photoViewer.x(true, true, 0.2f);
                        break;
                    case 1:
                        PhotoViewer photoViewer2 = gk8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.m9;
                        photoViewer2.x(true, true, 0.5f);
                        break;
                    case 2:
                        PhotoViewer photoViewer3 = gk8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.m9;
                        photoViewer3.x(true, true, 1.0f);
                        break;
                    case 3:
                        PhotoViewer photoViewer4 = gk8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.m9;
                        photoViewer4.x(true, true, 1.5f);
                        break;
                    default:
                        PhotoViewer photoViewer5 = gk8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.m9;
                        photoViewer5.x(true, true, 2.0f);
                        break;
                }
            }
        });
        c.setSelectorColor(268435455);
        a8 c2 = r7.c(false, false, this, R.drawable.msg_speed_slow, fj6.M0(2131744686, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: uya
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                gk8 gk8Var2 = gk8Var;
                switch (b3) {
                    case 0:
                        PhotoViewer photoViewer = gk8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.m9;
                        photoViewer.x(true, true, 0.2f);
                        break;
                    case 1:
                        PhotoViewer photoViewer2 = gk8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.m9;
                        photoViewer2.x(true, true, 0.5f);
                        break;
                    case 2:
                        PhotoViewer photoViewer3 = gk8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.m9;
                        photoViewer3.x(true, true, 1.0f);
                        break;
                    case 3:
                        PhotoViewer photoViewer4 = gk8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.m9;
                        photoViewer4.x(true, true, 1.5f);
                        break;
                    default:
                        PhotoViewer photoViewer5 = gk8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.m9;
                        photoViewer5.x(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        a8 c3 = r7.c(false, false, this, R.drawable.msg_speed_normal, fj6.M0(2131744687, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 2;
        c3.setOnClickListener(new View.OnClickListener() { // from class: uya
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                gk8 gk8Var2 = gk8Var;
                switch (b32) {
                    case 0:
                        PhotoViewer photoViewer = gk8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.m9;
                        photoViewer.x(true, true, 0.2f);
                        break;
                    case 1:
                        PhotoViewer photoViewer2 = gk8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.m9;
                        photoViewer2.x(true, true, 0.5f);
                        break;
                    case 2:
                        PhotoViewer photoViewer3 = gk8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.m9;
                        photoViewer3.x(true, true, 1.0f);
                        break;
                    case 3:
                        PhotoViewer photoViewer4 = gk8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.m9;
                        photoViewer4.x(true, true, 1.5f);
                        break;
                    default:
                        PhotoViewer photoViewer5 = gk8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.m9;
                        photoViewer5.x(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        a8 c4 = r7.c(false, false, this, R.drawable.msg_speed_fast, fj6.M0(2131744690, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 3;
        c4.setOnClickListener(new View.OnClickListener() { // from class: uya
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                gk8 gk8Var2 = gk8Var;
                switch (b32) {
                    case 0:
                        PhotoViewer photoViewer = gk8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.m9;
                        photoViewer.x(true, true, 0.2f);
                        break;
                    case 1:
                        PhotoViewer photoViewer2 = gk8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.m9;
                        photoViewer2.x(true, true, 0.5f);
                        break;
                    case 2:
                        PhotoViewer photoViewer3 = gk8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.m9;
                        photoViewer3.x(true, true, 1.0f);
                        break;
                    case 3:
                        PhotoViewer photoViewer4 = gk8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.m9;
                        photoViewer4.x(true, true, 1.5f);
                        break;
                    default:
                        PhotoViewer photoViewer5 = gk8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.m9;
                        photoViewer5.x(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        a8 c5 = r7.c(false, false, this, R.drawable.msg_speed_superfast, fj6.M0(2131744684, null), false, null);
        c5.d(-328966, -328966);
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener() { // from class: uya
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                gk8 gk8Var2 = gk8Var;
                switch (b32) {
                    case 0:
                        PhotoViewer photoViewer = gk8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.m9;
                        photoViewer.x(true, true, 0.2f);
                        break;
                    case 1:
                        PhotoViewer photoViewer2 = gk8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.m9;
                        photoViewer2.x(true, true, 0.5f);
                        break;
                    case 2:
                        PhotoViewer photoViewer3 = gk8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.m9;
                        photoViewer3.x(true, true, 1.0f);
                        break;
                    case 3:
                        PhotoViewer photoViewer4 = gk8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.m9;
                        photoViewer4.x(true, true, 1.5f);
                        break;
                    default:
                        PhotoViewer photoViewer5 = gk8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.m9;
                        photoViewer5.x(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        View sn8Var = new sn8(contextThemeWrapper, (byte) 14);
        sn8Var.setMinimumWidth(nm.M(196.0f));
        sn8Var.setBackgroundColor(-15198184);
        addView(sn8Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) sn8Var.getLayoutParams();
        if (fj6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = nm.M(8.0f);
        sn8Var.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                float f = chatActivityEnterView.B1;
                if (f < 1.0f) {
                    if (f <= 0.0f) {
                        super.dispatchDraw(canvas);
                        break;
                    } else {
                        int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - chatActivityEnterView.B1) * 255.0f));
                        super.dispatchDraw(canvas);
                        canvas.restoreToCount(saveLayerAlpha);
                        break;
                    }
                }
                break;
            case 12:
                int width = getWidth() / 2;
                int height = getHeight() / 2;
                flf flfVar = (flf) this.b;
                Camera camera = flfVar.P;
                camera.save();
                camera.rotateY(7.0f);
                Matrix matrix = flfVar.Q;
                camera.getMatrix(matrix);
                camera.restore();
                float f2 = -width;
                float f3 = -height;
                matrix.preTranslate(f2, f3);
                float f4 = width;
                float f5 = height;
                matrix.postTranslate(f4, f5);
                canvas.save();
                canvas.clipRect(width, 0, getWidth(), getHeight());
                canvas.concat(matrix);
                super.dispatchDraw(canvas);
                canvas.restore();
                camera.save();
                camera.rotateY(-7.0f);
                Matrix matrix2 = flfVar.R;
                camera.getMatrix(matrix2);
                camera.restore();
                matrix2.preTranslate(f2, f3);
                matrix2.postTranslate(f4, f5);
                canvas.save();
                canvas.clipRect(0, 0, width, getHeight());
                canvas.concat(matrix2);
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            case 13:
                l99 l99Var = (l99) this.b;
                mme mmeVar = l99Var.c;
                int i = l99Var.e;
                if (i >= 0 && i < mmeVar.getChildCount()) {
                    float width2 = (r2.getWidth() / 2.0f) + r2.getLeft();
                    if (mmeVar.getChildAt(l99Var.e).getWidth() != 0) {
                        if (Float.isNaN(l99Var.f)) {
                            l99Var.f = width2;
                        } else {
                            float f6 = l99Var.f;
                            if (f6 != width2) {
                                float f7 = width2 - f6;
                                if (Math.abs(f7) >= 0.5f) {
                                    width2 = (f7 * 0.3f) + l99Var.f;
                                }
                                l99Var.f = width2;
                                mmeVar.invalidate();
                            }
                        }
                        canvas.drawCircle(l99Var.f, mmeVar.getHeight() / 2.0f, (l99Var.getHeight() - nm.M(6.0f)) / 2.0f, l99Var.d);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        View view;
        final byte b = 0;
        switch (this.a) {
            case 17:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                SparseIntArray sparseIntArray = scrollSlidingTextTabStrip.S;
                if (scrollSlidingTextTabStrip.b == null || !scrollSlidingTextTabStrip.s0) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                final byte b2 = 1;
                if (motionEvent.getAction() == 0) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    int i2 = 0;
                    while (true) {
                        if (i2 < getChildCount()) {
                            view = getChildAt(i2);
                            if (x < view.getX() || x > view.getX() + view.getWidth() || y < view.getY() || y > view.getY() + view.getHeight()) {
                                i2++;
                            }
                        } else {
                            view = null;
                        }
                    }
                    scrollSlidingTextTabStrip.g0 = view;
                    if (view != null && getParent() != null) {
                        sparseIntArray.get(indexOfChild(scrollSlidingTextTabStrip.g0));
                        scrollSlidingTextTabStrip.b.getClass();
                        scrollSlidingTextTabStrip.g0 = null;
                        return super.dispatchTouchEvent(motionEvent);
                    }
                } else if (motionEvent.getAction() == 2) {
                    View view2 = scrollSlidingTextTabStrip.g0;
                    if (view2 != null) {
                        view2.setTranslationX(motionEvent.getX() - 0.0f);
                        int indexOfChild = indexOfChild(scrollSlidingTextTabStrip.g0);
                        if (scrollSlidingTextTabStrip.n == indexOfChild) {
                            scrollSlidingTextTabStrip.invalidate();
                        }
                        if (motionEvent.getX() < nm.M(16.0f)) {
                            scrollSlidingTextTabStrip.scrollBy(-nm.M(1.0f), 0);
                        } else if (motionEvent.getX() >= getWidth() - nm.M(16.0f)) {
                            scrollSlidingTextTabStrip.scrollBy(nm.M(1.0f), 0);
                        }
                        float width = (scrollSlidingTextTabStrip.g0.getWidth() / 2.0f) + scrollSlidingTextTabStrip.g0.getX();
                        int width2 = scrollSlidingTextTabStrip.g0.getWidth();
                        if (width < 0.0f) {
                            i = 0;
                        } else {
                            i = 0;
                            while (true) {
                                if (i < getChildCount()) {
                                    View childAt = getChildAt(i);
                                    float width3 = (childAt.getWidth() / 2.0f) + childAt.getLeft();
                                    if (width < width3 - (Math.min(width2, childAt.getWidth()) / 2.0f) || width > (Math.min(width2, childAt.getWidth()) / 2.0f) + width3) {
                                        i++;
                                    }
                                } else {
                                    i = getChildCount() - 1;
                                }
                            }
                        }
                        if (i != indexOfChild) {
                            a5a a5aVar = scrollSlidingTextTabStrip.b;
                            sparseIntArray.get(i);
                            a5aVar.getClass();
                        }
                    }
                } else if (motionEvent.getAction() == 1) {
                    View view3 = scrollSlidingTextTabStrip.g0;
                    if (view3 != null) {
                        view3.animate().translationX(0.0f).translationY(0.0f).setDuration(320L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: y4a
                            public final /* synthetic */ mme b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b3 = b;
                                mme mmeVar = this.b;
                                switch (b3) {
                                    case 0:
                                        mmeVar.invalidate();
                                        ((ScrollSlidingTextTabStrip) mmeVar.b).invalidate();
                                        break;
                                    default:
                                        mmeVar.invalidate();
                                        ((ScrollSlidingTextTabStrip) mmeVar.b).invalidate();
                                        break;
                                }
                            }
                        }).setInterpolator(i63.h).start();
                    }
                    scrollSlidingTextTabStrip.g0 = null;
                } else if (motionEvent.getAction() == 3) {
                    View view4 = scrollSlidingTextTabStrip.g0;
                    if (view4 != null) {
                        view4.animate().translationX(0.0f).translationY(0.0f).setDuration(320L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: y4a
                            public final /* synthetic */ mme b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b3 = b2;
                                mme mmeVar = this.b;
                                switch (b3) {
                                    case 0:
                                        mmeVar.invalidate();
                                        ((ScrollSlidingTextTabStrip) mmeVar.b).invalidate();
                                        break;
                                    default:
                                        mmeVar.invalidate();
                                        ((ScrollSlidingTextTabStrip) mmeVar.b).invalidate();
                                        break;
                                }
                            }
                        }).setInterpolator(i63.h).start();
                    }
                    scrollSlidingTextTabStrip.g0 = null;
                }
                return scrollSlidingTextTabStrip.g0 != null || super.dispatchTouchEvent(motionEvent);
            case 18:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 19:
                if (((r4b) this.b).f0.c(0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 20:
                if (((l9b) this.b).x0) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 10:
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    if (getChildAt(i).getVisibility() == 0) {
                        super.draw(canvas);
                        break;
                    }
                }
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 1:
                if (!(view instanceof j8) || ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).R == null) {
                    return super.drawChild(canvas, view, j);
                }
                return false;
            case 2:
                if (view != ((qd0) this.b).a) {
                    return super.drawChild(canvas, view, j);
                }
                return true;
            case 11:
                pv8 pv8Var = (pv8) ((vc) this.b).d;
                if (view == pv8Var.l2 && pv8Var.B2) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 16:
                w4a w4aVar = (w4a) this.b;
                if (view instanceof pdb) {
                    ((pdb) view).a(w4aVar.m0);
                }
                if (view != w4aVar.s) {
                    return super.drawChild(canvas, view, j);
                }
                return true;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                int i = 0;
                while (true) {
                    gc2[] gc2VarArr = (gc2[]) this.b;
                    if (i >= gc2VarArr.length) {
                        break;
                    } else {
                        gc2VarArr[i].invalidate();
                        i++;
                    }
                }
            default:
                super.invalidate();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 24:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                xvf xvfVar = (xvf) this.b;
                viewTreeObserver.addOnPreDrawListener(xvfVar.W);
                getViewTreeObserver().addOnWindowFocusChangeListener(xvfVar.Z);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 24:
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                xvf xvfVar = (xvf) this.b;
                viewTreeObserver.removeOnPreDrawListener(xvfVar.W);
                getViewTreeObserver().removeOnWindowFocusChangeListener(xvfVar.Z);
                super.onDetachedFromWindow();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return ((cr4) this.b).d();
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                setPivotX(getWidth());
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((sk2) this.b).z0();
                break;
            case 6:
                int paddingLeft = getPaddingLeft();
                int i5 = (i4 - i2) / 2;
                for (int i6 = 0; i6 < getChildCount(); i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt != ((q24) this.b).s.I && childAt != null) {
                        childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                        paddingLeft = y69.v(2.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                break;
            case 8:
                ((jv4) this.b).c.a(getMeasuredWidth());
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 17:
                super.onLayout(z, i, i2, i3, i4);
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                SparseIntArray sparseIntArray = scrollSlidingTextTabStrip.T;
                if (scrollSlidingTextTabStrip.q0 && sparseIntArray.indexOfKey(scrollSlidingTextTabStrip.r) >= 0 && scrollSlidingTextTabStrip.a.getChildAt(sparseIntArray.get(scrollSlidingTextTabStrip.r)) != null) {
                    scrollSlidingTextTabStrip.i(sparseIntArray.get(scrollSlidingTextTabStrip.r), false);
                    scrollSlidingTextTabStrip.q0 = false;
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Size size;
        int i3 = i2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(123.0f), TLObject.FLAG_30));
                break;
            case 1:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout.S) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.I = -1000000;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.J = -1000000;
                    int childCount = getChildCount();
                    ArrayList arrayList = null;
                    int i5 = 0;
                    int i6 = 0;
                    int i7 = 0;
                    while (i5 < childCount) {
                        View childAt = getChildAt(i5);
                        if (childAt.getVisibility() != 8) {
                            Object tag = childAt.getTag(R.id.width_tag);
                            Object tag2 = childAt.getTag(R.id.object_tag);
                            Object tag3 = childAt.getTag(R.id.fit_width_tag);
                            if (tag != null) {
                                childAt.getLayoutParams().width = -2;
                            }
                            measureChildWithMargins(childAt, i, 0, i3, 0);
                            if (tag3 == null) {
                                if (tag instanceof Integer) {
                                    i7 = Math.max(((Integer) tag).intValue(), childAt.getMeasuredWidth());
                                    int measuredHeight = childAt.getMeasuredHeight();
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.I = measuredHeight;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.J = nm.M(6.0f) + measuredHeight;
                                } else if (tag2 == null) {
                                    i6 = Math.max(i6, childAt.getMeasuredWidth());
                                }
                            }
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(childAt);
                        }
                        i5++;
                        i3 = i2;
                    }
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        while (i4 < size2) {
                            ((View) arrayList.get(i4)).getLayoutParams().width = Math.max(i6, i7);
                            i4++;
                        }
                    }
                }
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(Math.max(View.MeasureSpec.getSize(i), View.MeasureSpec.makeMeasureSpec(nm.M(((q24) this.b).b.getChildCount() << 5), TLObject.FLAG_30)), i3);
                break;
            case 7:
                int i8 = i;
                cr4 cr4Var = (cr4) this.b;
                if (cr4Var.d() && (size = cr4Var.J) != null) {
                    i8 = View.MeasureSpec.makeMeasureSpec(size.getWidth(), TLObject.FLAG_30);
                }
                super.onMeasure(i8, i3);
                break;
            case 10:
                int childCount2 = getChildCount();
                int i9 = 0;
                for (int i10 = 0; i10 < childCount2; i10++) {
                    if (getChildAt(i10).getVisibility() == 0) {
                        i9++;
                    }
                }
                int size3 = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
                int size4 = View.MeasureSpec.getSize(i3);
                if (i9 != 0) {
                    int min = Math.min(nm.M(56.0f), size3 / i9);
                    if (((PhotoViewer) this.b).n1.getVisibility() == 0) {
                        int max = Math.max(0, (min - nm.M(((PhotoViewer) this.b).m8 < 2 ? 48 : 64)) / 2);
                        ((PhotoViewer) this.b).n1.setPadding(max, 0, max, 0);
                    }
                    while (i4 < childCount2) {
                        View childAt2 = getChildAt(i4);
                        if (childAt2.getVisibility() != 8) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30));
                        }
                        i4++;
                    }
                    setMeasuredDimension(getPaddingRight() + getPaddingLeft() + (min * i9), size4);
                    break;
                } else {
                    setMeasuredDimension(getPaddingRight() + getPaddingLeft() + size3, size4);
                    break;
                }
            case 14:
                int size5 = View.MeasureSpec.getSize(i);
                int paddingRight = getPaddingRight() + getPaddingLeft();
                qq9 qq9Var = (qq9) this.b;
                LinearLayout linearLayout = qq9Var.q0;
                if (linearLayout != null) {
                    linearLayout.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), TLObject.FLAG_30));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qq9Var.q0.getLayoutParams();
                    paddingRight += qq9Var.q0.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                }
                LinearLayout linearLayout2 = qq9Var.r0;
                if (linearLayout2 != null) {
                    linearLayout2.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), TLObject.FLAG_30));
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) qq9Var.r0.getLayoutParams();
                    paddingRight += qq9Var.r0.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                }
                LinearLayout linearLayout3 = qq9Var.s0;
                if (linearLayout3 != null) {
                    linearLayout3.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), TLObject.FLAG_30));
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) qq9Var.s0.getLayoutParams();
                    paddingRight += qq9Var.s0.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                }
                qq9Var.o0 = Math.max(0, size5 - paddingRight);
                super.onMeasure(i, i2);
                break;
            case 15:
                int size6 = View.MeasureSpec.getSize(i);
                int paddingRight2 = getPaddingRight() + getPaddingLeft();
                ks9 ks9Var = (ks9) this.b;
                LinearLayout linearLayout4 = ks9Var.R;
                LinearLayout linearLayout5 = ks9Var.Q;
                LinearLayout linearLayout6 = ks9Var.P;
                if (linearLayout6 != null) {
                    linearLayout6.measure(View.MeasureSpec.makeMeasureSpec(size6, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), TLObject.FLAG_30));
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) linearLayout6.getLayoutParams();
                    paddingRight2 += linearLayout6.getMeasuredWidth() + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin;
                }
                if (linearLayout5 != null) {
                    linearLayout5.measure(View.MeasureSpec.makeMeasureSpec(size6, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), TLObject.FLAG_30));
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) linearLayout5.getLayoutParams();
                    paddingRight2 += linearLayout5.getMeasuredWidth() + marginLayoutParams5.leftMargin + marginLayoutParams5.rightMargin;
                }
                if (linearLayout4 != null) {
                    linearLayout4.measure(View.MeasureSpec.makeMeasureSpec(size6, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), TLObject.FLAG_30));
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) linearLayout4.getLayoutParams();
                    paddingRight2 += linearLayout4.getMeasuredWidth() + marginLayoutParams6.leftMargin + marginLayoutParams6.rightMargin;
                }
                ks9Var.O = Math.max(0, size6 - paddingRight2);
                super.onMeasure(i, i2);
                break;
            case 22:
                super.onMeasure(i, i2);
                if (fj6.a0) {
                    ((e2f) this.b).d.setPivotX(getMeasuredWidth());
                    break;
                }
                break;
            case 23:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round((1.0f - ((wrf) this.b).L0) * getMeasuredHeight()));
                break;
            case 24:
                super.onMeasure(i, 0);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 9:
                super.setAlpha(f);
                s sVar = (s) this.b;
                lff lffVar = sVar.S1;
                if (lffVar != null) {
                    lffVar.setAlpha(f * sVar.B2);
                    break;
                }
                break;
            case 17:
                super.setAlpha(f);
                ((ScrollSlidingTextTabStrip) this.b).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 21:
                scb scbVar = (scb) this.b;
                cg0 cg0Var = scbVar.b;
                if (getVisibility() == 8 && i == 0) {
                    scbVar.c();
                    if (tuh.e(3)) {
                        cg0Var.getImageReceiver().u0(false);
                    }
                } else if (i == 8) {
                    cg0Var.getImageReceiver().f();
                }
                super.setVisibility(i);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mme(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mme(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}

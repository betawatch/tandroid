// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kd extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(zi4 zi4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = zi4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(22.0f);
        int i = cyb.xi;
        byte b = 0;
        ShapeDrawable Y = cyb.Y(M, cyb.v0(null, i, false));
        azb M2 = ezb.M(i);
        imageView.setBackground(Y);
        ezb.j(imageView, Y, M2, null, null);
        addView(imageView, h3f.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        kza kzaVar = new kza(context);
        kzaVar.setTypeface(bm.o());
        kzaVar.setTextSize(1, 20.0f);
        int i2 = cyb.d5;
        ezb.X(kzaVar, i2, null);
        kzaVar.setGravity(1);
        kzaVar.setText(zi4Var.U0(kzaVar));
        qi7 qi7Var = zi4Var.P1;
        if (qi7Var != null && qi7Var.n) {
            b = 26;
        }
        kzaVar.s = b;
        addView(kzaVar, h3f.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(zi4Var.Q1.isEmpty() ? hi6.M0(2131750598, null) : hi6.M0(2131750599, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        ezb.X(textView, i2, null);
        addView(textView, h3f.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        ezb.s(imageView2, cyb.w6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new vh3(this, (byte) 13));
        addView(imageView2, h3f.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final nf2 a() {
        return ((nf2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((ac2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(tm0 tm0Var, xm0 xm0Var) {
        q02 q02Var = (q02) this.b;
        q02Var.c(tm0Var, xm0Var);
        q02Var.setIgnoreFastWay(true);
        q02Var.setFadeHeightTop(bm.M(48.0f));
        q02Var.setFadeHeightBottom(bm.M(48.0f));
    }

    public final void c() {
        nf2[] nf2VarArr = (nf2[]) this.b;
        nf2 nf2Var = nf2VarArr[0];
        nf2 nf2Var2 = nf2VarArr[1];
        nf2VarArr[0] = nf2Var2;
        nf2VarArr[1] = nf2Var;
        nf2Var2.n = true;
        nf2Var2.setVisibility(0);
        nf2VarArr[0].setScaleX(0.8f);
        nf2VarArr[0].setScaleY(0.8f);
        nf2VarArr[0].setAlpha(0.0f);
        nf2VarArr[0].setTranslationY(bm.M(20.0f));
        ViewPropertyAnimator translationY = nf2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        f73 f73Var = f73.h;
        ct8.u(translationY, f73Var, 320L);
        nf2 nf2Var3 = nf2VarArr[1];
        nf2Var3.n = false;
        nf2Var3.setVisibility(0);
        nf2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-bm.M(20.0f)).setInterpolator(f73Var).setDuration(320L).withEndAction(new pe2(nf2Var3, (byte) 1)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - bm.M(8.0f);
                a81 a81Var = (a81) this.b;
                io ioVar = a81Var.c;
                int c = measuredWidth - ((int) ioVar.c());
                io ioVar2 = a81Var.b;
                int c2 = (c + ((int) ioVar2.c())) / 2;
                if (!hi6.a0) {
                    ioVar2.setBounds(0, 0, c2, getHeight());
                    ioVar2.draw(canvas);
                    ioVar.setBounds(bm.M(8.0f) + c2, 0, getWidth(), getHeight());
                    ioVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 26:
                bj5 bj5Var = (bj5) this.b;
                st3 st3Var = bj5Var.q0;
                m55 m55Var = bj5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && st3Var != null) {
                    bj5Var.h0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (m55Var != null && !m55Var.r && m55Var.j(measuredWidth2, measuredHeight)) {
                        st3Var.b(m55Var.h(measuredWidth2, measuredHeight), -3);
                        m55Var.i();
                    }
                }
                super.dispatchDraw(canvas);
                bm.P(canvas, this, bj5Var.getThemedColor(cyb.X5), bj5Var.n0, 1.0f);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 16:
                if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                iz2 iz2Var = (iz2) this.b;
                if (iz2Var.n || iz2Var.K) {
                    iz2Var.c();
                    return true;
                }
                iz2Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                rk1 rk1Var = (rk1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    rk1Var.y.X0.H0();
                    for (View view : rk1Var.b.getViewPages()) {
                        if (view instanceof pk1) {
                            ((pk1) view).a.H0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                i62 i62Var = (i62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= i62Var.N0 && motionEvent.getY() <= i62Var.O0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 23:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    y05 y05Var = (y05) this.b;
                    if (y < y05Var.I1) {
                        y05Var.dismiss();
                        return true;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                i62 i62Var = (i62) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - i62Var.P0);
                boolean drawChild = i62Var.O ? false : super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 23:
                y05 y05Var = (y05) this.b;
                GradientDrawable gradientDrawable = y05Var.H1;
                if (view != y05Var.q1) {
                    return super.drawChild(canvas, view, j);
                }
                int i = y05Var.I1 + y05Var.D1;
                canvas.save();
                canvas.clipRect(0, i, getWidth(), getHeight());
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                if (y05Var.J1 <= 0.0f || gradientDrawable == null) {
                    return drawChild2;
                }
                gradientDrawable.setBounds(0, i, getWidth(), bm.M(14.0f) + i);
                gradientDrawable.setAlpha((int) (y05Var.J1 * 255.0f));
                gradientDrawable.draw(canvas);
                return drawChild2;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 5:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 17:
                jy3 jy3Var = (jy3) this.b;
                k9d k9dVar = jy3Var.i1;
                fy3 fy3Var = jy3Var.h1;
                super.onDetachedFromWindow();
                try {
                    if ((!jy3Var.C0() || fy3Var.getVisibility() != 0) && fy3Var.getParent() != null) {
                        removeView(fy3Var);
                        fy3Var.stopLoading();
                        fy3Var.loadUrl("about:blank");
                        fy3Var.destroy();
                    }
                    if (!k9dVar.f() && !jy3Var.C0()) {
                        if (jy3.N1 == jy3Var) {
                            jy3.N1 = null;
                        }
                        k9dVar.b();
                        break;
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.onDraw(canvas);
                tf1 tf1Var = (tf1) this.b;
                if (tf1Var == null) {
                    tf1Var = new tf1();
                    this.b = tf1Var;
                    tf1Var.k = false;
                    tf1Var.m = 2.0f;
                }
                tf1Var.f = getMeasuredWidth();
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((tf1) this.b).a(bm.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((cm0) this.b).e.a(canvas);
                break;
            case 10:
                i62 i62Var = (i62) this.b;
                Paint paint = i62Var.r0;
                paint.setColor(cyb.u0(cyb.b5, i62Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - i62Var.P0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                ra2 ra2Var = (ra2) this.b;
                if (ra2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - ra2Var.y, getWidth(), getHeight(), ra2Var.E);
                    break;
                }
                break;
            case 29:
                super.onDraw(canvas);
                yk8 yk8Var = (yk8) this.b;
                Paint paint2 = yk8Var.c1;
                z38 z38Var = yk8Var.V0;
                paint2.setAlpha((int) ((1.0f - yk8Var.e1) * z38Var.getAlpha() * 102.0f));
                RectF rectF2 = bm.P;
                z38Var.b(rectF2);
                float translationY = z38Var.getTranslationY() + yk8Var.D0.getTranslationY() + z38Var.getTop() + r3.getTop();
                float f = rectF2.left;
                l48 l48Var = yk8Var.W0;
                rectF2.set(bm.U1(f, l48Var.getLeft(), yk8Var.e1), bm.U1(rectF2.top + translationY, l48Var.getTop() - l48Var.getTranslationY(), yk8Var.e1), bm.U1(rectF2.right, l48Var.getRight(), yk8Var.e1), bm.U1(translationY + rectF2.bottom, l48Var.getBottom() - l48Var.getTranslationY(), yk8Var.e1));
                float M = bm.M(bm.X1(yk8Var.e1, 32, 16));
                Paint paint3 = yk8Var.d1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * yk8Var.e1));
                canvas.drawRoundRect(rectF2, M, M, paint3);
                paint3.setAlpha(alpha);
                canvas.drawRoundRect(rectF2, M, M, paint2);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(RadioButton.class.getName());
                accessibilityNodeInfo.setChecked(((RadioButton) this.b).f);
                accessibilityNodeInfo.setCheckable(true);
                break;
            case 6:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 6:
                super.onInterceptTouchEvent(motionEvent);
                return true;
            case 10:
                i62 i62Var = (i62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= i62Var.N0 && motionEvent.getY() <= i62Var.O0)) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        char c;
        int i5;
        int i6;
        int left;
        int measuredWidth;
        int measuredWidth2;
        int measuredHeight;
        int M;
        int measuredHeight2;
        int i7;
        int i8;
        char c2 = 2;
        int i9 = 0;
        switch (this.a) {
            case 0:
                int childCount = getChildCount();
                int i10 = i3 - i;
                if (((de) this.b).I0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i10 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - bm.M(8.0f)) / 2);
                    int i11 = paddingRight - max;
                    if (!hi6.a0) {
                        paddingLeft = i11;
                        i11 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = bm.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i11, paddingTop, i11 + max, bm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, bm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i11, M2, i11 + max, bm.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, bm.M(40.0f) + M2);
                        break;
                    }
                } else {
                    View view = null;
                    int i12 = 0;
                    while (i12 < childCount) {
                        View childAt = getChildAt(i12);
                        Integer num = (Integer) childAt.getTag();
                        if (num == null) {
                            c = c2;
                            int measuredWidth3 = childAt.getMeasuredWidth();
                            int measuredHeight3 = childAt.getMeasuredHeight();
                            if (view != null) {
                                i6 = ((view.getMeasuredWidth() - measuredWidth3) / 2) + view.getLeft();
                                i5 = ((view.getMeasuredHeight() - measuredHeight3) / 2) + view.getTop();
                            } else {
                                i5 = 0;
                                i6 = 0;
                            }
                            childAt.layout(i6, i5, measuredWidth3 + i6, measuredHeight3 + i5);
                        } else if (num.intValue() == -1) {
                            if (hi6.a0) {
                                c = c2;
                                childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                c = c2;
                                childAt.layout((i10 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i10 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                            }
                            view = childAt;
                        } else {
                            c = c2;
                            if (num.intValue() == -2) {
                                if (hi6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = ps9.v(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i10 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = ct8.C(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (hi6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i10 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - bm.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i13 = left - measuredWidth;
                                    childAt.layout(i13, getPaddingTop(), childAt.getMeasuredWidth() + i13, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft3 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + bm.M(8.0f);
                                    childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (hi6.a0) {
                                    childAt.layout((i10 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i10 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            }
                        }
                        i12++;
                        c2 = c;
                    }
                    break;
                }
                break;
            case 2:
                int paddingLeft4 = ((i3 - i) - getPaddingLeft()) - getPaddingRight();
                int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
                int min = Math.min(paddingLeft4, paddingTop2) - bm.M(24.0f);
                int min2 = Math.min(bm.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - bm.M(48.0f);
                md0 md0Var = (md0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = md0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = m4f.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - bm.M(48.0f), min2, min);
                ed0 ed0Var = md0Var.c;
                ed0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int E = ct8.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ed0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = bm.M(8.0f) + E;
                layoutParams2.topMargin = bm.M(4.0f) + ps9.v(8.0f, E, b);
                layoutParams2.leftMargin = bm.M(4.0f);
                layoutParams2.rightMargin = bm.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = bm.M(36.0f);
                int i14 = ((i3 - i) - M4) / 2;
                int i15 = ((i4 - i2) - M4) / 2;
                ((cm0) this.b).e.f(i14, i15, i14 + M4, M4 + i15);
                break;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
                TextView textView = chatAttachAlertPhotoLayout.C0;
                if (getMeasuredWidth() == bm.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i16 = measuredHeight / 2;
                    measuredHeight2 = bm.M(17.0f) + measuredHeight + i16;
                    i8 = i16 - bm.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - bm.M(13.0f);
                    int i17 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i17 + bm.M(17.0f);
                    M = i17 - bm.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - bm.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - bm.M(12.0f);
                if (getMeasuredWidth() == bm.M(126.0f)) {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), getMeasuredHeight(), (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + getMeasuredHeight());
                } else {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), measuredHeight4, (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + measuredHeight4);
                }
                shutterButton.layout(measuredWidth2 - (shutterButton.getMeasuredWidth() / 2), measuredHeight - (shutterButton.getMeasuredHeight() / 2), (shutterButton.getMeasuredWidth() / 2) + measuredWidth2, (shutterButton.getMeasuredHeight() / 2) + measuredHeight);
                imageView.layout(i7 - (imageView.getMeasuredWidth() / 2), measuredHeight2 - (imageView.getMeasuredHeight() / 2), (imageView.getMeasuredWidth() / 2) + i7, (imageView.getMeasuredHeight() / 2) + measuredHeight2);
                while (i9 < 2) {
                    ImageView imageView2 = imageViewArr[i9];
                    imageView2.layout(M - (imageView2.getMeasuredWidth() / 2), i8 - (imageViewArr[i9].getMeasuredHeight() / 2), (imageViewArr[i9].getMeasuredWidth() / 2) + M, (imageViewArr[i9].getMeasuredHeight() / 2) + i8);
                    i9++;
                }
                break;
            case 12:
                super.onLayout(z, i, i2, i3, i4);
                ra2 ra2Var = (ra2) this.b;
                if (ra2Var.P && z) {
                    ra2Var.k0(ra2Var.R.e);
                    break;
                }
                break;
            case 20:
                ed4 ed4Var = (ed4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = ed4.n() + ed4Var.G0[intValue];
                        boolean z2 = childAt2 instanceof mf0;
                        int[] iArr = ed4Var.H0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, ed4Var.E0);
                        } else {
                            int M6 = (n + iArr[intValue]) - bm.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), ed4Var.E0 - bm.M(22.0f), M6, ed4Var.E0 - bm.M(6.0f));
                        }
                    }
                }
                break;
            case 23:
                y05 y05Var = (y05) this.b;
                o61 o61Var = y05Var.A1;
                int top = o61Var != null ? o61Var.getTop() : 0;
                super.onLayout(z, i, i2, i3, i4);
                if (o61Var != null && top != 0 && top != o61Var.getTop()) {
                    float translationY = o61Var.getTranslationY() + (top - o61Var.getTop());
                    View[] viewArr = {o61Var, y05Var.B1};
                    while (i9 < 2) {
                        View view2 = viewArr[i9];
                        view2.animate().cancel();
                        view2.setTranslationY(translationY);
                        view2.animate().translationY(0.0f).setStartDelay(0L).setDuration(250L).setInterpolator(kb.w).start();
                        i9++;
                    }
                    break;
                }
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                ch5 ch5Var = (ch5) this.b;
                kd kdVar = ch5Var.b;
                int[] iArr2 = ch5Var.I;
                kdVar.getLocationOnScreen(iArr2);
                ch5Var.P = iArr2[0];
                ch5Var.O = iArr2[1] - bm.M(25.0f);
                break;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                bj5 bj5Var = (bj5) this.b;
                bj5Var.j0();
                bj5Var.k0();
                ou4 ou4Var = bj5Var.f;
                qb4 qb4Var = bj5Var.b;
                ou4Var.setTranslationY(qb4Var.f);
                bj5Var.l0();
                bj5Var.e.setTranslationY(bm.M(48.0f) + qb4Var.f);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        byte b = 1;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int childCount = getChildCount();
                if (!((de) this.b).I0) {
                    int i5 = 0;
                    while (r4 < childCount) {
                        View childAt = getChildAt(r4);
                        if ((childAt instanceof TextView) && childAt.getTag() != null) {
                            i5 = childAt.getMeasuredWidth() + i5;
                        }
                        r4++;
                    }
                    if (i5 > measuredWidth) {
                        View findViewWithTag = findViewWithTag(-2);
                        View findViewWithTag2 = findViewWithTag(-4);
                        View findViewWithTag3 = findViewWithTag(-3);
                        if (findViewWithTag != null && findViewWithTag3 != null) {
                            if (findViewWithTag.getMeasuredWidth() >= findViewWithTag3.getMeasuredWidth()) {
                                findViewWithTag.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredWidth() - (i5 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            } else {
                                findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i5 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            }
                        } else if (findViewWithTag2 != null && findViewWithTag3 != null) {
                            if (findViewWithTag2.getMeasuredWidth() >= findViewWithTag3.getMeasuredWidth()) {
                                findViewWithTag2.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredWidth() - (i5 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            } else {
                                findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i5 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            }
                        }
                    }
                } else {
                    int max = Math.max(0, (measuredWidth - bm.M(8.0f)) / 2);
                    while (r4 < childCount) {
                        View childAt2 = getChildAt(r4);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(40.0f), TLObject.FLAG_30));
                        }
                        r4++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= bm.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M((((jy3) this.b).z1 ? 22 : 0) + 84) + ((int) Math.min(r11.x1 / (r11.w1 / size), bm.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                o54 o54Var = ((o44) this.b).G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) o54Var.getParent()) != null ? (int) (r11.getMeasuredHeight() - o54Var.getY()) : bm.M(120.0f)) - o54Var.c1, TLObject.FLAG_30));
                break;
            case 19:
                o54 o54Var2 = ((j54) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (ct8.E(8.0f, o54Var2.E0.getMeasuredHeight() - o54Var2.c1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                ed4 ed4Var = (ed4) this.b;
                int n = ed4.n() + (hi6.a0 ? ed4.l() : bm.M(14.0f));
                int i6 = 0;
                while (true) {
                    int[] iArr = ed4Var.H0;
                    if (i6 >= iArr.length) {
                        while (r4 < getChildCount()) {
                            View childAt3 = getChildAt(r4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof mf0;
                                int[] iArr2 = ed4Var.H0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ed4Var.E0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r4++;
                        }
                        setMeasuredDimension(n, ed4Var.E0);
                        break;
                    } else {
                        n += iArr[i6] + (i6 > 0 ? bm.M(4.0f) : 0);
                        i6++;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(171.0f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(156.0f), TLObject.FLAG_30));
                break;
            case 23:
                y05 y05Var = (y05) this.b;
                if (y05Var.d) {
                    i3 = bm.q.y - bm.m;
                    i4 = y05Var.e;
                } else {
                    i3 = bm.q.y;
                    i4 = bm.m;
                }
                int i7 = i3 - i4;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i7 = Math.min(i7, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                if (y05Var.d && !y05Var.L1) {
                    bm.f3(new o05(y05Var, b));
                }
                y05Var.L1 = y05Var.d;
                break;
            case 24:
                super.onMeasure(i, i2);
                ((j35) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 26:
                bj5 bj5Var = (bj5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (bm.R1() || size3 > size2) {
                    bj5Var.d0 = bm.M(144.0f);
                } else {
                    bj5Var.d0 = bm.M(56.0f);
                }
                aVar = ((e) bj5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bj5Var.s.getLayoutParams();
                aVar2 = ((e) bj5Var).actionBar;
                marginLayoutParams.topMargin = bm.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) bj5Var.e.getLayoutParams();
                aVar3 = ((e) bj5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) bj5Var.f.getLayoutParams();
                aVar4 = ((e) bj5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) bj5Var.h.getLayoutParams();
                aVar5 = ((e) bj5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                bj5Var.h.getLayoutParams().height = bj5Var.d0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) bj5Var.d.getLayoutParams();
                aVar6 = ((e) bj5Var).actionBar;
                marginLayoutParams5.height = bm.M(53.0f) + aVar6.getMeasuredHeight() + bj5Var.d0;
                bj5Var.m0();
                super.onMeasure(i, i2);
                break;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                ((sy5) this.b).x = (bm.R1() || View.MeasureSpec.getSize(i2) > size4) ? bm.M(144.0f) : bm.M(78.0f);
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 16:
                super.onSizeChanged(i, i2, i3, i4);
                iz2 iz2Var = (iz2) this.b;
                em0.d(iz2Var.s, iz2Var.y);
                iz2Var.t.d();
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 29:
                if (motionEvent.getActionMasked() == 0) {
                    yk8 yk8Var = (yk8) this.b;
                    if (yk8Var.f1) {
                        yk8Var.v0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 9:
                super.onViewAdded(view);
                bringChildToFront((q02) this.b);
                break;
            default:
                super.onViewAdded(view);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 5:
                super.setTranslationY(f);
                vy0 vy0Var = (vy0) this.b;
                FrameLayout frameLayout = vy0Var.E;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(vy0Var.c.getHeight() - vy0Var.b.getY())) + vy0Var.r0);
                }
                vy0Var.a0(f);
                break;
            case 6:
            default:
                super.setTranslationY(f);
                break;
            case 7:
                super.setTranslationY(f);
                ((ih1) this.b).Y.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 25:
                super.setVisibility(i);
                ((ch5) this.b).d.setVisibility(i);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 6:
                a81 a81Var = (a81) this.b;
                return drawable == a81Var.c || drawable == a81Var.b || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(Context context) {
        super(context);
        this.a = (byte) 9;
        q02 q02Var = new q02(context);
        this.b = q02Var;
        addView(q02Var, h3f.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(Context context, yxb yxbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new nf2[2];
        int i = 0;
        while (true) {
            nf2[] nf2VarArr = (nf2[]) this.b;
            if (i < nf2VarArr.length) {
                nf2VarArr[i] = new nf2(context, yxbVar);
                addView(((nf2[]) this.b)[i], h3f.e(-1, -1, rv7.D1));
                i++;
            } else {
                nf2VarArr[0].setVisibility(0);
                ((nf2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(Context context, String str, s83 s83Var) {
        super(context);
        this.a = (byte) 27;
        int M = bm.M(12.0f);
        int i = cyb.d5;
        Drawable Y = cyb.Y(M, cyb.p1(0.06f, cyb.u0(i, s83Var)));
        azb K = ezb.K(0.06f, i);
        setBackground(Y);
        ezb.j(this, Y, K, null, s83Var);
        LinearLayout i2 = ps9.i(context, 1);
        addView(i2, h3f.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        jo joVar = new jo(context, false, true, true);
        this.b = joVar;
        joVar.b(0.6f, 450L, f73.h);
        joVar.setTextSize(bm.M(17.0f));
        ezb.U(joVar, i, s83Var);
        joVar.setScaleProperty(0.7f);
        joVar.setGravity(17);
        joVar.setTypeface(bm.o());
        joVar.setAllowCancel(true);
        i2.addView(joVar, h3f.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        ezb.X(textView, i, s83Var);
        textView.setGravity(17);
        i2.addView(textView, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(ra2 ra2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = ra2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(yk8 yk8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = yk8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}

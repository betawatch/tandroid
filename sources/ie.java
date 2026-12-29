// default package

import android.app.Activity;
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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ie extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(wj4 wj4Var, Context context) {
        super(context);
        this.a = (byte) 22;
        this.b = wj4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = nm.M(22.0f);
        int i = yle.xi;
        byte b = 0;
        ShapeDrawable Z = yle.Z(M, yle.v0(null, i, false));
        wme M2 = ane.M(i);
        imageView.setBackground(Z);
        ane.j(imageView, Z, M2, null, null);
        addView(imageView, euh.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        qza qzaVar = new qza(context);
        qzaVar.setTypeface(nm.o());
        qzaVar.setTextSize(1, 20.0f);
        int i2 = yle.d5;
        ane.X(qzaVar, i2, null);
        qzaVar.setGravity(1);
        qzaVar.setText(wj4Var.V0(qzaVar));
        sj7 sj7Var = wj4Var.S1;
        if (sj7Var != null && sj7Var.n) {
            b = 26;
        }
        qzaVar.s = b;
        addView(qzaVar, euh.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(wj4Var.T1.isEmpty() ? fj6.M0(2131750562, null) : fj6.M0(2131750563, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        ane.X(textView, i2, null);
        addView(textView, euh.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        ane.s(imageView2, yle.w6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new uh3(this, (byte) 14));
        addView(imageView2, euh.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final cf2 a() {
        return ((cf2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 14:
                super.addView(view, i, i2);
                ((ub2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(kn0 kn0Var, nn0 nn0Var) {
        o02 o02Var = (o02) this.b;
        o02Var.c(kn0Var, nn0Var);
        o02Var.setIgnoreFastWay(true);
        o02Var.setFadeHeightTop(nm.M(48.0f));
        o02Var.setFadeHeightBottom(nm.M(48.0f));
    }

    public final void c() {
        cf2[] cf2VarArr = (cf2[]) this.b;
        cf2 cf2Var = cf2VarArr[0];
        cf2 cf2Var2 = cf2VarArr[1];
        cf2VarArr[0] = cf2Var2;
        cf2VarArr[1] = cf2Var;
        cf2Var2.n = true;
        cf2Var2.setVisibility(0);
        cf2VarArr[0].setScaleX(0.8f);
        cf2VarArr[0].setScaleY(0.8f);
        cf2VarArr[0].setAlpha(0.0f);
        cf2VarArr[0].setTranslationY(nm.M(20.0f));
        ViewPropertyAnimator translationY = cf2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        i63 i63Var = i63.h;
        nu8.u(translationY, i63Var, 320L);
        cf2 cf2Var3 = cf2VarArr[1];
        cf2Var3.n = false;
        cf2Var3.setVisibility(0);
        cf2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-nm.M(20.0f)).setInterpolator(i63Var).setDuration(320L).withEndAction(new wa2(cf2Var3, (byte) 3)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 7:
                int measuredWidth = getMeasuredWidth() - nm.M(8.0f);
                h81 h81Var = (h81) this.b;
                uo uoVar = h81Var.c;
                int c = measuredWidth - ((int) uoVar.c());
                uo uoVar2 = h81Var.b;
                int c2 = (c + ((int) uoVar2.c())) / 2;
                if (!fj6.a0) {
                    uoVar2.setBounds(0, 0, c2, getHeight());
                    uoVar2.draw(canvas);
                    uoVar.setBounds(nm.M(8.0f) + c2, 0, getWidth(), getHeight());
                    uoVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 28:
                lj5 lj5Var = (lj5) this.b;
                ju3 ju3Var = lj5Var.t0;
                e75 e75Var = lj5Var.u0;
                if (Build.VERSION.SDK_INT >= 31 && ju3Var != null) {
                    lj5Var.o0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (e75Var != null && !e75Var.r && e75Var.k(measuredWidth2, measuredHeight)) {
                        ju3Var.b(e75Var.i(measuredWidth2, measuredHeight), -3);
                        e75Var.j();
                    }
                }
                super.dispatchDraw(canvas);
                nm.P(canvas, this, lj5Var.getThemedColor(yle.X5), lj5Var.q0, 1.0f);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 17:
                if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                oy2 oy2Var = (oy2) this.b;
                if (oy2Var.n || oy2Var.K) {
                    oy2Var.c();
                    return true;
                }
                oy2Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 9:
                vk1 vk1Var = (vk1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    vk1Var.y.a1.I0();
                    for (View view : vk1Var.b.getViewPages()) {
                        if (view instanceof tk1) {
                            ((tk1) view).a.I0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 11:
                b62 b62Var = (b62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= b62Var.Q0 && motionEvent.getY() <= b62Var.R0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 24:
                if (motionEvent.getActionMasked() == 0) {
                    float y = motionEvent.getY();
                    c25 c25Var = (c25) this.b;
                    if (y < c25Var.O1) {
                        c25Var.dismiss();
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
            case 11:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                b62 b62Var = (b62) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - b62Var.S0);
                boolean drawChild = b62Var.R ? false : super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 24:
                c25 c25Var = (c25) this.b;
                GradientDrawable gradientDrawable = c25Var.N1;
                if (view != c25Var.q1) {
                    if (view != c25Var.E1) {
                        return super.drawChild(canvas, view, j);
                    }
                    if (c25Var.H1 <= 0) {
                        return false;
                    }
                    int M = nm.M(96.0f) + c25Var.O1;
                    canvas.save();
                    canvas.clipRect(0, M, getWidth(), c25Var.H1 + M);
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild2;
                }
                int B0 = c25Var.B0() + c25Var.O1;
                canvas.save();
                canvas.clipRect(0, B0, getWidth(), getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                if (c25Var.P1 > 0.0f && gradientDrawable != null) {
                    gradientDrawable.setBounds(0, B0, getWidth(), nm.M(14.0f) + B0);
                    gradientDrawable.setAlpha((int) (c25Var.P1 * 255.0f));
                    gradientDrawable.draw(canvas);
                }
                return drawChild3;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 6:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 18:
                hz3 hz3Var = (hz3) this.b;
                vzf vzfVar = hz3Var.l1;
                dz3 dz3Var = hz3Var.k1;
                super.onDetachedFromWindow();
                try {
                    if ((!hz3Var.D0() || dz3Var.getVisibility() != 0) && dz3Var.getParent() != null) {
                        removeView(dz3Var);
                        dz3Var.stopLoading();
                        dz3Var.loadUrl("about:blank");
                        dz3Var.destroy();
                    }
                    if (!vzfVar.f() && !hz3Var.D0()) {
                        if (hz3.Q1 == hz3Var) {
                            hz3.Q1 = null;
                        }
                        vzfVar.b();
                        break;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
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
                vf1 vf1Var = (vf1) this.b;
                if (vf1Var == null) {
                    vf1Var = new vf1();
                    this.b = vf1Var;
                    vf1Var.k = false;
                    vf1Var.m = 2.0f;
                }
                vf1Var.f = getMeasuredWidth();
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((vf1) this.b).a(nm.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((tm0) this.b).e.a(canvas);
                break;
            case 11:
                b62 b62Var = (b62) this.b;
                Paint paint = b62Var.u0;
                paint.setColor(yle.u0(yle.b5, b62Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - b62Var.S0, paint);
                break;
            case 13:
                super.onDraw(canvas);
                ma2 ma2Var = (ma2) this.b;
                if (ma2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - ma2Var.y, getWidth(), getHeight(), ma2Var.H);
                    break;
                }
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
            case 7:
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
            case 7:
                super.onInterceptTouchEvent(motionEvent);
                return true;
            case 11:
                b62 b62Var = (b62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= b62Var.Q0 && motionEvent.getY() <= b62Var.R0)) {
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
                if (((ze) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i10 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - nm.M(8.0f)) / 2);
                    int i11 = paddingRight - max;
                    if (!fj6.a0) {
                        paddingLeft = i11;
                        i11 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = nm.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i11, paddingTop, i11 + max, nm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, nm.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i11, M2, i11 + max, nm.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, nm.M(40.0f) + M2);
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
                            if (fj6.a0) {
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
                                if (fj6.a0) {
                                    int paddingLeft2 = getPaddingLeft();
                                    if (view != null) {
                                        paddingLeft2 = y69.v(8.0f, view.getMeasuredWidth(), paddingLeft2);
                                    }
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingRight2 = (i10 - getPaddingRight()) - childAt.getMeasuredWidth();
                                    if (view != null) {
                                        paddingRight2 = nu8.C(8.0f, view.getMeasuredWidth(), paddingRight2);
                                    }
                                    childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (fj6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i10 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - nm.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i13 = left - measuredWidth;
                                    childAt.layout(i13, getPaddingTop(), childAt.getMeasuredWidth() + i13, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft3 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + nm.M(8.0f);
                                    childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (fj6.a0) {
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
                int min = Math.min(paddingLeft4, paddingTop2) - nm.M(24.0f);
                int min2 = Math.min(nm.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - nm.M(48.0f);
                de0 de0Var = (de0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = de0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = mvh.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - nm.M(48.0f), min2, min);
                wd0 wd0Var = de0Var.c;
                wd0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int E = nu8.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wd0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = nm.M(8.0f) + E;
                layoutParams2.topMargin = nm.M(4.0f) + y69.v(8.0f, E, b);
                layoutParams2.leftMargin = nm.M(4.0f);
                layoutParams2.rightMargin = nm.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = nm.M(36.0f);
                int i14 = ((i3 - i) - M4) / 2;
                int i15 = ((i4 - i2) - M4) / 2;
                ((tm0) this.b).e.f(i14, i15, i14 + M4, M4 + i15);
                break;
            case 12:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
                TextView textView = chatAttachAlertPhotoLayout.F0;
                if (getMeasuredWidth() == nm.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i16 = measuredHeight / 2;
                    measuredHeight2 = nm.M(17.0f) + measuredHeight + i16;
                    i8 = i16 - nm.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - nm.M(13.0f);
                    int i17 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i17 + nm.M(17.0f);
                    M = i17 - nm.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - nm.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - nm.M(12.0f);
                if (getMeasuredWidth() == nm.M(126.0f)) {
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
            case 13:
                super.onLayout(z, i, i2, i3, i4);
                ma2 ma2Var = (ma2) this.b;
                if (ma2Var.S && z) {
                    ma2Var.r0(ma2Var.U.e);
                    break;
                }
                break;
            case 21:
                yd4 yd4Var = (yd4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = yd4.n() + yd4Var.K0[intValue];
                        boolean z2 = childAt2 instanceof cg0;
                        int[] iArr = yd4Var.L0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, yd4Var.I0);
                        } else {
                            int M6 = (n + iArr[intValue]) - nm.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), yd4Var.I0 - nm.M(22.0f), M6, yd4Var.I0 - nm.M(6.0f));
                        }
                    }
                }
                break;
            case 24:
                c25 c25Var = (c25) this.b;
                w61 w61Var = c25Var.A1;
                int top = w61Var != null ? w61Var.getTop() : 0;
                super.onLayout(z, i, i2, i3, i4);
                if (w61Var != null && top != 0 && top != w61Var.getTop()) {
                    float translationY = w61Var.getTranslationY() + (top - w61Var.getTop());
                    View[] viewArr = {w61Var, c25Var.B1};
                    while (i9 < 2) {
                        View view2 = viewArr[i9];
                        view2.animate().cancel();
                        view2.setTranslationY(translationY);
                        view2.animate().translationY(0.0f).setStartDelay(0L).setDuration(250L).setInterpolator(ib.w).start();
                        i9++;
                    }
                    break;
                }
                break;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                th5 th5Var = (th5) this.b;
                ie ieVar = th5Var.b;
                int[] iArr2 = th5Var.L;
                ieVar.getLocationOnScreen(iArr2);
                th5Var.S = iArr2[0];
                th5Var.R = iArr2[1] - nm.M(25.0f);
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                ((pf5) this.b).A0();
                break;
            case 28:
                super.onLayout(z, i, i2, i3, i4);
                lj5 lj5Var = (lj5) this.b;
                lj5Var.q0();
                lj5Var.r0();
                jv4 jv4Var = lj5Var.f;
                mc4 mc4Var = lj5Var.b;
                jv4Var.setTranslationY(mc4Var.f);
                lj5Var.s0();
                lj5Var.e.setTranslationY(nm.M(48.0f) + mc4Var.f);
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
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int childCount = getChildCount();
                if (!((ze) this.b).L0) {
                    int i5 = 0;
                    while (r7 < childCount) {
                        View childAt = getChildAt(r7);
                        if ((childAt instanceof TextView) && childAt.getTag() != null) {
                            i5 = childAt.getMeasuredWidth() + i5;
                        }
                        r7++;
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
                    int max = Math.max(0, (measuredWidth - nm.M(8.0f)) / 2);
                    while (r7 < childCount) {
                        View childAt2 = getChildAt(r7);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(40.0f), TLObject.FLAG_30));
                        }
                        r7++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= nm.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 18:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M((((hz3) this.b).C1 ? 22 : 0) + 84) + ((int) Math.min(r3.A1 / (r3.z1 / size), nm.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 19:
                u54 u54Var = ((v44) this.b).J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) u54Var.getParent()) != null ? (int) (r3.getMeasuredHeight() - u54Var.getY()) : nm.M(120.0f)) - u54Var.f1, TLObject.FLAG_30));
                break;
            case 20:
                u54 u54Var2 = ((p54) this.b).U;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (nu8.E(8.0f, u54Var2.H0.getMeasuredHeight() - u54Var2.f1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 21:
                yd4 yd4Var = (yd4) this.b;
                int n = yd4.n() + (fj6.a0 ? yd4.l() : nm.M(14.0f));
                int i6 = 0;
                while (true) {
                    int[] iArr = yd4Var.L0;
                    if (i6 >= iArr.length) {
                        while (r7 < getChildCount()) {
                            View childAt3 = getChildAt(r7);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof cg0;
                                int[] iArr2 = yd4Var.L0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(yd4Var.I0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r7++;
                        }
                        setMeasuredDimension(n, yd4Var.I0);
                        break;
                    } else {
                        n += iArr[i6] + (i6 > 0 ? nm.M(4.0f) : 0);
                        i6++;
                    }
                }
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(171.0f), TLObject.FLAG_30));
                break;
            case 23:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(156.0f), TLObject.FLAG_30));
                break;
            case 24:
                c25 c25Var = (c25) this.b;
                if (c25Var.d) {
                    i3 = nm.q.y - nm.m;
                    i4 = c25Var.e;
                } else {
                    i3 = nm.q.y;
                    i4 = nm.m;
                }
                int i7 = i3 - i4;
                if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) > 0) {
                    i7 = Math.min(i7, View.MeasureSpec.getSize(i2));
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                if (c25Var.d && !c25Var.R1) {
                    nm.h3(new al4(c25Var, (byte) 24));
                }
                c25Var.R1 = c25Var.d;
                break;
            case 25:
                super.onMeasure(i, i2);
                ((q45) this.b).O.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 27:
                pf5 pf5Var = (pf5) this.b;
                boolean z2 = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pf5Var.l1.getLayoutParams();
                if (z2) {
                    int M = nm.M(80.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                } else {
                    int M2 = nm.M(16.0f);
                    marginLayoutParams.leftMargin = M2;
                    marginLayoutParams.rightMargin = M2;
                }
                int E = nu8.E(200.0f, View.MeasureSpec.getSize(i), 2);
                pf5Var.k1.setPadding(E, 0, E, 0);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(370.0f), TLObject.FLAG_30));
                measureChildWithMargins(pf5Var.m1, 0, 0, View.MeasureSpec.makeMeasureSpec(nm.M(64.0f), TLObject.FLAG_30), 0);
                break;
            case 28:
                lj5 lj5Var = (lj5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (nm.S1() || size3 > size2) {
                    lj5Var.g0 = nm.M(144.0f);
                } else {
                    lj5Var.g0 = nm.M(56.0f);
                }
                aVar = ((e) lj5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) lj5Var.s.getLayoutParams();
                aVar2 = ((e) lj5Var).actionBar;
                marginLayoutParams2.topMargin = nm.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) lj5Var.e.getLayoutParams();
                aVar3 = ((e) lj5Var).actionBar;
                marginLayoutParams3.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) lj5Var.f.getLayoutParams();
                aVar4 = ((e) lj5Var).actionBar;
                marginLayoutParams4.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) lj5Var.h.getLayoutParams();
                aVar5 = ((e) lj5Var).actionBar;
                marginLayoutParams5.topMargin = aVar5.getMeasuredHeight();
                lj5Var.h.getLayoutParams().height = lj5Var.g0;
                ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) lj5Var.d.getLayoutParams();
                aVar6 = ((e) lj5Var).actionBar;
                marginLayoutParams6.height = nm.M(53.0f) + aVar6.getMeasuredHeight() + lj5Var.g0;
                lj5Var.t0();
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
            case 17:
                super.onSizeChanged(i, i2, i3, i4);
                oy2 oy2Var = (oy2) this.b;
                vm0.d(oy2Var.s, oy2Var.y);
                oy2Var.t.d();
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 10:
                super.onViewAdded(view);
                bringChildToFront((o02) this.b);
                break;
            default:
                super.onViewAdded(view);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 6:
                super.setTranslationY(f);
                dz0 dz0Var = (dz0) this.b;
                FrameLayout frameLayout = dz0Var.H;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(dz0Var.c.getHeight() - dz0Var.b.getY())) + dz0Var.u0);
                }
                dz0Var.b0(f);
                break;
            case 7:
            default:
                super.setTranslationY(f);
                break;
            case 8:
                super.setTranslationY(f);
                ((kh1) this.b).b0.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 26:
                super.setVisibility(i);
                ((th5) this.b).d.setVisibility(i);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 7:
                h81 h81Var = (h81) this.b;
                return drawable == h81Var.c || drawable == h81Var.b || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ie(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(Context context) {
        super(context);
        this.a = (byte) 10;
        o02 o02Var = new o02(context);
        this.b = o02Var;
        addView(o02Var, euh.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(Context context, ule uleVar) {
        super(context);
        this.a = (byte) 15;
        this.b = new cf2[2];
        int i = 0;
        while (true) {
            cf2[] cf2VarArr = (cf2[]) this.b;
            if (i < cf2VarArr.length) {
                cf2VarArr[i] = new cf2(context, uleVar);
                addView(((cf2[]) this.b)[i], euh.e(-1, -1, ex7.D1));
                i++;
            } else {
                cf2VarArr[0].setVisibility(0);
                ((cf2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(Context context, String str, y73 y73Var) {
        super(context);
        this.a = (byte) 29;
        int M = nm.M(12.0f);
        int i = yle.d5;
        Drawable Z = yle.Z(M, yle.q1(0.06f, yle.u0(i, y73Var)));
        wme K = ane.K(0.06f, i);
        setBackground(Z);
        ane.j(this, Z, K, null, y73Var);
        LinearLayout j = y69.j(context, 1);
        addView(j, euh.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        vo voVar = new vo(context, false, true, true);
        this.b = voVar;
        voVar.b(0.6f, 450L, i63.h);
        voVar.setTextSize(nm.M(17.0f));
        ane.U(voVar, i, y73Var);
        voVar.setScaleProperty(0.7f);
        voVar.setGravity(17);
        voVar.setTypeface(nm.o());
        voVar.setAllowCancel(true);
        j.addView(voVar, euh.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        ane.X(textView, i, y73Var);
        textView.setGravity(17);
        j.addView(textView, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(ma2 ma2Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = ma2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(hq0 hq0Var, Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = hq0Var;
        final byte b = 0;
        setWillNotDraw(false);
        fq0 fq0Var = new fq0(hq0Var, getContext());
        fq0 fq0Var2 = new fq0(hq0Var, getContext());
        fq0 fq0Var3 = new fq0(hq0Var, getContext());
        fq0Var.b(R.drawable.filled_boost_plus, fj6.M0(2131753619, null));
        fq0Var2.b(R.drawable.filled_gift_premium, fj6.M0(2131749212, null));
        fq0Var3.b(R.drawable.filled_info, fj6.M0(2131750753, null));
        fq0Var.setOnClickListener(new View.OnClickListener(this) { // from class: eq0
            public final /* synthetic */ ie b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ule uleVar;
                byte b2 = b;
                ie ieVar = this.b;
                switch (b2) {
                    case 0:
                        hq0 hq0Var2 = (hq0) ieVar.b;
                        long j = hq0Var2.V;
                        ki1 ki1Var = hq0Var2.Y;
                        ujd ujdVar = hq0Var2.X;
                        int i = kb6.Q2;
                        if (ki1Var != null && ujdVar != null && hq0Var2.getParentActivity() != null) {
                            kb6 kb6Var = new kb6(19, hq0Var2.getCurrentAccount(), hq0Var2.getResourceProvider(), hq0Var2.getParentActivity(), hq0Var2);
                            kb6Var.n1(ki1Var);
                            kb6Var.m1(ujdVar, true);
                            kb6Var.o1(j);
                            kb6Var.a2 = null;
                            hq0Var2.showDialog(kb6Var);
                            break;
                        }
                        break;
                    case 1:
                        hq0 hq0Var3 = (hq0) ieVar.b;
                        hq0Var3.G0(true);
                        long j2 = hq0Var3.V;
                        uleVar = ((e) hq0Var3).resourceProvider;
                        bp0.z0(hq0Var3, uleVar, j2, null);
                        bp0.n1.J0 = new n1(ieVar, (byte) 5);
                        break;
                    default:
                        hq0 hq0Var4 = (hq0) ieVar.b;
                        kb6 kb6Var2 = new kb6(31, hq0Var4.W, hq0Var4.getResourceProvider(), ieVar.getContext(), hq0Var4);
                        kb6Var2.m1(hq0Var4.X, true);
                        kb6Var2.o1(hq0Var4.V);
                        hq0Var4.showDialog(kb6Var2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        fq0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: eq0
            public final /* synthetic */ ie b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ule uleVar;
                byte b22 = b2;
                ie ieVar = this.b;
                switch (b22) {
                    case 0:
                        hq0 hq0Var2 = (hq0) ieVar.b;
                        long j = hq0Var2.V;
                        ki1 ki1Var = hq0Var2.Y;
                        ujd ujdVar = hq0Var2.X;
                        int i = kb6.Q2;
                        if (ki1Var != null && ujdVar != null && hq0Var2.getParentActivity() != null) {
                            kb6 kb6Var = new kb6(19, hq0Var2.getCurrentAccount(), hq0Var2.getResourceProvider(), hq0Var2.getParentActivity(), hq0Var2);
                            kb6Var.n1(ki1Var);
                            kb6Var.m1(ujdVar, true);
                            kb6Var.o1(j);
                            kb6Var.a2 = null;
                            hq0Var2.showDialog(kb6Var);
                            break;
                        }
                        break;
                    case 1:
                        hq0 hq0Var3 = (hq0) ieVar.b;
                        hq0Var3.G0(true);
                        long j2 = hq0Var3.V;
                        uleVar = ((e) hq0Var3).resourceProvider;
                        bp0.z0(hq0Var3, uleVar, j2, null);
                        bp0.n1.J0 = new n1(ieVar, (byte) 5);
                        break;
                    default:
                        hq0 hq0Var4 = (hq0) ieVar.b;
                        kb6 kb6Var2 = new kb6(31, hq0Var4.W, hq0Var4.getResourceProvider(), ieVar.getContext(), hq0Var4);
                        kb6Var2.m1(hq0Var4.X, true);
                        kb6Var2.o1(hq0Var4.V);
                        hq0Var4.showDialog(kb6Var2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        fq0Var3.setOnClickListener(new View.OnClickListener(this) { // from class: eq0
            public final /* synthetic */ ie b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ule uleVar;
                byte b22 = b3;
                ie ieVar = this.b;
                switch (b22) {
                    case 0:
                        hq0 hq0Var2 = (hq0) ieVar.b;
                        long j = hq0Var2.V;
                        ki1 ki1Var = hq0Var2.Y;
                        ujd ujdVar = hq0Var2.X;
                        int i = kb6.Q2;
                        if (ki1Var != null && ujdVar != null && hq0Var2.getParentActivity() != null) {
                            kb6 kb6Var = new kb6(19, hq0Var2.getCurrentAccount(), hq0Var2.getResourceProvider(), hq0Var2.getParentActivity(), hq0Var2);
                            kb6Var.n1(ki1Var);
                            kb6Var.m1(ujdVar, true);
                            kb6Var.o1(j);
                            kb6Var.a2 = null;
                            hq0Var2.showDialog(kb6Var);
                            break;
                        }
                        break;
                    case 1:
                        hq0 hq0Var3 = (hq0) ieVar.b;
                        hq0Var3.G0(true);
                        long j2 = hq0Var3.V;
                        uleVar = ((e) hq0Var3).resourceProvider;
                        bp0.z0(hq0Var3, uleVar, j2, null);
                        bp0.n1.J0 = new n1(ieVar, (byte) 5);
                        break;
                    default:
                        hq0 hq0Var4 = (hq0) ieVar.b;
                        kb6 kb6Var2 = new kb6(31, hq0Var4.W, hq0Var4.getResourceProvider(), ieVar.getContext(), hq0Var4);
                        kb6Var2.m1(hq0Var4.X, true);
                        kb6Var2.o1(hq0Var4.V);
                        hq0Var4.showDialog(kb6Var2);
                        break;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(fq0Var, euh.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (mk7.w1(hq0Var.W).r4.g2.f && qe2.N(hq0Var.m0)) {
            linearLayout.addView(fq0Var2, euh.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(fq0Var3, euh.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, euh.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ie(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}

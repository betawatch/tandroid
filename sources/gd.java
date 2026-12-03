// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gd extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(sh4 sh4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = sh4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ol.M(22.0f);
        int i = wtb.Fi;
        byte b = 0;
        ShapeDrawable b0 = wtb.b0(M, wtb.w0(null, i, false));
        qub M2 = uub.M(i);
        imageView.setBackground(b0);
        uub.j(imageView, b0, M2, null, null);
        addView(imageView, sye.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        kva kvaVar = new kva(context);
        kvaVar.setTypeface(ol.o());
        kvaVar.setTextSize(1, 20.0f);
        int i2 = wtb.j5;
        uub.X(kvaVar, i2, null);
        kvaVar.setGravity(1);
        kvaVar.setText(sh4Var.U0(kvaVar));
        eg7 eg7Var = sh4Var.P1;
        if (eg7Var != null && eg7Var.n) {
            b = 26;
        }
        kvaVar.s = b;
        addView(kvaVar, sye.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(sh4Var.Q1.isEmpty() ? of6.M0(2131750596, null) : of6.M0(2131750597, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        uub.X(textView, i2, null);
        addView(textView, sye.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        uub.s(imageView2, wtb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new kj3(this, (byte) 12));
        addView(imageView2, sye.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final we2 a() {
        return ((we2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((ob2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(im0 im0Var, lm0 lm0Var) {
        k02 k02Var = (k02) this.b;
        k02Var.c(im0Var, lm0Var);
        k02Var.setIgnoreFastWay(true);
        k02Var.setFadeHeightTop(ol.M(48.0f));
        k02Var.setFadeHeightBottom(ol.M(48.0f));
    }

    public final void c() {
        we2[] we2VarArr = (we2[]) this.b;
        we2 we2Var = we2VarArr[0];
        we2 we2Var2 = we2VarArr[1];
        we2VarArr[0] = we2Var2;
        we2VarArr[1] = we2Var;
        we2Var2.n = true;
        we2Var2.setVisibility(0);
        we2VarArr[0].setScaleX(0.8f);
        we2VarArr[0].setScaleY(0.8f);
        we2VarArr[0].setAlpha(0.0f);
        we2VarArr[0].setTranslationY(ol.M(20.0f));
        ViewPropertyAnimator translationY = we2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        j63 j63Var = j63.h;
        np8.t(translationY, j63Var, 320L);
        we2 we2Var3 = we2VarArr[1];
        we2Var3.n = false;
        we2Var3.setVisibility(0);
        we2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-ol.M(20.0f)).setInterpolator(j63Var).setDuration(320L).withEndAction(new be2(we2Var3, (byte) 1)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - ol.M(8.0f);
                m71 m71Var = (m71) this.b;
                tn tnVar = m71Var.c;
                int c = measuredWidth - ((int) tnVar.c());
                tn tnVar2 = m71Var.b;
                int c2 = (c + ((int) tnVar2.c())) / 2;
                if (!of6.a0) {
                    tnVar2.setBounds(0, 0, c2, getHeight());
                    tnVar2.draw(canvas);
                    tnVar.setBounds(ol.M(8.0f) + c2, 0, getWidth(), getHeight());
                    tnVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 25:
                lg5 lg5Var = (lg5) this.b;
                us3 us3Var = lg5Var.q0;
                a35 a35Var = lg5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && us3Var != null) {
                    lg5Var.g0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (a35Var != null && !a35Var.r && a35Var.k(measuredWidth2, measuredHeight)) {
                        us3Var.b(a35Var.i(measuredWidth2, measuredHeight), -3);
                        a35Var.j();
                    }
                }
                super.dispatchDraw(canvas);
                ol.P(canvas, this, lg5Var.getThemedColor(wtb.d6), lg5Var.n0, 1.0f);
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
            case 8:
                fk1 fk1Var = (fk1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    fk1Var.x.X0.G0();
                    for (View view : fk1Var.b.getViewPages()) {
                        if (view instanceof dk1) {
                            ((dk1) view).a.G0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 9:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                c62 c62Var = (c62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= c62Var.N0 && motionEvent.getY() <= c62Var.O0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                c62 c62Var = (c62) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - c62Var.P0);
                boolean drawChild = c62Var.O ? false : super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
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
                lx3 lx3Var = (lx3) this.b;
                y4d y4dVar = lx3Var.i1;
                hx3 hx3Var = lx3Var.h1;
                super.onDetachedFromWindow();
                try {
                    if ((!lx3Var.C0() || hx3Var.getVisibility() != 0) && hx3Var.getParent() != null) {
                        removeView(hx3Var);
                        hx3Var.stopLoading();
                        hx3Var.loadUrl("about:blank");
                        hx3Var.destroy();
                    }
                    if (!y4dVar.f() && !lx3Var.C0()) {
                        if (lx3.N1 == lx3Var) {
                            lx3.N1 = null;
                        }
                        y4dVar.b();
                        break;
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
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
                gf1 gf1Var = (gf1) this.b;
                if (gf1Var == null) {
                    gf1Var = new gf1();
                    this.b = gf1Var;
                    gf1Var.k = false;
                    gf1Var.m = 2.0f;
                }
                gf1Var.f = getMeasuredWidth();
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((gf1) this.b).a(ol.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((pl0) this.b).e.a(canvas);
                break;
            case 10:
                c62 c62Var = (c62) this.b;
                Paint paint = c62Var.r0;
                paint.setColor(wtb.v0(wtb.h5, c62Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - c62Var.P0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                ha2 ha2Var = (ha2) this.b;
                if (ha2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - ha2Var.y, getWidth(), getHeight(), ha2Var.E);
                    break;
                }
                break;
            case 29:
                super.onDraw(canvas);
                jh8 jh8Var = (jh8) this.b;
                Paint paint2 = jh8Var.v1;
                k08 k08Var = jh8Var.o1;
                paint2.setAlpha((int) ((1.0f - jh8Var.x1) * k08Var.getAlpha() * 102.0f));
                RectF rectF2 = ol.P;
                k08Var.b(rectF2);
                float translationY = k08Var.getTranslationY() + jh8Var.W0.getTranslationY() + k08Var.getTop() + r3.getTop();
                float f = rectF2.left;
                v08 v08Var = jh8Var.p1;
                rectF2.set(ol.S1(f, v08Var.getLeft(), jh8Var.x1), ol.S1(rectF2.top + translationY, v08Var.getTop() - v08Var.getTranslationY(), jh8Var.x1), ol.S1(rectF2.right, v08Var.getRight(), jh8Var.x1), ol.S1(translationY + rectF2.bottom, v08Var.getBottom() - v08Var.getTranslationY(), jh8Var.x1));
                float M = ol.M(ol.V1(jh8Var.x1, 32, 16));
                Paint paint3 = jh8Var.w1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * jh8Var.x1));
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
                c62 c62Var = (c62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= c62Var.N0 && motionEvent.getY() <= c62Var.O0)) {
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
        switch (this.a) {
            case 0:
                int childCount = getChildCount();
                int i9 = i3 - i;
                if (((pd) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i9 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - ol.M(8.0f)) / 2);
                    int i10 = paddingRight - max;
                    if (!of6.a0) {
                        paddingLeft = i10;
                        i10 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = ol.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i10, paddingTop, i10 + max, ol.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, ol.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i10, M2, i10 + max, ol.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, ol.M(40.0f) + M2);
                        break;
                    }
                } else {
                    View view = null;
                    int i11 = 0;
                    while (i11 < childCount) {
                        View childAt = getChildAt(i11);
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
                            if (of6.a0) {
                                childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                            }
                            c = c2;
                            view = childAt;
                        } else if (num.intValue() != -2) {
                            c = c2;
                            if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (of6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i9 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - ol.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i12 = left - measuredWidth;
                                    childAt.layout(i12, getPaddingTop(), childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft2 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + ol.M(8.0f);
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (of6.a0) {
                                    childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            }
                        } else if (of6.a0) {
                            int paddingLeft3 = getPaddingLeft();
                            if (view != null) {
                                paddingLeft3 = cn9.w(8.0f, view.getMeasuredWidth(), paddingLeft3);
                            }
                            c = c2;
                            childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                        } else {
                            c = c2;
                            int paddingRight2 = (i9 - getPaddingRight()) - childAt.getMeasuredWidth();
                            if (view != null) {
                                paddingRight2 = np8.B(8.0f, view.getMeasuredWidth(), paddingRight2);
                            }
                            childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                        }
                        i11++;
                        c2 = c;
                    }
                    break;
                }
                break;
            case 2:
                int paddingLeft4 = ((i3 - i) - getPaddingLeft()) - getPaddingRight();
                int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
                int min = Math.min(paddingLeft4, paddingTop2) - ol.M(24.0f);
                int min2 = Math.min(ol.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - ol.M(48.0f);
                ad0 ad0Var = (ad0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ad0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = yze.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - ol.M(48.0f), min2, min);
                sc0 sc0Var = ad0Var.c;
                sc0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int D = np8.D(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sc0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = ol.M(8.0f) + D;
                layoutParams2.topMargin = ol.M(4.0f) + cn9.w(8.0f, D, b);
                layoutParams2.leftMargin = ol.M(4.0f);
                layoutParams2.rightMargin = ol.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = ol.M(36.0f);
                int i13 = ((i3 - i) - M4) / 2;
                int i14 = ((i4 - i2) - M4) / 2;
                ((pl0) this.b).e.f(i13, i14, i13 + M4, M4 + i14);
                break;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
                TextView textView = chatAttachAlertPhotoLayout.C0;
                if (getMeasuredWidth() == ol.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i15 = measuredHeight / 2;
                    measuredHeight2 = ol.M(17.0f) + measuredHeight + i15;
                    i8 = i15 - ol.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - ol.M(13.0f);
                    int i16 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i16 + ol.M(17.0f);
                    M = i16 - ol.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - ol.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - ol.M(12.0f);
                if (getMeasuredWidth() == ol.M(126.0f)) {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), getMeasuredHeight(), (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + getMeasuredHeight());
                } else {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), measuredHeight4, (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + measuredHeight4);
                }
                shutterButton.layout(measuredWidth2 - (shutterButton.getMeasuredWidth() / 2), measuredHeight - (shutterButton.getMeasuredHeight() / 2), (shutterButton.getMeasuredWidth() / 2) + measuredWidth2, (shutterButton.getMeasuredHeight() / 2) + measuredHeight);
                imageView.layout(i7 - (imageView.getMeasuredWidth() / 2), measuredHeight2 - (imageView.getMeasuredHeight() / 2), (imageView.getMeasuredWidth() / 2) + i7, (imageView.getMeasuredHeight() / 2) + measuredHeight2);
                for (int i17 = 0; i17 < 2; i17++) {
                    ImageView imageView2 = imageViewArr[i17];
                    imageView2.layout(M - (imageView2.getMeasuredWidth() / 2), i8 - (imageViewArr[i17].getMeasuredHeight() / 2), (imageViewArr[i17].getMeasuredWidth() / 2) + M, (imageViewArr[i17].getMeasuredHeight() / 2) + i8);
                }
                break;
            case 12:
                super.onLayout(z, i, i2, i3, i4);
                ha2 ha2Var = (ha2) this.b;
                if (ha2Var.P && z) {
                    ha2Var.j0(ha2Var.R.e);
                    break;
                }
                break;
            case 20:
                gc4 gc4Var = (gc4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int j = gc4.j() + gc4Var.h0[intValue];
                        boolean z2 = childAt2 instanceof af0;
                        int[] iArr = gc4Var.i0;
                        if (z2) {
                            childAt2.layout(j, 0, iArr[intValue] + j, gc4Var.f0);
                        } else {
                            int M6 = (j + iArr[intValue]) - ol.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), gc4Var.f0 - ol.M(22.0f), M6, gc4Var.f0 - ol.M(6.0f));
                        }
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                le5 le5Var = (le5) this.b;
                gd gdVar = le5Var.b;
                int[] iArr2 = le5Var.I;
                gdVar.getLocationOnScreen(iArr2);
                le5Var.P = iArr2[0];
                le5Var.O = iArr2[1] - ol.M(25.0f);
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                lg5 lg5Var = (lg5) this.b;
                lg5Var.i0();
                lg5Var.j0();
                it4 it4Var = lg5Var.f;
                ta4 ta4Var = lg5Var.b;
                it4Var.setTranslationY(ta4Var.f);
                lg5Var.k0();
                lg5Var.e.setTranslationY(ol.M(48.0f) + ta4Var.f);
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                tp5 tp5Var = (tp5) this.b;
                TextView textView2 = tp5Var.b;
                if (textView2 != null) {
                    int measuredWidth4 = ((tp5Var.b.getMeasuredWidth() / 2) + textView2.getLeft()) - (tp5Var.c.getMeasuredWidth() / 2);
                    int top = (tp5Var.e.getTop() + ((tp5Var.b.getMeasuredHeight() - tp5Var.c.getMeasuredHeight()) / 2)) - ol.M(16.0f);
                    TextView textView3 = tp5Var.c;
                    textView3.layout(measuredWidth4, top, textView3.getMeasuredWidth() + measuredWidth4, tp5Var.c.getMeasuredHeight() + top);
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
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
                if (!((pd) this.b).L0) {
                    int i3 = 0;
                    while (r4 < childCount) {
                        View childAt = getChildAt(r4);
                        if ((childAt instanceof TextView) && childAt.getTag() != null) {
                            i3 = childAt.getMeasuredWidth() + i3;
                        }
                        r4++;
                    }
                    if (i3 > measuredWidth) {
                        View findViewWithTag = findViewWithTag(-2);
                        View findViewWithTag2 = findViewWithTag(-4);
                        View findViewWithTag3 = findViewWithTag(-3);
                        if (findViewWithTag != null && findViewWithTag3 != null) {
                            if (findViewWithTag.getMeasuredWidth() >= findViewWithTag3.getMeasuredWidth()) {
                                findViewWithTag.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredWidth() - (i3 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            } else {
                                findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i3 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            }
                        } else if (findViewWithTag2 != null && findViewWithTag3 != null) {
                            if (findViewWithTag2.getMeasuredWidth() >= findViewWithTag3.getMeasuredWidth()) {
                                findViewWithTag2.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredWidth() - (i3 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            } else {
                                findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i3 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            }
                        }
                    }
                } else {
                    int max = Math.max(0, (measuredWidth - ol.M(8.0f)) / 2);
                    while (r4 < childCount) {
                        View childAt2 = getChildAt(r4);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(40.0f), TLObject.FLAG_30));
                        }
                        r4++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= ol.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M((((lx3) this.b).z1 ? 22 : 0) + 84) + ((int) Math.min(r11.x1 / (r11.w1 / size), ol.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                r44 r44Var = ((r34) this.b).G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) r44Var.getParent()) != null ? (int) (r11.getMeasuredHeight() - r44Var.getY()) : ol.M(120.0f)) - r44Var.c1, TLObject.FLAG_30));
                break;
            case 19:
                r44 r44Var2 = ((m44) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (np8.D(8.0f, r44Var2.E0.getMeasuredHeight() - r44Var2.c1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                gc4 gc4Var = (gc4) this.b;
                int j = gc4.j() + (of6.a0 ? gc4.i() : ol.M(14.0f));
                int i4 = 0;
                while (true) {
                    int[] iArr = gc4Var.i0;
                    if (i4 >= iArr.length) {
                        while (r4 < getChildCount()) {
                            View childAt3 = getChildAt(r4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof af0;
                                int[] iArr2 = gc4Var.i0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gc4Var.f0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r4++;
                        }
                        setMeasuredDimension(j, gc4Var.f0);
                        break;
                    } else {
                        j += iArr[i4] + (i4 > 0 ? ol.M(4.0f) : 0);
                        i4++;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(171.0f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(156.0f), TLObject.FLAG_30));
                break;
            case 23:
                super.onMeasure(i, i2);
                ((a15) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 25:
                lg5 lg5Var = (lg5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (ol.P1() || size3 > size2) {
                    lg5Var.d0 = ol.M(144.0f);
                } else {
                    lg5Var.d0 = ol.M(56.0f);
                }
                aVar = ((e) lg5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lg5Var.s.getLayoutParams();
                aVar2 = ((e) lg5Var).actionBar;
                marginLayoutParams.topMargin = ol.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) lg5Var.e.getLayoutParams();
                aVar3 = ((e) lg5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) lg5Var.f.getLayoutParams();
                aVar4 = ((e) lg5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) lg5Var.h.getLayoutParams();
                aVar5 = ((e) lg5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                lg5Var.h.getLayoutParams().height = lg5Var.d0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) lg5Var.d.getLayoutParams();
                aVar6 = ((e) lg5Var).actionBar;
                marginLayoutParams5.height = ol.M(53.0f) + aVar6.getMeasuredHeight() + lg5Var.d0;
                lg5Var.l0();
                super.onMeasure(i, i2);
                break;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                ((cw5) this.b).x = (ol.P1() || View.MeasureSpec.getSize(i2) > size4) ? ol.M(144.0f) : ol.M(78.0f);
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
                oy2 oy2Var = (oy2) this.b;
                rl0.d(oy2Var.s, oy2Var.y);
                oy2Var.t.d();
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
                    jh8 jh8Var = (jh8) this.b;
                    if (jh8Var.y1) {
                        jh8Var.D0(false);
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
                bringChildToFront((k02) this.b);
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
                ky0 ky0Var = (ky0) this.b;
                FrameLayout frameLayout = ky0Var.E;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(ky0Var.c.getHeight() - ky0Var.b.getY())) + ky0Var.r0);
                }
                ky0Var.a0(f);
                break;
            case 6:
            default:
                super.setTranslationY(f);
                break;
            case 7:
                super.setTranslationY(f);
                ((xg1) this.b).Y.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 24:
                super.setVisibility(i);
                ((le5) this.b).d.setVisibility(i);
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
                m71 m71Var = (m71) this.b;
                return drawable == m71Var.c || drawable == m71Var.b || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gd(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(Context context) {
        super(context);
        this.a = (byte) 9;
        k02 k02Var = new k02(context);
        this.b = k02Var;
        addView(k02Var, sye.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(Context context, rtb rtbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new we2[2];
        int i = 0;
        while (true) {
            we2[] we2VarArr = (we2[]) this.b;
            if (i < we2VarArr.length) {
                we2VarArr[i] = new we2(context, rtbVar);
                addView(((we2[]) this.b)[i], sye.e(-1, -1, ds7.D1));
                i++;
            } else {
                we2VarArr[0].setVisibility(0);
                ((we2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(Context context, String str, w73 w73Var) {
        super(context);
        this.a = (byte) 26;
        int M = ol.M(12.0f);
        int i = wtb.j5;
        Drawable b0 = wtb.b0(M, wtb.p1(0.06f, wtb.v0(i, w73Var)));
        qub K = uub.K(0.06f, i);
        setBackground(b0);
        uub.j(this, b0, K, null, w73Var);
        LinearLayout j = cn9.j(context, 1);
        addView(j, sye.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        un unVar = new un(context, false, true, true);
        this.b = unVar;
        unVar.b(0.6f, 450L, j63.h);
        unVar.setTextSize(ol.M(17.0f));
        uub.U(unVar, i, w73Var);
        unVar.setScaleProperty(0.7f);
        unVar.setGravity(17);
        unVar.setTypeface(ol.o());
        unVar.setAllowCancel(true);
        j.addView(unVar, sye.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        uub.X(textView, i, w73Var);
        textView.setGravity(17);
        j.addView(textView, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(ha2 ha2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = ha2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(jh8 jh8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = jh8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gd(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}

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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hd extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(th4 th4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = th4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pl.M(22.0f);
        int i = wtb.Fi;
        byte b = 0;
        ShapeDrawable b0 = wtb.b0(M, wtb.w0(null, i, false));
        qub M2 = uub.M(i);
        imageView.setBackground(b0);
        uub.j(imageView, b0, M2, null, null);
        addView(imageView, sye.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        lva lvaVar = new lva(context);
        lvaVar.setTypeface(pl.o());
        lvaVar.setTextSize(1, 20.0f);
        int i2 = wtb.j5;
        uub.X(lvaVar, i2, null);
        lvaVar.setGravity(1);
        lvaVar.setText(th4Var.U0(lvaVar));
        gg7 gg7Var = th4Var.P1;
        if (gg7Var != null && gg7Var.n) {
            b = 26;
        }
        lvaVar.s = b;
        addView(lvaVar, sye.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(th4Var.Q1.isEmpty() ? qf6.M0(2131750596, null) : qf6.M0(2131750597, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        uub.X(textView, i2, null);
        addView(textView, sye.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        uub.s(imageView2, wtb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new lj3(this, (byte) 12));
        addView(imageView2, sye.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final xe2 a() {
        return ((xe2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((pb2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(jm0 jm0Var, mm0 mm0Var) {
        l02 l02Var = (l02) this.b;
        l02Var.c(jm0Var, mm0Var);
        l02Var.setIgnoreFastWay(true);
        l02Var.setFadeHeightTop(pl.M(48.0f));
        l02Var.setFadeHeightBottom(pl.M(48.0f));
    }

    public final void c() {
        xe2[] xe2VarArr = (xe2[]) this.b;
        xe2 xe2Var = xe2VarArr[0];
        xe2 xe2Var2 = xe2VarArr[1];
        xe2VarArr[0] = xe2Var2;
        xe2VarArr[1] = xe2Var;
        xe2Var2.n = true;
        xe2Var2.setVisibility(0);
        xe2VarArr[0].setScaleX(0.8f);
        xe2VarArr[0].setScaleY(0.8f);
        xe2VarArr[0].setAlpha(0.0f);
        xe2VarArr[0].setTranslationY(pl.M(20.0f));
        ViewPropertyAnimator translationY = xe2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        k63 k63Var = k63.h;
        op8.t(translationY, k63Var, 320L);
        xe2 xe2Var3 = xe2VarArr[1];
        xe2Var3.n = false;
        xe2Var3.setVisibility(0);
        xe2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-pl.M(20.0f)).setInterpolator(k63Var).setDuration(320L).withEndAction(new ce2(xe2Var3, (byte) 1)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - pl.M(8.0f);
                n71 n71Var = (n71) this.b;
                un unVar = n71Var.c;
                int c = measuredWidth - ((int) unVar.c());
                un unVar2 = n71Var.b;
                int c2 = (c + ((int) unVar2.c())) / 2;
                if (!qf6.a0) {
                    unVar2.setBounds(0, 0, c2, getHeight());
                    unVar2.draw(canvas);
                    unVar.setBounds(pl.M(8.0f) + c2, 0, getWidth(), getHeight());
                    unVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 25:
                ng5 ng5Var = (ng5) this.b;
                vs3 vs3Var = ng5Var.q0;
                c35 c35Var = ng5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && vs3Var != null) {
                    ng5Var.g0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (c35Var != null && !c35Var.r && c35Var.k(measuredWidth2, measuredHeight)) {
                        vs3Var.b(c35Var.i(measuredWidth2, measuredHeight), -3);
                        c35Var.j();
                    }
                }
                super.dispatchDraw(canvas);
                pl.P(canvas, this, ng5Var.getThemedColor(wtb.d6), ng5Var.n0, 1.0f);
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
                py2 py2Var = (py2) this.b;
                if (py2Var.n || py2Var.K) {
                    py2Var.c();
                    return true;
                }
                py2Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                gk1 gk1Var = (gk1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    gk1Var.x.X0.G0();
                    for (View view : gk1Var.b.getViewPages()) {
                        if (view instanceof ek1) {
                            ((ek1) view).a.G0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 9:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                d62 d62Var = (d62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= d62Var.N0 && motionEvent.getY() <= d62Var.O0)) {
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
                d62 d62Var = (d62) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - d62Var.P0);
                boolean drawChild = d62Var.O ? false : super.drawChild(canvas, view, j);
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
                mx3 mx3Var = (mx3) this.b;
                z4d z4dVar = mx3Var.i1;
                ix3 ix3Var = mx3Var.h1;
                super.onDetachedFromWindow();
                try {
                    if ((!mx3Var.C0() || ix3Var.getVisibility() != 0) && ix3Var.getParent() != null) {
                        removeView(ix3Var);
                        ix3Var.stopLoading();
                        ix3Var.loadUrl("about:blank");
                        ix3Var.destroy();
                    }
                    if (!z4dVar.f() && !mx3Var.C0()) {
                        if (mx3.N1 == mx3Var) {
                            mx3.N1 = null;
                        }
                        z4dVar.b();
                        break;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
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
                hf1 hf1Var = (hf1) this.b;
                if (hf1Var == null) {
                    hf1Var = new hf1();
                    this.b = hf1Var;
                    hf1Var.k = false;
                    hf1Var.m = 2.0f;
                }
                hf1Var.f = getMeasuredWidth();
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((hf1) this.b).a(pl.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((ql0) this.b).e.a(canvas);
                break;
            case 10:
                d62 d62Var = (d62) this.b;
                Paint paint = d62Var.r0;
                paint.setColor(wtb.v0(wtb.h5, d62Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - d62Var.P0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                ia2 ia2Var = (ia2) this.b;
                if (ia2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - ia2Var.y, getWidth(), getHeight(), ia2Var.E);
                    break;
                }
                break;
            case 29:
                super.onDraw(canvas);
                kh8 kh8Var = (kh8) this.b;
                Paint paint2 = kh8Var.v1;
                l08 l08Var = kh8Var.o1;
                paint2.setAlpha((int) ((1.0f - kh8Var.x1) * l08Var.getAlpha() * 102.0f));
                RectF rectF2 = pl.P;
                l08Var.b(rectF2);
                float translationY = l08Var.getTranslationY() + kh8Var.W0.getTranslationY() + l08Var.getTop() + r3.getTop();
                float f = rectF2.left;
                w08 w08Var = kh8Var.p1;
                rectF2.set(pl.T1(f, w08Var.getLeft(), kh8Var.x1), pl.T1(rectF2.top + translationY, w08Var.getTop() - w08Var.getTranslationY(), kh8Var.x1), pl.T1(rectF2.right, w08Var.getRight(), kh8Var.x1), pl.T1(translationY + rectF2.bottom, w08Var.getBottom() - w08Var.getTranslationY(), kh8Var.x1));
                float M = pl.M(pl.W1(kh8Var.x1, 32, 16));
                Paint paint3 = kh8Var.w1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * kh8Var.x1));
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
                d62 d62Var = (d62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= d62Var.N0 && motionEvent.getY() <= d62Var.O0)) {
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
                if (((qd) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i9 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - pl.M(8.0f)) / 2);
                    int i10 = paddingRight - max;
                    if (!qf6.a0) {
                        paddingLeft = i10;
                        i10 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = pl.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i10, paddingTop, i10 + max, pl.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, pl.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i10, M2, i10 + max, pl.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, pl.M(40.0f) + M2);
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
                            if (qf6.a0) {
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
                                if (qf6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i9 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - pl.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i12 = left - measuredWidth;
                                    childAt.layout(i12, getPaddingTop(), childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft2 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + pl.M(8.0f);
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (qf6.a0) {
                                    childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            }
                        } else if (qf6.a0) {
                            int paddingLeft3 = getPaddingLeft();
                            if (view != null) {
                                paddingLeft3 = ep9.v(8.0f, view.getMeasuredWidth(), paddingLeft3);
                            }
                            c = c2;
                            childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                        } else {
                            c = c2;
                            int paddingRight2 = (i9 - getPaddingRight()) - childAt.getMeasuredWidth();
                            if (view != null) {
                                paddingRight2 = op8.B(8.0f, view.getMeasuredWidth(), paddingRight2);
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
                int min = Math.min(paddingLeft4, paddingTop2) - pl.M(24.0f);
                int min2 = Math.min(pl.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - pl.M(48.0f);
                bd0 bd0Var = (bd0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = bd0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = yze.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - pl.M(48.0f), min2, min);
                tc0 tc0Var = bd0Var.c;
                tc0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int D = op8.D(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tc0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = pl.M(8.0f) + D;
                layoutParams2.topMargin = pl.M(4.0f) + ep9.v(8.0f, D, b);
                layoutParams2.leftMargin = pl.M(4.0f);
                layoutParams2.rightMargin = pl.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = pl.M(36.0f);
                int i13 = ((i3 - i) - M4) / 2;
                int i14 = ((i4 - i2) - M4) / 2;
                ((ql0) this.b).e.f(i13, i14, i13 + M4, M4 + i14);
                break;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
                TextView textView = chatAttachAlertPhotoLayout.C0;
                if (getMeasuredWidth() == pl.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i15 = measuredHeight / 2;
                    measuredHeight2 = pl.M(17.0f) + measuredHeight + i15;
                    i8 = i15 - pl.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - pl.M(13.0f);
                    int i16 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i16 + pl.M(17.0f);
                    M = i16 - pl.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - pl.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - pl.M(12.0f);
                if (getMeasuredWidth() == pl.M(126.0f)) {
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
                ia2 ia2Var = (ia2) this.b;
                if (ia2Var.P && z) {
                    ia2Var.j0(ia2Var.R.e);
                    break;
                }
                break;
            case 20:
                hc4 hc4Var = (hc4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int j = hc4.j() + hc4Var.h0[intValue];
                        boolean z2 = childAt2 instanceof bf0;
                        int[] iArr = hc4Var.i0;
                        if (z2) {
                            childAt2.layout(j, 0, iArr[intValue] + j, hc4Var.f0);
                        } else {
                            int M6 = (j + iArr[intValue]) - pl.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), hc4Var.f0 - pl.M(22.0f), M6, hc4Var.f0 - pl.M(6.0f));
                        }
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ne5 ne5Var = (ne5) this.b;
                hd hdVar = ne5Var.b;
                int[] iArr2 = ne5Var.I;
                hdVar.getLocationOnScreen(iArr2);
                ne5Var.P = iArr2[0];
                ne5Var.O = iArr2[1] - pl.M(25.0f);
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                ng5 ng5Var = (ng5) this.b;
                ng5Var.i0();
                ng5Var.j0();
                kt4 kt4Var = ng5Var.f;
                ua4 ua4Var = ng5Var.b;
                kt4Var.setTranslationY(ua4Var.f);
                ng5Var.k0();
                ng5Var.e.setTranslationY(pl.M(48.0f) + ua4Var.f);
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                vp5 vp5Var = (vp5) this.b;
                TextView textView2 = vp5Var.b;
                if (textView2 != null) {
                    int measuredWidth4 = ((vp5Var.b.getMeasuredWidth() / 2) + textView2.getLeft()) - (vp5Var.c.getMeasuredWidth() / 2);
                    int top = (vp5Var.e.getTop() + ((vp5Var.b.getMeasuredHeight() - vp5Var.c.getMeasuredHeight()) / 2)) - pl.M(16.0f);
                    TextView textView3 = vp5Var.c;
                    textView3.layout(measuredWidth4, top, textView3.getMeasuredWidth() + measuredWidth4, vp5Var.c.getMeasuredHeight() + top);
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
                if (!((qd) this.b).L0) {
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
                    int max = Math.max(0, (measuredWidth - pl.M(8.0f)) / 2);
                    while (r4 < childCount) {
                        View childAt2 = getChildAt(r4);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(40.0f), TLObject.FLAG_30));
                        }
                        r4++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= pl.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M((((mx3) this.b).z1 ? 22 : 0) + 84) + ((int) Math.min(r11.x1 / (r11.w1 / size), pl.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                s44 s44Var = ((s34) this.b).G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) s44Var.getParent()) != null ? (int) (r11.getMeasuredHeight() - s44Var.getY()) : pl.M(120.0f)) - s44Var.c1, TLObject.FLAG_30));
                break;
            case 19:
                s44 s44Var2 = ((n44) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (op8.D(8.0f, s44Var2.E0.getMeasuredHeight() - s44Var2.c1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                hc4 hc4Var = (hc4) this.b;
                int j = hc4.j() + (qf6.a0 ? hc4.i() : pl.M(14.0f));
                int i4 = 0;
                while (true) {
                    int[] iArr = hc4Var.i0;
                    if (i4 >= iArr.length) {
                        while (r4 < getChildCount()) {
                            View childAt3 = getChildAt(r4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof bf0;
                                int[] iArr2 = hc4Var.i0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hc4Var.f0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r4++;
                        }
                        setMeasuredDimension(j, hc4Var.f0);
                        break;
                    } else {
                        j += iArr[i4] + (i4 > 0 ? pl.M(4.0f) : 0);
                        i4++;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(171.0f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(156.0f), TLObject.FLAG_30));
                break;
            case 23:
                super.onMeasure(i, i2);
                ((c15) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 25:
                ng5 ng5Var = (ng5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (pl.Q1() || size3 > size2) {
                    ng5Var.d0 = pl.M(144.0f);
                } else {
                    ng5Var.d0 = pl.M(56.0f);
                }
                aVar = ((e) ng5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ng5Var.s.getLayoutParams();
                aVar2 = ((e) ng5Var).actionBar;
                marginLayoutParams.topMargin = pl.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ng5Var.e.getLayoutParams();
                aVar3 = ((e) ng5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ng5Var.f.getLayoutParams();
                aVar4 = ((e) ng5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) ng5Var.h.getLayoutParams();
                aVar5 = ((e) ng5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                ng5Var.h.getLayoutParams().height = ng5Var.d0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) ng5Var.d.getLayoutParams();
                aVar6 = ((e) ng5Var).actionBar;
                marginLayoutParams5.height = pl.M(53.0f) + aVar6.getMeasuredHeight() + ng5Var.d0;
                ng5Var.l0();
                super.onMeasure(i, i2);
                break;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                ((ew5) this.b).x = (pl.Q1() || View.MeasureSpec.getSize(i2) > size4) ? pl.M(144.0f) : pl.M(78.0f);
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
                py2 py2Var = (py2) this.b;
                sl0.d(py2Var.s, py2Var.y);
                py2Var.t.d();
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
                    kh8 kh8Var = (kh8) this.b;
                    if (kh8Var.y1) {
                        kh8Var.D0(false);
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
                bringChildToFront((l02) this.b);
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
                ly0 ly0Var = (ly0) this.b;
                FrameLayout frameLayout = ly0Var.E;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(ly0Var.c.getHeight() - ly0Var.b.getY())) + ly0Var.r0);
                }
                ly0Var.a0(f);
                break;
            case 6:
            default:
                super.setTranslationY(f);
                break;
            case 7:
                super.setTranslationY(f);
                ((yg1) this.b).Y.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 24:
                super.setVisibility(i);
                ((ne5) this.b).d.setVisibility(i);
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
                n71 n71Var = (n71) this.b;
                return drawable == n71Var.c || drawable == n71Var.b || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(Context context) {
        super(context);
        this.a = (byte) 9;
        l02 l02Var = new l02(context);
        this.b = l02Var;
        addView(l02Var, sye.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(Context context, stb stbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new xe2[2];
        int i = 0;
        while (true) {
            xe2[] xe2VarArr = (xe2[]) this.b;
            if (i < xe2VarArr.length) {
                xe2VarArr[i] = new xe2(context, stbVar);
                addView(((xe2[]) this.b)[i], sye.e(-1, -1, es7.D1));
                i++;
            } else {
                xe2VarArr[0].setVisibility(0);
                ((xe2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(Context context, String str, x73 x73Var) {
        super(context);
        this.a = (byte) 26;
        int M = pl.M(12.0f);
        int i = wtb.j5;
        Drawable b0 = wtb.b0(M, wtb.p1(0.06f, wtb.v0(i, x73Var)));
        qub K = uub.K(0.06f, i);
        setBackground(b0);
        uub.j(this, b0, K, null, x73Var);
        LinearLayout i2 = ep9.i(context, 1);
        addView(i2, sye.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        vn vnVar = new vn(context, false, true, true);
        this.b = vnVar;
        vnVar.b(0.6f, 450L, k63.h);
        vnVar.setTextSize(pl.M(17.0f));
        uub.U(vnVar, i, x73Var);
        vnVar.setScaleProperty(0.7f);
        vnVar.setGravity(17);
        vnVar.setTypeface(pl.o());
        vnVar.setAllowCancel(true);
        i2.addView(vnVar, sye.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        uub.X(textView, i, x73Var);
        textView.setGravity(17);
        i2.addView(textView, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(ia2 ia2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = ia2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(kh8 kh8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = kh8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}

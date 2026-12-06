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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ld extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(ii4 ii4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = ii4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ul.M(22.0f);
        int i = svb.Di;
        byte b = 0;
        ShapeDrawable b0 = svb.b0(M, svb.x0(null, i, false));
        mwb M2 = qwb.M(i);
        imageView.setBackground(b0);
        qwb.j(imageView, b0, M2, null, null);
        addView(imageView, n0f.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        hxa hxaVar = new hxa(context);
        hxaVar.setTypeface(ul.o());
        hxaVar.setTextSize(1, 20.0f);
        int i2 = svb.j5;
        qwb.X(hxaVar, i2, null);
        hxaVar.setGravity(1);
        hxaVar.setText(ii4Var.U0(hxaVar));
        wg7 wg7Var = ii4Var.P1;
        if (wg7Var != null && wg7Var.n) {
            b = 26;
        }
        hxaVar.s = b;
        addView(hxaVar, n0f.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(ii4Var.Q1.isEmpty() ? fg6.M0(2131750597, null) : fg6.M0(2131750598, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        qwb.X(textView, i2, null);
        addView(textView, n0f.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        qwb.s(imageView2, svb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new qj3(this, (byte) 12));
        addView(imageView2, n0f.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final bf2 a() {
        return ((bf2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((tb2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(nm0 nm0Var, rm0 rm0Var) {
        p02 p02Var = (p02) this.b;
        p02Var.c(nm0Var, rm0Var);
        p02Var.setIgnoreFastWay(true);
        p02Var.setFadeHeightTop(ul.M(48.0f));
        p02Var.setFadeHeightBottom(ul.M(48.0f));
    }

    public final void c() {
        bf2[] bf2VarArr = (bf2[]) this.b;
        bf2 bf2Var = bf2VarArr[0];
        bf2 bf2Var2 = bf2VarArr[1];
        bf2VarArr[0] = bf2Var2;
        bf2VarArr[1] = bf2Var;
        bf2Var2.n = true;
        bf2Var2.setVisibility(0);
        bf2VarArr[0].setScaleX(0.8f);
        bf2VarArr[0].setScaleY(0.8f);
        bf2VarArr[0].setAlpha(0.0f);
        bf2VarArr[0].setTranslationY(ul.M(20.0f));
        ViewPropertyAnimator translationY = bf2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        n63 n63Var = n63.h;
        er8.t(translationY, n63Var, 320L);
        bf2 bf2Var3 = bf2VarArr[1];
        bf2Var3.n = false;
        bf2Var3.setVisibility(0);
        bf2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-ul.M(20.0f)).setInterpolator(n63Var).setDuration(320L).withEndAction(new ge2(bf2Var3, (byte) 1)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - ul.M(8.0f);
                s71 s71Var = (s71) this.b;
                zn znVar = s71Var.c;
                int c = measuredWidth - ((int) znVar.c());
                zn znVar2 = s71Var.b;
                int c2 = (c + ((int) znVar2.c())) / 2;
                if (!fg6.a0) {
                    znVar2.setBounds(0, 0, c2, getHeight());
                    znVar2.draw(canvas);
                    znVar.setBounds(ul.M(8.0f) + c2, 0, getWidth(), getHeight());
                    znVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 25:
                ah5 ah5Var = (ah5) this.b;
                at3 at3Var = ah5Var.q0;
                q35 q35Var = ah5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && at3Var != null) {
                    ah5Var.g0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (q35Var != null && !q35Var.r && q35Var.j(measuredWidth2, measuredHeight)) {
                        at3Var.b(q35Var.h(measuredWidth2, measuredHeight), -3);
                        q35Var.i();
                    }
                }
                super.dispatchDraw(canvas);
                ul.P(canvas, this, ah5Var.getThemedColor(svb.d6), ah5Var.n0, 1.0f);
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
                ty2 ty2Var = (ty2) this.b;
                if (ty2Var.n || ty2Var.K) {
                    ty2Var.c();
                    return true;
                }
                ty2Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                lk1 lk1Var = (lk1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    lk1Var.x.X0.G0();
                    for (View view : lk1Var.b.getViewPages()) {
                        if (view instanceof jk1) {
                            ((jk1) view).a.G0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 9:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                h62 h62Var = (h62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= h62Var.N0 && motionEvent.getY() <= h62Var.O0)) {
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
                h62 h62Var = (h62) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - h62Var.P0);
                boolean drawChild = h62Var.O ? false : super.drawChild(canvas, view, j);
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
                rx3 rx3Var = (rx3) this.b;
                v6d v6dVar = rx3Var.i1;
                nx3 nx3Var = rx3Var.h1;
                super.onDetachedFromWindow();
                try {
                    if ((!rx3Var.C0() || nx3Var.getVisibility() != 0) && nx3Var.getParent() != null) {
                        removeView(nx3Var);
                        nx3Var.stopLoading();
                        nx3Var.loadUrl("about:blank");
                        nx3Var.destroy();
                    }
                    if (!v6dVar.f() && !rx3Var.C0()) {
                        if (rx3.N1 == rx3Var) {
                            rx3.N1 = null;
                        }
                        v6dVar.b();
                        break;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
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
                mf1 mf1Var = (mf1) this.b;
                if (mf1Var == null) {
                    mf1Var = new mf1();
                    this.b = mf1Var;
                    mf1Var.k = false;
                    mf1Var.m = 2.0f;
                }
                mf1Var.f = getMeasuredWidth();
                RectF rectF = ul.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((mf1) this.b).a(ul.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((wl0) this.b).e.a(canvas);
                break;
            case 10:
                h62 h62Var = (h62) this.b;
                Paint paint = h62Var.r0;
                paint.setColor(svb.w0(svb.h5, h62Var.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - h62Var.P0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                ma2 ma2Var = (ma2) this.b;
                if (ma2Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - ma2Var.y, getWidth(), getHeight(), ma2Var.E);
                    break;
                }
                break;
            case 29:
                super.onDraw(canvas);
                zi8 zi8Var = (zi8) this.b;
                Paint paint2 = zi8Var.b1;
                z18 z18Var = zi8Var.U0;
                paint2.setAlpha((int) ((1.0f - zi8Var.d1) * z18Var.getAlpha() * 102.0f));
                RectF rectF2 = ul.P;
                z18Var.b(rectF2);
                float translationY = z18Var.getTranslationY() + zi8Var.C0.getTranslationY() + z18Var.getTop() + r3.getTop();
                float f = rectF2.left;
                k28 k28Var = zi8Var.V0;
                rectF2.set(ul.T1(f, k28Var.getLeft(), zi8Var.d1), ul.T1(rectF2.top + translationY, k28Var.getTop() - k28Var.getTranslationY(), zi8Var.d1), ul.T1(rectF2.right, k28Var.getRight(), zi8Var.d1), ul.T1(translationY + rectF2.bottom, k28Var.getBottom() - k28Var.getTranslationY(), zi8Var.d1));
                float M = ul.M(ul.W1(zi8Var.d1, 32, 16));
                Paint paint3 = zi8Var.c1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * zi8Var.d1));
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
                h62 h62Var = (h62) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= h62Var.N0 && motionEvent.getY() <= h62Var.O0)) {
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
                if (((wd) this.b).I0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i9 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - ul.M(8.0f)) / 2);
                    int i10 = paddingRight - max;
                    if (!fg6.a0) {
                        paddingLeft = i10;
                        i10 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = ul.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i10, paddingTop, i10 + max, ul.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, ul.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i10, M2, i10 + max, ul.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, ul.M(40.0f) + M2);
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
                            if (fg6.a0) {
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
                                if (fg6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i9 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - ul.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i12 = left - measuredWidth;
                                    childAt.layout(i12, getPaddingTop(), childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft2 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + ul.M(8.0f);
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (fg6.a0) {
                                    childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            }
                        } else if (fg6.a0) {
                            int paddingLeft3 = getPaddingLeft();
                            if (view != null) {
                                paddingLeft3 = to9.w(8.0f, view.getMeasuredWidth(), paddingLeft3);
                            }
                            c = c2;
                            childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                        } else {
                            c = c2;
                            int paddingRight2 = (i9 - getPaddingRight()) - childAt.getMeasuredWidth();
                            if (view != null) {
                                paddingRight2 = er8.D(8.0f, view.getMeasuredWidth(), paddingRight2);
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
                int min = Math.min(paddingLeft4, paddingTop2) - ul.M(24.0f);
                int min2 = Math.min(ul.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - ul.M(48.0f);
                gd0 gd0Var = (gd0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = gd0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = t1f.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - ul.M(48.0f), min2, min);
                yc0 yc0Var = gd0Var.c;
                yc0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int E = er8.E(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yc0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = ul.M(8.0f) + E;
                layoutParams2.topMargin = ul.M(4.0f) + to9.w(8.0f, E, b);
                layoutParams2.leftMargin = ul.M(4.0f);
                layoutParams2.rightMargin = ul.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = ul.M(36.0f);
                int i13 = ((i3 - i) - M4) / 2;
                int i14 = ((i4 - i2) - M4) / 2;
                ((wl0) this.b).e.f(i13, i14, i13 + M4, M4 + i14);
                break;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
                TextView textView = chatAttachAlertPhotoLayout.C0;
                if (getMeasuredWidth() == ul.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i15 = measuredHeight / 2;
                    measuredHeight2 = ul.M(17.0f) + measuredHeight + i15;
                    i8 = i15 - ul.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - ul.M(13.0f);
                    int i16 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i16 + ul.M(17.0f);
                    M = i16 - ul.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - ul.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - ul.M(12.0f);
                if (getMeasuredWidth() == ul.M(126.0f)) {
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
                ma2 ma2Var = (ma2) this.b;
                if (ma2Var.P && z) {
                    ma2Var.j0(ma2Var.R.e);
                    break;
                }
                break;
            case 20:
                mc4 mc4Var = (mc4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = mc4.n() + mc4Var.G0[intValue];
                        boolean z2 = childAt2 instanceof gf0;
                        int[] iArr = mc4Var.H0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, mc4Var.E0);
                        } else {
                            int M6 = (n + iArr[intValue]) - ul.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), mc4Var.E0 - ul.M(22.0f), M6, mc4Var.E0 - ul.M(6.0f));
                        }
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                af5 af5Var = (af5) this.b;
                ld ldVar = af5Var.b;
                int[] iArr2 = af5Var.I;
                ldVar.getLocationOnScreen(iArr2);
                af5Var.P = iArr2[0];
                af5Var.O = iArr2[1] - ul.M(25.0f);
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                ah5 ah5Var = (ah5) this.b;
                ah5Var.i0();
                ah5Var.j0();
                wt4 wt4Var = ah5Var.f;
                xa4 xa4Var = ah5Var.b;
                wt4Var.setTranslationY(xa4Var.f);
                ah5Var.k0();
                ah5Var.e.setTranslationY(ul.M(48.0f) + xa4Var.f);
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                jq5 jq5Var = (jq5) this.b;
                TextView textView2 = jq5Var.b;
                if (textView2 != null) {
                    int measuredWidth4 = ((jq5Var.b.getMeasuredWidth() / 2) + textView2.getLeft()) - (jq5Var.c.getMeasuredWidth() / 2);
                    int top = (jq5Var.e.getTop() + ((jq5Var.b.getMeasuredHeight() - jq5Var.c.getMeasuredHeight()) / 2)) - ul.M(16.0f);
                    TextView textView3 = jq5Var.c;
                    textView3.layout(measuredWidth4, top, textView3.getMeasuredWidth() + measuredWidth4, jq5Var.c.getMeasuredHeight() + top);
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
                if (!((wd) this.b).I0) {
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
                    int max = Math.max(0, (measuredWidth - ul.M(8.0f)) / 2);
                    while (r4 < childCount) {
                        View childAt2 = getChildAt(r4);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(40.0f), TLObject.FLAG_30));
                        }
                        r4++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= ul.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M((((rx3) this.b).z1 ? 22 : 0) + 84) + ((int) Math.min(r11.x1 / (r11.w1 / size), ul.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                w44 w44Var = ((w34) this.b).G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) w44Var.getParent()) != null ? (int) (r11.getMeasuredHeight() - w44Var.getY()) : ul.M(120.0f)) - w44Var.c1, TLObject.FLAG_30));
                break;
            case 19:
                w44 w44Var2 = ((r44) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (er8.E(8.0f, w44Var2.E0.getMeasuredHeight() - w44Var2.c1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                mc4 mc4Var = (mc4) this.b;
                int n = mc4.n() + (fg6.a0 ? mc4.l() : ul.M(14.0f));
                int i4 = 0;
                while (true) {
                    int[] iArr = mc4Var.H0;
                    if (i4 >= iArr.length) {
                        while (r4 < getChildCount()) {
                            View childAt3 = getChildAt(r4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof gf0;
                                int[] iArr2 = mc4Var.H0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(mc4Var.E0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r4++;
                        }
                        setMeasuredDimension(n, mc4Var.E0);
                        break;
                    } else {
                        n += iArr[i4] + (i4 > 0 ? ul.M(4.0f) : 0);
                        i4++;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(171.0f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(156.0f), TLObject.FLAG_30));
                break;
            case 23:
                super.onMeasure(i, i2);
                ((q15) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 25:
                ah5 ah5Var = (ah5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (ul.Q1() || size3 > size2) {
                    ah5Var.d0 = ul.M(144.0f);
                } else {
                    ah5Var.d0 = ul.M(56.0f);
                }
                aVar = ((e) ah5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ah5Var.s.getLayoutParams();
                aVar2 = ((e) ah5Var).actionBar;
                marginLayoutParams.topMargin = ul.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ah5Var.e.getLayoutParams();
                aVar3 = ((e) ah5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ah5Var.f.getLayoutParams();
                aVar4 = ((e) ah5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) ah5Var.h.getLayoutParams();
                aVar5 = ((e) ah5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                ah5Var.h.getLayoutParams().height = ah5Var.d0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) ah5Var.d.getLayoutParams();
                aVar6 = ((e) ah5Var).actionBar;
                marginLayoutParams5.height = ul.M(53.0f) + aVar6.getMeasuredHeight() + ah5Var.d0;
                ah5Var.l0();
                super.onMeasure(i, i2);
                break;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                ((rw5) this.b).x = (ul.Q1() || View.MeasureSpec.getSize(i2) > size4) ? ul.M(144.0f) : ul.M(78.0f);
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
                ty2 ty2Var = (ty2) this.b;
                yl0.d(ty2Var.s, ty2Var.y);
                ty2Var.t.d();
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
                    zi8 zi8Var = (zi8) this.b;
                    if (zi8Var.e1) {
                        zi8Var.v0(false);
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
                bringChildToFront((p02) this.b);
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
                qy0 qy0Var = (qy0) this.b;
                FrameLayout frameLayout = qy0Var.E;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(qy0Var.c.getHeight() - qy0Var.b.getY())) + qy0Var.r0);
                }
                qy0Var.a0(f);
                break;
            case 6:
            default:
                super.setTranslationY(f);
                break;
            case 7:
                super.setTranslationY(f);
                ((dh1) this.b).Y.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 24:
                super.setVisibility(i);
                ((af5) this.b).d.setVisibility(i);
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
                s71 s71Var = (s71) this.b;
                return drawable == s71Var.c || drawable == s71Var.b || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ld(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(Context context) {
        super(context);
        this.a = (byte) 9;
        p02 p02Var = new p02(context);
        this.b = p02Var;
        addView(p02Var, n0f.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(Context context, nvb nvbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new bf2[2];
        int i = 0;
        while (true) {
            bf2[] bf2VarArr = (bf2[]) this.b;
            if (i < bf2VarArr.length) {
                bf2VarArr[i] = new bf2(context, nvbVar);
                addView(((bf2[]) this.b)[i], n0f.e(-1, -1, yt7.D1));
                i++;
            } else {
                bf2VarArr[0].setVisibility(0);
                ((bf2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(Context context, String str, b83 b83Var) {
        super(context);
        this.a = (byte) 26;
        int M = ul.M(12.0f);
        int i = svb.j5;
        Drawable b0 = svb.b0(M, svb.r1(0.06f, svb.w0(i, b83Var)));
        mwb K = qwb.K(0.06f, i);
        setBackground(b0);
        qwb.j(this, b0, K, null, b83Var);
        LinearLayout j = to9.j(context, 1);
        addView(j, n0f.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        ao aoVar = new ao(context, false, true, true);
        this.b = aoVar;
        aoVar.b(0.6f, 450L, n63.h);
        aoVar.setTextSize(ul.M(17.0f));
        qwb.U(aoVar, i, b83Var);
        aoVar.setScaleProperty(0.7f);
        aoVar.setGravity(17);
        aoVar.setTypeface(ul.o());
        aoVar.setAllowCancel(true);
        j.addView(aoVar, n0f.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        qwb.X(textView, i, b83Var);
        textView.setGravity(17);
        j.addView(textView, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(ma2 ma2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = ma2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(zi8 zi8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = zi8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ld(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}

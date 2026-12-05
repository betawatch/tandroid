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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hd extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(ei4 ei4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = ei4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pl.M(22.0f);
        int i = lvb.Fi;
        byte b = 0;
        ShapeDrawable b0 = lvb.b0(M, lvb.w0(null, i, false));
        fwb M2 = jwb.M(i);
        imageView.setBackground(b0);
        jwb.j(imageView, b0, M2, null, null);
        addView(imageView, j0f.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ywa ywaVar = new ywa(context);
        ywaVar.setTypeface(pl.o());
        ywaVar.setTextSize(1, 20.0f);
        int i2 = lvb.j5;
        jwb.X(ywaVar, i2, null);
        ywaVar.setGravity(1);
        ywaVar.setText(ei4Var.U0(ywaVar));
        qg7 qg7Var = ei4Var.P1;
        if (qg7Var != null && qg7Var.n) {
            b = 26;
        }
        ywaVar.s = b;
        addView(ywaVar, j0f.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(ei4Var.Q1.isEmpty() ? ag6.M0(2131750596, null) : ag6.M0(2131750597, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        jwb.X(textView, i2, null);
        addView(textView, j0f.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        jwb.s(imageView2, lvb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new kj3(this, (byte) 12));
        addView(imageView2, j0f.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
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

    public final void b(jm0 jm0Var, mm0 mm0Var) {
        k02 k02Var = (k02) this.b;
        k02Var.c(jm0Var, mm0Var);
        k02Var.setIgnoreFastWay(true);
        k02Var.setFadeHeightTop(pl.M(48.0f));
        k02Var.setFadeHeightBottom(pl.M(48.0f));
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
        we2VarArr[0].setTranslationY(pl.M(20.0f));
        ViewPropertyAnimator translationY = we2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        j63 j63Var = j63.h;
        xq8.t(translationY, j63Var, 320L);
        we2 we2Var3 = we2VarArr[1];
        we2Var3.n = false;
        we2Var3.setVisibility(0);
        we2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-pl.M(20.0f)).setInterpolator(j63Var).setDuration(320L).withEndAction(new be2(we2Var3, (byte) 1)).start();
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
                if (!ag6.a0) {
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
                ug5 ug5Var = (ug5) this.b;
                ws3 ws3Var = ug5Var.q0;
                k35 k35Var = ug5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && ws3Var != null) {
                    ug5Var.g0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (k35Var != null && !k35Var.r && k35Var.k(measuredWidth2, measuredHeight)) {
                        ws3Var.b(k35Var.i(measuredWidth2, measuredHeight), -3);
                        k35Var.j();
                    }
                }
                super.dispatchDraw(canvas);
                pl.P(canvas, this, ug5Var.getThemedColor(lvb.d6), ug5Var.n0, 1.0f);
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
                nx3 nx3Var = (nx3) this.b;
                o6d o6dVar = nx3Var.i1;
                jx3 jx3Var = nx3Var.h1;
                super.onDetachedFromWindow();
                try {
                    if ((!nx3Var.C0() || jx3Var.getVisibility() != 0) && jx3Var.getParent() != null) {
                        removeView(jx3Var);
                        jx3Var.stopLoading();
                        jx3Var.loadUrl("about:blank");
                        jx3Var.destroy();
                    }
                    if (!o6dVar.f() && !nx3Var.C0()) {
                        if (nx3.N1 == nx3Var) {
                            nx3.N1 = null;
                        }
                        o6dVar.b();
                        break;
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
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
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((gf1) this.b).a(pl.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((ql0) this.b).e.a(canvas);
                break;
            case 10:
                c62 c62Var = (c62) this.b;
                Paint paint = c62Var.r0;
                paint.setColor(lvb.v0(lvb.h5, c62Var.c));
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
                ri8 ri8Var = (ri8) this.b;
                Paint paint2 = ri8Var.v1;
                s18 s18Var = ri8Var.o1;
                paint2.setAlpha((int) ((1.0f - ri8Var.x1) * s18Var.getAlpha() * 102.0f));
                RectF rectF2 = pl.P;
                s18Var.b(rectF2);
                float translationY = s18Var.getTranslationY() + ri8Var.W0.getTranslationY() + s18Var.getTop() + r3.getTop();
                float f = rectF2.left;
                d28 d28Var = ri8Var.p1;
                rectF2.set(pl.T1(f, d28Var.getLeft(), ri8Var.x1), pl.T1(rectF2.top + translationY, d28Var.getTop() - d28Var.getTranslationY(), ri8Var.x1), pl.T1(rectF2.right, d28Var.getRight(), ri8Var.x1), pl.T1(translationY + rectF2.bottom, d28Var.getBottom() - d28Var.getTranslationY(), ri8Var.x1));
                float M = pl.M(pl.W1(ri8Var.x1, 32, 16));
                Paint paint3 = ri8Var.w1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * ri8Var.x1));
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
                if (((qd) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i9 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - pl.M(8.0f)) / 2);
                    int i10 = paddingRight - max;
                    if (!ag6.a0) {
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
                            if (ag6.a0) {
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
                                if (ag6.a0) {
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
                                if (ag6.a0) {
                                    childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            }
                        } else if (ag6.a0) {
                            int paddingLeft3 = getPaddingLeft();
                            if (view != null) {
                                paddingLeft3 = io9.v(8.0f, view.getMeasuredWidth(), paddingLeft3);
                            }
                            c = c2;
                            childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                        } else {
                            c = c2;
                            int paddingRight2 = (i9 - getPaddingRight()) - childAt.getMeasuredWidth();
                            if (view != null) {
                                paddingRight2 = xq8.B(8.0f, view.getMeasuredWidth(), paddingRight2);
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
                int b = p1f.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - pl.M(48.0f), min2, min);
                tc0 tc0Var = bd0Var.c;
                tc0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int D = xq8.D(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tc0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = pl.M(8.0f) + D;
                layoutParams2.topMargin = pl.M(4.0f) + io9.v(8.0f, D, b);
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
                ha2 ha2Var = (ha2) this.b;
                if (ha2Var.P && z) {
                    ha2Var.j0(ha2Var.R.e);
                    break;
                }
                break;
            case 20:
                ic4 ic4Var = (ic4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int n = ic4.n() + ic4Var.G0[intValue];
                        boolean z2 = childAt2 instanceof bf0;
                        int[] iArr = ic4Var.H0;
                        if (z2) {
                            childAt2.layout(n, 0, iArr[intValue] + n, ic4Var.E0);
                        } else {
                            int M6 = (n + iArr[intValue]) - pl.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), ic4Var.E0 - pl.M(22.0f), M6, ic4Var.E0 - pl.M(6.0f));
                        }
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ue5 ue5Var = (ue5) this.b;
                hd hdVar = ue5Var.b;
                int[] iArr2 = ue5Var.I;
                hdVar.getLocationOnScreen(iArr2);
                ue5Var.P = iArr2[0];
                ue5Var.O = iArr2[1] - pl.M(25.0f);
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                ug5 ug5Var = (ug5) this.b;
                ug5Var.i0();
                ug5Var.j0();
                st4 st4Var = ug5Var.f;
                ta4 ta4Var = ug5Var.b;
                st4Var.setTranslationY(ta4Var.f);
                ug5Var.k0();
                ug5Var.e.setTranslationY(pl.M(48.0f) + ta4Var.f);
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                cq5 cq5Var = (cq5) this.b;
                TextView textView2 = cq5Var.b;
                if (textView2 != null) {
                    int measuredWidth4 = ((cq5Var.b.getMeasuredWidth() / 2) + textView2.getLeft()) - (cq5Var.c.getMeasuredWidth() / 2);
                    int top = (cq5Var.e.getTop() + ((cq5Var.b.getMeasuredHeight() - cq5Var.c.getMeasuredHeight()) / 2)) - pl.M(16.0f);
                    TextView textView3 = cq5Var.c;
                    textView3.layout(measuredWidth4, top, textView3.getMeasuredWidth() + measuredWidth4, cq5Var.c.getMeasuredHeight() + top);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M((((nx3) this.b).z1 ? 22 : 0) + 84) + ((int) Math.min(r11.x1 / (r11.w1 / size), pl.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                s44 s44Var = ((s34) this.b).G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) s44Var.getParent()) != null ? (int) (r11.getMeasuredHeight() - s44Var.getY()) : pl.M(120.0f)) - s44Var.c1, TLObject.FLAG_30));
                break;
            case 19:
                s44 s44Var2 = ((n44) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (xq8.D(8.0f, s44Var2.E0.getMeasuredHeight() - s44Var2.c1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                ic4 ic4Var = (ic4) this.b;
                int n = ic4.n() + (ag6.a0 ? ic4.l() : pl.M(14.0f));
                int i4 = 0;
                while (true) {
                    int[] iArr = ic4Var.H0;
                    if (i4 >= iArr.length) {
                        while (r4 < getChildCount()) {
                            View childAt3 = getChildAt(r4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof bf0;
                                int[] iArr2 = ic4Var.H0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ic4Var.E0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r4++;
                        }
                        setMeasuredDimension(n, ic4Var.E0);
                        break;
                    } else {
                        n += iArr[i4] + (i4 > 0 ? pl.M(4.0f) : 0);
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
                ((k15) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 25:
                ug5 ug5Var = (ug5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (pl.Q1() || size3 > size2) {
                    ug5Var.d0 = pl.M(144.0f);
                } else {
                    ug5Var.d0 = pl.M(56.0f);
                }
                aVar = ((e) ug5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ug5Var.s.getLayoutParams();
                aVar2 = ((e) ug5Var).actionBar;
                marginLayoutParams.topMargin = pl.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ug5Var.e.getLayoutParams();
                aVar3 = ((e) ug5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ug5Var.f.getLayoutParams();
                aVar4 = ((e) ug5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) ug5Var.h.getLayoutParams();
                aVar5 = ((e) ug5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                ug5Var.h.getLayoutParams().height = ug5Var.d0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) ug5Var.d.getLayoutParams();
                aVar6 = ((e) ug5Var).actionBar;
                marginLayoutParams5.height = pl.M(53.0f) + aVar6.getMeasuredHeight() + ug5Var.d0;
                ug5Var.l0();
                super.onMeasure(i, i2);
                break;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                ((mw5) this.b).x = (pl.Q1() || View.MeasureSpec.getSize(i2) > size4) ? pl.M(144.0f) : pl.M(78.0f);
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
                sl0.d(oy2Var.s, oy2Var.y);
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
                    ri8 ri8Var = (ri8) this.b;
                    if (ri8Var.y1) {
                        ri8Var.D0(false);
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
                ((xg1) this.b).Y.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 24:
                super.setVisibility(i);
                ((ue5) this.b).d.setVisibility(i);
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
        k02 k02Var = new k02(context);
        this.b = k02Var;
        addView(k02Var, j0f.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(Context context, hvb hvbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new we2[2];
        int i = 0;
        while (true) {
            we2[] we2VarArr = (we2[]) this.b;
            if (i < we2VarArr.length) {
                we2VarArr[i] = new we2(context, hvbVar);
                addView(((we2[]) this.b)[i], j0f.e(-1, -1, rt7.D1));
                i++;
            } else {
                we2VarArr[0].setVisibility(0);
                ((we2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(Context context, String str, w73 w73Var) {
        super(context);
        this.a = (byte) 26;
        int M = pl.M(12.0f);
        int i = lvb.j5;
        Drawable b0 = lvb.b0(M, lvb.p1(0.06f, lvb.v0(i, w73Var)));
        fwb K = jwb.K(0.06f, i);
        setBackground(b0);
        jwb.j(this, b0, K, null, w73Var);
        LinearLayout i2 = io9.i(context, 1);
        addView(i2, j0f.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        vn vnVar = new vn(context, false, true, true);
        this.b = vnVar;
        vnVar.b(0.6f, 450L, j63.h);
        vnVar.setTextSize(pl.M(17.0f));
        jwb.U(vnVar, i, w73Var);
        vnVar.setScaleProperty(0.7f);
        vnVar.setGravity(17);
        vnVar.setTypeface(pl.o());
        vnVar.setAllowCancel(true);
        i2.addView(vnVar, j0f.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        jwb.X(textView, i, w73Var);
        textView.setGravity(17);
        i2.addView(textView, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(ha2 ha2Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = ha2Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(ri8 ri8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = ri8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}

// default package

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p66 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p66(gsa gsaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = gsaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = ul.a;
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).dispatchApplyWindowInsets(windowInsets);
                }
                return windowInsets;
            default:
                return super.dispatchApplyWindowInsets(windowInsets);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        qd2 qd2Var;
        ur5 ur5Var;
        ImageReceiver imageReceiver;
        float f;
        float f2;
        Canvas canvas3 = canvas;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.C1;
                View view = launchActivity.F0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr = launchActivity.y1;
                    if (iArr == null) {
                        iArr = new int[2];
                        launchActivity.y1 = iArr;
                    }
                    launchActivity.F0.getLocationInWindow(iArr);
                    int[] iArr2 = launchActivity.y1;
                    int i = iArr2[0];
                    int i2 = iArr2[1];
                    getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.y1;
                    int i3 = i - iArr3[0];
                    int i4 = i2 - iArr3[1];
                    canvas3.save();
                    canvas3.translate(i3, i4);
                    launchActivity.F0.getBackground().draw(canvas3);
                    canvas3.restore();
                    break;
                }
                break;
            case 2:
                wn6 wn6Var = (wn6) obj;
                int i5 = svb.a7;
                int themedColor = wn6Var.getThemedColor(i5);
                int i6 = svb.d6;
                int themedColor2 = wn6Var.getThemedColor(i6);
                eqc eqcVar = wn6Var.c;
                int f3 = qo2.f(eqcVar != null ? eqcVar.n(wn6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = wn6Var.Q;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), svb.l0(f3));
                }
                if (wn6Var.R != 0) {
                    canvas.drawRect(getWidth() - wn6Var.R, 0.0f, getWidth(), getHeight(), svb.l0(f3));
                }
                super.dispatchDraw(canvas);
                wn6Var.d0();
                n35 n35Var = wn6Var.W;
                int themedColor3 = wn6Var.getThemedColor(i5);
                int themedColor4 = wn6Var.getThemedColor(i6);
                eqc eqcVar2 = wn6Var.c;
                n35Var.a(qo2.f(eqcVar2 != null ? eqcVar2.n(wn6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                tn6 tn6Var = wn6Var.L;
                if (tn6Var != null) {
                    tn6Var.invalidate();
                    break;
                }
                break;
            case 18:
                o1a o1aVar = (o1a) obj;
                if (o1aVar.r <= 0.0f || o1aVar.e == null) {
                    canvas2 = canvas;
                } else {
                    o1aVar.f.reset();
                    float width = getWidth() / o1aVar.c.getWidth();
                    o1aVar.f.postScale(width, width);
                    o1aVar.d.setLocalMatrix(o1aVar.f);
                    o1aVar.e.setAlpha((int) (o1aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), o1aVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = o1aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (o1aVar.r * 255.0f));
                    canvas2.save();
                    float f4 = o1aVar.I;
                    float f5 = o1aVar.H;
                    float f6 = o1aVar.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + o1aVar.J);
                    float T1 = ul.T1(ul.T1(Math.min(o1aVar.K, o1aVar.L), Math.max(o1aVar.K, o1aVar.L), 0.75f), 1.0f, o1aVar.r);
                    canvas2.scale(T1, T1, ((o1aVar.F.getBounds().width() / 2.0f) * o1aVar.K) + (-o1aVar.I) + o1aVar.F.getBounds().left, ((o1aVar.F.getBounds().height() / 2.0f) * o1aVar.L) + (-o1aVar.J) + o1aVar.F.getBounds().top);
                    lm0 lm0Var = o1aVar.G;
                    if (lm0Var != null) {
                        lm0Var.setAlpha((int) (o1aVar.r * 255.0f));
                        o1aVar.G.draw(canvas2);
                    }
                    o1aVar.F.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                n5a n5aVar = (n5a) obj;
                if (n5aVar.s > 0.0f && n5aVar.n != null) {
                    n5aVar.r.reset();
                    float width2 = getWidth() / n5aVar.f.getWidth();
                    n5aVar.r.postScale(width2, width2);
                    n5aVar.h.setLocalMatrix(n5aVar.r);
                    n5aVar.n.setAlpha((int) (n5aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), n5aVar.n);
                }
                if (n5aVar.X && (qd2Var = n5aVar.P) != null) {
                    qd2Var.setVisibility(4);
                    n5aVar.X = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                g7a g7aVar = (g7a) obj;
                ImageReceiver imageReceiver2 = g7aVar.b;
                Rect rect = g7aVar.e;
                r8a r8aVar = g7aVar.Q;
                a8a a8aVar = g7aVar.a;
                if (g7aVar.n != null && g7aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    g7aVar.r.setAlpha((int) (g7aVar.J * 255.0f));
                    canvas3.drawBitmap(g7aVar.n, 0.0f, 0.0f, g7aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (a8aVar != null) {
                    Drawable drawable2 = a8aVar.F;
                    if (drawable2 != null) {
                        if (g7aVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(qo2.f(g7aVar.J, r8aVar.o1, r8aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(r8aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - g7aVar.J) * f));
                        RectF rectF = ul.P;
                        rectF.set(rect);
                        float f7 = a8aVar.O;
                        float max = (f7 != 0.0f || a8aVar.T > 0.0f) ? (((1.0f - Math.max(a8aVar.T * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = ul.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - g7aVar.J) * (1.0f - a8aVar.P));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((a8aVar.Q * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (g7aVar.J * ul.M(45.0f)) + g7aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = a8aVar.Q;
                        if (i8 == 0) {
                            rect2.offset(ul.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(ul.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-ul.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(ul.M(f8 * (-8.0f)), 0);
                        }
                        ur5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - g7aVar.J) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (r8aVar.b0.getX() + r8aVar.p0.getX() + g7aVar.E), r8aVar.b0.getY() + ((int) r8aVar.p0.getY()) + g7aVar.F);
                        r8aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        ur5Var = null;
                        if (a8aVar.s && (imageReceiver = a8aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - g7aVar.J);
                            a8aVar.h.j0(rect);
                            a8aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    ur5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(g7aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, ur5Var);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 5:
                if (motionEvent.getActionMasked() == 8) {
                    for (jd4 jd4Var : ((rr7) this.b).Z) {
                        jd4Var.a.e();
                    }
                }
                return super.dispatchGenericMotionEvent(motionEvent);
            default:
                return super.dispatchGenericMotionEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                for (jd4 jd4Var : ((rr7) obj).Z) {
                    jd4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                py1 py1Var = (py1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && py1Var.isShowing()) {
                    py1Var.dismiss();
                }
                return super.dispatchKeyEvent(keyEvent);
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((o1a) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((n5a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        jpa[] jpaVarArr;
        jpa jpaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                vq6 vq6Var = (vq6) obj;
                uq6 uq6Var = vq6Var.S;
                if (uq6Var != null && (jpaVar = (jpaVarArr = uq6Var.n0)[0]) != null && jpaVar.h.getFastScroll() != null && jpaVarArr[0].h.getFastScroll().n) {
                    return vq6Var.S.K(motionEvent);
                }
                uq6 uq6Var2 = vq6Var.S;
                if (uq6Var2 == null || !uq6Var2.B(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 5:
                rr7 rr7Var = (rr7) obj;
                for (jd4 jd4Var : rr7Var.Z) {
                    jd4Var.a.e();
                }
                rr7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                gsa gsaVar = (gsa) obj;
                if (motionEvent.getActionMasked() != 0 || (!gsaVar.e0 && motionEvent.getY() < gsaVar.b0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((c7b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r0.f == false) goto L10;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                se8 se8Var = (se8) obj;
                oe8 oe8Var = se8Var.a;
                if (se8Var.O == null || view != oe8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!se8Var.P) {
                    return drawChild;
                }
                se8Var.O.c(canvas, se8Var.b, oe8Var.getMeasuredWidth(), oe8Var.getMeasuredHeight(), 1.0f, false);
                ct6 ct6Var = se8Var.I;
                if (ct6Var == null || ct6Var.N <= 0) {
                    return drawChild;
                }
                oe8Var.e(canvas);
                return drawChild;
            case 25:
                gsa gsaVar = (gsa) obj;
                if (gsaVar.e0) {
                    dm7 dm7Var = gsaVar.E;
                    f = gsaVar.M.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -gsaVar.T, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + gsaVar.U, gsaVar.b0));
                canvas.translate(f, 0.0f);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restoreToCount(save);
                return drawChild2;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                ul.f3(((to6) obj).r0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((g7a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.I();
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        switch (this.a) {
            case 21:
                break;
            default:
                super.onConfigurationChanged(configuration);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onDetachedFromWindow();
                ul.r(((to6) obj).r0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((g7a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.K();
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                lg8 lg8Var = (lg8) obj;
                Rect rect = lg8Var.G0;
                Rect rect2 = lg8Var.F0;
                Paint paint = lg8Var.H0;
                fua fuaVar = lg8Var.x0;
                Bitmap bitmap = lg8Var.C0;
                if (lg8Var.B0 != null) {
                    canvas.save();
                    float d = lg8Var.w0.d(lg8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, fuaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, xg4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = lg8Var.A0.d(lg8Var.z0);
                    if (!lg8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(lg8Var.y0);
                            float max = Math.max(fuaVar.a / bitmap.getWidth(), fuaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (lg8Var.J0 != null) {
                                canvas.rotate(-lg8Var.getOrientation());
                                int contentWidth = lg8Var.getContentWidth();
                                int contentHeight = lg8Var.getContentHeight();
                                if (((lg8Var.getOrientation() + lg8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = lg8Var.getContentHeight();
                                    contentHeight = lg8Var.getContentWidth();
                                }
                                us6 us6Var = lg8Var.J0;
                                float f = us6Var.e;
                                float f2 = us6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = lg8Var.J0.c;
                                canvas.scale(f5, f5);
                                us6 us6Var2 = lg8Var.J0;
                                canvas.translate(us6Var2.a * f3, us6Var2.b * f4);
                                canvas.rotate(lg8Var.J0.d + r4.k);
                                if (lg8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(lg8Var.getOrientation());
                            }
                            canvas.translate((-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f);
                            rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            canvas.drawBitmap(bitmap, rect2, rect, paint);
                        }
                        canvas.restore();
                    }
                    canvas.restore();
                    break;
                }
                break;
            case 24:
                nra nraVar = (nra) obj;
                Drawable drawable = nraVar.j1;
                drawable.setBounds(0, nraVar.l1 - nraVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                mbb mbbVar = (mbb) obj;
                ImageReceiver imageReceiver = mbbVar.z0;
                fua fuaVar2 = mbbVar.x0;
                if (mbbVar.y0 != null) {
                    canvas.save();
                    float d3 = mbbVar.w0.d(mbbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, fuaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, xg4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) fuaVar2.a, (int) fuaVar2.b);
                    imageReceiver.h(canvas, null);
                    canvas.restore();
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
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(fg6.G(((le8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            case 8:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
            case 9:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(fg6.G(((zf8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 24:
                nra nraVar = (nra) obj;
                if (motionEvent.getAction() != 0 || nraVar.l1 == 0 || motionEvent.getY() >= nraVar.l1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                nraVar.dismiss();
                return true;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        boolean z2;
        Activity activity;
        byte b = this.a;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                im6 im6Var = (im6) obj;
                for (qua quaVar : im6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) quaVar.getLayoutParams();
                    int M = ul.M(16.0f) + getHeight();
                    if (!quaVar.a() && im6Var.c.getVisibility() == 0) {
                        M += ul.M(230.0f);
                    }
                    quaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                wn6 wn6Var = (wn6) obj;
                wn6Var.l0();
                wn6Var.j0();
                wn6Var.f0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                o1a o1aVar = (o1a) obj;
                p66 p66Var = o1aVar.s;
                kua kuaVar = o1aVar.w;
                Drawable drawable = o1aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (o1aVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = o1aVar.I;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = o1aVar.J;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (o1aVar.M) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = ul.M(8.0f);
                            ViewGroup viewGroup = o1aVar.E;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(ul.M(6.0f));
                                o1aVar.y.setX(Math.min(kuaVar.getWidth() - o1aVar.y.getWidth(), f4 - ul.M(10.0f)) - kuaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - ul.M(6.0f));
                                f = 16.0f;
                                o1aVar.y.setX(Math.max(ul.M(8.0f), (ul.M(4.0f) + f5) - o1aVar.y.getMeasuredWidth()) - kuaVar.getX());
                                z2 = true;
                            }
                            float x = o1aVar.y.getX();
                            o1aVar.H = z2 ? ((x + o1aVar.y.getWidth()) - ul.M(6.0f)) - f5 : (x + ul.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (o1aVar.G != null ? ul.M(21.0f) : 0);
                        float measuredHeight = o1aVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = p66Var.getMeasuredHeight() - ul.M(f);
                        ViewGroup viewGroup2 = o1aVar.E;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - ul.M(6.0f));
                            o1aVar.y.setY(((f8 - ul.M(4.0f)) - o1aVar.y.getMeasuredHeight()) - kuaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(ul.M(6.0f));
                            o1aVar.y.setY(Math.min((p66Var.getHeight() - o1aVar.y.getMeasuredHeight()) - ul.M(f), M3) - kuaVar.getY());
                        }
                        sy5 sy5Var = o1aVar.x;
                        sy5Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = sy5Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        break;
                    }
                }
                break;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                int systemWindowInsetLeft = windowInsets != null ? windowInsets.getSystemWindowInsetLeft() : 0;
                ku kuVar = secretMediaViewer.e;
                kuVar.layout(systemWindowInsetLeft, 0, kuVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
                if (z) {
                    if (secretMediaViewer.J0 == null) {
                        secretMediaViewer.x0 = 1.0f;
                        secretMediaViewer.v0 = 0.0f;
                        secretMediaViewer.w0 = 0.0f;
                    }
                    secretMediaViewer.o(secretMediaViewer.x0);
                    break;
                }
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                ((n5a) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                g7a g7aVar = (g7a) obj;
                Context context = g7aVar.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                if (activity != null) {
                    View decorView = activity.getWindow().getDecorView();
                    Bitmap bitmap = g7aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || g7aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        g7aVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((nra) obj).z0();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        float top;
        int measuredHeight;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                im6 im6Var = (im6) obj;
                for (qua quaVar : im6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) quaVar.getLayoutParams();
                    int M = ul.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!quaVar.a() && im6Var.c.getVisibility() == 0) {
                        M += ul.M(230.0f);
                    }
                    quaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                rr7 rr7Var = (rr7) obj;
                int J0 = rr7Var.J0();
                int i4 = 0;
                while (true) {
                    nr7[] nr7VarArr = rr7Var.b;
                    if (i4 >= nr7VarArr.length) {
                        rr7Var.b2();
                        gr7 gr7Var = rr7Var.L;
                        if (gr7Var != null && gr7Var.getLayoutParams().height != ul.M(8.0f) + J0) {
                            rr7Var.L.getLayoutParams().height = ul.M(8.0f) + J0;
                            rr7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        nr7 nr7Var = nr7VarArr[i4];
                        int M2 = ul.M(48.0f) + (i4 == 2 ? rr7Var.M0() : rr7Var.J0() - ul.M(9.0f));
                        mr7 mr7Var = nr7Var.g;
                        if (mr7Var != null && mr7Var.getPaddingTop() != M2) {
                            mr7 mr7Var2 = nr7Var.g;
                            mr7Var2.setPadding(0, M2, 0, mr7Var2.getPaddingBottom());
                        }
                        fr7 fr7Var = nr7Var.i;
                        if (fr7Var != null) {
                            fr7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                wa8 wa8Var = (wa8) obj;
                FrameLayout frameLayout = wa8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) wa8Var.M.getLayoutParams()).topMargin = ul.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                tr8 tr8Var = (tr8) obj;
                if (tr8Var.I0) {
                    tr8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    tr8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                gs8 gs8Var = (gs8) ((ry0) obj).d;
                mb4 mb4Var = gs8Var.i2;
                if (mb4Var == null) {
                    View view = gs8Var.s2;
                    if (view == null) {
                        f = 0.0f;
                        gs8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = gs8Var.s2.getMeasuredHeight();
                    }
                } else {
                    top = mb4Var.getTop();
                    measuredHeight = gs8Var.i2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                gs8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).b4();
                break;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (ul.y) {
                        int i5 = ul.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += ul.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = ul.q.y;
                    if (size2 > i6) {
                        size2 = i6;
                    }
                }
                setMeasuredDimension(size, size2);
                WindowInsets windowInsets2 = secretMediaViewer.f0;
                if (windowInsets2 != null) {
                    size -= windowInsets2.getSystemWindowInsetLeft();
                }
                secretMediaViewer.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                break;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 24:
                nra nraVar = (nra) obj;
                j3a j3aVar = nraVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - ul.m;
                getMeasuredWidth();
                int y = to9.y(54.0f, zh6.g(), to9.w(56.0f, ul.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = ul.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (j3aVar.getPaddingTop() != i3) {
                    nraVar.m1 = true;
                    j3aVar.setPadding(0, i3, 0, ul.M(8.0f));
                    nraVar.m1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(y, size3), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 18:
                super.onSizeChanged(i, i2, i3, i4);
                o1a o1aVar = (o1a) this.b;
                yl0.d(o1aVar.h, o1aVar.s);
                ViewGroup viewGroup = o1aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 15:
                ((gsc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((nra) obj).I && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        switch (this.a) {
            case 12:
                ((PopupNotificationActivity) getContext()).j(null);
                super.requestDisallowInterceptTouchEvent(z);
                break;
            default:
                super.requestDisallowInterceptTouchEvent(z);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                ce9 ce9Var = (ce9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(ce9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ce9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, ce9Var.c1.getMeasuredWidth(), ce9Var.c1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((nra) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((icb) obj).W1) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // android.view.View
    public final void setScaleX(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).b4();
                break;
            case 23:
                super.setScaleX(f);
                ((yia) obj).p0();
                break;
            default:
                super.setScaleX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                super.setTranslationY(f);
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).H0();
                break;
            case 26:
                super.setTranslationY(f);
                x0b x0bVar = ((m2b) obj).V1;
                if (x0bVar != null && x0bVar.getVisibility() == 0) {
                    x0bVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p66(mbb mbbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = mbbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p66(lg8 lg8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = lg8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p66(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}

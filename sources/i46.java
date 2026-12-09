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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i46 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i46(cta ctaVar, Context context) {
        super(context);
        this.a = (byte) 26;
        this.b = ctaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 1:
                Typeface typeface = bm.a;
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
        vd2 vd2Var;
        ys5 ys5Var;
        ImageReceiver imageReceiver;
        float f;
        float f2;
        Canvas canvas3 = canvas;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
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
            case 3:
                cp6 cp6Var = (cp6) obj;
                int i5 = nwb.a7;
                int themedColor = cp6Var.getThemedColor(i5);
                int i6 = nwb.d6;
                int themedColor2 = cp6Var.getThemedColor(i6);
                yqc yqcVar = cp6Var.c;
                int f3 = vo2.f(yqcVar != null ? yqcVar.o(cp6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = cp6Var.Q;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), nwb.l0(f3));
                }
                if (cp6Var.R != 0) {
                    canvas.drawRect(getWidth() - cp6Var.R, 0.0f, getWidth(), getHeight(), nwb.l0(f3));
                }
                super.dispatchDraw(canvas);
                cp6Var.d0();
                s45 s45Var = cp6Var.W;
                int themedColor3 = cp6Var.getThemedColor(i5);
                int themedColor4 = cp6Var.getThemedColor(i6);
                yqc yqcVar2 = cp6Var.c;
                s45Var.a(vo2.f(yqcVar2 != null ? yqcVar2.o(cp6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                zo6 zo6Var = cp6Var.L;
                if (zo6Var != null) {
                    zo6Var.invalidate();
                    break;
                }
                break;
            case 19:
                j2a j2aVar = (j2a) obj;
                if (j2aVar.r <= 0.0f || j2aVar.e == null) {
                    canvas2 = canvas;
                } else {
                    j2aVar.f.reset();
                    float width = getWidth() / j2aVar.c.getWidth();
                    j2aVar.f.postScale(width, width);
                    j2aVar.d.setLocalMatrix(j2aVar.f);
                    j2aVar.e.setAlpha((int) (j2aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), j2aVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = j2aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (j2aVar.r * 255.0f));
                    canvas2.save();
                    float f4 = j2aVar.I;
                    float f5 = j2aVar.H;
                    float f6 = j2aVar.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + j2aVar.J);
                    float U1 = bm.U1(bm.U1(Math.min(j2aVar.K, j2aVar.L), Math.max(j2aVar.K, j2aVar.L), 0.75f), 1.0f, j2aVar.r);
                    canvas2.scale(U1, U1, ((j2aVar.F.getBounds().width() / 2.0f) * j2aVar.K) + (-j2aVar.I) + j2aVar.F.getBounds().left, ((j2aVar.F.getBounds().height() / 2.0f) * j2aVar.L) + (-j2aVar.J) + j2aVar.F.getBounds().top);
                    qm0 qm0Var = j2aVar.G;
                    if (qm0Var != null) {
                        qm0Var.setAlpha((int) (j2aVar.r * 255.0f));
                        j2aVar.G.draw(canvas2);
                    }
                    j2aVar.F.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 21:
                h6a h6aVar = (h6a) obj;
                if (h6aVar.s > 0.0f && h6aVar.n != null) {
                    h6aVar.r.reset();
                    float width2 = getWidth() / h6aVar.f.getWidth();
                    h6aVar.r.postScale(width2, width2);
                    h6aVar.h.setLocalMatrix(h6aVar.r);
                    h6aVar.n.setAlpha((int) (h6aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), h6aVar.n);
                }
                if (h6aVar.X && (vd2Var = h6aVar.P) != null) {
                    vd2Var.setVisibility(4);
                    h6aVar.X = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 22:
                a8a a8aVar = (a8a) obj;
                ImageReceiver imageReceiver2 = a8aVar.b;
                Rect rect = a8aVar.e;
                m9a m9aVar = a8aVar.Q;
                u8a u8aVar = a8aVar.a;
                if (a8aVar.n != null && a8aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    a8aVar.r.setAlpha((int) (a8aVar.J * 255.0f));
                    canvas3.drawBitmap(a8aVar.n, 0.0f, 0.0f, a8aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (u8aVar != null) {
                    Drawable drawable2 = u8aVar.F;
                    if (drawable2 != null) {
                        if (a8aVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(vo2.f(a8aVar.J, m9aVar.o1, m9aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(m9aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - a8aVar.J) * f));
                        RectF rectF = bm.P;
                        rectF.set(rect);
                        float f7 = u8aVar.O;
                        float max = (f7 != 0.0f || u8aVar.T > 0.0f) ? (((1.0f - Math.max(u8aVar.T * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = bm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - a8aVar.J) * (1.0f - u8aVar.P));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((u8aVar.Q * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (a8aVar.J * bm.M(45.0f)) + a8aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = u8aVar.Q;
                        if (i8 == 0) {
                            rect2.offset(bm.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(bm.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-bm.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(bm.M(f8 * (-8.0f)), 0);
                        }
                        ys5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - a8aVar.J) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (m9aVar.b0.getX() + m9aVar.p0.getX() + a8aVar.E), m9aVar.b0.getY() + ((int) m9aVar.p0.getY()) + a8aVar.F);
                        m9aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        ys5Var = null;
                        if (u8aVar.s && (imageReceiver = u8aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - a8aVar.J);
                            u8aVar.h.j0(rect);
                            u8aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    ys5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(a8aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, ys5Var);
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
            case 6:
                if (motionEvent.getActionMasked() == 8) {
                    for (nd4 nd4Var : ((zs7) this.b).Z) {
                        nd4Var.a.e();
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
            case 6:
                for (nd4 nd4Var : ((zs7) obj).Z) {
                    nd4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 23:
                uy1 uy1Var = (uy1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && uy1Var.isShowing()) {
                    uy1Var.dismiss();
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
            case 19:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((j2a) obj).onBackPressed();
                return true;
            case 20:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 21:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((h6a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        eqa[] eqaVarArr;
        eqa eqaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                as6 as6Var = (as6) obj;
                zr6 zr6Var = as6Var.S;
                if (zr6Var != null && (eqaVar = (eqaVarArr = zr6Var.n0)[0]) != null && eqaVar.h.getFastScroll() != null && eqaVarArr[0].h.getFastScroll().n) {
                    return as6Var.S.K(motionEvent);
                }
                zr6 zr6Var2 = as6Var.S;
                if (zr6Var2 == null || !zr6Var2.B(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 6:
                zs7 zs7Var = (zs7) obj;
                for (nd4 nd4Var : zs7Var.Z) {
                    nd4Var.a.e();
                }
                zs7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                cta ctaVar = (cta) obj;
                if (motionEvent.getActionMasked() != 0 || (!ctaVar.e0 && motionEvent.getY() < ctaVar.b0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 28:
                if (((y7b) obj).u0) {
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
            case 9:
                xf8 xf8Var = (xf8) obj;
                tf8 tf8Var = xf8Var.a;
                if (xf8Var.O == null || view != tf8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!xf8Var.P) {
                    return drawChild;
                }
                xf8Var.O.c(canvas, xf8Var.b, tf8Var.getMeasuredWidth(), tf8Var.getMeasuredHeight(), 1.0f, false);
                hu6 hu6Var = xf8Var.I;
                if (hu6Var == null || hu6Var.N <= 0) {
                    return drawChild;
                }
                tf8Var.e(canvas);
                return drawChild;
            case 26:
                cta ctaVar = (cta) obj;
                if (ctaVar.e0) {
                    jn7 jn7Var = ctaVar.E;
                    f = ctaVar.M.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -ctaVar.T, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + ctaVar.U, ctaVar.b0));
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
            case 4:
                super.onAttachedToWindow();
                bm.g3(((aq6) obj).r0, 500L);
                break;
            case 22:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((a8a) obj).b;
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
            case 22:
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
            case 4:
                super.onDetachedFromWindow();
                bm.r(((aq6) obj).r0);
                break;
            case 22:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((a8a) obj).b;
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
            case 0:
                super.onDraw(canvas);
                ek8 ek8Var = (ek8) obj;
                Paint paint = ek8Var.b1;
                f38 f38Var = ek8Var.U0;
                paint.setAlpha((int) ((1.0f - ek8Var.d1) * f38Var.getAlpha() * 102.0f));
                RectF rectF = bm.P;
                f38Var.b(rectF);
                float translationY = f38Var.getTranslationY() + ek8Var.C0.getTranslationY() + f38Var.getTop() + r4.getTop();
                float f = rectF.left;
                q38 q38Var = ek8Var.V0;
                rectF.set(bm.U1(f, q38Var.getLeft(), ek8Var.d1), bm.U1(rectF.top + translationY, q38Var.getTop() - q38Var.getTranslationY(), ek8Var.d1), bm.U1(rectF.right, q38Var.getRight(), ek8Var.d1), bm.U1(translationY + rectF.bottom, q38Var.getBottom() - q38Var.getTranslationY(), ek8Var.d1));
                float M = bm.M(bm.X1(ek8Var.d1, 32, 16));
                Paint paint2 = ek8Var.c1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * ek8Var.d1));
                canvas.drawRoundRect(rectF, M, M, paint2);
                paint2.setAlpha(alpha);
                canvas.drawRoundRect(rectF, M, M, paint);
                break;
            case 11:
                qh8 qh8Var = (qh8) obj;
                Rect rect = qh8Var.G0;
                Rect rect2 = qh8Var.F0;
                Paint paint3 = qh8Var.H0;
                cva cvaVar = qh8Var.x0;
                Bitmap bitmap = qh8Var.C0;
                if (qh8Var.B0 != null) {
                    canvas.save();
                    float d = qh8Var.w0.d(qh8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, cvaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, bh4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = qh8Var.A0.d(qh8Var.z0);
                    if (!qh8Var.z0) {
                        canvas.save();
                        paint3.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(qh8Var.y0);
                            float max = Math.max(cvaVar.a / bitmap.getWidth(), cvaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (qh8Var.J0 != null) {
                                canvas.rotate(-qh8Var.getOrientation());
                                int contentWidth = qh8Var.getContentWidth();
                                int contentHeight = qh8Var.getContentHeight();
                                if (((qh8Var.getOrientation() + qh8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = qh8Var.getContentHeight();
                                    contentHeight = qh8Var.getContentWidth();
                                }
                                zt6 zt6Var = qh8Var.J0;
                                float f2 = zt6Var.e;
                                float f3 = zt6Var.f;
                                float f4 = contentWidth;
                                float f5 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f2) / 2.0f, ((-contentHeight) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                                float f6 = qh8Var.J0.c;
                                canvas.scale(f6, f6);
                                zt6 zt6Var2 = qh8Var.J0;
                                canvas.translate(zt6Var2.a * f4, zt6Var2.b * f5);
                                canvas.rotate(qh8Var.J0.d + r4.k);
                                if (qh8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(qh8Var.getOrientation());
                            }
                            canvas.translate((-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f);
                            rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            canvas.drawBitmap(bitmap, rect2, rect, paint3);
                        }
                        canvas.restore();
                    }
                    canvas.restore();
                    break;
                }
                break;
            case 25:
                jsa jsaVar = (jsa) obj;
                Drawable drawable = jsaVar.j1;
                drawable.setBounds(0, jsaVar.l1 - jsaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 29:
                hcb hcbVar = (hcb) obj;
                ImageReceiver imageReceiver = hcbVar.z0;
                cva cvaVar2 = hcbVar.x0;
                if (hcbVar.y0 != null) {
                    canvas.save();
                    float d3 = hcbVar.w0.d(hcbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, cvaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, bh4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) cvaVar2.a, (int) cvaVar2.b);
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
            case 8:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(kh6.G(((qf8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            case 9:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
            case 10:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(kh6.G(((eh8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
            case 13:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 25:
                jsa jsaVar = (jsa) obj;
                if (motionEvent.getAction() != 0 || jsaVar.l1 == 0 || motionEvent.getY() >= jsaVar.l1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                jsaVar.dismiss();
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
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                nn6 nn6Var = (nn6) obj;
                for (nva nvaVar : nn6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nvaVar.getLayoutParams();
                    int M = bm.M(16.0f) + getHeight();
                    if (!nvaVar.a() && nn6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    nvaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                cp6 cp6Var = (cp6) obj;
                cp6Var.l0();
                cp6Var.j0();
                cp6Var.f0();
                break;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                j2a j2aVar = (j2a) obj;
                i46 i46Var = j2aVar.s;
                hva hvaVar = j2aVar.w;
                Drawable drawable = j2aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (j2aVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = j2aVar.I;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = j2aVar.J;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (j2aVar.M) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = bm.M(8.0f);
                            ViewGroup viewGroup = j2aVar.E;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(bm.M(6.0f));
                                j2aVar.y.setX(Math.min(hvaVar.getWidth() - j2aVar.y.getWidth(), f4 - bm.M(10.0f)) - hvaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - bm.M(6.0f));
                                f = 16.0f;
                                j2aVar.y.setX(Math.max(bm.M(8.0f), (bm.M(4.0f) + f5) - j2aVar.y.getMeasuredWidth()) - hvaVar.getX());
                                z2 = true;
                            }
                            float x = j2aVar.y.getX();
                            j2aVar.H = z2 ? ((x + j2aVar.y.getWidth()) - bm.M(6.0f)) - f5 : (x + bm.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (j2aVar.G != null ? bm.M(21.0f) : 0);
                        float measuredHeight = j2aVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = i46Var.getMeasuredHeight() - bm.M(f);
                        ViewGroup viewGroup2 = j2aVar.E;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - bm.M(6.0f));
                            j2aVar.y.setY(((f8 - bm.M(4.0f)) - j2aVar.y.getMeasuredHeight()) - hvaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(bm.M(6.0f));
                            j2aVar.y.setY(Math.min((i46Var.getHeight() - j2aVar.y.getMeasuredHeight()) - bm.M(f), M3) - hvaVar.getY());
                        }
                        wz5 wz5Var = j2aVar.x;
                        wz5Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = wz5Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        break;
                    }
                }
                break;
            case 20:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                int systemWindowInsetLeft = windowInsets != null ? windowInsets.getSystemWindowInsetLeft() : 0;
                pu puVar = secretMediaViewer.e;
                puVar.layout(systemWindowInsetLeft, 0, puVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                ((h6a) obj).d();
                break;
            case 22:
                super.onLayout(z, i, i2, i3, i4);
                a8a a8aVar = (a8a) obj;
                Context context = a8aVar.getContext();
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
                    Bitmap bitmap = a8aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || a8aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        a8aVar.f();
                        break;
                    }
                }
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                ((jsa) obj).z0();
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
            case 2:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                nn6 nn6Var = (nn6) obj;
                for (nva nvaVar : nn6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nvaVar.getLayoutParams();
                    int M = bm.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!nvaVar.a() && nn6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    nvaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 6:
                zs7 zs7Var = (zs7) obj;
                int M0 = zs7Var.M0();
                int i4 = 0;
                while (true) {
                    vs7[] vs7VarArr = zs7Var.b;
                    if (i4 >= vs7VarArr.length) {
                        zs7Var.e2();
                        ps7 ps7Var = zs7Var.L;
                        if (ps7Var != null && ps7Var.getLayoutParams().height != bm.M(8.0f) + M0) {
                            zs7Var.L.getLayoutParams().height = bm.M(8.0f) + M0;
                            zs7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        vs7 vs7Var = vs7VarArr[i4];
                        int M2 = bm.M(48.0f) + (i4 == 2 ? zs7Var.P0() : zs7Var.M0() - bm.M(9.0f));
                        us7 us7Var = vs7Var.g;
                        if (us7Var != null && us7Var.getPaddingTop() != M2) {
                            us7 us7Var2 = vs7Var.g;
                            us7Var2.setPadding(0, M2, 0, us7Var2.getPaddingBottom());
                        }
                        os7 os7Var = vs7Var.i;
                        if (os7Var != null) {
                            os7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 7:
                bc8 bc8Var = (bc8) obj;
                FrameLayout frameLayout = bc8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) bc8Var.M.getLayoutParams()).topMargin = bm.m;
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                ys8 ys8Var = (ys8) obj;
                if (ys8Var.I0) {
                    ys8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    ys8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 15:
                super.onMeasure(i, i2);
                lt8 lt8Var = (lt8) ((wy0) obj).d;
                qb4 qb4Var = lt8Var.i2;
                if (qb4Var == null) {
                    View view = lt8Var.s2;
                    if (view == null) {
                        f = 0.0f;
                        lt8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = lt8Var.s2.getMeasuredHeight();
                    }
                } else {
                    top = qb4Var.getTop();
                    measuredHeight = lt8Var.i2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                lt8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
            case 17:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).b4();
                break;
            case 20:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (bm.y) {
                        int i5 = bm.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += bm.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = bm.q.y;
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
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 25:
                jsa jsaVar = (jsa) obj;
                t3a t3aVar = jsaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - bm.m;
                getMeasuredWidth();
                int y = op9.y(54.0f, ej6.g(), op9.w(56.0f, bm.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = bm.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (t3aVar.getPaddingTop() != i3) {
                    jsaVar.m1 = true;
                    t3aVar.setPadding(0, i3, 0, bm.M(8.0f));
                    jsaVar.m1 = false;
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
            case 19:
                super.onSizeChanged(i, i2, i3, i4);
                j2a j2aVar = (j2a) this.b;
                dm0.d(j2aVar.h, j2aVar.s);
                ViewGroup viewGroup = j2aVar.E;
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
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    ek8 ek8Var = (ek8) obj;
                    if (ek8Var.e1) {
                        ek8Var.v0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            case 13:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 16:
                ((ysc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 25:
                return !((jsa) obj).I && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        switch (this.a) {
            case 13:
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
            case 18:
                hf9 hf9Var = (hf9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(hf9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hf9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, hf9Var.c1.getMeasuredWidth(), hf9Var.c1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 25:
                if (!((jsa) obj).m1) {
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
            case 17:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).b4();
                break;
            case 24:
                super.setScaleX(f);
                ((tja) obj).p0();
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
            case 12:
                super.setTranslationY(f);
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).H0();
                break;
            case 27:
                super.setTranslationY(f);
                s1b s1bVar = ((h3b) obj).V1;
                if (s1bVar != null && s1bVar.getVisibility() == 0) {
                    s1bVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i46(hcb hcbVar, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = hcbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i46(qh8 qh8Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.b = qh8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i46(ek8 ek8Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = ek8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i46(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}

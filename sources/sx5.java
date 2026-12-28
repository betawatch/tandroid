// default package

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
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
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sx5 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx5(msa msaVar, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = msaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 3:
                Typeface typeface = nm.a;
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
        od2 od2Var;
        ImageReceiver imageReceiver;
        float f;
        float f2;
        Canvas canvas3 = canvas;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                s sVar = (s) obj;
                Matrix matrix = sVar.F1;
                RectF rectF = sVar.E1;
                Paint paint = sVar.G1;
                rx5 rx5Var = sVar.I;
                Bitmap bitmap = sVar.v1;
                if (bitmap != null && rx5Var != null) {
                    float min = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - sVar.w1) / 170.0f);
                    if (min < 1.0f) {
                        float f3 = min * min;
                        float f4 = 1.0f - (0.4f * f3);
                        float width = rx5Var.getWidth();
                        float height = rx5Var.getHeight();
                        float left = (sVar.x1 * width) + rx5Var.getLeft();
                        float top = (sVar.y1 * height) + rx5Var.getTop();
                        float f5 = sVar.z1 * width * f4;
                        rectF.set(left - f5, top - f5, left + f5, f5 + top);
                        paint.setAlpha((int) ((1.0f - f3) * 255.0f));
                        matrix.setRectToRect(sVar.D1, rectF, Matrix.ScaleToFit.FILL);
                        paint.getShader().setLocalMatrix(matrix);
                        canvas3.drawCircle(((sVar.A1 - sVar.x1) * width * f4) + left, ((sVar.B1 - sVar.y1) * height * f4) + top, h50.y(sVar.C1, width, f4, 0.5f), paint);
                        sVar.H.postInvalidateOnAnimation();
                        break;
                    } else {
                        sVar.v1 = null;
                        paint.setShader(null);
                        bitmap.recycle();
                        break;
                    }
                }
                break;
            case 3:
                super.dispatchDraw(canvas);
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
                View view = launchActivity.I0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr = launchActivity.E1;
                    if (iArr == null) {
                        iArr = new int[2];
                        launchActivity.E1 = iArr;
                    }
                    launchActivity.I0.getLocationInWindow(iArr);
                    int[] iArr2 = launchActivity.E1;
                    int i = iArr2[0];
                    int i2 = iArr2[1];
                    getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.E1;
                    int i3 = i - iArr3[0];
                    int i4 = i2 - iArr3[1];
                    canvas3.save();
                    canvas3.translate(i3, i4);
                    launchActivity.I0.getBackground().draw(canvas3);
                    canvas3.restore();
                    break;
                }
                break;
            case 5:
                dq6 dq6Var = (dq6) obj;
                int i5 = aje.U6;
                int themedColor = dq6Var.getThemedColor(i5);
                int i6 = aje.X5;
                int themedColor2 = dq6Var.getThemedColor(i6);
                fff fffVar = dq6Var.c;
                int f6 = ro2.f(fffVar != null ? fffVar.p(dq6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = dq6Var.T;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), aje.k0(f6));
                }
                if (dq6Var.U != 0) {
                    canvas.drawRect(getWidth() - dq6Var.U, 0.0f, getWidth(), getHeight(), aje.k0(f6));
                }
                super.dispatchDraw(canvas);
                dq6Var.l0();
                z65 z65Var = dq6Var.Z;
                int themedColor3 = dq6Var.getThemedColor(i5);
                int themedColor4 = dq6Var.getThemedColor(i6);
                fff fffVar2 = dq6Var.c;
                z65Var.a(ro2.f(fffVar2 != null ? fffVar2.p(dq6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                aq6 aq6Var = dq6Var.O;
                if (aq6Var != null) {
                    aq6Var.invalidate();
                    break;
                }
                break;
            case 21:
                q2a q2aVar = (q2a) obj;
                if (q2aVar.r <= 0.0f || q2aVar.e == null) {
                    canvas2 = canvas;
                } else {
                    q2aVar.f.reset();
                    float width2 = getWidth() / q2aVar.c.getWidth();
                    q2aVar.f.postScale(width2, width2);
                    q2aVar.d.setLocalMatrix(q2aVar.f);
                    q2aVar.e.setAlpha((int) (q2aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), q2aVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = q2aVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (q2aVar.r * 255.0f));
                    canvas2.save();
                    float f7 = q2aVar.L;
                    float f8 = q2aVar.K;
                    float f9 = q2aVar.r;
                    canvas2.translate((f8 * f9) + f7, (0.0f * f9) + q2aVar.M);
                    float V1 = nm.V1(nm.V1(Math.min(q2aVar.N, q2aVar.O), Math.max(q2aVar.N, q2aVar.O), 0.75f), 1.0f, q2aVar.r);
                    canvas2.scale(V1, V1, ((q2aVar.I.getBounds().width() / 2.0f) * q2aVar.N) + (-q2aVar.L) + q2aVar.I.getBounds().left, ((q2aVar.I.getBounds().height() / 2.0f) * q2aVar.O) + (-q2aVar.M) + q2aVar.I.getBounds().top);
                    in0 in0Var = q2aVar.J;
                    if (in0Var != null) {
                        in0Var.setAlpha((int) (q2aVar.r * 255.0f));
                        q2aVar.J.draw(canvas2);
                    }
                    q2aVar.I.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 23:
                n6a n6aVar = (n6a) obj;
                if (n6aVar.s > 0.0f && n6aVar.n != null) {
                    n6aVar.r.reset();
                    float width3 = getWidth() / n6aVar.f.getWidth();
                    n6aVar.r.postScale(width3, width3);
                    n6aVar.h.setLocalMatrix(n6aVar.r);
                    n6aVar.n.setAlpha((int) (n6aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), n6aVar.n);
                }
                if (n6aVar.b0 && (od2Var = n6aVar.S) != null) {
                    od2Var.setVisibility(4);
                    n6aVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 24:
                l8a l8aVar = (l8a) obj;
                ImageReceiver imageReceiver2 = l8aVar.b;
                Rect rect = l8aVar.e;
                v9a v9aVar = l8aVar.T;
                f9a f9aVar = l8aVar.a;
                if (l8aVar.n != null && l8aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    l8aVar.r.setAlpha((int) (l8aVar.M * 255.0f));
                    canvas3.drawBitmap(l8aVar.n, 0.0f, 0.0f, l8aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (f9aVar != null) {
                    Drawable drawable2 = f9aVar.H;
                    if (drawable2 != null) {
                        if (l8aVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(ro2.f(l8aVar.M, v9aVar.r1, v9aVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(v9aVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - l8aVar.M) * f));
                        RectF rectF2 = nm.P;
                        rectF2.set(rect);
                        float f10 = f9aVar.P;
                        float max = (f10 != 0.0f || f9aVar.U > 0.0f) ? (((1.0f - Math.max(f9aVar.U * 0.8f, f10)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = nm.Q;
                        rect2.set((int) (rectF2.centerX() - ((rectF2.width() / f2) * max)), (int) (rectF2.centerY() - ((rectF2.height() / f2) * max)), (int) (((rectF2.width() / f2) * max) + rectF2.centerX()), (int) (((rectF2.height() / f2) * max) + rectF2.centerY()));
                        float f11 = 1.0f - ((1.0f - l8aVar.M) * (1.0f - f9aVar.Q));
                        canvas3.save();
                        if (f11 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f11, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f11) * (1.0f - ((f9aVar.R * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (l8aVar.M * nm.M(45.0f)) + l8aVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = f9aVar.R;
                        if (i8 == 0) {
                            rect2.offset(nm.M(f11 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(nm.M(f11 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-nm.M(f11 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(nm.M(f11 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - l8aVar.M) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (v9aVar.e0.getX() + v9aVar.s0.getX() + l8aVar.H), v9aVar.e0.getY() + ((int) v9aVar.s0.getY()) + l8aVar.I);
                        v9aVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (f9aVar.r && (imageReceiver = f9aVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - l8aVar.M);
                        f9aVar.f.h0(rect);
                        f9aVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(l8aVar.M);
                    imageReceiver2.h0(rect);
                    imageReceiver2.g(canvas3);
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
            case 8:
                if (motionEvent.getActionMasked() == 8) {
                    for (te4 te4Var : ((st7) this.b).c0) {
                        te4Var.a.e();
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
            case 8:
                for (te4 te4Var : ((st7) obj).c0) {
                    te4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 26:
                ky1 ky1Var = (ky1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && ky1Var.isShowing()) {
                    ky1Var.dismiss();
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
            case 21:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((q2a) obj).onBackPressed();
                return true;
            case 22:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 23:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((n6a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                zs6 zs6Var = (zs6) obj;
                ys6 ys6Var = zs6Var.V;
                return (ys6Var == null || !ys6Var.u0()) ? super.dispatchTouchEvent(motionEvent) : zs6Var.V.K(motionEvent);
            case 8:
                st7 st7Var = (st7) obj;
                for (te4 te4Var : st7Var.c0) {
                    te4Var.a.e();
                }
                st7Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 29:
                msa msaVar = (msa) obj;
                if (motionEvent.getActionMasked() != 0 || (!msaVar.h0 && motionEvent.getY() < msaVar.e0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r2.f == false) goto L10;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Path path;
        Path path2;
        Path path3;
        Path path4;
        Path path5;
        Path path6;
        Path path7;
        Path path8;
        Path path9;
        Path path10;
        Path path11;
        ox9 ox9Var;
        ox9 ox9Var2;
        float f;
        switch (this.a) {
            case 0:
                float[] fArr = ((s) this.b).Y1;
                if (view != ((s) this.b).I || view.getWidth() <= 0) {
                    if (fArr != null && view.getWidth() != 0) {
                        s sVar = (s) this.b;
                        if (view == sVar.J) {
                            path = sVar.Z1;
                            rx9.c(path, fArr, (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop(), view.getWidth() / 2.0f);
                            canvas.save();
                            path2 = ((s) this.b).Z1;
                            canvas.clipPath(path2);
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                    }
                    return super.drawChild(canvas, view, j);
                }
                boolean X = ((s) this.b).X();
                if (X && (ox9Var2 = ((s) this.b).V) != null && ox9Var2.j0 && ox9Var2.l0 == 5) {
                    return super.drawChild(canvas, view, j);
                }
                if (!X && (ox9Var = ((s) this.b).V) != null && ox9Var.q()) {
                    return super.drawChild(canvas, view, j);
                }
                if (!X && ((s) this.b).u()) {
                    return super.drawChild(canvas, view, j);
                }
                float width = view.getWidth();
                float height = view.getHeight();
                float left = view.getLeft();
                float top = view.getTop();
                if (X) {
                    fArr = null;
                }
                path3 = ((s) this.b).Z1;
                path3.rewind();
                s sVar2 = (s) this.b;
                if (fArr != null) {
                    path11 = sVar2.Z1;
                    float f2 = width / 2.0f;
                    rx9.c(path11, fArr, left + f2, (height / 2.0f) + top, f2);
                } else {
                    path4 = sVar2.Z1;
                    float f3 = width / 2.0f;
                    path4.addCircle(left + f3, (height / 2.0f) + top, f3, Path.Direction.CW);
                }
                if (!X) {
                    s sVar3 = (s) this.b;
                    if ((sVar3.c1 > 0.001f || sVar3.i1 > 0.001f) && sVar3.N1 > 0.0f) {
                        path6 = sVar3.K1;
                        path6.rewind();
                        path7 = ((s) this.b).K1;
                        s sVar4 = (s) this.b;
                        float f4 = (sVar4.L1 * width) + left;
                        float f5 = sVar4.M1;
                        float f6 = sVar4.N1;
                        Path.Direction direction = Path.Direction.CW;
                        path7.addCircle(f4, mq1.g(f6, 0.06f, f5, height, top), f6 * 1.1f * width, direction);
                        path8 = ((s) this.b).K1;
                        s sVar5 = (s) this.b;
                        path8.addCircle((sVar5.L1 * width) + left, (sVar5.M1 * height) + top, (sVar5.N1 * width) + 1.0f, direction);
                        path9 = ((s) this.b).Z1;
                        path10 = ((s) this.b).K1;
                        path9.op(path10, Path.Op.UNION);
                    }
                }
                canvas.save();
                path5 = ((s) this.b).Z1;
                canvas.clipPath(path5);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            case 11:
                lg8 lg8Var = (lg8) this.b;
                hg8 hg8Var = lg8Var.a;
                if (lg8Var.T == null || view != hg8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                if (!lg8Var.U) {
                    return drawChild3;
                }
                lg8Var.T.c(canvas, lg8Var.b, hg8Var.getMeasuredWidth(), hg8Var.getMeasuredHeight(), 1.0f, false);
                uu6 uu6Var = lg8Var.N;
                if (uu6Var == null || uu6Var.N <= 0) {
                    return drawChild3;
                }
                hg8Var.e(canvas);
                return drawChild3;
            case 29:
                msa msaVar = (msa) this.b;
                if (msaVar.h0) {
                    vn7 vn7Var = msaVar.H;
                    f = msaVar.P.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -msaVar.W, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + msaVar.a0, msaVar.e0));
                canvas.translate(f, 0.0f);
                boolean drawChild4 = super.drawChild(canvas, view, j);
                canvas.restoreToCount(save);
                return drawChild4;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                super.onAttachedToWindow();
                nm.i3(((xq6) obj).u0, 500L);
                break;
            case 24:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((l8a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.H();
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
            case 24:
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
            case 6:
                super.onDetachedFromWindow();
                nm.r(((xq6) obj).u0);
                break;
            case 24:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((l8a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.J();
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
            case 2:
                y26 y26Var = (y26) obj;
                Drawable drawable = y26Var.k1;
                drawable.setBounds(0, y26Var.t1 - y26Var.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 13:
                ei8 ei8Var = (ei8) obj;
                Rect rect = ei8Var.J0;
                Rect rect2 = ei8Var.I0;
                Paint paint = ei8Var.K0;
                uua uuaVar = ei8Var.A0;
                Bitmap bitmap = ei8Var.F0;
                if (ei8Var.E0 != null) {
                    canvas.save();
                    float e = ei8Var.z0.e(ei8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, uuaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, rh4.h(1.0f, e, 4.0f * e, 0.25f));
                    float e2 = ei8Var.D0.e(ei8Var.C0);
                    if (!ei8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r6.getWidth() / 2.0f, r6.getHeight() / 2.0f);
                            canvas.rotate(ei8Var.B0);
                            float max = Math.max(uuaVar.a / bitmap.getWidth(), uuaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (ei8Var.M0 != null) {
                                canvas.rotate(-ei8Var.getOrientation());
                                int contentWidth = ei8Var.getContentWidth();
                                int contentHeight = ei8Var.getContentHeight();
                                if (((ei8Var.getOrientation() + ei8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = ei8Var.getContentHeight();
                                    contentHeight = ei8Var.getContentWidth();
                                }
                                nu6 nu6Var = ei8Var.M0;
                                float f = nu6Var.e;
                                float f2 = nu6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = ei8Var.M0.c;
                                canvas.scale(f5, f5);
                                nu6 nu6Var2 = ei8Var.M0;
                                canvas.translate(nu6Var2.a * f3, nu6Var2.b * f4);
                                canvas.rotate(ei8Var.M0.d + r4.k);
                                if (ei8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(ei8Var.getOrientation());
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
            case 28:
                rra rraVar = (rra) obj;
                Drawable drawable2 = rraVar.m1;
                drawable2.setBounds(0, rraVar.o1 - rraVar.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable2.draw(canvas);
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
            case 10:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(ki6.G(((eg8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            case 11:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
            case 12:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(ki6.G(((sh8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
            case 2:
                y26 y26Var = (y26) obj;
                if (motionEvent.getAction() != 0 || y26Var.t1 == 0 || motionEvent.getY() >= y26Var.t1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                y26Var.dismiss();
                return true;
            case 15:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 28:
                rra rraVar = (rra) obj;
                if (motionEvent.getAction() != 0 || rraVar.o1 == 0 || motionEvent.getY() >= rraVar.o1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                rraVar.dismiss();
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
                ((y26) obj).D0();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                po6 po6Var = (po6) obj;
                for (fva fvaVar : po6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fvaVar.getLayoutParams();
                    int M = nm.M(16.0f) + getHeight();
                    if (!fvaVar.a() && po6Var.c.getVisibility() == 0) {
                        M += nm.M(230.0f);
                    }
                    fvaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                dq6 dq6Var = (dq6) obj;
                dq6Var.t0();
                dq6Var.r0();
                dq6Var.n0();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                q2a q2aVar = (q2a) obj;
                sx5 sx5Var = q2aVar.s;
                zua zuaVar = q2aVar.w;
                Drawable drawable = q2aVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (q2aVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = q2aVar.L;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = q2aVar.M;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (q2aVar.P) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = nm.M(8.0f);
                            ViewGroup viewGroup = q2aVar.H;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(nm.M(6.0f));
                                q2aVar.y.setX(Math.min(zuaVar.getWidth() - q2aVar.y.getWidth(), f4 - nm.M(10.0f)) - zuaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - nm.M(6.0f));
                                f = 16.0f;
                                q2aVar.y.setX(Math.max(nm.M(8.0f), (nm.M(4.0f) + f5) - q2aVar.y.getMeasuredWidth()) - zuaVar.getX());
                                z2 = true;
                            }
                            float x = q2aVar.y.getX();
                            q2aVar.K = z2 ? ((x + q2aVar.y.getWidth()) - nm.M(6.0f)) - f5 : (x + nm.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (q2aVar.J != null ? nm.M(21.0f) : 0);
                        float measuredHeight = q2aVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = sx5Var.getMeasuredHeight() - nm.M(f);
                        ViewGroup viewGroup2 = q2aVar.H;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - nm.M(6.0f));
                            q2aVar.y.setY(((f8 - nm.M(4.0f)) - q2aVar.y.getMeasuredHeight()) - zuaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(nm.M(6.0f));
                            q2aVar.y.setY(Math.min((sx5Var.getHeight() - q2aVar.y.getMeasuredHeight()) - nm.M(f), M3) - zuaVar.getY());
                        }
                        g16 g16Var = q2aVar.x;
                        g16Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g16Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        break;
                    }
                }
                break;
            case 22:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                int systemWindowInsetLeft = windowInsets != null ? windowInsets.getSystemWindowInsetLeft() : 0;
                u6a u6aVar = secretMediaViewer.e;
                u6aVar.layout(systemWindowInsetLeft, 0, u6aVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
                if (z) {
                    if (secretMediaViewer.M0 == null) {
                        secretMediaViewer.A0 = 1.0f;
                        secretMediaViewer.y0 = 0.0f;
                        secretMediaViewer.z0 = 0.0f;
                    }
                    secretMediaViewer.o(secretMediaViewer.A0);
                    break;
                }
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((n6a) obj).d();
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                l8a l8aVar = (l8a) obj;
                Context context = l8aVar.getContext();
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
                    Bitmap bitmap = l8aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || l8aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        l8aVar.f();
                        break;
                    }
                }
                break;
            case 28:
                super.onLayout(z, i, i2, i3, i4);
                ((rra) obj).A0();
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
                ((kz5) obj).x = nm.M((nm.S1() || View.MeasureSpec.getSize(i2) > View.MeasureSpec.getSize(i)) ? 144.0f : 78.0f);
                super.onMeasure(i, i2);
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i2) - nm.m;
                y26 y26Var = (y26) obj;
                TextView textView = y26Var.q1;
                measureChildWithMargins(textView, i, 0, i2, 0);
                int measuredHeight2 = textView.getMeasuredHeight();
                ov ovVar = y26Var.o1;
                ((FrameLayout.LayoutParams) ovVar.getLayoutParams()).topMargin = nm.M(65.0f) + measuredHeight2;
                getMeasuredWidth();
                int v = g59.v(55.0f, g59.x(58.0f, y26Var.r1.size(), nm.M(80.0f)) + y26Var.u0, measuredHeight2);
                int i4 = size / 5;
                int i5 = v < i4 * 3 ? size - v : i4 << 1;
                if (ovVar.getPaddingTop() != i5) {
                    y26Var.s1 = true;
                    ovVar.setPadding(0, i5, 0, 0);
                    y26Var.s1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                po6 po6Var = (po6) obj;
                for (fva fvaVar : po6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fvaVar.getLayoutParams();
                    int M = nm.M(16.0f) + (measuredHeight3 - marginLayoutParams.topMargin);
                    if (!fvaVar.a() && po6Var.c.getVisibility() == 0) {
                        M += nm.M(230.0f);
                    }
                    fvaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 8:
                st7 st7Var = (st7) obj;
                int R0 = st7Var.R0();
                int i6 = 0;
                while (true) {
                    ot7[] ot7VarArr = st7Var.b;
                    if (i6 >= ot7VarArr.length) {
                        st7Var.m2();
                        it7 it7Var = st7Var.O;
                        if (it7Var != null && it7Var.getLayoutParams().height != nm.M(8.0f) + R0) {
                            st7Var.O.getLayoutParams().height = nm.M(8.0f) + R0;
                            st7Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        ot7 ot7Var = ot7VarArr[i6];
                        int M2 = nm.M(48.0f) + (i6 == 2 ? st7Var.U0() : st7Var.R0() - nm.M(9.0f));
                        nt7 nt7Var = ot7Var.h;
                        if (nt7Var != null && nt7Var.getPaddingTop() != M2) {
                            nt7 nt7Var2 = ot7Var.h;
                            nt7Var2.setPadding(0, M2, 0, nt7Var2.getPaddingBottom());
                        }
                        ht7 ht7Var = ot7Var.j;
                        if (ht7Var != null) {
                            ht7Var.setIndicatorTop(M2);
                        }
                        i6++;
                    }
                }
                break;
            case 9:
                uc8 uc8Var = (uc8) obj;
                FrameLayout frameLayout = uc8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) uc8Var.P.getLayoutParams()).topMargin = nm.m;
                }
                super.onMeasure(i, i2);
                break;
            case 16:
                lt8 lt8Var = (lt8) obj;
                if (lt8Var.L0) {
                    lt8Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    lt8Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 17:
                super.onMeasure(i, i2);
                xt8 xt8Var = (xt8) ((vc) obj).d;
                yc4 yc4Var = xt8Var.l2;
                if (yc4Var == null) {
                    View view = xt8Var.v2;
                    if (view == null) {
                        f = 0.0f;
                        xt8Var.k2.setTranslationY(f - (r12.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = xt8Var.v2.getMeasuredHeight();
                    }
                } else {
                    top = yc4Var.getTop();
                    measuredHeight = xt8Var.l2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                xt8Var.k2.setTranslationY(f - (r12.getMeasuredHeight() / 2.0f));
            case 19:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                break;
            case 22:
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                if (windowInsets != null) {
                    if (nm.y) {
                        int i7 = nm.q.y;
                        if (size3 > i7) {
                            size3 = i7;
                        }
                        size3 += nm.m;
                    }
                    size3 -= windowInsets.getSystemWindowInsetBottom();
                    size2 -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i8 = nm.q.y;
                    if (size3 > i8) {
                        size3 = i8;
                    }
                }
                setMeasuredDimension(size2, size3);
                WindowInsets windowInsets2 = secretMediaViewer.i0;
                if (windowInsets2 != null) {
                    size2 -= windowInsets2.getSystemWindowInsetLeft();
                }
                secretMediaViewer.e.measure(View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30));
                break;
            case 24:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 28:
                rra rraVar = (rra) obj;
                sc8 sc8Var = rraVar.k1;
                int size4 = View.MeasureSpec.getSize(i2) - nm.m;
                getMeasuredWidth();
                int x = g59.x(54.0f, ek6.g(), g59.v(56.0f, nm.M(56.0f), 1));
                int i9 = size4 / 5;
                if (x < i9 * 3) {
                    i3 = nm.M(8.0f);
                } else {
                    i3 = i9 << 1;
                    if (x < size4) {
                        i3 -= size4 - x;
                    }
                }
                if (sc8Var.getPaddingTop() != i3) {
                    rraVar.p1 = true;
                    sc8Var.setPadding(0, i3, 0, nm.M(8.0f));
                    rraVar.p1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(x, size4), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 21:
                super.onSizeChanged(i, i2, i3, i4);
                q2a q2aVar = (q2a) this.b;
                vm0.d(q2aVar.h, q2aVar.s);
                ViewGroup viewGroup = q2aVar.H;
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
            case 2:
                return !((y26) obj).L && super.onTouchEvent(motionEvent);
            case 15:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 18:
                ((hhf) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 25:
                dga dgaVar = (dga) obj;
                View contentView = dgaVar.getContentView();
                int[] iArr = new int[2];
                contentView.getLocationInWindow(iArr);
                iArr[0] = iArr[0] + dgaVar.F;
                iArr[1] = iArr[1] + dgaVar.G;
                getLocationInWindow(new int[2]);
                if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
                    if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                        if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                            motionEvent.offsetLocation(r4[0] - iArr[0], (nm.m + r4[1]) - iArr[1]);
                            return contentView.dispatchTouchEvent(motionEvent);
                        }
                    }
                }
                if (dgaVar.B || dgaVar.E) {
                    return true;
                }
                dgaVar.E = true;
                dgaVar.l(new xxa[0]);
                return true;
            case 28:
                return !((rra) obj).L && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        switch (this.a) {
            case 15:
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
            case 2:
                if (!((y26) obj).s1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                kf9 kf9Var = (kf9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(kf9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(kf9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, kf9Var.f1.getMeasuredWidth(), kf9Var.f1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 28:
                if (!((rra) obj).p1) {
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
            case 19:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                break;
            case 27:
                super.setScaleX(f);
                ((zja) obj).x0();
                break;
            default:
                super.setScaleX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 14:
                super.setTranslationY(f);
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.I0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx5(ei8 ei8Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = ei8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sx5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}

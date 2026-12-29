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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tx5 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx5(fua fuaVar, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = fuaVar;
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
        pd2 pd2Var;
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
                Matrix matrix = sVar.G1;
                RectF rectF = sVar.F1;
                Paint paint = sVar.H1;
                sx5 sx5Var = sVar.J;
                Bitmap bitmap = sVar.w1;
                if (bitmap != null && sx5Var != null) {
                    float min = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - sVar.x1) / 170.0f);
                    if (min < 1.0f) {
                        float f3 = min * min;
                        float f4 = 1.0f - (0.4f * f3);
                        float width = sx5Var.getWidth();
                        float height = sx5Var.getHeight();
                        float left = (sVar.y1 * width) + sx5Var.getLeft();
                        float top = (sVar.z1 * height) + sx5Var.getTop();
                        float f5 = sVar.A1 * width * f4;
                        rectF.set(left - f5, top - f5, left + f5, f5 + top);
                        paint.setAlpha((int) ((1.0f - f3) * 255.0f));
                        matrix.setRectToRect(sVar.E1, rectF, Matrix.ScaleToFit.FILL);
                        paint.getShader().setLocalMatrix(matrix);
                        canvas3.drawCircle(((sVar.B1 - sVar.y1) * width * f4) + left, ((sVar.C1 - sVar.z1) * height * f4) + top, h50.y(sVar.D1, width, f4, 0.5f), paint);
                        sVar.I.postInvalidateOnAnimation();
                        break;
                    } else {
                        sVar.w1 = null;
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
                yq6 yq6Var = (yq6) obj;
                int i5 = yle.U6;
                int themedColor = yq6Var.getThemedColor(i5);
                int i6 = yle.X5;
                int themedColor2 = yq6Var.getThemedColor(i6);
                cjf cjfVar = yq6Var.c;
                int f6 = so2.f(cjfVar != null ? cjfVar.p(yq6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = yq6Var.T;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), yle.k0(f6));
                }
                if (yq6Var.U != 0) {
                    canvas.drawRect(getWidth() - yq6Var.U, 0.0f, getWidth(), getHeight(), yle.k0(f6));
                }
                super.dispatchDraw(canvas);
                yq6Var.l0();
                a75 a75Var = yq6Var.Z;
                int themedColor3 = yq6Var.getThemedColor(i5);
                int themedColor4 = yq6Var.getThemedColor(i6);
                cjf cjfVar2 = yq6Var.c;
                a75Var.a(so2.f(cjfVar2 != null ? cjfVar2.p(yq6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                vq6 vq6Var = yq6Var.O;
                if (vq6Var != null) {
                    vq6Var.invalidate();
                    break;
                }
                break;
            case 21:
                l4a l4aVar = (l4a) obj;
                if (l4aVar.r <= 0.0f || l4aVar.e == null) {
                    canvas2 = canvas;
                } else {
                    l4aVar.f.reset();
                    float width2 = getWidth() / l4aVar.c.getWidth();
                    l4aVar.f.postScale(width2, width2);
                    l4aVar.d.setLocalMatrix(l4aVar.f);
                    l4aVar.e.setAlpha((int) (l4aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), l4aVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = l4aVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (l4aVar.r * 255.0f));
                    canvas2.save();
                    float f7 = l4aVar.L;
                    float f8 = l4aVar.K;
                    float f9 = l4aVar.r;
                    canvas2.translate((f8 * f9) + f7, (0.0f * f9) + l4aVar.M);
                    float V1 = nm.V1(nm.V1(Math.min(l4aVar.N, l4aVar.O), Math.max(l4aVar.N, l4aVar.O), 0.75f), 1.0f, l4aVar.r);
                    canvas2.scale(V1, V1, ((l4aVar.I.getBounds().width() / 2.0f) * l4aVar.N) + (-l4aVar.L) + l4aVar.I.getBounds().left, ((l4aVar.I.getBounds().height() / 2.0f) * l4aVar.O) + (-l4aVar.M) + l4aVar.I.getBounds().top);
                    in0 in0Var = l4aVar.J;
                    if (in0Var != null) {
                        in0Var.setAlpha((int) (l4aVar.r * 255.0f));
                        l4aVar.J.draw(canvas2);
                    }
                    l4aVar.I.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 23:
                i8a i8aVar = (i8a) obj;
                if (i8aVar.s > 0.0f && i8aVar.n != null) {
                    i8aVar.r.reset();
                    float width3 = getWidth() / i8aVar.f.getWidth();
                    i8aVar.r.postScale(width3, width3);
                    i8aVar.h.setLocalMatrix(i8aVar.r);
                    i8aVar.n.setAlpha((int) (i8aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), i8aVar.n);
                }
                if (i8aVar.b0 && (pd2Var = i8aVar.S) != null) {
                    pd2Var.setVisibility(4);
                    i8aVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 24:
                gaa gaaVar = (gaa) obj;
                ImageReceiver imageReceiver2 = gaaVar.b;
                Rect rect = gaaVar.e;
                qba qbaVar = gaaVar.T;
                aba abaVar = gaaVar.a;
                if (gaaVar.n != null && gaaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    gaaVar.r.setAlpha((int) (gaaVar.M * 255.0f));
                    canvas3.drawBitmap(gaaVar.n, 0.0f, 0.0f, gaaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (abaVar != null) {
                    Drawable drawable2 = abaVar.H;
                    if (drawable2 != null) {
                        if (gaaVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(so2.f(gaaVar.M, qbaVar.r1, qbaVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(qbaVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - gaaVar.M) * f));
                        RectF rectF2 = nm.P;
                        rectF2.set(rect);
                        float f10 = abaVar.P;
                        float max = (f10 != 0.0f || abaVar.U > 0.0f) ? (((1.0f - Math.max(abaVar.U * 0.8f, f10)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = nm.Q;
                        rect2.set((int) (rectF2.centerX() - ((rectF2.width() / f2) * max)), (int) (rectF2.centerY() - ((rectF2.height() / f2) * max)), (int) (((rectF2.width() / f2) * max) + rectF2.centerX()), (int) (((rectF2.height() / f2) * max) + rectF2.centerY()));
                        float f11 = 1.0f - ((1.0f - gaaVar.M) * (1.0f - abaVar.Q));
                        canvas3.save();
                        if (f11 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f11, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f11) * (1.0f - ((abaVar.R * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (gaaVar.M * nm.M(45.0f)) + gaaVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = abaVar.R;
                        if (i8 == 0) {
                            rect2.offset(nm.M(f11 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(nm.M(f11 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-nm.M(f11 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(nm.M(f11 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - gaaVar.M) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (qbaVar.e0.getX() + qbaVar.s0.getX() + gaaVar.H), qbaVar.e0.getY() + ((int) qbaVar.s0.getY()) + gaaVar.I);
                        qbaVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (abaVar.r && (imageReceiver = abaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - gaaVar.M);
                        abaVar.f.h0(rect);
                        abaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(gaaVar.M);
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
                    for (ue4 ue4Var : ((xu7) this.b).c0) {
                        ue4Var.a.e();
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
                for (ue4 ue4Var : ((xu7) obj).c0) {
                    ue4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 26:
                ly1 ly1Var = (ly1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && ly1Var.isShowing()) {
                    ly1Var.dismiss();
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
                ((l4a) obj).onBackPressed();
                return true;
            case 22:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 23:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((i8a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                gu6 gu6Var = (gu6) obj;
                fu6 fu6Var = gu6Var.V;
                return (fu6Var == null || !fu6Var.u0()) ? super.dispatchTouchEvent(motionEvent) : gu6Var.V.K(motionEvent);
            case 8:
                xu7 xu7Var = (xu7) obj;
                for (ue4 ue4Var : xu7Var.c0) {
                    ue4Var.a.e();
                }
                xu7Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 29:
                fua fuaVar = (fua) obj;
                if (motionEvent.getActionMasked() != 0 || (!fuaVar.h0 && motionEvent.getY() < fuaVar.e0)) {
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
        iz9 iz9Var;
        iz9 iz9Var2;
        float f;
        switch (this.a) {
            case 0:
                float[] fArr = ((s) this.b).Z1;
                if (view != ((s) this.b).J || view.getWidth() <= 0) {
                    if (fArr != null && view.getWidth() != 0) {
                        s sVar = (s) this.b;
                        if (view == sVar.K) {
                            path = sVar.a2;
                            lz9.c(path, fArr, (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop(), view.getWidth() / 2.0f);
                            canvas.save();
                            path2 = ((s) this.b).a2;
                            canvas.clipPath(path2);
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                    }
                    return super.drawChild(canvas, view, j);
                }
                boolean X = ((s) this.b).X();
                if (X && (iz9Var2 = ((s) this.b).W) != null && iz9Var2.j0 && iz9Var2.l0 == 5) {
                    return super.drawChild(canvas, view, j);
                }
                if (!X && (iz9Var = ((s) this.b).W) != null && iz9Var.q()) {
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
                path3 = ((s) this.b).a2;
                path3.rewind();
                s sVar2 = (s) this.b;
                if (fArr != null) {
                    path11 = sVar2.a2;
                    float f2 = width / 2.0f;
                    lz9.c(path11, fArr, left + f2, (height / 2.0f) + top, f2);
                } else {
                    path4 = sVar2.a2;
                    float f3 = width / 2.0f;
                    path4.addCircle(left + f3, (height / 2.0f) + top, f3, Path.Direction.CW);
                }
                if (!X) {
                    s sVar3 = (s) this.b;
                    if ((sVar3.d1 > 0.001f || sVar3.j1 > 0.001f) && sVar3.O1 > 0.0f) {
                        path6 = sVar3.L1;
                        path6.rewind();
                        path7 = ((s) this.b).L1;
                        s sVar4 = (s) this.b;
                        float f4 = (sVar4.M1 * width) + left;
                        float f5 = sVar4.N1;
                        float f6 = sVar4.O1;
                        Path.Direction direction = Path.Direction.CW;
                        path7.addCircle(f4, oq1.g(f6, 0.06f, f5, height, top), f6 * 1.1f * width, direction);
                        path8 = ((s) this.b).L1;
                        s sVar5 = (s) this.b;
                        path8.addCircle((sVar5.M1 * width) + left, (sVar5.N1 * height) + top, (sVar5.O1 * width) + 1.0f, direction);
                        path9 = ((s) this.b).a2;
                        path10 = ((s) this.b).L1;
                        path9.op(path10, Path.Op.UNION);
                    }
                }
                canvas.save();
                path5 = ((s) this.b).a2;
                canvas.clipPath(path5);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            case 11:
                ei8 ei8Var = (ei8) this.b;
                ai8 ai8Var = ei8Var.a;
                if (ei8Var.T == null || view != ai8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                if (!ei8Var.U) {
                    return drawChild3;
                }
                ei8Var.T.c(canvas, ei8Var.b, ai8Var.getMeasuredWidth(), ai8Var.getMeasuredHeight(), 1.0f, false);
                bw6 bw6Var = ei8Var.N;
                if (bw6Var == null || bw6Var.N <= 0) {
                    return drawChild3;
                }
                ai8Var.e(canvas);
                return drawChild3;
            case 29:
                fua fuaVar = (fua) this.b;
                if (fuaVar.h0) {
                    ap7 ap7Var = fuaVar.H;
                    f = fuaVar.P.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -fuaVar.W, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + fuaVar.a0, fuaVar.e0));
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
                nm.i3(((sr6) obj).u0, 500L);
                break;
            case 24:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((gaa) obj).b;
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
                nm.r(((sr6) obj).u0);
                break;
            case 24:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((gaa) obj).b;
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
                z26 z26Var = (z26) obj;
                Drawable drawable = z26Var.k1;
                drawable.setBounds(0, z26Var.t1 - z26Var.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 13:
                wj8 wj8Var = (wj8) obj;
                Rect rect = wj8Var.J0;
                Rect rect2 = wj8Var.I0;
                Paint paint = wj8Var.K0;
                owa owaVar = wj8Var.A0;
                Bitmap bitmap = wj8Var.F0;
                if (wj8Var.E0 != null) {
                    canvas.save();
                    float e = wj8Var.z0.e(wj8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, owaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, sh4.h(1.0f, e, 4.0f * e, 0.25f));
                    float e2 = wj8Var.D0.e(wj8Var.C0);
                    if (!wj8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r6.getWidth() / 2.0f, r6.getHeight() / 2.0f);
                            canvas.rotate(wj8Var.B0);
                            float max = Math.max(owaVar.a / bitmap.getWidth(), owaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (wj8Var.M0 != null) {
                                canvas.rotate(-wj8Var.getOrientation());
                                int contentWidth = wj8Var.getContentWidth();
                                int contentHeight = wj8Var.getContentHeight();
                                if (((wj8Var.getOrientation() + wj8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = wj8Var.getContentHeight();
                                    contentHeight = wj8Var.getContentWidth();
                                }
                                tv6 tv6Var = wj8Var.M0;
                                float f = tv6Var.e;
                                float f2 = tv6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = wj8Var.M0.c;
                                canvas.scale(f5, f5);
                                tv6 tv6Var2 = wj8Var.M0;
                                canvas.translate(tv6Var2.a * f3, tv6Var2.b * f4);
                                canvas.rotate(wj8Var.M0.d + r4.k);
                                if (wj8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(wj8Var.getOrientation());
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
                kta ktaVar = (kta) obj;
                Drawable drawable2 = ktaVar.m1;
                drawable2.setBounds(0, ktaVar.o1 - ktaVar.u0, getMeasuredWidth(), getMeasuredHeight());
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
                accessibilityNodeInfo.setText(fj6.G(((wh8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(fj6.G(((kj8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                z26 z26Var = (z26) obj;
                if (motionEvent.getAction() != 0 || z26Var.t1 == 0 || motionEvent.getY() >= z26Var.t1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                z26Var.dismiss();
                return true;
            case 15:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 28:
                kta ktaVar = (kta) obj;
                if (motionEvent.getAction() != 0 || ktaVar.o1 == 0 || motionEvent.getY() >= ktaVar.o1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                ktaVar.dismiss();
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
                ((z26) obj).D0();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                kp6 kp6Var = (kp6) obj;
                for (axa axaVar : kp6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) axaVar.getLayoutParams();
                    int M = nm.M(16.0f) + getHeight();
                    if (!axaVar.a() && kp6Var.c.getVisibility() == 0) {
                        M += nm.M(230.0f);
                    }
                    axaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                yq6 yq6Var = (yq6) obj;
                yq6Var.t0();
                yq6Var.r0();
                yq6Var.n0();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                l4a l4aVar = (l4a) obj;
                tx5 tx5Var = l4aVar.s;
                uwa uwaVar = l4aVar.w;
                Drawable drawable = l4aVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (l4aVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = l4aVar.L;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = l4aVar.M;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (l4aVar.P) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = nm.M(8.0f);
                            ViewGroup viewGroup = l4aVar.H;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(nm.M(6.0f));
                                l4aVar.y.setX(Math.min(uwaVar.getWidth() - l4aVar.y.getWidth(), f4 - nm.M(10.0f)) - uwaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - nm.M(6.0f));
                                f = 16.0f;
                                l4aVar.y.setX(Math.max(nm.M(8.0f), (nm.M(4.0f) + f5) - l4aVar.y.getMeasuredWidth()) - uwaVar.getX());
                                z2 = true;
                            }
                            float x = l4aVar.y.getX();
                            l4aVar.K = z2 ? ((x + l4aVar.y.getWidth()) - nm.M(6.0f)) - f5 : (x + nm.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (l4aVar.J != null ? nm.M(21.0f) : 0);
                        float measuredHeight = l4aVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = tx5Var.getMeasuredHeight() - nm.M(f);
                        ViewGroup viewGroup2 = l4aVar.H;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - nm.M(6.0f));
                            l4aVar.y.setY(((f8 - nm.M(4.0f)) - l4aVar.y.getMeasuredHeight()) - uwaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(nm.M(6.0f));
                            l4aVar.y.setY(Math.min((tx5Var.getHeight() - l4aVar.y.getMeasuredHeight()) - nm.M(f), M3) - uwaVar.getY());
                        }
                        h16 h16Var = l4aVar.x;
                        h16Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = h16Var.K;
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
                p8a p8aVar = secretMediaViewer.e;
                p8aVar.layout(systemWindowInsetLeft, 0, p8aVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
                ((i8a) obj).d();
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                gaa gaaVar = (gaa) obj;
                Context context = gaaVar.getContext();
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
                    Bitmap bitmap = gaaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || gaaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        gaaVar.f();
                        break;
                    }
                }
                break;
            case 28:
                super.onLayout(z, i, i2, i3, i4);
                ((kta) obj).A0();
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
                ((mz5) obj).x = nm.M((nm.S1() || View.MeasureSpec.getSize(i2) > View.MeasureSpec.getSize(i)) ? 144.0f : 78.0f);
                super.onMeasure(i, i2);
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i2) - nm.m;
                z26 z26Var = (z26) obj;
                TextView textView = z26Var.q1;
                measureChildWithMargins(textView, i, 0, i2, 0);
                int measuredHeight2 = textView.getMeasuredHeight();
                ov ovVar = z26Var.o1;
                ((FrameLayout.LayoutParams) ovVar.getLayoutParams()).topMargin = nm.M(65.0f) + measuredHeight2;
                getMeasuredWidth();
                int v = y69.v(55.0f, y69.x(58.0f, z26Var.r1.size(), nm.M(80.0f)) + z26Var.u0, measuredHeight2);
                int i4 = size / 5;
                int i5 = v < i4 * 3 ? size - v : i4 << 1;
                if (ovVar.getPaddingTop() != i5) {
                    z26Var.s1 = true;
                    ovVar.setPadding(0, i5, 0, 0);
                    z26Var.s1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                kp6 kp6Var = (kp6) obj;
                for (axa axaVar : kp6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) axaVar.getLayoutParams();
                    int M = nm.M(16.0f) + (measuredHeight3 - marginLayoutParams.topMargin);
                    if (!axaVar.a() && kp6Var.c.getVisibility() == 0) {
                        M += nm.M(230.0f);
                    }
                    axaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 8:
                xu7 xu7Var = (xu7) obj;
                int R0 = xu7Var.R0();
                int i6 = 0;
                while (true) {
                    tu7[] tu7VarArr = xu7Var.b;
                    if (i6 >= tu7VarArr.length) {
                        xu7Var.m2();
                        nu7 nu7Var = xu7Var.O;
                        if (nu7Var != null && nu7Var.getLayoutParams().height != nm.M(8.0f) + R0) {
                            xu7Var.O.getLayoutParams().height = nm.M(8.0f) + R0;
                            xu7Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        tu7 tu7Var = tu7VarArr[i6];
                        int M2 = nm.M(48.0f) + (i6 == 2 ? xu7Var.U0() : xu7Var.R0() - nm.M(9.0f));
                        su7 su7Var = tu7Var.h;
                        if (su7Var != null && su7Var.getPaddingTop() != M2) {
                            su7 su7Var2 = tu7Var.h;
                            su7Var2.setPadding(0, M2, 0, su7Var2.getPaddingBottom());
                        }
                        mu7 mu7Var = tu7Var.j;
                        if (mu7Var != null) {
                            mu7Var.setIndicatorTop(M2);
                        }
                        i6++;
                    }
                }
                break;
            case 9:
                ne8 ne8Var = (ne8) obj;
                FrameLayout frameLayout = ne8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) ne8Var.P.getLayoutParams()).topMargin = nm.m;
                }
                super.onMeasure(i, i2);
                break;
            case 16:
                dv8 dv8Var = (dv8) obj;
                if (dv8Var.L0) {
                    dv8Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    dv8Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 17:
                super.onMeasure(i, i2);
                pv8 pv8Var = (pv8) ((vc) obj).d;
                zc4 zc4Var = pv8Var.l2;
                if (zc4Var == null) {
                    View view = pv8Var.v2;
                    if (view == null) {
                        f = 0.0f;
                        pv8Var.k2.setTranslationY(f - (r12.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = pv8Var.v2.getMeasuredHeight();
                    }
                } else {
                    top = zc4Var.getTop();
                    measuredHeight = pv8Var.l2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                pv8Var.k2.setTranslationY(f - (r12.getMeasuredHeight() / 2.0f));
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
                kta ktaVar = (kta) obj;
                le8 le8Var = ktaVar.k1;
                int size4 = View.MeasureSpec.getSize(i2) - nm.m;
                getMeasuredWidth();
                int x = y69.x(54.0f, zk6.g(), y69.v(56.0f, nm.M(56.0f), 1));
                int i9 = size4 / 5;
                if (x < i9 * 3) {
                    i3 = nm.M(8.0f);
                } else {
                    i3 = i9 << 1;
                    if (x < size4) {
                        i3 -= size4 - x;
                    }
                }
                if (le8Var.getPaddingTop() != i3) {
                    ktaVar.p1 = true;
                    le8Var.setPadding(0, i3, 0, nm.M(8.0f));
                    ktaVar.p1 = false;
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
                l4a l4aVar = (l4a) this.b;
                vm0.d(l4aVar.h, l4aVar.s);
                ViewGroup viewGroup = l4aVar.H;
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
                return !((z26) obj).L && super.onTouchEvent(motionEvent);
            case 15:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 18:
                ((flf) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 25:
                wha whaVar = (wha) obj;
                View contentView = whaVar.getContentView();
                int[] iArr = new int[2];
                contentView.getLocationInWindow(iArr);
                iArr[0] = iArr[0] + whaVar.F;
                iArr[1] = iArr[1] + whaVar.G;
                getLocationInWindow(new int[2]);
                if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
                    if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                        if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                            motionEvent.offsetLocation(r4[0] - iArr[0], (nm.m + r4[1]) - iArr[1]);
                            return contentView.dispatchTouchEvent(motionEvent);
                        }
                    }
                }
                if (whaVar.B || whaVar.E) {
                    return true;
                }
                whaVar.E = true;
                whaVar.l(new sza[0]);
                return true;
            case 28:
                return !((kta) obj).L && super.onTouchEvent(motionEvent);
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
                if (!((z26) obj).s1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                ch9 ch9Var = (ch9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(ch9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ch9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, ch9Var.f1.getMeasuredWidth(), ch9Var.f1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 28:
                if (!((kta) obj).p1) {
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
                ((ula) obj).x0();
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
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.I0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx5(wj8 wj8Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = wj8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tx5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}

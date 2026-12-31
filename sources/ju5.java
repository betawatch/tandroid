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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ju5 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju5(bf8 bf8Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = bf8Var;
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 3:
                Typeface typeface = pm.a;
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
        hc2 hc2Var;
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
                iu5 iu5Var = sVar.J;
                Bitmap bitmap = sVar.w1;
                if (bitmap != null && iu5Var != null) {
                    float min = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - sVar.x1) / 170.0f);
                    if (min < 1.0f) {
                        float f3 = min * min;
                        float f4 = 1.0f - (0.4f * f3);
                        float width = iu5Var.getWidth();
                        float height = iu5Var.getHeight();
                        float left = (sVar.y1 * width) + iu5Var.getLeft();
                        float top = (sVar.z1 * height) + iu5Var.getTop();
                        float f5 = sVar.A1 * width * f4;
                        rectF.set(left - f5, top - f5, left + f5, f5 + top);
                        paint.setAlpha((int) ((1.0f - f3) * 255.0f));
                        matrix.setRectToRect(sVar.E1, rectF, Matrix.ScaleToFit.FILL);
                        paint.getShader().setLocalMatrix(matrix);
                        canvas3.drawCircle(((sVar.B1 - sVar.y1) * width * f4) + left, ((sVar.C1 - sVar.z1) * height * f4) + top, c50.y(sVar.D1, width, f4, 0.5f), paint);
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
                hn6 hn6Var = (hn6) obj;
                int i5 = ave.U6;
                int themedColor = hn6Var.getThemedColor(i5);
                int i6 = ave.X5;
                int themedColor2 = hn6Var.getThemedColor(i6);
                grf grfVar = hn6Var.c;
                int f6 = en2.f(grfVar != null ? grfVar.o(hn6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = hn6Var.T;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), ave.k0(f6));
                }
                if (hn6Var.U != 0) {
                    canvas.drawRect(getWidth() - hn6Var.U, 0.0f, getWidth(), getHeight(), ave.k0(f6));
                }
                super.dispatchDraw(canvas);
                hn6Var.k0();
                g45 g45Var = hn6Var.Z;
                int themedColor3 = hn6Var.getThemedColor(i5);
                int themedColor4 = hn6Var.getThemedColor(i6);
                grf grfVar2 = hn6Var.c;
                g45Var.a(en2.f(grfVar2 != null ? grfVar2.o(hn6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                en6 en6Var = hn6Var.O;
                if (en6Var != null) {
                    en6Var.invalidate();
                    break;
                }
                break;
            case 22:
                ny9 ny9Var = (ny9) obj;
                if (ny9Var.r <= 0.0f || ny9Var.e == null) {
                    canvas2 = canvas;
                } else {
                    ny9Var.f.reset();
                    float width2 = getWidth() / ny9Var.c.getWidth();
                    ny9Var.f.postScale(width2, width2);
                    ny9Var.d.setLocalMatrix(ny9Var.f);
                    ny9Var.e.setAlpha((int) (ny9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ny9Var.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = ny9Var.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (ny9Var.r * 255.0f));
                    canvas2.save();
                    float f7 = ny9Var.L;
                    float f8 = ny9Var.K;
                    float f9 = ny9Var.r;
                    canvas2.translate((f8 * f9) + f7, (0.0f * f9) + ny9Var.M);
                    float V1 = pm.V1(pm.V1(Math.min(ny9Var.N, ny9Var.O), Math.max(ny9Var.N, ny9Var.O), 0.75f), 1.0f, ny9Var.r);
                    canvas2.scale(V1, V1, ((ny9Var.I.getBounds().width() / 2.0f) * ny9Var.N) + (-ny9Var.L) + ny9Var.I.getBounds().left, ((ny9Var.I.getBounds().height() / 2.0f) * ny9Var.O) + (-ny9Var.M) + ny9Var.I.getBounds().top);
                    cn0 cn0Var = ny9Var.J;
                    if (cn0Var != null) {
                        cn0Var.setAlpha((int) (ny9Var.r * 255.0f));
                        ny9Var.J.draw(canvas2);
                    }
                    ny9Var.I.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 24:
                i2a i2aVar = (i2a) obj;
                if (i2aVar.s > 0.0f && i2aVar.n != null) {
                    i2aVar.r.reset();
                    float width3 = getWidth() / i2aVar.f.getWidth();
                    i2aVar.r.postScale(width3, width3);
                    i2aVar.h.setLocalMatrix(i2aVar.r);
                    i2aVar.n.setAlpha((int) (i2aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), i2aVar.n);
                }
                if (i2aVar.b0 && (hc2Var = i2aVar.S) != null) {
                    hc2Var.setVisibility(4);
                    i2aVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 25:
                f4a f4aVar = (f4a) obj;
                ImageReceiver imageReceiver2 = f4aVar.b;
                Rect rect = f4aVar.e;
                q5a q5aVar = f4aVar.T;
                z4a z4aVar = f4aVar.a;
                if (f4aVar.n != null && f4aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    f4aVar.r.setAlpha((int) (f4aVar.M * 255.0f));
                    canvas3.drawBitmap(f4aVar.n, 0.0f, 0.0f, f4aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (z4aVar != null) {
                    Drawable drawable2 = z4aVar.H;
                    if (drawable2 != null) {
                        if (f4aVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(en2.f(f4aVar.M, q5aVar.r1, q5aVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(q5aVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - f4aVar.M) * f));
                        RectF rectF2 = pm.P;
                        rectF2.set(rect);
                        float f10 = z4aVar.P;
                        float max = (f10 != 0.0f || z4aVar.U > 0.0f) ? (((1.0f - Math.max(z4aVar.U * 0.8f, f10)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = pm.Q;
                        rect2.set((int) (rectF2.centerX() - ((rectF2.width() / f2) * max)), (int) (rectF2.centerY() - ((rectF2.height() / f2) * max)), (int) (((rectF2.width() / f2) * max) + rectF2.centerX()), (int) (((rectF2.height() / f2) * max) + rectF2.centerY()));
                        float f11 = 1.0f - ((1.0f - f4aVar.M) * (1.0f - z4aVar.Q));
                        canvas3.save();
                        if (f11 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f11, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f11) * (1.0f - ((z4aVar.R * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (f4aVar.M * pm.M(45.0f)) + f4aVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = z4aVar.R;
                        if (i8 == 0) {
                            rect2.offset(pm.M(f11 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(pm.M(f11 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-pm.M(f11 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(pm.M(f11 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - f4aVar.M) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (q5aVar.e0.getX() + q5aVar.s0.getX() + f4aVar.H), q5aVar.e0.getY() + ((int) q5aVar.s0.getY()) + f4aVar.I);
                        q5aVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (z4aVar.r && (imageReceiver = z4aVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - f4aVar.M);
                        z4aVar.f.h0(rect);
                        z4aVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(f4aVar.M);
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
                    for (mo6 mo6Var : ((rq7) this.b).c0) {
                        ((ad4) mo6Var.c).e();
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
                for (mo6 mo6Var : ((rq7) obj).c0) {
                    ((ad4) mo6Var.c).e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 27:
                kx1 kx1Var = (kx1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && kx1Var.isShowing()) {
                    kx1Var.dismiss();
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
            case 22:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((ny9) obj).onBackPressed();
                return true;
            case 23:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 24:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((i2a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                jq6 jq6Var = (jq6) obj;
                iq6 iq6Var = jq6Var.V;
                return (iq6Var == null || !iq6Var.u0()) ? super.dispatchTouchEvent(motionEvent) : jq6Var.V.K(motionEvent);
            case 8:
                rq7 rq7Var = (rq7) obj;
                for (mo6 mo6Var : rq7Var.c0) {
                    ((ad4) mo6Var.c).e();
                }
                rq7Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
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
        kt9 kt9Var;
        kt9 kt9Var2;
        switch (this.a) {
            case 0:
                float[] fArr = ((s) this.b).Z1;
                if (view != ((s) this.b).J || view.getWidth() <= 0) {
                    if (fArr != null && view.getWidth() != 0) {
                        s sVar = (s) this.b;
                        if (view == sVar.K) {
                            path = sVar.a2;
                            nt9.c(path, fArr, (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop(), view.getWidth() / 2.0f);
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
                if (X && (kt9Var2 = ((s) this.b).W) != null && kt9Var2.j0 && kt9Var2.l0 == 5) {
                    return super.drawChild(canvas, view, j);
                }
                if (!X && (kt9Var = ((s) this.b).W) != null && kt9Var.q()) {
                    return super.drawChild(canvas, view, j);
                }
                if (!X && ((s) this.b).u()) {
                    return super.drawChild(canvas, view, j);
                }
                float width = view.getWidth();
                float height = view.getHeight();
                float left = view.getLeft();
                float top = view.getTop();
                float[] fArr2 = X ? null : fArr;
                path3 = ((s) this.b).a2;
                path3.rewind();
                s sVar2 = (s) this.b;
                if (fArr2 != null) {
                    path11 = sVar2.a2;
                    float f = width / 2.0f;
                    nt9.c(path11, fArr2, left + f, (height / 2.0f) + top, f);
                } else {
                    path4 = sVar2.a2;
                    float f2 = width / 2.0f;
                    path4.addCircle(left + f2, (height / 2.0f) + top, f2, Path.Direction.CW);
                }
                if (!X) {
                    s sVar3 = (s) this.b;
                    if ((sVar3.d1 > 0.001f || sVar3.j1 > 0.001f) && sVar3.O1 > 0.0f) {
                        path6 = sVar3.L1;
                        path6.rewind();
                        path7 = ((s) this.b).L1;
                        s sVar4 = (s) this.b;
                        float f3 = (sVar4.M1 * width) + left;
                        float f4 = sVar4.N1;
                        float f5 = sVar4.O1;
                        Path.Direction direction = Path.Direction.CW;
                        path7.addCircle(f3, vp1.g(f5, 0.06f, f4, height, top), f5 * 1.1f * width, direction);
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
                id8 id8Var = (id8) this.b;
                ed8 ed8Var = id8Var.a;
                if (id8Var.T == null || view != ed8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                if (!id8Var.U) {
                    return drawChild3;
                }
                id8Var.T.c(canvas, id8Var.b, ed8Var.getMeasuredWidth(), ed8Var.getMeasuredHeight(), 1.0f, false);
                ds6 ds6Var = id8Var.N;
                if (ds6Var == null || ds6Var.N <= 0) {
                    return drawChild3;
                }
                ed8Var.e(canvas);
                return drawChild3;
            case 20:
                u09 u09Var = (u09) this.b;
                oh2 oh2Var = u09Var.P;
                RectF rectF = u09Var.Q;
                RectF rectF2 = u09Var.R;
                i0g i0gVar = u09Var.r;
                if (view == i0gVar && u09Var.N > 0.0f) {
                    rectF2.set(0.0f, 0.0f, i0gVar.getWidth(), i0gVar.getHeight());
                    i0gVar.getMatrix().mapRect(rectF2);
                    rectF2.offset(i0gVar.getLeft(), i0gVar.getTop());
                    rectF2.inset(-pm.M(4.0f), -pm.M(4.0f));
                    float M = pm.M(28.0f);
                    if (rectF2.top < u09Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                        int saveLayer = canvas.saveLayer(rectF2, null);
                        boolean drawChild4 = super.drawChild(canvas, view, j);
                        rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, u09Var.N));
                        if (rectF.height() > 0.0f) {
                            canvas.drawRect(rectF, oh2Var.w(1.0f, 1));
                        }
                        float f6 = rectF2.left;
                        float f7 = u09Var.N;
                        rectF.set(f6, f7, rectF2.right, M + f7);
                        oh2Var.l(canvas, rectF, 1, 1.0f);
                        canvas.restoreToCount(saveLayer);
                        return drawChild4;
                    }
                }
                return super.drawChild(canvas, view, j);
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
                pm.i3(((zn6) obj).u0, 500L);
                break;
            case 25:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((f4a) obj).b;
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
            case 25:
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
                pm.r(((zn6) obj).u0);
                break;
            case 25:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((f4a) obj).b;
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
                oz5 oz5Var = (oz5) obj;
                Drawable drawable = oz5Var.k1;
                drawable.setBounds(0, oz5Var.t1 - oz5Var.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 13:
                bf8 bf8Var = (bf8) obj;
                Rect rect = bf8Var.J0;
                Rect rect2 = bf8Var.I0;
                Paint paint = bf8Var.K0;
                xpa xpaVar = bf8Var.A0;
                Bitmap bitmap = bf8Var.F0;
                if (bf8Var.E0 != null) {
                    canvas.save();
                    float e = bf8Var.z0.e(bf8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, xpaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, of4.g(1.0f, e, 4.0f * e, 0.25f));
                    float e2 = bf8Var.D0.e(bf8Var.C0);
                    if (!bf8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r6.getWidth() / 2.0f, r6.getHeight() / 2.0f);
                            canvas.rotate(bf8Var.B0);
                            float max = Math.max(xpaVar.a / bitmap.getWidth(), xpaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (bf8Var.M0 != null) {
                                canvas.rotate(-bf8Var.getOrientation());
                                int contentWidth = bf8Var.getContentWidth();
                                int contentHeight = bf8Var.getContentHeight();
                                if (((bf8Var.getOrientation() + bf8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = bf8Var.getContentHeight();
                                    contentHeight = bf8Var.getContentWidth();
                                }
                                wr6 wr6Var = bf8Var.M0;
                                float f = wr6Var.e;
                                float f2 = wr6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = bf8Var.M0.c;
                                canvas.scale(f5, f5);
                                wr6 wr6Var2 = bf8Var.M0;
                                canvas.translate(wr6Var2.a * f3, wr6Var2.b * f4);
                                canvas.rotate(bf8Var.M0.d + r4.k);
                                if (bf8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(bf8Var.getOrientation());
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
            case 29:
                sma smaVar = (sma) obj;
                Drawable drawable2 = smaVar.m1;
                drawable2.setBounds(0, smaVar.o1 - smaVar.u0, getMeasuredWidth(), getMeasuredHeight());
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
                accessibilityNodeInfo.setText(rf6.G(((ad8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(rf6.G(((pe8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                oz5 oz5Var = (oz5) obj;
                if (motionEvent.getAction() != 0 || oz5Var.t1 == 0 || motionEvent.getY() >= oz5Var.t1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                oz5Var.dismiss();
                return true;
            case 15:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 29:
                sma smaVar = (sma) obj;
                if (motionEvent.getAction() != 0 || smaVar.o1 == 0 || motionEvent.getY() >= smaVar.o1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                smaVar.dismiss();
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
                ((oz5) obj).C0();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                tl6 tl6Var = (tl6) obj;
                for (iqa iqaVar : tl6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) iqaVar.getLayoutParams();
                    int M = pm.M(16.0f) + getHeight();
                    if (!iqaVar.a() && tl6Var.c.getVisibility() == 0) {
                        M += pm.M(230.0f);
                    }
                    iqaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                hn6 hn6Var = (hn6) obj;
                hn6Var.s0();
                hn6Var.q0();
                hn6Var.m0();
                break;
            case 20:
                u09 u09Var = (u09) obj;
                TextView textView = u09Var.x;
                yi8 yi8Var = u09Var.w;
                i0g i0gVar = u09Var.r;
                getLocationOnScreen(u09Var.Z);
                int i5 = u09Var.L.a;
                int width = getWidth();
                ut5 ut5Var = u09Var.L;
                int h = qp8.h(width - ut5Var.a, ut5Var.c, 2, i5);
                int height = ((getHeight() - u09Var.L.d) - pm.M(16.0f)) - (u09Var.c() ? yi8Var.getMeasuredHeight() : 0);
                yi8Var.layout(h - (yi8Var.getMeasuredWidth() / 2), height, ((yi8Var.getMeasuredWidth() + 1) / 2) + h, yi8Var.getMeasuredHeight() + height);
                int M2 = pm.M(36.0f) + Math.max(u09Var.L.b, pm.m);
                textView.layout(h - (textView.getMeasuredWidth() / 2), M2, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M2);
                u09Var.d();
                int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + pm.M(12.0f) : 0) + pm.M(24.0f) + Math.max(u09Var.L.b, pm.m);
                int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - pm.M(24.0f)) - i0gVar.getMeasuredHeight()), (getHeight() - i0gVar.getMeasuredHeight()) / 2));
                int measuredWidth = h - (i0gVar.getMeasuredWidth() / 2);
                i0gVar.layout(measuredWidth, max, i0gVar.getMeasuredWidth() + measuredWidth, i0gVar.getMeasuredHeight() + max);
                u09Var.s.layout(0, 0, getWidth(), getHeight());
                u09Var.n.layout(0, 0, getWidth(), getHeight());
                pm0.d(u09Var.I, this);
                u09Var.e();
                break;
            case 22:
                super.onLayout(z, i, i2, i3, i4);
                ny9 ny9Var = (ny9) obj;
                ju5 ju5Var = ny9Var.s;
                cqa cqaVar = ny9Var.w;
                Drawable drawable = ny9Var.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (ny9Var.y != null) {
                        float f2 = bounds.left;
                        float f3 = ny9Var.L;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = ny9Var.M;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (ny9Var.P) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth2 = f5 - r7.getMeasuredWidth();
                            float M3 = pm.M(8.0f);
                            ViewGroup viewGroup = ny9Var.H;
                            if (measuredWidth2 < M3) {
                                viewGroup.setPivotX(pm.M(6.0f));
                                ny9Var.y.setX(Math.min(cqaVar.getWidth() - ny9Var.y.getWidth(), f4 - pm.M(10.0f)) - cqaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - pm.M(6.0f));
                                f = 16.0f;
                                ny9Var.y.setX(Math.max(pm.M(8.0f), (pm.M(4.0f) + f5) - ny9Var.y.getMeasuredWidth()) - cqaVar.getX());
                                z2 = true;
                            }
                            float x = ny9Var.y.getX();
                            ny9Var.K = z2 ? ((x + ny9Var.y.getWidth()) - pm.M(6.0f)) - f5 : (x + pm.M(10.0f)) - f4;
                        }
                        float M4 = f9 + (ny9Var.J != null ? pm.M(21.0f) : 0);
                        float measuredHeight2 = ny9Var.y.getMeasuredHeight() + M4;
                        float measuredHeight3 = ju5Var.getMeasuredHeight() - pm.M(f);
                        ViewGroup viewGroup2 = ny9Var.H;
                        if (measuredHeight2 > measuredHeight3) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - pm.M(6.0f));
                            ny9Var.y.setY(((f8 - pm.M(4.0f)) - ny9Var.y.getMeasuredHeight()) - cqaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(pm.M(6.0f));
                            ny9Var.y.setY(Math.min((ju5Var.getHeight() - ny9Var.y.getMeasuredHeight()) - pm.M(f), M4) - cqaVar.getY());
                        }
                        wx5 wx5Var = ny9Var.x;
                        wx5Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = wx5Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        break;
                    }
                }
                break;
            case 23:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                int systemWindowInsetLeft = windowInsets != null ? windowInsets.getSystemWindowInsetLeft() : 0;
                o2a o2aVar = secretMediaViewer.e;
                o2aVar.layout(systemWindowInsetLeft, 0, o2aVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((i2a) obj).d();
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                f4a f4aVar = (f4a) obj;
                Context context = f4aVar.getContext();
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
                    Bitmap bitmap = f4aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || f4aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        f4aVar.f();
                        break;
                    }
                }
                break;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((sma) obj).z0();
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
                ((bw5) obj).x = pm.M((pm.S1() || View.MeasureSpec.getSize(i2) > View.MeasureSpec.getSize(i)) ? 144.0f : 78.0f);
                super.onMeasure(i, i2);
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i2) - pm.m;
                oz5 oz5Var = (oz5) obj;
                TextView textView = oz5Var.q1;
                measureChildWithMargins(textView, i, 0, i2, 0);
                int measuredHeight2 = textView.getMeasuredHeight();
                pv pvVar = oz5Var.o1;
                ((FrameLayout.LayoutParams) pvVar.getLayoutParams()).topMargin = pm.M(65.0f) + measuredHeight2;
                getMeasuredWidth();
                int v = dd8.v(55.0f, dd8.x(58.0f, oz5Var.r1.size(), pm.M(80.0f)) + oz5Var.u0, measuredHeight2);
                int i4 = size / 5;
                int i5 = v < i4 * 3 ? size - v : i4 << 1;
                if (pvVar.getPaddingTop() != i5) {
                    oz5Var.s1 = true;
                    pvVar.setPadding(0, i5, 0, 0);
                    oz5Var.s1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                tl6 tl6Var = (tl6) obj;
                for (iqa iqaVar : tl6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) iqaVar.getLayoutParams();
                    int M = pm.M(16.0f) + (measuredHeight3 - marginLayoutParams.topMargin);
                    if (!iqaVar.a() && tl6Var.c.getVisibility() == 0) {
                        M += pm.M(230.0f);
                    }
                    iqaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 8:
                rq7 rq7Var = (rq7) obj;
                int R0 = rq7Var.R0();
                int i6 = 0;
                while (true) {
                    nq7[] nq7VarArr = rq7Var.b;
                    if (i6 >= nq7VarArr.length) {
                        rq7Var.m2();
                        hq7 hq7Var = rq7Var.O;
                        if (hq7Var != null && hq7Var.getLayoutParams().height != pm.M(8.0f) + R0) {
                            rq7Var.O.getLayoutParams().height = pm.M(8.0f) + R0;
                            rq7Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        nq7 nq7Var = nq7VarArr[i6];
                        int M2 = pm.M(48.0f) + (i6 == 2 ? rq7Var.U0() : rq7Var.R0() - pm.M(9.0f));
                        mq7 mq7Var = nq7Var.h;
                        if (mq7Var != null && mq7Var.getPaddingTop() != M2) {
                            mq7 mq7Var2 = nq7Var.h;
                            mq7Var2.setPadding(0, M2, 0, mq7Var2.getPaddingBottom());
                        }
                        gq7 gq7Var = nq7Var.j;
                        if (gq7Var != null) {
                            gq7Var.setIndicatorTop(M2);
                        }
                        i6++;
                    }
                }
                break;
            case 9:
                w98 w98Var = (w98) obj;
                FrameLayout frameLayout = w98Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) w98Var.P.getLayoutParams()).topMargin = pm.m;
                }
                super.onMeasure(i, i2);
                break;
            case 16:
                gq8 gq8Var = (gq8) obj;
                if (gq8Var.L0) {
                    gq8Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    gq8Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 17:
                super.onMeasure(i, i2);
                sq8 sq8Var = (sq8) ((xc) obj).d;
                ya4 ya4Var = sq8Var.l2;
                if (ya4Var == null) {
                    View view = sq8Var.v2;
                    if (view == null) {
                        f = 0.0f;
                        sq8Var.k2.setTranslationY(f - (r13.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = sq8Var.v2.getMeasuredHeight();
                    }
                } else {
                    top = ya4Var.getTop();
                    measuredHeight = sq8Var.l2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                sq8Var.k2.setTranslationY(f - (r13.getMeasuredHeight() / 2.0f));
            case 19:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                break;
            case 20:
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size2, size3);
                u09 u09Var = (u09) obj;
                i0g i0gVar = u09Var.r;
                ut5 ut5Var = u09Var.L;
                int max = Math.max(1, (size2 - ut5Var.a) - ut5Var.c);
                u09Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - pm.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), TLObject.FLAG_30));
                TextView textView2 = u09Var.x;
                textView2.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - pm.M(48.0f)), TLObject.FLAG_31), 0);
                int min = Math.min(pm.M(420.0f), Math.max(1, max - pm.M(24.0f)));
                int max2 = Math.max(1, (((size3 - Math.max(u09Var.L.b, pm.m)) - u09Var.L.d) - pm.M(u09Var.c() ? 120.0f : 48.0f)) - (textView2.getVisibility() == 0 ? textView2.getMeasuredHeight() + pm.M(12.0f) : 0));
                i0gVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
                if (i0gVar.getMeasuredHeight() > max2) {
                    int paddingRight = i0gVar.getPaddingRight() + i0gVar.getPaddingLeft();
                    int paddingBottom = i0gVar.getPaddingBottom() + i0gVar.getPaddingTop();
                    i0gVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, i0gVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
                }
                u09Var.s.measure(View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30));
                u09Var.n.measure(View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30));
                break;
            case 23:
                int size4 = View.MeasureSpec.getSize(i);
                int size5 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                if (windowInsets != null) {
                    if (pm.y) {
                        int i7 = pm.q.y;
                        if (size5 > i7) {
                            size5 = i7;
                        }
                        size5 += pm.m;
                    }
                    size5 -= windowInsets.getSystemWindowInsetBottom();
                    size4 -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i8 = pm.q.y;
                    if (size5 > i8) {
                        size5 = i8;
                    }
                }
                setMeasuredDimension(size4, size5);
                WindowInsets windowInsets2 = secretMediaViewer.i0;
                if (windowInsets2 != null) {
                    size4 -= windowInsets2.getSystemWindowInsetLeft();
                }
                secretMediaViewer.e.measure(View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30));
                break;
            case 25:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 29:
                sma smaVar = (sma) obj;
                u98 u98Var = smaVar.k1;
                int size6 = View.MeasureSpec.getSize(i2) - pm.m;
                getMeasuredWidth();
                int x = dd8.x(54.0f, ih6.g(), dd8.v(56.0f, pm.M(56.0f), 1));
                int i9 = size6 / 5;
                if (x < i9 * 3) {
                    i3 = pm.M(8.0f);
                } else {
                    i3 = i9 << 1;
                    if (x < size6) {
                        i3 -= size6 - x;
                    }
                }
                if (u98Var.getPaddingTop() != i3) {
                    smaVar.p1 = true;
                    u98Var.setPadding(0, i3, 0, pm.M(8.0f));
                    smaVar.p1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(x, size6), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 22:
                super.onSizeChanged(i, i2, i3, i4);
                ny9 ny9Var = (ny9) this.b;
                pm0.d(ny9Var.h, ny9Var.s);
                ViewGroup viewGroup = ny9Var.H;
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
                return !((oz5) obj).L && super.onTouchEvent(motionEvent);
            case 15:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 18:
                ((itf) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 26:
                pba pbaVar = (pba) obj;
                View contentView = pbaVar.getContentView();
                int[] iArr = new int[2];
                contentView.getLocationInWindow(iArr);
                iArr[0] = iArr[0] + pbaVar.F;
                iArr[1] = iArr[1] + pbaVar.G;
                getLocationInWindow(new int[2]);
                if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
                    if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                        if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                            motionEvent.offsetLocation(r4[0] - iArr[0], (pm.m + r4[1]) - iArr[1]);
                            return contentView.dispatchTouchEvent(motionEvent);
                        }
                    }
                }
                if (pbaVar.B || pbaVar.E) {
                    return true;
                }
                pbaVar.E = true;
                pbaVar.l(new ata[0]);
                return true;
            case 29:
                return !((sma) obj).L && super.onTouchEvent(motionEvent);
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
                if (!((oz5) obj).s1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 21:
                rb9 rb9Var = (rb9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(rb9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(rb9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, rb9Var.f1.getMeasuredWidth(), rb9Var.f1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 29:
                if (!((sma) obj).p1) {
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
            case 28:
                super.setScaleX(f);
                ((jfa) obj).w0();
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
                photoViewer.H0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ju5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}

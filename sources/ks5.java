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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ks5 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks5(ic8 ic8Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = ic8Var;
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
        nb2 nb2Var;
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
                js5 js5Var = sVar.J;
                Bitmap bitmap = sVar.w1;
                if (bitmap != null && js5Var != null) {
                    float min = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - sVar.x1) / 170.0f);
                    if (min < 1.0f) {
                        float f3 = min * min;
                        float f4 = 1.0f - (0.4f * f3);
                        float width = js5Var.getWidth();
                        float height = js5Var.getHeight();
                        float left = (sVar.y1 * width) + js5Var.getLeft();
                        float top = (sVar.z1 * height) + js5Var.getTop();
                        float f5 = sVar.A1 * width * f4;
                        rectF.set(left - f5, top - f5, left + f5, f5 + top);
                        paint.setAlpha((int) ((1.0f - f3) * 255.0f));
                        matrix.setRectToRect(sVar.E1, rectF, Matrix.ScaleToFit.FILL);
                        paint.getShader().setLocalMatrix(matrix);
                        canvas3.drawCircle(((sVar.B1 - sVar.y1) * width * f4) + left, ((sVar.C1 - sVar.z1) * height * f4) + top, b50.y(sVar.D1, width, f4, 0.5f), paint);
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
                dl6 dl6Var = (dl6) obj;
                int i5 = eve.U6;
                int themedColor = dl6Var.getThemedColor(i5);
                int i6 = eve.X5;
                int themedColor2 = dl6Var.getThemedColor(i6);
                frf frfVar = dl6Var.c;
                int f6 = im2.f(frfVar != null ? frfVar.p(dl6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = dl6Var.T;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), eve.k0(f6));
                }
                if (dl6Var.U != 0) {
                    canvas.drawRect(getWidth() - dl6Var.U, 0.0f, getWidth(), getHeight(), eve.k0(f6));
                }
                super.dispatchDraw(canvas);
                dl6Var.e0();
                k25 k25Var = dl6Var.Z;
                int themedColor3 = dl6Var.getThemedColor(i5);
                int themedColor4 = dl6Var.getThemedColor(i6);
                frf frfVar2 = dl6Var.c;
                k25Var.a(im2.f(frfVar2 != null ? frfVar2.p(dl6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                al6 al6Var = dl6Var.O;
                if (al6Var != null) {
                    al6Var.invalidate();
                    break;
                }
                break;
            case 22:
                fu9 fu9Var = (fu9) obj;
                if (fu9Var.r <= 0.0f || fu9Var.e == null) {
                    canvas2 = canvas;
                } else {
                    fu9Var.f.reset();
                    float width2 = getWidth() / fu9Var.c.getWidth();
                    fu9Var.f.postScale(width2, width2);
                    fu9Var.d.setLocalMatrix(fu9Var.f);
                    fu9Var.e.setAlpha((int) (fu9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), fu9Var.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = fu9Var.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (fu9Var.r * 255.0f));
                    canvas2.save();
                    float f7 = fu9Var.L;
                    float f8 = fu9Var.K;
                    float f9 = fu9Var.r;
                    canvas2.translate((f8 * f9) + f7, (0.0f * f9) + fu9Var.M);
                    float V1 = pm.V1(pm.V1(Math.min(fu9Var.N, fu9Var.O), Math.max(fu9Var.N, fu9Var.O), 0.75f), 1.0f, fu9Var.r);
                    canvas2.scale(V1, V1, ((fu9Var.I.getBounds().width() / 2.0f) * fu9Var.N) + (-fu9Var.L) + fu9Var.I.getBounds().left, ((fu9Var.I.getBounds().height() / 2.0f) * fu9Var.O) + (-fu9Var.M) + fu9Var.I.getBounds().top);
                    zm0 zm0Var = fu9Var.J;
                    if (zm0Var != null) {
                        zm0Var.setAlpha((int) (fu9Var.r * 255.0f));
                        fu9Var.J.draw(canvas2);
                    }
                    fu9Var.I.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 24:
                yx9 yx9Var = (yx9) obj;
                if (yx9Var.s > 0.0f && yx9Var.n != null) {
                    yx9Var.r.reset();
                    float width3 = getWidth() / yx9Var.f.getWidth();
                    yx9Var.r.postScale(width3, width3);
                    yx9Var.h.setLocalMatrix(yx9Var.r);
                    yx9Var.n.setAlpha((int) (yx9Var.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), yx9Var.n);
                }
                if (yx9Var.b0 && (nb2Var = yx9Var.S) != null) {
                    nb2Var.setVisibility(4);
                    yx9Var.b0 = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 25:
                vz9 vz9Var = (vz9) obj;
                ImageReceiver imageReceiver2 = vz9Var.b;
                Rect rect = vz9Var.e;
                d1a d1aVar = vz9Var.T;
                n0a n0aVar = vz9Var.a;
                if (vz9Var.n != null && vz9Var.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    vz9Var.r.setAlpha((int) (vz9Var.M * 255.0f));
                    canvas3.drawBitmap(vz9Var.n, 0.0f, 0.0f, vz9Var.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (n0aVar != null) {
                    Drawable drawable2 = n0aVar.H;
                    if (drawable2 != null) {
                        if (vz9Var.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(im2.f(vz9Var.M, d1aVar.r1, d1aVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(d1aVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - vz9Var.M) * f));
                        RectF rectF2 = pm.P;
                        rectF2.set(rect);
                        float f10 = n0aVar.P;
                        float max = (f10 != 0.0f || n0aVar.U > 0.0f) ? (((1.0f - Math.max(n0aVar.U * 0.8f, f10)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = pm.Q;
                        rect2.set((int) (rectF2.centerX() - ((rectF2.width() / f2) * max)), (int) (rectF2.centerY() - ((rectF2.height() / f2) * max)), (int) (((rectF2.width() / f2) * max) + rectF2.centerX()), (int) (((rectF2.height() / f2) * max) + rectF2.centerY()));
                        float f11 = 1.0f - ((1.0f - vz9Var.M) * (1.0f - n0aVar.Q));
                        canvas3.save();
                        if (f11 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f11, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f11) * (1.0f - ((n0aVar.R * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (vz9Var.M * pm.M(45.0f)) + vz9Var.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = n0aVar.R;
                        if (i8 == 0) {
                            rect2.offset(pm.M(f11 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(pm.M(f11 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-pm.M(f11 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(pm.M(f11 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - vz9Var.M) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (d1aVar.e0.getX() + d1aVar.s0.getX() + vz9Var.H), d1aVar.e0.getY() + ((int) d1aVar.s0.getY()) + vz9Var.I);
                        d1aVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (n0aVar.r && (imageReceiver = n0aVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - vz9Var.M);
                        n0aVar.f.h0(rect);
                        n0aVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(vz9Var.M);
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
                    for (hm6 hm6Var : ((eo7) this.b).c0) {
                        ((hb4) hm6Var.c).e();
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
                for (hm6 hm6Var : ((eo7) obj).c0) {
                    ((hb4) hm6Var.c).e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 27:
                yw1 yw1Var = (yw1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && yw1Var.isShowing()) {
                    yw1Var.dismiss();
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
                ((fu9) obj).onBackPressed();
                return true;
            case 23:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 24:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((yx9) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                do6 do6Var = (do6) obj;
                co6 co6Var = do6Var.V;
                return (co6Var == null || !co6Var.u0()) ? super.dispatchTouchEvent(motionEvent) : do6Var.V.K(motionEvent);
            case 8:
                eo7 eo7Var = (eo7) obj;
                for (hm6 hm6Var : eo7Var.c0) {
                    ((hb4) hm6Var.c).e();
                }
                eo7Var.e0.d(motionEvent.getDownTime());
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
        bp9 bp9Var;
        bp9 bp9Var2;
        switch (this.a) {
            case 0:
                float[] fArr = ((s) this.b).Z1;
                if (view != ((s) this.b).J || view.getWidth() <= 0) {
                    if (fArr != null && view.getWidth() != 0) {
                        s sVar = (s) this.b;
                        if (view == sVar.K) {
                            path = sVar.a2;
                            ep9.c(path, fArr, (view.getWidth() / 2.0f) + view.getLeft(), (view.getHeight() / 2.0f) + view.getTop(), view.getWidth() / 2.0f);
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
                if (X && (bp9Var2 = ((s) this.b).W) != null && bp9Var2.j0 && bp9Var2.l0 == 5) {
                    return super.drawChild(canvas, view, j);
                }
                if (!X && (bp9Var = ((s) this.b).W) != null && bp9Var.q()) {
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
                    ep9.c(path11, fArr2, left + f, (height / 2.0f) + top, f);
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
                        path7.addCircle(f3, op1.g(f5, 0.06f, f4, height, top), f5 * 1.1f * width, direction);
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
                qa8 qa8Var = (qa8) this.b;
                ma8 ma8Var = qa8Var.a;
                if (qa8Var.T == null || view != ma8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                if (!qa8Var.U) {
                    return drawChild3;
                }
                qa8Var.T.c(canvas, qa8Var.b, ma8Var.getMeasuredWidth(), ma8Var.getMeasuredHeight(), 1.0f, false);
                vp6 vp6Var = qa8Var.N;
                if (vp6Var == null || vp6Var.N <= 0) {
                    return drawChild3;
                }
                ma8Var.e(canvas);
                return drawChild3;
            case 20:
                lx8 lx8Var = (lx8) this.b;
                qg2 qg2Var = lx8Var.P;
                RectF rectF = lx8Var.Q;
                RectF rectF2 = lx8Var.R;
                e0g e0gVar = lx8Var.r;
                if (view == e0gVar && lx8Var.N > 0.0f) {
                    rectF2.set(0.0f, 0.0f, e0gVar.getWidth(), e0gVar.getHeight());
                    e0gVar.getMatrix().mapRect(rectF2);
                    rectF2.offset(e0gVar.getLeft(), e0gVar.getTop());
                    rectF2.inset(-pm.M(4.0f), -pm.M(4.0f));
                    float M = pm.M(28.0f);
                    if (rectF2.top < lx8Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                        int saveLayer = canvas.saveLayer(rectF2, null);
                        boolean drawChild4 = super.drawChild(canvas, view, j);
                        rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, lx8Var.N));
                        if (rectF.height() > 0.0f) {
                            canvas.drawRect(rectF, qg2Var.v(1.0f, 1));
                        }
                        float f6 = rectF2.left;
                        float f7 = lx8Var.N;
                        rectF.set(f6, f7, rectF2.right, M + f7);
                        qg2Var.l(canvas, rectF, 1, 1.0f);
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
                pm.i3(((ul6) obj).u0, 500L);
                break;
            case 25:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((vz9) obj).b;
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
                pm.r(((ul6) obj).u0);
                break;
            case 25:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((vz9) obj).b;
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
                mx5 mx5Var = (mx5) obj;
                Drawable drawable = mx5Var.k1;
                drawable.setBounds(0, mx5Var.t1 - mx5Var.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 13:
                ic8 ic8Var = (ic8) obj;
                Rect rect = ic8Var.J0;
                Rect rect2 = ic8Var.I0;
                Paint paint = ic8Var.K0;
                ala alaVar = ic8Var.A0;
                Bitmap bitmap = ic8Var.F0;
                if (ic8Var.E0 != null) {
                    canvas.save();
                    float e = ic8Var.z0.e(ic8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, alaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, vd4.g(1.0f, e, 4.0f * e, 0.25f));
                    float e2 = ic8Var.D0.e(ic8Var.C0);
                    if (!ic8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r6.getWidth() / 2.0f, r6.getHeight() / 2.0f);
                            canvas.rotate(ic8Var.B0);
                            float max = Math.max(alaVar.a / bitmap.getWidth(), alaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (ic8Var.M0 != null) {
                                canvas.rotate(-ic8Var.getOrientation());
                                int contentWidth = ic8Var.getContentWidth();
                                int contentHeight = ic8Var.getContentHeight();
                                if (((ic8Var.getOrientation() + ic8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = ic8Var.getContentHeight();
                                    contentHeight = ic8Var.getContentWidth();
                                }
                                op6 op6Var = ic8Var.M0;
                                float f = op6Var.e;
                                float f2 = op6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = ic8Var.M0.c;
                                canvas.scale(f5, f5);
                                op6 op6Var2 = ic8Var.M0;
                                canvas.translate(op6Var2.a * f3, op6Var2.b * f4);
                                canvas.rotate(ic8Var.M0.d + r4.k);
                                if (ic8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(ic8Var.getOrientation());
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
                wha whaVar = (wha) obj;
                Drawable drawable2 = whaVar.m1;
                drawable2.setBounds(0, whaVar.o1 - whaVar.u0, getMeasuredWidth(), getMeasuredHeight());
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
                accessibilityNodeInfo.setText(md6.G(((ja8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(md6.G(((wb8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                mx5 mx5Var = (mx5) obj;
                if (motionEvent.getAction() != 0 || mx5Var.t1 == 0 || motionEvent.getY() >= mx5Var.t1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                mx5Var.dismiss();
                return true;
            case 15:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 29:
                wha whaVar = (wha) obj;
                if (motionEvent.getAction() != 0 || whaVar.o1 == 0 || motionEvent.getY() >= whaVar.o1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                whaVar.dismiss();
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
                ((mx5) obj).D0();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                pj6 pj6Var = (pj6) obj;
                for (mla mlaVar : pj6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mlaVar.getLayoutParams();
                    int M = pm.M(16.0f) + getHeight();
                    if (!mlaVar.a() && pj6Var.c.getVisibility() == 0) {
                        M += pm.M(230.0f);
                    }
                    mlaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                dl6 dl6Var = (dl6) obj;
                dl6Var.p0();
                dl6Var.m0();
                dl6Var.h0();
                break;
            case 20:
                lx8 lx8Var = (lx8) obj;
                TextView textView = lx8Var.x;
                eg8 eg8Var = lx8Var.w;
                e0g e0gVar = lx8Var.r;
                getLocationOnScreen(lx8Var.Z);
                int i5 = lx8Var.L.a;
                int width = getWidth();
                wr5 wr5Var = lx8Var.L;
                int h = qm8.h(width - wr5Var.a, wr5Var.c, 2, i5);
                int height = ((getHeight() - lx8Var.L.d) - pm.M(16.0f)) - (lx8Var.c() ? eg8Var.getMeasuredHeight() : 0);
                eg8Var.layout(h - (eg8Var.getMeasuredWidth() / 2), height, ((eg8Var.getMeasuredWidth() + 1) / 2) + h, eg8Var.getMeasuredHeight() + height);
                int M2 = pm.M(36.0f) + Math.max(lx8Var.L.b, pm.m);
                textView.layout(h - (textView.getMeasuredWidth() / 2), M2, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M2);
                lx8Var.d();
                int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + pm.M(12.0f) : 0) + pm.M(24.0f) + Math.max(lx8Var.L.b, pm.m);
                int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - pm.M(24.0f)) - e0gVar.getMeasuredHeight()), (getHeight() - e0gVar.getMeasuredHeight()) / 2));
                int measuredWidth = h - (e0gVar.getMeasuredWidth() / 2);
                e0gVar.layout(measuredWidth, max, e0gVar.getMeasuredWidth() + measuredWidth, e0gVar.getMeasuredHeight() + max);
                lx8Var.s.layout(0, 0, getWidth(), getHeight());
                lx8Var.n.layout(0, 0, getWidth(), getHeight());
                mm0.d(lx8Var.I, this);
                lx8Var.e();
                break;
            case 22:
                super.onLayout(z, i, i2, i3, i4);
                fu9 fu9Var = (fu9) obj;
                ks5 ks5Var = fu9Var.s;
                gla glaVar = fu9Var.w;
                Drawable drawable = fu9Var.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (fu9Var.y != null) {
                        float f2 = bounds.left;
                        float f3 = fu9Var.L;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = fu9Var.M;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (fu9Var.P) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth2 = f5 - r7.getMeasuredWidth();
                            float M3 = pm.M(8.0f);
                            ViewGroup viewGroup = fu9Var.H;
                            if (measuredWidth2 < M3) {
                                viewGroup.setPivotX(pm.M(6.0f));
                                fu9Var.y.setX(Math.min(glaVar.getWidth() - fu9Var.y.getWidth(), f4 - pm.M(10.0f)) - glaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - pm.M(6.0f));
                                f = 16.0f;
                                fu9Var.y.setX(Math.max(pm.M(8.0f), (pm.M(4.0f) + f5) - fu9Var.y.getMeasuredWidth()) - glaVar.getX());
                                z2 = true;
                            }
                            float x = fu9Var.y.getX();
                            fu9Var.K = z2 ? ((x + fu9Var.y.getWidth()) - pm.M(6.0f)) - f5 : (x + pm.M(10.0f)) - f4;
                        }
                        float M4 = f9 + (fu9Var.J != null ? pm.M(21.0f) : 0);
                        float measuredHeight2 = fu9Var.y.getMeasuredHeight() + M4;
                        float measuredHeight3 = ks5Var.getMeasuredHeight() - pm.M(f);
                        ViewGroup viewGroup2 = fu9Var.H;
                        if (measuredHeight2 > measuredHeight3) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - pm.M(6.0f));
                            fu9Var.y.setY(((f8 - pm.M(4.0f)) - fu9Var.y.getMeasuredHeight()) - glaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(pm.M(6.0f));
                            fu9Var.y.setY(Math.min((ks5Var.getHeight() - fu9Var.y.getMeasuredHeight()) - pm.M(f), M4) - glaVar.getY());
                        }
                        uv5 uv5Var = fu9Var.x;
                        uv5Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = uv5Var.K;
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
                ey9 ey9Var = secretMediaViewer.e;
                ey9Var.layout(systemWindowInsetLeft, 0, ey9Var.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
                ((yx9) obj).d();
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                vz9 vz9Var = (vz9) obj;
                Context context = vz9Var.getContext();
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
                    Bitmap bitmap = vz9Var.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || vz9Var.n.getHeight() != decorView.getMeasuredHeight()) {
                        vz9Var.f();
                        break;
                    }
                }
                break;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((wha) obj).A0();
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
                ((zt5) obj).x = pm.M((pm.S1() || View.MeasureSpec.getSize(i2) > View.MeasureSpec.getSize(i)) ? 144.0f : 78.0f);
                super.onMeasure(i, i2);
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i2) - pm.m;
                mx5 mx5Var = (mx5) obj;
                TextView textView = mx5Var.q1;
                measureChildWithMargins(textView, i, 0, i2, 0);
                int measuredHeight2 = textView.getMeasuredHeight();
                pv pvVar = mx5Var.o1;
                ((FrameLayout.LayoutParams) pvVar.getLayoutParams()).topMargin = pm.M(65.0f) + measuredHeight2;
                getMeasuredWidth();
                int u = s98.u(55.0f, s98.w(58.0f, mx5Var.r1.size(), pm.M(80.0f)) + mx5Var.u0, measuredHeight2);
                int i4 = size / 5;
                int i5 = u < i4 * 3 ? size - u : i4 << 1;
                if (pvVar.getPaddingTop() != i5) {
                    mx5Var.s1 = true;
                    pvVar.setPadding(0, i5, 0, 0);
                    mx5Var.s1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                pj6 pj6Var = (pj6) obj;
                for (mla mlaVar : pj6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mlaVar.getLayoutParams();
                    int M = pm.M(16.0f) + (measuredHeight3 - marginLayoutParams.topMargin);
                    if (!mlaVar.a() && pj6Var.c.getVisibility() == 0) {
                        M += pm.M(230.0f);
                    }
                    mlaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 8:
                eo7 eo7Var = (eo7) obj;
                int R0 = eo7Var.R0();
                int i6 = 0;
                while (true) {
                    ao7[] ao7VarArr = eo7Var.b;
                    if (i6 >= ao7VarArr.length) {
                        eo7Var.m2();
                        un7 un7Var = eo7Var.O;
                        if (un7Var != null && un7Var.getLayoutParams().height != pm.M(8.0f) + R0) {
                            eo7Var.O.getLayoutParams().height = pm.M(8.0f) + R0;
                            eo7Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        ao7 ao7Var = ao7VarArr[i6];
                        int M2 = pm.M(48.0f) + (i6 == 2 ? eo7Var.U0() : eo7Var.R0() - pm.M(9.0f));
                        zn7 zn7Var = ao7Var.h;
                        if (zn7Var != null && zn7Var.getPaddingTop() != M2) {
                            zn7 zn7Var2 = ao7Var.h;
                            zn7Var2.setPadding(0, M2, 0, zn7Var2.getPaddingBottom());
                        }
                        tn7 tn7Var = ao7Var.j;
                        if (tn7Var != null) {
                            tn7Var.setIndicatorTop(M2);
                        }
                        i6++;
                    }
                }
                break;
            case 9:
                d78 d78Var = (d78) obj;
                FrameLayout frameLayout = d78Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) d78Var.P.getLayoutParams()).topMargin = pm.m;
                }
                super.onMeasure(i, i2);
                break;
            case 16:
                gn8 gn8Var = (gn8) obj;
                if (gn8Var.L0) {
                    gn8Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    gn8Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 17:
                super.onMeasure(i, i2);
                sn8 sn8Var = (sn8) ((xc) obj).d;
                g94 g94Var = sn8Var.l2;
                if (g94Var == null) {
                    View view = sn8Var.v2;
                    if (view == null) {
                        f = 0.0f;
                        sn8Var.k2.setTranslationY(f - (r13.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = sn8Var.v2.getMeasuredHeight();
                    }
                } else {
                    top = g94Var.getTop();
                    measuredHeight = sn8Var.l2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                sn8Var.k2.setTranslationY(f - (r13.getMeasuredHeight() / 2.0f));
            case 19:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                break;
            case 20:
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size2, size3);
                lx8 lx8Var = (lx8) obj;
                e0g e0gVar = lx8Var.r;
                wr5 wr5Var = lx8Var.L;
                int max = Math.max(1, (size2 - wr5Var.a) - wr5Var.c);
                lx8Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - pm.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), TLObject.FLAG_30));
                TextView textView2 = lx8Var.x;
                textView2.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - pm.M(48.0f)), TLObject.FLAG_31), 0);
                int min = Math.min(pm.M(420.0f), Math.max(1, max - pm.M(24.0f)));
                int max2 = Math.max(1, (((size3 - Math.max(lx8Var.L.b, pm.m)) - lx8Var.L.d) - pm.M(lx8Var.c() ? 120.0f : 48.0f)) - (textView2.getVisibility() == 0 ? textView2.getMeasuredHeight() + pm.M(12.0f) : 0));
                e0gVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
                if (e0gVar.getMeasuredHeight() > max2) {
                    int paddingRight = e0gVar.getPaddingRight() + e0gVar.getPaddingLeft();
                    int paddingBottom = e0gVar.getPaddingBottom() + e0gVar.getPaddingTop();
                    e0gVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, e0gVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
                }
                lx8Var.s.measure(View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30));
                lx8Var.n.measure(View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30));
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
                wha whaVar = (wha) obj;
                b78 b78Var = whaVar.k1;
                int size6 = View.MeasureSpec.getSize(i2) - pm.m;
                getMeasuredWidth();
                int w = s98.w(54.0f, df6.g(), s98.u(56.0f, pm.M(56.0f), 1));
                int i9 = size6 / 5;
                if (w < i9 * 3) {
                    i3 = pm.M(8.0f);
                } else {
                    i3 = i9 << 1;
                    if (w < size6) {
                        i3 -= size6 - w;
                    }
                }
                if (b78Var.getPaddingTop() != i3) {
                    whaVar.p1 = true;
                    b78Var.setPadding(0, i3, 0, pm.M(8.0f));
                    whaVar.p1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(w, size6), TLObject.FLAG_30));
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
                fu9 fu9Var = (fu9) this.b;
                mm0.d(fu9Var.h, fu9Var.s);
                ViewGroup viewGroup = fu9Var.H;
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
                return !((mx5) obj).L && super.onTouchEvent(motionEvent);
            case 15:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 18:
                ((gtf) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 26:
                c7a c7aVar = (c7a) obj;
                View contentView = c7aVar.getContentView();
                int[] iArr = new int[2];
                contentView.getLocationInWindow(iArr);
                iArr[0] = iArr[0] + c7aVar.F;
                iArr[1] = iArr[1] + c7aVar.G;
                getLocationInWindow(new int[2]);
                if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
                    if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                        if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                            motionEvent.offsetLocation(r4[0] - iArr[0], (pm.m + r4[1]) - iArr[1]);
                            return contentView.dispatchTouchEvent(motionEvent);
                        }
                    }
                }
                if (c7aVar.B || c7aVar.E) {
                    return true;
                }
                c7aVar.E = true;
                c7aVar.l(new eoa[0]);
                return true;
            case 29:
                return !((wha) obj).L && super.onTouchEvent(motionEvent);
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
                if (!((mx5) obj).s1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 21:
                a89 a89Var = (a89) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(a89Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(a89Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, a89Var.f1.getMeasuredWidth(), a89Var.f1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 29:
                if (!((wha) obj).p1) {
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
                ((xaa) obj).x0();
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
    public /* synthetic */ ks5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}

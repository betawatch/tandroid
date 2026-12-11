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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u76 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u76(vsa vsaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = vsaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = am.a;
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
        td2 td2Var;
        xs5 xs5Var;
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
                String str = LaunchActivity.D1;
                View view = launchActivity.F0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr = launchActivity.z1;
                    if (iArr == null) {
                        iArr = new int[2];
                        launchActivity.z1 = iArr;
                    }
                    launchActivity.F0.getLocationInWindow(iArr);
                    int[] iArr2 = launchActivity.z1;
                    int i = iArr2[0];
                    int i2 = iArr2[1];
                    getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.z1;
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
                bp6 bp6Var = (bp6) obj;
                int i5 = jwb.a7;
                int themedColor = bp6Var.getThemedColor(i5);
                int i6 = jwb.d6;
                int themedColor2 = bp6Var.getThemedColor(i6);
                oqc oqcVar = bp6Var.c;
                int f3 = vo2.f(oqcVar != null ? oqcVar.n(bp6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = bp6Var.Q;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), jwb.l0(f3));
                }
                if (bp6Var.R != 0) {
                    canvas.drawRect(getWidth() - bp6Var.R, 0.0f, getWidth(), getHeight(), jwb.l0(f3));
                }
                super.dispatchDraw(canvas);
                bp6Var.e0();
                s45 s45Var = bp6Var.W;
                int themedColor3 = bp6Var.getThemedColor(i5);
                int themedColor4 = bp6Var.getThemedColor(i6);
                oqc oqcVar2 = bp6Var.c;
                s45Var.a(vo2.f(oqcVar2 != null ? oqcVar2.n(bp6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                yo6 yo6Var = bp6Var.L;
                if (yo6Var != null) {
                    yo6Var.invalidate();
                    break;
                }
                break;
            case 18:
                a2a a2aVar = (a2a) obj;
                if (a2aVar.r <= 0.0f || a2aVar.e == null) {
                    canvas2 = canvas;
                } else {
                    a2aVar.f.reset();
                    float width = getWidth() / a2aVar.c.getWidth();
                    a2aVar.f.postScale(width, width);
                    a2aVar.d.setLocalMatrix(a2aVar.f);
                    a2aVar.e.setAlpha((int) (a2aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), a2aVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = a2aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (a2aVar.r * 255.0f));
                    canvas2.save();
                    float f4 = a2aVar.I;
                    float f5 = a2aVar.H;
                    float f6 = a2aVar.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + a2aVar.J);
                    float U1 = am.U1(am.U1(Math.min(a2aVar.K, a2aVar.L), Math.max(a2aVar.K, a2aVar.L), 0.75f), 1.0f, a2aVar.r);
                    canvas2.scale(U1, U1, ((a2aVar.F.getBounds().width() / 2.0f) * a2aVar.K) + (-a2aVar.I) + a2aVar.F.getBounds().left, ((a2aVar.F.getBounds().height() / 2.0f) * a2aVar.L) + (-a2aVar.J) + a2aVar.F.getBounds().top);
                    rm0 rm0Var = a2aVar.G;
                    if (rm0Var != null) {
                        rm0Var.setAlpha((int) (a2aVar.r * 255.0f));
                        a2aVar.G.draw(canvas2);
                    }
                    a2aVar.F.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                z5a z5aVar = (z5a) obj;
                if (z5aVar.s > 0.0f && z5aVar.n != null) {
                    z5aVar.r.reset();
                    float width2 = getWidth() / z5aVar.f.getWidth();
                    z5aVar.r.postScale(width2, width2);
                    z5aVar.h.setLocalMatrix(z5aVar.r);
                    z5aVar.n.setAlpha((int) (z5aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), z5aVar.n);
                }
                if (z5aVar.X && (td2Var = z5aVar.P) != null) {
                    td2Var.setVisibility(4);
                    z5aVar.X = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                t7a t7aVar = (t7a) obj;
                ImageReceiver imageReceiver2 = t7aVar.b;
                Rect rect = t7aVar.e;
                e9a e9aVar = t7aVar.Q;
                n8a n8aVar = t7aVar.a;
                if (t7aVar.n != null && t7aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    t7aVar.r.setAlpha((int) (t7aVar.J * 255.0f));
                    canvas3.drawBitmap(t7aVar.n, 0.0f, 0.0f, t7aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (n8aVar != null) {
                    Drawable drawable2 = n8aVar.F;
                    if (drawable2 != null) {
                        if (t7aVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(vo2.f(t7aVar.J, e9aVar.o1, e9aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(e9aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - t7aVar.J) * f));
                        RectF rectF = am.P;
                        rectF.set(rect);
                        float f7 = n8aVar.O;
                        float max = (f7 != 0.0f || n8aVar.T > 0.0f) ? (((1.0f - Math.max(n8aVar.T * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = am.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - t7aVar.J) * (1.0f - n8aVar.P));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((n8aVar.Q * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (t7aVar.J * am.M(45.0f)) + t7aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = n8aVar.Q;
                        if (i8 == 0) {
                            rect2.offset(am.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(am.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-am.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(am.M(f8 * (-8.0f)), 0);
                        }
                        xs5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - t7aVar.J) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (e9aVar.b0.getX() + e9aVar.p0.getX() + t7aVar.E), e9aVar.b0.getY() + ((int) e9aVar.p0.getY()) + t7aVar.F);
                        e9aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        xs5Var = null;
                        if (n8aVar.s && (imageReceiver = n8aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - t7aVar.J);
                            n8aVar.h.j0(rect);
                            n8aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    xs5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(t7aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, xs5Var);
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
                    for (md4 md4Var : ((ms7) this.b).Z) {
                        md4Var.a.e();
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
                for (md4 md4Var : ((ms7) obj).Z) {
                    md4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                qy1 qy1Var = (qy1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && qy1Var.isShowing()) {
                    qy1Var.dismiss();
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
                ((a2a) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((z5a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ypa[] ypaVarArr;
        ypa ypaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                zr6 zr6Var = (zr6) obj;
                yr6 yr6Var = zr6Var.S;
                if (yr6Var != null && (ypaVar = (ypaVarArr = yr6Var.n0)[0]) != null && ypaVar.h.getFastScroll() != null && ypaVarArr[0].h.getFastScroll().n) {
                    return zr6Var.S.K(motionEvent);
                }
                yr6 yr6Var2 = zr6Var.S;
                if (yr6Var2 == null || !yr6Var2.B(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 5:
                ms7 ms7Var = (ms7) obj;
                for (md4 md4Var : ms7Var.Z) {
                    md4Var.a.e();
                }
                ms7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                vsa vsaVar = (vsa) obj;
                if (motionEvent.getActionMasked() != 0 || (!vsaVar.e0 && motionEvent.getY() < vsaVar.b0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((t7b) obj).u0) {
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
                of8 of8Var = (of8) obj;
                kf8 kf8Var = of8Var.a;
                if (of8Var.O == null || view != kf8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!of8Var.P) {
                    return drawChild;
                }
                of8Var.O.c(canvas, of8Var.b, kf8Var.getMeasuredWidth(), kf8Var.getMeasuredHeight(), 1.0f, false);
                vt6 vt6Var = of8Var.I;
                if (vt6Var == null || vt6Var.N <= 0) {
                    return drawChild;
                }
                kf8Var.e(canvas);
                return drawChild;
            case 25:
                vsa vsaVar = (vsa) obj;
                if (vsaVar.e0) {
                    wm7 wm7Var = vsaVar.E;
                    f = vsaVar.M.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -vsaVar.T, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + vsaVar.U, vsaVar.b0));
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
                am.g3(((zp6) obj).r0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((t7a) obj).b;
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
                am.r(((zp6) obj).r0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((t7a) obj).b;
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
                hh8 hh8Var = (hh8) obj;
                Rect rect = hh8Var.G0;
                Rect rect2 = hh8Var.F0;
                Paint paint = hh8Var.H0;
                wua wuaVar = hh8Var.x0;
                Bitmap bitmap = hh8Var.C0;
                if (hh8Var.B0 != null) {
                    canvas.save();
                    float d = hh8Var.w0.d(hh8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, wuaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, ah4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = hh8Var.A0.d(hh8Var.z0);
                    if (!hh8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(hh8Var.y0);
                            float max = Math.max(wuaVar.a / bitmap.getWidth(), wuaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (hh8Var.J0 != null) {
                                canvas.rotate(-hh8Var.getOrientation());
                                int contentWidth = hh8Var.getContentWidth();
                                int contentHeight = hh8Var.getContentHeight();
                                if (((hh8Var.getOrientation() + hh8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = hh8Var.getContentHeight();
                                    contentHeight = hh8Var.getContentWidth();
                                }
                                nt6 nt6Var = hh8Var.J0;
                                float f = nt6Var.e;
                                float f2 = nt6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = hh8Var.J0.c;
                                canvas.scale(f5, f5);
                                nt6 nt6Var2 = hh8Var.J0;
                                canvas.translate(nt6Var2.a * f3, nt6Var2.b * f4);
                                canvas.rotate(hh8Var.J0.d + r4.k);
                                if (hh8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(hh8Var.getOrientation());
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
                bsa bsaVar = (bsa) obj;
                Drawable drawable = bsaVar.j1;
                drawable.setBounds(0, bsaVar.l1 - bsaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                dcb dcbVar = (dcb) obj;
                ImageReceiver imageReceiver = dcbVar.z0;
                wua wuaVar2 = dcbVar.x0;
                if (dcbVar.y0 != null) {
                    canvas.save();
                    float d3 = dcbVar.w0.d(dcbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, wuaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, ah4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) wuaVar2.a, (int) wuaVar2.b);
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
                accessibilityNodeInfo.setText(jh6.G(((hf8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(jh6.G(((vg8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                bsa bsaVar = (bsa) obj;
                if (motionEvent.getAction() != 0 || bsaVar.l1 == 0 || motionEvent.getY() >= bsaVar.l1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                bsaVar.dismiss();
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
                nn6 nn6Var = (nn6) obj;
                for (hva hvaVar : nn6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hvaVar.getLayoutParams();
                    int M = am.M(16.0f) + getHeight();
                    if (!hvaVar.a() && nn6Var.c.getVisibility() == 0) {
                        M += am.M(230.0f);
                    }
                    hvaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                bp6 bp6Var = (bp6) obj;
                bp6Var.m0();
                bp6Var.k0();
                bp6Var.g0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                a2a a2aVar = (a2a) obj;
                u76 u76Var = a2aVar.s;
                bva bvaVar = a2aVar.w;
                Drawable drawable = a2aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (a2aVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = a2aVar.I;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = a2aVar.J;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (a2aVar.M) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = am.M(8.0f);
                            ViewGroup viewGroup = a2aVar.E;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(am.M(6.0f));
                                a2aVar.y.setX(Math.min(bvaVar.getWidth() - a2aVar.y.getWidth(), f4 - am.M(10.0f)) - bvaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - am.M(6.0f));
                                f = 16.0f;
                                a2aVar.y.setX(Math.max(am.M(8.0f), (am.M(4.0f) + f5) - a2aVar.y.getMeasuredWidth()) - bvaVar.getX());
                                z2 = true;
                            }
                            float x = a2aVar.y.getX();
                            a2aVar.H = z2 ? ((x + a2aVar.y.getWidth()) - am.M(6.0f)) - f5 : (x + am.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (a2aVar.G != null ? am.M(21.0f) : 0);
                        float measuredHeight = a2aVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = u76Var.getMeasuredHeight() - am.M(f);
                        ViewGroup viewGroup2 = a2aVar.E;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - am.M(6.0f));
                            a2aVar.y.setY(((f8 - am.M(4.0f)) - a2aVar.y.getMeasuredHeight()) - bvaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(am.M(6.0f));
                            a2aVar.y.setY(Math.min((u76Var.getHeight() - a2aVar.y.getMeasuredHeight()) - am.M(f), M3) - bvaVar.getY());
                        }
                        uz5 uz5Var = a2aVar.x;
                        uz5Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = uz5Var.K;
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
                f6a f6aVar = secretMediaViewer.e;
                f6aVar.layout(systemWindowInsetLeft, 0, f6aVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
                ((z5a) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                t7a t7aVar = (t7a) obj;
                Context context = t7aVar.getContext();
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
                    Bitmap bitmap = t7aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || t7aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        t7aVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((bsa) obj).z0();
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
                nn6 nn6Var = (nn6) obj;
                for (hva hvaVar : nn6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hvaVar.getLayoutParams();
                    int M = am.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!hvaVar.a() && nn6Var.c.getVisibility() == 0) {
                        M += am.M(230.0f);
                    }
                    hvaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                ms7 ms7Var = (ms7) obj;
                int N0 = ms7Var.N0();
                int i4 = 0;
                while (true) {
                    is7[] is7VarArr = ms7Var.b;
                    if (i4 >= is7VarArr.length) {
                        ms7Var.g2();
                        cs7 cs7Var = ms7Var.L;
                        if (cs7Var != null && cs7Var.getLayoutParams().height != am.M(8.0f) + N0) {
                            ms7Var.L.getLayoutParams().height = am.M(8.0f) + N0;
                            ms7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        is7 is7Var = is7VarArr[i4];
                        int M2 = am.M(48.0f) + (i4 == 2 ? ms7Var.Q0() : ms7Var.N0() - am.M(9.0f));
                        hs7 hs7Var = is7Var.g;
                        if (hs7Var != null && hs7Var.getPaddingTop() != M2) {
                            hs7 hs7Var2 = is7Var.g;
                            hs7Var2.setPadding(0, M2, 0, hs7Var2.getPaddingBottom());
                        }
                        bs7 bs7Var = is7Var.i;
                        if (bs7Var != null) {
                            bs7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                sb8 sb8Var = (sb8) obj;
                FrameLayout frameLayout = sb8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) sb8Var.M.getLayoutParams()).topMargin = am.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                os8 os8Var = (os8) obj;
                if (os8Var.I0) {
                    os8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    os8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                bt8 bt8Var = (bt8) ((wy0) obj).d;
                pb4 pb4Var = bt8Var.i2;
                if (pb4Var == null) {
                    View view = bt8Var.s2;
                    if (view == null) {
                        f = 0.0f;
                        bt8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = bt8Var.s2.getMeasuredHeight();
                    }
                } else {
                    top = pb4Var.getTop();
                    measuredHeight = bt8Var.i2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                bt8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).c4();
                break;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (am.y) {
                        int i5 = am.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += am.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = am.q.y;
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
                bsa bsaVar = (bsa) obj;
                k3a k3aVar = bsaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - am.m;
                getMeasuredWidth();
                int y = gp9.y(54.0f, dj6.g(), gp9.w(56.0f, am.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = am.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (k3aVar.getPaddingTop() != i3) {
                    bsaVar.m1 = true;
                    k3aVar.setPadding(0, i3, 0, am.M(8.0f));
                    bsaVar.m1 = false;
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
                a2a a2aVar = (a2a) this.b;
                em0.d(a2aVar.h, a2aVar.s);
                ViewGroup viewGroup = a2aVar.E;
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
                ((psc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((bsa) obj).I && super.onTouchEvent(motionEvent);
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
                ye9 ye9Var = (ye9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(ye9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ye9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, ye9Var.c1.getMeasuredWidth(), ye9Var.c1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((bsa) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((adb) obj).W1) {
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
                ((ProfileActivity) obj).c4();
                break;
            case 23:
                super.setScaleX(f);
                ((mja) obj).q0();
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
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).H0();
                break;
            case 26:
                super.setTranslationY(f);
                n1b n1bVar = ((d3b) obj).V1;
                if (n1bVar != null && n1bVar.getVisibility() == 0) {
                    n1bVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u76(dcb dcbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = dcbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u76(hh8 hh8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = hh8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u76(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}

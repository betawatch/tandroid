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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class q86 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q86(eua euaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = euaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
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
        yd2 yd2Var;
        st5 st5Var;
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
                wp6 wp6Var = (wp6) obj;
                int i5 = vxb.U6;
                int themedColor = wp6Var.getThemedColor(i5);
                int i6 = vxb.X5;
                int themedColor2 = wp6Var.getThemedColor(i6);
                hsc hscVar = wp6Var.c;
                int f3 = hp2.f(hscVar != null ? hscVar.o(wp6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = wp6Var.Q;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), vxb.j0(f3));
                }
                if (wp6Var.R != 0) {
                    canvas.drawRect(getWidth() - wp6Var.R, 0.0f, getWidth(), getHeight(), vxb.j0(f3));
                }
                super.dispatchDraw(canvas);
                wp6Var.e0();
                g55 g55Var = wp6Var.W;
                int themedColor3 = wp6Var.getThemedColor(i5);
                int themedColor4 = wp6Var.getThemedColor(i6);
                hsc hscVar2 = wp6Var.c;
                g55Var.a(hp2.f(hscVar2 != null ? hscVar2.o(wp6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                tp6 tp6Var = wp6Var.L;
                if (tp6Var != null) {
                    tp6Var.invalidate();
                    break;
                }
                break;
            case 18:
                g3a g3aVar = (g3a) obj;
                if (g3aVar.r <= 0.0f || g3aVar.e == null) {
                    canvas2 = canvas;
                } else {
                    g3aVar.f.reset();
                    float width = getWidth() / g3aVar.c.getWidth();
                    g3aVar.f.postScale(width, width);
                    g3aVar.d.setLocalMatrix(g3aVar.f);
                    g3aVar.e.setAlpha((int) (g3aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), g3aVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = g3aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (g3aVar.r * 255.0f));
                    canvas2.save();
                    float f4 = g3aVar.I;
                    float f5 = g3aVar.H;
                    float f6 = g3aVar.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + g3aVar.J);
                    float U1 = bm.U1(bm.U1(Math.min(g3aVar.K, g3aVar.L), Math.max(g3aVar.K, g3aVar.L), 0.75f), 1.0f, g3aVar.r);
                    canvas2.scale(U1, U1, ((g3aVar.F.getBounds().width() / 2.0f) * g3aVar.K) + (-g3aVar.I) + g3aVar.F.getBounds().left, ((g3aVar.F.getBounds().height() / 2.0f) * g3aVar.L) + (-g3aVar.J) + g3aVar.F.getBounds().top);
                    rm0 rm0Var = g3aVar.G;
                    if (rm0Var != null) {
                        rm0Var.setAlpha((int) (g3aVar.r * 255.0f));
                        g3aVar.G.draw(canvas2);
                    }
                    g3aVar.F.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                d7a d7aVar = (d7a) obj;
                if (d7aVar.s > 0.0f && d7aVar.n != null) {
                    d7aVar.r.reset();
                    float width2 = getWidth() / d7aVar.f.getWidth();
                    d7aVar.r.postScale(width2, width2);
                    d7aVar.h.setLocalMatrix(d7aVar.r);
                    d7aVar.n.setAlpha((int) (d7aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), d7aVar.n);
                }
                if (d7aVar.X && (yd2Var = d7aVar.P) != null) {
                    yd2Var.setVisibility(4);
                    d7aVar.X = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                x8a x8aVar = (x8a) obj;
                ImageReceiver imageReceiver2 = x8aVar.b;
                Rect rect = x8aVar.e;
                jaa jaaVar = x8aVar.Q;
                r9a r9aVar = x8aVar.a;
                if (x8aVar.n != null && x8aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    x8aVar.r.setAlpha((int) (x8aVar.J * 255.0f));
                    canvas3.drawBitmap(x8aVar.n, 0.0f, 0.0f, x8aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (r9aVar != null) {
                    Drawable drawable2 = r9aVar.F;
                    if (drawable2 != null) {
                        if (x8aVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(hp2.f(x8aVar.J, jaaVar.o1, jaaVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(jaaVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - x8aVar.J) * f));
                        RectF rectF = bm.P;
                        rectF.set(rect);
                        float f7 = r9aVar.O;
                        float max = (f7 != 0.0f || r9aVar.T > 0.0f) ? (((1.0f - Math.max(r9aVar.T * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = bm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - x8aVar.J) * (1.0f - r9aVar.P));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((r9aVar.Q * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (x8aVar.J * bm.M(45.0f)) + x8aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = r9aVar.Q;
                        if (i8 == 0) {
                            rect2.offset(bm.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(bm.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-bm.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(bm.M(f8 * (-8.0f)), 0);
                        }
                        st5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - x8aVar.J) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (jaaVar.b0.getX() + jaaVar.p0.getX() + x8aVar.E), jaaVar.b0.getY() + ((int) jaaVar.p0.getY()) + x8aVar.F);
                        jaaVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        st5Var = null;
                        if (r9aVar.s && (imageReceiver = r9aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - x8aVar.J);
                            r9aVar.h.j0(rect);
                            r9aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    st5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(x8aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, st5Var);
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
                    for (ae4 ae4Var : ((jt7) this.b).Z) {
                        ae4Var.a.e();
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
                for (ae4 ae4Var : ((jt7) obj).Z) {
                    ae4Var.a.e();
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
                ((g3a) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((d7a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        gra[] graVarArr;
        gra graVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                us6 us6Var = (us6) obj;
                ts6 ts6Var = us6Var.S;
                if (ts6Var != null && (graVar = (graVarArr = ts6Var.n0)[0]) != null && graVar.h.getFastScroll() != null && graVarArr[0].h.getFastScroll().n) {
                    return us6Var.S.K(motionEvent);
                }
                ts6 ts6Var2 = us6Var.S;
                if (ts6Var2 == null || !ts6Var2.B(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 5:
                jt7 jt7Var = (jt7) obj;
                for (ae4 ae4Var : jt7Var.Z) {
                    ae4Var.a.e();
                }
                jt7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                eua euaVar = (eua) obj;
                if (motionEvent.getActionMasked() != 0 || (!euaVar.e0 && motionEvent.getY() < euaVar.b0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((g9b) obj).u0) {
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
                qg8 qg8Var = (qg8) obj;
                mg8 mg8Var = qg8Var.a;
                if (qg8Var.Q == null || view != mg8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!qg8Var.R) {
                    return drawChild;
                }
                qg8Var.Q.c(canvas, qg8Var.b, mg8Var.getMeasuredWidth(), mg8Var.getMeasuredHeight(), 1.0f, false);
                qu6 qu6Var = qg8Var.K;
                if (qu6Var == null || qu6Var.N <= 0) {
                    return drawChild;
                }
                mg8Var.e(canvas);
                return drawChild;
            case 25:
                eua euaVar = (eua) obj;
                if (euaVar.e0) {
                    tn7 tn7Var = euaVar.E;
                    f = euaVar.M.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -euaVar.T, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + euaVar.U, euaVar.b0));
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
                bm.g3(((tq6) obj).r0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((x8a) obj).b;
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
                bm.r(((tq6) obj).r0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((x8a) obj).b;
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
                ii8 ii8Var = (ii8) obj;
                Rect rect = ii8Var.G0;
                Rect rect2 = ii8Var.F0;
                Paint paint = ii8Var.H0;
                ewa ewaVar = ii8Var.x0;
                Bitmap bitmap = ii8Var.C0;
                if (ii8Var.B0 != null) {
                    canvas.save();
                    float d = ii8Var.w0.d(ii8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, ewaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, go4.y(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = ii8Var.A0.d(ii8Var.z0);
                    if (!ii8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(ii8Var.y0);
                            float max = Math.max(ewaVar.a / bitmap.getWidth(), ewaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (ii8Var.J0 != null) {
                                canvas.rotate(-ii8Var.getOrientation());
                                int contentWidth = ii8Var.getContentWidth();
                                int contentHeight = ii8Var.getContentHeight();
                                if (((ii8Var.getOrientation() + ii8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = ii8Var.getContentHeight();
                                    contentHeight = ii8Var.getContentWidth();
                                }
                                iu6 iu6Var = ii8Var.J0;
                                float f = iu6Var.e;
                                float f2 = iu6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = ii8Var.J0.c;
                                canvas.scale(f5, f5);
                                iu6 iu6Var2 = ii8Var.J0;
                                canvas.translate(iu6Var2.a * f3, iu6Var2.b * f4);
                                canvas.rotate(ii8Var.J0.d + r4.k);
                                if (ii8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(ii8Var.getOrientation());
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
                kta ktaVar = (kta) obj;
                Drawable drawable = ktaVar.j1;
                drawable.setBounds(0, ktaVar.l1 - ktaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                qdb qdbVar = (qdb) obj;
                ImageReceiver imageReceiver = qdbVar.z0;
                ewa ewaVar2 = qdbVar.x0;
                if (qdbVar.y0 != null) {
                    canvas.save();
                    float d3 = qdbVar.w0.d(qdbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, ewaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, go4.y(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) ewaVar2.a, (int) ewaVar2.b);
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
                accessibilityNodeInfo.setText(fi6.G(((jg8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(fi6.G(((wh8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                kta ktaVar = (kta) obj;
                if (motionEvent.getAction() != 0 || ktaVar.l1 == 0 || motionEvent.getY() >= ktaVar.l1) {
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
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                io6 io6Var = (io6) obj;
                for (pwa pwaVar : io6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pwaVar.getLayoutParams();
                    int M = bm.M(16.0f) + getHeight();
                    if (!pwaVar.a() && io6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    pwaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                wp6 wp6Var = (wp6) obj;
                wp6Var.m0();
                wp6Var.k0();
                wp6Var.g0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                g3a g3aVar = (g3a) obj;
                q86 q86Var = g3aVar.s;
                jwa jwaVar = g3aVar.w;
                Drawable drawable = g3aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (g3aVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = g3aVar.I;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = g3aVar.J;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (g3aVar.M) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = bm.M(8.0f);
                            ViewGroup viewGroup = g3aVar.E;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(bm.M(6.0f));
                                g3aVar.y.setX(Math.min(jwaVar.getWidth() - g3aVar.y.getWidth(), f4 - bm.M(10.0f)) - jwaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - bm.M(6.0f));
                                f = 16.0f;
                                g3aVar.y.setX(Math.max(bm.M(8.0f), (bm.M(4.0f) + f5) - g3aVar.y.getMeasuredWidth()) - jwaVar.getX());
                                z2 = true;
                            }
                            float x = g3aVar.y.getX();
                            g3aVar.H = z2 ? ((x + g3aVar.y.getWidth()) - bm.M(6.0f)) - f5 : (x + bm.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (g3aVar.G != null ? bm.M(21.0f) : 0);
                        float measuredHeight = g3aVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = q86Var.getMeasuredHeight() - bm.M(f);
                        ViewGroup viewGroup2 = g3aVar.E;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - bm.M(6.0f));
                            g3aVar.y.setY(((f8 - bm.M(4.0f)) - g3aVar.y.getMeasuredHeight()) - jwaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(bm.M(6.0f));
                            g3aVar.y.setY(Math.min((q86Var.getHeight() - g3aVar.y.getMeasuredHeight()) - bm.M(f), M3) - jwaVar.getY());
                        }
                        q06 q06Var = g3aVar.x;
                        q06Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = q06Var.K;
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
                j7a j7aVar = secretMediaViewer.e;
                j7aVar.layout(systemWindowInsetLeft, 0, j7aVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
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
                ((d7a) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                x8a x8aVar = (x8a) obj;
                Context context = x8aVar.getContext();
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
                    Bitmap bitmap = x8aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || x8aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        x8aVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((kta) obj).z0();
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
                io6 io6Var = (io6) obj;
                for (pwa pwaVar : io6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pwaVar.getLayoutParams();
                    int M = bm.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!pwaVar.a() && io6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    pwaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                jt7 jt7Var = (jt7) obj;
                int N0 = jt7Var.N0();
                int i4 = 0;
                while (true) {
                    ft7[] ft7VarArr = jt7Var.b;
                    if (i4 >= ft7VarArr.length) {
                        jt7Var.f2();
                        zs7 zs7Var = jt7Var.L;
                        if (zs7Var != null && zs7Var.getLayoutParams().height != bm.M(8.0f) + N0) {
                            jt7Var.L.getLayoutParams().height = bm.M(8.0f) + N0;
                            jt7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        ft7 ft7Var = ft7VarArr[i4];
                        int M2 = bm.M(48.0f) + (i4 == 2 ? jt7Var.Q0() : jt7Var.N0() - bm.M(9.0f));
                        et7 et7Var = ft7Var.g;
                        if (et7Var != null && et7Var.getPaddingTop() != M2) {
                            et7 et7Var2 = ft7Var.g;
                            et7Var2.setPadding(0, M2, 0, et7Var2.getPaddingBottom());
                        }
                        ys7 ys7Var = ft7Var.i;
                        if (ys7Var != null) {
                            ys7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                uc8 uc8Var = (uc8) obj;
                FrameLayout frameLayout = uc8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) uc8Var.M.getLayoutParams()).topMargin = bm.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                ot8 ot8Var = (ot8) obj;
                if (ot8Var.I0) {
                    ot8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    ot8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                bu8 bu8Var = (bu8) ((wy0) obj).d;
                dc4 dc4Var = bu8Var.i2;
                if (dc4Var == null) {
                    View view = bu8Var.s2;
                    if (view == null) {
                        f = 0.0f;
                        bu8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = bu8Var.s2.getMeasuredHeight();
                    }
                } else {
                    top = dc4Var.getTop();
                    measuredHeight = bu8Var.i2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                bu8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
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
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 24:
                kta ktaVar = (kta) obj;
                tc9 tc9Var = ktaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - bm.m;
                getMeasuredWidth();
                int x = ms9.x(54.0f, zj6.g(), ms9.v(56.0f, bm.M(56.0f), 1));
                int i7 = size3 / 5;
                if (x < i7 * 3) {
                    i3 = bm.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (x < size3) {
                        i3 -= size3 - x;
                    }
                }
                if (tc9Var.getPaddingTop() != i3) {
                    ktaVar.m1 = true;
                    tc9Var.setPadding(0, i3, 0, bm.M(8.0f));
                    ktaVar.m1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(x, size3), TLObject.FLAG_30));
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
                g3a g3aVar = (g3a) this.b;
                em0.d(g3aVar.h, g3aVar.s);
                ViewGroup viewGroup = g3aVar.E;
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
                ((iuc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((kta) obj).I && super.onTouchEvent(motionEvent);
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
                ag9 ag9Var = (ag9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(ag9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ag9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, ag9Var.c1.getMeasuredWidth(), ag9Var.c1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((kta) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((meb) obj).W1) {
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
                ((wka) obj).q0();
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
                y2b y2bVar = ((p4b) obj).V1;
                if (y2bVar != null && y2bVar.getVisibility() == 0) {
                    y2bVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q86(qdb qdbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = qdbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q86(ii8 ii8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = ii8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q86(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}

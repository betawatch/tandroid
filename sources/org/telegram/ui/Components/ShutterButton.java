package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class ShutterButton extends View {
    public Drawable a;
    public DecelerateInterpolator b;
    public Paint c;
    public Paint d;
    public m2b e;
    public n2b f;
    public boolean h;
    public float n;
    public long r;
    public long s;
    public boolean w;
    public l2b x;

    private void setHighlighted(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        if (z) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<ShutterButton, Float>) property2, 1.06f), ObjectAnimator.ofFloat(this, (Property<ShutterButton, Float>) property, 1.06f));
        } else {
            animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<ShutterButton, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this, (Property<ShutterButton, Float>) property, 1.0f));
            animatorSet.setStartDelay(40L);
        }
        animatorSet.setDuration(120L);
        animatorSet.setInterpolator(this.b);
        animatorSet.start();
    }

    public final void a(n2b n2bVar) {
        if (this.f != n2bVar) {
            this.f = n2bVar;
            this.r = System.currentTimeMillis();
            this.s = 0L;
            if (this.f != n2b.b) {
                this.n = 0.0f;
            }
            invalidate();
        }
    }

    public m2b getDelegate() {
        return this.e;
    }

    public n2b getState() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.d;
        Paint paint2 = this.c;
        int measuredWidth = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        Drawable drawable = this.a;
        drawable.setBounds(measuredWidth - cn.M(36.0f), measuredHeight - cn.M(36.0f), cn.M(36.0f) + measuredWidth, cn.M(36.0f) + measuredHeight);
        drawable.draw(canvas);
        if (!this.h && getScaleX() == 1.0f) {
            if (this.n != 0.0f) {
                this.n = 0.0f;
                return;
            }
            return;
        }
        float scaleX = (getScaleX() - 1.0f) / 0.06f;
        paint2.setAlpha((int) (255.0f * scaleX));
        float f = measuredWidth;
        float f2 = measuredHeight;
        canvas.drawCircle(f, f2, cn.M(26.0f), paint2);
        n2b n2bVar = this.f;
        float f3 = this.n;
        if (n2bVar != n2b.b) {
            if (f3 != 0.0f) {
                canvas.drawCircle(f, f2, cn.M(26.5f) * scaleX, paint);
                return;
            }
            return;
        }
        if (f3 != 1.0f) {
            long abs = Math.abs(System.currentTimeMillis() - this.r);
            if (abs > 17) {
                abs = 17;
            }
            long j = this.s + abs;
            this.s = j;
            if (j > 120) {
                this.s = 120L;
                j = 120;
            }
            this.n = this.b.getInterpolation(j / 120.0f);
            invalidate();
        }
        canvas.drawCircle(f, f2, cn.M(26.5f) * scaleX * this.n, paint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setLongClickable(true);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), uo6.M0(2131754922, null)));
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId(), uo6.M0(2131754924, null)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cn.M(84.0f), cn.M(84.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (r7.getTag() == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009e, code lost:
    
        if (r2 != 0.0f) goto L50;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        l2b l2bVar = this.x;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            cn.h3(l2bVar, 800L);
            this.h = true;
            this.w = true;
            setHighlighted(true);
            return true;
        }
        if (action == 1) {
            setHighlighted(false);
            cn.r(l2bVar);
            if (this.w) {
                ((t82) this.e).a();
            }
        } else if (action == 2) {
            if (x >= 0.0f && x <= getMeasuredWidth()) {
                x = 0.0f;
            }
            if (y >= 0.0f && y <= getMeasuredHeight()) {
                y = 0.0f;
            }
            t82 t82Var = (t82) this.e;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t82Var.e;
            lqd lqdVar = chatAttachAlertPhotoLayout.A0;
            FrameLayout frameLayout = t82Var.d;
            if (frameLayout.getWidth() < frameLayout.getHeight()) {
                f2 = x;
                f = y;
            } else {
                f = x;
                f2 = y;
            }
            if (t82Var.b || Math.abs(f2) <= Math.abs(f)) {
                if (f < 0.0f) {
                    boolean z = ChatAttachAlertPhotoLayout.T1;
                    chatAttachAlertPhotoLayout.S0(true);
                    lqdVar.b(true, (-f) / cn.M(200.0f));
                    t82Var.b = true;
                    return true;
                }
                if (t82Var.b) {
                    lqdVar.b(true, 0.0f);
                }
                if (x == 0.0f && y == 0.0f) {
                    t82Var.b = false;
                }
                if (!t82Var.b) {
                    if (x == 0.0f) {
                    }
                    cn.r(l2bVar);
                    if (this.f == n2b.b) {
                        this.w = false;
                        setHighlighted(false);
                        t82 t82Var2 = (t82) this.e;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t82Var2.e;
                        File file = t82Var2.a;
                        if (file != null) {
                            file.delete();
                            t82Var2.a = null;
                        }
                        boolean z2 = ChatAttachAlertPhotoLayout.T1;
                        chatAttachAlertPhotoLayout2.K0();
                        CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout2.h0.getCameraSession(), true);
                        a(n2b.a);
                        return true;
                    }
                }
            }
        } else if (action == 3) {
            setHighlighted(false);
            this.h = false;
            return true;
        }
        return true;
    }

    public void setDelegate(m2b m2bVar) {
        this.e = m2bVar;
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        invalidate();
    }
}

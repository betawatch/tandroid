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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ShutterButton extends View {
    public Drawable a;
    public DecelerateInterpolator b;
    public Paint c;
    public Paint d;
    public y1b e;
    public z1b f;
    public boolean h;
    public float n;
    public long r;
    public long s;
    public boolean w;
    public x1b x;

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

    public final void a(z1b z1bVar) {
        if (this.f != z1bVar) {
            this.f = z1bVar;
            this.r = System.currentTimeMillis();
            this.s = 0L;
            if (this.f != z1b.b) {
                this.n = 0.0f;
            }
            invalidate();
        }
    }

    public y1b getDelegate() {
        return this.e;
    }

    public z1b getState() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.d;
        Paint paint2 = this.c;
        int measuredWidth = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        Drawable drawable = this.a;
        drawable.setBounds(measuredWidth - cm.M(36.0f), measuredHeight - cm.M(36.0f), cm.M(36.0f) + measuredWidth, cm.M(36.0f) + measuredHeight);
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
        canvas.drawCircle(f, f2, cm.M(26.0f), paint2);
        z1b z1bVar = this.f;
        float f3 = this.n;
        if (z1bVar != z1b.b) {
            if (f3 != 0.0f) {
                canvas.drawCircle(f, f2, cm.M(26.5f) * scaleX, paint);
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
        canvas.drawCircle(f, f2, cm.M(26.5f) * scaleX * this.n, paint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setLongClickable(true);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), on6.M0(2131754922, null)));
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId(), on6.M0(2131754924, null)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cm.M(84.0f), cm.M(84.0f));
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
        x1b x1bVar = this.x;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            cm.g3(x1bVar, 800L);
            this.h = true;
            this.w = true;
            setHighlighted(true);
            return true;
        }
        if (action == 1) {
            setHighlighted(false);
            cm.r(x1bVar);
            if (this.w) {
                ((y72) this.e).a();
            }
        } else if (action == 2) {
            if (x >= 0.0f && x <= getMeasuredWidth()) {
                x = 0.0f;
            }
            if (y >= 0.0f && y <= getMeasuredHeight()) {
                y = 0.0f;
            }
            y72 y72Var = (y72) this.e;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y72Var.e;
            fpd fpdVar = chatAttachAlertPhotoLayout.A0;
            FrameLayout frameLayout = y72Var.d;
            if (frameLayout.getWidth() < frameLayout.getHeight()) {
                f2 = x;
                f = y;
            } else {
                f = x;
                f2 = y;
            }
            if (y72Var.b || Math.abs(f2) <= Math.abs(f)) {
                if (f < 0.0f) {
                    boolean z = ChatAttachAlertPhotoLayout.T1;
                    chatAttachAlertPhotoLayout.S0(true);
                    fpdVar.b(true, (-f) / cm.M(200.0f));
                    y72Var.b = true;
                    return true;
                }
                if (y72Var.b) {
                    fpdVar.b(true, 0.0f);
                }
                if (x == 0.0f && y == 0.0f) {
                    y72Var.b = false;
                }
                if (!y72Var.b) {
                    if (x == 0.0f) {
                    }
                    cm.r(x1bVar);
                    if (this.f == z1b.b) {
                        this.w = false;
                        setHighlighted(false);
                        y72 y72Var2 = (y72) this.e;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y72Var2.e;
                        File file = y72Var2.a;
                        if (file != null) {
                            file.delete();
                            y72Var2.a = null;
                        }
                        boolean z2 = ChatAttachAlertPhotoLayout.T1;
                        chatAttachAlertPhotoLayout2.K0();
                        CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout2.h0.getCameraSession(), true);
                        a(z1b.a);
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

    public void setDelegate(y1b y1bVar) {
        this.e = y1bVar;
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        invalidate();
    }
}

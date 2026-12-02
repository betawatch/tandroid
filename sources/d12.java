// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class d12 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j22 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d12(j22 j22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = j22Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                canvas.save();
                canvas.clipRect(0.0f, this.b.Z2, getMeasuredWidth(), getMeasuredHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                j22 j22Var = this.b;
                if (j22Var.L1.getAlpha() > 0.0f) {
                    int top = j22Var.M1.getTop() + j22Var.o3.a;
                    float f = j22Var.a3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = j22Var.b3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = j22Var.a3 - (f2 + j22Var.Z2);
                            j22Var.Z2 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            j22Var.b3 = ofFloat;
                            ofFloat.addUpdateListener(new ts1(this, (byte) 3));
                            j22Var.b3.setInterpolator(q53.f);
                            j22Var.b3.setDuration(200L);
                            j22Var.b3.start();
                            j22Var.a3 = 0.0f;
                            break;
                        }
                    }
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                j22 j22Var = this.b;
                x12 x12Var = j22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
                if (x12Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(ue6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    p42 p42Var = j22Var.v1;
                    if (x12Var == p42Var) {
                        accessibilityNodeInfo.setText(ue6.G(p42Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        t22 t22Var = j22Var.r1;
                        if (x12Var == t22Var) {
                            accessibilityNodeInfo.setText(ue6.G(t22Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
                        }
                    }
                }
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                j22 j22Var = this.b;
                if (j22Var.I0 && j22Var.J0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), gl.M(36.0f) + (gl.M(80.0f) * Integer.bitCount(j22Var.J0))), TLObject.FLAG_30), i2);
                    break;
                } else {
                    super.onMeasure(i, i2);
                    break;
                }
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 1:
                super.setAlpha(f);
                invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationY(f);
                this.b.H1.s();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}

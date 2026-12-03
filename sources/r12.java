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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class r12 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x22 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r12(x22 x22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = x22Var;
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
                x22 x22Var = this.b;
                if (x22Var.L1.getAlpha() > 0.0f) {
                    int top = x22Var.M1.getTop() + x22Var.o3.a;
                    float f = x22Var.a3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = x22Var.b3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = x22Var.a3 - (f2 + x22Var.Z2);
                            x22Var.Z2 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            x22Var.b3 = ofFloat;
                            ofFloat.addUpdateListener(new ht1(this, (byte) 3));
                            x22Var.b3.setInterpolator(k63.f);
                            x22Var.b3.setDuration(200L);
                            x22Var.b3.start();
                            x22Var.a3 = 0.0f;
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
                x22 x22Var = this.b;
                l22 l22Var = x22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
                if (l22Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(qf6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    d52 d52Var = x22Var.v1;
                    if (l22Var == d52Var) {
                        accessibilityNodeInfo.setText(qf6.G(d52Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        h32 h32Var = x22Var.r1;
                        if (l22Var == h32Var) {
                            accessibilityNodeInfo.setText(qf6.G(h32Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                x22 x22Var = this.b;
                if (x22Var.I0 && x22Var.J0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), pl.M(36.0f) + (pl.M(80.0f) * Integer.bitCount(x22Var.J0))), TLObject.FLAG_30), i2);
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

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c02 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f12 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c02(f12 f12Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = f12Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                canvas.save();
                canvas.clipRect(0.0f, this.b.c3, getMeasuredWidth(), getMeasuredHeight());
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
                f12 f12Var = this.b;
                if (f12Var.O1.getAlpha() > 0.0f) {
                    int top = f12Var.P1.getTop() + f12Var.r3.a;
                    float f = f12Var.d3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = f12Var.e3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = f12Var.d3 - (f2 + f12Var.c3);
                            f12Var.c3 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            f12Var.e3 = ofFloat;
                            ofFloat.addUpdateListener(new ds1(this, (byte) 4));
                            f12Var.e3.setInterpolator(q33.f);
                            f12Var.e3.setDuration(200L);
                            f12Var.e3.start();
                            f12Var.d3 = 0.0f;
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
                f12 f12Var = this.b;
                t02 t02Var = f12Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
                if (t02Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(md6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    l32 l32Var = f12Var.y1;
                    if (t02Var == l32Var) {
                        accessibilityNodeInfo.setText(md6.G(l32Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        p12 p12Var = f12Var.u1;
                        if (t02Var == p12Var) {
                            accessibilityNodeInfo.setText(md6.G(p12Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                f12 f12Var = this.b;
                if (f12Var.L0 && f12Var.M0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), pm.M(36.0f) + (pm.M(80.0f) * Integer.bitCount(f12Var.M0))), TLObject.FLAG_30), i2);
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
                this.b.K1.t();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}

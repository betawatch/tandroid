// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rt1 extends bwa {
    public final /* synthetic */ byte R0;
    public final Object S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt1(Context context, AtomicReference atomicReference) {
        super(context);
        this.R0 = (byte) 1;
        this.S0 = atomicReference;
    }

    @Override // bwa
    public final boolean k(CharSequence charSequence) {
        bwa bwaVar;
        switch (this.R0) {
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.S0;
                if (atomicReference != null && (bwaVar = (bwa) atomicReference.get()) != null) {
                    bwaVar.k(charSequence);
                }
                return l(charSequence, false);
            default:
                return super.k(charSequence);
        }
    }

    @Override // bwa, android.view.View
    public final void onAttachedToWindow() {
        switch (this.R0) {
            case 2:
                super.onAttachedToWindow();
                ((ke8) this.S0).s.a();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // bwa, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.R0) {
            case 2:
                super.onDetachedFromWindow();
                ((ke8) this.S0).s.b();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // bwa, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.R0) {
            case 3:
                int rightDrawableX = getRightDrawableX();
                super.onDraw(canvas);
                if (rightDrawableX != getRightDrawableX()) {
                    ((ProfileActivity) this.S0).h4();
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // bwa, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.R0) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.S0;
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                if (isFocusable()) {
                    if (profileActivity.h != null || profileActivity.n != null) {
                        StringBuilder sb = new StringBuilder(getText());
                        if (profileActivity.n != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(profileActivity.n);
                        }
                        if (profileActivity.h != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(profileActivity.h);
                        }
                        accessibilityNodeInfo.setText(sb);
                        break;
                    }
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // bwa
    public final void setTextColor(int i) {
        switch (this.R0) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.S0;
                profileActivity.U5 = i;
                super.setTextColor(so2.f(profileActivity.R5, i, yle.u0(yle.A6, profileActivity.D0)));
                break;
            default:
                super.setTextColor(i);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        bwa bwaVar;
        byte b = this.R0;
        Object obj = this.S0;
        switch (b) {
            case 0:
                super.setTranslationY(f);
                yv1 yv1Var = (yv1) obj;
                if (this == yv1Var.W2[0] && yv1Var.a3[1] != null) {
                    if (yv1Var.h5 && f < 0.0f) {
                        yv1Var.S2.setTranslationY(f / 2.0f);
                        break;
                    } else {
                        yv1Var.S2.setTranslationY(0.0f);
                        break;
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference != null && (bwaVar = (bwa) atomicReference.get()) != null) {
                    bwaVar.setTranslationY(f);
                }
                super.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rt1(byte b, Context context, Object obj) {
        super(context);
        this.R0 = b;
        this.S0 = obj;
    }
}

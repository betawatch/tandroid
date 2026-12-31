// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ts1 extends kpa {
    public final /* synthetic */ byte R0;
    public final Object S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(Context context, AtomicReference atomicReference) {
        super(context);
        this.R0 = (byte) 1;
        this.S0 = atomicReference;
    }

    @Override // kpa
    public final boolean k(CharSequence charSequence) {
        kpa kpaVar;
        switch (this.R0) {
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.S0;
                if (atomicReference != null && (kpaVar = (kpa) atomicReference.get()) != null) {
                    kpaVar.k(charSequence);
                }
                return l(charSequence, false);
            default:
                return super.k(charSequence);
        }
    }

    @Override // kpa, android.view.View
    public final void onAttachedToWindow() {
        switch (this.R0) {
            case 2:
                super.onAttachedToWindow();
                ((t98) this.S0).s.a();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // kpa, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.R0) {
            case 2:
                super.onDetachedFromWindow();
                ((t98) this.S0).s.b();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // kpa, android.view.View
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

    @Override // kpa, android.view.View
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

    @Override // kpa
    public final void setTextColor(int i) {
        switch (this.R0) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.S0;
                profileActivity.U5 = i;
                super.setTextColor(en2.f(profileActivity.R5, i, ave.u0(ave.A6, profileActivity.D0)));
                break;
            default:
                super.setTextColor(i);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        kpa kpaVar;
        byte b = this.R0;
        Object obj = this.S0;
        switch (b) {
            case 0:
                super.setTranslationY(f);
                wu1 wu1Var = (wu1) obj;
                if (this == wu1Var.W2[0] && wu1Var.a3[1] != null) {
                    if (wu1Var.h5 && f < 0.0f) {
                        wu1Var.S2.setTranslationY(f / 2.0f);
                        break;
                    } else {
                        wu1Var.S2.setTranslationY(0.0f);
                        break;
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference != null && (kpaVar = (kpa) atomicReference.get()) != null) {
                    kpaVar.setTranslationY(f);
                }
                super.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ts1(byte b, Context context, Object obj) {
        super(context);
        this.R0 = b;
        this.S0 = obj;
    }
}

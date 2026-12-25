// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class py1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;

    public /* synthetic */ py1(ChatActivityEnterView chatActivityEnterView, float f, float f2, float f3, float f4, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.f;
        float f2 = this.e;
        float f3 = this.d;
        float f4 = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f5 = ChatActivityEnterView.s9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.I7 = pl4.z(1.0f, f4, floatValue, f4);
                chatActivityEnterView.J7 = pl4.z(1.0f, f3, floatValue, f3);
                chatActivityEnterView.K7 = pl4.z(1.0f, f2, floatValue, f2);
                chatActivityEnterView.L7 = pl4.z(1.0f, f, floatValue, f);
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                }
                l lVar = chatActivityEnterView.G2;
                if (lVar != null) {
                    lVar.invalidate();
                }
                chatActivityEnterView.invalidate();
                break;
            default:
                float f6 = ChatActivityEnterView.s9;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float z = pl4.z(f3, f4, floatValue2, f4);
                qpa qpaVar = chatActivityEnterView.t0;
                if (qpaVar != null) {
                    qpaVar.setAlpha(((f - f2) * floatValue2) + f2);
                    chatActivityEnterView.t0.setTranslationX(z);
                }
                chatActivityEnterView.U0.setTranslationX(z);
                chatActivityEnterView.K = z;
                chatActivityEnterView.I2();
                break;
        }
    }
}

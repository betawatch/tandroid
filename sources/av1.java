// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class av1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;

    public /* synthetic */ av1(ChatActivityEnterView chatActivityEnterView, float f, float f2, float f3, float f4, byte b) {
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
                chatActivityEnterView.I7 = vd4.A(1.0f, f4, floatValue, f4);
                chatActivityEnterView.J7 = vd4.A(1.0f, f3, floatValue, f3);
                chatActivityEnterView.K7 = vd4.A(1.0f, f2, floatValue, f2);
                chatActivityEnterView.L7 = vd4.A(1.0f, f, floatValue, f);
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
                float A = vd4.A(f3, f4, floatValue2, f4);
                f7a f7aVar = chatActivityEnterView.t0;
                if (f7aVar != null) {
                    f7aVar.setAlpha(((f - f2) * floatValue2) + f2);
                    chatActivityEnterView.t0.setTranslationX(A);
                }
                chatActivityEnterView.U0.setTranslationX(A);
                chatActivityEnterView.K = A;
                chatActivityEnterView.J2();
                break;
        }
    }
}

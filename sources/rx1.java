// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;

    public /* synthetic */ rx1(ChatActivityEnterView chatActivityEnterView, float f, float f2, float f3, float f4, byte b) {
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
                float f5 = ChatActivityEnterView.j9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.A7 = nk4.z(1.0f, f4, floatValue, f4);
                chatActivityEnterView.B7 = nk4.z(1.0f, f3, floatValue, f3);
                chatActivityEnterView.C7 = nk4.z(1.0f, f2, floatValue, f2);
                chatActivityEnterView.D7 = nk4.z(1.0f, f, floatValue, f);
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
                float f6 = ChatActivityEnterView.j9;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float z = nk4.z(f3, f4, floatValue2, f4);
                zoa zoaVar = chatActivityEnterView.t0;
                if (zoaVar != null) {
                    zoaVar.setAlpha(((f - f2) * floatValue2) + f2);
                    chatActivityEnterView.t0.setTranslationX(z);
                }
                chatActivityEnterView.U0.setTranslationX(z);
                chatActivityEnterView.K = z;
                chatActivityEnterView.C2();
                break;
        }
    }
}

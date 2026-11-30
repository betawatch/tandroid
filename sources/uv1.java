// default package

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uv1(es5 es5Var, fk8 fk8Var, w01 w01Var, float f) {
        this.c = es5Var;
        this.d = fk8Var;
        this.e = w01Var;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                cz1 cz1Var = (cz1) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                int i = ChatActivityEnterView.X7;
                float f2 = chatActivityEnterView.M5;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f2 != 0.0f) {
                    floatValue = Math.max(floatValue, ((chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.T5 = floatValue;
                float interpolation = v43.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f3 = chatActivityEnterView.U5;
                float i2 = Utilities.i((floatValue - f3) / Math.max(60.0f, chatActivityEnterView.V5 - f3), 1.0f, 0.0f);
                cz1Var.w = interpolation;
                cz1Var.x = i2;
                cz1Var.invalidate();
                double radians = Math.toRadians(cz1Var.e());
                chatActivityEnterView.L5.S = ((float) Math.sin(radians)) * f;
                chatActivityEnterView.L5.T = (1.0f - ((float) Math.cos(radians))) * f;
                float f4 = chatActivityEnterView.W5;
                if (floatValue >= f4) {
                    float min = Math.min(1.0f, (floatValue - f4) / 260.0f);
                    cz1Var.y = min;
                    cz1Var.invalidate();
                    chatActivityEnterView.s(min);
                }
                recordCircle.invalidate();
                break;
            default:
                w01 w01Var = (w01) obj;
                ee9 ee9Var = ((es5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o48 o48Var = new o48(new fk8[]{(fk8) obj2});
                w01Var.getClass();
                o48Var.c = w01Var instanceof s01 ? -1 : ee9Var.getCurrentColor();
                o48Var.d = floatValue2 * f;
                o48Var.e = w01Var;
                r08 painting = ee9Var.getPainting();
                if (painting.L == null) {
                    boolean z = true;
                    painting.f.f(new r07(painting, o48Var, z, z, null, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ uv1(ChatActivityEnterView chatActivityEnterView, cz1 cz1Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = cz1Var;
        this.b = f;
        this.e = recordCircle;
    }
}

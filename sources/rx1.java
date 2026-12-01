// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rx1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.b = chatActivityEnterView;
    }

    @Override // android.view.View
    public final float getTranslationX() {
        return this.a;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        this.a = f;
        float M = gl.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = M + chatActivityEnterView.E + chatActivityEnterView.y;
        kx1 kx1Var = chatActivityEnterView.z2;
        float M2 = gl.M((kx1Var == null || kx1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        kx1 kx1Var2 = chatActivityEnterView.z2;
        float alpha = (M2 * (kx1Var2 == null ? 0.0f : kx1Var2.getAlpha())) + f2;
        kx1 kx1Var3 = chatActivityEnterView.m2;
        float M3 = gl.M((kx1Var3 == null || kx1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        kx1 kx1Var4 = chatActivityEnterView.m2;
        super.setTranslationX((M3 * (kx1Var4 != null ? kx1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

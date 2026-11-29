// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dy1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float L = hm.L(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = L + chatActivityEnterView.E + chatActivityEnterView.y;
        wx1 wx1Var = chatActivityEnterView.z2;
        float L2 = hm.L((wx1Var == null || wx1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        wx1 wx1Var2 = chatActivityEnterView.z2;
        float alpha = (L2 * (wx1Var2 == null ? 0.0f : wx1Var2.getAlpha())) + f2;
        wx1 wx1Var3 = chatActivityEnterView.m2;
        float L3 = hm.L((wx1Var3 == null || wx1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        wx1 wx1Var4 = chatActivityEnterView.m2;
        super.setTranslationX((L3 * (wx1Var4 != null ? wx1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

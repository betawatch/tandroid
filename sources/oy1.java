// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oy1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = bm.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = M + chatActivityEnterView.E + chatActivityEnterView.y;
        hy1 hy1Var = chatActivityEnterView.z2;
        float M2 = bm.M((hy1Var == null || hy1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        hy1 hy1Var2 = chatActivityEnterView.z2;
        float alpha = (M2 * (hy1Var2 == null ? 0.0f : hy1Var2.getAlpha())) + f2;
        hy1 hy1Var3 = chatActivityEnterView.m2;
        float M3 = bm.M((hy1Var3 == null || hy1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        hy1 hy1Var4 = chatActivityEnterView.m2;
        super.setTranslationX((M3 * (hy1Var4 != null ? hy1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

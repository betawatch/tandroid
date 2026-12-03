// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fy1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = pl.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = M + chatActivityEnterView.E + chatActivityEnterView.y;
        yx1 yx1Var = chatActivityEnterView.z2;
        float M2 = pl.M((yx1Var == null || yx1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        yx1 yx1Var2 = chatActivityEnterView.z2;
        float alpha = (M2 * (yx1Var2 == null ? 0.0f : yx1Var2.getAlpha())) + f2;
        yx1 yx1Var3 = chatActivityEnterView.m2;
        float M3 = pl.M((yx1Var3 == null || yx1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        yx1 yx1Var4 = chatActivityEnterView.m2;
        super.setTranslationX((M3 * (yx1Var4 != null ? yx1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

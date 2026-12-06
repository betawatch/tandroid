// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jy1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = ul.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = M + chatActivityEnterView.E + chatActivityEnterView.y;
        cy1 cy1Var = chatActivityEnterView.z2;
        float M2 = ul.M((cy1Var == null || cy1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        cy1 cy1Var2 = chatActivityEnterView.z2;
        float alpha = (M2 * (cy1Var2 == null ? 0.0f : cy1Var2.getAlpha())) + f2;
        cy1 cy1Var3 = chatActivityEnterView.m2;
        float M3 = ul.M((cy1Var3 == null || cy1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        cy1 cy1Var4 = chatActivityEnterView.m2;
        super.setTranslationX((M3 * (cy1Var4 != null ? cy1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

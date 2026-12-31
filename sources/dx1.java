// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dx1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = pm.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = M + chatActivityEnterView.H + chatActivityEnterView.y;
        vw1 vw1Var = chatActivityEnterView.C2;
        float M2 = pm.M((vw1Var == null || vw1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        vw1 vw1Var2 = chatActivityEnterView.C2;
        float alpha = (M2 * (vw1Var2 == null ? 0.0f : vw1Var2.getAlpha())) + f2;
        vw1 vw1Var3 = chatActivityEnterView.p2;
        float M3 = pm.M((vw1Var3 == null || vw1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        vw1 vw1Var4 = chatActivityEnterView.p2;
        super.setTranslationX((M3 * (vw1Var4 != null ? vw1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

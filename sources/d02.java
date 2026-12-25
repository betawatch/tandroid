// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d02 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d02(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = cn.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = M + chatActivityEnterView.H + chatActivityEnterView.y;
        vz1 vz1Var = chatActivityEnterView.C2;
        float M2 = cn.M((vz1Var == null || vz1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        vz1 vz1Var2 = chatActivityEnterView.C2;
        float alpha = (M2 * (vz1Var2 == null ? 0.0f : vz1Var2.getAlpha())) + f2;
        vz1 vz1Var3 = chatActivityEnterView.p2;
        float M3 = cn.M((vz1Var3 == null || vz1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        vz1 vz1Var4 = chatActivityEnterView.p2;
        super.setTranslationX((M3 * (vz1Var4 != null ? vz1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

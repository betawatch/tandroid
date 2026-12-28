// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
        float M = nm.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = M + chatActivityEnterView.H + chatActivityEnterView.y;
        vx1 vx1Var = chatActivityEnterView.C2;
        float M2 = nm.M((vx1Var == null || vx1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        vx1 vx1Var2 = chatActivityEnterView.C2;
        float alpha = (M2 * (vx1Var2 == null ? 0.0f : vx1Var2.getAlpha())) + f2;
        vx1 vx1Var3 = chatActivityEnterView.p2;
        float M3 = nm.M((vx1Var3 == null || vx1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        vx1 vx1Var4 = chatActivityEnterView.p2;
        super.setTranslationX((M3 * (vx1Var4 != null ? vx1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

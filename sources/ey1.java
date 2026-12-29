// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ey1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        wx1 wx1Var = chatActivityEnterView.C2;
        float M2 = nm.M((wx1Var == null || wx1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        wx1 wx1Var2 = chatActivityEnterView.C2;
        float alpha = (M2 * (wx1Var2 == null ? 0.0f : wx1Var2.getAlpha())) + f2;
        wx1 wx1Var3 = chatActivityEnterView.p2;
        float M3 = nm.M((wx1Var3 == null || wx1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        wx1 wx1Var4 = chatActivityEnterView.p2;
        super.setTranslationX((M3 * (wx1Var4 != null ? wx1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

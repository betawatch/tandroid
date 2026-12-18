// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hz1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = cm.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = M + chatActivityEnterView.H + chatActivityEnterView.y;
        zy1 zy1Var = chatActivityEnterView.C2;
        float M2 = cm.M((zy1Var == null || zy1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        zy1 zy1Var2 = chatActivityEnterView.C2;
        float alpha = (M2 * (zy1Var2 == null ? 0.0f : zy1Var2.getAlpha())) + f2;
        zy1 zy1Var3 = chatActivityEnterView.p2;
        float M3 = cm.M((zy1Var3 == null || zy1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        zy1 zy1Var4 = chatActivityEnterView.p2;
        super.setTranslationX((M3 * (zy1Var4 != null ? zy1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

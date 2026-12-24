// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f02 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f02(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        xz1 xz1Var = chatActivityEnterView.C2;
        float M2 = cn.M((xz1Var == null || xz1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        xz1 xz1Var2 = chatActivityEnterView.C2;
        float alpha = (M2 * (xz1Var2 == null ? 0.0f : xz1Var2.getAlpha())) + f2;
        xz1 xz1Var3 = chatActivityEnterView.p2;
        float M3 = cn.M((xz1Var3 == null || xz1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        xz1 xz1Var4 = chatActivityEnterView.p2;
        super.setTranslationX((M3 * (xz1Var4 != null ? xz1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

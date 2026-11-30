// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fx1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        float M = gl.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = M + chatActivityEnterView.E + chatActivityEnterView.y;
        yw1 yw1Var = chatActivityEnterView.z2;
        float M2 = gl.M((yw1Var == null || yw1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        yw1 yw1Var2 = chatActivityEnterView.z2;
        float alpha = (M2 * (yw1Var2 == null ? 0.0f : yw1Var2.getAlpha())) + f2;
        yw1 yw1Var3 = chatActivityEnterView.m2;
        float M3 = gl.M((yw1Var3 == null || yw1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        yw1 yw1Var4 = chatActivityEnterView.m2;
        super.setTranslationX((M3 * (yw1Var4 != null ? yw1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

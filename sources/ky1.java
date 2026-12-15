// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ky1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        dy1 dy1Var = chatActivityEnterView.z2;
        float M2 = bm.M((dy1Var == null || dy1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        dy1 dy1Var2 = chatActivityEnterView.z2;
        float alpha = (M2 * (dy1Var2 == null ? 0.0f : dy1Var2.getAlpha())) + f2;
        dy1 dy1Var3 = chatActivityEnterView.m2;
        float M3 = bm.M((dy1Var3 == null || dy1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        dy1 dy1Var4 = chatActivityEnterView.m2;
        super.setTranslationX((M3 * (dy1Var4 != null ? dy1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        float M = ol.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = M + chatActivityEnterView.E + chatActivityEnterView.y;
        xx1 xx1Var = chatActivityEnterView.z2;
        float M2 = ol.M((xx1Var == null || xx1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        xx1 xx1Var2 = chatActivityEnterView.z2;
        float alpha = (M2 * (xx1Var2 == null ? 0.0f : xx1Var2.getAlpha())) + f2;
        xx1 xx1Var3 = chatActivityEnterView.m2;
        float M3 = ol.M((xx1Var3 == null || xx1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        xx1 xx1Var4 = chatActivityEnterView.m2;
        super.setTranslationX((M3 * (xx1Var4 != null ? xx1Var4.getAlpha() : 0.0f)) + alpha);
    }
}

// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class l9b extends FrameLayout {
    public final /* synthetic */ float a;
    public final /* synthetic */ m9b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9b(m9b m9bVar, Context context, float f) {
        super(context);
        this.b = m9bVar;
        this.a = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u31.a(this.b.c, new ty(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u31.h(this.b.c);
    }
}

// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class f7b extends FrameLayout {
    public final /* synthetic */ float a;
    public final /* synthetic */ g7b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7b(g7b g7bVar, Context context, float f) {
        super(context);
        this.b = g7bVar;
        this.a = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h31.a(this.b.c, new fy(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h31.h(this.b.c);
    }
}

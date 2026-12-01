// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class e7b extends FrameLayout {
    public final /* synthetic */ float a;
    public final /* synthetic */ f7b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7b(f7b f7bVar, Context context, float f) {
        super(context);
        this.b = f7bVar;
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

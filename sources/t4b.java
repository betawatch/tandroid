// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class t4b extends FrameLayout {
    public final /* synthetic */ float a;
    public final /* synthetic */ u4b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4b(u4b u4bVar, Context context, float f) {
        super(context);
        this.b = u4bVar;
        this.a = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w21.a(this.b.c, new s10(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w21.h(this.b.c);
    }
}

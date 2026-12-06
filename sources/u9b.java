// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class u9b extends FrameLayout {
    public final /* synthetic */ float a;
    public final /* synthetic */ v9b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9b(v9b v9bVar, Context context, float f) {
        super(context);
        this.b = v9bVar;
        this.a = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z31.a(this.b.c, new yy(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z31.h(this.b.c);
    }
}

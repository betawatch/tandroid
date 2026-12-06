// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bgb extends va6 {
    public final /* synthetic */ dgb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgb(dgb dgbVar, Context context, float f) {
        super(context, f);
        this.u0 = dgbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}

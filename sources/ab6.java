// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ab6 extends uu8 {
    public final /* synthetic */ kb6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab6(kb6 kb6Var, Context context, ule uleVar) {
        super(uleVar, context, true);
        this.a0 = kb6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}

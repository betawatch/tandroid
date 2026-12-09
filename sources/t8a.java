// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t8a extends dt8 {
    public final /* synthetic */ u8a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8a(u8a u8aVar, Context context) {
        super(2, null, context);
        this.N = u8aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        u8a u8aVar = this.N;
        if (u8aVar.getParent() instanceof View) {
            ((View) u8aVar.getParent()).invalidate();
        }
    }
}

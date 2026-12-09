// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qpa extends era {
    public final /* synthetic */ kra h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qpa(kra kraVar, Context context) {
        super(kraVar, context);
        this.h = kraVar;
    }

    @Override // mf9
    public final void f() {
        super.f();
        kra kraVar = this.h;
        eqa R = kraVar.R(0);
        if (R == null || R.n.getVisibility() != 0) {
            return;
        }
        kraVar.L.f();
    }
}

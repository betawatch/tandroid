// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class joa extends vpa {
    public final /* synthetic */ bqa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public joa(bqa bqaVar, Context context) {
        super(bqaVar, context);
        this.h = bqaVar;
    }

    @Override // yd9
    public final void f() {
        super.f();
        bqa bqaVar = this.h;
        xoa R = bqaVar.R(0);
        if (R == null || R.n.getVisibility() != 0) {
            return;
        }
        bqaVar.L.f();
    }
}

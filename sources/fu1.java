// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fu1 extends fy1 {
    public final /* synthetic */ byte f;
    public boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu1(Context context, dx5 dx5Var, Bundle bundle, byte b) {
        super(context, dx5Var, bundle);
        this.f = b;
    }

    @Override // fy1
    public final void a() {
        switch (this.f) {
            case 0:
                if (!this.h) {
                    this.h = true;
                    super.a();
                    break;
                }
                break;
            default:
                if (!this.h) {
                    this.h = true;
                    super.a();
                    break;
                }
                break;
        }
    }
}

// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d22 extends i02 {
    public final /* synthetic */ b32 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d22(b32 b32Var, rxb rxbVar, Context context) {
        super(R.drawable.send_plane_24, rxbVar, context, false);
        this.z0 = b32Var;
    }

    @Override // i02
    public final boolean b() {
        return false;
    }

    @Override // i02
    public final boolean c() {
        return !this.z0.d2;
    }

    @Override // i02
    public final int getFillColor() {
        return vxb.u0(vxb.M5, this.z0.a);
    }
}

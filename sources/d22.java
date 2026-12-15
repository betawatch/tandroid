// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d22 extends i02 {
    public final /* synthetic */ b32 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d22(b32 b32Var, yxb yxbVar, Context context) {
        super(R.drawable.send_plane_24, yxbVar, context, false);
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
        return cyb.u0(cyb.M5, this.z0.a);
    }
}

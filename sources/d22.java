// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d22 extends i02 {
    public final /* synthetic */ b32 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d22(b32 b32Var, cyb cybVar, Context context) {
        super(R.drawable.send_plane_24, cybVar, context, false);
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
        return gyb.u0(gyb.M5, this.z0.a);
    }
}

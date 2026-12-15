// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d22 extends i02 {
    public final /* synthetic */ b32 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d22(b32 b32Var, ayb aybVar, Context context) {
        super(R.drawable.send_plane_24, aybVar, context, false);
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
        return eyb.u0(eyb.M5, this.z0.a);
    }
}

// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l12 extends pz1 {
    public final /* synthetic */ j22 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l12(j22 j22Var, ysb ysbVar, Context context) {
        super(R.drawable.send_plane_24, ysbVar, context, false);
        this.z0 = j22Var;
    }

    @Override // pz1
    public final boolean b() {
        return false;
    }

    @Override // pz1
    public final boolean c() {
        return !this.z0.d2;
    }

    @Override // pz1
    public final int getFillColor() {
        return ctb.v0(ctb.S5, this.z0.a);
    }
}

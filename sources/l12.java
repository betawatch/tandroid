// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class l12 extends pz1 {
    public final /* synthetic */ j22 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l12(j22 j22Var, atb atbVar, Context context) {
        super(R.drawable.send_plane_24, atbVar, context, false);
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
        return etb.v0(etb.S5, this.z0.a);
    }
}

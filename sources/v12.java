// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v12 extends a02 {
    public final /* synthetic */ o22 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v12(o22 o22Var, wqb wqbVar, Context context) {
        super(R.drawable.send_plane_24, wqbVar, context, false);
        this.z0 = o22Var;
    }

    @Override // a02
    public final boolean b() {
        return false;
    }

    @Override // a02
    public final boolean c() {
        return !this.z0.R2;
    }

    @Override // a02
    public final int getFillColor() {
        return brb.v0(brb.S5, this.z0.J0);
    }
}

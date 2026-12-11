// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d22 extends i02 {
    public final /* synthetic */ b32 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d22(b32 b32Var, ewb ewbVar, Context context) {
        super(R.drawable.send_plane_24, ewbVar, context, false);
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
        return jwb.w0(jwb.S5, this.z0.a);
    }
}

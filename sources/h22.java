// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h22 extends l02 {
    public final /* synthetic */ f32 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h22(f32 f32Var, iwb iwbVar, Context context) {
        super(R.drawable.send_plane_24, iwbVar, context, false);
        this.z0 = f32Var;
    }

    @Override // l02
    public final boolean b() {
        return false;
    }

    @Override // l02
    public final boolean c() {
        return !this.z0.d2;
    }

    @Override // l02
    public final int getFillColor() {
        return nwb.w0(nwb.S5, this.z0.a);
    }
}

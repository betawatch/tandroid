// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v32 extends z12 {
    public final /* synthetic */ t42 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v32(t42 t42Var, krd krdVar, Context context) {
        super(R.drawable.send_plane_24, krdVar, context, false);
        this.C0 = t42Var;
    }

    @Override // z12
    public final boolean b() {
        return false;
    }

    @Override // z12
    public final boolean c() {
        return !this.C0.g2;
    }

    @Override // z12
    public final int getFillColor() {
        return ord.u0(ord.M5, this.C0.a);
    }
}

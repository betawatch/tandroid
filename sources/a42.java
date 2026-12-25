// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a42 extends e22 {
    public final /* synthetic */ y42 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a42(y42 y42Var, z6c z6cVar, Context context) {
        super(R.drawable.send_plane_24, z6cVar, context, false);
        this.C0 = y42Var;
    }

    @Override // e22
    public final boolean b() {
        return false;
    }

    @Override // e22
    public final boolean c() {
        return !this.C0.g2;
    }

    @Override // e22
    public final int getFillColor() {
        return d7c.u0(d7c.M5, this.C0.a);
    }
}

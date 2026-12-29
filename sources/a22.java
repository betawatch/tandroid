// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a22 extends f02 {
    public final /* synthetic */ w22 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a22(w22 w22Var, ule uleVar, Context context) {
        super(R.drawable.send_plane_24, uleVar, context, false);
        this.C0 = w22Var;
    }

    @Override // f02
    public final boolean b() {
        return false;
    }

    @Override // f02
    public final boolean c() {
        return !this.C0.g2;
    }

    @Override // f02
    public final int getFillColor() {
        return yle.u0(yle.M5, this.C0.a);
    }
}

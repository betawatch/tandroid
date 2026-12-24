// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c42 extends g22 {
    public final /* synthetic */ a52 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(a52 a52Var, h8c h8cVar, Context context) {
        super(R.drawable.send_plane_24, h8cVar, context, false);
        this.C0 = a52Var;
    }

    @Override // g22
    public final boolean b() {
        return false;
    }

    @Override // g22
    public final boolean c() {
        return !this.C0.g2;
    }

    @Override // g22
    public final int getFillColor() {
        return l8c.u0(l8c.M5, this.C0.a);
    }
}

// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d22 extends h02 {
    public final /* synthetic */ b32 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d22(b32 b32Var, nvb nvbVar, Context context) {
        super(R.drawable.send_plane_24, nvbVar, context, false);
        this.z0 = b32Var;
    }

    @Override // h02
    public final boolean b() {
        return false;
    }

    @Override // h02
    public final boolean c() {
        return !this.z0.d2;
    }

    @Override // h02
    public final int getFillColor() {
        return svb.w0(svb.S5, this.z0.a);
    }
}

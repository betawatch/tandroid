// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u32 extends y12 {
    public final /* synthetic */ s42 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u32(s42 s42Var, bqd bqdVar, Context context) {
        super(R.drawable.send_plane_24, bqdVar, context, false);
        this.C0 = s42Var;
    }

    @Override // y12
    public final boolean b() {
        return false;
    }

    @Override // y12
    public final boolean c() {
        return !this.C0.g2;
    }

    @Override // y12
    public final int getFillColor() {
        return fqd.u0(fqd.M5, this.C0.a);
    }
}

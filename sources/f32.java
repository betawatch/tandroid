// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f32 extends j12 {
    public final /* synthetic */ d42 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f32(d42 d42Var, f6c f6cVar, Context context) {
        super(R.drawable.send_plane_24, f6cVar, context, false);
        this.C0 = d42Var;
    }

    @Override // j12
    public final boolean b() {
        return false;
    }

    @Override // j12
    public final boolean c() {
        return !this.C0.g2;
    }

    @Override // j12
    public final int getFillColor() {
        return j6c.u0(j6c.M5, this.C0.a);
    }
}

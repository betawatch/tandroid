// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em3 implements tp3, cz2 {
    public final /* synthetic */ im3 a;

    public /* synthetic */ em3(im3 im3Var) {
        this.a = im3Var;
    }

    @Override // tp3
    public final boolean I() {
        return false;
    }

    @Override // cz2
    public final void b(TLRPC.User user) {
        this.a.y0(user);
    }

    @Override // tp3
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((zs7) arrayList.get(0)).a;
        if (!dm3.D(j)) {
            return true;
        }
        im3 im3Var = this.a;
        im3Var.y0(im3Var.getMessagesController().b2(Long.valueOf(j)));
        return true;
    }

    @Override // tp3
    public final boolean w(zp3 zp3Var) {
        return false;
    }
}

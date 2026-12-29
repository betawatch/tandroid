// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l09 extends noa {
    public final /* synthetic */ m09 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l09(m09 m09Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = m09Var;
    }

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            nm.i3(new zw8(this, sp6Var, i, (byte) 18), 250L);
        }
    }
}

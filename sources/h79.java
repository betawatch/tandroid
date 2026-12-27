// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h79 extends bxa {
    public final /* synthetic */ i79 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h79(i79 i79Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = i79Var;
    }

    @Override // bxa
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            an.i3(new g49(this, fv6Var, i, (byte) 16), 250L);
        }
    }
}

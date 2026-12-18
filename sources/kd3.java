// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kd3 extends tva {
    public final /* synthetic */ ld3 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd3(ld3 ld3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = ld3Var;
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            cm.g3(new xy2(this, cu6Var, i), 250L);
        }
    }
}

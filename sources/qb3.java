// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qb3 extends gma {
    public final /* synthetic */ rb3 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb3(rb3 rb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = rb3Var;
    }

    @Override // gma
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            am.g3(new gx2(this, vn6Var, i), 250L);
        }
    }
}

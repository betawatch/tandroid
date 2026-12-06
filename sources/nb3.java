// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nb3 extends qla {
    public final /* synthetic */ ob3 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb3(ob3 ob3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = ob3Var;
    }

    @Override // qla
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            ul.f3(new dx2(this, qm6Var, i), 250L);
        }
    }
}

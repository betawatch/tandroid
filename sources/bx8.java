// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bx8 extends qla {
    public final /* synthetic */ cx8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx8(cx8 cx8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = cx8Var;
    }

    @Override // qla
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            ul.f3(new yo8(this, qm6Var, i, (byte) 25), 250L);
        }
    }
}

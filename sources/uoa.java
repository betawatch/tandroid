// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class uoa extends qla {
    public final /* synthetic */ e Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uoa(Context context, String str, String str2, nvb nvbVar, e eVar) {
        super(context, null, str, false, str2, false, nvbVar);
        this.Q2 = eVar;
    }

    @Override // qla
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        ul.f3(new j69(this.Q2, qm6Var, i, (byte) 9), 100L);
    }
}

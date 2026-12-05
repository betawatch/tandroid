// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nsc extends k06 {
    public final /* synthetic */ TLRPC.User i1;
    public final /* synthetic */ TLRPC.Chat j1;
    public final /* synthetic */ String k1;
    public final /* synthetic */ TLRPC.InputPeer l1;
    public final /* synthetic */ boolean m1;
    public final /* synthetic */ boolean n1;
    public final /* synthetic */ Activity o1;
    public final /* synthetic */ e p1;
    public final /* synthetic */ k5 q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nsc(Context context, TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, String str, TLRPC.InputPeer inputPeer, boolean z, boolean z2, Activity activity, e eVar, k5 k5Var) {
        super(context, chat);
        this.i1 = user;
        this.j1 = chat2;
        this.k1 = str;
        this.l1 = inputPeer;
        this.m1 = z;
        this.n1 = z2;
        this.o1 = activity;
        this.p1 = eVar;
        this.q1 = k5Var;
    }

    @Override // k06
    public final void y0() {
        psc.b(this.i1, this.j1, this.k1, this.l1, true, this.m1, this.n1, false, this.o1, this.p1, this.q1, false, false, false);
    }
}

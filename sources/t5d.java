// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t5d extends x76 {
    public final /* synthetic */ TLRPC.User l1;
    public final /* synthetic */ TLRPC.Chat m1;
    public final /* synthetic */ String n1;
    public final /* synthetic */ TLRPC.InputPeer o1;
    public final /* synthetic */ boolean p1;
    public final /* synthetic */ boolean q1;
    public final /* synthetic */ boolean r1;
    public final /* synthetic */ Activity s1;
    public final /* synthetic */ e t1;
    public final /* synthetic */ k5 u1;
    public final /* synthetic */ boolean v1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5d(Context context, TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, String str, TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3, Activity activity, e eVar, k5 k5Var, boolean z4) {
        super(context, chat);
        this.l1 = user;
        this.m1 = chat2;
        this.n1 = str;
        this.o1 = inputPeer;
        this.p1 = z;
        this.q1 = z2;
        this.r1 = z3;
        this.s1 = activity;
        this.t1 = eVar;
        this.u1 = k5Var;
        this.v1 = z4;
    }

    @Override // x76
    public final void x0() {
        u5d.b(this.l1, this.m1, this.n1, this.o1, false, this.p1, this.q1, this.r1, this.s1, this.t1, this.u1, false, true, this.v1);
    }
}

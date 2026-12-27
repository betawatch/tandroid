// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jre extends x86 {
    public final /* synthetic */ TLRPC.User l1;
    public final /* synthetic */ TLRPC.Chat m1;
    public final /* synthetic */ String n1;
    public final /* synthetic */ TLRPC.InputPeer o1;
    public final /* synthetic */ boolean p1;
    public final /* synthetic */ boolean q1;
    public final /* synthetic */ Activity r1;
    public final /* synthetic */ e s1;
    public final /* synthetic */ k5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jre(Context context, TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, String str, TLRPC.InputPeer inputPeer, boolean z, boolean z2, Activity activity, e eVar, k5 k5Var) {
        super(context, chat);
        this.l1 = user;
        this.m1 = chat2;
        this.n1 = str;
        this.o1 = inputPeer;
        this.p1 = z;
        this.q1 = z2;
        this.r1 = activity;
        this.s1 = eVar;
        this.t1 = k5Var;
    }

    @Override // x86
    public final void z0() {
        lre.b(this.l1, this.m1, this.n1, this.o1, true, this.p1, this.q1, false, this.r1, this.s1, this.t1, false, false, false);
    }
}

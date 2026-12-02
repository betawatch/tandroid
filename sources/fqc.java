// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class fqc extends fz5 {
    public final /* synthetic */ TLRPC.User i1;
    public final /* synthetic */ TLRPC.Chat j1;
    public final /* synthetic */ String k1;
    public final /* synthetic */ TLRPC.InputPeer l1;
    public final /* synthetic */ boolean m1;
    public final /* synthetic */ boolean n1;
    public final /* synthetic */ boolean o1;
    public final /* synthetic */ Activity p1;
    public final /* synthetic */ e q1;
    public final /* synthetic */ k5 r1;
    public final /* synthetic */ boolean s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fqc(Context context, TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, String str, TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3, Activity activity, e eVar, k5 k5Var, boolean z4) {
        super(context, chat);
        this.i1 = user;
        this.j1 = chat2;
        this.k1 = str;
        this.l1 = inputPeer;
        this.m1 = z;
        this.n1 = z2;
        this.o1 = z3;
        this.p1 = activity;
        this.q1 = eVar;
        this.r1 = k5Var;
        this.s1 = z4;
    }

    @Override // fz5
    public final void y0() {
        gqc.b(this.i1, this.j1, this.k1, this.l1, false, this.m1, this.n1, this.o1, this.p1, this.q1, this.r1, false, true, this.s1);
    }
}

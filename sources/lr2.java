// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr2 implements ql7, nl7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kv7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lr2(de deVar, e eVar, int i, long j, boolean z) {
        this.d = deVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // nl7
    public final void n(boolean z) {
        nm3 nm3Var = (nm3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        nm3Var.a4(this.a, this.b, chat, this.c, z);
    }

    @Override // ql7
    public final void run(long j) {
        de deVar = (de) this.d;
        e eVar = (e) this.e;
        deVar.dismiss();
        if (j == 0) {
            return;
        }
        ij7.s1(this.a).Z2(-j, this.b, false, this.c, new tz((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ lr2(nm3 nm3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = nm3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}

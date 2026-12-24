// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt2 implements ys7, vs7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ f38 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tt2(ef efVar, e eVar, int i, long j, boolean z) {
        this.d = efVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // vs7
    public final void p(boolean z) {
        gq3 gq3Var = (gq3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        gq3Var.h4(this.a, this.b, chat, this.c, z);
    }

    @Override // ys7
    public final void run(long j) {
        ef efVar = (ef) this.d;
        e eVar = (e) this.e;
        efVar.dismiss();
        if (j == 0) {
            return;
        }
        pq7.v1(this.a).c3(-j, this.b, false, this.c, new a10((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ tt2(gq3 gq3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = gq3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}

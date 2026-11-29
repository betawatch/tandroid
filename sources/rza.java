// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rza implements rfc {
    public final /* synthetic */ e0b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ kfc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ wqb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ rza(e0b e0bVar, long j, int i, boolean[] zArr, kfc kfcVar, Context context, wqb wqbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = e0bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = kfcVar;
        this.f = context;
        this.g = wqbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // rfc
    public final void a(Object obj) {
        rfc rfcVar = (rfc) obj;
        e0b e0bVar = this.a;
        long j = e0bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        kfc kfcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            e0bVar.Z(str, chatInvite, new iya(rfcVar, zArr, kfcVar));
            return;
        }
        boolean j5 = ye7.t1(this.c).j5();
        Context context = this.f;
        wqb wqbVar = this.g;
        if (j5) {
            boolean[] zArr2 = {false};
            x1b x1bVar = new x1b(context, wqbVar, j2, 1, chatInvite.title, new vc7((Object) e0bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) kfcVar, (Object) rfcVar, (byte) 18), 0L);
            x1bVar.setOnDismissListener(new mv0(e0bVar, rfcVar, zArr2, zArr, kfcVar, (byte) 2));
            x1bVar.show();
            return;
        }
        if (rfcVar != null) {
            rfcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            kfcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        e0b.d0(context, wqbVar);
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jza implements gfc {
    public final /* synthetic */ wza a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ zec e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ kqb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ jza(wza wzaVar, long j, int i, boolean[] zArr, zec zecVar, Context context, kqb kqbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = wzaVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = zecVar;
        this.f = context;
        this.g = kqbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // gfc
    public final void a(Object obj) {
        gfc gfcVar = (gfc) obj;
        wza wzaVar = this.a;
        long j = wzaVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        zec zecVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            wzaVar.Z(str, chatInvite, new bya(gfcVar, zArr, zecVar));
            return;
        }
        boolean i5 = ce7.s1(this.c).i5();
        Context context = this.f;
        kqb kqbVar = this.g;
        if (i5) {
            boolean[] zArr2 = {false};
            r1b r1bVar = new r1b(context, kqbVar, j2, 1, chatInvite.title, new zb7((Object) wzaVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) zecVar, (Object) gfcVar, (byte) 18), 0L);
            r1bVar.setOnDismissListener(new mu0(wzaVar, gfcVar, zArr2, zArr, zecVar, (byte) 2));
            r1bVar.show();
            return;
        }
        if (gfcVar != null) {
            gfcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            zecVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        wza.d0(context, kqbVar);
    }
}

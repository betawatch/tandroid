// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lgb implements kyc {
    public final /* synthetic */ ygb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ dyc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ h8c g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ lgb(ygb ygbVar, long j, int i, boolean[] zArr, dyc dycVar, Context context, h8c h8cVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = ygbVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = dycVar;
        this.f = context;
        this.g = h8cVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // kyc
    public final void a(Object obj) {
        kyc kycVar = (kyc) obj;
        ygb ygbVar = this.a;
        long j = ygbVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        dyc dycVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            ygbVar.Z(str, chatInvite, new cfb(kycVar, zArr, dycVar));
            return;
        }
        boolean n5 = pq7.v1(this.c).n5();
        Context context = this.f;
        h8c h8cVar = this.g;
        if (n5) {
            boolean[] zArr2 = {false};
            sib sibVar = new sib(context, h8cVar, j2, 1, chatInvite.title, new lo7((Object) ygbVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) dycVar, (Object) kycVar, (byte) 17), 0L);
            sibVar.setOnDismissListener(new ix0(ygbVar, kycVar, zArr2, zArr, dycVar, (byte) 2));
            sibVar.show();
            return;
        }
        if (kycVar != null) {
            kycVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            dycVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        ygb.d0(context, h8cVar);
    }
}

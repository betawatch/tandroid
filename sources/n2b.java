// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n2b implements pic {
    public final /* synthetic */ b3b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ iic e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ rtb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ n2b(b3b b3bVar, long j, int i, boolean[] zArr, iic iicVar, Context context, rtb rtbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = b3bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = iicVar;
        this.f = context;
        this.g = rtbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // pic
    public final void a(Object obj) {
        pic picVar = (pic) obj;
        b3b b3bVar = this.a;
        long j = b3bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        iic iicVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            b3bVar.Z(str, chatInvite, new f1b(picVar, zArr, iicVar));
            return;
        }
        boolean h5 = yg7.s1(this.c).h5();
        Context context = this.f;
        rtb rtbVar = this.g;
        if (h5) {
            boolean[] zArr2 = {false};
            u4b u4bVar = new u4b(context, rtbVar, j2, 1, chatInvite.title, new ue7((Object) b3bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) iicVar, (Object) picVar, (byte) 18), 0L);
            u4bVar.setOnDismissListener(new kv0(b3bVar, picVar, zArr2, zArr, iicVar, (byte) 2));
            u4bVar.show();
            return;
        }
        if (picVar != null) {
            picVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            iicVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        b3b.d0(context, rtbVar);
    }
}

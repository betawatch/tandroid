// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n8b implements cqc {
    public final /* synthetic */ a9b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ vpc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ k0c g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ n8b(a9b a9bVar, long j, int i, boolean[] zArr, vpc vpcVar, Context context, k0c k0cVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = a9bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = vpcVar;
        this.f = context;
        this.g = k0cVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // cqc
    public final void a(Object obj) {
        cqc cqcVar = (cqc) obj;
        a9b a9bVar = this.a;
        long j = a9bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        vpc vpcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            a9bVar.Z(str, chatInvite, new f7b(cqcVar, zArr, vpcVar));
            return;
        }
        boolean l5 = pk7.u1(this.c).l5();
        Context context = this.f;
        k0c k0cVar = this.g;
        if (l5) {
            boolean[] zArr2 = {false};
            uab uabVar = new uab(context, k0cVar, j2, 1, chatInvite.title, new li7((Object) a9bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) vpcVar, (Object) cqcVar, (byte) 17), 0L);
            uabVar.setOnDismissListener(new rv0(a9bVar, cqcVar, zArr2, zArr, vpcVar, (byte) 2));
            uabVar.show();
            return;
        }
        if (cqcVar != null) {
            cqcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            vpcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        a9b.d0(context, k0cVar);
    }
}

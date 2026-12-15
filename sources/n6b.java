// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n6b implements qmc {
    public final /* synthetic */ a7b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ jmc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ rxb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ n6b(a7b a7bVar, long j, int i, boolean[] zArr, jmc jmcVar, Context context, rxb rxbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = a7bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = jmcVar;
        this.f = context;
        this.g = rxbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // qmc
    public final void a(Object obj) {
        qmc qmcVar = (qmc) obj;
        a7b a7bVar = this.a;
        long j = a7bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        jmc jmcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            a7bVar.Z(str, chatInvite, new f5b(qmcVar, zArr, jmcVar));
            return;
        }
        boolean j5 = ij7.s1(this.c).j5();
        Context context = this.f;
        rxb rxbVar = this.g;
        if (j5) {
            boolean[] zArr2 = {false};
            v8b v8bVar = new v8b(context, rxbVar, j2, 1, chatInvite.title, new bh7((Object) a7bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) jmcVar, (Object) qmcVar, (byte) 18), 0L);
            v8bVar.setOnDismissListener(new vv0(a7bVar, qmcVar, zArr2, zArr, jmcVar, (byte) 2));
            v8bVar.show();
            return;
        }
        if (qmcVar != null) {
            qmcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            jmcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        a7b.d0(context, rxbVar);
    }
}

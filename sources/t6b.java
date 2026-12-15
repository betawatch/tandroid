// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t6b implements cnc {
    public final /* synthetic */ g7b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ vmc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ cyb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ t6b(g7b g7bVar, long j, int i, boolean[] zArr, vmc vmcVar, Context context, cyb cybVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = g7bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = vmcVar;
        this.f = context;
        this.g = cybVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // cnc
    public final void a(Object obj) {
        cnc cncVar = (cnc) obj;
        g7b g7bVar = this.a;
        long j = g7bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        vmc vmcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            g7bVar.Z(str, chatInvite, new l5b(cncVar, zArr, vmcVar));
            return;
        }
        boolean j5 = oj7.s1(this.c).j5();
        Context context = this.f;
        cyb cybVar = this.g;
        if (j5) {
            boolean[] zArr2 = {false};
            b9b b9bVar = new b9b(context, cybVar, j2, 1, chatInvite.title, new hh7((Object) g7bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) vmcVar, (Object) cncVar, (byte) 18), 0L);
            b9bVar.setOnDismissListener(new vv0(g7bVar, cncVar, zArr2, zArr, vmcVar, (byte) 2));
            b9bVar.show();
            return;
        }
        if (cncVar != null) {
            cncVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            vmcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        g7b.d0(context, cybVar);
    }
}

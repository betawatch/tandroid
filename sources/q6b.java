// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q6b implements xmc {
    public final /* synthetic */ d7b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ qmc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ yxb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ q6b(d7b d7bVar, long j, int i, boolean[] zArr, qmc qmcVar, Context context, yxb yxbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = d7bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = qmcVar;
        this.f = context;
        this.g = yxbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // xmc
    public final void a(Object obj) {
        xmc xmcVar = (xmc) obj;
        d7b d7bVar = this.a;
        long j = d7bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        qmc qmcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            d7bVar.Z(str, chatInvite, new i5b(xmcVar, zArr, qmcVar));
            return;
        }
        boolean j5 = lj7.s1(this.c).j5();
        Context context = this.f;
        yxb yxbVar = this.g;
        if (j5) {
            boolean[] zArr2 = {false};
            y8b y8bVar = new y8b(context, yxbVar, j2, 1, chatInvite.title, new eh7((Object) d7bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) qmcVar, (Object) xmcVar, (byte) 18), 0L);
            y8bVar.setOnDismissListener(new vv0(d7bVar, xmcVar, zArr2, zArr, qmcVar, (byte) 2));
            y8bVar.show();
            return;
        }
        if (xmcVar != null) {
            xmcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            qmcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        d7b.d0(context, yxbVar);
    }
}

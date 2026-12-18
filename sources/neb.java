// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class neb implements yvc {
    public final /* synthetic */ afb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ rvc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ f6c g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ neb(afb afbVar, long j, int i, boolean[] zArr, rvc rvcVar, Context context, f6c f6cVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = afbVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = rvcVar;
        this.f = context;
        this.g = f6cVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // yvc
    public final void a(Object obj) {
        yvc yvcVar = (yvc) obj;
        afb afbVar = this.a;
        long j = afbVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        rvc rvcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            afbVar.Z(str, chatInvite, new fdb(yvcVar, zArr, rvcVar));
            return;
        }
        boolean j5 = ep7.s1(this.c).j5();
        Context context = this.f;
        f6c f6cVar = this.g;
        if (j5) {
            boolean[] zArr2 = {false};
            ugb ugbVar = new ugb(context, f6cVar, j2, 1, chatInvite.title, new wm7((Object) afbVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) rvcVar, (Object) yvcVar, (byte) 18), 0L);
            ugbVar.setOnDismissListener(new jw0(afbVar, yvcVar, zArr2, zArr, rvcVar, (byte) 2));
            ugbVar.show();
            return;
        }
        if (yvcVar != null) {
            yvcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            rvcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        afb.d0(context, f6cVar);
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fgb implements qhe {
    public final /* synthetic */ sgb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ jhe e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ krd g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ fgb(sgb sgbVar, long j, int i, boolean[] zArr, jhe jheVar, Context context, krd krdVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = sgbVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = jheVar;
        this.f = context;
        this.g = krdVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // qhe
    public final void a(Object obj) {
        qhe qheVar = (qhe) obj;
        sgb sgbVar = this.a;
        long j = sgbVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        jhe jheVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            sgbVar.Z(str, chatInvite, new web(qheVar, zArr, jheVar));
            return;
        }
        boolean p5 = kq7.w1(this.c).p5();
        Context context = this.f;
        krd krdVar = this.g;
        if (p5) {
            boolean[] zArr2 = {false};
            lib libVar = new lib(context, krdVar, j2, 1, chatInvite.title, new bo7((Object) sgbVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) jheVar, (Object) qheVar, (byte) 17), 0L);
            libVar.setOnDismissListener(new dx0(sgbVar, qheVar, zArr2, zArr, jheVar, (byte) 2));
            libVar.show();
            return;
        }
        if (qheVar != null) {
            qheVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            jheVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        sgb.d0(context, krdVar);
    }
}

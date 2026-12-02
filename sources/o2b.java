// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o2b implements qic {
    public final /* synthetic */ c3b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ jic e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ stb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ o2b(c3b c3bVar, long j, int i, boolean[] zArr, jic jicVar, Context context, stb stbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = c3bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = jicVar;
        this.f = context;
        this.g = stbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // qic
    public final void a(Object obj) {
        qic qicVar = (qic) obj;
        c3b c3bVar = this.a;
        long j = c3bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        jic jicVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            c3bVar.Z(str, chatInvite, new g1b(qicVar, zArr, jicVar));
            return;
        }
        boolean h5 = zg7.s1(this.c).h5();
        Context context = this.f;
        stb stbVar = this.g;
        if (h5) {
            boolean[] zArr2 = {false};
            v4b v4bVar = new v4b(context, stbVar, j2, 1, chatInvite.title, new ve7((Object) c3bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) jicVar, (Object) qicVar, (byte) 18), 0L);
            v4bVar.setOnDismissListener(new kv0(c3bVar, qicVar, zArr2, zArr, jicVar, (byte) 2));
            v4bVar.show();
            return;
        }
        if (qicVar != null) {
            qicVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            jicVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        c3b.d0(context, stbVar);
    }
}

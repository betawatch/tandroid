// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q27 implements Runnable {
    public final /* synthetic */ jlb a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ xj6 e;
    public final /* synthetic */ rd7 f;
    public final /* synthetic */ u27 h;

    public q27(u27 u27Var, jlb jlbVar, String str, long j, ArrayList arrayList, xj6 xj6Var, rd7 rd7Var) {
        this.h = u27Var;
        this.a = jlbVar;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = xj6Var;
        this.f = rd7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u27 u27Var = this.h;
        if (u27Var.I != this) {
            return;
        }
        b3e b3eVar = new b3e();
        b3eVar.channel = rd7.k1(this.a);
        b3eVar.limit = 20;
        b3eVar.offset = 0;
        hlb hlbVar = new hlb();
        hlbVar.q = this.b;
        long j = this.c;
        if (j != 0) {
            hlbVar.flags |= 2;
            hlbVar.top_msg_id = (int) j;
        }
        b3eVar.filter = hlbVar;
        int i = u27Var.m0 + 1;
        u27Var.m0 = i;
        u27Var.n0 = ConnectionsManager.getInstance(u27Var.f).sendRequest(b3eVar, new gv0((Object) this, i, (Object) this.d, (Object) this.e, (Object) this.f, (byte) 8));
    }
}

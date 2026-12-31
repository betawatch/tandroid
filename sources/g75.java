// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class g75 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g75(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                v75 v75Var = (v75) this.d;
                rjf rjfVar = (rjf) this.e;
                boolean z = this.b;
                yud yudVar = (yud) obj;
                jxb jxbVar = (jxb) obj2;
                if (yudVar != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    os2.w(sb, yudVar.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(yudVar.expires - currentTime);
                    sb.append("s");
                    c.V(sb.toString());
                    Utilities.d.b(new j75(cVar, z, v75Var, yudVar, currentTime, rjfVar));
                    break;
                } else {
                    v75Var.close();
                    rjfVar.a(null, jxbVar == null ? "NULL_ERROR" : jxbVar.text);
                    break;
                }
            default:
                aa5 aa5Var = (aa5) this.c;
                se7 se7Var = (se7) this.d;
                x95 x95Var = (x95) this.e;
                boolean z2 = this.b;
                v75 v75Var2 = (v75) obj;
                String str = (String) obj2;
                if (v75Var2 != null && str == null) {
                    v75 b = v75Var2.b();
                    i75 i75Var = new i75(b, se7Var, (byte) 7);
                    String str2 = x95Var.e;
                    u1d u1dVar = x95Var.a;
                    if (!"sendTransaction".equals(str2) || !gg7.w1(aa5Var.a).d4.contains(aa5.k(u1dVar.id, x95Var.b).concat(".transfer"))) {
                        s95 s95Var = new s95(aa5Var, x95Var, i75Var, z2, b);
                        if (!u1dVar.closed) {
                            koe koeVar = new koe();
                            koeVar.session_id = u1dVar.id;
                            koeVar.client_id = u1dVar.client_id;
                            aa5Var.f.sendRequestTyped(koeVar, new mc((byte) 0), new tv0((Object) i75Var, (Object) b, (Object) x95Var, (Object) s95Var, (byte) 10));
                            break;
                        } else {
                            s95Var.a(null);
                            break;
                        }
                    } else {
                        aa5Var.B(x95Var, b, i75Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    se7Var.a(str);
                    break;
                }
                break;
        }
    }
}

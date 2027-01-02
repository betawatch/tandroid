// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class k55 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k55(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                z55 z55Var = (z55) this.d;
                qjf qjfVar = (qjf) this.e;
                boolean z = this.b;
                dvd dvdVar = (dvd) obj;
                bvb bvbVar = (bvb) obj2;
                if (dvdVar != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    sr2.v(sb, dvdVar.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(dvdVar.expires - currentTime);
                    sb.append("s");
                    c.V(sb.toString());
                    Utilities.d.b(new n55(cVar, z, z55Var, dvdVar, currentTime, qjfVar));
                    break;
                } else {
                    z55Var.close();
                    qjfVar.a(null, bvbVar == null ? "NULL_ERROR" : bvbVar.text);
                    break;
                }
            default:
                e85 e85Var = (e85) this.c;
                ec7 ec7Var = (ec7) this.d;
                b85 b85Var = (b85) this.e;
                boolean z2 = this.b;
                z55 z55Var2 = (z55) obj;
                String str = (String) obj2;
                if (z55Var2 != null && str == null) {
                    z55 b = z55Var2.b();
                    m55 m55Var = new m55(b, ec7Var, (byte) 7);
                    String str2 = b85Var.e;
                    y1d y1dVar = b85Var.a;
                    if (!"sendTransaction".equals(str2) || !rd7.w1(e85Var.a).d4.contains(e85.k(y1dVar.id, b85Var.b).concat(".transfer"))) {
                        w75 w75Var = new w75(e85Var, b85Var, m55Var, z2, b);
                        if (!y1dVar.closed) {
                            roe roeVar = new roe();
                            roeVar.session_id = y1dVar.id;
                            roeVar.client_id = y1dVar.client_id;
                            e85Var.f.sendRequestTyped(roeVar, new mc((byte) 0), new pv0((Object) m55Var, (Object) b, (Object) b85Var, (Object) w75Var, (byte) 10));
                            break;
                        } else {
                            w75Var.a(null);
                            break;
                        }
                    } else {
                        e85Var.B(b85Var, b, m55Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    ec7Var.a(str);
                    break;
                }
                break;
        }
    }
}

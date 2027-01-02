// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class u5g implements Runnable {
    public final /* synthetic */ rd7 a;
    public final /* synthetic */ w8d[] b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ ConnectionsManager f;
    public final /* synthetic */ w42 h;
    public final /* synthetic */ String n;

    public /* synthetic */ u5g(rd7 rd7Var, w8d[] w8dVarArr, double d, double d2, int[] iArr, ConnectionsManager connectionsManager, w42 w42Var, String str) {
        this.a = rd7Var;
        this.b = w8dVarArr;
        this.c = d;
        this.d = d2;
        this.e = iArr;
        this.f = connectionsManager;
        this.h = w42Var;
        this.n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xae xaeVar = new xae();
        xaeVar.bot = this.a.u1(this.b[0]);
        xaeVar.query = "";
        xaeVar.offset = "";
        h0c h0cVar = new h0c();
        xaeVar.geo_point = h0cVar;
        final double d = this.c;
        h0cVar.lat = d;
        final double d2 = this.d;
        h0cVar._long = d2;
        xaeVar.peer = new z2c();
        final int[] iArr = this.e;
        final w42 w42Var = this.h;
        final String str = this.n;
        iArr[0] = this.f.sendRequest(xaeVar, new RequestDelegate() { // from class: t5g
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, bvb bvbVar) {
                final int[] iArr2 = iArr;
                final w42 w42Var2 = w42Var;
                final double d3 = d;
                final double d4 = d2;
                final String str2 = str;
                pm.h3(new Runnable() { // from class: s5g
                    @Override // java.lang.Runnable
                    public final void run() {
                        iArr2[0] = 0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof old;
                        w42 w42Var3 = w42Var2;
                        if (z) {
                            old oldVar = (old) tLObject2;
                            if (!oldVar.results.isEmpty()) {
                                ghb ghbVar = oldVar.results.get(0);
                                String str3 = ghbVar.title;
                                try {
                                    float parseFloat = Float.parseFloat(ghbVar.description);
                                    w5g w5gVar = new w5g();
                                    w5gVar.a = d3;
                                    w5gVar.b = d4;
                                    w5gVar.c = str3;
                                    w5gVar.d = parseFloat;
                                    ofi.a = str2;
                                    ofi.b = w5gVar;
                                    w42Var3.a(w5gVar);
                                    return;
                                } catch (Exception unused) {
                                    w42Var3.a(null);
                                    return;
                                }
                            }
                        }
                        w42Var3.a(null);
                    }
                });
            }
        });
    }
}

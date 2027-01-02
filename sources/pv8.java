// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv8 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv8 b;
    public final /* synthetic */ btc c;

    public /* synthetic */ pv8(uv8 uv8Var, btc btcVar, byte b) {
        this.a = b;
        this.b = uv8Var;
        this.c = btcVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        btc btcVar = this.c;
        uv8 uv8Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                uv8Var.a.e.b(new pv8(uv8Var, btcVar, b2), (String) obj);
                break;
            default:
                hxc hxcVar = (hxc) obj;
                cfa cfaVar = uv8Var.a;
                dva dvaVar = cfaVar.e;
                int i = hxcVar.collection_id;
                dvaVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(btcVar);
                dvaVar.a(i, arrayList);
                cfaVar.f(true);
                rrf rrfVar = cfaVar.n;
                int i2 = hxcVar.collection_id;
                rrfVar.f(i2, cfaVar.e.f(i2) + 1);
                e eVar = cfaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                cfaVar.r();
                d41.b0(eVar).R(vci.b(btcVar.gift), pm.X2(md6.a0(null, null, 2131750273, bta.t1(btcVar.gift), hxcVar.title))).j();
                break;
        }
    }
}

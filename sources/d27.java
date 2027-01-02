// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class d27 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ d27(a27 a27Var, boolean z, c27 c27Var, String str, boolean z2) {
        this.d = a27Var;
        this.b = z;
        this.e = c27Var;
        this.f = str;
        this.c = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                a27 a27Var = (a27) obj3;
                a27Var.getClass();
                pm.h3(new ns6(a27Var, this.b, (c27) obj2, (String) obj, bvbVar, tLObject, this.c));
                break;
            default:
                bta btaVar = (bta) obj3;
                btaVar.getClass();
                pm.h3(new ns6(btaVar, tLObject, this.b, (dsb) obj2, this.c, bvbVar, (bje) obj));
                break;
        }
    }

    public /* synthetic */ d27(bta btaVar, boolean z, dsb dsbVar, boolean z2, bje bjeVar) {
        this.d = btaVar;
        this.b = z;
        this.e = dsbVar;
        this.c = z2;
        this.f = bjeVar;
    }
}

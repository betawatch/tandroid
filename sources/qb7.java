// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qb7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ w8d d;
    public final /* synthetic */ fq7 e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qb7(rd7 rd7Var, int i, jlb jlbVar, w8d w8dVar, boolean z) {
        this.e = rd7Var;
        this.b = i;
        this.f = jlbVar;
        this.d = w8dVar;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.f;
        fq7 fq7Var = this.e;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) fq7Var;
                jlb jlbVar = (jlb) obj;
                rd7Var.getClass();
                if (bvbVar == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    rd7Var.getMessagesStorage().k2(jlbVar != null ? -jlbVar.id : this.d.id, arrayList, !this.c, -1, 0, false, null);
                    rd7Var.d4((k8d) tLObject, false);
                    break;
                }
                break;
            default:
                pm.h3(new n55((wb8) fq7Var, (String) obj, this.b, tLObject, this.c, this.d));
                break;
        }
    }

    public /* synthetic */ qb7(wb8 wb8Var, String str, int i, boolean z, w8d w8dVar) {
        this.e = wb8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = w8dVar;
    }
}

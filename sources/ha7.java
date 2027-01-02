// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ha7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ha7(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj2;
                s87 s87Var = (s87) obj;
                if (bvbVar == null) {
                    jmd jmdVar = (jmd) tLObject;
                    rd7Var.Y3(jmdVar, null, null, this.b, 0, this.c, 0, false, false, false);
                    if (s87Var != null && jmdVar.dialogs.isEmpty()) {
                        pm.h3(s87Var);
                        break;
                    }
                }
                break;
            case 1:
                fga fgaVar = (fga) obj2;
                String str = (String) obj;
                ArrayList arrayList = new ArrayList();
                if (bvbVar == null) {
                    und undVar = (und) tLObject;
                    for (int i = 0; i < undVar.messages.size(); i++) {
                        a9c a9cVar = undVar.messages.get(i);
                        int i2 = this.b;
                        if (i2 == 0 || a9cVar.id <= i2) {
                            arrayList.add(new n57(fgaVar.w.k1.getCurrentAccount(), a9cVar, false, true));
                        }
                    }
                }
                pm.h3(new yba((z79) fgaVar, this.c, arrayList, (Serializable) str, (byte) 5));
                break;
            default:
                pm.h3(new j01(tLObject, (qe9) obj2, this.b, this.c, (String) obj));
                break;
        }
    }
}

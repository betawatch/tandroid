// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class gi9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ni9 e;

    public gi9(ni9 ni9Var, int i, int i2, int i3, int i4) {
        this.e = ni9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final prc a() {
        ni9 ni9Var = this.e;
        ArrayList arrayList = ni9Var.w3;
        int i = this.a;
        em0 em0Var = (em0) arrayList.get(i);
        ArrayList arrayList2 = ni9Var.w3;
        int i2 = this.b;
        em0 em0Var2 = (em0) arrayList2.get(i2);
        oic oicVar = em0Var.b;
        oic oicVar2 = em0Var2.b;
        int i3 = this.d;
        oic T4 = ni9Var.T4(em0Var, this.c, i == i2 ? i3 : -1);
        oic T42 = i == i2 ? null : ni9Var.T4(em0Var2, 0, i3);
        if (T4 != null) {
            em0Var.b = T4;
        }
        if (T42 != null) {
            em0Var2.b = T42;
        }
        try {
            ArrayList<oic> d3 = ni9Var.d3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> F2 = ni9Var.F2(i, i2);
            ArrayList<dsb> E2 = ni9Var.E2(i, i2);
            em0Var.b = oicVar;
            em0Var2.b = oicVar2;
            prc prcVar = new prc();
            prcVar.blocks = d3;
            prcVar.photos = F2;
            prcVar.documents = E2;
            return prcVar;
        } catch (Throwable th) {
            em0Var.b = oicVar;
            em0Var2.b = oicVar2;
            throw th;
        }
    }
}

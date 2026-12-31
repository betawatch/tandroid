// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh9 b;
    public final /* synthetic */ nz4 c;

    public /* synthetic */ qg9(uh9 uh9Var, nz4 nz4Var, byte b) {
        this.a = b;
        this.b = uh9Var;
        this.c = nz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nz4 nz4Var = this.c;
        uh9 uh9Var = this.b;
        switch (b) {
            case 0:
                uh9Var.getClass();
                ArrayList arrayList = new ArrayList();
                kh9 kh9Var = uh9Var.d;
                ArrayList arrayList2 = kh9Var.h;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    vwc vwcVar = (vwc) obj;
                    TLRPC.Document document = vwcVar.document;
                    if (document != null) {
                        kz4 kz4Var = new kz4();
                        long j = document.id;
                        kz4Var.a = j;
                        kz4Var.b = vwcVar.name;
                        kz4Var.e = document;
                        Integer num = (Integer) kh9Var.p.get(Long.valueOf(j));
                        kz4Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        kz4Var.g = zxa.z1(vwcVar.rarity, numArr);
                        kz4Var.h = numArr[0];
                        arrayList.add(kz4Var);
                    }
                }
                nz4Var.C0(arrayList);
                break;
            default:
                nz4Var.C0(uh9Var.i0());
                break;
        }
    }
}

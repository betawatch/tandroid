// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t24 {
    public final szc a;
    public final dpd b;
    public final rzc c;
    public final ArrayList d;
    public final TLRPC.Document e;

    public t24(dpd dpdVar, ArrayList arrayList) {
        TLRPC.Document document = null;
        this.a = null;
        this.b = dpdVar;
        this.c = dpdVar.set;
        this.d = arrayList;
        if (arrayList != null && !arrayList.isEmpty()) {
            document = (TLRPC.Document) arrayList.get(0);
        }
        this.e = document;
    }

    public t24(szc szcVar, ArrayList arrayList) {
        this.a = szcVar;
        this.b = null;
        this.c = szcVar.set;
        this.d = arrayList;
        this.e = arrayList.isEmpty() ? null : (TLRPC.Document) arrayList.get(0);
    }
}

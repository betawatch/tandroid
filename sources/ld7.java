// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ld7(ud7 ud7Var, boolean z, kd7 kd7Var, String str, boolean z2) {
        this.d = ud7Var;
        this.b = z;
        this.e = kd7Var;
        this.f = str;
        this.c = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ud7 ud7Var = (ud7) obj3;
                ud7Var.getClass();
                an.h3(new s37(ud7Var, this.b, (kd7) obj2, (String) obj, tL_error, tLObject, this.c));
                break;
            default:
                hdb hdbVar = (hdb) obj3;
                hdbVar.getClass();
                an.h3(new s37(hdbVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (ndd) obj));
                break;
        }
    }

    public /* synthetic */ ld7(hdb hdbVar, boolean z, TLRPC.Document document, boolean z2, ndd nddVar) {
        this.d = hdbVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = nddVar;
    }
}

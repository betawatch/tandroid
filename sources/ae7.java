// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ae7(ie7 ie7Var, boolean z, zd7 zd7Var, String str, boolean z2) {
        this.d = ie7Var;
        this.b = z;
        this.e = zd7Var;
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
                ie7 ie7Var = (ie7) obj3;
                ie7Var.getClass();
                an.h3(new g47(ie7Var, this.b, (zd7) obj2, (String) obj, tL_error, tLObject, this.c));
                break;
            default:
                geb gebVar = (geb) obj3;
                gebVar.getClass();
                an.h3(new g47(gebVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (xed) obj));
                break;
        }
    }

    public /* synthetic */ ae7(geb gebVar, boolean z, TLRPC.Document document, boolean z2, xed xedVar) {
        this.d = gebVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = xedVar;
    }
}

// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class j87 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ j87(q87 q87Var, boolean z, i87 i87Var, String str, boolean z2) {
        this.d = q87Var;
        this.b = z;
        this.e = i87Var;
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
                q87 q87Var = (q87) obj3;
                q87Var.getClass();
                nm.h3(new ry6(q87Var, this.b, (i87) obj2, (String) obj, tL_error, tLObject, this.c));
                break;
            default:
                v4b v4bVar = (v4b) obj3;
                v4bVar.getClass();
                nm.h3(new ry6(v4bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (s9e) obj));
                break;
        }
    }

    public /* synthetic */ j87(v4b v4bVar, boolean z, TLRPC.Document document, boolean z2, s9e s9eVar) {
        this.d = v4bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = s9eVar;
    }
}

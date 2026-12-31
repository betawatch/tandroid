// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class l47 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ l47(i47 i47Var, boolean z, k47 k47Var, String str, boolean z2) {
        this.d = i47Var;
        this.b = z;
        this.e = k47Var;
        this.f = str;
        this.c = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                i47 i47Var = (i47) obj3;
                i47Var.getClass();
                pm.h3(new vu6(i47Var, this.b, (k47) obj2, (String) obj, jxbVar, tLObject, this.c));
                break;
            default:
                zxa zxaVar = (zxa) obj3;
                zxaVar.getClass();
                pm.h3(new vu6(zxaVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, jxbVar, (tie) obj));
                break;
        }
    }

    public /* synthetic */ l47(zxa zxaVar, boolean z, TLRPC.Document document, boolean z2, tie tieVar) {
        this.d = zxaVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = tieVar;
    }
}

// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ie7(qe7 qe7Var, boolean z, he7 he7Var, String str, boolean z2) {
        this.d = qe7Var;
        this.b = z;
        this.e = he7Var;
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
                qe7 qe7Var = (qe7) obj3;
                qe7Var.getClass();
                cn.g3(new n47(qe7Var, this.b, (he7) obj2, (String) obj, tL_error, tLObject, this.c));
                break;
            default:
                meb mebVar = (meb) obj3;
                mebVar.getClass();
                cn.g3(new n47(mebVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TLMethod_payments_saveStarGift) obj));
                break;
        }
    }

    public /* synthetic */ ie7(meb mebVar, boolean z, TLRPC.Document document, boolean z2, TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift) {
        this.d = mebVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = tLMethod_payments_saveStarGift;
    }
}

// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class eu implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ut7 d;

    public /* synthetic */ eu(qh7 qh7Var, long j, int i) {
        this.d = qh7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ut7 ut7Var = this.d;
        switch (b) {
            case 0:
                ul.e3(new nc7((o) ut7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                qh7 qh7Var = (qh7) ut7Var;
                qh7Var.m5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ eu(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}

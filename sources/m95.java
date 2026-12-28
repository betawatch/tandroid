// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m95 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;

    public /* synthetic */ m95(c cVar, byte b) {
        this.a = b;
        this.b = cVar;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.b;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) obj;
                cVar.F = -1;
                if (bjdVar != null) {
                    cVar.i = Boolean.valueOf(bjdVar.has_balance);
                    cVar.j = bjdVar.url;
                }
                Boolean bool = cVar.i;
                if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(cVar.j)) {
                    cVar.Z();
                    break;
                }
                break;
            case 1:
                a2d a2dVar = (a2d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cVar.D = -1;
                if (a2dVar == null) {
                    StringBuilder sb = new StringBuilder("requesting gasless info: ");
                    sb.append(tL_error != null ? tL_error.text : "NULL_ERROR");
                    c.o(sb.toString());
                    cVar.s0();
                    break;
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (a2dVar instanceof b2d) {
                        a2d a2dVar2 = cVar.e;
                        if ((a2dVar2 instanceof b2d) && cVar.l) {
                            b2d b2dVar = (b2d) a2dVar2;
                            b2d b2dVar2 = (b2d) a2dVar;
                            if (currentTimeMillis - cVar.k < 30000) {
                                b2dVar2.balance = b2dVar.balance;
                            } else {
                                cVar.l = false;
                            }
                            cVar.e = a2dVar;
                            cVar.b0();
                            cVar.Z();
                            cVar.s0();
                            break;
                        }
                    }
                    cVar.l = false;
                    cVar.e = a2dVar;
                    cVar.b0();
                    cVar.Z();
                    cVar.s0();
                }
                break;
            default:
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                cVar.E = -1;
                if (ezcVar != null) {
                    Utilities.d.b(new mj4(cVar, ezcVar, (byte) 27));
                    break;
                } else {
                    StringBuilder sb2 = new StringBuilder("requesting gasless info: ");
                    sb2.append(tL_error2 != null ? tL_error2.text : "NULL_ERROR");
                    c.o(sb2.toString());
                    break;
                }
        }
    }
}

// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class n95 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;

    public /* synthetic */ n95(c cVar, byte b) {
        this.a = b;
        this.b = cVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.b;
        switch (b) {
            case 0:
                vld vldVar = (vld) obj;
                cVar.F = -1;
                if (vldVar != null) {
                    cVar.i = Boolean.valueOf(vldVar.has_balance);
                    cVar.j = vldVar.url;
                }
                Boolean bool = cVar.i;
                if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(cVar.j)) {
                    cVar.Z();
                    break;
                }
                break;
            case 1:
                u4d u4dVar = (u4d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cVar.D = -1;
                if (u4dVar == null) {
                    StringBuilder sb = new StringBuilder("requesting gasless info: ");
                    sb.append(tL_error != null ? tL_error.text : "NULL_ERROR");
                    c.o(sb.toString());
                    cVar.s0();
                    break;
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (u4dVar instanceof v4d) {
                        u4d u4dVar2 = cVar.e;
                        if ((u4dVar2 instanceof v4d) && cVar.l) {
                            v4d v4dVar = (v4d) u4dVar2;
                            v4d v4dVar2 = (v4d) u4dVar;
                            if (currentTimeMillis - cVar.k < 30000) {
                                v4dVar2.balance = v4dVar.balance;
                            } else {
                                cVar.l = false;
                            }
                            cVar.e = u4dVar;
                            cVar.b0();
                            cVar.Z();
                            cVar.s0();
                            break;
                        }
                    }
                    cVar.l = false;
                    cVar.e = u4dVar;
                    cVar.b0();
                    cVar.Z();
                    cVar.s0();
                }
                break;
            default:
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                cVar.E = -1;
                if (y1dVar != null) {
                    Utilities.d.b(new nj4(cVar, y1dVar, (byte) 27));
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

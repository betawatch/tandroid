// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class s65 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;

    public /* synthetic */ s65(c cVar, byte b) {
        this.a = b;
        this.b = cVar;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.b;
        switch (b) {
            case 0:
                tud tudVar = (tud) obj;
                cVar.F = -1;
                if (tudVar != null) {
                    cVar.i = Boolean.valueOf(tudVar.has_balance);
                    cVar.j = tudVar.url;
                }
                Boolean bool = cVar.i;
                if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(cVar.j)) {
                    cVar.Z();
                    break;
                }
                break;
            case 1:
                acd acdVar = (acd) obj;
                jxb jxbVar = (jxb) obj2;
                cVar.D = -1;
                if (acdVar == null) {
                    StringBuilder sb = new StringBuilder("requesting gasless info: ");
                    sb.append(jxbVar != null ? jxbVar.text : "NULL_ERROR");
                    c.o(sb.toString());
                    cVar.s0();
                    break;
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (acdVar instanceof bcd) {
                        acd acdVar2 = cVar.e;
                        if ((acdVar2 instanceof bcd) && cVar.l) {
                            bcd bcdVar = (bcd) acdVar2;
                            bcd bcdVar2 = (bcd) acdVar;
                            if (currentTimeMillis - cVar.k < 30000) {
                                bcdVar2.balance = bcdVar.balance;
                            } else {
                                cVar.l = false;
                            }
                            cVar.e = acdVar;
                            cVar.b0();
                            cVar.Z();
                            cVar.s0();
                            break;
                        }
                    }
                    cVar.l = false;
                    cVar.e = acdVar;
                    cVar.b0();
                    cVar.Z();
                    cVar.s0();
                }
                break;
            default:
                g8d g8dVar = (g8d) obj;
                jxb jxbVar2 = (jxb) obj2;
                cVar.E = -1;
                if (g8dVar != null) {
                    Utilities.d.b(new hh4(cVar, g8dVar, (byte) 27));
                    break;
                } else {
                    StringBuilder sb2 = new StringBuilder("requesting gasless info: ");
                    sb2.append(jxbVar2 != null ? jxbVar2.text : "NULL_ERROR");
                    c.o(sb2.toString());
                    break;
                }
        }
    }
}

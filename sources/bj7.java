// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bj7 extends JSONObject {
    public bj7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    bj7 bj7Var = new bj7();
                    bj7Var.put("gateway", "stripe");
                    bj7Var.put("stripe:publishableKey", pVar.k0);
                    bj7Var.put("stripe:version", "3.5.0");
                    put("parameters", bj7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                bj7 bj7Var2 = new bj7();
                bj7Var2.put("protocolVersion", "ECv2");
                bj7Var2.put("publicKey", pVar.L0);
                put("parameters", bj7Var2);
                break;
        }
    }
}

// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mk7 extends JSONObject {
    public mk7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    mk7 mk7Var = new mk7();
                    mk7Var.put("gateway", "stripe");
                    mk7Var.put("stripe:publishableKey", pVar.k0);
                    mk7Var.put("stripe:version", "3.5.0");
                    put("parameters", mk7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                mk7 mk7Var2 = new mk7();
                mk7Var2.put("protocolVersion", "ECv2");
                mk7Var2.put("publicKey", pVar.L0);
                put("parameters", mk7Var2);
                break;
        }
    }
}

// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uj7 extends JSONObject {
    public uj7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    uj7 uj7Var = new uj7();
                    uj7Var.put("gateway", "stripe");
                    uj7Var.put("stripe:publishableKey", pVar.k0);
                    uj7Var.put("stripe:version", "3.5.0");
                    put("parameters", uj7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                uj7 uj7Var2 = new uj7();
                uj7Var2.put("protocolVersion", "ECv2");
                uj7Var2.put("publicKey", pVar.L0);
                put("parameters", uj7Var2);
                break;
        }
    }
}

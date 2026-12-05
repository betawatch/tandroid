// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gk7 extends JSONObject {
    public gk7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    gk7 gk7Var = new gk7();
                    gk7Var.put("gateway", "stripe");
                    gk7Var.put("stripe:publishableKey", pVar.k0);
                    gk7Var.put("stripe:version", "3.5.0");
                    put("parameters", gk7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                gk7 gk7Var2 = new gk7();
                gk7Var2.put("protocolVersion", "ECv2");
                gk7Var2.put("publicKey", pVar.L0);
                put("parameters", gk7Var2);
                break;
        }
    }
}

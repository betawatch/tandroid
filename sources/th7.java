// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class th7 extends JSONObject {
    public th7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    th7 th7Var = new th7();
                    th7Var.put("gateway", "stripe");
                    th7Var.put("stripe:publishableKey", pVar.k0);
                    th7Var.put("stripe:version", "3.5.0");
                    put("parameters", th7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                th7 th7Var2 = new th7();
                th7Var2.put("protocolVersion", "ECv2");
                th7Var2.put("publicKey", pVar.L0);
                put("parameters", th7Var2);
                break;
        }
    }
}

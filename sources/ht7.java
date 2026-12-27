// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ht7 extends JSONObject {
    public ht7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.Q0;
                if (obj == null) {
                    ht7 ht7Var = new ht7();
                    ht7Var.put("gateway", "stripe");
                    ht7Var.put("stripe:publishableKey", pVar.n0);
                    ht7Var.put("stripe:version", "3.5.0");
                    put("parameters", ht7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                ht7 ht7Var2 = new ht7();
                ht7Var2.put("protocolVersion", "ECv2");
                ht7Var2.put("publicKey", pVar.O0);
                put("parameters", ht7Var2);
                break;
        }
    }
}

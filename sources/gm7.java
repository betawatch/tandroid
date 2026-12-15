// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gm7 extends JSONObject {
    public gm7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    gm7 gm7Var = new gm7();
                    gm7Var.put("gateway", "stripe");
                    gm7Var.put("stripe:publishableKey", pVar.k0);
                    gm7Var.put("stripe:version", "3.5.0");
                    put("parameters", gm7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                gm7 gm7Var2 = new gm7();
                gm7Var2.put("protocolVersion", "ECv2");
                gm7Var2.put("publicKey", pVar.L0);
                put("parameters", gm7Var2);
                break;
        }
    }
}

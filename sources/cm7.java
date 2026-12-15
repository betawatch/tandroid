// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cm7 extends JSONObject {
    public cm7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    cm7 cm7Var = new cm7();
                    cm7Var.put("gateway", "stripe");
                    cm7Var.put("stripe:publishableKey", pVar.k0);
                    cm7Var.put("stripe:version", "3.5.0");
                    put("parameters", cm7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                cm7 cm7Var2 = new cm7();
                cm7Var2.put("protocolVersion", "ECv2");
                cm7Var2.put("publicKey", pVar.L0);
                put("parameters", cm7Var2);
                break;
        }
    }
}

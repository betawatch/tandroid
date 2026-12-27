// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ts7 extends JSONObject {
    public ts7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.Q0;
                if (obj == null) {
                    ts7 ts7Var = new ts7();
                    ts7Var.put("gateway", "stripe");
                    ts7Var.put("stripe:publishableKey", pVar.n0);
                    ts7Var.put("stripe:version", "3.5.0");
                    put("parameters", ts7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                ts7 ts7Var2 = new ts7();
                ts7Var2.put("protocolVersion", "ECv2");
                ts7Var2.put("publicKey", pVar.O0);
                put("parameters", ts7Var2);
                break;
        }
    }
}

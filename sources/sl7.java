// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sl7 extends JSONObject {
    public sl7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    sl7 sl7Var = new sl7();
                    sl7Var.put("gateway", "stripe");
                    sl7Var.put("stripe:publishableKey", pVar.k0);
                    sl7Var.put("stripe:version", "3.5.0");
                    put("parameters", sl7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                sl7 sl7Var2 = new sl7();
                sl7Var2.put("protocolVersion", "ECv2");
                sl7Var2.put("publicKey", pVar.L0);
                put("parameters", sl7Var2);
                break;
        }
    }
}

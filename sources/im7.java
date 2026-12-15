// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class im7 extends JSONObject {
    public im7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    im7 im7Var = new im7();
                    im7Var.put("gateway", "stripe");
                    im7Var.put("stripe:publishableKey", pVar.k0);
                    im7Var.put("stripe:version", "3.5.0");
                    put("parameters", im7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                im7 im7Var2 = new im7();
                im7Var2.put("protocolVersion", "ECv2");
                im7Var2.put("publicKey", pVar.L0);
                put("parameters", im7Var2);
                break;
        }
    }
}

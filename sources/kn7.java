// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kn7 extends JSONObject {
    public kn7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    kn7 kn7Var = new kn7();
                    kn7Var.put("gateway", "stripe");
                    kn7Var.put("stripe:publishableKey", pVar.k0);
                    kn7Var.put("stripe:version", "3.5.0");
                    put("parameters", kn7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                kn7 kn7Var2 = new kn7();
                kn7Var2.put("protocolVersion", "ECv2");
                kn7Var2.put("publicKey", pVar.L0);
                put("parameters", kn7Var2);
                break;
        }
    }
}

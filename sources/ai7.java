// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ai7 extends JSONObject {
    public ai7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    ai7 ai7Var = new ai7();
                    ai7Var.put("gateway", "stripe");
                    ai7Var.put("stripe:publishableKey", pVar.k0);
                    ai7Var.put("stripe:version", "3.5.0");
                    put("parameters", ai7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                ai7 ai7Var2 = new ai7();
                ai7Var2.put("protocolVersion", "ECv2");
                ai7Var2.put("publicKey", pVar.L0);
                put("parameters", ai7Var2);
                break;
        }
    }
}

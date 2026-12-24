// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lt7 extends JSONObject {
    public lt7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.Q0;
                if (obj == null) {
                    lt7 lt7Var = new lt7();
                    lt7Var.put("gateway", "stripe");
                    lt7Var.put("stripe:publishableKey", pVar.n0);
                    lt7Var.put("stripe:version", "3.5.0");
                    put("parameters", lt7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                lt7 lt7Var2 = new lt7();
                lt7Var2.put("protocolVersion", "ECv2");
                lt7Var2.put("publicKey", pVar.O0);
                put("parameters", lt7Var2);
                break;
        }
    }
}

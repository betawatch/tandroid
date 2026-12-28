// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class em7 extends JSONObject {
    public em7(m mVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = mVar.Q0;
                if (obj == null) {
                    em7 em7Var = new em7();
                    em7Var.put("gateway", "stripe");
                    em7Var.put("stripe:publishableKey", mVar.n0);
                    em7Var.put("stripe:version", "3.5.0");
                    put("parameters", em7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                em7 em7Var2 = new em7();
                em7Var2.put("protocolVersion", "ECv2");
                em7Var2.put("publicKey", mVar.O0);
                put("parameters", em7Var2);
                break;
        }
    }
}

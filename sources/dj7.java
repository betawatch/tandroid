// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dj7 extends JSONObject {
    public dj7(m mVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = mVar.Q0;
                if (obj == null) {
                    dj7 dj7Var = new dj7();
                    dj7Var.put("gateway", "stripe");
                    dj7Var.put("stripe:publishableKey", mVar.n0);
                    dj7Var.put("stripe:version", "3.5.0");
                    put("parameters", dj7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                dj7 dj7Var2 = new dj7();
                dj7Var2.put("protocolVersion", "ECv2");
                dj7Var2.put("publicKey", mVar.O0);
                put("parameters", dj7Var2);
                break;
        }
    }
}

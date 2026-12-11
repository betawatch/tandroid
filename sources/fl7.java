// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fl7 extends JSONObject {
    public fl7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    fl7 fl7Var = new fl7();
                    fl7Var.put("gateway", "stripe");
                    fl7Var.put("stripe:publishableKey", pVar.k0);
                    fl7Var.put("stripe:version", "3.5.0");
                    put("parameters", fl7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                fl7 fl7Var2 = new fl7();
                fl7Var2.put("protocolVersion", "ECv2");
                fl7Var2.put("publicKey", pVar.L0);
                put("parameters", fl7Var2);
                break;
        }
    }
}

// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fm7 extends JSONObject {
    public fm7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    fm7 fm7Var = new fm7();
                    fm7Var.put("gateway", "stripe");
                    fm7Var.put("stripe:publishableKey", pVar.k0);
                    fm7Var.put("stripe:version", "3.5.0");
                    put("parameters", fm7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                fm7 fm7Var2 = new fm7();
                fm7Var2.put("protocolVersion", "ECv2");
                fm7Var2.put("publicKey", pVar.L0);
                put("parameters", fm7Var2);
                break;
        }
    }
}

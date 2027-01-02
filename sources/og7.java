// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class og7 extends JSONObject {
    public og7(m mVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = mVar.Q0;
                if (obj == null) {
                    og7 og7Var = new og7();
                    og7Var.put("gateway", "stripe");
                    og7Var.put("stripe:publishableKey", mVar.n0);
                    og7Var.put("stripe:version", "3.5.0");
                    put("parameters", og7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                og7 og7Var2 = new og7();
                og7Var2.put("protocolVersion", "ECv2");
                og7Var2.put("publicKey", mVar.O0);
                put("parameters", og7Var2);
                break;
        }
    }
}

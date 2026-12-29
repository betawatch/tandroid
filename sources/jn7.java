// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jn7 extends JSONObject {
    public jn7(m mVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = mVar.Q0;
                if (obj == null) {
                    jn7 jn7Var = new jn7();
                    jn7Var.put("gateway", "stripe");
                    jn7Var.put("stripe:publishableKey", mVar.n0);
                    jn7Var.put("stripe:version", "3.5.0");
                    put("parameters", jn7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                jn7 jn7Var2 = new jn7();
                jn7Var2.put("protocolVersion", "ECv2");
                jn7Var2.put("publicKey", mVar.O0);
                put("parameters", jn7Var2);
                break;
        }
    }
}

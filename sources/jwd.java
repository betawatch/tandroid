// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class jwd {
    public static final sqd b = new sqd((byte) 1);
    public final xwd a;

    public jwd() {
        pyd pydVar;
        try {
            pydVar = (pyd) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            pydVar = b;
        }
        pyd[] pydVarArr = {sqd.b, pydVar};
        xwd xwdVar = new xwd();
        xwdVar.a = pydVarArr;
        Charset charset = erd.a;
        this.a = xwdVar;
    }
}

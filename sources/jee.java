// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class jee {
    public static final u8e b = new u8e((byte) 1);
    public final xee a;

    public jee() {
        pge pgeVar;
        try {
            pgeVar = (pge) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            pgeVar = b;
        }
        pge[] pgeVarArr = {u8e.b, pgeVar};
        xee xeeVar = new xee();
        xeeVar.a = pgeVarArr;
        Charset charset = g9e.a;
        this.a = xeeVar;
    }
}

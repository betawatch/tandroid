// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class pxd {
    public static final yrd b = new yrd((byte) 1);
    public final dyd a;

    public pxd() {
        vzd vzdVar;
        try {
            vzdVar = (vzd) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            vzdVar = b;
        }
        vzd[] vzdVarArr = {yrd.b, vzdVar};
        dyd dydVar = new dyd();
        dydVar.a = vzdVarArr;
        Charset charset = ksd.a;
        this.a = dydVar;
    }
}

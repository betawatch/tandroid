// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class f2e {
    public static final pwd b = new pwd((byte) 1);
    public final t2e a;

    public f2e() {
        l4e l4eVar;
        try {
            l4eVar = (l4e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            l4eVar = b;
        }
        l4e[] l4eVarArr = {pwd.b, l4eVar};
        t2e t2eVar = new t2e();
        t2eVar.a = l4eVarArr;
        Charset charset = bxd.a;
        this.a = t2eVar;
    }
}

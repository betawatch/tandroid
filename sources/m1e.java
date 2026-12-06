// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class m1e {
    public static final wvd b = new wvd((byte) 1);
    public final a2e a;

    public m1e() {
        s3e s3eVar;
        try {
            s3eVar = (s3e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            s3eVar = b;
        }
        s3e[] s3eVarArr = {wvd.b, s3eVar};
        a2e a2eVar = new a2e();
        a2eVar.a = s3eVarArr;
        Charset charset = iwd.a;
        this.a = a2eVar;
    }
}

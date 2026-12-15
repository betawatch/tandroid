// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class c4e {
    public static final myd b = new myd((byte) 1);
    public final q4e a;

    public c4e() {
        i6e i6eVar;
        try {
            i6eVar = (i6e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            i6eVar = b;
        }
        i6e[] i6eVarArr = {myd.b, i6eVar};
        q4e q4eVar = new q4e();
        q4eVar.a = i6eVarArr;
        Charset charset = yyd.a;
        this.a = q4eVar;
    }
}

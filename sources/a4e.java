// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class a4e {
    public static final kyd b = new kyd((byte) 1);
    public final o4e a;

    public a4e() {
        g6e g6eVar;
        try {
            g6eVar = (g6e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            g6eVar = b;
        }
        g6e[] g6eVarArr = {kyd.b, g6eVar};
        o4e o4eVar = new o4e();
        o4eVar.a = g6eVarArr;
        Charset charset = wyd.a;
        this.a = o4eVar;
    }
}

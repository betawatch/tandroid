// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class qyf {
    public static final ctf b = new ctf((byte) 1);
    public final ezf a;

    public qyf() {
        w0g w0gVar;
        try {
            w0gVar = (w0g) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            w0gVar = b;
        }
        w0g[] w0gVarArr = {ctf.b, w0gVar};
        ezf ezfVar = new ezf();
        ezfVar.a = w0gVarArr;
        Charset charset = otf.a;
        this.a = ezfVar;
    }
}

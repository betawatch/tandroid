// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class ryd {
    public static final ctd b = new ctd((byte) 1);
    public final fzd a;

    public ryd() {
        x0e x0eVar;
        try {
            x0eVar = (x0e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            x0eVar = b;
        }
        x0e[] x0eVarArr = {ctd.b, x0eVar};
        fzd fzdVar = new fzd();
        fzdVar.a = x0eVarArr;
        Charset charset = otd.a;
        this.a = fzdVar;
    }
}

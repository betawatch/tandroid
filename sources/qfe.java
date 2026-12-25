// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class qfe {
    public static final bae b = new bae((byte) 1);
    public final ege a;

    public qfe() {
        whe wheVar;
        try {
            wheVar = (whe) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            wheVar = b;
        }
        whe[] wheVarArr = {bae.b, wheVar};
        ege egeVar = new ege();
        egeVar.a = wheVarArr;
        Charset charset = nae.a;
        this.a = egeVar;
    }
}

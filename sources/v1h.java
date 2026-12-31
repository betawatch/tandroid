// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class v1h {
    public static final hwg b = new hwg((byte) 1);
    public final j2h a;

    public v1h() {
        b4h b4hVar;
        try {
            b4hVar = (b4h) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            b4hVar = b;
        }
        b4h[] b4hVarArr = {hwg.b, b4hVar};
        j2h j2hVar = new j2h();
        j2hVar.a = b4hVarArr;
        Charset charset = twg.a;
        this.a = j2hVar;
    }
}

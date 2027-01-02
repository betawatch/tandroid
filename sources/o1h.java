// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class o1h {
    public static final awg b = new awg((byte) 1);
    public final c2h a;

    public o1h() {
        u3h u3hVar;
        try {
            u3hVar = (u3h) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            u3hVar = b;
        }
        u3h[] u3hVarArr = {awg.b, u3hVar};
        c2h c2hVar = new c2h();
        c2hVar.a = u3hVarArr;
        Charset charset = mwg.a;
        this.a = c2hVar;
    }
}

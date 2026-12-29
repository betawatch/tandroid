// default package

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class hug {
    public static final sog b = new sog((byte) 1);
    public final vug a;

    public hug() {
        nwg nwgVar;
        try {
            nwgVar = (nwg) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            nwgVar = b;
        }
        nwg[] nwgVarArr = {sog.b, nwgVar};
        vug vugVar = new vug();
        vugVar.a = nwgVarArr;
        Charset charset = epg.a;
        this.a = vugVar;
    }
}

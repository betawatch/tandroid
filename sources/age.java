// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class age {
    public static final whf a;

    static {
        whf ufeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            ufeVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new qge() : new ufe((byte) 0) : new ufe((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = ufe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + uv7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            ufeVar = new ufe((byte) 0);
        }
        a = ufeVar;
    }
}

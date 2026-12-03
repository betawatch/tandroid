// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class nbe {
    public static final gdf a;

    static {
        gdf hbeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            hbeVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new dce() : new hbe((byte) 0) : new hbe((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = hbe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + es7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            hbeVar = new hbe((byte) 0);
        }
        a = hbeVar;
    }
}

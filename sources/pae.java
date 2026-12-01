// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class pae {
    public static final hcf a;

    static {
        hcf jaeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            jaeVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new fbe() : new jae((byte) 0) : new jae((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = jae.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + or7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            jaeVar = new jae((byte) 0);
        }
        a = jaeVar;
    }
}

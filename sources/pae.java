// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

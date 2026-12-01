// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class oae {
    public static final gcf a;

    static {
        gcf iaeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            iaeVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new ebe() : new iae((byte) 0) : new iae((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = iae.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + nr7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            iaeVar = new iae((byte) 0);
        }
        a = iaeVar;
    }
}

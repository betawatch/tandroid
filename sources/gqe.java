// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class gqe {
    public static final psf a;

    static {
        psf aqeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            aqeVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new wqe() : new aqe((byte) 0) : new aqe((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = aqe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + v18.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            aqeVar = new aqe((byte) 0);
        }
        a = aqeVar;
    }
}

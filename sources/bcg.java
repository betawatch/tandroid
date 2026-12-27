// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class bcg {
    public static final ueh a;

    static {
        ueh vbgVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            vbgVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new rcg() : new vbg((byte) 0) : new vbg((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = vbg.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + e38.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            vbgVar = new vbg((byte) 0);
        }
        a = vbgVar;
    }
}

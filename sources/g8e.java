// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class g8e {
    public static final w9f a;

    static {
        w9f a8eVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            a8eVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new w8e() : new a8e((byte) 0) : new a8e((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = a8e.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + op7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            a8eVar = new a8e((byte) 0);
        }
        a = a8eVar;
    }
}

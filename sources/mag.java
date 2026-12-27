// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class mag {
    public static final hdh a;

    static {
        hdh gagVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            gagVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new cbg() : new gag((byte) 0) : new gag((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = gag.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + q28.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            gagVar = new gag((byte) 0);
        }
        a = gagVar;
    }
}

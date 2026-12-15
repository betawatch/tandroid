// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class mfe {
    public static final ihf a;

    static {
        ihf gfeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            gfeVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new cge() : new gfe((byte) 0) : new gfe((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = gfe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + ov7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            gfeVar = new gfe((byte) 0);
        }
        a = gfeVar;
    }
}

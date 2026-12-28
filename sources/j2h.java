// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class j2h {
    public static final h6i a;

    static {
        h6i d2hVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            d2hVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new z2h() : new d2h((byte) 0) : new d2h((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = d2h.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + yv7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            d2hVar = new d2h((byte) 0);
        }
        a = d2hVar;
    }
}

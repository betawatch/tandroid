// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class obe {
    public static final hdf a;

    static {
        hdf ibeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            ibeVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new ece() : new ibe((byte) 0) : new ibe((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = ibe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + es7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            ibeVar = new ibe((byte) 0);
        }
        a = ibeVar;
    }
}

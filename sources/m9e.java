// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class m9e {
    public static final dbf a;

    static {
        dbf g9eVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            g9eVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new cae() : new g9e((byte) 0) : new g9e((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = g9e.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + lq7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            g9eVar = new g9e((byte) 0);
        }
        a = g9eVar;
    }
}

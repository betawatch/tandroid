// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class rdh {
    public static final bki a;

    static {
        bki ldhVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            ldhVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new heh() : new ldh((byte) 0) : new ldh((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = ldh.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + ws7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            ldhVar = new ldh((byte) 0);
        }
        a = ldhVar;
    }
}

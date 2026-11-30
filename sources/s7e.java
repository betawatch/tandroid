// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class s7e {
    public static final k9f a;

    static {
        k9f m7eVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            m7eVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new i8e() : new m7e((byte) 0) : new m7e((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = m7e.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + ep7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            m7eVar = new m7e((byte) 0);
        }
        a = m7eVar;
    }
}

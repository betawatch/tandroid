// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ug9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ ug9 b;

    static {
        try {
            b = new ug9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static ug9 a() {
        String stringBuffer;
        ug9 ug9Var = b;
        if (ug9Var != null) {
            return ug9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        qq7 qq7Var = new qq7(stringBuffer);
        qq7Var.a = th;
        throw qq7Var;
    }

    public static void b(d4d d4dVar) {
        Object obj = d4dVar.c;
        if (obj instanceof z1) {
            if (((z1) obj).isParsed()) {
                return;
            }
            ((z1) obj).parseDetails();
        } else {
            throw new RuntimeException("Only methods in subclasses of " + z1.class.getName() + " can  be annotated with ParseDetail");
        }
    }
}

// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jh9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ jh9 b;

    static {
        try {
            b = new jh9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static jh9 a() {
        String stringBuffer;
        jh9 jh9Var = b;
        if (jh9Var != null) {
            return jh9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        gr7 gr7Var = new gr7(stringBuffer);
        gr7Var.a = th;
        throw gr7Var;
    }

    public static void b(c5d c5dVar) {
        Object obj = c5dVar.c;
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

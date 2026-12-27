// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lt9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ lt9 b;

    static {
        try {
            b = new lt9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static lt9 a() {
        String stringBuffer;
        lt9 lt9Var = b;
        if (lt9Var != null) {
            return lt9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        f28 f28Var = new f28(stringBuffer);
        f28Var.a = th;
        throw f28Var;
    }

    public static void b(t5f t5fVar) {
        Object obj = t5fVar.c;
        if (obj instanceof y1) {
            if (((y1) obj).isParsed()) {
                return;
            }
            ((y1) obj).parseDetails();
        } else {
            throw new RuntimeException("Only methods in subclasses of " + y1.class.getName() + " can  be annotated with ParseDetail");
        }
    }
}

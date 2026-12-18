// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class as9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ as9 b;

    static {
        try {
            b = new as9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static as9 a() {
        String stringBuffer;
        as9 as9Var = b;
        if (as9Var != null) {
            return as9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        w08 w08Var = new w08(stringBuffer);
        w08Var.a = th;
        throw w08Var;
    }

    public static void b(zpa zpaVar) {
        Object obj = zpaVar.c;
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

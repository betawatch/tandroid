// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class je9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ je9 b;

    static {
        try {
            b = new je9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static je9 a() {
        String stringBuffer;
        je9 je9Var = b;
        if (je9Var != null) {
            return je9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        ho7 ho7Var = new ho7(stringBuffer);
        ho7Var.a = th;
        throw ho7Var;
    }

    public static void b(i1d i1dVar) {
        Object obj = i1dVar.c;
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

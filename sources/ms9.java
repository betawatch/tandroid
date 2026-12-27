// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ms9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ ms9 b;

    static {
        try {
            b = new ms9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static ms9 a() {
        String stringBuffer;
        ms9 ms9Var = b;
        if (ms9Var != null) {
            return ms9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        r18 r18Var = new r18(stringBuffer);
        r18Var.a = th;
        throw r18Var;
    }

    public static void b(e4f e4fVar) {
        Object obj = e4fVar.c;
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

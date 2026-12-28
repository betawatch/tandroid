// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hk9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ hk9 b;

    static {
        try {
            b = new hk9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static hk9 a() {
        String stringBuffer;
        hk9 hk9Var = b;
        if (hk9Var != null) {
            return hk9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        av7 av7Var = new av7(stringBuffer);
        av7Var.a = th;
        throw av7Var;
    }

    public static void b(fha fhaVar) {
        Object obj = fhaVar.c;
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

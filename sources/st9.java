// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class st9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ st9 b;

    static {
        try {
            b = new st9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static st9 a() {
        String stringBuffer;
        st9 st9Var = b;
        if (st9Var != null) {
            return st9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        k28 k28Var = new k28(stringBuffer);
        k28Var.a = th;
        throw k28Var;
    }

    public static void b(qra qraVar) {
        Object obj = qraVar.c;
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

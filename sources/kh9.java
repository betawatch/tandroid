// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kh9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ kh9 b;

    static {
        try {
            b = new kh9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static kh9 a() {
        String stringBuffer;
        kh9 kh9Var = b;
        if (kh9Var != null) {
            return kh9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        hr7 hr7Var = new hr7(stringBuffer);
        hr7Var.a = th;
        throw hr7Var;
    }

    public static void b(d5d d5dVar) {
        Object obj = d5dVar.c;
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

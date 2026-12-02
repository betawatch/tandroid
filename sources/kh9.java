// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

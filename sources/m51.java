// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class m51 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m51(String str, l51 l51Var) {
        super(r2.toString());
        StringBuilder l = h50.l(str, ", frames: ");
        l.append(l51Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m51(String str, l51 l51Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = h50.l(str, ", frames: ");
        l.append(l51Var.a());
    }
}

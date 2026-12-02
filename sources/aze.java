// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class aze {
    public static final void a(pnc pncVar, ap apVar, x66 x66Var) {
        AutoCloseable autoCloseable;
        apVar.getClass();
        x66Var.getClass();
        qnc qncVar = pncVar.a;
        synchronized (qncVar.a) {
            autoCloseable = (AutoCloseable) qncVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        zy9 zy9Var = (zy9) autoCloseable;
        if (zy9Var == null || zy9Var.c) {
            return;
        }
        zy9Var.a(apVar, x66Var);
        w66 w66Var = ((h76) x66Var).b;
        if (w66Var == w66.b || w66Var.compareTo(w66.d) >= 0) {
            apVar.g();
        } else {
            x66Var.a(new ae3(x66Var, apVar, (byte) 1));
        }
    }
}

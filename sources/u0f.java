// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class u0f {
    public static final void a(lpc lpcVar, gp gpVar, m76 m76Var) {
        AutoCloseable autoCloseable;
        gpVar.getClass();
        m76Var.getClass();
        mpc mpcVar = lpcVar.a;
        synchronized (mpcVar.a) {
            autoCloseable = (AutoCloseable) mpcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        r0a r0aVar = (r0a) autoCloseable;
        if (r0aVar == null || r0aVar.c) {
            return;
        }
        r0aVar.a(gpVar, m76Var);
        l76 l76Var = ((w76) m76Var).b;
        if (l76Var == l76.b || l76Var.compareTo(l76.d) >= 0) {
            gpVar.g();
        } else {
            m76Var.a(new ge3(m76Var, gpVar, (byte) 1));
        }
    }
}

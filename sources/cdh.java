// default package

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class cdh {
    public static h21 a(int i, f21 f21Var, int i2) {
        int i3 = i2 & 2;
        f21 f21Var2 = f21.a;
        if (i3 != 0) {
            f21Var = f21Var2;
        }
        if (i == -2) {
            if (f21Var != f21Var2) {
                return new zs2(1, f21Var);
            }
            ag1.p.getClass();
            return new h21(zf1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? f21Var == f21Var2 ? new h21(i) : new zs2(i, f21Var) : new h21(ConnectionsManager.DEFAULT_DATACENTER_ID) : f21Var == f21Var2 ? new h21(0) : new zs2(1, f21Var);
        }
        if (f21Var == f21Var2) {
            return new zs2(1, f21.b);
        }
        qf6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }

    public static zah b() {
        String str;
        ClassLoader classLoader = cdh.class.getClassLoader();
        if (zah.class.equals(zah.class)) {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!zah.class.getPackage().equals(cdh.class.getPackage())) {
                qf6.j(zah.class.getName());
                return null;
            }
            str = zah.class.getPackage().getName() + ".BlazeGenerated" + zah.class.getSimpleName() + "Loader";
        }
        try {
            try {
                try {
                    os2.u(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
                    throw null;
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException(e);
                } catch (InstantiationException e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (NoSuchMethodException e3) {
                throw new IllegalStateException(e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException(e4);
            }
        } catch (ClassNotFoundException unused) {
            try {
                Iterator it = Arrays.asList(new cdh[0]).iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    try {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    } catch (ServiceConfigurationError e5) {
                        Logger.getLogger(o9h.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(zah.class.getSimpleName()), (Throwable) e5);
                    }
                }
                if (arrayList.size() == 1) {
                    return (zah) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (zah) zah.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e6) {
                    qba.p(e6);
                    return null;
                } catch (NoSuchMethodException e7) {
                    qba.p(e7);
                    return null;
                } catch (InvocationTargetException e8) {
                    qba.p(e8);
                    return null;
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }
}

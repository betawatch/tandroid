// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c86 {
    public final Object a;
    public final Object b;
    public volatile Object c;

    public c86(Class cls, byte b) {
        switch (b) {
            case 3:
                this.b = new cb1();
                this.a = cls.getName();
                break;
            default:
                this.b = new Object();
                this.a = cls.getName();
                break;
        }
    }

    public final Logger a() {
        Logger logger = (Logger) this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.b) {
            Logger logger2 = (Logger) this.c;
            if (logger2 != null) {
                return logger2;
            }
            Logger logger3 = Logger.getLogger((String) this.a);
            this.c = logger3;
            return logger3;
        }
    }

    public final synchronized int[] b() {
        if (((int[]) this.c) == null) {
            this.c = ((av8) this.a).b(this);
        }
        return (int[]) this.c;
    }

    public final Logger c() {
        Logger logger = (Logger) this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (((cb1) this.b)) {
            Logger logger2 = (Logger) this.c;
            if (logger2 != null) {
                return logger2;
            }
            Logger logger3 = Logger.getLogger((String) this.a);
            this.c = logger3;
            return logger3;
        }
    }

    public c86(String str, wl8 wl8Var, fv4 fv4Var, b03 b03Var) {
        this.a = str;
        this.b = new Object();
    }

    public c86(int[] iArr, av8 av8Var) {
        this.b = iArr;
        this.a = av8Var;
    }
}

// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e96 {
    public final Object a;
    public final Object b;
    public volatile Object c;

    public e96(Class cls, byte b) {
        switch (b) {
            case 3:
                this.b = new hb1();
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
            this.c = ((lv8) this.a).b(this);
        }
        return (int[]) this.c;
    }

    public final Logger c() {
        Logger logger = (Logger) this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (((hb1) this.b)) {
            Logger logger2 = (Logger) this.c;
            if (logger2 != null) {
                return logger2;
            }
            Logger logger3 = Logger.getLogger((String) this.a);
            this.c = logger3;
            return logger3;
        }
    }

    public e96(String str, f98 f98Var, ww4 ww4Var, pz2 pz2Var) {
        this.a = str;
        this.b = new Object();
    }

    public e96(int[] iArr, lv8 lv8Var) {
        this.b = iArr;
        this.a = lv8Var;
    }
}

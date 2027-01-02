// default package

import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jqf {
    public final kqf a = new kqf();

    public final void a() {
        kqf kqfVar = this.a;
        if (!kqfVar.d) {
            kqfVar.d = true;
            synchronized (kqfVar.a) {
                Iterator it = kqfVar.b.values().iterator();
                while (it.hasNext()) {
                    kqf.a((AutoCloseable) it.next());
                }
                Iterator it2 = kqfVar.c.iterator();
                while (it2.hasNext()) {
                    kqf.a((AutoCloseable) it2.next());
                }
                kqfVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}

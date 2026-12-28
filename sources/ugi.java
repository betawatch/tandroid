// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ugi implements Cloneable {
    public final vgi a;
    public vgi b;

    public ugi(vgi vgiVar) {
        this.a = vgiVar;
        if (vgiVar.g()) {
            ji6.l("Default instance must be immutable.");
            throw null;
        }
        this.b = (vgi) vgiVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vgi a() {
        vgi b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean g = qii.c.a(b.getClass()).g(b);
                b.h(2, true == g ? b : null);
            }
            throw new vr2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final vgi b() {
        boolean g = this.b.g();
        vgi vgiVar = this.b;
        if (!g) {
            return vgiVar;
        }
        vgiVar.getClass();
        qii.c.a(vgiVar.getClass()).a(vgiVar);
        vgiVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        vgi vgiVar = (vgi) this.a.h(4, null);
        qii.c.a(vgiVar.getClass()).c(vgiVar, this.b);
        this.b = vgiVar;
    }

    public final Object clone() {
        ugi ugiVar = (ugi) this.a.h(5, null);
        ugiVar.b = b();
        return ugiVar;
    }
}

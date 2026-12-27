// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class cch {
    public wtf a(azf azfVar) {
        return (wtf) buf.d.getAndSet(azfVar, wtf.d);
    }

    public euf b(azf azfVar) {
        return (euf) buf.c.getAndSet(azfVar, euf.c);
    }

    public void c(euf eufVar, euf eufVar2) {
        buf.b.lazySet(eufVar, eufVar2);
    }

    public void d(euf eufVar, Thread thread) {
        buf.a.lazySet(eufVar, thread);
    }

    public boolean e(azf azfVar, wtf wtfVar, wtf wtfVar2) {
        return dch.a(buf.d, azfVar, wtfVar, wtfVar2);
    }

    public boolean f(kuf kufVar, Object obj, Object obj2) {
        return dch.a(buf.e, kufVar, obj, obj2);
    }

    public boolean g(kuf kufVar, euf eufVar, euf eufVar2) {
        return dch.a(buf.c, kufVar, eufVar, eufVar2);
    }
}

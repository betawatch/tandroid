// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class erf extends grf {
    @Override // grf
    public final void a(long j, Object obj) {
        tof tofVar = (tof) ((lqf) osf.g(obj, j));
        if (tofVar.a) {
            tofVar.a = false;
        }
    }

    @Override // grf
    public final void b(long j, Object obj, Object obj2) {
        lqf lqfVar = (lqf) osf.g(obj, j);
        lqf lqfVar2 = (lqf) osf.g(obj2, j);
        int size = lqfVar.size();
        int size2 = lqfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((tof) lqfVar).a) {
                lqfVar = lqfVar.zzg(size2 + size);
            }
            lqfVar.addAll(lqfVar2);
        }
        if (size > 0) {
            lqfVar2 = lqfVar;
        }
        osf.i(obj, j, lqfVar2);
    }
}

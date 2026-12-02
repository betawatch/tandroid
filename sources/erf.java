// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

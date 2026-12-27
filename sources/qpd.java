// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qpd implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ qpd(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        q0f q0fVar = (q0f) obj;
        switch (b) {
            case 0:
                if (q0fVar != null && z && fqd.vm.add(str)) {
                    eqd eqdVar = fqd.I;
                    dqd i = eqdVar != null ? eqdVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        fqd.t1(true);
                        break;
                    }
                }
                break;
            default:
                if (q0fVar != null && z && fqd.vm.add(str)) {
                    eqd eqdVar2 = fqd.I;
                    aqd aqdVar = eqdVar2 != null ? eqdVar2.m0 : null;
                    if (aqdVar != null && str.equals(aqdVar.c)) {
                        fqd.t1(true);
                        break;
                    }
                }
                break;
        }
    }
}

// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class m83 extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m83(Object obj, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                m83 m83Var = new m83((a93) obj2, kx2Var, (byte) 0);
                m83Var.c = obj;
                return m83Var;
            default:
                m83 m83Var2 = new m83((File) obj2, kx2Var, (byte) 1);
                m83Var2.c = obj;
                return m83Var2;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        switch (b) {
            case 0:
                return ((m83) create((pn4) obj, (kx2) obj2)).invokeSuspend(edcVar);
            default:
                return ((m83) create((hs8) obj, (kx2) obj2)).invokeSuspend(edcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (z0f.a(r5, r14, r13) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0163, code lost:
    
        if (r13 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r13) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof wi4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0167  */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        pn4 pn4Var;
        Object obj2;
        hs8 hs8Var;
        mg5 mg5Var;
        kx2 kx2Var = null;
        byte b = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                edc edcVar = edc.a;
                a93 a93Var = (a93) this.e;
                gy2 gy2Var = gy2.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    e2f.b(obj);
                    pn4 pn4Var2 = (pn4) this.c;
                    this.c = pn4Var2;
                    this.b = (byte) 1;
                    Object c = czd.c(a93Var.c.c(), new q83(a93Var, kx2Var, b2), this);
                    if (c != gy2Var) {
                        pn4Var = pn4Var2;
                        obj = c;
                    }
                    return gy2Var;
                }
                if (b3 == 1) {
                    pn4 pn4Var3 = (pn4) this.c;
                    e2f.b(obj);
                    pn4Var = pn4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            e2f.b(obj);
                            return edcVar;
                        }
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (w63) this.d;
                    pn4Var = (pn4) this.c;
                    e2f.b(obj);
                    tn4 tn4Var = new tn4(new o15(new ao4(new wn4(new vz6(new g83(a93Var, kx2Var, b), (e4b) a93Var.h.b, z3 ? 1 : 0, (byte) 29), new h83(2, null, (byte) 0), b2), new i83(obj2, kx2Var, z2 ? 1 : 0), z ? 1 : 0)), new j83(a93Var, (kx2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(pn4Var instanceof fvb)) {
                        throw ((fvb) pn4Var).a;
                    }
                    Object j = tn4Var.j(pn4Var, this);
                    if (j != gy2Var) {
                        j = edcVar;
                        break;
                    }
                }
                obj2 = (c4b) obj;
                if (obj2 instanceof w63) {
                    w63 w63Var = (w63) obj2;
                    Object obj3 = w63Var.b;
                    this.c = pn4Var;
                    this.d = w63Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof mcc) {
                        llb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof o89)) {
                        break;
                    } else {
                        throw ((o89) obj2).b;
                    }
                }
                tn4 tn4Var2 = new tn4(new o15(new ao4(new wn4(new vz6(new g83(a93Var, kx2Var, b), (e4b) a93Var.h.b, z3 ? 1 : 0, (byte) 29), new h83(2, null, (byte) 0), b2), new i83(obj2, kx2Var, z2 ? 1 : 0), z ? 1 : 0)), new j83(a93Var, (kx2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(pn4Var instanceof fvb)) {
                }
                break;
            default:
                gy2 gy2Var2 = gy2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    e2f.b(obj);
                    hs8Var = (hs8) this.c;
                    File file = (File) this.e;
                    ol7 ol7Var = new ol7(file, hs8Var, (byte) 0);
                    Object obj4 = pl7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (pl7.b) {
                        LinkedHashMap linkedHashMap = pl7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        Object obj6 = obj5;
                        if (obj5 == null) {
                            pl7 pl7Var = new pl7(path);
                            linkedHashMap.put(path, pl7Var);
                            obj6 = pl7Var;
                        }
                        pl7 pl7Var2 = (pl7) obj6;
                        pl7Var2.a.add(ol7Var);
                        if (pl7Var2.a.size() == 1) {
                            pl7Var2.startWatching();
                        }
                    }
                    mg5 mg5Var2 = new mg5(path, ol7Var, (byte) 1);
                    edc edcVar2 = edc.a;
                    this.c = hs8Var;
                    this.d = mg5Var2;
                    this.b = (byte) 1;
                    if (hs8Var.e.a(this, edcVar2) != gy2Var2) {
                        mg5Var = mg5Var2;
                    }
                    return gy2Var2;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        e2f.b(obj);
                        return edc.a;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mg5Var = (mg5) this.d;
                hs8Var = (hs8) this.c;
                e2f.b(obj);
                ce4 ce4Var = new ce4(mg5Var, b2);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

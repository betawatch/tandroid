// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qa3 extends lsb implements ow4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qa3(Object obj, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                qa3 qa3Var = new qa3((eb3) obj2, nz2Var, (byte) 0);
                qa3Var.c = obj;
                return qa3Var;
            default:
                qa3 qa3Var2 = new qa3((File) obj2, nz2Var, (byte) 1);
                qa3Var2.c = obj;
                return qa3Var2;
        }
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        switch (b) {
            case 0:
                return ((qa3) create((kq4) obj, (nz2) obj2)).invokeSuspend(emcVar);
            default:
                return ((qa3) create((fz8) obj, (nz2) obj2)).invokeSuspend(emcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (yaf.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0161, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof pl4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0165  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kq4 kq4Var;
        Object obj2;
        fz8 fz8Var;
        hl5 hl5Var;
        byte b = 2;
        byte b2 = 0;
        nz2 nz2Var = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                emc emcVar = emc.a;
                eb3 eb3Var = (eb3) this.e;
                j03 j03Var = j03.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    jcf.b(obj);
                    kq4 kq4Var2 = (kq4) this.c;
                    this.c = kq4Var2;
                    this.b = (byte) 1;
                    Object c = y8e.c(eb3Var.c.c(), new ua3(eb3Var, nz2Var, b3), this);
                    if (c != j03Var) {
                        kq4Var = kq4Var2;
                        obj = c;
                    }
                    return j03Var;
                }
                if (b4 == 1) {
                    kq4 kq4Var3 = (kq4) this.c;
                    jcf.b(obj);
                    kq4Var = kq4Var3;
                } else {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            jcf.b(obj);
                            return emcVar;
                        }
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (a93) this.d;
                    kq4Var = (kq4) this.c;
                    jcf.b(obj);
                    oq4 oq4Var = new oq4(new d65(new fn4(new xq4(new fn4(new ka3(eb3Var, nz2Var, b2), (ccb) eb3Var.h.b, b3), new la3(2, null, (byte) 0), b2), new ma3(obj2, nz2Var, b2), b)), new na3(eb3Var, (nz2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(kq4Var instanceof d4c)) {
                        throw ((d4c) kq4Var).a;
                    }
                    Object e = oq4Var.e(kq4Var, this);
                    if (e != j03Var) {
                        e = emcVar;
                        break;
                    }
                }
                obj2 = (acb) obj;
                if (obj2 instanceof a93) {
                    a93 a93Var = (a93) obj2;
                    Object obj3 = a93Var.b;
                    this.c = kq4Var;
                    this.d = a93Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof klc) {
                        cub.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof zf9)) {
                        break;
                    } else {
                        throw ((zf9) obj2).b;
                    }
                }
                oq4 oq4Var2 = new oq4(new d65(new fn4(new xq4(new fn4(new ka3(eb3Var, nz2Var, b2), (ccb) eb3Var.h.b, b3), new la3(2, null, (byte) 0), b2), new ma3(obj2, nz2Var, b2), b)), new na3(eb3Var, (nz2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(kq4Var instanceof d4c)) {
                }
                break;
            default:
                j03 j03Var2 = j03.a;
                byte b5 = this.b;
                if (b5 == 0) {
                    jcf.b(obj);
                    fz8Var = (fz8) this.c;
                    File file = (File) this.e;
                    tq7 tq7Var = new tq7(file, fz8Var, (byte) 0);
                    Object obj4 = uq7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (uq7.b) {
                        LinkedHashMap linkedHashMap = uq7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new uq7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        uq7 uq7Var = (uq7) obj5;
                        uq7Var.a.add(tq7Var);
                        if (uq7Var.a.size() == 1) {
                            uq7Var.startWatching();
                        }
                    }
                    hl5 hl5Var2 = new hl5(path, tq7Var, (byte) 1);
                    emc emcVar2 = emc.a;
                    this.c = fz8Var;
                    this.d = hl5Var2;
                    this.b = (byte) 1;
                    if (fz8Var.e.a(this, emcVar2) != j03Var2) {
                        hl5Var = hl5Var2;
                    }
                    return j03Var2;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        jcf.b(obj);
                        return emc.a;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hl5Var = (hl5) this.d;
                fz8Var = (fz8) this.c;
                jcf.b(obj);
                yg4 yg4Var = new yg4(hl5Var, b3);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

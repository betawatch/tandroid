// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i73 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i73(Object obj, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                i73 i73Var = new i73((w73) obj2, iw2Var, (byte) 0);
                i73Var.c = obj;
                return i73Var;
            default:
                i73 i73Var2 = new i73((File) obj2, iw2Var, (byte) 1);
                i73Var2.c = obj;
                return i73Var2;
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        switch (b) {
            case 0:
                return ((i73) create((an4) obj, (iw2) obj2)).invokeSuspend(egfVar);
            default:
                return ((i73) create((sq8) obj, (iw2) obj2)).invokeSuspend(egfVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (j7i.a(r5, r14, r13) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0165, code lost:
    
        if (r13 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r13) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof hi4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0169  */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        an4 an4Var;
        Object obj2;
        sq8 sq8Var;
        cg5 cg5Var;
        iw2 iw2Var = null;
        byte b = 1;
        byte b2 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                egf egfVar = egf.a;
                w73 w73Var = (w73) this.e;
                dx2 dx2Var = dx2.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    d8i.b(obj);
                    an4 an4Var2 = (an4) this.c;
                    this.c = an4Var2;
                    this.b = (byte) 1;
                    Object c = v4h.c(w73Var.c.c(), new m73(w73Var, iw2Var, b), this);
                    if (c != dx2Var) {
                        an4Var = an4Var2;
                        obj = c;
                    }
                    return dx2Var;
                }
                if (b3 == 1) {
                    an4 an4Var3 = (an4) this.c;
                    d8i.b(obj);
                    an4Var = an4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            d8i.b(obj);
                            return egfVar;
                        }
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (s53) this.d;
                    an4Var = (an4) this.c;
                    d8i.b(obj);
                    lya lyaVar = (lya) w73Var.h.b;
                    byte b4 = 10;
                    en4 en4Var = new en4(new o53(new nf3(new cu3(new nf3(new c73(w73Var, iw2Var, b2), lyaVar, z4 ? 1 : 0, b4), new d73(2, null, (byte) 0), z3 ? 1 : 0, b4), new e73(obj2, iw2Var, z2 ? 1 : 0), z ? 1 : 0, (byte) 11), b), new f73(w73Var, (iw2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(an4Var instanceof hye)) {
                        throw ((hye) an4Var).a;
                    }
                    Object q = en4Var.q(an4Var, this);
                    if (q != dx2Var) {
                        q = egfVar;
                        break;
                    }
                }
                obj2 = (jya) obj;
                if (obj2 instanceof s53) {
                    s53 s53Var = (s53) obj2;
                    Object obj3 = s53Var.b;
                    this.c = an4Var;
                    this.d = s53Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof lff) {
                        fce.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof d69)) {
                        break;
                    } else {
                        throw ((d69) obj2).b;
                    }
                }
                lya lyaVar2 = (lya) w73Var.h.b;
                byte b42 = 10;
                en4 en4Var2 = new en4(new o53(new nf3(new cu3(new nf3(new c73(w73Var, iw2Var, b2), lyaVar2, z4 ? 1 : 0, b42), new d73(2, null, (byte) 0), z3 ? 1 : 0, b42), new e73(obj2, iw2Var, z2 ? 1 : 0), z ? 1 : 0, (byte) 11), b), new f73(w73Var, (iw2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(an4Var instanceof hye)) {
                }
                break;
            default:
                dx2 dx2Var2 = dx2.a;
                byte b5 = this.b;
                if (b5 == 0) {
                    d8i.b(obj);
                    sq8Var = (sq8) this.c;
                    File file = (File) this.e;
                    zj7 zj7Var = new zj7(file, sq8Var, (byte) 0);
                    Object obj4 = ak7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (ak7.b) {
                        LinkedHashMap linkedHashMap = ak7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        Object obj6 = obj5;
                        if (obj5 == null) {
                            ak7 ak7Var = new ak7(path);
                            linkedHashMap.put(path, ak7Var);
                            obj6 = ak7Var;
                        }
                        ak7 ak7Var2 = (ak7) obj6;
                        ak7Var2.a.add(zj7Var);
                        if (ak7Var2.a.size() == 1) {
                            ak7Var2.startWatching();
                        }
                    }
                    cg5 cg5Var2 = new cg5(path, zj7Var, (byte) 1);
                    egf egfVar2 = egf.a;
                    this.c = sq8Var;
                    this.d = cg5Var2;
                    this.b = (byte) 1;
                    if (sq8Var.e.a(this, egfVar2) != dx2Var2) {
                        cg5Var = cg5Var2;
                    }
                    return dx2Var2;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        d8i.b(obj);
                        return egf.a;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cg5Var = (cg5) this.d;
                sq8Var = (sq8) this.c;
                d8i.b(obj);
                yd4 yd4Var = new yd4(cg5Var, b);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

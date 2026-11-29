// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i93 extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i93(Object obj, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                i93 i93Var = new i93((w93) obj2, fy2Var, (byte) 0);
                i93Var.c = obj;
                return i93Var;
            default:
                i93 i93Var2 = new i93((File) obj2, fy2Var, (byte) 1);
                i93Var2.c = obj;
                return i93Var2;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                return ((i93) create((qn4) obj, (fy2) obj2)).invokeSuspend(iccVar);
            default:
                return ((i93) create((gr8) obj, (fy2) obj2)).invokeSuspend(iccVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (pze.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0161, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof yi4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0165  */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        qn4 qn4Var;
        Object obj2;
        gr8 gr8Var;
        dg5 dg5Var;
        byte b = 2;
        byte b2 = 0;
        fy2 fy2Var = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                icc iccVar = icc.a;
                w93 w93Var = (w93) this.e;
                bz2 bz2Var = bz2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    w0f.b(obj);
                    qn4 qn4Var2 = (qn4) this.c;
                    this.c = qn4Var2;
                    this.b = (byte) 1;
                    Object c = vxd.c(w93Var.c.c(), new m93(w93Var, fy2Var, b3), this);
                    if (c != bz2Var) {
                        qn4Var = qn4Var2;
                        obj = c;
                    }
                    return bz2Var;
                }
                if (b4 == 1) {
                    qn4 qn4Var3 = (qn4) this.c;
                    w0f.b(obj);
                    qn4Var = qn4Var3;
                } else {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            w0f.b(obj);
                            return iccVar;
                        }
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (s73) this.d;
                    qn4Var = (qn4) this.c;
                    w0f.b(obj);
                    un4 un4Var = new un4(new p15(new pk4(new do4(new pk4(new c93(w93Var, fy2Var, b2), (e3b) w93Var.h.b, b3), new d93(2, null, (byte) 0), b2), new e93(obj2, fy2Var, b2), b)), new f93(w93Var, (fy2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(qn4Var instanceof kub)) {
                        throw ((kub) qn4Var).a;
                    }
                    Object j = un4Var.j(qn4Var, this);
                    if (j != bz2Var) {
                        j = iccVar;
                        break;
                    }
                }
                obj2 = (c3b) obj;
                if (obj2 instanceof s73) {
                    s73 s73Var = (s73) obj2;
                    Object obj3 = s73Var.b;
                    this.c = qn4Var;
                    this.d = s73Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof qbc) {
                        okb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof p79)) {
                        break;
                    } else {
                        throw ((p79) obj2).b;
                    }
                }
                un4 un4Var2 = new un4(new p15(new pk4(new do4(new pk4(new c93(w93Var, fy2Var, b2), (e3b) w93Var.h.b, b3), new d93(2, null, (byte) 0), b2), new e93(obj2, fy2Var, b2), b)), new f93(w93Var, (fy2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(qn4Var instanceof kub)) {
                }
                break;
            default:
                bz2 bz2Var2 = bz2.a;
                byte b5 = this.b;
                if (b5 == 0) {
                    w0f.b(obj);
                    gr8Var = (gr8) this.c;
                    File file = (File) this.e;
                    hl7 hl7Var = new hl7(file, gr8Var, (byte) 0);
                    Object obj4 = il7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (il7.b) {
                        LinkedHashMap linkedHashMap = il7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new il7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        il7 il7Var = (il7) obj5;
                        il7Var.a.add(hl7Var);
                        if (il7Var.a.size() == 1) {
                            il7Var.startWatching();
                        }
                    }
                    dg5 dg5Var2 = new dg5(path, hl7Var, (byte) 1);
                    icc iccVar2 = icc.a;
                    this.c = gr8Var;
                    this.d = dg5Var2;
                    this.b = (byte) 1;
                    if (gr8Var.e.a(this, iccVar2) != bz2Var2) {
                        dg5Var = dg5Var2;
                    }
                    return bz2Var2;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        w0f.b(obj);
                        return icc.a;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dg5Var = (dg5) this.d;
                gr8Var = (gr8) this.c;
                w0f.b(obj);
                de4 de4Var = new de4(dg5Var, b3);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

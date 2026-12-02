// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class g93 extends blb implements gu4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g93(Object obj, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                g93 g93Var = new g93((u93) obj2, dy2Var, (byte) 0);
                g93Var.c = obj;
                return g93Var;
            default:
                g93 g93Var2 = new g93((File) obj2, dy2Var, (byte) 1);
                g93Var2.c = obj;
                return g93Var2;
        }
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        switch (b) {
            case 0:
                return ((g93) create((mo4) obj, (dy2) obj2)).invokeSuspend(lecVar);
            default:
                return ((g93) create((lt8) obj, (dy2) obj2)).invokeSuspend(lecVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (d2f.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0161, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof tj4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0165  */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        mo4 mo4Var;
        Object obj2;
        lt8 lt8Var;
        jh5 jh5Var;
        byte b = 2;
        byte b2 = 0;
        dy2 dy2Var = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                lec lecVar = lec.a;
                u93 u93Var = (u93) this.e;
                zy2 zy2Var = zy2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    m3f.b(obj);
                    mo4 mo4Var2 = (mo4) this.c;
                    this.c = mo4Var2;
                    this.b = (byte) 1;
                    Object c = k0e.c(u93Var.c.c(), new k93(u93Var, dy2Var, b3), this);
                    if (c != zy2Var) {
                        mo4Var = mo4Var2;
                        obj = c;
                    }
                    return zy2Var;
                }
                if (b4 == 1) {
                    mo4 mo4Var3 = (mo4) this.c;
                    m3f.b(obj);
                    mo4Var = mo4Var3;
                } else {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            m3f.b(obj);
                            return lecVar;
                        }
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (q73) this.d;
                    mo4Var = (mo4) this.c;
                    m3f.b(obj);
                    qo4 qo4Var = new qo4(new sed(new jl4(new zo4(new jl4(new a93(u93Var, dy2Var, b2), (j5b) u93Var.h.b, b3), new b93(2, null, (byte) 0), b2), new c93(obj2, dy2Var, b2), b)), new d93(u93Var, (dy2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(mo4Var instanceof mwb)) {
                        throw ((mwb) mo4Var).a;
                    }
                    Object k = qo4Var.k(mo4Var, this);
                    if (k != zy2Var) {
                        k = lecVar;
                        break;
                    }
                }
                obj2 = (h5b) obj;
                if (obj2 instanceof q73) {
                    q73 q73Var = (q73) obj2;
                    Object obj3 = q73Var.b;
                    this.c = mo4Var;
                    this.d = q73Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof tdc) {
                        rmb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof s99)) {
                        break;
                    } else {
                        throw ((s99) obj2).b;
                    }
                }
                qo4 qo4Var2 = new qo4(new sed(new jl4(new zo4(new jl4(new a93(u93Var, dy2Var, b2), (j5b) u93Var.h.b, b3), new b93(2, null, (byte) 0), b2), new c93(obj2, dy2Var, b2), b)), new d93(u93Var, (dy2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(mo4Var instanceof mwb)) {
                }
                break;
            default:
                zy2 zy2Var2 = zy2.a;
                byte b5 = this.b;
                if (b5 == 0) {
                    m3f.b(obj);
                    lt8Var = (lt8) this.c;
                    File file = (File) this.e;
                    om7 om7Var = new om7(file, lt8Var, (byte) 0);
                    Object obj4 = pm7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (pm7.b) {
                        LinkedHashMap linkedHashMap = pm7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new pm7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        pm7 pm7Var = (pm7) obj5;
                        pm7Var.a.add(om7Var);
                        if (pm7Var.a.size() == 1) {
                            pm7Var.startWatching();
                        }
                    }
                    jh5 jh5Var2 = new jh5(path, om7Var, (byte) 1);
                    lec lecVar2 = lec.a;
                    this.c = lt8Var;
                    this.d = jh5Var2;
                    this.b = (byte) 1;
                    if (lt8Var.e.a(this, lecVar2) != zy2Var2) {
                        jh5Var = jh5Var2;
                    }
                    return zy2Var2;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        m3f.b(obj);
                        return lec.a;
                    }
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jh5Var = (jh5) this.d;
                lt8Var = (lt8) this.c;
                m3f.b(obj);
                xe4 xe4Var = new xe4(jh5Var, b3);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

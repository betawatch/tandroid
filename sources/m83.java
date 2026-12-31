// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m83 extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m83(Object obj, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                m83 m83Var = new m83((a93) obj2, hx2Var, (byte) 0);
                m83Var.c = obj;
                return m83Var;
            default:
                m83 m83Var2 = new m83((File) obj2, hx2Var, (byte) 1);
                m83Var2.c = obj;
                return m83Var2;
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        switch (b) {
            case 0:
                return ((m83) create((uo4) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            default:
                return ((m83) create((vt8) obj, (hx2) obj2)).invokeSuspend(fgfVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (f7i.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0169, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r7.c(r9, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r2 instanceof bk4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016d  */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        uo4 uo4Var;
        Object obj2;
        vt8 vt8Var;
        yh5 yh5Var;
        byte b = 1;
        hx2 hx2Var = null;
        byte b2 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                fgf fgfVar = fgf.a;
                a93 a93Var = (a93) this.e;
                dy2 dy2Var = dy2.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    x7i.b(obj);
                    uo4 uo4Var2 = (uo4) this.c;
                    this.c = uo4Var2;
                    this.b = (byte) 1;
                    Object c = w4h.c(a93Var.c.c(), new q83(a93Var, hx2Var, b), this);
                    if (c != dy2Var) {
                        uo4Var = uo4Var2;
                        obj = c;
                    }
                    return dy2Var;
                }
                if (b3 == 1) {
                    uo4 uo4Var3 = (uo4) this.c;
                    x7i.b(obj);
                    uo4Var = uo4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            x7i.b(obj);
                            return fgfVar;
                        }
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (w63) this.d;
                    uo4Var = (uo4) this.c;
                    x7i.b(obj);
                    k3b k3bVar = (k3b) a93Var.h.a;
                    boolean z4 = z3 ? 1 : 0;
                    yo4 yo4Var = new yo4(new tq9((Object) new oj3(new nw3((Object) new oj3(new g83(a93Var, hx2Var, b2), k3bVar, z4, (byte) 9), (Object) new h83(2, null, (byte) 0), (byte) 8), new i83(obj2, hx2Var, z2 ? 1 : 0), z ? 1 : 0, (byte) 10), (byte) 28), new j83(a93Var, (hx2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(uo4Var instanceof dye)) {
                        throw ((dye) uo4Var).a;
                    }
                    Object o = yo4Var.o(uo4Var, this);
                    if (o != dy2Var) {
                        o = fgfVar;
                        break;
                    }
                }
                obj2 = (i3b) obj;
                if (obj2 instanceof w63) {
                    w63 w63Var = (w63) obj2;
                    Object obj3 = w63Var.b;
                    this.c = uo4Var;
                    this.d = w63Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof mff) {
                        une.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof t99)) {
                        break;
                    } else {
                        throw ((t99) obj2).b;
                    }
                }
                k3b k3bVar2 = (k3b) a93Var.h.a;
                boolean z42 = z3 ? 1 : 0;
                yo4 yo4Var2 = new yo4(new tq9((Object) new oj3(new nw3((Object) new oj3(new g83(a93Var, hx2Var, b2), k3bVar2, z42, (byte) 9), (Object) new h83(2, null, (byte) 0), (byte) 8), new i83(obj2, hx2Var, z2 ? 1 : 0), z ? 1 : 0, (byte) 10), (byte) 28), new j83(a93Var, (hx2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(uo4Var instanceof dye)) {
                }
                break;
            default:
                dy2 dy2Var2 = dy2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    x7i.b(obj);
                    vt8Var = (vt8) this.c;
                    File file = (File) this.e;
                    om7 om7Var = new om7(file, vt8Var, (byte) 0);
                    Object obj4 = pm7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (pm7.b) {
                        LinkedHashMap linkedHashMap = pm7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        Object obj6 = obj5;
                        if (obj5 == null) {
                            pm7 pm7Var = new pm7(path);
                            linkedHashMap.put(path, pm7Var);
                            obj6 = pm7Var;
                        }
                        pm7 pm7Var2 = (pm7) obj6;
                        pm7Var2.a.add(om7Var);
                        if (pm7Var2.a.size() == 1) {
                            pm7Var2.startWatching();
                        }
                    }
                    yh5 yh5Var2 = new yh5(path, om7Var, (byte) 1);
                    fgf fgfVar2 = fgf.a;
                    this.c = vt8Var;
                    this.d = yh5Var2;
                    this.b = (byte) 1;
                    if (vt8Var.e.a(this, fgfVar2) != dy2Var2) {
                        yh5Var = yh5Var2;
                    }
                    return dy2Var2;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        x7i.b(obj);
                        return fgf.a;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yh5Var = (yh5) this.d;
                vt8Var = (vt8) this.c;
                x7i.b(obj);
                rf4 rf4Var = new rf4(yh5Var, (byte) 1);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

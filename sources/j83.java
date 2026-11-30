// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j83 extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j83(Object obj, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                j83 j83Var = new j83((x83) obj2, ix2Var, (byte) 0);
                j83Var.c = obj;
                return j83Var;
            default:
                j83 j83Var2 = new j83((File) obj2, ix2Var, (byte) 1);
                j83Var2.c = obj;
                return j83Var2;
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        switch (b) {
            case 0:
                return ((j83) create((kn4) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            default:
                return ((j83) create((yq8) obj, (ix2) obj2)).invokeSuspend(xbcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (dze.a(r5, r14, r13) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0163, code lost:
    
        if (r13 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r13) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof pi4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0167  */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kn4 kn4Var;
        Object obj2;
        yq8 yq8Var;
        if5 if5Var;
        ix2 ix2Var = null;
        byte b = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                xbc xbcVar = xbc.a;
                x83 x83Var = (x83) this.e;
                ey2 ey2Var = ey2.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    k0f.b(obj);
                    kn4 kn4Var2 = (kn4) this.c;
                    this.c = kn4Var2;
                    this.b = (byte) 1;
                    Object c = cxd.c(x83Var.c.c(), new n83(x83Var, ix2Var, b2), this);
                    if (c != ey2Var) {
                        kn4Var = kn4Var2;
                        obj = c;
                    }
                    return ey2Var;
                }
                if (b3 == 1) {
                    kn4 kn4Var3 = (kn4) this.c;
                    k0f.b(obj);
                    kn4Var = kn4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            k0f.b(obj);
                            return xbcVar;
                        }
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (t63) this.d;
                    kn4Var = (kn4) this.c;
                    k0f.b(obj);
                    on4 on4Var = new on4(new t05(new vn4(new rn4(new uy6(new d83(x83Var, ix2Var, b), (y2b) x83Var.h.b, z3 ? 1 : 0, (byte) 29), new e83(2, null, (byte) 0), b2), new f83(obj2, ix2Var, z2 ? 1 : 0), z ? 1 : 0)), new g83(x83Var, (ix2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(kn4Var instanceof ytb)) {
                        throw ((ytb) kn4Var).a;
                    }
                    Object k = on4Var.k(kn4Var, this);
                    if (k != ey2Var) {
                        k = xbcVar;
                        break;
                    }
                }
                obj2 = (w2b) obj;
                if (obj2 instanceof t63) {
                    t63 t63Var = (t63) obj2;
                    Object obj3 = t63Var.b;
                    this.c = kn4Var;
                    this.d = t63Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof fbc) {
                        wtb.i("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof i79)) {
                        break;
                    } else {
                        throw ((i79) obj2).b;
                    }
                }
                on4 on4Var2 = new on4(new t05(new vn4(new rn4(new uy6(new d83(x83Var, ix2Var, b), (y2b) x83Var.h.b, z3 ? 1 : 0, (byte) 29), new e83(2, null, (byte) 0), b2), new f83(obj2, ix2Var, z2 ? 1 : 0), z ? 1 : 0)), new g83(x83Var, (ix2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(kn4Var instanceof ytb)) {
                }
                break;
            default:
                ey2 ey2Var2 = ey2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    k0f.b(obj);
                    yq8Var = (yq8) this.c;
                    File file = (File) this.e;
                    mk7 mk7Var = new mk7(file, yq8Var, (byte) 0);
                    Object obj4 = nk7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (nk7.b) {
                        LinkedHashMap linkedHashMap = nk7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        Object obj6 = obj5;
                        if (obj5 == null) {
                            nk7 nk7Var = new nk7(path);
                            linkedHashMap.put(path, nk7Var);
                            obj6 = nk7Var;
                        }
                        nk7 nk7Var2 = (nk7) obj6;
                        nk7Var2.a.add(mk7Var);
                        if (nk7Var2.a.size() == 1) {
                            nk7Var2.startWatching();
                        }
                    }
                    if5 if5Var2 = new if5(path, mk7Var, (byte) 1);
                    xbc xbcVar2 = xbc.a;
                    this.c = yq8Var;
                    this.d = if5Var2;
                    this.b = (byte) 1;
                    if (yq8Var.e.a(this, xbcVar2) != ey2Var2) {
                        if5Var = if5Var2;
                    }
                    return ey2Var2;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        k0f.b(obj);
                        return xbc.a;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                if5Var = (if5) this.d;
                yq8Var = (yq8) this.c;
                k0f.b(obj);
                wd4 wd4Var = new wd4(if5Var, b2);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

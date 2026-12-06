// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ea3 extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea3(Object obj, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ea3 ea3Var = new ea3((sa3) obj2, bz2Var, (byte) 0);
                ea3Var.c = obj;
                return ea3Var;
            default:
                ea3 ea3Var2 = new ea3((File) obj2, bz2Var, (byte) 1);
                ea3Var2.c = obj;
                return ea3Var2;
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        switch (b) {
            case 0:
                return ((ea3) create((rp4) obj, (bz2) obj2)).invokeSuspend(chcVar);
            default:
                return ((ea3) create((ov8) obj, (bz2) obj2)).invokeSuspend(chcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (x4f.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0163, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof al4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0167  */
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rp4 rp4Var;
        Object obj2;
        ov8 ov8Var;
        ti5 ti5Var;
        bz2 bz2Var = null;
        byte b = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                chc chcVar = chc.a;
                sa3 sa3Var = (sa3) this.e;
                xz2 xz2Var = xz2.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    i6f.b(obj);
                    rp4 rp4Var2 = (rp4) this.c;
                    this.c = rp4Var2;
                    this.b = (byte) 1;
                    Object c = e3e.c(sa3Var.c.c(), new ia3(sa3Var, bz2Var, b2), this);
                    if (c != xz2Var) {
                        rp4Var = rp4Var2;
                        obj = c;
                    }
                    return xz2Var;
                }
                if (b3 == 1) {
                    rp4 rp4Var3 = (rp4) this.c;
                    i6f.b(obj);
                    rp4Var = rp4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            i6f.b(obj);
                            return chcVar;
                        }
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (o83) this.d;
                    rp4Var = (rp4) this.c;
                    i6f.b(obj);
                    z7b z7bVar = (z7b) sa3Var.h.a;
                    vp4 vp4Var = new vp4(new in6(new xp4(new e27(new xp4(new y93(sa3Var, bz2Var, b), z7bVar, z3 ? 1 : 0), new z93(2, null, (byte) 0), z2 ? 1 : 0, (byte) 29), new aa3(obj2, bz2Var, z ? 1 : 0), b2)), new ba3(sa3Var, (bz2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(rp4Var instanceof czb)) {
                        throw ((czb) rp4Var).a;
                    }
                    Object j = vp4Var.j(rp4Var, this);
                    if (j != xz2Var) {
                        j = chcVar;
                        break;
                    }
                }
                obj2 = (x7b) obj;
                if (obj2 instanceof o83) {
                    o83 o83Var = (o83) obj2;
                    Object obj3 = o83Var.b;
                    this.c = rp4Var;
                    this.d = o83Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof kgc) {
                        fpb.c("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof ac9)) {
                        break;
                    } else {
                        throw ((ac9) obj2).b;
                    }
                }
                z7b z7bVar2 = (z7b) sa3Var.h.a;
                vp4 vp4Var2 = new vp4(new in6(new xp4(new e27(new xp4(new y93(sa3Var, bz2Var, b), z7bVar2, z3 ? 1 : 0), new z93(2, null, (byte) 0), z2 ? 1 : 0, (byte) 29), new aa3(obj2, bz2Var, z ? 1 : 0), b2)), new ba3(sa3Var, (bz2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(rp4Var instanceof czb)) {
                }
                break;
            default:
                xz2 xz2Var2 = xz2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    i6f.b(obj);
                    ov8Var = (ov8) this.c;
                    File file = (File) this.e;
                    vn7 vn7Var = new vn7(file, ov8Var, (byte) 0);
                    Object obj4 = wn7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (wn7.b) {
                        LinkedHashMap linkedHashMap = wn7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        Object obj6 = obj5;
                        if (obj5 == null) {
                            wn7 wn7Var = new wn7(path);
                            linkedHashMap.put(path, wn7Var);
                            obj6 = wn7Var;
                        }
                        wn7 wn7Var2 = (wn7) obj6;
                        wn7Var2.a.add(vn7Var);
                        if (wn7Var2.a.size() == 1) {
                            wn7Var2.startWatching();
                        }
                    }
                    ti5 ti5Var2 = new ti5(path, vn7Var, (byte) 1);
                    chc chcVar2 = chc.a;
                    this.c = ov8Var;
                    this.d = ti5Var2;
                    this.b = (byte) 1;
                    if (ov8Var.e.a(this, chcVar2) != xz2Var2) {
                        ti5Var = ti5Var2;
                    }
                    return xz2Var2;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        i6f.b(obj);
                        return chc.a;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ti5Var = (ti5) this.d;
                ov8Var = (ov8) this.c;
                i6f.b(obj);
                hg4 hg4Var = new hg4(ti5Var, b2);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

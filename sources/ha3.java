// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ha3 extends hob implements rv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha3(Object obj, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ha3 ha3Var = new ha3((va3) obj2, dz2Var, (byte) 0);
                ha3Var.c = obj;
                return ha3Var;
            default:
                ha3 ha3Var2 = new ha3((File) obj2, dz2Var, (byte) 1);
                ha3Var2.c = obj;
                return ha3Var2;
        }
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        switch (b) {
            case 0:
                return ((ha3) create((vp4) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            default:
                return ((ha3) create((kw8) obj, (dz2) obj2)).invokeSuspend(mhcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (u5f.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0163, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof el4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0167  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        vp4 vp4Var;
        Object obj2;
        kw8 kw8Var;
        wj5 wj5Var;
        dz2 dz2Var = null;
        byte b = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                mhc mhcVar = mhc.a;
                va3 va3Var = (va3) this.e;
                zz2 zz2Var = zz2.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    w6f.b(obj);
                    vp4 vp4Var2 = (vp4) this.c;
                    this.c = vp4Var2;
                    this.b = (byte) 1;
                    Object c = q3e.c(va3Var.c.c(), new la3(va3Var, dz2Var, b2), this);
                    if (c != zz2Var) {
                        vp4Var = vp4Var2;
                        obj = c;
                    }
                    return zz2Var;
                }
                if (b3 == 1) {
                    vp4 vp4Var3 = (vp4) this.c;
                    w6f.b(obj);
                    vp4Var = vp4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            w6f.b(obj);
                            return mhcVar;
                        }
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (r83) this.d;
                    vp4Var = (vp4) this.c;
                    w6f.b(obj);
                    q8b q8bVar = (q8b) va3Var.h.b;
                    zp4 zp4Var = new zp4(new xhd(new bq4(new w27(new bq4(new ba3(va3Var, dz2Var, b), q8bVar, z3 ? 1 : 0), new ca3(2, null, (byte) 0), z2 ? 1 : 0, (byte) 29), new da3(obj2, dz2Var, z ? 1 : 0), b2)), new ea3(va3Var, (dz2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(vp4Var instanceof rzb)) {
                        throw ((rzb) vp4Var).a;
                    }
                    Object i = zp4Var.i(vp4Var, this);
                    if (i != zz2Var) {
                        i = mhcVar;
                        break;
                    }
                }
                obj2 = (o8b) obj;
                if (obj2 instanceof r83) {
                    r83 r83Var = (r83) obj2;
                    Object obj3 = r83Var.b;
                    this.c = vp4Var;
                    this.d = r83Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof sgc) {
                        xpb.d("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof wc9)) {
                        break;
                    } else {
                        throw ((wc9) obj2).b;
                    }
                }
                q8b q8bVar2 = (q8b) va3Var.h.b;
                zp4 zp4Var2 = new zp4(new xhd(new bq4(new w27(new bq4(new ba3(va3Var, dz2Var, b), q8bVar2, z3 ? 1 : 0), new ca3(2, null, (byte) 0), z2 ? 1 : 0, (byte) 29), new da3(obj2, dz2Var, z ? 1 : 0), b2)), new ea3(va3Var, (dz2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(vp4Var instanceof rzb)) {
                }
                break;
            default:
                zz2 zz2Var2 = zz2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    w6f.b(obj);
                    kw8Var = (kw8) this.c;
                    File file = (File) this.e;
                    po7 po7Var = new po7(file, kw8Var, (byte) 0);
                    Object obj4 = qo7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (qo7.b) {
                        LinkedHashMap linkedHashMap = qo7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        Object obj6 = obj5;
                        if (obj5 == null) {
                            qo7 qo7Var = new qo7(path);
                            linkedHashMap.put(path, qo7Var);
                            obj6 = qo7Var;
                        }
                        qo7 qo7Var2 = (qo7) obj6;
                        qo7Var2.a.add(po7Var);
                        if (qo7Var2.a.size() == 1) {
                            qo7Var2.startWatching();
                        }
                    }
                    wj5 wj5Var2 = new wj5(path, po7Var, (byte) 1);
                    mhc mhcVar2 = mhc.a;
                    this.c = kw8Var;
                    this.d = wj5Var2;
                    this.b = (byte) 1;
                    if (kw8Var.e.a(this, mhcVar2) != zz2Var2) {
                        wj5Var = wj5Var2;
                    }
                    return zz2Var2;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        w6f.b(obj);
                        return mhc.a;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wj5Var = (wj5) this.d;
                kw8Var = (kw8) this.c;
                w6f.b(obj);
                kg4 kg4Var = new kg4(wj5Var, b2);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

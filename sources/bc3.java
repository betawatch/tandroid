// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bc3 extends gyb implements l05 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bc3(Object obj, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.e = obj;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                bc3 bc3Var = new bc3((pc3) obj2, v03Var, (byte) 0);
                bc3Var.c = obj;
                return bc3Var;
            default:
                bc3 bc3Var2 = new bc3((File) obj2, v03Var, (byte) 1);
                bc3Var2.c = obj;
                return bc3Var2;
        }
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        switch (b) {
            case 0:
                return ((bc3) create((eu4) obj, (v03) obj2)).invokeSuspend(fscVar);
            default:
                return ((bc3) create((i49) obj, (v03) obj2)).invokeSuspend(fscVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (sif.a(r5, r14, r13) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0163, code lost:
    
        if (r13 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r13) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof kp4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0167  */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        eu4 eu4Var;
        Object obj2;
        i49 i49Var;
        op5 op5Var;
        byte b = 0;
        v03 v03Var = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                fsc fscVar = fsc.a;
                pc3 pc3Var = (pc3) this.e;
                r13 r13Var = r13.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    wjf.b(obj);
                    eu4 eu4Var2 = (eu4) this.c;
                    this.c = eu4Var2;
                    this.b = (byte) 1;
                    Object c = lge.c(pc3Var.c.c(), new fc3(pc3Var, v03Var, b2), this);
                    if (c != r13Var) {
                        eu4Var = eu4Var2;
                        obj = c;
                    }
                    return r13Var;
                }
                if (b3 == 1) {
                    eu4 eu4Var3 = (eu4) this.c;
                    wjf.b(obj);
                    eu4Var = eu4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            wjf.b(obj);
                            return fscVar;
                        }
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (la3) this.d;
                    eu4Var = (eu4) this.c;
                    wjf.b(obj);
                    iu4 iu4Var = new iu4(new ha5(new bb4(new lu4(new bb4(new vb3(pc3Var, v03Var, b), (cib) pc3Var.h.a, (byte) 4), new wb3(2, null, (byte) 0), b2), new xb3(obj2, v03Var, b), (byte) 5)), new yb3(pc3Var, (v03) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(eu4Var instanceof y9c)) {
                        throw ((y9c) eu4Var).a;
                    }
                    Object d = iu4Var.d(eu4Var, this);
                    if (d != r13Var) {
                        d = fscVar;
                        break;
                    }
                }
                obj2 = (aib) obj;
                if (obj2 instanceof la3) {
                    la3 la3Var = (la3) obj2;
                    Object obj3 = la3Var.b;
                    this.c = eu4Var;
                    this.d = la3Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof lrc) {
                        wzb.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof zk9)) {
                        break;
                    } else {
                        throw ((zk9) obj2).b;
                    }
                }
                iu4 iu4Var2 = new iu4(new ha5(new bb4(new lu4(new bb4(new vb3(pc3Var, v03Var, b), (cib) pc3Var.h.a, (byte) 4), new wb3(2, null, (byte) 0), b2), new xb3(obj2, v03Var, b), (byte) 5)), new yb3(pc3Var, (v03) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(eu4Var instanceof y9c)) {
                }
                break;
            default:
                r13 r13Var2 = r13.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    wjf.b(obj);
                    i49Var = (i49) this.c;
                    File file = (File) this.e;
                    mv7 mv7Var = new mv7(file, i49Var, (byte) 0);
                    Object obj4 = nv7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (nv7.b) {
                        LinkedHashMap linkedHashMap = nv7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new nv7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        nv7 nv7Var = (nv7) obj5;
                        nv7Var.a.add(mv7Var);
                        if (nv7Var.a.size() == 1) {
                            nv7Var.startWatching();
                        }
                    }
                    op5 op5Var2 = new op5(path, mv7Var, (byte) 1);
                    fsc fscVar2 = fsc.a;
                    this.c = i49Var;
                    this.d = op5Var2;
                    this.b = (byte) 1;
                    if (i49Var.e.a(this, fscVar2) != r13Var2) {
                        op5Var = op5Var2;
                    }
                    return r13Var2;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        wjf.b(obj);
                        return fsc.a;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                op5Var = (op5) this.d;
                i49Var = (i49) this.c;
                wjf.b(obj);
                qk4 qk4Var = new qk4(op5Var, b2);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

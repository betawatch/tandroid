// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class aa3 extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aa3(Object obj, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                aa3 aa3Var = new aa3((oa3) obj2, uy2Var, (byte) 0);
                aa3Var.c = obj;
                return aa3Var;
            default:
                aa3 aa3Var2 = new aa3((File) obj2, uy2Var, (byte) 1);
                aa3Var2.c = obj;
                return aa3Var2;
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                return ((aa3) create((fr4) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            default:
                return ((aa3) create((ex8) obj, (uy2) obj2)).invokeSuspend(j4fVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (lvh.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0167, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r7.c(r9, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r3 instanceof nm4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016b  */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        fr4 fr4Var;
        Object obj2;
        ex8 ex8Var;
        yk5 yk5Var;
        byte b = 0;
        byte b2 = 1;
        uy2 uy2Var = null;
        switch (this.a) {
            case 0:
                j4f j4fVar = j4f.a;
                oa3 oa3Var = (oa3) this.e;
                qz2 qz2Var = qz2.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    gwh.b(obj);
                    fr4 fr4Var2 = (fr4) this.c;
                    this.c = fr4Var2;
                    this.b = (byte) 1;
                    Object c = atg.c(oa3Var.c.c(), new ea3(oa3Var, uy2Var, b2), this);
                    if (c != qz2Var) {
                        fr4Var = fr4Var2;
                        obj = c;
                    }
                    return qz2Var;
                }
                if (b3 == 1) {
                    fr4 fr4Var3 = (fr4) this.c;
                    gwh.b(obj);
                    fr4Var = fr4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            gwh.b(obj);
                            return j4fVar;
                        }
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (k83) this.d;
                    fr4Var = (fr4) this.c;
                    gwh.b(obj);
                    jr4 jr4Var = new jr4(new i75((Object) new dy3((Object) new jf4((Object) new dy3((Object) new u93(oa3Var, uy2Var, b), oa3Var.h.b, (byte) 7), (Object) new v93(2, null, (byte) 0), (byte) 4), (Object) new w93(obj2, uy2Var, b), (byte) 8), (byte) 29), new x93(oa3Var, (uy2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(fr4Var instanceof jme)) {
                        throw ((jme) fr4Var).a;
                    }
                    Object f = jr4Var.f(fr4Var, this);
                    if (f != qz2Var) {
                        f = j4fVar;
                        break;
                    }
                }
                obj2 = (n8b) obj;
                if (obj2 instanceof k83) {
                    k83 k83Var = (k83) obj2;
                    Object obj3 = k83Var.b;
                    this.c = fr4Var;
                    this.d = k83Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof p3f) {
                        vce.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof md9)) {
                        break;
                    } else {
                        throw ((md9) obj2).b;
                    }
                }
                jr4 jr4Var2 = new jr4(new i75((Object) new dy3((Object) new jf4((Object) new dy3((Object) new u93(oa3Var, uy2Var, b), oa3Var.h.b, (byte) 7), (Object) new v93(2, null, (byte) 0), (byte) 4), (Object) new w93(obj2, uy2Var, b), (byte) 8), (byte) 29), new x93(oa3Var, (uy2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(fr4Var instanceof jme)) {
                }
                break;
            default:
                qz2 qz2Var2 = qz2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    gwh.b(obj);
                    ex8Var = (ex8) this.c;
                    File file = (File) this.e;
                    pp7 pp7Var = new pp7(file, ex8Var, (byte) 0);
                    Object obj4 = qp7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (qp7.b) {
                        LinkedHashMap linkedHashMap = qp7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new qp7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        qp7 qp7Var = (qp7) obj5;
                        qp7Var.a.add(pp7Var);
                        if (qp7Var.a.size() == 1) {
                            qp7Var.startWatching();
                        }
                    }
                    yk5 yk5Var2 = new yk5(path, pp7Var, (byte) 1);
                    j4f j4fVar2 = j4f.a;
                    this.c = ex8Var;
                    this.d = yk5Var2;
                    this.b = (byte) 1;
                    if (ex8Var.e.a(this, j4fVar2) != qz2Var2) {
                        yk5Var = yk5Var2;
                    }
                    return qz2Var2;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        gwh.b(obj);
                        return j4f.a;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yk5Var = (yk5) this.d;
                ex8Var = (ex8) this.c;
                gwh.b(obj);
                uh4 uh4Var = new uh4(yk5Var, (byte) 1);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

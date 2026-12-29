// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ba3 extends lqb implements lx4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ba3(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ba3 ba3Var = new ba3((pa3) obj2, wy2Var, (byte) 0);
                ba3Var.c = obj;
                return ba3Var;
            default:
                ba3 ba3Var2 = new ba3((File) obj2, wy2Var, (byte) 1);
                ba3Var2.c = obj;
                return ba3Var2;
        }
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                return ((ba3) create((gr4) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            default:
                return ((ba3) create((vy8) obj, (wy2) obj2)).invokeSuspend(a8fVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (dzh.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0167, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r7.c(r9, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r3 instanceof om4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016b  */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        gr4 gr4Var;
        Object obj2;
        vy8 vy8Var;
        al5 al5Var;
        byte b = 0;
        byte b2 = 1;
        wy2 wy2Var = null;
        switch (this.a) {
            case 0:
                a8f a8fVar = a8f.a;
                pa3 pa3Var = (pa3) this.e;
                sz2 sz2Var = sz2.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    wzh.b(obj);
                    gr4 gr4Var2 = (gr4) this.c;
                    this.c = gr4Var2;
                    this.b = (byte) 1;
                    Object c = uwg.c(pa3Var.c.c(), new fa3(pa3Var, wy2Var, b2), this);
                    if (c != sz2Var) {
                        gr4Var = gr4Var2;
                        obj = c;
                    }
                    return sz2Var;
                }
                if (b3 == 1) {
                    gr4 gr4Var3 = (gr4) this.c;
                    wzh.b(obj);
                    gr4Var = gr4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            wzh.b(obj);
                            return a8fVar;
                        }
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (l83) this.d;
                    gr4Var = (gr4) this.c;
                    wzh.b(obj);
                    kr4 kr4Var = new kr4(new j75((Object) new ey3((Object) new kf4((Object) new ey3((Object) new v93(pa3Var, wy2Var, b), pa3Var.h.b, (byte) 7), (Object) new w93(2, null, (byte) 0), (byte) 4), (Object) new x93(obj2, wy2Var, b), (byte) 8), (byte) 29), new y93(pa3Var, (wy2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(gr4Var instanceof hpe)) {
                        throw ((hpe) gr4Var).a;
                    }
                    Object f = kr4Var.f(gr4Var, this);
                    if (f != sz2Var) {
                        f = a8fVar;
                        break;
                    }
                }
                obj2 = (gab) obj;
                if (obj2 instanceof l83) {
                    l83 l83Var = (l83) obj2;
                    Object obj3 = l83Var.b;
                    this.c = gr4Var;
                    this.d = l83Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof h7f) {
                        rfe.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof ef9)) {
                        break;
                    } else {
                        throw ((ef9) obj2).b;
                    }
                }
                kr4 kr4Var2 = new kr4(new j75((Object) new ey3((Object) new kf4((Object) new ey3((Object) new v93(pa3Var, wy2Var, b), pa3Var.h.b, (byte) 7), (Object) new w93(2, null, (byte) 0), (byte) 4), (Object) new x93(obj2, wy2Var, b), (byte) 8), (byte) 29), new y93(pa3Var, (wy2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(gr4Var instanceof hpe)) {
                }
                break;
            default:
                sz2 sz2Var2 = sz2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    wzh.b(obj);
                    vy8Var = (vy8) this.c;
                    File file = (File) this.e;
                    uq7 uq7Var = new uq7(file, vy8Var, (byte) 0);
                    Object obj4 = vq7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (vq7.b) {
                        LinkedHashMap linkedHashMap = vq7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new vq7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        vq7 vq7Var = (vq7) obj5;
                        vq7Var.a.add(uq7Var);
                        if (vq7Var.a.size() == 1) {
                            vq7Var.startWatching();
                        }
                    }
                    al5 al5Var2 = new al5(path, uq7Var, (byte) 1);
                    a8f a8fVar2 = a8f.a;
                    this.c = vy8Var;
                    this.d = al5Var2;
                    this.b = (byte) 1;
                    if (vy8Var.e.a(this, a8fVar2) != sz2Var2) {
                        al5Var = al5Var2;
                    }
                    return sz2Var2;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        wzh.b(obj);
                        return a8f.a;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                al5Var = (al5) this.d;
                vy8Var = (vy8) this.c;
                wzh.b(obj);
                vh4 vh4Var = new vh4(al5Var, (byte) 1);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

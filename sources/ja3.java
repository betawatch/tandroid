// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ja3 extends lob implements tv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ja3(Object obj, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ja3 ja3Var = new ja3((xa3) obj2, gz2Var, (byte) 0);
                ja3Var.c = obj;
                return ja3Var;
            default:
                ja3 ja3Var2 = new ja3((File) obj2, gz2Var, (byte) 1);
                ja3Var2.c = obj;
                return ja3Var2;
        }
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        switch (b) {
            case 0:
                return ((ja3) create((xp4) obj, (gz2) obj2)).invokeSuspend(whcVar);
            default:
                return ((ja3) create((tw8) obj, (gz2) obj2)).invokeSuspend(whcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (d6f.a(r5, r13, r12) == r0) goto L25;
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
        xp4 xp4Var;
        Object obj2;
        tw8 tw8Var;
        xj5 xj5Var;
        gz2 gz2Var = null;
        byte b = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                whc whcVar = whc.a;
                xa3 xa3Var = (xa3) this.e;
                c03 c03Var = c03.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    f7f.b(obj);
                    xp4 xp4Var2 = (xp4) this.c;
                    this.c = xp4Var2;
                    this.b = (byte) 1;
                    Object c = x3e.c(xa3Var.c.c(), new na3(xa3Var, gz2Var, b2), this);
                    if (c != c03Var) {
                        xp4Var = xp4Var2;
                        obj = c;
                    }
                    return c03Var;
                }
                if (b3 == 1) {
                    xp4 xp4Var3 = (xp4) this.c;
                    f7f.b(obj);
                    xp4Var = xp4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            f7f.b(obj);
                            return whcVar;
                        }
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (t83) this.d;
                    xp4Var = (xp4) this.c;
                    f7f.b(obj);
                    v8b v8bVar = (v8b) xa3Var.h.b;
                    bq4 bq4Var = new bq4(new oo6(new dq4(new i37(new dq4(new da3(xa3Var, gz2Var, b), v8bVar, z3 ? 1 : 0), new ea3(2, null, (byte) 0), z2 ? 1 : 0, (byte) 29), new fa3(obj2, gz2Var, z ? 1 : 0), b2)), new ga3(xa3Var, (gz2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(xp4Var instanceof wzb)) {
                        throw ((wzb) xp4Var).a;
                    }
                    Object i = bq4Var.i(xp4Var, this);
                    if (i != c03Var) {
                        i = whcVar;
                        break;
                    }
                }
                obj2 = (t8b) obj;
                if (obj2 instanceof t83) {
                    t83 t83Var = (t83) obj2;
                    Object obj3 = t83Var.b;
                    this.c = xp4Var;
                    this.d = t83Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof ehc) {
                        bqb.d("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof fd9)) {
                        break;
                    } else {
                        throw ((fd9) obj2).b;
                    }
                }
                v8b v8bVar2 = (v8b) xa3Var.h.b;
                bq4 bq4Var2 = new bq4(new oo6(new dq4(new i37(new dq4(new da3(xa3Var, gz2Var, b), v8bVar2, z3 ? 1 : 0), new ea3(2, null, (byte) 0), z2 ? 1 : 0, (byte) 29), new fa3(obj2, gz2Var, z ? 1 : 0), b2)), new ga3(xa3Var, (gz2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(xp4Var instanceof wzb)) {
                }
                break;
            default:
                c03 c03Var2 = c03.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    f7f.b(obj);
                    tw8Var = (tw8) this.c;
                    File file = (File) this.e;
                    cp7 cp7Var = new cp7(file, tw8Var, (byte) 0);
                    Object obj4 = dp7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (dp7.b) {
                        LinkedHashMap linkedHashMap = dp7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        Object obj6 = obj5;
                        if (obj5 == null) {
                            dp7 dp7Var = new dp7(path);
                            linkedHashMap.put(path, dp7Var);
                            obj6 = dp7Var;
                        }
                        dp7 dp7Var2 = (dp7) obj6;
                        dp7Var2.a.add(cp7Var);
                        if (dp7Var2.a.size() == 1) {
                            dp7Var2.startWatching();
                        }
                    }
                    xj5 xj5Var2 = new xj5(path, cp7Var, (byte) 1);
                    whc whcVar2 = whc.a;
                    this.c = tw8Var;
                    this.d = xj5Var2;
                    this.b = (byte) 1;
                    if (tw8Var.e.a(this, whcVar2) != c03Var2) {
                        xj5Var = xj5Var2;
                    }
                    return c03Var2;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        f7f.b(obj);
                        return whc.a;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xj5Var = (xj5) this.d;
                tw8Var = (tw8) this.c;
                f7f.b(obj);
                lg4 lg4Var = new lg4(xj5Var, b2);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

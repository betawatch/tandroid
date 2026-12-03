// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class aa3 extends ulb implements bv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aa3(Object obj, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                aa3 aa3Var = new aa3((oa3) obj2, xy2Var, (byte) 0);
                aa3Var.c = obj;
                return aa3Var;
            default:
                aa3 aa3Var2 = new aa3((File) obj2, xy2Var, (byte) 1);
                aa3Var2.c = obj;
                return aa3Var2;
        }
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((aa3) create((hp4) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            default:
                return ((aa3) create((bu8) obj, (xy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (a3f.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0161, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof nk4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0165  */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        hp4 hp4Var;
        Object obj2;
        bu8 bu8Var;
        fi5 fi5Var;
        byte b = 2;
        byte b2 = 0;
        xy2 xy2Var = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                gfc gfcVar = gfc.a;
                oa3 oa3Var = (oa3) this.e;
                tz2 tz2Var = tz2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    j4f.b(obj);
                    hp4 hp4Var2 = (hp4) this.c;
                    this.c = hp4Var2;
                    this.b = (byte) 1;
                    Object c = j1e.c(oa3Var.c.c(), new ea3(oa3Var, xy2Var, b3), this);
                    if (c != tz2Var) {
                        hp4Var = hp4Var2;
                        obj = c;
                    }
                    return tz2Var;
                }
                if (b4 == 1) {
                    hp4 hp4Var3 = (hp4) this.c;
                    j4f.b(obj);
                    hp4Var = hp4Var3;
                } else {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            j4f.b(obj);
                            return gfcVar;
                        }
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (k83) this.d;
                    hp4Var = (hp4) this.c;
                    j4f.b(obj);
                    lp4 lp4Var = new lp4(new rfd(new em4(new up4(new em4(new u93(oa3Var, xy2Var, b2), (c6b) oa3Var.h.b, b3), new v93(2, null, (byte) 0), b2), new w93(obj2, xy2Var, b2), b)), new x93(oa3Var, (xy2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(hp4Var instanceof exb)) {
                        throw ((exb) hp4Var).a;
                    }
                    Object k = lp4Var.k(hp4Var, this);
                    if (k != tz2Var) {
                        k = gfcVar;
                        break;
                    }
                }
                obj2 = (a6b) obj;
                if (obj2 instanceof k83) {
                    k83 k83Var = (k83) obj2;
                    Object obj3 = k83Var.b;
                    this.c = hp4Var;
                    this.d = k83Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof oec) {
                        knb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof ka9)) {
                        break;
                    } else {
                        throw ((ka9) obj2).b;
                    }
                }
                lp4 lp4Var2 = new lp4(new rfd(new em4(new up4(new em4(new u93(oa3Var, xy2Var, b2), (c6b) oa3Var.h.b, b3), new v93(2, null, (byte) 0), b2), new w93(obj2, xy2Var, b2), b)), new x93(oa3Var, (xy2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(hp4Var instanceof exb)) {
                }
                break;
            default:
                tz2 tz2Var2 = tz2.a;
                byte b5 = this.b;
                if (b5 == 0) {
                    j4f.b(obj);
                    bu8Var = (bu8) this.c;
                    File file = (File) this.e;
                    en7 en7Var = new en7(file, bu8Var, (byte) 0);
                    Object obj4 = fn7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (fn7.b) {
                        LinkedHashMap linkedHashMap = fn7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new fn7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        fn7 fn7Var = (fn7) obj5;
                        fn7Var.a.add(en7Var);
                        if (fn7Var.a.size() == 1) {
                            fn7Var.startWatching();
                        }
                    }
                    fi5 fi5Var2 = new fi5(path, en7Var, (byte) 1);
                    gfc gfcVar2 = gfc.a;
                    this.c = bu8Var;
                    this.d = fi5Var2;
                    this.b = (byte) 1;
                    if (bu8Var.e.a(this, gfcVar2) != tz2Var2) {
                        fi5Var = fi5Var2;
                    }
                    return tz2Var2;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        j4f.b(obj);
                        return gfc.a;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fi5Var = (fi5) this.d;
                bu8Var = (bu8) this.c;
                j4f.b(obj);
                uf4 uf4Var = new uf4(fi5Var, b3);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

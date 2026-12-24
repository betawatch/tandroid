// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fd3 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd3(Object obj, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.e = obj;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                fd3 fd3Var = new fd3((td3) obj2, x13Var, (byte) 0);
                fd3Var.c = obj;
                return fd3Var;
            default:
                fd3 fd3Var2 = new fd3((File) obj2, x13Var, (byte) 1);
                fd3Var2.c = obj;
                return fd3Var2;
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        switch (b) {
            case 0:
                return ((fd3) create((jv4) obj, (x13) obj2)).invokeSuspend(nucVar);
            default:
                return ((fd3) create((x59) obj, (x13) obj2)).invokeSuspend(nucVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (flf.a(r5, r12, r11) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0162, code lost:
    
        if (r11 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r7.c(r9, r11) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r3 instanceof qq4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0166  */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        jv4 jv4Var;
        Object obj2;
        x59 x59Var;
        vq5 vq5Var;
        byte b = 2;
        byte b2 = 0;
        byte b3 = 1;
        x13 x13Var = null;
        switch (this.a) {
            case 0:
                nuc nucVar = nuc.a;
                td3 td3Var = (td3) this.e;
                t23 t23Var = t23.a;
                byte b4 = this.b;
                byte b5 = 3;
                if (b4 == 0) {
                    jmf.b(obj);
                    jv4 jv4Var2 = (jv4) this.c;
                    this.c = jv4Var2;
                    this.b = (byte) 1;
                    Object c = bje.c(td3Var.c.c(), new jd3(td3Var, x13Var, b3), this);
                    if (c != t23Var) {
                        jv4Var = jv4Var2;
                        obj = c;
                    }
                    return t23Var;
                }
                if (b4 == 1) {
                    jv4 jv4Var3 = (jv4) this.c;
                    jmf.b(obj);
                    jv4Var = jv4Var3;
                } else {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            jmf.b(obj);
                            return nucVar;
                        }
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (pb3) this.d;
                    jv4Var = (jv4) this.c;
                    jmf.b(obj);
                    nv4 nv4Var = new nv4(new qb5(new aj4(new ct4(new aj4(new zc3(td3Var, x13Var, b2), (akb) td3Var.h.a, b5), new ad3(2, null, (byte) 0), b), new bd3(obj2, x13Var, b2), (byte) 4)), new cd3(td3Var, (x13) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(jv4Var instanceof acc)) {
                        throw ((acc) jv4Var).a;
                    }
                    Object e = nv4Var.e(jv4Var, this);
                    if (e != t23Var) {
                        e = nucVar;
                        break;
                    }
                }
                obj2 = (yjb) obj;
                if (obj2 instanceof pb3) {
                    pb3 pb3Var = (pb3) obj2;
                    Object obj3 = pb3Var.b;
                    this.c = jv4Var;
                    this.d = pb3Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof ttc) {
                        w5c.h("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof tm9)) {
                        break;
                    } else {
                        throw ((tm9) obj2).b;
                    }
                }
                nv4 nv4Var2 = new nv4(new qb5(new aj4(new ct4(new aj4(new zc3(td3Var, x13Var, b2), (akb) td3Var.h.a, b5), new ad3(2, null, (byte) 0), b), new bd3(obj2, x13Var, b2), (byte) 4)), new cd3(td3Var, (x13) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(jv4Var instanceof acc)) {
                }
                break;
            default:
                t23 t23Var2 = t23.a;
                byte b6 = this.b;
                if (b6 == 0) {
                    jmf.b(obj);
                    x59Var = (x59) this.c;
                    File file = (File) this.e;
                    xw7 xw7Var = new xw7(file, x59Var, (byte) 0);
                    Object obj4 = yw7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (yw7.b) {
                        LinkedHashMap linkedHashMap = yw7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new yw7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        yw7 yw7Var = (yw7) obj5;
                        yw7Var.a.add(xw7Var);
                        if (yw7Var.a.size() == 1) {
                            yw7Var.startWatching();
                        }
                    }
                    vq5 vq5Var2 = new vq5(path, xw7Var, (byte) 1);
                    nuc nucVar2 = nuc.a;
                    this.c = x59Var;
                    this.d = vq5Var2;
                    this.b = (byte) 1;
                    if (x59Var.e.a(this, nucVar2) != t23Var2) {
                        vq5Var = vq5Var2;
                    }
                    return t23Var2;
                }
                if (b6 != 1) {
                    if (b6 == 2) {
                        jmf.b(obj);
                        return nuc.a;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                vq5Var = (vq5) this.d;
                x59Var = (x59) this.c;
                jmf.b(obj);
                ul4 ul4Var = new ul4(vq5Var, b3);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

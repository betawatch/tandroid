// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dd3 extends bzb implements o15 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dd3(Object obj, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.e = obj;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                dd3 dd3Var = new dd3((rd3) obj2, v13Var, (byte) 0);
                dd3Var.c = obj;
                return dd3Var;
            default:
                dd3 dd3Var2 = new dd3((File) obj2, v13Var, (byte) 1);
                dd3Var2.c = obj;
                return dd3Var2;
        }
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        switch (b) {
            case 0:
                return ((dd3) create((hv4) obj, (v13) obj2)).invokeSuspend(etcVar);
            default:
                return ((dd3) create((y49) obj, (v13) obj2)).invokeSuspend(etcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (bkf.a(r5, r12, r11) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0162, code lost:
    
        if (r11 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r7.c(r9, r11) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r3 instanceof oq4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0166  */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        hv4 hv4Var;
        Object obj2;
        y49 y49Var;
        rq5 rq5Var;
        byte b = 2;
        byte b2 = 0;
        byte b3 = 1;
        v13 v13Var = null;
        switch (this.a) {
            case 0:
                etc etcVar = etc.a;
                rd3 rd3Var = (rd3) this.e;
                r23 r23Var = r23.a;
                byte b4 = this.b;
                byte b5 = 3;
                if (b4 == 0) {
                    blf.b(obj);
                    hv4 hv4Var2 = (hv4) this.c;
                    this.c = hv4Var2;
                    this.b = (byte) 1;
                    Object c = the.c(rd3Var.c.c(), new hd3(rd3Var, v13Var, b3), this);
                    if (c != r23Var) {
                        hv4Var = hv4Var2;
                        obj = c;
                    }
                    return r23Var;
                }
                if (b4 == 1) {
                    hv4 hv4Var3 = (hv4) this.c;
                    blf.b(obj);
                    hv4Var = hv4Var3;
                } else {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            blf.b(obj);
                            return etcVar;
                        }
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (nb3) this.d;
                    hv4Var = (hv4) this.c;
                    blf.b(obj);
                    lv4 lv4Var = new lv4(new ob5(new yi4(new at4(new yi4(new xc3(rd3Var, v13Var, b2), (bjb) rd3Var.h.a, b5), new yc3(2, null, (byte) 0), b), new zc3(obj2, v13Var, b2), (byte) 4)), new ad3(rd3Var, (v13) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(hv4Var instanceof sac)) {
                        throw ((sac) hv4Var).a;
                    }
                    Object e = lv4Var.e(hv4Var, this);
                    if (e != r23Var) {
                        e = etcVar;
                        break;
                    }
                }
                obj2 = (zib) obj;
                if (obj2 instanceof nb3) {
                    nb3 nb3Var = (nb3) obj2;
                    Object obj3 = nb3Var.b;
                    this.c = hv4Var;
                    this.d = nb3Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof ksc) {
                        qac.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof tl9)) {
                        break;
                    } else {
                        throw ((tl9) obj2).b;
                    }
                }
                lv4 lv4Var2 = new lv4(new ob5(new yi4(new at4(new yi4(new xc3(rd3Var, v13Var, b2), (bjb) rd3Var.h.a, b5), new yc3(2, null, (byte) 0), b), new zc3(obj2, v13Var, b2), (byte) 4)), new ad3(rd3Var, (v13) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(hv4Var instanceof sac)) {
                }
                break;
            default:
                r23 r23Var2 = r23.a;
                byte b6 = this.b;
                if (b6 == 0) {
                    blf.b(obj);
                    y49Var = (y49) this.c;
                    File file = (File) this.e;
                    jw7 jw7Var = new jw7(file, y49Var, (byte) 0);
                    Object obj4 = kw7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (kw7.b) {
                        LinkedHashMap linkedHashMap = kw7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new kw7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        kw7 kw7Var = (kw7) obj5;
                        kw7Var.a.add(jw7Var);
                        if (kw7Var.a.size() == 1) {
                            kw7Var.startWatching();
                        }
                    }
                    rq5 rq5Var2 = new rq5(path, jw7Var, (byte) 1);
                    etc etcVar2 = etc.a;
                    this.c = y49Var;
                    this.d = rq5Var2;
                    this.b = (byte) 1;
                    if (y49Var.e.a(this, etcVar2) != r23Var2) {
                        rq5Var = rq5Var2;
                    }
                    return r23Var2;
                }
                if (b6 != 1) {
                    if (b6 == 2) {
                        blf.b(obj);
                        return etc.a;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rq5Var = (rq5) this.d;
                y49Var = (y49) this.c;
                blf.b(obj);
                sl4 sl4Var = new sl4(rq5Var, b3);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}

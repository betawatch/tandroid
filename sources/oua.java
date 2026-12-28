// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class oua implements ny5 {
    public final oq7 a = new oq7();
    public final yu9 b = new yu9((byte) 7);
    public final f98 c = new f98((Object) new nua(2, null), (byte) 19);

    public oua(String str) {
    }

    @Override // ny5
    public final Object a(na3 na3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // ny5
    public final Object b(uy2 uy2Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r8 != r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r8 != r5) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v0, types: [oua] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [oq7] */
    @Override // ny5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ww4 ww4Var, uy2 uy2Var) {
        lua luaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (uy2Var instanceof lua) {
                luaVar = (lua) uy2Var;
                int i2 = luaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    luaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = luaVar.c;
                    i = luaVar.e;
                    qz2 qz2Var = qz2.a;
                    if (i != 0) {
                        gwh.b(obj3);
                        luaVar.a = ww4Var;
                        oq7 oq7Var = this.a;
                        luaVar.b = oq7Var;
                        luaVar.e = 1;
                        Object d = oq7Var.d(luaVar);
                        obj = oq7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                vce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (mq7) luaVar.a;
                            gwh.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = luaVar.b;
                        ww4Var = (ww4) luaVar.a;
                        gwh.b(obj3);
                        obj = obj5;
                    }
                    luaVar.a = obj;
                    luaVar.b = null;
                    luaVar.e = 2;
                    obj3 = ww4Var.invoke(luaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            luaVar.a = obj;
            luaVar.b = null;
            luaVar.e = 2;
            obj3 = ww4Var.invoke(luaVar);
            obj2 = obj;
        } finally {
            ((oq7) this).f(null);
        }
        luaVar = new lua(this, uy2Var);
        Object obj32 = luaVar.c;
        i = luaVar.e;
        qz2 qz2Var2 = qz2.a;
    }

    @Override // ny5
    public final er4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // ny5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(kx4 kx4Var, uy2 uy2Var) {
        mua muaVar;
        int i;
        oq7 oq7Var;
        boolean z;
        Throwable th;
        if (uy2Var instanceof mua) {
            muaVar = (mua) uy2Var;
            int i2 = muaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                muaVar.e = i2 - TLObject.FLAG_31;
                Object obj = muaVar.c;
                i = muaVar.e;
                if (i != 0) {
                    gwh.b(obj);
                    oq7 oq7Var2 = this.a;
                    boolean e = oq7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        muaVar.a = oq7Var2;
                        muaVar.b = e;
                        muaVar.e = 1;
                        Object invoke = kx4Var.invoke(valueOf, muaVar);
                        Object obj2 = qz2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        oq7Var = oq7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        oq7Var = oq7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            oq7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = muaVar.b;
                    oq7Var = muaVar.a;
                    try {
                        gwh.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    oq7Var.f(null);
                }
                return obj;
            }
        }
        muaVar = new mua(this, uy2Var);
        Object obj3 = muaVar.c;
        i = muaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}

// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qs8 extends zpb implements gw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ gw4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs8(gw4 gw4Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = gw4Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        gw4 gw4Var = this.d;
        switch (b) {
            case 0:
                qs8 qs8Var = new qs8(gw4Var, qz2Var, (byte) 0);
                qs8Var.c = obj;
                return qs8Var;
            default:
                qs8 qs8Var2 = new qs8(gw4Var, qz2Var, (byte) 1);
                qs8Var2.c = obj;
                return qs8Var2;
        }
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        dq7 dq7Var = (dq7) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((qs8) create(dq7Var, qz2Var)).invokeSuspend(mjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gw4 gw4Var = this.d;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    a9f.b(obj);
                    dq7 dq7Var = (dq7) this.c;
                    this.b = true;
                    obj = gw4Var.invoke(dq7Var, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a9f.b(obj);
                }
                dq7 dq7Var2 = (dq7) obj;
                dq7Var2.getClass();
                ((AtomicBoolean) dq7Var2.b.a).set(true);
                return dq7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    a9f.b(obj);
                    dq7 dq7Var3 = new dq7(new LinkedHashMap(((dq7) this.c).a()), false);
                    this.c = dq7Var3;
                    this.b = true;
                    return gw4Var.invoke(dq7Var3, this) == m03Var ? m03Var : dq7Var3;
                }
                if (!z2) {
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dq7 dq7Var4 = (dq7) this.c;
                a9f.b(obj);
                return dq7Var4;
        }
    }
}

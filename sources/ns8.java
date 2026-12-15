// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ns8 extends spb implements ew4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ew4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ns8(ew4 ew4Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = ew4Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        ew4 ew4Var = this.d;
        switch (b) {
            case 0:
                ns8 ns8Var = new ns8(ew4Var, qz2Var, (byte) 0);
                ns8Var.c = obj;
                return ns8Var;
            default:
                ns8 ns8Var2 = new ns8(ew4Var, qz2Var, (byte) 1);
                ns8Var2.c = obj;
                return ns8Var2;
        }
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        aq7 aq7Var = (aq7) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((ns8) create(aq7Var, qz2Var)).invokeSuspend(fjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ew4 ew4Var = this.d;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    q8f.b(obj);
                    aq7 aq7Var = (aq7) this.c;
                    this.b = true;
                    obj = ew4Var.invoke(aq7Var, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q8f.b(obj);
                }
                aq7 aq7Var2 = (aq7) obj;
                aq7Var2.getClass();
                ((AtomicBoolean) aq7Var2.b.a).set(true);
                return aq7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    q8f.b(obj);
                    aq7 aq7Var3 = new aq7(new LinkedHashMap(((aq7) this.c).a()), false);
                    this.c = aq7Var3;
                    this.b = true;
                    return ew4Var.invoke(aq7Var3, this) == m03Var ? m03Var : aq7Var3;
                }
                if (!z2) {
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aq7 aq7Var4 = (aq7) this.c;
                q8f.b(obj);
                return aq7Var4;
        }
    }
}

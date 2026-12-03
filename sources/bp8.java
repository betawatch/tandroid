// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bp8 extends tlb implements zu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ zu4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bp8(zu4 zu4Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = zu4Var;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        zu4 zu4Var = this.d;
        switch (b) {
            case 0:
                bp8 bp8Var = new bp8(zu4Var, wy2Var, (byte) 0);
                bp8Var.c = obj;
                return bp8Var;
            default:
                bp8 bp8Var2 = new bp8(zu4Var, wy2Var, (byte) 1);
                bp8Var2.c = obj;
                return bp8Var2;
        }
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        sn7 sn7Var = (sn7) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((bp8) create(sn7Var, wy2Var)).invokeSuspend(ffcVar);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        zu4 zu4Var = this.d;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    j4f.b(obj);
                    sn7 sn7Var = (sn7) this.c;
                    this.b = true;
                    obj = zu4Var.invoke(sn7Var, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                sn7 sn7Var2 = (sn7) obj;
                sn7Var2.getClass();
                ((AtomicBoolean) sn7Var2.b.b).set(true);
                return sn7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    j4f.b(obj);
                    sn7 sn7Var3 = new sn7(new LinkedHashMap(((sn7) this.c).a()), false);
                    this.c = sn7Var3;
                    this.b = true;
                    return zu4Var.invoke(sn7Var3, this) == sz2Var ? sz2Var : sn7Var3;
                }
                if (!z2) {
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sn7 sn7Var4 = (sn7) this.c;
                j4f.b(obj);
                return sn7Var4;
        }
    }
}

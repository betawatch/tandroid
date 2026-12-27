// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class u09 extends b0c implements k15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ k15 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u09(k15 k15Var, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.d = k15Var;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        k15 k15Var = this.d;
        switch (b) {
            case 0:
                u09 u09Var = new u09(k15Var, p13Var, (byte) 0);
                u09Var.c = obj;
                return u09Var;
            default:
                u09 u09Var2 = new u09(k15Var, p13Var, (byte) 1);
                u09Var2.c = obj;
                return u09Var2;
        }
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        mx7 mx7Var = (mx7) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
        }
        return ((u09) create(mx7Var, p13Var)).invokeSuspend(rdeVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        k15 k15Var = this.d;
        l23 l23Var = l23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    q5h.b(obj);
                    mx7 mx7Var = (mx7) this.c;
                    this.b = true;
                    obj = k15Var.invoke(mx7Var, this);
                    if (obj == l23Var) {
                        return l23Var;
                    }
                } else {
                    if (!z) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q5h.b(obj);
                }
                mx7 mx7Var2 = (mx7) obj;
                mx7Var2.getClass();
                ((AtomicBoolean) mx7Var2.b.a).set(true);
                return mx7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    q5h.b(obj);
                    mx7 mx7Var3 = new mx7(new LinkedHashMap(((mx7) this.c).a()), false);
                    this.c = mx7Var3;
                    this.b = true;
                    return k15Var.invoke(mx7Var3, this) == l23Var ? l23Var : mx7Var3;
                }
                if (!z2) {
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mx7 mx7Var4 = (mx7) this.c;
                q5h.b(obj);
                return mx7Var4;
        }
    }
}

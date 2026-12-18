// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kz8 extends gyb implements l05 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ l05 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kz8(l05 l05Var, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.d = l05Var;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        l05 l05Var = this.d;
        switch (b) {
            case 0:
                kz8 kz8Var = new kz8(l05Var, v03Var, (byte) 0);
                kz8Var.c = obj;
                return kz8Var;
            default:
                kz8 kz8Var2 = new kz8(l05Var, v03Var, (byte) 1);
                kz8Var2.c = obj;
                return kz8Var2;
        }
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        fw7 fw7Var = (fw7) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
        }
        return ((kz8) create(fw7Var, v03Var)).invokeSuspend(fscVar);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        l05 l05Var = this.d;
        r13 r13Var = r13.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    wjf.b(obj);
                    fw7 fw7Var = (fw7) this.c;
                    this.b = true;
                    obj = l05Var.invoke(fw7Var, this);
                    if (obj == r13Var) {
                        return r13Var;
                    }
                } else {
                    if (!z) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wjf.b(obj);
                }
                fw7 fw7Var2 = (fw7) obj;
                fw7Var2.getClass();
                ((AtomicBoolean) fw7Var2.b.a).set(true);
                return fw7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    wjf.b(obj);
                    fw7 fw7Var3 = new fw7(new LinkedHashMap(((fw7) this.c).a()), false);
                    this.c = fw7Var3;
                    this.b = true;
                    return l05Var.invoke(fw7Var3, this) == r13Var ? r13Var : fw7Var3;
                }
                if (!z2) {
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fw7 fw7Var4 = (fw7) this.c;
                wjf.b(obj);
                return fw7Var4;
        }
    }
}

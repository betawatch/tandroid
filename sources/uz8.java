// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uz8 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ j15 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uz8(j15 j15Var, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.d = j15Var;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        j15 j15Var = this.d;
        switch (b) {
            case 0:
                uz8 uz8Var = new uz8(j15Var, o13Var, (byte) 0);
                uz8Var.c = obj;
                return uz8Var;
            default:
                uz8 uz8Var2 = new uz8(j15Var, o13Var, (byte) 1);
                uz8Var2.c = obj;
                return uz8Var2;
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        yw7 yw7Var = (yw7) obj;
        o13 o13Var = (o13) obj2;
        switch (b) {
        }
        return ((uz8) create(yw7Var, o13Var)).invokeSuspend(fceVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        j15 j15Var = this.d;
        k23 k23Var = k23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    c4h.b(obj);
                    yw7 yw7Var = (yw7) this.c;
                    this.b = true;
                    obj = j15Var.invoke(yw7Var, this);
                    if (obj == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (!z) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c4h.b(obj);
                }
                yw7 yw7Var2 = (yw7) obj;
                yw7Var2.getClass();
                ((AtomicBoolean) yw7Var2.b.a).set(true);
                return yw7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    c4h.b(obj);
                    yw7 yw7Var3 = new yw7(new LinkedHashMap(((yw7) this.c).a()), false);
                    this.c = yw7Var3;
                    this.b = true;
                    return j15Var.invoke(yw7Var3, this) == k23Var ? k23Var : yw7Var3;
                }
                if (!z2) {
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yw7 yw7Var4 = (yw7) this.c;
                c4h.b(obj);
                return yw7Var4;
        }
    }
}

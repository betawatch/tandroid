// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ep8 extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ vu4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ep8(vu4 vu4Var, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.d = vu4Var;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        vu4 vu4Var = this.d;
        switch (b) {
            case 0:
                ep8 ep8Var = new ep8(vu4Var, hx2Var, (byte) 0);
                ep8Var.c = obj;
                return ep8Var;
            default:
                ep8 ep8Var2 = new ep8(vu4Var, hx2Var, (byte) 1);
                ep8Var2.c = obj;
                return ep8Var2;
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        in7 in7Var = (in7) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
        }
        return ((ep8) create(in7Var, hx2Var)).invokeSuspend(fgfVar);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        vu4 vu4Var = this.d;
        dy2 dy2Var = dy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    x7i.b(obj);
                    in7 in7Var = (in7) this.c;
                    this.b = true;
                    obj = vu4Var.invoke(in7Var, this);
                    if (obj == dy2Var) {
                        return dy2Var;
                    }
                } else {
                    if (!z) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x7i.b(obj);
                }
                in7 in7Var2 = (in7) obj;
                in7Var2.getClass();
                ((AtomicBoolean) in7Var2.b.a).set(true);
                return in7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    x7i.b(obj);
                    in7 in7Var3 = new in7(new LinkedHashMap(((in7) this.c).a()), false);
                    this.c = in7Var3;
                    this.b = true;
                    return vu4Var.invoke(in7Var3, this) == dy2Var ? dy2Var : in7Var3;
                }
                if (!z2) {
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                in7 in7Var4 = (in7) this.c;
                x7i.b(obj);
                return in7Var4;
        }
    }
}

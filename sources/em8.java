// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class em8 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ bt4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ em8(bt4 bt4Var, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.d = bt4Var;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        bt4 bt4Var = this.d;
        switch (b) {
            case 0:
                em8 em8Var = new em8(bt4Var, iw2Var, (byte) 0);
                em8Var.c = obj;
                return em8Var;
            default:
                em8 em8Var2 = new em8(bt4Var, iw2Var, (byte) 1);
                em8Var2.c = obj;
                return em8Var2;
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        tk7 tk7Var = (tk7) obj;
        iw2 iw2Var = (iw2) obj2;
        switch (b) {
        }
        return ((em8) create(tk7Var, iw2Var)).invokeSuspend(egfVar);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        bt4 bt4Var = this.d;
        dx2 dx2Var = dx2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    d8i.b(obj);
                    tk7 tk7Var = (tk7) this.c;
                    this.b = true;
                    obj = bt4Var.invoke(tk7Var, this);
                    if (obj == dx2Var) {
                        return dx2Var;
                    }
                } else {
                    if (!z) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d8i.b(obj);
                }
                tk7 tk7Var2 = (tk7) obj;
                tk7Var2.getClass();
                ((AtomicBoolean) tk7Var2.b.b).set(true);
                return tk7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    d8i.b(obj);
                    tk7 tk7Var3 = new tk7(new LinkedHashMap(((tk7) this.c).a()), false);
                    this.c = tk7Var3;
                    this.b = true;
                    return bt4Var.invoke(tk7Var3, this) == dx2Var ? dx2Var : tk7Var3;
                }
                if (!z2) {
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tk7 tk7Var4 = (tk7) this.c;
                d8i.b(obj);
                return tk7Var4;
        }
    }
}

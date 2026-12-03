// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class cp8 extends ulb implements bv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ bv4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cp8(bv4 bv4Var, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.d = bv4Var;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        bv4 bv4Var = this.d;
        switch (b) {
            case 0:
                cp8 cp8Var = new cp8(bv4Var, xy2Var, (byte) 0);
                cp8Var.c = obj;
                return cp8Var;
            default:
                cp8 cp8Var2 = new cp8(bv4Var, xy2Var, (byte) 1);
                cp8Var2.c = obj;
                return cp8Var2;
        }
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        tn7 tn7Var = (tn7) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
        }
        return ((cp8) create(tn7Var, xy2Var)).invokeSuspend(gfcVar);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        bv4 bv4Var = this.d;
        tz2 tz2Var = tz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    j4f.b(obj);
                    tn7 tn7Var = (tn7) this.c;
                    this.b = true;
                    obj = bv4Var.invoke(tn7Var, this);
                    if (obj == tz2Var) {
                        return tz2Var;
                    }
                } else {
                    if (!z) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                tn7 tn7Var2 = (tn7) obj;
                tn7Var2.getClass();
                ((AtomicBoolean) tn7Var2.b.b).set(true);
                return tn7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    j4f.b(obj);
                    tn7 tn7Var3 = new tn7(new LinkedHashMap(((tn7) this.c).a()), false);
                    this.c = tn7Var3;
                    this.b = true;
                    return bv4Var.invoke(tn7Var3, this) == tz2Var ? tz2Var : tn7Var3;
                }
                if (!z2) {
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn7 tn7Var4 = (tn7) this.c;
                j4f.b(obj);
                return tn7Var4;
        }
    }
}

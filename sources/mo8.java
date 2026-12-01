// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mo8 extends alb implements hu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ hu4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo8(hu4 hu4Var, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.d = hu4Var;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        hu4 hu4Var = this.d;
        switch (b) {
            case 0:
                mo8 mo8Var = new mo8(hu4Var, dy2Var, (byte) 0);
                mo8Var.c = obj;
                return mo8Var;
            default:
                mo8 mo8Var2 = new mo8(hu4Var, dy2Var, (byte) 1);
                mo8Var2.c = obj;
                return mo8Var2;
        }
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        dn7 dn7Var = (dn7) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
        }
        return ((mo8) create(dn7Var, dy2Var)).invokeSuspend(jecVar);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        hu4 hu4Var = this.d;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    l3f.b(obj);
                    dn7 dn7Var = (dn7) this.c;
                    this.b = true;
                    obj = hu4Var.invoke(dn7Var, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (!z) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l3f.b(obj);
                }
                dn7 dn7Var2 = (dn7) obj;
                dn7Var2.getClass();
                ((AtomicBoolean) dn7Var2.b.b).set(true);
                return dn7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    l3f.b(obj);
                    dn7 dn7Var3 = new dn7(new LinkedHashMap(((dn7) this.c).a()), false);
                    this.c = dn7Var3;
                    this.b = true;
                    return hu4Var.invoke(dn7Var3, this) == zy2Var ? zy2Var : dn7Var3;
                }
                if (!z2) {
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dn7 dn7Var4 = (dn7) this.c;
                l3f.b(obj);
                return dn7Var4;
        }
    }
}

// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bu8 extends lqb implements lx4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ lx4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bu8(lx4 lx4Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = lx4Var;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        lx4 lx4Var = this.d;
        switch (b) {
            case 0:
                bu8 bu8Var = new bu8(lx4Var, wy2Var, (byte) 0);
                bu8Var.c = obj;
                return bu8Var;
            default:
                bu8 bu8Var2 = new bu8(lx4Var, wy2Var, (byte) 1);
                bu8Var2.c = obj;
                return bu8Var2;
        }
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        nr7 nr7Var = (nr7) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((bu8) create(nr7Var, wy2Var)).invokeSuspend(a8fVar);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        lx4 lx4Var = this.d;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    wzh.b(obj);
                    nr7 nr7Var = (nr7) this.c;
                    this.b = true;
                    obj = lx4Var.invoke(nr7Var, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wzh.b(obj);
                }
                nr7 nr7Var2 = (nr7) obj;
                nr7Var2.getClass();
                ((AtomicBoolean) nr7Var2.b.a).set(true);
                return nr7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    wzh.b(obj);
                    nr7 nr7Var3 = new nr7(new LinkedHashMap(((nr7) this.c).a()), false);
                    this.c = nr7Var3;
                    this.b = true;
                    return lx4Var.invoke(nr7Var3, this) == sz2Var ? sz2Var : nr7Var3;
                }
                if (!z2) {
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                nr7 nr7Var4 = (nr7) this.c;
                wzh.b(obj);
                return nr7Var4;
        }
    }
}

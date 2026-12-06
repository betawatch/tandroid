// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sq8 extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ov4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sq8(ov4 ov4Var, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.d = ov4Var;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        ov4 ov4Var = this.d;
        switch (b) {
            case 0:
                sq8 sq8Var = new sq8(ov4Var, bz2Var, (byte) 0);
                sq8Var.c = obj;
                return sq8Var;
            default:
                sq8 sq8Var2 = new sq8(ov4Var, bz2Var, (byte) 1);
                sq8Var2.c = obj;
                return sq8Var2;
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        ko7 ko7Var = (ko7) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
        }
        return ((sq8) create(ko7Var, bz2Var)).invokeSuspend(chcVar);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ov4 ov4Var = this.d;
        xz2 xz2Var = xz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    i6f.b(obj);
                    ko7 ko7Var = (ko7) this.c;
                    this.b = true;
                    obj = ov4Var.invoke(ko7Var, this);
                    if (obj == xz2Var) {
                        return xz2Var;
                    }
                } else {
                    if (!z) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6f.b(obj);
                }
                ko7 ko7Var2 = (ko7) obj;
                ko7Var2.getClass();
                ((AtomicBoolean) ko7Var2.b.a).set(true);
                return ko7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    i6f.b(obj);
                    ko7 ko7Var3 = new ko7(new LinkedHashMap(((ko7) this.c).a()), false);
                    this.c = ko7Var3;
                    this.b = true;
                    return ov4Var.invoke(ko7Var3, this) == xz2Var ? xz2Var : ko7Var3;
                }
                if (!z2) {
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ko7 ko7Var4 = (ko7) this.c;
                i6f.b(obj);
                return ko7Var4;
        }
    }
}

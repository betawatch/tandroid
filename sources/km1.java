// default package

import j$.util.function.Predicate$-CC;
import java.util.function.Predicate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class km1 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ km1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        byte b = this.a;
        return Predicate$-CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        byte b = this.a;
        return Predicate$-CC.$default$negate(this);
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        byte b = this.a;
        return Predicate$-CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean z;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return ((ku1) obj2).y8((wcc) obj);
            case 1:
                TLObject tLObject = (TLObject) obj2;
                n57 n57Var = (n57) obj;
                if (tLObject instanceof w8d) {
                    if (n57Var.k.from_id.user_id != ((w8d) tLObject).id) {
                        return false;
                    }
                } else if (!(tLObject instanceof jlb) || n57Var.k.from_id.user_id != ((jlb) tLObject).id) {
                    return false;
                }
                return true;
            case 2:
                r2c r2cVar = (r2c) obj2;
                ylc ylcVar = ((n57) obj).k.from_id;
                if (r2cVar == null) {
                    if (ylcVar != null) {
                        return false;
                    }
                } else {
                    if (ylcVar == null) {
                        return false;
                    }
                    if ((r2cVar instanceof x2c) && (ylcVar instanceof smc)) {
                        if (r2cVar.chat_id != ylcVar.chat_id) {
                            return false;
                        }
                    } else if ((r2cVar instanceof t2c) && (ylcVar instanceof qmc)) {
                        if (r2cVar.channel_id != ylcVar.channel_id) {
                            return false;
                        }
                    } else if (!(r2cVar instanceof b3c) || !(ylcVar instanceof umc) || r2cVar.user_id != ylcVar.user_id) {
                        return false;
                    }
                }
                return true;
            default:
                h05 h05Var = (h05) obj2;
                cwc cwcVar = (cwc) obj;
                if (cwcVar instanceof kxc) {
                    z = h05Var.U1.disallow_unique_stargifts;
                } else {
                    boolean z2 = cwcVar.limited;
                    csb csbVar = h05Var.U1;
                    if (z2) {
                        return !csbVar.disallow_limited_stargifts || (cwcVar.can_upgrade && !csbVar.disallow_unique_stargifts);
                    }
                    z = csbVar.disallow_unlimited_stargifts;
                }
                return !z;
        }
    }
}

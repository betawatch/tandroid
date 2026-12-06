// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class c93 extends pnb implements ov4 {
    public Iterator a;
    public xqa b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c93(List list, ArrayList arrayList, bz2 bz2Var) {
        super(2, bz2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        c93 c93Var = new c93(this.f, this.h, bz2Var);
        c93Var.e = obj;
        return c93Var;
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        return ((c93) create(obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        xqa xqaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        xz2 xz2Var = xz2.a;
        if (b == 0) {
            i6f.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            xqa xqaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            i6f.b(obj);
            xqaVar = xqaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new b93(xqaVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = xqaVar.b.a(new bra((SharedPreferences) xqaVar.e.getValue(), xqaVar.f), obj2, this);
                if (obj != xz2Var) {
                    it = it2;
                }
                return xz2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                fpb.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            i6f.b(obj);
        }
        if (!it.hasNext()) {
            xqa xqaVar3 = (xqa) it.next();
            this.e = list;
            this.a = it;
            this.b = xqaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = xqaVar3.a(obj, this);
            if (a != xz2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                xqaVar = xqaVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return xz2Var;
        }
    }
}

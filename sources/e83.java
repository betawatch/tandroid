// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class e83 extends alb implements hu4 {
    public Iterator a;
    public noa b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e83(List list, ArrayList arrayList, dy2 dy2Var) {
        super(2, dy2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        e83 e83Var = new e83(this.f, this.h, dy2Var);
        e83Var.e = obj;
        return e83Var;
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        return ((e83) create(obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        noa noaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        zy2 zy2Var = zy2.a;
        if (b == 0) {
            l3f.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            noa noaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            l3f.b(obj);
            noaVar = noaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new d83(noaVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = noaVar.b.a(new roa((SharedPreferences) noaVar.e.getValue(), noaVar.f), obj2, this);
                if (obj != zy2Var) {
                    it = it2;
                }
                return zy2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                qmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            l3f.b(obj);
        }
        if (!it.hasNext()) {
            noa noaVar3 = (noa) it.next();
            this.e = list;
            this.a = it;
            this.b = noaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = noaVar3.a(obj, this);
            if (a != zy2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                noaVar = noaVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return zy2Var;
        }
    }
}

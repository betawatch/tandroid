// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ub3 extends uyb implements j15 {
    public Iterator a;
    public b1b b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub3(List list, ArrayList arrayList, o13 o13Var) {
        super(2, o13Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        ub3 ub3Var = new ub3(this.f, this.h, o13Var);
        ub3Var.e = obj;
        return ub3Var;
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        return ((ub3) create(obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        b1b b1bVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        k23 k23Var = k23.a;
        if (b == 0) {
            c4h.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            b1b b1bVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            c4h.b(obj);
            b1bVar = b1bVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new tb3(b1bVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = b1bVar.b.a(new f1b((SharedPreferences) b1bVar.e.getValue(), b1bVar.f), obj2, this);
                if (obj != k23Var) {
                    it = it2;
                }
                return k23Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                ujd.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            c4h.b(obj);
        }
        if (!it.hasNext()) {
            b1b b1bVar3 = (b1b) it.next();
            this.e = list;
            this.a = it;
            this.b = b1bVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = b1bVar3.a(obj, this);
            if (a != k23Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                b1bVar = b1bVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return k23Var;
        }
    }
}

// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class o93 extends lsb implements ow4 {
    public Iterator a;
    public sua b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o93(List list, ArrayList arrayList, nz2 nz2Var) {
        super(2, nz2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        o93 o93Var = new o93(this.f, this.h, nz2Var);
        o93Var.e = obj;
        return o93Var;
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        return ((o93) create(obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        sua suaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        j03 j03Var = j03.a;
        if (b == 0) {
            icf.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            sua suaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            icf.b(obj);
            suaVar = suaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new n93(suaVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = suaVar.b.a(new wua((SharedPreferences) suaVar.e.getValue(), suaVar.f), obj2, this);
                if (obj != j03Var) {
                    it = it2;
                }
                return j03Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                cub.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            icf.b(obj);
        }
        if (!it.hasNext()) {
            sua suaVar3 = (sua) it.next();
            this.e = list;
            this.a = it;
            this.b = suaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = suaVar3.a(obj, this);
            if (a != j03Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                suaVar = suaVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return j03Var;
        }
    }
}

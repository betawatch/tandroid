// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bc3 extends bzb implements o15 {
    public Iterator a;
    public i1b b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc3(List list, ArrayList arrayList, v13 v13Var) {
        super(2, v13Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        bc3 bc3Var = new bc3(this.f, this.h, v13Var);
        bc3Var.e = obj;
        return bc3Var;
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        return ((bc3) create(obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        i1b i1bVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        r23 r23Var = r23.a;
        if (b == 0) {
            blf.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            i1b i1bVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            blf.b(obj);
            i1bVar = i1bVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new ac3(i1bVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = i1bVar.b.a(new m1b((SharedPreferences) i1bVar.e.getValue(), i1bVar.f), obj2, this);
                if (obj != r23Var) {
                    it = it2;
                }
                return r23Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                qac.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            blf.b(obj);
        }
        if (!it.hasNext()) {
            i1b i1bVar3 = (i1b) it.next();
            this.e = list;
            this.a = it;
            this.b = i1bVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = i1bVar3.a(obj, this);
            if (a != r23Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                i1bVar = i1bVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return r23Var;
        }
    }
}

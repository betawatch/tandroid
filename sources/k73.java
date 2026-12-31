// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class k73 extends ajb implements vu4 {
    public Iterator a;
    public bma b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k73(List list, ArrayList arrayList, hx2 hx2Var) {
        super(2, hx2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        k73 k73Var = new k73(this.f, this.h, hx2Var);
        k73Var.e = obj;
        return k73Var;
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        return ((k73) create(obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        bma bmaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        hx2 hx2Var = null;
        dy2 dy2Var = dy2.a;
        if (b == 0) {
            x7i.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            bma bmaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            x7i.b(obj);
            bmaVar = bmaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new j73(bmaVar, hx2Var, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = bmaVar.b.a(new fma((SharedPreferences) bmaVar.e.getValue(), bmaVar.f), obj2, this);
                if (obj != dy2Var) {
                    it = it2;
                }
                return dy2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                une.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            x7i.b(obj);
        }
        if (!it.hasNext()) {
            bma bmaVar3 = (bma) it.next();
            this.e = list;
            this.a = it;
            this.b = bmaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = bmaVar3.a(obj, this);
            if (a != dy2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                bmaVar = bmaVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return dy2Var;
        }
    }
}

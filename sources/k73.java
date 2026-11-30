// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class k73 extends vjb implements kt4 {
    public Iterator a;
    public hna b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k73(List list, ArrayList arrayList, kx2 kx2Var) {
        super(2, kx2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        k73 k73Var = new k73(this.f, this.h, kx2Var);
        k73Var.e = obj;
        return k73Var;
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((k73) create(obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        hna hnaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        gy2 gy2Var = gy2.a;
        if (b == 0) {
            e2f.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            hna hnaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            e2f.b(obj);
            hnaVar = hnaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new j73(hnaVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = hnaVar.b.a(new lna((SharedPreferences) hnaVar.e.getValue(), hnaVar.f), obj2, this);
                if (obj != gy2Var) {
                    it = it2;
                }
                return gy2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                llb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            e2f.b(obj);
        }
        if (!it.hasNext()) {
            hna hnaVar3 = (hna) it.next();
            this.e = list;
            this.a = it;
            this.b = hnaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = hnaVar3.a(obj, this);
            if (a != gy2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                hnaVar = hnaVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return gy2Var;
        }
    }
}

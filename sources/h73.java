// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class h73 extends oib implements ft4 {
    public Iterator a;
    public ama b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h73(List list, ArrayList arrayList, ix2 ix2Var) {
        super(2, ix2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        h73 h73Var = new h73(this.f, this.h, ix2Var);
        h73Var.e = obj;
        return h73Var;
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        return ((h73) create(obj, (ix2) obj2)).invokeSuspend(xbc.a);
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
        ama amaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        ey2 ey2Var = ey2.a;
        if (b == 0) {
            k0f.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            ama amaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            k0f.b(obj);
            amaVar = amaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new g73(amaVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = amaVar.b.a(new ema((SharedPreferences) amaVar.e.getValue(), amaVar.f), obj2, this);
                if (obj != ey2Var) {
                    it = it2;
                }
                return ey2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                wtb.i("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            k0f.b(obj);
        }
        if (!it.hasNext()) {
            ama amaVar3 = (ama) it.next();
            this.e = list;
            this.a = it;
            this.b = amaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = amaVar3.a(obj, this);
            if (a != ey2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                amaVar = amaVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return ey2Var;
        }
    }
}

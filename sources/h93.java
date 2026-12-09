// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class h93 extends lob implements tv4 {
    public Iterator a;
    public tra b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h93(List list, ArrayList arrayList, gz2 gz2Var) {
        super(2, gz2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        h93 h93Var = new h93(this.f, this.h, gz2Var);
        h93Var.e = obj;
        return h93Var;
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        return ((h93) create(obj, (gz2) obj2)).invokeSuspend(whc.a);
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
        tra traVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        c03 c03Var = c03.a;
        if (b == 0) {
            f7f.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            tra traVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            f7f.b(obj);
            traVar = traVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new g93(traVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = traVar.b.a(new xra((SharedPreferences) traVar.e.getValue(), traVar.f), obj2, this);
                if (obj != c03Var) {
                    it = it2;
                }
                return c03Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                bqb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            f7f.b(obj);
        }
        if (!it.hasNext()) {
            tra traVar3 = (tra) it.next();
            this.e = list;
            this.a = it;
            this.b = traVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = traVar3.a(obj, this);
            if (a != c03Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                traVar = traVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return c03Var;
        }
    }
}

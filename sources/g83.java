// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class g83 extends yib implements kt4 {
    public Iterator a;
    public ima b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g83(List list, ArrayList arrayList, fy2 fy2Var) {
        super(2, fy2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        g83 g83Var = new g83(this.f, this.h, fy2Var);
        g83Var.e = obj;
        return g83Var;
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((g83) create(obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        ima imaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        bz2 bz2Var = bz2.a;
        if (b == 0) {
            w0f.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            ima imaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            w0f.b(obj);
            imaVar = imaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new f83(imaVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = imaVar.b.a(new nma((SharedPreferences) imaVar.e.getValue(), imaVar.f), obj2, this);
                if (obj != bz2Var) {
                    it = it2;
                }
                return bz2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                okb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            w0f.b(obj);
        }
        if (!it.hasNext()) {
            ima imaVar3 = (ima) it.next();
            this.e = list;
            this.a = it;
            this.b = imaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = imaVar3.a(obj, this);
            if (a != bz2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                imaVar = imaVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return bz2Var;
        }
    }
}

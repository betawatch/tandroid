// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dc3 extends i0c implements q15 {
    public Iterator a;
    public i2b b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc3(List list, ArrayList arrayList, x13 x13Var) {
        super(2, x13Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        dc3 dc3Var = new dc3(this.f, this.h, x13Var);
        dc3Var.e = obj;
        return dc3Var;
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        return ((dc3) create(obj, (x13) obj2)).invokeSuspend(nuc.a);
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
        i2b i2bVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        t23 t23Var = t23.a;
        if (b == 0) {
            jmf.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            i2b i2bVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            jmf.b(obj);
            i2bVar = i2bVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new cc3(i2bVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = i2bVar.b.a(new m2b((SharedPreferences) i2bVar.e.getValue(), i2bVar.f), obj2, this);
                if (obj != t23Var) {
                    it = it2;
                }
                return t23Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                w5c.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            jmf.b(obj);
        }
        if (!it.hasNext()) {
            i2b i2bVar3 = (i2b) it.next();
            this.e = list;
            this.a = it;
            this.b = i2bVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = i2bVar3.a(obj, this);
            if (a != t23Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                i2bVar = i2bVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return t23Var;
        }
    }
}

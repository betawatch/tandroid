// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class t93 extends fqb implements jw4 {
    public Iterator a;
    public bta b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t93(List list, ArrayList arrayList, qz2 qz2Var) {
        super(2, qz2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        t93 t93Var = new t93(this.f, this.h, qz2Var);
        t93Var.e = obj;
        return t93Var;
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        return ((t93) create(obj, (qz2) obj2)).invokeSuspend(qjc.a);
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
        bta btaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        m03 m03Var = m03.a;
        if (b == 0) {
            e9f.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            bta btaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            e9f.b(obj);
            btaVar = btaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new s93(btaVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = btaVar.b.a(new fta((SharedPreferences) btaVar.e.getValue(), btaVar.f), obj2, this);
                if (obj != m03Var) {
                    it = it2;
                }
                return m03Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                vrb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            e9f.b(obj);
        }
        if (!it.hasNext()) {
            bta btaVar3 = (bta) it.next();
            this.e = list;
            this.a = it;
            this.b = btaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = btaVar3.a(obj, this);
            if (a != m03Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                btaVar = btaVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return m03Var;
        }
    }
}

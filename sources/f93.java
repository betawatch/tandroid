// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class f93 extends hob implements rv4 {
    public Iterator a;
    public mra b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f93(List list, ArrayList arrayList, dz2 dz2Var) {
        super(2, dz2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        f93 f93Var = new f93(this.f, this.h, dz2Var);
        f93Var.e = obj;
        return f93Var;
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        return ((f93) create(obj, (dz2) obj2)).invokeSuspend(mhc.a);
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
        mra mraVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        zz2 zz2Var = zz2.a;
        if (b == 0) {
            w6f.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            mra mraVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            w6f.b(obj);
            mraVar = mraVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new e93(mraVar, null, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = mraVar.b.a(new qra((SharedPreferences) mraVar.e.getValue(), mraVar.f), obj2, this);
                if (obj != zz2Var) {
                    it = it2;
                }
                return zz2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                xpb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            w6f.b(obj);
        }
        if (!it.hasNext()) {
            mra mraVar3 = (mra) it.next();
            this.e = list;
            this.a = it;
            this.b = mraVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = mraVar3.a(obj, this);
            if (a != zz2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                mraVar = mraVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return zz2Var;
        }
    }
}

// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g63 extends sdb implements bt4 {
    public Iterator a;
    public gha b;
    public Object c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g63(List list, ArrayList arrayList, iw2 iw2Var) {
        super(2, iw2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        g63 g63Var = new g63(this.f, this.h, iw2Var);
        g63Var.e = obj;
        return g63Var;
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        return ((g63) create(obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        gha ghaVar;
        Iterator it2;
        Object obj2;
        byte b = this.d;
        iw2 iw2Var = null;
        dx2 dx2Var = dx2.a;
        if (b == 0) {
            d8i.b(obj);
            obj = this.e;
            it = this.f.iterator();
            list = this.h;
        } else if (b == 1) {
            obj2 = this.c;
            gha ghaVar2 = this.b;
            it2 = this.a;
            List list2 = (List) this.e;
            d8i.b(obj);
            ghaVar = ghaVar2;
            list = list2;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new f63(ghaVar, iw2Var, (byte) 0));
                this.e = list;
                this.a = it2;
                this.b = null;
                this.c = null;
                this.d = (byte) 2;
                obj = ghaVar.b.a(new kha((SharedPreferences) ghaVar.e.getValue(), ghaVar.f), obj2, this);
                if (obj != dx2Var) {
                    it = it2;
                }
                return dx2Var;
            }
            obj = obj2;
            it = it2;
        } else {
            if (b != 2) {
                fce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.a;
            list = (List) this.e;
            d8i.b(obj);
        }
        if (!it.hasNext()) {
            gha ghaVar3 = (gha) it.next();
            this.e = list;
            this.a = it;
            this.b = ghaVar3;
            this.c = obj;
            this.d = (byte) 1;
            Object a = ghaVar3.a(obj, this);
            if (a != dx2Var) {
                Iterator it3 = it;
                obj2 = obj;
                obj = a;
                ghaVar = ghaVar3;
                it2 = it3;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return dx2Var;
        }
    }
}

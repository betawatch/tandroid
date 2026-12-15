// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dta extends spb implements ew4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ fta c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dta(fta ftaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = ftaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                dta dtaVar = new dta(ftaVar, qz2Var, (byte) 0);
                dtaVar.b = obj;
                return dtaVar;
            default:
                dta dtaVar2 = new dta(ftaVar, qz2Var, (byte) 1);
                dtaVar2.b = obj;
                return dtaVar2;
        }
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        qia qiaVar = (qia) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((dta) create(qiaVar, qz2Var)).invokeSuspend(fjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                q8f.b(obj);
                qia qiaVar = (qia) this.b;
                ftaVar.d.getClass();
                return qia.a(qiaVar, null, s1c.a(), null, 5);
            default:
                q8f.b(obj);
                qia qiaVar2 = (qia) this.b;
                cx8 cx8Var = ftaVar.f;
                boolean d = ftaVar.d(qiaVar2);
                Map map = qiaVar2.c;
                if (map != null) {
                    cx8Var.getClass();
                    z = false;
                    if (!cx8Var.f) {
                        ArrayList d2 = t4.d(cx8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            dx8 dx8Var = (dx8) obj2;
                            ax8 ax8Var = (ax8) map.get(dx8Var.a);
                            c68 c68Var = ax8Var != null ? new c68(dx8Var, ax8Var) : null;
                            if (c68Var != null) {
                                arrayList.add(c68Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                c68 c68Var2 = (c68) obj3;
                                dx8 dx8Var2 = (dx8) c68Var2.a;
                                ax8 ax8Var2 = (ax8) c68Var2.b;
                                boolean a = by5.a(cx8Var.a(), dx8Var2.a);
                                int i3 = dx8Var2.b;
                                if (a) {
                                    if (i3 == ax8Var2.a && by5.a((String) cx8Var.d.getValue(), ax8Var2.b)) {
                                    }
                                } else if (i3 != ax8Var2.a) {
                                }
                            }
                        }
                        z = true;
                    }
                    if (z) {
                        Log.d("FirebaseSessions", "Cold app start detected");
                    }
                } else {
                    Log.d("FirebaseSessions", "No process data map");
                    z = true;
                }
                boolean c = ftaVar.c(qiaVar2);
                if (z) {
                    map = cx8Var.b(w54.a);
                } else if (c) {
                    map = cx8Var.b(map);
                }
                uia uiaVar = z ? null : qiaVar2.a;
                if (!d && !z) {
                    return c ? qia.a(qiaVar2, null, null, cx8Var.b(map), 3) : qiaVar2;
                }
                uia a2 = ftaVar.b.a(uiaVar);
                aja ajaVar = ftaVar.c;
                i5e.b(lpe.a(ajaVar.e), new yia(ajaVar, a2, null));
                cx8Var.f = true;
                return new qia(a2, null, map);
        }
    }
}

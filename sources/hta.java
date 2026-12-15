// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hta extends dqb implements hw4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ jta c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hta(jta jtaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = jtaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        jta jtaVar = this.c;
        switch (b) {
            case 0:
                hta htaVar = new hta(jtaVar, qz2Var, (byte) 0);
                htaVar.b = obj;
                return htaVar;
            default:
                hta htaVar2 = new hta(jtaVar, qz2Var, (byte) 1);
                htaVar2.b = obj;
                return htaVar2;
        }
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        uia uiaVar = (uia) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((hta) create(uiaVar, qz2Var)).invokeSuspend(ojcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        jta jtaVar = this.c;
        switch (b) {
            case 0:
                c9f.b(obj);
                uia uiaVar = (uia) this.b;
                jtaVar.d.getClass();
                return uia.a(uiaVar, null, b2c.a(), null, 5);
            default:
                c9f.b(obj);
                uia uiaVar2 = (uia) this.b;
                gx8 gx8Var = jtaVar.f;
                boolean d = jtaVar.d(uiaVar2);
                Map map = uiaVar2.c;
                if (map != null) {
                    gx8Var.getClass();
                    z = false;
                    if (!gx8Var.f) {
                        ArrayList d2 = t4.d(gx8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            hx8 hx8Var = (hx8) obj2;
                            ex8 ex8Var = (ex8) map.get(hx8Var.a);
                            g68 g68Var = ex8Var != null ? new g68(hx8Var, ex8Var) : null;
                            if (g68Var != null) {
                                arrayList.add(g68Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                g68 g68Var2 = (g68) obj3;
                                hx8 hx8Var2 = (hx8) g68Var2.a;
                                ex8 ex8Var2 = (ex8) g68Var2.b;
                                boolean a = ey5.a(gx8Var.a(), hx8Var2.a);
                                int i3 = hx8Var2.b;
                                if (a) {
                                    if (i3 == ex8Var2.a && ey5.a((String) gx8Var.d.getValue(), ex8Var2.b)) {
                                    }
                                } else if (i3 != ex8Var2.a) {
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
                boolean c = jtaVar.c(uiaVar2);
                if (z) {
                    map = gx8Var.b(z54.a);
                } else if (c) {
                    map = gx8Var.b(map);
                }
                yia yiaVar = z ? null : uiaVar2.a;
                if (!d && !z) {
                    return c ? uia.a(uiaVar2, null, null, gx8Var.b(map), 3) : uiaVar2;
                }
                yia a2 = jtaVar.b.a(yiaVar);
                eja ejaVar = jtaVar.c;
                u5e.b(xpe.a(ejaVar.e), new cja(ejaVar, a2, null));
                gx8Var.f = true;
                return new uia(a2, null, map);
        }
    }
}

// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jta extends fqb implements jw4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ lta c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jta(lta ltaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = ltaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        lta ltaVar = this.c;
        switch (b) {
            case 0:
                jta jtaVar = new jta(ltaVar, qz2Var, (byte) 0);
                jtaVar.b = obj;
                return jtaVar;
            default:
                jta jtaVar2 = new jta(ltaVar, qz2Var, (byte) 1);
                jtaVar2.b = obj;
                return jtaVar2;
        }
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        wia wiaVar = (wia) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((jta) create(wiaVar, qz2Var)).invokeSuspend(qjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        lta ltaVar = this.c;
        switch (b) {
            case 0:
                e9f.b(obj);
                wia wiaVar = (wia) this.b;
                ltaVar.d.getClass();
                return wia.a(wiaVar, null, d2c.a(), null, 5);
            default:
                e9f.b(obj);
                wia wiaVar2 = (wia) this.b;
                ix8 ix8Var = ltaVar.f;
                boolean d = ltaVar.d(wiaVar2);
                Map map = wiaVar2.c;
                if (map != null) {
                    ix8Var.getClass();
                    z = false;
                    if (!ix8Var.f) {
                        ArrayList d2 = t4.d(ix8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = d2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = d2.get(i);
                            i++;
                            jx8 jx8Var = (jx8) obj2;
                            gx8 gx8Var = (gx8) map.get(jx8Var.a);
                            i68 i68Var = gx8Var != null ? new i68(jx8Var, gx8Var) : null;
                            if (i68Var != null) {
                                arrayList.add(i68Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                i68 i68Var2 = (i68) obj3;
                                jx8 jx8Var2 = (jx8) i68Var2.a;
                                gx8 gx8Var2 = (gx8) i68Var2.b;
                                boolean a = gy5.a(ix8Var.a(), jx8Var2.a);
                                int i3 = jx8Var2.b;
                                if (a) {
                                    if (i3 == gx8Var2.a && gy5.a((String) ix8Var.d.getValue(), gx8Var2.b)) {
                                    }
                                } else if (i3 != gx8Var2.a) {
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
                boolean c = ltaVar.c(wiaVar2);
                if (z) {
                    map = ix8Var.b(z54.a);
                } else if (c) {
                    map = ix8Var.b(map);
                }
                aja ajaVar = z ? null : wiaVar2.a;
                if (!d && !z) {
                    return c ? wia.a(wiaVar2, null, null, ix8Var.b(map), 3) : wiaVar2;
                }
                aja a2 = ltaVar.b.a(ajaVar);
                gja gjaVar = ltaVar.c;
                w5e.b(zpe.a(gjaVar.e), new eja(gjaVar, a2, null));
                ix8Var.f = true;
                return new wia(a2, null, map);
        }
    }
}

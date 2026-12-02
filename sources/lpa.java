// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class lpa extends ulb implements av4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ npa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lpa(npa npaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = npaVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        npa npaVar = this.c;
        switch (b) {
            case 0:
                lpa lpaVar = new lpa(npaVar, wy2Var, (byte) 0);
                lpaVar.b = obj;
                return lpaVar;
            default:
                lpa lpaVar2 = new lpa(npaVar, wy2Var, (byte) 1);
                lpaVar2.b = obj;
                return lpaVar2;
        }
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        bfa bfaVar = (bfa) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((lpa) create(bfaVar, wy2Var)).invokeSuspend(gfcVar);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        npa npaVar = this.c;
        switch (b) {
            case 0:
                k4f.b(obj);
                bfa bfaVar = (bfa) this.b;
                npaVar.d.getClass();
                return bfa.a(bfaVar, null, pxb.a(), null, 5);
            default:
                k4f.b(obj);
                bfa bfaVar2 = (bfa) this.b;
                st8 st8Var = npaVar.f;
                boolean d = npaVar.d(bfaVar2);
                Map map = bfaVar2.c;
                if (map != null) {
                    st8Var.getClass();
                    z = false;
                    if (!st8Var.f) {
                        ArrayList c = t4.c(st8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            ut8 ut8Var = (ut8) obj2;
                            qt8 qt8Var = (qt8) map.get(ut8Var.a);
                            q28 q28Var = qt8Var != null ? new q28(ut8Var, qt8Var) : null;
                            if (q28Var != null) {
                                arrayList.add(q28Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                q28 q28Var2 = (q28) obj3;
                                ut8 ut8Var2 = (ut8) q28Var2.a;
                                qt8 qt8Var2 = (qt8) q28Var2.b;
                                boolean a = pv5.a(st8Var.a(), ut8Var2.a);
                                int i3 = ut8Var2.b;
                                if (a) {
                                    if (i3 == qt8Var2.a && pv5.a((String) st8Var.d.getValue(), qt8Var2.b)) {
                                    }
                                } else if (i3 != qt8Var2.a) {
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
                boolean c2 = npaVar.c(bfaVar2);
                if (z) {
                    map = st8Var.b(b54.a);
                } else if (c2) {
                    map = st8Var.b(map);
                }
                ffa ffaVar = z ? null : bfaVar2.a;
                if (!d && !z) {
                    return c2 ? bfa.a(bfaVar2, null, null, st8Var.b(map), 3) : bfaVar2;
                }
                ffa a2 = npaVar.b.a(ffaVar);
                lfa lfaVar = npaVar.c;
                k1e.b(ile.a(lfaVar.e), new jfa(lfaVar, a2, null));
                st8Var.f = true;
                return new bfa(a2, null, map);
        }
    }
}

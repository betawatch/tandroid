// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ima extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ kma c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ima(kma kmaVar, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = kmaVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        kma kmaVar = this.c;
        switch (b) {
            case 0:
                ima imaVar = new ima(kmaVar, ix2Var, (byte) 0);
                imaVar.b = obj;
                return imaVar;
            default:
                ima imaVar2 = new ima(kmaVar, ix2Var, (byte) 1);
                imaVar2.b = obj;
                return imaVar2;
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        bca bcaVar = (bca) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
        }
        return ((ima) create(bcaVar, ix2Var)).invokeSuspend(xbcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        kma kmaVar = this.c;
        switch (b) {
            case 0:
                k0f.b(obj);
                bca bcaVar = (bca) this.b;
                kmaVar.d.getClass();
                return bca.a(bcaVar, null, iub.a(), null, 5);
            default:
                k0f.b(obj);
                bca bcaVar2 = (bca) this.b;
                qq8 qq8Var = kmaVar.f;
                boolean d = kmaVar.d(bcaVar2);
                Map map = bcaVar2.c;
                if (map != null) {
                    qq8Var.getClass();
                    z = false;
                    if (!qq8Var.f) {
                        ArrayList c = t4.c(qq8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            sq8 sq8Var = (sq8) obj2;
                            oq8 oq8Var = (oq8) map.get(sq8Var.a);
                            oz7 oz7Var = oq8Var != null ? new oz7(sq8Var, oq8Var) : null;
                            if (oz7Var != null) {
                                arrayList.add(oz7Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                oz7 oz7Var2 = (oz7) obj3;
                                sq8 sq8Var2 = (sq8) oz7Var2.a;
                                oq8 oq8Var2 = (oq8) oz7Var2.b;
                                boolean a = us5.a(qq8Var.a(), sq8Var2.a);
                                int i3 = sq8Var2.b;
                                if (a) {
                                    if (i3 == oq8Var2.a && us5.a((String) qq8Var.d.getValue(), oq8Var2.b)) {
                                    }
                                } else if (i3 != oq8Var2.a) {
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
                boolean c2 = kmaVar.c(bcaVar2);
                if (z) {
                    map = qq8Var.b(h34.a);
                } else if (c2) {
                    map = qq8Var.b(map);
                }
                fca fcaVar = z ? null : bcaVar2.a;
                if (!d && !z) {
                    return c2 ? bca.a(bcaVar2, null, null, qq8Var.b(map), 3) : bcaVar2;
                }
                fca a2 = kmaVar.b.a(fcaVar);
                lca lcaVar = kmaVar.c;
                cxd.b(uge.a(lcaVar.e), new jca(lcaVar, a2, null));
                qq8Var.f = true;
                return new bca(a2, null, map);
        }
    }
}

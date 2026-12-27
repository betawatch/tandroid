// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j1b extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ l1b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j1b(l1b l1bVar, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.c = l1bVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        l1b l1bVar = this.c;
        switch (b) {
            case 0:
                j1b j1bVar = new j1b(l1bVar, o13Var, (byte) 0);
                j1bVar.b = obj;
                return j1bVar;
            default:
                j1b j1bVar2 = new j1b(l1bVar, o13Var, (byte) 1);
                j1bVar2.b = obj;
                return j1bVar2;
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        dra draVar = (dra) obj;
        o13 o13Var = (o13) obj2;
        switch (b) {
        }
        return ((j1b) create(draVar, o13Var)).invokeSuspend(fceVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        l1b l1bVar = this.c;
        switch (b) {
            case 0:
                c4h.b(obj);
                dra draVar = (dra) this.b;
                l1bVar.d.getClass();
                return dra.a(draVar, null, eud.a(), null, 5);
            default:
                c4h.b(obj);
                dra draVar2 = (dra) this.b;
                l49 l49Var = l1bVar.f;
                boolean d = l1bVar.d(draVar2);
                Map map = draVar2.c;
                if (map != null) {
                    l49Var.getClass();
                    z = false;
                    if (!l49Var.f) {
                        ArrayList c = t4.c(l49Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            n49 n49Var = (n49) obj2;
                            j49 j49Var = (j49) map.get(n49Var.a);
                            gd8 gd8Var = j49Var != null ? new gd8(n49Var, j49Var) : null;
                            if (gd8Var != null) {
                                arrayList.add(gd8Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                gd8 gd8Var2 = (gd8) obj3;
                                n49 n49Var2 = (n49) gd8Var2.a;
                                j49 j49Var2 = (j49) gd8Var2.b;
                                boolean a = g46.a(l49Var.a(), n49Var2.a);
                                int i3 = n49Var2.b;
                                if (a) {
                                    if (i3 == j49Var2.a && g46.a((String) l49Var.d.getValue(), j49Var2.b)) {
                                    }
                                } else if (i3 != j49Var2.a) {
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
                boolean c2 = l1bVar.c(draVar2);
                if (z) {
                    map = l49Var.b(s94.a);
                } else if (c2) {
                    map = l49Var.b(map);
                }
                hra hraVar = z ? null : draVar2.a;
                if (!d && !z) {
                    return c2 ? dra.a(draVar2, null, null, l49Var.b(map), 3) : draVar2;
                }
                hra a2 = l1bVar.b.a(hraVar);
                nra nraVar = l1bVar.c;
                z0g.b(amg.a(nraVar.e), new lra(nraVar, a2, null));
                l49Var.f = true;
                return new dra(a2, null, map);
        }
    }
}

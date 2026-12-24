// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ava extends lsb implements ow4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ cva c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ava(cva cvaVar, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = cvaVar;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        cva cvaVar = this.c;
        switch (b) {
            case 0:
                ava avaVar = new ava(cvaVar, nz2Var, (byte) 0);
                avaVar.b = obj;
                return avaVar;
            default:
                ava avaVar2 = new ava(cvaVar, nz2Var, (byte) 1);
                avaVar2.b = obj;
                return avaVar2;
        }
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        ska skaVar = (ska) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
        }
        return ((ava) create(skaVar, nz2Var)).invokeSuspend(emcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        cva cvaVar = this.c;
        switch (b) {
            case 0:
                icf.b(obj);
                ska skaVar = (ska) this.b;
                cvaVar.d.getClass();
                return ska.a(skaVar, null, q4c.a(), null, 5);
            default:
                icf.b(obj);
                ska skaVar2 = (ska) this.b;
                xy8 xy8Var = cvaVar.f;
                boolean d = cvaVar.d(skaVar2);
                Map map = skaVar2.c;
                if (map != null) {
                    xy8Var.getClass();
                    z = false;
                    if (!xy8Var.f) {
                        ArrayList c = t4.c(xy8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            zy8 zy8Var = (zy8) obj2;
                            vy8 vy8Var = (vy8) map.get(zy8Var.a);
                            z78 z78Var = vy8Var != null ? new z78(zy8Var, vy8Var) : null;
                            if (z78Var != null) {
                                arrayList.add(z78Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                z78 z78Var2 = (z78) obj3;
                                zy8 zy8Var2 = (zy8) z78Var2.a;
                                vy8 vy8Var2 = (vy8) z78Var2.b;
                                boolean a = ry5.a(xy8Var.a(), zy8Var2.a);
                                int i3 = zy8Var2.b;
                                if (a) {
                                    if (i3 == vy8Var2.a && ry5.a((String) xy8Var.d.getValue(), vy8Var2.b)) {
                                    }
                                } else if (i3 != vy8Var2.a) {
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
                boolean c2 = cvaVar.c(skaVar2);
                if (z) {
                    map = xy8Var.b(x54.a);
                } else if (c2) {
                    map = xy8Var.b(map);
                }
                wka wkaVar = z ? null : skaVar2.a;
                if (!d && !z) {
                    return c2 ? ska.a(skaVar2, null, null, xy8Var.b(map), 3) : skaVar2;
                }
                wka a2 = cvaVar.b.a(wkaVar);
                cla claVar = cvaVar.c;
                y8e.b(use.a(claVar.e), new ala(claVar, a2, null));
                xy8Var.f = true;
                return new ska(a2, null, map);
        }
    }
}

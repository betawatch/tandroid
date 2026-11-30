// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pna extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ rna c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pna(rna rnaVar, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = rnaVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        rna rnaVar = this.c;
        switch (b) {
            case 0:
                pna pnaVar = new pna(rnaVar, kx2Var, (byte) 0);
                pnaVar.b = obj;
                return pnaVar;
            default:
                pna pnaVar2 = new pna(rnaVar, kx2Var, (byte) 1);
                pnaVar2.b = obj;
                return pnaVar2;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        hda hdaVar = (hda) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
        }
        return ((pna) create(hdaVar, kx2Var)).invokeSuspend(edcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        rna rnaVar = this.c;
        switch (b) {
            case 0:
                e2f.b(obj);
                hda hdaVar = (hda) this.b;
                rnaVar.d.getClass();
                return hda.a(hdaVar, null, pvb.a(), null, 5);
            default:
                e2f.b(obj);
                hda hdaVar2 = (hda) this.b;
                yr8 yr8Var = rnaVar.f;
                boolean d = rnaVar.d(hdaVar2);
                Map map = hdaVar2.c;
                if (map != null) {
                    yr8Var.getClass();
                    z = false;
                    if (!yr8Var.f) {
                        ArrayList c = t4.c(yr8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            as8 as8Var = (as8) obj2;
                            wr8 wr8Var = (wr8) map.get(as8Var.a);
                            v08 v08Var = wr8Var != null ? new v08(as8Var, wr8Var) : null;
                            if (v08Var != null) {
                                arrayList.add(v08Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                v08 v08Var2 = (v08) obj3;
                                as8 as8Var2 = (as8) v08Var2.a;
                                wr8 wr8Var2 = (wr8) v08Var2.b;
                                boolean a = xt5.a(yr8Var.a(), as8Var2.a);
                                int i3 = as8Var2.b;
                                if (a) {
                                    if (i3 == wr8Var2.a && xt5.a((String) yr8Var.d.getValue(), wr8Var2.b)) {
                                    }
                                } else if (i3 != wr8Var2.a) {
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
                boolean c2 = rnaVar.c(hdaVar2);
                if (z) {
                    map = yr8Var.b(k34.a);
                } else if (c2) {
                    map = yr8Var.b(map);
                }
                lda ldaVar = z ? null : hdaVar2.a;
                if (!d && !z) {
                    return c2 ? hda.a(hdaVar2, null, null, yr8Var.b(map), 3) : hdaVar2;
                }
                lda a2 = rnaVar.b.a(ldaVar);
                rda rdaVar = rnaVar.c;
                czd.b(yie.a(rdaVar.e), new pda(rdaVar, a2, null));
                yr8Var.f = true;
                return new hda(a2, null, map);
        }
    }
}

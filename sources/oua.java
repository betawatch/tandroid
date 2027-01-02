// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class oua implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;

    public /* synthetic */ oua(nva nvaVar, boolean[] zArr, cwc cwcVar, boolean z, boolean z2, long j, h1d h1dVar, y3a y3aVar) {
        this.e = nvaVar;
        this.f = zArr;
        this.h = cwcVar;
        this.b = z;
        this.d = z2;
        this.c = j;
        this.n = h1dVar;
        this.r = y3aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        i0d i0dVar;
        j0c j0cVar;
        byte b = this.a;
        Object obj = this.r;
        TLObject tLObject = this.n;
        TLObject tLObject2 = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        int i3 = 0;
        switch (b) {
            case 0:
                ((boolean[]) obj2)[0] = true;
                ((nva) obj3).g((cwc) tLObject2, this.b, this.d, this.c, (h1d) tLObject, (y3a) obj);
                break;
            default:
                e9b e9bVar = (e9b) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                ene eneVar = (ene) tLObject2;
                bvb bvbVar = (bvb) tLObject;
                kqa kqaVar = (kqa) obj;
                e53 e53Var = e9bVar.a;
                int i4 = e9bVar.c;
                if (!(tLObject3 instanceof k8d)) {
                    if (bvbVar != null) {
                        if (!bvbVar.text.startsWith("STORY_LIVE_ALREADY_")) {
                            j7b j7bVar = e9bVar.u0;
                            if (j7bVar != null) {
                                new d41(j7bVar.c, e53Var).f0(bvbVar, true);
                                kqaVar.run();
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e53Var, e9bVar.b);
                            String M0 = md6.M0(2131748462, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = md6.M0(2131748463, null);
                            b50.v(null, 2131747363, alertDialog$Builder, null);
                            break;
                        }
                    }
                } else {
                    k8d k8dVar = (k8d) tLObject3;
                    rd7.w1(i4).d4(k8dVar, false);
                    k8b k8bVar = e9bVar.F0;
                    if (k8bVar != null) {
                        k8bVar.destroy(true, null);
                    }
                    ArrayList z0 = rd7.z0(k8dVar, s7d.class);
                    int size = z0.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            Object obj4 = z0.get(i5);
                            i5++;
                            s7d s7dVar = (s7d) obj4;
                            i = i3;
                            if (s7dVar.random_id == eneVar.random_id) {
                                i2 = s7dVar.id;
                            } else {
                                i3 = i;
                            }
                        } else {
                            i = i3;
                            i2 = -1;
                        }
                    }
                    ArrayList z02 = rd7.z0(k8dVar, q7d.class);
                    int size2 = z02.size();
                    int i6 = i;
                    while (i6 < size2) {
                        Object obj5 = z02.get(i6);
                        i6++;
                        i0d i0dVar2 = ((q7d) obj5).story;
                        if (i0dVar2 != null && (i0dVar2.id == i2 || i2 == -1)) {
                            i0dVar = i0dVar2;
                            j0cVar = (i0dVar == null && (kdi.a(i0dVar) instanceof hfc)) ? ((hfc) kdi.a(i0dVar)).call : null;
                            if (j0cVar == null) {
                                gb6 gb6Var = gb6.Q;
                                if (gb6Var != null) {
                                    gb6Var.h();
                                    if (gb6.Q != null) {
                                        gb6.Q = null;
                                        jq7 f = jq7.f(i4);
                                        Object[] objArr = new Object[1];
                                        objArr[i] = Long.valueOf(gb6.Q.j());
                                        f.k(jq7.H2, objArr);
                                    }
                                }
                                pm.i3(new ci3(e9bVar, this.b, i0dVar, this.c, j0cVar, this.d), 100L);
                                break;
                            }
                        }
                    }
                    i0dVar = null;
                    if (i0dVar == null) {
                    }
                    if (j0cVar == null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ oua(e9b e9bVar, TLObject tLObject, ene eneVar, boolean z, long j, boolean z2, bvb bvbVar, kqa kqaVar) {
        this.e = e9bVar;
        this.f = tLObject;
        this.h = eneVar;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.n = bvbVar;
        this.r = kqaVar;
    }
}

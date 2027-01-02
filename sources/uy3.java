// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class uy3 implements fq7 {
    public final ArrayList a;
    public ArrayList b;
    public ArrayList[] c;
    public final int d;
    public boolean e = false;
    public final /* synthetic */ wy3 f;

    public uy3(wy3 wy3Var, int i, ArrayList arrayList) {
        this.f = wy3Var;
        this.d = i;
        this.a = arrayList == null ? new ArrayList() : arrayList;
    }

    public final void a(int i, jpd jpdVar) {
        ArrayList<Long> arrayList;
        if (i >= 0) {
            ArrayList[] arrayListArr = this.c;
            if (i < arrayListArr.length) {
                if (jpdVar == null || jpdVar.documents == null) {
                    arrayListArr[i] = new ArrayList(12);
                    for (int i2 = 0; i2 < 12; i2++) {
                        this.c[i].add(null);
                    }
                    return;
                }
                arrayListArr[i] = new ArrayList();
                for (int i3 = 0; i3 < jpdVar.documents.size(); i3++) {
                    dsb dsbVar = jpdVar.documents.get(i3);
                    if (dsbVar == null) {
                        this.c[i].add(null);
                    } else {
                        q04 q04Var = new q04();
                        long j = dsbVar.id;
                        for (int i4 = 0; i4 < jpdVar.packs.size() && ((arrayList = jpdVar.packs.get(i4).documents) == null || !arrayList.contains(Long.valueOf(j))); i4++) {
                        }
                        q04Var.a = jpdVar;
                        q04Var.b = dsbVar.id;
                        this.c[i].add(q04Var);
                        if (this.f.A1) {
                            uzc uzcVar = jpdVar.set;
                            if (this.c[i].size() >= ((uzcVar == null || uzcVar.emojis) ? 16 : 10)) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uzc uzcVar;
        if (i == jq7.D0) {
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                if (this.b.get(i3) == null) {
                    ut6 e0 = ut6.e0(this.d);
                    ArrayList arrayList = this.a;
                    jpd o0 = e0.o0((a5c) arrayList.get(i3), true);
                    if (this.b.size() == 1 && o0 != null && (uzcVar = o0.set) != null && !uzcVar.emojis) {
                        wy3 wy3Var = this.f;
                        wy3Var.dismiss();
                        Context context = wy3Var.getContext();
                        e eVar = wy3Var.l1;
                        a5c a5cVar = (a5c) arrayList.get(i3);
                        e eVar2 = wy3Var.l1;
                        new i2b(context, eVar, a5cVar, null, eVar2 instanceof ku1 ? ((ku1) eVar2).e0 : null, wy3Var.K0).show();
                        return;
                    }
                    this.b.set(i3, o0);
                    if (o0 != null) {
                        a(i3, o0);
                    }
                }
            }
            wy3 wy3Var2 = ((oy3) this).h;
            wy3Var2.E0();
            mx mxVar = wy3Var2.p1;
            if (mxVar == null || mxVar.getAdapter() == null) {
                return;
            }
            mxVar.getAdapter().f();
        }
    }
}

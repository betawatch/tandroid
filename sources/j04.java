// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class j04 implements ss7 {
    public final ArrayList a;
    public ArrayList b;
    public ArrayList[] c;
    public final int d;
    public boolean e = false;
    public final /* synthetic */ l04 f;

    public j04(l04 l04Var, int i, ArrayList arrayList) {
        this.f = l04Var;
        this.d = i;
        this.a = arrayList == null ? new ArrayList() : arrayList;
    }

    public final void a(int i, dpd dpdVar) {
        ArrayList<Long> arrayList;
        if (i >= 0) {
            ArrayList[] arrayListArr = this.c;
            if (i < arrayListArr.length) {
                if (dpdVar == null || dpdVar.documents == null) {
                    arrayListArr[i] = new ArrayList(12);
                    for (int i2 = 0; i2 < 12; i2++) {
                        this.c[i].add(null);
                    }
                    return;
                }
                arrayListArr[i] = new ArrayList();
                for (int i3 = 0; i3 < dpdVar.documents.size(); i3++) {
                    TLRPC.Document document = dpdVar.documents.get(i3);
                    if (document == null) {
                        this.c[i].add(null);
                    } else {
                        h24 h24Var = new h24();
                        long j = document.id;
                        for (int i4 = 0; i4 < dpdVar.packs.size() && ((arrayList = dpdVar.packs.get(i4).documents) == null || !arrayList.contains(Long.valueOf(j))); i4++) {
                        }
                        h24Var.a = dpdVar;
                        h24Var.b = document.id;
                        this.c[i].add(h24Var);
                        if (this.f.A1) {
                            rzc rzcVar = dpdVar.set;
                            if (this.c[i].size() >= ((rzcVar == null || rzcVar.emojis) ? 16 : 10)) {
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

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rzc rzcVar;
        if (i == ws7.D0) {
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                if (this.b.get(i3) == null) {
                    cw6 e0 = cw6.e0(this.d);
                    ArrayList arrayList = this.a;
                    dpd o0 = e0.o0((q6c) arrayList.get(i3), true);
                    if (this.b.size() == 1 && o0 != null && (rzcVar = o0.set) != null && !rzcVar.emojis) {
                        l04 l04Var = this.f;
                        l04Var.dismiss();
                        Context context = l04Var.getContext();
                        e eVar = l04Var.l1;
                        q6c q6cVar = (q6c) arrayList.get(i3);
                        e eVar2 = l04Var.l1;
                        new l7b(context, eVar, q6cVar, null, eVar2 instanceof wu1 ? ((wu1) eVar2).e0 : null, l04Var.K0).show();
                        return;
                    }
                    this.b.set(i3, o0);
                    if (o0 != null) {
                        a(i3, o0);
                    }
                }
            }
            l04 l04Var2 = ((c04) this).h;
            l04Var2.D0();
            mx mxVar = l04Var2.p1;
            if (mxVar == null || mxVar.getAdapter() == null) {
                return;
            }
            mxVar.getAdapter().f();
        }
    }
}

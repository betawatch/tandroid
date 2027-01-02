// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b24 extends z79 {
    public final boolean c;
    public final /* synthetic */ d24 d;

    public b24(d24 d24Var, boolean z) {
        this.d = d24Var;
        this.c = z;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    @Override // d89
    public final int b() {
        boolean z = this.c;
        d24 d24Var = this.d;
        return (z ? d24Var.r1 : d24Var.q1).size();
    }

    @Override // d89
    public final int d(int i) {
        return 0;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        ArrayList<dsb> arrayList;
        vo5 k;
        vf0 vf0Var = (vf0) z89Var.a;
        boolean z = this.c;
        d24 d24Var = this.d;
        vzc vzcVar = (vzc) (z ? d24Var.r1 : d24Var.q1).get(i);
        vf0Var.setTag(vzcVar);
        if (vzcVar instanceof xzc) {
            arrayList = ((xzc) vzcVar).documents;
        } else if (vzcVar instanceof a0d) {
            jpd o0 = ut6.e0(d24Var.g1).o0(ut6.c0(vzcVar.set), false);
            arrayList = o0 == null ? null : o0.documents;
        } else {
            arrayList = vzcVar.covers;
        }
        dsb dsbVar = vzcVar.cover;
        if (dsbVar == null) {
            if (arrayList == null || arrayList.isEmpty()) {
                dsbVar = null;
            } else {
                if (vzcVar.set != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (arrayList.get(i2).id == vzcVar.set.thumb_document_id) {
                            dsbVar = arrayList.get(i2);
                            break;
                        }
                    }
                }
                dsbVar = null;
                if (dsbVar == null) {
                    dsbVar = arrayList.get(0);
                }
            }
        }
        if (dsbVar != null) {
            if (z) {
                vf0Var.setColorFilter(n57.P4(dsbVar) ? eve.m0(d24Var.d2) : null);
            }
            TLObject y = sc4.y(vzcVar.set.thumbs, 90, false, null, false);
            aeb f = iuh.f(vzcVar.set.thumbs, eve.W6, 0.2f, false);
            if (f != null) {
                f.d = 512;
                f.e = 512;
            }
            if (y == null || n57.b5(dsbVar)) {
                y = dsbVar;
            }
            boolean z2 = y instanceof dsb;
            if (z2) {
                k = vo5.c(sc4.y(dsbVar.thumbs, 90, false, null, false), dsbVar);
            } else if (!(y instanceof qnc)) {
                return;
            } else {
                k = vo5.k((qnc) y, dsbVar, vzcVar.set.thumb_version);
            }
            vo5 vo5Var = k;
            if (vo5Var != null) {
                String str = !a3i.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (n57.W2(dsbVar, true) || n57.b5(dsbVar))) {
                    if (f != null) {
                        vf0Var.q(vo5.b(dsbVar), str, f, vzcVar);
                        return;
                    } else {
                        vf0Var.j(vo5.b(dsbVar), str, vo5Var, null, 0, vzcVar);
                        return;
                    }
                }
                if (vo5Var.p == 1) {
                    vf0Var.n(vo5Var, str, "tgs", f, vzcVar);
                } else {
                    vf0Var.n(vo5Var, null, "webp", f, vzcVar);
                }
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        id0 id0Var = new id0((byte) 4, this.d.getContext(), this);
        id0Var.u(pm.M(24.0f), pm.M(24.0f));
        id0Var.setLayerNum(1);
        id0Var.setAspectFit(true);
        id0Var.setLayoutParams(new l89(pm.M(34.0f), pm.M(34.0f)));
        return new k79(id0Var);
    }
}

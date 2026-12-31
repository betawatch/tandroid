// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u34 extends qb9 {
    public final boolean c;
    public final /* synthetic */ w34 d;

    public u34(w34 w34Var, boolean z) {
        this.d = w34Var;
        this.c = z;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override // vb9
    public final int b() {
        boolean z = this.c;
        w34 w34Var = this.d;
        return (z ? w34Var.r1 : w34Var.q1).size();
    }

    @Override // vb9
    public final int d(int i) {
        return 0;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        tq5 k;
        wf0 wf0Var = (wf0) rc9Var.a;
        boolean z = this.c;
        w34 w34Var = this.d;
        szc szcVar = (szc) (z ? w34Var.r1 : w34Var.q1).get(i);
        wf0Var.setTag(szcVar);
        if (szcVar instanceof uzc) {
            arrayList = ((uzc) szcVar).documents;
        } else if (szcVar instanceof xzc) {
            dpd o0 = cw6.e0(w34Var.g1).o0(cw6.c0(szcVar.set), false);
            arrayList = o0 == null ? null : o0.documents;
        } else {
            arrayList = szcVar.covers;
        }
        TLRPC.Document document = szcVar.cover;
        if (document == null) {
            if (arrayList == null || arrayList.isEmpty()) {
                document = null;
            } else {
                if (szcVar.set != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (arrayList.get(i2).id == szcVar.set.thumb_document_id) {
                            document = arrayList.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                if (document == null) {
                    document = arrayList.get(0);
                }
            }
        }
        if (document != null) {
            if (z) {
                wf0Var.setColorFilter(z77.P4(document) ? ave.m0(w34Var.d2) : null);
            }
            TLObject y = le4.y(szcVar.set.thumbs, 90, false, null, false);
            ijb d = lr3.d(szcVar.set.thumbs, ave.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || z77.b5(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = tq5.d(le4.y(document.thumbs, 90, false, null, false), document);
            } else if (!(y instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = tq5.k((TLRPC.PhotoSize) y, document, szcVar.set.thumb_version);
            }
            tq5 tq5Var = k;
            if (tq5Var != null) {
                String str = !a3i.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (z77.W2(document, true) || z77.b5(document))) {
                    if (d != null) {
                        wf0Var.q(tq5.c(document), str, d, szcVar);
                        return;
                    } else {
                        wf0Var.j(tq5.c(document), str, tq5Var, null, 0, szcVar);
                        return;
                    }
                }
                if (tq5Var.p == 1) {
                    wf0Var.o(tq5Var, str, "tgs", d, szcVar);
                } else {
                    wf0Var.o(tq5Var, null, "webp", d, szcVar);
                }
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        jd0 jd0Var = new jd0((byte) 5, this.d.getContext(), this);
        jd0Var.u(pm.M(24.0f), pm.M(24.0f));
        jd0Var.setLayerNum(1);
        jd0Var.setAspectFit(true);
        jd0Var.setLayoutParams(new dc9(pm.M(34.0f), pm.M(34.0f)));
        return new bb9(jd0Var);
    }
}

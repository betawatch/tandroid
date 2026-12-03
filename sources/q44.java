// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class q44 extends lc9 {
    public final boolean c;
    public final /* synthetic */ s44 d;

    public q44(s44 s44Var, boolean z) {
        this.d = s44Var;
        this.c = z;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        boolean z = this.c;
        s44 s44Var = this.d;
        return (z ? s44Var.o1 : s44Var.n1).size();
    }

    @Override // sc9
    public final int d(int i) {
        return 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        er5 k;
        bf0 bf0Var = (bf0) pd9Var.a;
        boolean z = this.c;
        s44 s44Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? s44Var.o1 : s44Var.n1).get(i);
        bf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = iw6.d0(s44Var.d1).n0(iw6.b0(stickerSetCovered.set), false);
            arrayList = n0 == null ? null : n0.documents;
        } else {
            arrayList = stickerSetCovered.covers;
        }
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            if (arrayList == null || arrayList.isEmpty()) {
                document = null;
            } else {
                if (stickerSetCovered.set != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (arrayList.get(i2).id == stickerSetCovered.set.thumb_document_id) {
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
                bf0Var.setColorFilter(u87.C4(document) ? wtb.n0(s44Var.a2) : null);
            }
            TLObject x = qe4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            cmb d = nr3.d(stickerSetCovered.set.thumbs, wtb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || u87.N4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = er5.c(qe4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = er5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            er5 er5Var = k;
            if (er5Var != null) {
                String str = !hc6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (u87.L2(document, true) || u87.N4(document))) {
                    if (d != null) {
                        bf0Var.q(er5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        bf0Var.j(er5.b(document), str, er5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (er5Var.p == 1) {
                    bf0Var.o(er5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    bf0Var.o(er5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        p44 p44Var = new p44(this, this.d.getContext());
        p44Var.u(pl.M(24.0f), pl.M(24.0f));
        p44Var.setLayerNum(1);
        p44Var.setAspectFit(true);
        p44Var.setLayoutParams(new bd9(pl.M(34.0f), pl.M(34.0f)));
        return new wb9(p44Var);
    }
}

// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class p44 extends lc9 {
    public final boolean c;
    public final /* synthetic */ r44 d;

    public p44(r44 r44Var, boolean z) {
        this.d = r44Var;
        this.c = z;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        boolean z = this.c;
        r44 r44Var = this.d;
        return (z ? r44Var.o1 : r44Var.n1).size();
    }

    @Override // sc9
    public final int d(int i) {
        return 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        dr5 k;
        af0 af0Var = (af0) pd9Var.a;
        boolean z = this.c;
        r44 r44Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? r44Var.o1 : r44Var.n1).get(i);
        af0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = hw6.d0(r44Var.d1).n0(hw6.b0(stickerSetCovered.set), false);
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
                af0Var.setColorFilter(t87.B4(document) ? xtb.n0(r44Var.a2) : null);
            }
            TLObject x = qe4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            cmb d = mr3.d(stickerSetCovered.set.thumbs, xtb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || t87.M4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = dr5.c(qe4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = dr5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            dr5 dr5Var = k;
            if (dr5Var != null) {
                String str = !gc6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (t87.K2(document, true) || t87.M4(document))) {
                    if (d != null) {
                        af0Var.q(dr5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        af0Var.j(dr5.b(document), str, dr5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (dr5Var.p == 1) {
                    af0Var.o(dr5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    af0Var.o(dr5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        o44 o44Var = new o44(this, this.d.getContext());
        o44Var.u(ol.M(24.0f), ol.M(24.0f));
        o44Var.setLayerNum(1);
        o44Var.setAspectFit(true);
        o44Var.setLayoutParams(new bd9(ol.M(34.0f), ol.M(34.0f)));
        return new wb9(o44Var);
    }
}

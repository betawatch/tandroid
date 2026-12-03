// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p44 extends kc9 {
    public final boolean c;
    public final /* synthetic */ r44 d;

    public p44(r44 r44Var, boolean z) {
        this.d = r44Var;
        this.c = z;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override // rc9
    public final int b() {
        boolean z = this.c;
        r44 r44Var = this.d;
        return (z ? r44Var.o1 : r44Var.n1).size();
    }

    @Override // rc9
    public final int d(int i) {
        return 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        cr5 k;
        af0 af0Var = (af0) od9Var.a;
        boolean z = this.c;
        r44 r44Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? r44Var.o1 : r44Var.n1).get(i);
        af0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = gw6.d0(r44Var.d1).n0(gw6.b0(stickerSetCovered.set), false);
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
                af0Var.setColorFilter(s87.B4(document) ? wtb.n0(r44Var.a2) : null);
            }
            TLObject x = pe4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            bmb d = mr3.d(stickerSetCovered.set.thumbs, wtb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || s87.M4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = cr5.c(pe4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = cr5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            cr5 cr5Var = k;
            if (cr5Var != null) {
                String str = !fc6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (s87.K2(document, true) || s87.M4(document))) {
                    if (d != null) {
                        af0Var.q(cr5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        af0Var.j(cr5.b(document), str, cr5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (cr5Var.p == 1) {
                    af0Var.o(cr5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    af0Var.o(cr5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        o44 o44Var = new o44(this, this.d.getContext());
        o44Var.u(ol.M(24.0f), ol.M(24.0f));
        o44Var.setLayerNum(1);
        o44Var.setAspectFit(true);
        o44Var.setLayoutParams(new ad9(ol.M(34.0f), ol.M(34.0f)));
        return new vb9(o44Var);
    }
}

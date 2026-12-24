// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class l54 extends ai9 {
    public final boolean c;
    public final /* synthetic */ n54 d;

    public l54(n54 n54Var, boolean z) {
        this.d = n54Var;
        this.c = z;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override // gi9
    public final int b() {
        boolean z = this.c;
        n54 n54Var = this.d;
        return (z ? n54Var.o1 : n54Var.n1).size();
    }

    @Override // gi9
    public final int d(int i) {
        return 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        gu5 k;
        mf0 mf0Var = (mf0) cj9Var.a;
        boolean z = this.c;
        n54 n54Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? n54Var.o1 : n54Var.n1).get(i);
        mf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet o0 = uz6.e0(n54Var.d1).o0(uz6.c0(stickerSetCovered.set), false);
            arrayList = o0 == null ? null : o0.documents;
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
                mf0Var.setColorFilter(fc7.L4(document) ? p0c.m0(n54Var.a2) : null);
            }
            TLObject y = uf4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            tsb d = os3.d(stickerSetCovered.set.thumbs, p0c.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || fc7.X4(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = gu5.c(uf4.y(document.thumbs, 90, false, null, false), document);
            } else if (!(y instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = gu5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            }
            gu5 gu5Var = k;
            if (gu5Var != null) {
                String str = !nf6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (fc7.Q2(document, true) || fc7.X4(document))) {
                    if (d != null) {
                        mf0Var.q(gu5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        mf0Var.j(gu5.b(document), str, gu5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (gu5Var.p == 1) {
                    mf0Var.o(gu5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    mf0Var.o(gu5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        k54 k54Var = new k54(this, this.d.getContext());
        k54Var.u(bm.M(24.0f), bm.M(24.0f));
        k54Var.setLayerNum(1);
        k54Var.setAspectFit(true);
        k54Var.setLayoutParams(new oi9(bm.M(34.0f), bm.M(34.0f)));
        return new lh9(k54Var);
    }
}

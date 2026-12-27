// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h94 extends no9 {
    public final boolean c;
    public final /* synthetic */ j94 d;

    public h94(j94 j94Var, boolean z) {
        this.d = j94Var;
        this.c = z;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override // to9
    public final int b() {
        boolean z = this.c;
        j94 j94Var = this.d;
        return (z ? j94Var.r1 : j94Var.q1).size();
    }

    @Override // to9
    public final int d(int i) {
        return 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        oz5 k;
        vg0 vg0Var = (vg0) pp9Var.a;
        boolean z = this.c;
        j94 j94Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? j94Var.r1 : j94Var.q1).get(i);
        vg0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet o0 = q57.e0(j94Var.g1).o0(q57.c0(stickerSetCovered.set), false);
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
                vg0Var.setColorFilter(vh7.N4(document) ? ord.m0(j94Var.d2) : null);
            }
            TLObject y = hk4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            j0c d = bw3.d(stickerSetCovered.set.thumbs, ord.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || vh7.Z4(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = oz5.c(hk4.y(document.thumbs, 90, false, null, false), document);
            } else if (!(y instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = oz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            }
            oz5 oz5Var = k;
            if (oz5Var != null) {
                String str = !il6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (vh7.U2(document, true) || vh7.Z4(document))) {
                    if (d != null) {
                        vg0Var.q(oz5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        vg0Var.j(oz5.b(document), str, oz5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (oz5Var.p == 1) {
                    vg0Var.o(oz5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    vg0Var.o(oz5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        g94 g94Var = new g94(this, this.d.getContext());
        g94Var.u(an.M(24.0f), an.M(24.0f));
        g94Var.setLayerNum(1);
        g94Var.setAspectFit(true);
        g94Var.setLayoutParams(new bp9(an.M(34.0f), an.M(34.0f)));
        return new yn9(g94Var);
    }
}

// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class u34 extends tb9 {
    public final boolean c;
    public final /* synthetic */ w34 d;

    public u34(w34 w34Var, boolean z) {
        this.d = w34Var;
        this.c = z;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        boolean z = this.c;
        w34 w34Var = this.d;
        return (z ? w34Var.o1 : w34Var.n1).size();
    }

    @Override // cc9
    public final int d(int i) {
        return 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        iq5 k;
        ne0 ne0Var = (ne0) zc9Var.a;
        boolean z = this.c;
        w34 w34Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? w34Var.o1 : w34Var.n1).get(i);
        ne0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = nv6.d0(w34Var.d1).n0(nv6.b0(stickerSetCovered.set), false);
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
                ne0Var.setColorFilter(z77.B4(document) ? etb.n0(w34Var.a2) : null);
            }
            TLObject x = ud4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            jlb d = rq3.d(stickerSetCovered.set.thumbs, etb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || z77.M4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = iq5.c(ud4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = iq5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            iq5 iq5Var = k;
            if (iq5Var != null) {
                String str = !mb6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (z77.K2(document, true) || z77.M4(document))) {
                    if (d != null) {
                        ne0Var.q(iq5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        ne0Var.j(iq5.b(document), str, iq5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (iq5Var.p == 1) {
                    ne0Var.o(iq5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    ne0Var.o(iq5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        t34 t34Var = new t34(this, this.d.getContext());
        t34Var.u(gl.M(24.0f), gl.M(24.0f));
        t34Var.setLayerNum(1);
        t34Var.setAspectFit(true);
        t34Var.setLayoutParams(new lc9(gl.M(34.0f), gl.M(34.0f)));
        return new eb9(t34Var);
    }
}

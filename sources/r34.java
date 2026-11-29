// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r34 extends t99 {
    public final boolean c;
    public final /* synthetic */ t34 d;

    public r34(t34 t34Var, boolean z) {
        this.d = t34Var;
        this.c = z;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        boolean z = this.c;
        t34 t34Var = this.d;
        return (z ? t34Var.o1 : t34Var.n1).size();
    }

    @Override // aa9
    public final int d(int i) {
        return 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        ep5 k;
        df0 df0Var = (df0) xa9Var.a;
        boolean z = this.c;
        t34 t34Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? t34Var.o1 : t34Var.n1).get(i);
        df0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = iu6.d0(t34Var.d1).n0(iu6.b0(stickerSetCovered.set), false);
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
                df0Var.setColorFilter(s67.B4(document) ? brb.n0(t34Var.a2) : null);
            }
            TLObject w = ad4.w(stickerSetCovered.set.thumbs, 90, false, null, false);
            gjb d = sq3.d(stickerSetCovered.set.thumbs, brb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (w == null || s67.M4(document)) {
                w = document;
            }
            boolean z2 = w instanceof TLRPC.Document;
            if (z2) {
                k = ep5.c(ad4.w(document.thumbs, 90, false, null, false), document);
            } else if (!(w instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = ep5.k((TLRPC.PhotoSize) w, document, stickerSetCovered.set.thumb_version);
            }
            ep5 ep5Var = k;
            if (ep5Var != null) {
                String str = !ga6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (s67.K2(document, true) || s67.M4(document))) {
                    if (d != null) {
                        df0Var.q(ep5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        df0Var.j(ep5.b(document), str, ep5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (ep5Var.p == 1) {
                    df0Var.o(ep5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    df0Var.o(ep5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        q34 q34Var = new q34(this, this.d.getContext());
        q34Var.u(hm.L(24.0f), hm.L(24.0f));
        q34Var.setLayerNum(1);
        q34Var.setAspectFit(true);
        q34Var.setLayoutParams(new ja9(hm.L(34.0f), hm.L(34.0f)));
        return new e99(q34Var);
    }
}

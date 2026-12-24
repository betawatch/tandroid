// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n94 extends to9 {
    public final boolean c;
    public final /* synthetic */ p94 d;

    public n94(p94 p94Var, boolean z) {
        this.d = p94Var;
        this.c = z;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // zo9
    public final int b() {
        boolean z = this.c;
        p94 p94Var = this.d;
        return (z ? p94Var.r1 : p94Var.q1).size();
    }

    @Override // zo9
    public final int d(int i) {
        return 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        xz5 k;
        yg0 yg0Var = (yg0) vp9Var.a;
        boolean z = this.c;
        p94 p94Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? p94Var.r1 : p94Var.q1).get(i);
        yg0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet o0 = x57.e0(p94Var.g1).o0(x57.c0(stickerSetCovered.set), false);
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
                yg0Var.setColorFilter(fi7.N4(document) ? l8c.m0(p94Var.d2) : null);
            }
            TLObject y = ok4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            q0c d = hw3.d(stickerSetCovered.set.thumbs, l8c.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || fi7.Z4(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = xz5.c(ok4.y(document.thumbs, 90, false, null, false), document);
            } else if (!(y instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = xz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            }
            xz5 xz5Var = k;
            if (xz5Var != null) {
                String str = !ol6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (fi7.U2(document, true) || fi7.Z4(document))) {
                    if (d != null) {
                        yg0Var.q(xz5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        yg0Var.j(xz5.b(document), str, xz5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (xz5Var.p == 1) {
                    yg0Var.o(xz5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    yg0Var.o(xz5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        m94 m94Var = new m94(this, this.d.getContext());
        m94Var.u(cn.M(24.0f), cn.M(24.0f));
        m94Var.setLayerNum(1);
        m94Var.setAspectFit(true);
        m94Var.setLayoutParams(new hp9(cn.M(34.0f), cn.M(34.0f)));
        return new eo9(m94Var);
    }
}

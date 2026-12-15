// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class n54 extends dg9 {
    public final boolean c;
    public final /* synthetic */ p54 d;

    public n54(p54 p54Var, boolean z) {
        this.d = p54Var;
        this.c = z;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // jg9
    public final int b() {
        boolean z = this.c;
        p54 p54Var = this.d;
        return (z ? p54Var.o1 : p54Var.n1).size();
    }

    @Override // jg9
    public final int d(int i) {
        return 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        tt5 k;
        mf0 mf0Var = (mf0) fh9Var.a;
        boolean z = this.c;
        p54 p54Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? p54Var.o1 : p54Var.n1).get(i);
        mf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = qy6.d0(p54Var.d1).n0(qy6.b0(stickerSetCovered.set), false);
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
                mf0Var.setColorFilter(bb7.D4(document) ? eyb.l0(p54Var.a2) : null);
            }
            TLObject x = xf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            lqb d = ls3.d(stickerSetCovered.set.thumbs, eyb.W6, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || bb7.P4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = tt5.c(xf4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = tt5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            tt5 tt5Var = k;
            if (tt5Var != null) {
                String str = !ze6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (bb7.M2(document, true) || bb7.P4(document))) {
                    if (d != null) {
                        mf0Var.q(tt5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        mf0Var.j(tt5.b(document), str, tt5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (tt5Var.p == 1) {
                    mf0Var.o(tt5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    mf0Var.o(tt5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        m54 m54Var = new m54(this, this.d.getContext());
        m54Var.u(bm.M(24.0f), bm.M(24.0f));
        m54Var.setLayerNum(1);
        m54Var.setAspectFit(true);
        m54Var.setLayoutParams(new rg9(bm.M(34.0f), bm.M(34.0f)));
        return new of9(m54Var);
    }
}

// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v24 extends k99 {
    public final boolean c;
    public final /* synthetic */ x24 d;

    public v24(x24 x24Var, boolean z) {
        this.d = x24Var;
        this.c = z;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override // r99
    public final int b() {
        boolean z = this.c;
        x24 x24Var = this.d;
        return (z ? x24Var.o1 : x24Var.n1).size();
    }

    @Override // r99
    public final int d(int i) {
        return 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        io5 k;
        de0 de0Var = (de0) na9Var.a;
        boolean z = this.c;
        x24 x24Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? x24Var.o1 : x24Var.n1).get(i);
        de0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = ot6.d0(x24Var.d1).n0(ot6.b0(stickerSetCovered.set), false);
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
                de0Var.setColorFilter(y57.B4(document) ? pqb.n0(x24Var.a2) : null);
            }
            TLObject x = tc4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            wib d = vp3.d(stickerSetCovered.set.thumbs, pqb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || y57.M4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = io5.c(tc4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = io5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            io5 io5Var = k;
            if (io5Var != null) {
                String str = !l96.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (y57.K2(document, true) || y57.M4(document))) {
                    if (d != null) {
                        de0Var.q(io5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        de0Var.j(io5.b(document), str, io5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (io5Var.p == 1) {
                    de0Var.o(io5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    de0Var.o(io5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        u24 u24Var = new u24(this, this.d.getContext());
        u24Var.u(gl.M(24.0f), gl.M(24.0f));
        u24Var.setLayerNum(1);
        u24Var.setAspectFit(true);
        u24Var.setLayoutParams(new z99(gl.M(34.0f), gl.M(34.0f)));
        return new v89(u24Var);
    }
}

// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k54 extends zf9 {
    public final boolean c;
    public final /* synthetic */ m54 d;

    public k54(m54 m54Var, boolean z) {
        this.d = m54Var;
        this.c = z;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override // fg9
    public final int b() {
        boolean z = this.c;
        m54 m54Var = this.d;
        return (z ? m54Var.o1 : m54Var.n1).size();
    }

    @Override // fg9
    public final int d(int i) {
        return 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        qt5 k;
        mf0 mf0Var = (mf0) bh9Var.a;
        boolean z = this.c;
        m54 m54Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? m54Var.o1 : m54Var.n1).get(i);
        mf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = my6.d0(m54Var.d1).n0(my6.b0(stickerSetCovered.set), false);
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
                mf0Var.setColorFilter(xa7.D4(document) ? vxb.l0(m54Var.a2) : null);
            }
            TLObject x = uf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            aqb d = is3.d(stickerSetCovered.set.thumbs, vxb.W6, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || xa7.P4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = qt5.c(uf4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = qt5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            qt5 qt5Var = k;
            if (qt5Var != null) {
                String str = !we6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (xa7.M2(document, true) || xa7.P4(document))) {
                    if (d != null) {
                        mf0Var.q(qt5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        mf0Var.j(qt5.b(document), str, qt5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (qt5Var.p == 1) {
                    mf0Var.o(qt5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    mf0Var.o(qt5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        j54 j54Var = new j54(this, this.d.getContext());
        j54Var.u(bm.M(24.0f), bm.M(24.0f));
        j54Var.setLayerNum(1);
        j54Var.setAspectFit(true);
        j54Var.setLayoutParams(new ng9(bm.M(34.0f), bm.M(34.0f)));
        return new kf9(j54Var);
    }
}

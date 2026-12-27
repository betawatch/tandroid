// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g94 extends on9 {
    public final boolean c;
    public final /* synthetic */ i94 d;

    public g94(i94 i94Var, boolean z) {
        this.d = i94Var;
        this.c = z;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // un9
    public final int b() {
        boolean z = this.c;
        i94 i94Var = this.d;
        return (z ? i94Var.r1 : i94Var.q1).size();
    }

    @Override // un9
    public final int d(int i) {
        return 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        mz5 k;
        vg0 vg0Var = (vg0) qo9Var.a;
        boolean z = this.c;
        i94 i94Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? i94Var.r1 : i94Var.q1).get(i);
        vg0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet o0 = c57.e0(i94Var.g1).o0(c57.c0(stickerSetCovered.set), false);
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
                vg0Var.setColorFilter(hh7.N4(document) ? fqd.m0(i94Var.d2) : null);
            }
            TLObject y = gk4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            czb d = aw3.d(stickerSetCovered.set.thumbs, fqd.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || hh7.Z4(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = mz5.c(gk4.y(document.thumbs, 90, false, null, false), document);
            } else if (!(y instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = mz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            }
            mz5 mz5Var = k;
            if (mz5Var != null) {
                String str = !gl6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (hh7.U2(document, true) || hh7.Z4(document))) {
                    if (d != null) {
                        vg0Var.q(mz5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        vg0Var.j(mz5.b(document), str, mz5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (mz5Var.p == 1) {
                    vg0Var.o(mz5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    vg0Var.o(mz5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        f94 f94Var = new f94(this, this.d.getContext());
        f94Var.u(an.M(24.0f), an.M(24.0f));
        f94Var.setLayerNum(1);
        f94Var.setAspectFit(true);
        f94Var.setLayoutParams(new co9(an.M(34.0f), an.M(34.0f)));
        return new zm9(f94Var);
    }
}

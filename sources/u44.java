// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u44 extends be9 {
    public final boolean c;
    public final /* synthetic */ w44 d;

    public u44(w44 w44Var, boolean z) {
        this.d = w44Var;
        this.c = z;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override // ie9
    public final int b() {
        boolean z = this.c;
        w44 w44Var = this.d;
        return (z ? w44Var.o1 : w44Var.n1).size();
    }

    @Override // ie9
    public final int d(int i) {
        return 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        sr5 k;
        gf0 gf0Var = (gf0) ef9Var.a;
        boolean z = this.c;
        w44 w44Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? w44Var.o1 : w44Var.n1).get(i);
        gf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = yw6.d0(w44Var.d1).n0(yw6.b0(stickerSetCovered.set), false);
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
                gf0Var.setColorFilter(k97.C4(document) ? svb.n0(w44Var.a2) : null);
            }
            TLObject x = df4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            xnb d = sr3.d(stickerSetCovered.set.thumbs, svb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || k97.N4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = sr5.c(df4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = sr5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            sr5 sr5Var = k;
            if (sr5Var != null) {
                String str = !wc6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (k97.L2(document, true) || k97.N4(document))) {
                    if (d != null) {
                        gf0Var.q(sr5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        gf0Var.j(sr5.b(document), str, sr5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (sr5Var.p == 1) {
                    gf0Var.o(sr5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    gf0Var.o(sr5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        t44 t44Var = new t44(this, this.d.getContext());
        t44Var.u(ul.M(24.0f), ul.M(24.0f));
        t44Var.setLayerNum(1);
        t44Var.setAspectFit(true);
        t44Var.setLayoutParams(new qe9(ul.M(34.0f), ul.M(34.0f)));
        return new md9(t44Var);
    }
}

// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g84 extends an9 {
    public final boolean c;
    public final /* synthetic */ i84 d;

    public g84(i84 i84Var, boolean z) {
        this.d = i84Var;
        this.c = z;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override // gn9
    public final int b() {
        boolean z = this.c;
        i84 i84Var = this.d;
        return (z ? i84Var.r1 : i84Var.q1).size();
    }

    @Override // gn9
    public final int d(int i) {
        return 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        qy5 k;
        xf0 xf0Var = (xf0) co9Var.a;
        boolean z = this.c;
        i84 i84Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? i84Var.r1 : i84Var.q1).get(i);
        xf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = l47.d0(i84Var.g1).n0(l47.b0(stickerSetCovered.set), false);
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
                xf0Var.setColorFilter(ug7.G4(document) ? j6c.l0(i84Var.d2) : null);
            }
            TLObject x = kj4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            oyb d = av3.d(stickerSetCovered.set.thumbs, j6c.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (x == null || ug7.S4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = qy5.c(kj4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = qy5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            qy5 qy5Var = k;
            if (qy5Var != null) {
                String str = !fk6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (ug7.P2(document, true) || ug7.S4(document))) {
                    if (d != null) {
                        xf0Var.q(qy5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        xf0Var.j(qy5.b(document), str, qy5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (qy5Var.p == 1) {
                    xf0Var.o(qy5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    xf0Var.o(qy5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        f84 f84Var = new f84(this, this.d.getContext());
        f84Var.u(cm.M(24.0f), cm.M(24.0f));
        f84Var.setLayerNum(1);
        f84Var.setAspectFit(true);
        f84Var.setLayoutParams(new on9(cm.M(34.0f), cm.M(34.0f)));
        return new lm9(f84Var);
    }
}

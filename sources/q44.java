// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q44 extends sd9 {
    public final boolean c;
    public final /* synthetic */ s44 d;

    public q44(s44 s44Var, boolean z) {
        this.d = s44Var;
        this.c = z;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        boolean z = this.c;
        s44 s44Var = this.d;
        return (z ? s44Var.o1 : s44Var.n1).size();
    }

    @Override // yd9
    public final int d(int i) {
        return 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        lr5 k;
        bf0 bf0Var = (bf0) ue9Var.a;
        boolean z = this.c;
        s44 s44Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? s44Var.o1 : s44Var.n1).get(i);
        bf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = sw6.d0(s44Var.d1).n0(sw6.b0(stickerSetCovered.set), false);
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
                bf0Var.setColorFilter(e97.C4(document) ? lvb.n0(s44Var.a2) : null);
            }
            TLObject x = ze4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            pnb d = nr3.d(stickerSetCovered.set.thumbs, lvb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || e97.N4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = lr5.c(ze4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = lr5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            lr5 lr5Var = k;
            if (lr5Var != null) {
                String str = !rc6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (e97.L2(document, true) || e97.N4(document))) {
                    if (d != null) {
                        bf0Var.q(lr5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        bf0Var.j(lr5.b(document), str, lr5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (lr5Var.p == 1) {
                    bf0Var.o(lr5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    bf0Var.o(lr5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        p44 p44Var = new p44(this, this.d.getContext());
        p44Var.u(pl.M(24.0f), pl.M(24.0f));
        p44Var.setLayerNum(1);
        p44Var.setAspectFit(true);
        p44Var.setLayoutParams(new ge9(pl.M(34.0f), pl.M(34.0f)));
        return new dd9(p44Var);
    }
}

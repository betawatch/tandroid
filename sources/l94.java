// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l94 extends tn9 {
    public final boolean c;
    public final /* synthetic */ n94 d;

    public l94(n94 n94Var, boolean z) {
        this.d = n94Var;
        this.c = z;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override // zn9
    public final int b() {
        boolean z = this.c;
        n94 n94Var = this.d;
        return (z ? n94Var.r1 : n94Var.q1).size();
    }

    @Override // zn9
    public final int d(int i) {
        return 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        tz5 k;
        yg0 yg0Var = (yg0) vo9Var.a;
        boolean z = this.c;
        n94 n94Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? n94Var.r1 : n94Var.q1).get(i);
        yg0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet o0 = i57.e0(n94Var.g1).o0(i57.c0(stickerSetCovered.set), false);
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
                yg0Var.setColorFilter(qh7.N4(document) ? d7c.m0(n94Var.d2) : null);
            }
            TLObject y = mk4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            jzb d = fw3.d(stickerSetCovered.set.thumbs, d7c.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || qh7.Z4(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = tz5.c(mk4.y(document.thumbs, 90, false, null, false), document);
            } else if (!(y instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = tz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            }
            tz5 tz5Var = k;
            if (tz5Var != null) {
                String str = !ml6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (qh7.U2(document, true) || qh7.Z4(document))) {
                    if (d != null) {
                        yg0Var.q(tz5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        yg0Var.j(tz5.b(document), str, tz5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (tz5Var.p == 1) {
                    yg0Var.o(tz5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    yg0Var.o(tz5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        k94 k94Var = new k94(this, this.d.getContext());
        k94Var.u(cn.M(24.0f), cn.M(24.0f));
        k94Var.setLayerNum(1);
        k94Var.setAspectFit(true);
        k94Var.setLayoutParams(new ho9(cn.M(34.0f), cn.M(34.0f)));
        return new en9(k94Var);
    }
}

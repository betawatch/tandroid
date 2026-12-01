// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v34 extends sb9 {
    public final boolean c;
    public final /* synthetic */ x34 d;

    public v34(x34 x34Var, boolean z) {
        this.d = x34Var;
        this.c = z;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bc9
    public final int b() {
        boolean z = this.c;
        x34 x34Var = this.d;
        return (z ? x34Var.o1 : x34Var.n1).size();
    }

    @Override // bc9
    public final int d(int i) {
        return 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        jq5 k;
        ne0 ne0Var = (ne0) yc9Var.a;
        boolean z = this.c;
        x34 x34Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? x34Var.o1 : x34Var.n1).get(i);
        ne0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = ov6.d0(x34Var.d1).n0(ov6.b0(stickerSetCovered.set), false);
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
                ne0Var.setColorFilter(a87.B4(document) ? ctb.n0(x34Var.a2) : null);
            }
            TLObject x = vd4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            ilb d = sq3.d(stickerSetCovered.set.thumbs, ctb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || a87.M4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = jq5.c(vd4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = jq5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            jq5 jq5Var = k;
            if (jq5Var != null) {
                String str = !mb6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (a87.K2(document, true) || a87.M4(document))) {
                    if (d != null) {
                        ne0Var.q(jq5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        ne0Var.j(jq5.b(document), str, jq5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (jq5Var.p == 1) {
                    ne0Var.o(jq5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    ne0Var.o(jq5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        u34 u34Var = new u34(this, this.d.getContext());
        u34Var.u(gl.M(24.0f), gl.M(24.0f));
        u34Var.setLayerNum(1);
        u34Var.setAspectFit(true);
        u34Var.setLayoutParams(new kc9(gl.M(34.0f), gl.M(34.0f)));
        return new db9(u34Var);
    }
}

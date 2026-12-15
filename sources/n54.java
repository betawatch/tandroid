// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n54 extends fg9 {
    public final boolean c;
    public final /* synthetic */ p54 d;

    public n54(p54 p54Var, boolean z) {
        this.d = p54Var;
        this.c = z;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override // lg9
    public final int b() {
        boolean z = this.c;
        p54 p54Var = this.d;
        return (z ? p54Var.o1 : p54Var.n1).size();
    }

    @Override // lg9
    public final int d(int i) {
        return 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        vt5 k;
        mf0 mf0Var = (mf0) hh9Var.a;
        boolean z = this.c;
        p54 p54Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? p54Var.o1 : p54Var.n1).get(i);
        mf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = sy6.d0(p54Var.d1).n0(sy6.b0(stickerSetCovered.set), false);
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
                mf0Var.setColorFilter(db7.D4(document) ? gyb.l0(p54Var.a2) : null);
            }
            TLObject x = xf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            nqb d = ls3.d(stickerSetCovered.set.thumbs, gyb.W6, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || db7.P4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = vt5.c(xf4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = vt5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            vt5 vt5Var = k;
            if (vt5Var != null) {
                String str = !bf6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (db7.M2(document, true) || db7.P4(document))) {
                    if (d != null) {
                        mf0Var.q(vt5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        mf0Var.j(vt5.b(document), str, vt5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (vt5Var.p == 1) {
                    mf0Var.o(vt5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    mf0Var.o(vt5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        m54 m54Var = new m54(this, this.d.getContext());
        m54Var.u(bm.M(24.0f), bm.M(24.0f));
        m54Var.setLayerNum(1);
        m54Var.setAspectFit(true);
        m54Var.setLayoutParams(new tg9(bm.M(34.0f), bm.M(34.0f)));
        return new qf9(m54Var);
    }
}

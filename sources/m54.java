// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class m54 extends cg9 {
    public final boolean c;
    public final /* synthetic */ o54 d;

    public m54(o54 o54Var, boolean z) {
        this.d = o54Var;
        this.c = z;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override // ig9
    public final int b() {
        boolean z = this.c;
        o54 o54Var = this.d;
        return (z ? o54Var.o1 : o54Var.n1).size();
    }

    @Override // ig9
    public final int d(int i) {
        return 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        st5 k;
        mf0 mf0Var = (mf0) eh9Var.a;
        boolean z = this.c;
        o54 o54Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? o54Var.o1 : o54Var.n1).get(i);
        mf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = py6.d0(o54Var.d1).n0(py6.b0(stickerSetCovered.set), false);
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
                mf0Var.setColorFilter(ab7.D4(document) ? cyb.l0(o54Var.a2) : null);
            }
            TLObject x = wf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            hqb d = ks3.d(stickerSetCovered.set.thumbs, cyb.W6, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || ab7.P4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = st5.c(wf4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = st5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            st5 st5Var = k;
            if (st5Var != null) {
                String str = !ye6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (ab7.M2(document, true) || ab7.P4(document))) {
                    if (d != null) {
                        mf0Var.q(st5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        mf0Var.j(st5.b(document), str, st5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (st5Var.p == 1) {
                    mf0Var.o(st5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    mf0Var.o(st5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        l54 l54Var = new l54(this, this.d.getContext());
        l54Var.u(bm.M(24.0f), bm.M(24.0f));
        l54Var.setLayerNum(1);
        l54Var.setAspectFit(true);
        l54Var.setLayoutParams(new qg9(bm.M(34.0f), bm.M(34.0f)));
        return new nf9(l54Var);
    }
}

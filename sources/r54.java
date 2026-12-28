// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r54 extends jf9 {
    public final boolean c;
    public final /* synthetic */ t54 d;

    public r54(t54 t54Var, boolean z) {
        this.d = t54Var;
        this.c = z;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override // of9
    public final int b() {
        boolean z = this.c;
        t54 t54Var = this.d;
        return (z ? t54Var.r1 : t54Var.q1).size();
    }

    @Override // of9
    public final int d(int i) {
        return 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        yt5 k;
        cg0 cg0Var = (cg0) kg9Var.a;
        boolean z = this.c;
        t54 t54Var = this.d;
        rrc rrcVar = (rrc) (z ? t54Var.r1 : t54Var.q1).get(i);
        cg0Var.setTag(rrcVar);
        if (rrcVar instanceof trc) {
            arrayList = ((trc) rrcVar).documents;
        } else if (rrcVar instanceof vrc) {
            TLRPC.TL_messages_stickerSet o0 = sy6.e0(t54Var.g1).o0(sy6.c0(rrcVar.set), false);
            arrayList = o0 == null ? null : o0.documents;
        } else {
            arrayList = rrcVar.covers;
        }
        TLRPC.Document document = rrcVar.cover;
        if (document == null) {
            if (arrayList == null || arrayList.isEmpty()) {
                document = null;
            } else {
                if (rrcVar.set != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (arrayList.get(i2).id == rrcVar.set.thumb_document_id) {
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
                cg0Var.setColorFilter(xa7.O4(document) ? aje.m0(t54Var.d2) : null);
            }
            TLObject y = og4.y(rrcVar.set.thumbs, 90, false, null, false);
            lob d = at3.d(rrcVar.set.thumbs, aje.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || xa7.a5(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = yt5.c(og4.y(document.thumbs, 90, false, null, false), document);
            } else if (!(y instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = yt5.k((TLRPC.PhotoSize) y, document, rrcVar.set.thumb_version);
            }
            yt5 yt5Var = k;
            if (yt5Var != null) {
                String str = !crh.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (xa7.V2(document, true) || xa7.a5(document))) {
                    if (d != null) {
                        cg0Var.q(yt5.b(document), str, d, rrcVar);
                        return;
                    } else {
                        cg0Var.i(yt5.b(document), str, yt5Var, null, 0, rrcVar);
                        return;
                    }
                }
                if (yt5Var.p == 1) {
                    cg0Var.o(yt5Var, str, "tgs", d, rrcVar);
                } else {
                    cg0Var.o(yt5Var, null, "webp", d, rrcVar);
                }
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        q54 q54Var = new q54(this, this.d.getContext());
        q54Var.u(nm.M(24.0f), nm.M(24.0f));
        q54Var.setLayerNum(1);
        q54Var.setAspectFit(true);
        q54Var.setLayoutParams(new wf9(nm.M(34.0f), nm.M(34.0f)));
        return new ue9(q54Var);
    }
}

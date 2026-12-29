// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s54 extends bh9 {
    public final boolean c;
    public final /* synthetic */ u54 d;

    public s54(u54 u54Var, boolean z) {
        this.d = u54Var;
        this.c = z;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override // gh9
    public final int b() {
        boolean z = this.c;
        u54 u54Var = this.d;
        return (z ? u54Var.r1 : u54Var.q1).size();
    }

    @Override // gh9
    public final int d(int i) {
        return 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        au5 k;
        cg0 cg0Var = (cg0) ci9Var.a;
        boolean z = this.c;
        u54 u54Var = this.d;
        juc jucVar = (juc) (z ? u54Var.r1 : u54Var.q1).get(i);
        cg0Var.setTag(jucVar);
        if (jucVar instanceof luc) {
            arrayList = ((luc) jucVar).documents;
        } else if (jucVar instanceof nuc) {
            TLRPC.TL_messages_stickerSet o0 = zz6.e0(u54Var.g1).o0(zz6.c0(jucVar.set), false);
            arrayList = o0 == null ? null : o0.documents;
        } else {
            arrayList = jucVar.covers;
        }
        TLRPC.Document document = jucVar.cover;
        if (document == null) {
            if (arrayList == null || arrayList.isEmpty()) {
                document = null;
            } else {
                if (jucVar.set != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (arrayList.get(i2).id == jucVar.set.thumb_document_id) {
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
                cg0Var.setColorFilter(dc7.P4(document) ? yle.m0(u54Var.d2) : null);
            }
            TLObject y = pg4.y(jucVar.set.thumbs, 90, false, null, false);
            tqb d = bt3.d(jucVar.set.thumbs, yle.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || dc7.b5(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = au5.c(pg4.y(document.thumbs, 90, false, null, false), document);
            } else if (!(y instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = au5.k((TLRPC.PhotoSize) y, document, jucVar.set.thumb_version);
            }
            au5 au5Var = k;
            if (au5Var != null) {
                String str = !tuh.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (dc7.W2(document, true) || dc7.b5(document))) {
                    if (d != null) {
                        cg0Var.q(au5.b(document), str, d, jucVar);
                        return;
                    } else {
                        cg0Var.i(au5.b(document), str, au5Var, null, 0, jucVar);
                        return;
                    }
                }
                if (au5Var.p == 1) {
                    cg0Var.o(au5Var, str, "tgs", d, jucVar);
                } else {
                    cg0Var.o(au5Var, null, "webp", d, jucVar);
                }
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        r54 r54Var = new r54(this, this.d.getContext());
        r54Var.u(nm.M(24.0f), nm.M(24.0f));
        r54Var.setLayerNum(1);
        r54Var.setAspectFit(true);
        r54Var.setLayoutParams(new oh9(nm.M(34.0f), nm.M(34.0f)));
        return new mg9(r54Var);
    }
}

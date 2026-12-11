// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fec implements ycb {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ kec b;

    public fec(kec kecVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = kecVar;
        this.a = inputStickerSet;
    }

    @Override // ycb
    public final void a() {
        kec kecVar = this.b;
        df9 adapter = kecVar.n.getAdapter();
        jec jecVar = kecVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == jecVar) {
            while (i < jecVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) jecVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    jecVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        hdb hdbVar = kecVar.w;
        ArrayList arrayList = hdbVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                hdbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}

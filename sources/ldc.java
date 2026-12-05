// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ldc implements xbb {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ qdc b;

    public ldc(qdc qdcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = qdcVar;
        this.a = inputStickerSet;
    }

    @Override // xbb
    public final void a() {
        qdc qdcVar = this.b;
        yd9 adapter = qdcVar.n.getAdapter();
        pdc pdcVar = qdcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == pdcVar) {
            while (i < pdcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) pdcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    pdcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        gcb gcbVar = qdcVar.w;
        ArrayList arrayList = gcbVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                gcbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}

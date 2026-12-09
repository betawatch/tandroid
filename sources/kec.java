// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kec implements ddb {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ pec b;

    public kec(pec pecVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = pecVar;
        this.a = inputStickerSet;
    }

    @Override // ddb
    public final void a() {
        pec pecVar = this.b;
        mf9 adapter = pecVar.n.getAdapter();
        oec oecVar = pecVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == oecVar) {
            while (i < oecVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oecVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    oecVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        mdb mdbVar = pecVar.w;
        ArrayList arrayList = mdbVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                mdbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}

// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iae implements znb {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ nae b;

    public iae(nae naeVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = naeVar;
        this.a = inputStickerSet;
    }

    @Override // znb
    public final void a() {
        nae naeVar = this.b;
        to9 adapter = naeVar.n.getAdapter();
        mae maeVar = naeVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == maeVar) {
            while (i < maeVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) maeVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    maeVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        iob iobVar = naeVar.w;
        ArrayList arrayList = iobVar.I;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                iobVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}

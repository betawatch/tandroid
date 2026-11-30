// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o8c implements g7b {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ t8c b;

    public o8c(t8c t8cVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = t8cVar;
        this.a = inputStickerSet;
    }

    @Override // g7b
    public final void a() {
        t8c t8cVar = this.b;
        r99 adapter = t8cVar.n.getAdapter();
        s8c s8cVar = t8cVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == s8cVar) {
            while (i < s8cVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) s8cVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    s8cVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        p7b p7bVar = t8cVar.w;
        ArrayList arrayList = p7bVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                p7bVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}

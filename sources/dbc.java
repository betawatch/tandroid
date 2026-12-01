// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class dbc implements s9b {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ ibc b;

    public dbc(ibc ibcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = ibcVar;
        this.a = inputStickerSet;
    }

    @Override // s9b
    public final void a() {
        ibc ibcVar = this.b;
        cc9 adapter = ibcVar.n.getAdapter();
        hbc hbcVar = ibcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == hbcVar) {
            while (i < hbcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) hbcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    hbcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        bab babVar = ibcVar.w;
        ArrayList arrayList = babVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                babVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}

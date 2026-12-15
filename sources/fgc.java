// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fgc implements neb {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ kgc b;

    public fgc(kgc kgcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = kgcVar;
        this.a = inputStickerSet;
    }

    @Override // neb
    public final void a() {
        kgc kgcVar = this.b;
        ig9 adapter = kgcVar.n.getAdapter();
        jgc jgcVar = kgcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == jgcVar) {
            while (i < jgcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) jgcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    jgcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        xeb xebVar = kgcVar.w;
        ArrayList arrayList = xebVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                xebVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}

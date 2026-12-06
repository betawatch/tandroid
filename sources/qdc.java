// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qdc implements gcb {
    public final /* synthetic */ TLRPC.InputStickerSet a;
    public final /* synthetic */ vdc b;

    public qdc(vdc vdcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = vdcVar;
        this.a = inputStickerSet;
    }

    @Override // gcb
    public final void a() {
        vdc vdcVar = this.b;
        ie9 adapter = vdcVar.n.getAdapter();
        udc udcVar = vdcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == udcVar) {
            while (i < udcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) udcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    udcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        pcb pcbVar = vdcVar.w;
        ArrayList arrayList = pcbVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                pcbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}

// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class rj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ege b;

    public /* synthetic */ rj1(ege egeVar, byte b) {
        this.a = b;
        this.b = egeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ege egeVar = this.b;
        switch (b) {
            case 0:
                an.h3(new sj1(tLObject, egeVar, tL_error));
                break;
            case 1:
                egeVar.a(tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null);
                break;
            case 2:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: dfb
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b3 = b2;
                        ege egeVar2 = egeVar;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                if (!(tLObject2 instanceof wfc)) {
                                    egeVar2.a(0L);
                                    break;
                                } else {
                                    egeVar2.a(Long.valueOf(((wfc) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    c57.e0(aee.w0).N1(tL_messages_stickerSet, true);
                                    if (!c57.e0(aee.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        c57.e0(aee.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                egeVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: dfb
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b32 = b3;
                        ege egeVar2 = egeVar;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (!(tLObject2 instanceof wfc)) {
                                    egeVar2.a(0L);
                                    break;
                                } else {
                                    egeVar2.a(Long.valueOf(((wfc) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    c57.e0(aee.w0).N1(tL_messages_stickerSet, true);
                                    if (!c57.e0(aee.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        c57.e0(aee.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                egeVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
        }
    }
}

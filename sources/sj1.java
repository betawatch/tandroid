// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class sj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhe b;

    public /* synthetic */ sj1(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qhe qheVar = this.b;
        switch (b) {
            case 0:
                an.h3(new tj1(tLObject, qheVar, tL_error));
                break;
            case 1:
                qheVar.a(tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null);
                break;
            case 2:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: cgb
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b3 = b2;
                        qhe qheVar2 = qheVar;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                if (!(tLObject2 instanceof ehc)) {
                                    qheVar2.a(0L);
                                    break;
                                } else {
                                    qheVar2.a(Long.valueOf(((ehc) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    q57.e0(mfe.w0).N1(tL_messages_stickerSet, true);
                                    if (!q57.e0(mfe.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        q57.e0(mfe.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                qheVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: cgb
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b32 = b3;
                        qhe qheVar2 = qheVar;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (!(tLObject2 instanceof ehc)) {
                                    qheVar2.a(0L);
                                    break;
                                } else {
                                    qheVar2.a(Long.valueOf(((ehc) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    q57.e0(mfe.w0).N1(tL_messages_stickerSet, true);
                                    if (!q57.e0(mfe.w0).E0(tL_messages_stickerSet.set.id, true)) {
                                        q57.e0(mfe.w0).j2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                qheVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
